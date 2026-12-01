"""
24/7 crypto trend-following bot for Coinbase Advanced Trade.

Runs as a long job on GitHub Actions (about 5h40m per job, a new job starts as
the old one ends) and checks the market every 60 seconds, around the clock.

Strategy (all on 15-minute candles):
  ENTER  when flat: a coin whose 9-EMA just crossed above its 21-EMA, price is
         above its 100-EMA (bigger uptrend), and RSI is 50-75 (momentum, not
         overheated). If several qualify, buy the one with the strongest 4h move.
         Goes all-in on that one coin.
  EXIT   - hard stop: 4% below entry           (checked every minute)
         - trailing stop: 3% below the highest price since entry
         - trend flip: 9-EMA crosses back below 21-EMA
  LIMITS - 2 hour cooldown after each exit, max 4 round trips per day
         - kill switch: if the account drops below 70% of its start, sell
           everything and stop for good.
Orders try a maker (post-only limit) order first because Coinbase charges less
for those, then fall back to a market order. Stops always sell at market.
"""
import json
import os
import subprocess
import sys
import time
import uuid
from datetime import datetime, timedelta, timezone
from decimal import ROUND_DOWN, Decimal
from pathlib import Path

import pandas as pd

# ---------------- settings ----------------
PRODUCTS = ["BTC-USD", "ETH-USD", "SOL-USD", "XRP-USD", "DOGE-USD"]
BENCHMARK = "BTC-USD"
LOOP_SECONDS = 60
RUN_MINUTES = float(os.getenv("RUN_MINUTES", "340"))   # one GitHub job
HARD_STOP = 0.04
TRAIL_STOP = 0.03
RSI_MIN, RSI_MAX = 50, 75
COOLDOWN_MIN = 120
MAX_TRADES_PER_DAY = 4
KILL_SWITCH_PCT = 0.70
MIN_START_EQUITY = 10.0     # don't start until at least this much is in the account
END_AT = datetime.fromisoformat(os.getenv("END_AT", "2026-12-31T23:00:00-06:00"))  # sell everything + stop
CASH_BUFFER = 0.02          # leave 2% USD so fees never cause a rejected order
MAKER_WAIT_SEC = 90
COMMIT_EVERY_MIN = 30
EQUITY_LOG_EVERY_MIN = 5

ROOT = Path(__file__).parent
LOGS = ROOT / "logs"
STATE_FILE = ROOT / "state.json"
LOGS.mkdir(exist_ok=True)
DRY_RUN = os.getenv("DRY_RUN", "false").lower() == "true"   # log decisions, place no orders


def now() -> datetime:
    return datetime.now(timezone.utc)


def log(msg: str) -> None:
    line = f"{now().isoformat(timespec='seconds')} {'[DRY] ' if DRY_RUN else ''}{msg}"
    print(line, flush=True)
    with open(LOGS / "run.log", "a") as f:
        f.write(line + "\n")


def append_csv(name: str, row: dict) -> None:
    path = LOGS / name
    df = pd.DataFrame([row])
    df.to_csv(path, mode="a", header=not path.exists(), index=False)


def load_state() -> dict:
    return json.loads(STATE_FILE.read_text()) if STATE_FILE.exists() else {}


def save_state(s: dict) -> None:
    STATE_FILE.write_text(json.dumps(s, indent=2, default=str))


# ---------------- indicators / strategy (pure, testable) ----------------
def ema(s: pd.Series, n: int) -> pd.Series:
    return s.ewm(span=n, adjust=False).mean()


def rsi(s: pd.Series, n: int = 14) -> pd.Series:
    d = s.diff()
    up = d.clip(lower=0).ewm(alpha=1 / n, adjust=False).mean()
    dn = (-d.clip(upper=0)).ewm(alpha=1 / n, adjust=False).mean()
    return 100 - 100 / (1 + up / dn.replace(0, 1e-12))


def analyze(closes: pd.Series) -> dict:
    """closes: closed 15-min candles, oldest -> newest."""
    e9, e21, e100 = ema(closes, 9), ema(closes, 21), ema(closes, 100)
    bull = e9 > e21
    fresh_cross = bool(bull.iloc[-1] and not bull.iloc[-4:-1].all())   # crossed within last 3 candles
    r = float(rsi(closes).iloc[-1])
    return {
        "close": float(closes.iloc[-1]),
        "bull": bool(bull.iloc[-1]),
        "fresh_cross": fresh_cross,
        "above_100": bool(closes.iloc[-1] > e100.iloc[-1]),
        "rsi": r,
        "mom_4h": float(closes.iloc[-1] / closes.iloc[-17] - 1),
    }


def entry_signal(a: dict) -> bool:
    return a["fresh_cross"] and a["above_100"] and RSI_MIN <= a["rsi"] <= RSI_MAX


def stop_price(entry: float, peak: float) -> float:
    return max(entry * (1 - HARD_STOP), peak * (1 - TRAIL_STOP))


# ---------------- exchange wrapper ----------------
class Exchange:
    def __init__(self):
        from coinbase.rest import RESTClient
        self.c = RESTClient(api_key=os.environ["COINBASE_API_KEY"],
                            api_secret=os.environ["COINBASE_API_SECRET"].replace("\\n", "\n"))
        self.meta = {p: self.c.get_product(p).to_dict() for p in PRODUCTS}

    def balances(self) -> dict:
        out, cursor = {}, None
        while True:
            r = self.c.get_accounts(limit=250, cursor=cursor).to_dict()
            for a in r.get("accounts", []):
                v = float(a["available_balance"]["value"]) + float(a.get("hold", {}).get("value", 0) or 0)
                out[a["currency"]] = out.get(a["currency"], 0) + v
            if not r.get("has_next"):
                return out
            cursor = r.get("cursor")

    def prices(self) -> dict:
        books = self.c.get_best_bid_ask(product_ids=PRODUCTS).to_dict()["pricebooks"]
        return {b["product_id"]: {"bid": float(b["bids"][0]["price"]), "ask": float(b["asks"][0]["price"])} for b in books}

    def closes(self, product: str) -> pd.Series:
        end = int(now().timestamp()) // 900 * 900          # only closed candles
        start = end - 300 * 900
        rows = self.c.get_candles(product, str(start), str(end), "FIFTEEN_MINUTE").to_dict()["candles"]
        s = pd.Series({int(r["start"]): float(r["close"]) for r in rows}).sort_index()
        return s

    def _q(self, value: float, inc: str) -> str:
        return str(Decimal(str(value)).quantize(Decimal(inc), rounding=ROUND_DOWN))

    def _wait(self, order_id: str, seconds: int) -> dict:
        end = time.time() + seconds
        while True:
            o = self.c.get_order(order_id).to_dict()["order"]
            if o["status"] in ("FILLED", "CANCELLED", "EXPIRED", "FAILED") or time.time() > end:
                return o
            time.sleep(3)

    def _check(self, r: dict, what: str) -> str:
        if not r.get("success"):
            raise RuntimeError(f"{what} rejected: {r.get('error_response') or r}")
        return r["success_response"]["order_id"]

    def buy(self, product: str, usd: float, bid: float) -> dict:
        """Maker-first buy for `usd` dollars. Returns {size, avg_price, fees}."""
        m = self.meta[product]
        filled_size = filled_value = fees = 0.0
        size = self._q(usd / bid, m["base_increment"])
        if float(size) >= float(m["base_min_size"]):
            oid = self._check(self.c.limit_order_gtc_buy(str(uuid.uuid4()), product, size,
                              self._q(bid, m["quote_increment"]), post_only=True).to_dict(), "maker buy")
            o = self._wait(oid, MAKER_WAIT_SEC)
            if o["status"] != "FILLED":
                self.c.cancel_orders([oid])
                o = self._wait(oid, 10)
            filled_size += float(o["filled_size"] or 0)
            filled_value += float(o["filled_value"] or 0)
            fees += float(o["total_fees"] or 0)
        rest = usd - filled_value - fees
        if rest >= max(1.0, float(m["quote_min_size"])):
            oid = self._check(self.c.market_order_buy(str(uuid.uuid4()), product,
                              quote_size=self._q(rest / 1.006, m["quote_increment"])).to_dict(), "market buy")
            o = self._wait(oid, 30)
            filled_size += float(o["filled_size"] or 0)
            filled_value += float(o["filled_value"] or 0)
            fees += float(o["total_fees"] or 0)
        return {"size": filled_size, "avg_price": filled_value / filled_size if filled_size else 0, "fees": fees}

    def sell(self, product: str, size: float, ask: float | None) -> dict:
        """Sell `size` coins. ask=None -> market immediately (stops)."""
        m = self.meta[product]
        sold = value = fees = 0.0
        if ask is not None:
            q = self._q(size, m["base_increment"])
            oid = self._check(self.c.limit_order_gtc_sell(str(uuid.uuid4()), product, q,
                              self._q(ask, m["quote_increment"]), post_only=True).to_dict(), "maker sell")
            o = self._wait(oid, MAKER_WAIT_SEC)
            if o["status"] != "FILLED":
                self.c.cancel_orders([oid])
                o = self._wait(oid, 10)
            sold += float(o["filled_size"] or 0)
            value += float(o["filled_value"] or 0)
            fees += float(o["total_fees"] or 0)
        rest = self._q(size - sold, m["base_increment"])
        if float(rest) >= float(m["base_min_size"]):
            oid = self._check(self.c.market_order_sell(str(uuid.uuid4()), product, base_size=rest).to_dict(), "market sell")
            o = self._wait(oid, 30)
            sold += float(o["filled_size"] or 0)
            value += float(o["filled_value"] or 0)
            fees += float(o["total_fees"] or 0)
        return {"size": sold, "avg_price": value / sold if sold else 0, "fees": fees}


# ---------------- git checkpoint ----------------
def checkpoint(msg: str) -> None:
    try:
        import report
        report.main(quiet=True)
    except Exception as e:
        log(f"report skipped: {e}")
    if not os.getenv("GITHUB_ACTIONS"):
        return
    paths = " ".join(p for p in ("logs", "state.json", "report.md", "report.png") if (ROOT / p).exists())
    if not paths:
        return
    cmds = [
        f"git add {paths}",
        f'git diff --cached --quiet || git commit -q -m "{msg}"',
        "git pull -q --rebase && git push -q",
    ]
    for c in cmds:
        r = subprocess.run(c, shell=True, cwd=ROOT, capture_output=True, text=True)
        if r.returncode and "diff" not in c:
            log(f"git: {c} failed: {r.stderr.strip()[:200]}")


# ---------------- main loop ----------------
def equity_usd(bal: dict, px: dict) -> float:
    eq = bal.get("USD", 0.0)
    for p in PRODUCTS:
        coin = p.split("-")[0]
        eq += bal.get(coin, 0.0) * px[p]["bid"]
    return eq


def record_trade(side, product, res, reason, eq_after=None):
    append_csv("trades.csv", {
        "time_utc": now().isoformat(timespec="seconds"), "side": side, "product": product,
        "size": round(res["size"], 8), "avg_price": round(res["avg_price"], 6),
        "usd": round(res["size"] * res["avg_price"], 2), "fees": round(res["fees"], 4), "reason": reason,
    })


def tick(ex: Exchange, st: dict, last: dict) -> None:
    px = ex.prices()
    bal = ex.balances()
    eq = equity_usd(bal, px)
    if not st.get("start_equity"):
        if eq < MIN_START_EQUITY:
            if time.time() - last.get("wait_log", 0) > 15 * 60:
                seen = {k: round(v, 6) for k, v in bal.items() if v > 0}
                log(f"Waiting for funds: equity=${eq:.2f}. Nonzero balances seen: {seen or 'none'}")
                last["wait_log"] = time.time()
            return
        st["start_equity"] = eq
        log(f"Funds detected. Starting equity set to ${eq:.2f}")
    st.setdefault("start_time", now().isoformat())
    today = now().date().isoformat()
    pos = st.get("position")

    # Reconcile: holding a coin the state doesn't know about -> adopt it.
    if not pos:
        for p in PRODUCTS:
            val = bal.get(p.split("-")[0], 0) * px[p]["bid"]
            if val > 2:
                pos = st["position"] = {"product": p, "size": bal[p.split("-")[0]],
                                        "entry": px[p]["bid"], "peak": px[p]["bid"], "time": now().isoformat()}
                log(f"Adopted existing {p} holding worth ${val:.2f}")

    if time.time() - last.get("equity_log", 0) > EQUITY_LOG_EVERY_MIN * 60:
        append_csv("equity.csv", {
            "time_utc": now().isoformat(timespec="seconds"), "equity": round(eq, 2),
            "usd": round(bal.get("USD", 0), 2), "holding": pos["product"] if pos else "cash",
            "pct_vs_start": round((eq / st["start_equity"] - 1) * 100, 3),
            "btc_price": px[BENCHMARK]["bid"],
        })
        last["equity_log"] = time.time()

    # End of experiment, or kill switch
    ended = now() >= END_AT
    if not st.get("halted") and (ended or eq < st["start_equity"] * KILL_SWITCH_PCT):
        reason = "experiment_end" if ended else "kill_switch"
        log(f"{reason.upper()}: equity ${eq:.2f}, start ${st['start_equity']:.2f}. Selling everything and stopping.")
        if pos and not DRY_RUN:
            res = ex.sell(pos["product"], bal.get(pos["product"].split("-")[0], pos["size"]), None)
            record_trade("SELL", pos["product"], res, reason)
        st["position"], st["halted"], st["halt_reason"] = None, True, reason
        last["force_commit"] = True
        return
    if st.get("halted"):
        return

    # ---- in a position: manage exits ----
    if pos:
        p = pos["product"]
        bid = px[p]["bid"]
        pos["peak"] = max(pos["peak"], bid)
        stop = stop_price(pos["entry"], pos["peak"])
        a = analyze(ex.closes(p))
        pnl = (bid / pos["entry"] - 1) * 100
        log(f"HOLD {p} bid={bid:.6g} entry={pos['entry']:.6g} peak={pos['peak']:.6g} stop={stop:.6g} "
            f"pnl={pnl:+.2f}% trend={'up' if a['bull'] else 'DOWN'} equity=${eq:.2f}")
        reason, market = None, False
        if bid <= stop:
            reason, market = ("hard_stop" if stop == pos["entry"] * (1 - HARD_STOP) else "trailing_stop"), True
        elif not a["bull"]:
            reason = "trend_flip"
        if reason:
            size = bal.get(p.split("-")[0], pos["size"])
            if DRY_RUN:
                res = {"size": size, "avg_price": bid, "fees": 0}
            else:
                res = ex.sell(p, size, None if market else px[p]["ask"])
            record_trade("SELL", p, res, f"{reason} pnl={pnl:+.2f}%")
            log(f"SELL {p} ({reason}) {res['size']:.8g} @ {res['avg_price']:.6g} fees=${res['fees']:.4f}")
            st["position"] = None
            st["last_exit"] = now().isoformat()
            st.setdefault("trades", {})[today] = st.get("trades", {}).get(today, 0) + 1
            last["force_commit"] = True
        return

    # ---- flat: look for an entry (only once per new 15-min candle) ----
    candle = int(now().timestamp()) // 900
    if last.get("scanned_candle") == candle:
        return
    last["scanned_candle"] = candle
    if st.get("last_exit") and now() - datetime.fromisoformat(st["last_exit"]) < timedelta(minutes=COOLDOWN_MIN):
        log("Flat, in cooldown after last exit.")
        return
    if st.get("trades", {}).get(today, 0) >= MAX_TRADES_PER_DAY:
        log("Flat, hit max trades for today.")
        return

    scan = {p: analyze(ex.closes(p)) for p in PRODUCTS}
    table = pd.DataFrame(scan).T[["close", "bull", "fresh_cross", "above_100", "rsi", "mom_4h"]]
    log(f"Flat, equity=${eq:.2f}. Scan:\n{table.round(4).to_string()}")
    picks = sorted((p for p, a in scan.items() if entry_signal(a)), key=lambda p: -scan[p]["mom_4h"])
    if not picks:
        return
    p = picks[0]
    usd = bal.get("USD", 0) - eq * CASH_BUFFER
    if usd < 2:
        log("Signal but no USD to spend.")
        return
    if DRY_RUN:
        res = {"size": usd / px[p]["ask"], "avg_price": px[p]["ask"], "fees": 0}
    else:
        res = ex.buy(p, usd, px[p]["bid"])
    if res["size"] <= 0:
        log(f"BUY {p} did not fill.")
        return
    record_trade("BUY", p, res, f"entry rsi={scan[p]['rsi']:.1f} mom4h={scan[p]['mom_4h']*100:+.2f}%")
    log(f"BUY {p} {res['size']:.8g} @ {res['avg_price']:.6g} (${usd:.2f}) fees=${res['fees']:.4f}")
    st["position"] = {"product": p, "size": res["size"], "entry": res["avg_price"],
                      "peak": res["avg_price"], "time": now().isoformat()}
    last["force_commit"] = True


def main() -> int:
    for k in ("COINBASE_API_KEY", "COINBASE_API_SECRET"):
        if not os.getenv(k):
            log(f"ERROR: {k} not set")
            return 1
    ex = Exchange()
    st = load_state()
    log(f"Job start. Running {RUN_MINUTES:.0f} min, checking every {LOOP_SECONDS}s. State: {json.dumps(st.get('position'))}")
    end = time.time() + RUN_MINUTES * 60
    last = {"commit": time.time()}
    errors = 0
    while time.time() < end:
        t0 = time.time()
        try:
            tick(ex, st, last)
            save_state(st)
            errors = 0
        except Exception as e:
            errors += 1
            log(f"ERROR ({errors} in a row): {type(e).__name__}: {e}")
            if errors >= 10:
                log("Too many errors in a row; ending job early.")
                break
        if last.pop("force_commit", False) or time.time() - last["commit"] > COMMIT_EVERY_MIN * 60:
            checkpoint(f"bot checkpoint {now():%Y-%m-%d %H:%M}Z")
            last["commit"] = time.time()
        time.sleep(max(1, LOOP_SECONDS - (time.time() - t0)))
    save_state(st)
    checkpoint(f"bot job end {now():%Y-%m-%d %H:%M}Z")
    log("Job end.")
    return 0


if __name__ == "__main__":
    sys.exit(main())

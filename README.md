# $100 Crypto Trading Bot (24/7, fully automatic)

Trades Bitcoin, Ethereum, Solana, XRP and Dogecoin on **Coinbase Advanced**, checks the market **every 60 seconds around the clock**, and runs free on GitHub's servers. No input from you after setup.

## Strategy

| Rule | Setting |
|---|---|
| Buy | 9-EMA crosses above 21-EMA on 15-min candles, price above 100-EMA, RSI 50–75. Picks the strongest coin and goes all-in |
| Hard stop | Sells at **-4%** from entry |
| Trailing stop | Sells **3%** below the highest price since buying (locks in gains) |
| Trend exit | Sells when the 9-EMA crosses back under the 21-EMA |
| Anti-churn | 2-hour cooldown after each sale, max 4 round trips/day |
| Kill switch | Below **$70** → sells everything and stops for good |
| Fees | Tries cheaper maker orders first (0.4%), falls back to market (0.6%) |

## Setup from your phone

1. **Coinbase**: sign up, verify ID, link your bank, deposit **$100** by bank transfer (free). It's credited for trading right away.
2. **API key**: in Coinbase go to Settings → API (or portal.cdp.coinbase.com), create a key with **View + Trade** permission (never Transfer). Copy the key name and the private key.
3. **GitHub**: create a **Public** repository (public = unlimited free run time; your keys stay hidden in Secrets). Upload these files, or have Claude push them.
4. **Secrets**: repo Settings → Secrets and variables → Actions → New repository secret:
   - `COINBASE_API_KEY` = the **API key ID** (e.g. `ae29...-....`; older keys look like `organizations/.../apiKeys/...`)
   - `COINBASE_API_SECRET` = the **Secret** (the long string ending in `==`; older keys are a block with BEGIN/END lines)
5. **Start**: Actions tab → enable workflows → `crypto-bot` → **Run workflow**. After that, it restarts itself every ~6 hours forever.

Optional safe first run: add a repository *variable* `DRY_RUN` = `true` and it logs every decision without placing orders. Delete the variable to go live.

## Logs (committed to the repo every 30 min and after every trade)

- `logs/run.log`: every minute: price, stop level, P&L, trend; every scan table
- `logs/trades.csv`: each buy/sell with price, size, fees, reason
- `logs/equity.csv`: account value every 5 min + Bitcoin price
- `report.md` / `report.png`: bot vs. just holding Bitcoin, drawdown, win rate, fees

## Honest expectations

In simulation it made large gains when coins trended and lost 20–30% in choppy, trendless markets, mostly to fees. Real results for one month could land anywhere in that range. The kill switch caps the loss at about $30. Not financial advice.

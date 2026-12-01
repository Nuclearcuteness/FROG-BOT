"""Builds report.png + report.md from logs/ (bot vs. just holding Bitcoin)."""
from pathlib import Path

import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
import pandas as pd

ROOT = Path(__file__).parent
LOGS = ROOT / "logs"
BLUE, ORANGE, INK, MUTED, GRID = "#257de0", "#f47230", "#1a1a1a", "#6b6b6b", "#e6e6e6"


def main(quiet: bool = False):
    eq = pd.read_csv(LOGS / "equity.csv", parse_dates=["time_utc"])
    tr = pd.read_csv(LOGS / "trades.csv") if (LOGS / "trades.csv").exists() else pd.DataFrame()
    start, end = eq["equity"].iloc[0], eq["equity"].iloc[-1]
    total = (end / start - 1) * 100
    max_dd = ((eq["equity"] / eq["equity"].cummax()) - 1).min() * 100
    btc = (eq["btc_price"].iloc[-1] / eq["btc_price"].iloc[0] - 1) * 100
    fees = tr["fees"].sum() if len(tr) else 0.0
    sells = tr[tr["side"] == "SELL"] if len(tr) else tr
    wins = sells["reason"].str.extract(r"pnl=([+-][\d.]+)%")[0].astype(float) if len(sells) else pd.Series(dtype=float)

    fig, ax = plt.subplots(figsize=(10, 5), dpi=150)
    ax.plot(eq["time_utc"], eq["equity"] / start * 100, color=BLUE, lw=2, label="Bot")
    ax.plot(eq["time_utc"], eq["btc_price"] / eq["btc_price"].iloc[0] * 100, color=ORANGE, lw=2, label="Just holding Bitcoin")
    ax.axhline(100, color=MUTED, lw=1, ls="--")
    for s in ("top", "right"):
        ax.spines[s].set_visible(False)
    for s in ("left", "bottom"):
        ax.spines[s].set_color(GRID)
    ax.grid(axis="y", color=GRID, lw=0.8)
    ax.tick_params(colors=MUTED)
    ax.set_ylabel("Value of $100 start", color=INK)
    ax.set_title(f"Crypto bot: {total:+.2f}%   Bitcoin: {btc:+.2f}%   max drawdown {max_dd:.2f}%", color=INK, loc="left")
    ax.legend(frameon=False, labelcolor=INK)
    fig.autofmt_xdate()
    fig.tight_layout()
    fig.savefig(ROOT / "report.png")
    plt.close(fig)

    lines = [
        "# Crypto bot results", "", "![equity](report.png)", "",
        "| Metric | Value |", "|---|---|",
        f"| Start equity | ${start:,.2f} |",
        f"| Current equity | ${end:,.2f} |",
        f"| Bot return | {total:+.2f}% |",
        f"| Just holding Bitcoin | {btc:+.2f}% |",
        f"| Max drawdown | {max_dd:.2f}% |",
        f"| Completed trades | {len(sells)} |",
        f"| Win rate | {(wins > 0).mean() * 100:.0f}% |" if len(wins) else "| Win rate | n/a |",
        f"| Fees paid | ${fees:,.2f} |",
        f"| Last update (UTC) | {eq['time_utc'].iloc[-1]:%Y-%m-%d %H:%M} |",
    ]
    (ROOT / "report.md").write_text("\n".join(lines) + "\n")
    if not quiet:
        print("\n".join(lines))


if __name__ == "__main__":
    main()

"""Adaptive quality governor.

Runs the renderer at the highest quality tier the machine can sustain without
dropping frames.  Each second it looks at mpv's frame-drop counters and the
measured GPU render time (``vo-passes``) against the display's frame budget:

* frames dropped, or render time > 85 % of budget  -> step down a tier now
* render time < 40 % of budget for 15 s, no drops  -> try one tier up
* a tier that failed is "burned" for 60 s so we never oscillate.
"""
from __future__ import annotations

import time
from dataclasses import dataclass, field

# Ordered best -> fastest.  Values are mpv options.
TIERS: list[tuple[str, dict[str, object]]] = [
    ("Ultra", dict(scale="ewa_lanczossharp", cscale="ewa_lanczossharp", dscale="mitchell",
                   correct_downscaling=True, linear_downscaling=True, sigmoid_upscaling=True,
                   deband=True, hdr_compute_peak=True, dither_depth="auto")),
    ("High", dict(scale="spline36", cscale="spline36", dscale="mitchell",
                  correct_downscaling=True, linear_downscaling=True, sigmoid_upscaling=True,
                  deband=True, hdr_compute_peak=True, dither_depth="auto")),
    ("Balanced", dict(scale="spline36", cscale="bilinear", dscale="bilinear",
                      correct_downscaling=False, linear_downscaling=False, sigmoid_upscaling=False,
                      deband=False, hdr_compute_peak=True, dither_depth="auto")),
    ("Performance", dict(scale="bilinear", cscale="bilinear", dscale="bilinear",
                         correct_downscaling=False, linear_downscaling=False, sigmoid_upscaling=False,
                         deband=False, hdr_compute_peak=False, dither_depth="no")),
]
TIER_NAMES = [n for n, _ in TIERS]


@dataclass
class GovernorState:
    tier: int = 1                          # start at "High", promote when proven
    auto: bool = True
    last_drops: int = 0
    calm_since: float = field(default_factory=time.monotonic)
    burned: dict[int, float] = field(default_factory=dict)
    last_change: float = 0.0
    reason: str = "starting"


class Governor:
    DOWN_LOAD, UP_LOAD = 0.85, 0.40
    CALM_SECS, BURN_SECS, SETTLE_SECS = 15.0, 60.0, 2.0

    def __init__(self, start_tier: int = 1):
        self.s = GovernorState(tier=start_tier)

    @property
    def tier(self) -> int:
        return self.s.tier

    @property
    def name(self) -> str:
        return TIER_NAMES[self.s.tier]

    def set_manual(self, tier: int | None) -> None:
        if tier is None:
            self.s.auto = True
            self.s.reason = "auto"
        else:
            self.s.auto = False
            self.s.tier = max(0, min(tier, len(TIERS) - 1))
            self.s.reason = "manual"

    def reset_counters(self, drops: int = 0) -> None:
        self.s.last_drops = drops
        self.s.calm_since = time.monotonic()

    def step(self, drops: int, render_ms: float | None, budget_ms: float | None,
             playing: bool, now: float | None = None) -> int | None:
        """Feed one sample; returns the new tier index if it should change."""
        now = time.monotonic() if now is None else now
        new_drops = max(0, drops - self.s.last_drops)
        self.s.last_drops = drops
        if not self.s.auto or not playing:
            self.s.calm_since = now
            return None
        if now - self.s.last_change < self.SETTLE_SECS:
            return None
        load = (render_ms / budget_ms) if (render_ms and budget_ms) else None

        if (new_drops >= 2 or (load is not None and load > self.DOWN_LOAD)) and self.s.tier < len(TIERS) - 1:
            self.s.burned[self.s.tier] = now
            why = f"{new_drops} dropped" if new_drops >= 2 else f"GPU {load:.0%} of frame budget"
            return self._change(self.s.tier + 1, now, f"↓ {why}")
        if new_drops or (load is not None and load > self.UP_LOAD):
            self.s.calm_since = now
            return None
        target = self.s.tier - 1
        if (target >= 0 and now - self.s.calm_since >= self.CALM_SECS
                and now - self.s.burned.get(target, -1e9) >= self.BURN_SECS):
            return self._change(target, now, "↑ headroom" + (f" (GPU {load:.0%})" if load else ""))
        return None

    def _change(self, tier: int, now: float, reason: str) -> int:
        self.s.tier, self.s.last_change, self.s.calm_since, self.s.reason = tier, now, now, reason
        return tier

package com.anilili.data.model;

import p195W6.AbstractC5439f;

/* loaded from: classes3.dex */
public final class ScheduleDayCount {
    public static final int $stable = 0;
    private final boolean atLeast;
    private final int episodes;

    public ScheduleDayCount(int i8, boolean z8) {
        this.episodes = i8;
        this.atLeast = z8;
    }

    public static /* synthetic */ ScheduleDayCount copy$default(ScheduleDayCount scheduleDayCount, int i8, boolean z8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = scheduleDayCount.episodes;
        }
        if ((i9 & 2) != 0) {
            z8 = scheduleDayCount.atLeast;
        }
        return scheduleDayCount.copy(i8, z8);
    }

    public final int component1() {
        return this.episodes;
    }

    public final boolean component2() {
        return this.atLeast;
    }

    public final ScheduleDayCount copy(int i8, boolean z8) {
        return new ScheduleDayCount(i8, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScheduleDayCount)) {
            return false;
        }
        ScheduleDayCount scheduleDayCount = (ScheduleDayCount) obj;
        return this.episodes == scheduleDayCount.episodes && this.atLeast == scheduleDayCount.atLeast;
    }

    public final boolean getAtLeast() {
        return this.atLeast;
    }

    public final int getEpisodes() {
        return this.episodes;
    }

    public int hashCode() {
        return (this.episodes * 31) + (this.atLeast ? 1231 : 1237);
    }

    public String toString() {
        return "ScheduleDayCount(episodes=" + this.episodes + ", atLeast=" + this.atLeast + ")";
    }

    public /* synthetic */ ScheduleDayCount(int i8, boolean z8, int i9, AbstractC5439f abstractC5439f) {
        this(i8, (i9 & 2) != 0 ? false : z8);
    }
}

package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p195W6.AbstractC5439f;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class AnimeStat {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final int count;
    private final int episodesWatched;
    private final double meanScore;
    private final long minutesWatched;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return AnimeStat$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public AnimeStat() {
        this(0, 0, 0L, 0.0d, 15, (AbstractC5439f) null);
    }

    public static /* synthetic */ AnimeStat copy$default(AnimeStat animeStat, int i8, int i9, long j8, double d8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = animeStat.count;
        }
        if ((i10 & 2) != 0) {
            i9 = animeStat.episodesWatched;
        }
        if ((i10 & 4) != 0) {
            j8 = animeStat.minutesWatched;
        }
        if ((i10 & 8) != 0) {
            d8 = animeStat.meanScore;
        }
        double d9 = d8;
        return animeStat.copy(i8, i9, j8, d9);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(AnimeStat animeStat, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || animeStat.count != 0) {
            interfaceC11322b.mo16158r(0, animeStat.count, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || animeStat.episodesWatched != 0) {
            interfaceC11322b.mo16158r(1, animeStat.episodesWatched, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || animeStat.minutesWatched != 0) {
            interfaceC11322b.mo16147B(serialDescriptor, 2, animeStat.minutesWatched);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 3) && Double.compare(animeStat.meanScore, 0.0d) == 0) {
            return;
        }
        interfaceC11322b.mo16160v(serialDescriptor, 3, animeStat.meanScore);
    }

    public final int component1() {
        return this.count;
    }

    public final int component2() {
        return this.episodesWatched;
    }

    public final long component3() {
        return this.minutesWatched;
    }

    public final double component4() {
        return this.meanScore;
    }

    public final AnimeStat copy(int i8, int i9, long j8, double d8) {
        return new AnimeStat(i8, i9, j8, d8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimeStat)) {
            return false;
        }
        AnimeStat animeStat = (AnimeStat) obj;
        return this.count == animeStat.count && this.episodesWatched == animeStat.episodesWatched && this.minutesWatched == animeStat.minutesWatched && Double.compare(this.meanScore, animeStat.meanScore) == 0;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getEpisodesWatched() {
        return this.episodesWatched;
    }

    public final double getMeanScore() {
        return this.meanScore;
    }

    public final long getMinutesWatched() {
        return this.minutesWatched;
    }

    public int hashCode() {
        int i8 = ((this.count * 31) + this.episodesWatched) * 31;
        long j8 = this.minutesWatched;
        int i9 = (i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.meanScore);
        return i9 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public String toString() {
        int i8 = this.count;
        int i9 = this.episodesWatched;
        long j8 = this.minutesWatched;
        double d8 = this.meanScore;
        StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "AnimeStat(count=", ", episodesWatched=", ", minutesWatched=");
        m517r.append(j8);
        m517r.append(", meanScore=");
        m517r.append(d8);
        m517r.append(")");
        return m517r.toString();
    }

    public /* synthetic */ AnimeStat(int i8, int i9, int i10, long j8, double d8, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.count = 0;
        } else {
            this.count = i9;
        }
        if ((i8 & 2) == 0) {
            this.episodesWatched = 0;
        } else {
            this.episodesWatched = i10;
        }
        if ((i8 & 4) == 0) {
            this.minutesWatched = 0L;
        } else {
            this.minutesWatched = j8;
        }
        if ((i8 & 8) == 0) {
            this.meanScore = 0.0d;
        } else {
            this.meanScore = d8;
        }
    }

    public AnimeStat(int i8, int i9, long j8, double d8) {
        this.count = i8;
        this.episodesWatched = i9;
        this.minutesWatched = j8;
        this.meanScore = d8;
    }

    public /* synthetic */ AnimeStat(int i8, int i9, long j8, double d8, int i10, AbstractC5439f abstractC5439f) {
        this((i10 & 1) != 0 ? 0 : i8, (i10 & 2) != 0 ? 0 : i9, (i10 & 4) != 0 ? 0L : j8, (i10 & 8) != 0 ? 0.0d : d8);
    }
}

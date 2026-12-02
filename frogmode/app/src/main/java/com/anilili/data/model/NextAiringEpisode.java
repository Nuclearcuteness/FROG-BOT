package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;
import p414v7.C11567K;

/* loaded from: classes.dex */
public final class NextAiringEpisode {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final Long airingAt;
    private final Integer episode;
    private final Long timeUntilAiring;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return NextAiringEpisode$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public NextAiringEpisode() {
        this((Integer) null, (Long) null, (Long) null, 7, (AbstractC5439f) null);
    }

    public static /* synthetic */ NextAiringEpisode copy$default(NextAiringEpisode nextAiringEpisode, Integer num, Long l8, Long l9, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            num = nextAiringEpisode.episode;
        }
        if ((i8 & 2) != 0) {
            l8 = nextAiringEpisode.airingAt;
        }
        if ((i8 & 4) != 0) {
            l9 = nextAiringEpisode.timeUntilAiring;
        }
        return nextAiringEpisode.copy(num, l8, l9);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(NextAiringEpisode nextAiringEpisode, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || nextAiringEpisode.episode != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 0, C11561E.f49173a, nextAiringEpisode.episode);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || nextAiringEpisode.airingAt != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11567K.f49184a, nextAiringEpisode.airingAt);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 2) && nextAiringEpisode.timeUntilAiring == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 2, C11567K.f49184a, nextAiringEpisode.timeUntilAiring);
    }

    public final Integer component1() {
        return this.episode;
    }

    public final Long component2() {
        return this.airingAt;
    }

    public final Long component3() {
        return this.timeUntilAiring;
    }

    public final NextAiringEpisode copy(Integer num, Long l8, Long l9) {
        return new NextAiringEpisode(num, l8, l9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NextAiringEpisode)) {
            return false;
        }
        NextAiringEpisode nextAiringEpisode = (NextAiringEpisode) obj;
        return AbstractC5444k.m9023c(this.episode, nextAiringEpisode.episode) && AbstractC5444k.m9023c(this.airingAt, nextAiringEpisode.airingAt) && AbstractC5444k.m9023c(this.timeUntilAiring, nextAiringEpisode.timeUntilAiring);
    }

    public final Long getAiringAt() {
        return this.airingAt;
    }

    public final Integer getEpisode() {
        return this.episode;
    }

    public final Long getTimeUntilAiring() {
        return this.timeUntilAiring;
    }

    public int hashCode() {
        Integer num = this.episode;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l8 = this.airingAt;
        int hashCode2 = (hashCode + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.timeUntilAiring;
        return hashCode2 + (l9 != null ? l9.hashCode() : 0);
    }

    public String toString() {
        return "NextAiringEpisode(episode=" + this.episode + ", airingAt=" + this.airingAt + ", timeUntilAiring=" + this.timeUntilAiring + ")";
    }

    public /* synthetic */ NextAiringEpisode(int i8, Integer num, Long l8, Long l9, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.episode = null;
        } else {
            this.episode = num;
        }
        if ((i8 & 2) == 0) {
            this.airingAt = null;
        } else {
            this.airingAt = l8;
        }
        if ((i8 & 4) == 0) {
            this.timeUntilAiring = null;
        } else {
            this.timeUntilAiring = l9;
        }
    }

    public NextAiringEpisode(Integer num, Long l8, Long l9) {
        this.episode = num;
        this.airingAt = l8;
        this.timeUntilAiring = l9;
    }

    public /* synthetic */ NextAiringEpisode(Integer num, Long l8, Long l9, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : num, (i8 & 2) != 0 ? null : l8, (i8 & 4) != 0 ? null : l9);
    }
}

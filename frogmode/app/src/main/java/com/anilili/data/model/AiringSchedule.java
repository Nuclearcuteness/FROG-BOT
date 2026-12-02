package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes.dex */
public final class AiringSchedule {
    private final long airingAt;
    private final int episode;
    private final Media media;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return AiringSchedule$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public AiringSchedule() {
        this(0, 0L, (Media) null, 7, (AbstractC5439f) null);
    }

    public static /* synthetic */ AiringSchedule copy$default(AiringSchedule airingSchedule, int i8, long j8, Media media, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = airingSchedule.episode;
        }
        if ((i9 & 2) != 0) {
            j8 = airingSchedule.airingAt;
        }
        if ((i9 & 4) != 0) {
            media = airingSchedule.media;
        }
        return airingSchedule.copy(i8, j8, media);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(AiringSchedule airingSchedule, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || airingSchedule.episode != 0) {
            interfaceC11322b.mo16158r(0, airingSchedule.episode, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || airingSchedule.airingAt != 0) {
            interfaceC11322b.mo16147B(serialDescriptor, 1, airingSchedule.airingAt);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 2) && airingSchedule.media == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 2, Media$$serializer.INSTANCE, airingSchedule.media);
    }

    public final int component1() {
        return this.episode;
    }

    public final long component2() {
        return this.airingAt;
    }

    public final Media component3() {
        return this.media;
    }

    public final AiringSchedule copy(int i8, long j8, Media media) {
        return new AiringSchedule(i8, j8, media);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiringSchedule)) {
            return false;
        }
        AiringSchedule airingSchedule = (AiringSchedule) obj;
        return this.episode == airingSchedule.episode && this.airingAt == airingSchedule.airingAt && AbstractC5444k.m9023c(this.media, airingSchedule.media);
    }

    public final long getAiringAt() {
        return this.airingAt;
    }

    public final int getEpisode() {
        return this.episode;
    }

    public final Media getMedia() {
        return this.media;
    }

    public int hashCode() {
        int m12518l = (AbstractC7166j.m12518l(this.airingAt) + (this.episode * 31)) * 31;
        Media media = this.media;
        return m12518l + (media == null ? 0 : media.hashCode());
    }

    public String toString() {
        return "AiringSchedule(episode=" + this.episode + ", airingAt=" + this.airingAt + ", media=" + this.media + ")";
    }

    public /* synthetic */ AiringSchedule(int i8, int i9, long j8, Media media, AbstractC11581Z abstractC11581Z) {
        this.episode = (i8 & 1) == 0 ? 0 : i9;
        if ((i8 & 2) == 0) {
            this.airingAt = 0L;
        } else {
            this.airingAt = j8;
        }
        if ((i8 & 4) == 0) {
            this.media = null;
        } else {
            this.media = media;
        }
    }

    public AiringSchedule(int i8, long j8, Media media) {
        this.episode = i8;
        this.airingAt = j8;
        this.media = media;
    }

    public /* synthetic */ AiringSchedule(int i8, long j8, Media media, int i9, AbstractC5439f abstractC5439f) {
        this((i9 & 1) != 0 ? 0 : i8, (i9 & 2) != 0 ? 0L : j8, (i9 & 4) != 0 ? null : media);
    }
}

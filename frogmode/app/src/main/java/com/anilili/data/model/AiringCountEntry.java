package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class AiringCountEntry {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final long airingAt;
    private final AiringCountMedia media;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return AiringCountEntry$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public AiringCountEntry() {
        this(0L, (AiringCountMedia) null, 3, (AbstractC5439f) null);
    }

    public static /* synthetic */ AiringCountEntry copy$default(AiringCountEntry airingCountEntry, long j8, AiringCountMedia airingCountMedia, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            j8 = airingCountEntry.airingAt;
        }
        if ((i8 & 2) != 0) {
            airingCountMedia = airingCountEntry.media;
        }
        return airingCountEntry.copy(j8, airingCountMedia);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(AiringCountEntry airingCountEntry, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || airingCountEntry.airingAt != 0) {
            interfaceC11322b.mo16147B(serialDescriptor, 0, airingCountEntry.airingAt);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 1) && airingCountEntry.media == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 1, AiringCountMedia$$serializer.INSTANCE, airingCountEntry.media);
    }

    public final long component1() {
        return this.airingAt;
    }

    public final AiringCountMedia component2() {
        return this.media;
    }

    public final AiringCountEntry copy(long j8, AiringCountMedia airingCountMedia) {
        return new AiringCountEntry(j8, airingCountMedia);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiringCountEntry)) {
            return false;
        }
        AiringCountEntry airingCountEntry = (AiringCountEntry) obj;
        return this.airingAt == airingCountEntry.airingAt && AbstractC5444k.m9023c(this.media, airingCountEntry.media);
    }

    public final long getAiringAt() {
        return this.airingAt;
    }

    public final AiringCountMedia getMedia() {
        return this.media;
    }

    public int hashCode() {
        long j8 = this.airingAt;
        int i8 = ((int) (j8 ^ (j8 >>> 32))) * 31;
        AiringCountMedia airingCountMedia = this.media;
        return i8 + (airingCountMedia == null ? 0 : airingCountMedia.hashCode());
    }

    public String toString() {
        return "AiringCountEntry(airingAt=" + this.airingAt + ", media=" + this.media + ")";
    }

    public /* synthetic */ AiringCountEntry(int i8, long j8, AiringCountMedia airingCountMedia, AbstractC11581Z abstractC11581Z) {
        this.airingAt = (i8 & 1) == 0 ? 0L : j8;
        if ((i8 & 2) == 0) {
            this.media = null;
        } else {
            this.media = airingCountMedia;
        }
    }

    public AiringCountEntry(long j8, AiringCountMedia airingCountMedia) {
        this.airingAt = j8;
        this.media = airingCountMedia;
    }

    public /* synthetic */ AiringCountEntry(long j8, AiringCountMedia airingCountMedia, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? 0L : j8, (i8 & 2) != 0 ? null : airingCountMedia);
    }
}

package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class AiringCountMedia {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);

    /* renamed from: id */
    private final int f26540id;
    private final boolean isAdult;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return AiringCountMedia$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AiringCountMedia() {
        this(0, (boolean) (0 == true ? 1 : 0), 3, (AbstractC5439f) null);
    }

    public static /* synthetic */ AiringCountMedia copy$default(AiringCountMedia airingCountMedia, int i8, boolean z8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = airingCountMedia.f26540id;
        }
        if ((i9 & 2) != 0) {
            z8 = airingCountMedia.isAdult;
        }
        return airingCountMedia.copy(i8, z8);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(AiringCountMedia airingCountMedia, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || airingCountMedia.f26540id != 0) {
            interfaceC11322b.mo16158r(0, airingCountMedia.f26540id, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || airingCountMedia.isAdult) {
            interfaceC11322b.mo16148C(serialDescriptor, 1, airingCountMedia.isAdult);
        }
    }

    public final int component1() {
        return this.f26540id;
    }

    public final boolean component2() {
        return this.isAdult;
    }

    public final AiringCountMedia copy(int i8, boolean z8) {
        return new AiringCountMedia(i8, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiringCountMedia)) {
            return false;
        }
        AiringCountMedia airingCountMedia = (AiringCountMedia) obj;
        return this.f26540id == airingCountMedia.f26540id && this.isAdult == airingCountMedia.isAdult;
    }

    public final int getId() {
        return this.f26540id;
    }

    public int hashCode() {
        return (this.f26540id * 31) + (this.isAdult ? 1231 : 1237);
    }

    public final boolean isAdult() {
        return this.isAdult;
    }

    public String toString() {
        return "AiringCountMedia(id=" + this.f26540id + ", isAdult=" + this.isAdult + ")";
    }

    public /* synthetic */ AiringCountMedia(int i8, int i9, boolean z8, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.f26540id = 0;
        } else {
            this.f26540id = i9;
        }
        if ((i8 & 2) == 0) {
            this.isAdult = false;
        } else {
            this.isAdult = z8;
        }
    }

    public AiringCountMedia(int i8, boolean z8) {
        this.f26540id = i8;
        this.isAdult = z8;
    }

    public /* synthetic */ AiringCountMedia(int i8, boolean z8, int i9, AbstractC5439f abstractC5439f) {
        this((i9 & 1) != 0 ? 0 : i8, (i9 & 2) != 0 ? false : z8);
    }
}

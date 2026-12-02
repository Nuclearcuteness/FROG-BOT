package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p195W6.AbstractC5439f;
import p271f3.AbstractC7166j;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class AiringDayCount {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final int nonAdult;
    private final int total;
    private final boolean truncated;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return AiringDayCount$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public AiringDayCount() {
        this(0, 0, false, 7, (AbstractC5439f) null);
    }

    public static /* synthetic */ AiringDayCount copy$default(AiringDayCount airingDayCount, int i8, int i9, boolean z8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = airingDayCount.total;
        }
        if ((i10 & 2) != 0) {
            i9 = airingDayCount.nonAdult;
        }
        if ((i10 & 4) != 0) {
            z8 = airingDayCount.truncated;
        }
        return airingDayCount.copy(i8, i9, z8);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(AiringDayCount airingDayCount, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || airingDayCount.total != 0) {
            interfaceC11322b.mo16158r(0, airingDayCount.total, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || airingDayCount.nonAdult != 0) {
            interfaceC11322b.mo16158r(1, airingDayCount.nonAdult, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || airingDayCount.truncated) {
            interfaceC11322b.mo16148C(serialDescriptor, 2, airingDayCount.truncated);
        }
    }

    public final int component1() {
        return this.total;
    }

    public final int component2() {
        return this.nonAdult;
    }

    public final boolean component3() {
        return this.truncated;
    }

    public final AiringDayCount copy(int i8, int i9, boolean z8) {
        return new AiringDayCount(i8, i9, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiringDayCount)) {
            return false;
        }
        AiringDayCount airingDayCount = (AiringDayCount) obj;
        return this.total == airingDayCount.total && this.nonAdult == airingDayCount.nonAdult && this.truncated == airingDayCount.truncated;
    }

    public final int getNonAdult() {
        return this.nonAdult;
    }

    public final int getTotal() {
        return this.total;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }

    public int hashCode() {
        return (((this.total * 31) + this.nonAdult) * 31) + (this.truncated ? 1231 : 1237);
    }

    public String toString() {
        int i8 = this.total;
        int i9 = this.nonAdult;
        return AbstractC7166j.m12520n(")", AbstractC0203L.m517r(i8, i9, "AiringDayCount(total=", ", nonAdult=", ", truncated="), this.truncated);
    }

    public /* synthetic */ AiringDayCount(int i8, int i9, int i10, boolean z8, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.total = 0;
        } else {
            this.total = i9;
        }
        if ((i8 & 2) == 0) {
            this.nonAdult = 0;
        } else {
            this.nonAdult = i10;
        }
        if ((i8 & 4) == 0) {
            this.truncated = false;
        } else {
            this.truncated = z8;
        }
    }

    public AiringDayCount(int i8, int i9, boolean z8) {
        this.total = i8;
        this.nonAdult = i9;
        this.truncated = z8;
    }

    public /* synthetic */ AiringDayCount(int i8, int i9, boolean z8, int i10, AbstractC5439f abstractC5439f) {
        this((i10 & 1) != 0 ? 0 : i8, (i10 & 2) != 0 ? 0 : i9, (i10 & 4) != 0 ? false : z8);
    }
}

package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class GqlScheduleResponse {
    private final SchedulePageData data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return GqlScheduleResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GqlScheduleResponse() {
        this((SchedulePageData) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GqlScheduleResponse copy$default(GqlScheduleResponse gqlScheduleResponse, SchedulePageData schedulePageData, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            schedulePageData = gqlScheduleResponse.data;
        }
        return gqlScheduleResponse.copy(schedulePageData);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(GqlScheduleResponse gqlScheduleResponse, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && gqlScheduleResponse.data == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, SchedulePageData$$serializer.INSTANCE, gqlScheduleResponse.data);
    }

    public final SchedulePageData component1() {
        return this.data;
    }

    public final GqlScheduleResponse copy(SchedulePageData schedulePageData) {
        return new GqlScheduleResponse(schedulePageData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GqlScheduleResponse) && AbstractC5444k.m9023c(this.data, ((GqlScheduleResponse) obj).data);
    }

    public final SchedulePageData getData() {
        return this.data;
    }

    public int hashCode() {
        SchedulePageData schedulePageData = this.data;
        if (schedulePageData == null) {
            return 0;
        }
        return schedulePageData.hashCode();
    }

    public String toString() {
        return "GqlScheduleResponse(data=" + this.data + ")";
    }

    public /* synthetic */ GqlScheduleResponse(int i8, SchedulePageData schedulePageData, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.data = null;
        } else {
            this.data = schedulePageData;
        }
    }

    public GqlScheduleResponse(SchedulePageData schedulePageData) {
        this.data = schedulePageData;
    }

    public /* synthetic */ GqlScheduleResponse(SchedulePageData schedulePageData, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : schedulePageData);
    }
}

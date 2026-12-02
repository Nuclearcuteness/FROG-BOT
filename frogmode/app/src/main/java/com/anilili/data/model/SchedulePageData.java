package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class SchedulePageData {
    private final SchedulePage page;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return SchedulePageData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SchedulePageData() {
        this((SchedulePage) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ SchedulePageData copy$default(SchedulePageData schedulePageData, SchedulePage schedulePage, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            schedulePage = schedulePageData.page;
        }
        return schedulePageData.copy(schedulePage);
    }

    public static /* synthetic */ void getPage$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(SchedulePageData schedulePageData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && schedulePageData.page == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, SchedulePage$$serializer.INSTANCE, schedulePageData.page);
    }

    public final SchedulePage component1() {
        return this.page;
    }

    public final SchedulePageData copy(SchedulePage schedulePage) {
        return new SchedulePageData(schedulePage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SchedulePageData) && AbstractC5444k.m9023c(this.page, ((SchedulePageData) obj).page);
    }

    public final SchedulePage getPage() {
        return this.page;
    }

    public int hashCode() {
        SchedulePage schedulePage = this.page;
        if (schedulePage == null) {
            return 0;
        }
        return schedulePage.hashCode();
    }

    public String toString() {
        return "SchedulePageData(page=" + this.page + ")";
    }

    public /* synthetic */ SchedulePageData(int i8, SchedulePage schedulePage, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.page = null;
        } else {
            this.page = schedulePage;
        }
    }

    public SchedulePageData(SchedulePage schedulePage) {
        this.page = schedulePage;
    }

    public /* synthetic */ SchedulePageData(SchedulePage schedulePage, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : schedulePage);
    }
}

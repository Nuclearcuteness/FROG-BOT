package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class StudioPageData {
    private final StudioPage page;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return StudioPageData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StudioPageData() {
        this((StudioPage) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ StudioPageData copy$default(StudioPageData studioPageData, StudioPage studioPage, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            studioPage = studioPageData.page;
        }
        return studioPageData.copy(studioPage);
    }

    public static /* synthetic */ void getPage$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(StudioPageData studioPageData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && studioPageData.page == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, StudioPage$$serializer.INSTANCE, studioPageData.page);
    }

    public final StudioPage component1() {
        return this.page;
    }

    public final StudioPageData copy(StudioPage studioPage) {
        return new StudioPageData(studioPage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StudioPageData) && AbstractC5444k.m9023c(this.page, ((StudioPageData) obj).page);
    }

    public final StudioPage getPage() {
        return this.page;
    }

    public int hashCode() {
        StudioPage studioPage = this.page;
        if (studioPage == null) {
            return 0;
        }
        return studioPage.hashCode();
    }

    public String toString() {
        return "StudioPageData(page=" + this.page + ")";
    }

    public /* synthetic */ StudioPageData(int i8, StudioPage studioPage, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.page = null;
        } else {
            this.page = studioPage;
        }
    }

    public StudioPageData(StudioPage studioPage) {
        this.page = studioPage;
    }

    public /* synthetic */ StudioPageData(StudioPage studioPage, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : studioPage);
    }
}

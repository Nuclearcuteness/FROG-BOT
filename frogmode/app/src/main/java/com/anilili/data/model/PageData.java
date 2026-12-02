package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes3.dex */
public final class PageData {
    private final Page page;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return PageData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageData() {
        this((Page) null, 1, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ PageData copy$default(PageData pageData, Page page, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            page = pageData.page;
        }
        return pageData.copy(page);
    }

    public static /* synthetic */ void getPage$annotations() {
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(PageData pageData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0) && pageData.page == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 0, Page$$serializer.INSTANCE, pageData.page);
    }

    public final Page component1() {
        return this.page;
    }

    public final PageData copy(Page page) {
        return new PageData(page);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PageData) && AbstractC5444k.m9023c(this.page, ((PageData) obj).page);
    }

    public final Page getPage() {
        return this.page;
    }

    public int hashCode() {
        Page page = this.page;
        if (page == null) {
            return 0;
        }
        return page.hashCode();
    }

    public String toString() {
        return "PageData(page=" + this.page + ")";
    }

    public /* synthetic */ PageData(int i8, Page page, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.page = null;
        } else {
            this.page = page;
        }
    }

    public PageData(Page page) {
        this.page = page;
    }

    public /* synthetic */ PageData(Page page, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : page);
    }
}

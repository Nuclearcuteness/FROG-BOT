package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p039E4.C0863y;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p442z0.AbstractC12295c;

/* loaded from: classes.dex */
public final class Page {
    private final List<Media> media;
    private final PageInfo pageInfo;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0863y(13))};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return Page$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Page() {
        this((PageInfo) null, (List) (0 == true ? 1 : 0), 3, (AbstractC5439f) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(Media$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Page copy$default(Page page, PageInfo pageInfo, List list, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            pageInfo = page.pageInfo;
        }
        if ((i8 & 2) != 0) {
            list = page.media;
        }
        return page.copy(pageInfo, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001d, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r11.pageInfo, new com.anilili.data.model.PageInfo(0, 0, 0, false, 0, 31, (p195W6.AbstractC5439f) null)) == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void write$Self$app_mobileRelease(Page page, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        if (!interfaceC11322b.mo16156n(serialDescriptor, 0)) {
        }
        interfaceC11322b.mo16154i(serialDescriptor, 0, PageInfo$$serializer.INSTANCE, page.pageInfo);
        if (!interfaceC11322b.mo16156n(serialDescriptor, 1) && AbstractC5444k.m9023c(page.media, C1157z.f3959m)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 1, (KSerializer) interfaceC0908gArr[1].getValue(), page.media);
    }

    public final PageInfo component1() {
        return this.pageInfo;
    }

    public final List<Media> component2() {
        return this.media;
    }

    public final Page copy(PageInfo pageInfo, List<Media> list) {
        AbstractC5444k.m9028h(pageInfo, "pageInfo");
        AbstractC5444k.m9028h(list, "media");
        return new Page(pageInfo, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Page)) {
            return false;
        }
        Page page = (Page) obj;
        return AbstractC5444k.m9023c(this.pageInfo, page.pageInfo) && AbstractC5444k.m9023c(this.media, page.media);
    }

    public final List<Media> getMedia() {
        return this.media;
    }

    public final PageInfo getPageInfo() {
        return this.pageInfo;
    }

    public int hashCode() {
        return this.media.hashCode() + (this.pageInfo.hashCode() * 31);
    }

    public String toString() {
        return "Page(pageInfo=" + this.pageInfo + ", media=" + this.media + ")";
    }

    public /* synthetic */ Page(int i8, PageInfo pageInfo, List list, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.pageInfo = new PageInfo(0, 0, 0, false, 0, 31, (AbstractC5439f) null);
        } else {
            this.pageInfo = pageInfo;
        }
        if ((i8 & 2) == 0) {
            this.media = C1157z.f3959m;
        } else {
            this.media = list;
        }
    }

    public Page(PageInfo pageInfo, List<Media> list) {
        AbstractC5444k.m9028h(pageInfo, "pageInfo");
        AbstractC5444k.m9028h(list, "media");
        this.pageInfo = pageInfo;
        this.media = list;
    }

    public /* synthetic */ Page(PageInfo pageInfo, List list, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? new PageInfo(0, 0, 0, false, 0, 31, (AbstractC5439f) null) : pageInfo, (i8 & 2) != 0 ? C1157z.f3959m : list);
    }
}

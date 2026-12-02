package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class MediaPage {
    private final boolean hasNextPage;
    private final List<Media> items;
    private final int page;
    private final int total;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC0908g[] $childSerializers = {AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(2)), null, null, null};

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return MediaPage$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public /* synthetic */ MediaPage(int i8, List list, boolean z8, int i9, int i10, AbstractC11581Z abstractC11581Z) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, MediaPage$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.items = list;
        this.hasNextPage = z8;
        this.page = i9;
        if ((i8 & 8) == 0) {
            this.total = 0;
        } else {
            this.total = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(Media$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaPage copy$default(MediaPage mediaPage, List list, boolean z8, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = mediaPage.items;
        }
        if ((i10 & 2) != 0) {
            z8 = mediaPage.hasNextPage;
        }
        if ((i10 & 4) != 0) {
            i8 = mediaPage.page;
        }
        if ((i10 & 8) != 0) {
            i9 = mediaPage.total;
        }
        return mediaPage.copy(list, z8, i8, i9);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(MediaPage mediaPage, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        interfaceC11322b.mo16154i(serialDescriptor, 0, (KSerializer) $childSerializers[0].getValue(), mediaPage.items);
        interfaceC11322b.mo16148C(serialDescriptor, 1, mediaPage.hasNextPage);
        interfaceC11322b.mo16158r(2, mediaPage.page, serialDescriptor);
        if (!interfaceC11322b.mo16156n(serialDescriptor, 3) && mediaPage.total == 0) {
            return;
        }
        interfaceC11322b.mo16158r(3, mediaPage.total, serialDescriptor);
    }

    public final List<Media> component1() {
        return this.items;
    }

    public final boolean component2() {
        return this.hasNextPage;
    }

    public final int component3() {
        return this.page;
    }

    public final int component4() {
        return this.total;
    }

    public final MediaPage copy(List<Media> list, boolean z8, int i8, int i9) {
        AbstractC5444k.m9028h(list, "items");
        return new MediaPage(list, z8, i8, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaPage)) {
            return false;
        }
        MediaPage mediaPage = (MediaPage) obj;
        return AbstractC5444k.m9023c(this.items, mediaPage.items) && this.hasNextPage == mediaPage.hasNextPage && this.page == mediaPage.page && this.total == mediaPage.total;
    }

    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<Media> getItems() {
        return this.items;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((((this.items.hashCode() * 31) + (this.hasNextPage ? 1231 : 1237)) * 31) + this.page) * 31) + this.total;
    }

    public String toString() {
        return "MediaPage(items=" + this.items + ", hasNextPage=" + this.hasNextPage + ", page=" + this.page + ", total=" + this.total + ")";
    }

    public MediaPage(List<Media> list, boolean z8, int i8, int i9) {
        AbstractC5444k.m9028h(list, "items");
        this.items = list;
        this.hasNextPage = z8;
        this.page = i8;
        this.total = i9;
    }

    public /* synthetic */ MediaPage(List list, boolean z8, int i8, int i9, int i10, AbstractC5439f abstractC5439f) {
        this(list, z8, i8, (i10 & 8) != 0 ? 0 : i9);
    }
}

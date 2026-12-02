package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p195W6.AbstractC5439f;
import p395t2.AbstractC10980c;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes.dex */
public final class PageInfo {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final int currentPage;
    private final boolean hasNextPage;
    private final int lastPage;
    private final int perPage;
    private final int total;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return PageInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public PageInfo() {
        this(0, 0, 0, false, 0, 31, (AbstractC5439f) null);
    }

    public static /* synthetic */ PageInfo copy$default(PageInfo pageInfo, int i8, int i9, int i10, boolean z8, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i8 = pageInfo.total;
        }
        if ((i12 & 2) != 0) {
            i9 = pageInfo.currentPage;
        }
        if ((i12 & 4) != 0) {
            i10 = pageInfo.lastPage;
        }
        if ((i12 & 8) != 0) {
            z8 = pageInfo.hasNextPage;
        }
        if ((i12 & 16) != 0) {
            i11 = pageInfo.perPage;
        }
        int i13 = i11;
        int i14 = i10;
        return pageInfo.copy(i8, i9, i14, z8, i13);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(PageInfo pageInfo, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || pageInfo.total != 0) {
            interfaceC11322b.mo16158r(0, pageInfo.total, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || pageInfo.currentPage != 1) {
            interfaceC11322b.mo16158r(1, pageInfo.currentPage, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || pageInfo.lastPage != 1) {
            interfaceC11322b.mo16158r(2, pageInfo.lastPage, serialDescriptor);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 3) || pageInfo.hasNextPage) {
            interfaceC11322b.mo16148C(serialDescriptor, 3, pageInfo.hasNextPage);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 4) && pageInfo.perPage == 20) {
            return;
        }
        interfaceC11322b.mo16158r(4, pageInfo.perPage, serialDescriptor);
    }

    public final int component1() {
        return this.total;
    }

    public final int component2() {
        return this.currentPage;
    }

    public final int component3() {
        return this.lastPage;
    }

    public final boolean component4() {
        return this.hasNextPage;
    }

    public final int component5() {
        return this.perPage;
    }

    public final PageInfo copy(int i8, int i9, int i10, boolean z8, int i11) {
        return new PageInfo(i8, i9, i10, z8, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageInfo)) {
            return false;
        }
        PageInfo pageInfo = (PageInfo) obj;
        return this.total == pageInfo.total && this.currentPage == pageInfo.currentPage && this.lastPage == pageInfo.lastPage && this.hasNextPage == pageInfo.hasNextPage && this.perPage == pageInfo.perPage;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public final int getLastPage() {
        return this.lastPage;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return ((AbstractC10980c.m17930l(this.hasNextPage) + (((((this.total * 31) + this.currentPage) * 31) + this.lastPage) * 31)) * 31) + this.perPage;
    }

    public String toString() {
        int i8 = this.total;
        int i9 = this.currentPage;
        int i10 = this.lastPage;
        boolean z8 = this.hasNextPage;
        int i11 = this.perPage;
        StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "PageInfo(total=", ", currentPage=", ", lastPage=");
        m517r.append(i10);
        m517r.append(", hasNextPage=");
        m517r.append(z8);
        m517r.append(", perPage=");
        return AbstractC0203L.m514o(m517r, i11, ")");
    }

    public /* synthetic */ PageInfo(int i8, int i9, int i10, int i11, boolean z8, int i12, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.total = 0;
        } else {
            this.total = i9;
        }
        if ((i8 & 2) == 0) {
            this.currentPage = 1;
        } else {
            this.currentPage = i10;
        }
        if ((i8 & 4) == 0) {
            this.lastPage = 1;
        } else {
            this.lastPage = i11;
        }
        if ((i8 & 8) == 0) {
            this.hasNextPage = false;
        } else {
            this.hasNextPage = z8;
        }
        if ((i8 & 16) == 0) {
            this.perPage = 20;
        } else {
            this.perPage = i12;
        }
    }

    public PageInfo(int i8, int i9, int i10, boolean z8, int i11) {
        this.total = i8;
        this.currentPage = i9;
        this.lastPage = i10;
        this.hasNextPage = z8;
        this.perPage = i11;
    }

    public /* synthetic */ PageInfo(int i8, int i9, int i10, boolean z8, int i11, int i12, AbstractC5439f abstractC5439f) {
        this((i12 & 1) != 0 ? 0 : i8, (i12 & 2) != 0 ? 1 : i9, (i12 & 4) != 0 ? 1 : i10, (i12 & 8) != 0 ? false : z8, (i12 & 16) != 0 ? 20 : i11);
    }
}

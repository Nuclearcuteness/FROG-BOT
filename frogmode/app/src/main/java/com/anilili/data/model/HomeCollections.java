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
import p349o.AbstractC10303E;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11588d;
import p442z0.AbstractC12295c;

/* loaded from: classes.dex */
public final class HomeCollections {
    private static final InterfaceC0908g[] $childSerializers;
    private final List<Media> movies;
    private final List<Media> newest;
    private final List<Media> popular;
    private final List<Media> spotlight;
    private final List<Media> topRated;
    private final List<Media> upcoming;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return HomeCollections$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        $childSerializers = new InterfaceC0908g[]{AbstractC12295c.m19506A(enumC0909h, new C0863y(2)), AbstractC12295c.m19506A(enumC0909h, new C0863y(3)), AbstractC12295c.m19506A(enumC0909h, new C0863y(4)), AbstractC12295c.m19506A(enumC0909h, new C0863y(5)), AbstractC12295c.m19506A(enumC0909h, new C0863y(6)), AbstractC12295c.m19506A(enumC0909h, new C0863y(7))};
    }

    public HomeCollections() {
        this((List) null, (List) null, (List) null, (List) null, (List) null, (List) null, 63, (AbstractC5439f) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(Media$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new C11588d(Media$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new C11588d(Media$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new C11588d(Media$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new C11588d(Media$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new C11588d(Media$$serializer.INSTANCE, 0);
    }

    public static /* synthetic */ HomeCollections copy$default(HomeCollections homeCollections, List list, List list2, List list3, List list4, List list5, List list6, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = homeCollections.spotlight;
        }
        if ((i8 & 2) != 0) {
            list2 = homeCollections.newest;
        }
        if ((i8 & 4) != 0) {
            list3 = homeCollections.popular;
        }
        if ((i8 & 8) != 0) {
            list4 = homeCollections.movies;
        }
        if ((i8 & 16) != 0) {
            list5 = homeCollections.topRated;
        }
        if ((i8 & 32) != 0) {
            list6 = homeCollections.upcoming;
        }
        List list7 = list5;
        List list8 = list6;
        return homeCollections.copy(list, list2, list3, list4, list7, list8);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(HomeCollections homeCollections, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        boolean mo16156n = interfaceC11322b.mo16156n(serialDescriptor, 0);
        C1157z c1157z = C1157z.f3959m;
        if (mo16156n || !AbstractC5444k.m9023c(homeCollections.spotlight, c1157z)) {
            interfaceC11322b.mo16154i(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), homeCollections.spotlight);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || !AbstractC5444k.m9023c(homeCollections.newest, c1157z)) {
            interfaceC11322b.mo16154i(serialDescriptor, 1, (KSerializer) interfaceC0908gArr[1].getValue(), homeCollections.newest);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || !AbstractC5444k.m9023c(homeCollections.popular, c1157z)) {
            interfaceC11322b.mo16154i(serialDescriptor, 2, (KSerializer) interfaceC0908gArr[2].getValue(), homeCollections.popular);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 3) || !AbstractC5444k.m9023c(homeCollections.movies, c1157z)) {
            interfaceC11322b.mo16154i(serialDescriptor, 3, (KSerializer) interfaceC0908gArr[3].getValue(), homeCollections.movies);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 4) || !AbstractC5444k.m9023c(homeCollections.topRated, c1157z)) {
            interfaceC11322b.mo16154i(serialDescriptor, 4, (KSerializer) interfaceC0908gArr[4].getValue(), homeCollections.topRated);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 5) && AbstractC5444k.m9023c(homeCollections.upcoming, c1157z)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 5, (KSerializer) interfaceC0908gArr[5].getValue(), homeCollections.upcoming);
    }

    public final List<Media> component1() {
        return this.spotlight;
    }

    public final List<Media> component2() {
        return this.newest;
    }

    public final List<Media> component3() {
        return this.popular;
    }

    public final List<Media> component4() {
        return this.movies;
    }

    public final List<Media> component5() {
        return this.topRated;
    }

    public final List<Media> component6() {
        return this.upcoming;
    }

    public final HomeCollections copy(List<Media> list, List<Media> list2, List<Media> list3, List<Media> list4, List<Media> list5, List<Media> list6) {
        AbstractC5444k.m9028h(list, "spotlight");
        AbstractC5444k.m9028h(list2, "newest");
        AbstractC5444k.m9028h(list3, "popular");
        AbstractC5444k.m9028h(list4, "movies");
        AbstractC5444k.m9028h(list5, "topRated");
        AbstractC5444k.m9028h(list6, "upcoming");
        return new HomeCollections(list, list2, list3, list4, list5, list6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeCollections)) {
            return false;
        }
        HomeCollections homeCollections = (HomeCollections) obj;
        return AbstractC5444k.m9023c(this.spotlight, homeCollections.spotlight) && AbstractC5444k.m9023c(this.newest, homeCollections.newest) && AbstractC5444k.m9023c(this.popular, homeCollections.popular) && AbstractC5444k.m9023c(this.movies, homeCollections.movies) && AbstractC5444k.m9023c(this.topRated, homeCollections.topRated) && AbstractC5444k.m9023c(this.upcoming, homeCollections.upcoming);
    }

    public final List<Media> getMovies() {
        return this.movies;
    }

    public final List<Media> getNewest() {
        return this.newest;
    }

    public final List<Media> getPopular() {
        return this.popular;
    }

    public final List<Media> getSpotlight() {
        return this.spotlight;
    }

    public final List<Media> getTopRated() {
        return this.topRated;
    }

    public final List<Media> getUpcoming() {
        return this.upcoming;
    }

    public int hashCode() {
        return this.upcoming.hashCode() + AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(this.spotlight.hashCode() * 31, 31, this.newest), 31, this.popular), 31, this.movies), 31, this.topRated);
    }

    public String toString() {
        return "HomeCollections(spotlight=" + this.spotlight + ", newest=" + this.newest + ", popular=" + this.popular + ", movies=" + this.movies + ", topRated=" + this.topRated + ", upcoming=" + this.upcoming + ")";
    }

    public /* synthetic */ HomeCollections(int i8, List list, List list2, List list3, List list4, List list5, List list6, AbstractC11581Z abstractC11581Z) {
        int i9 = i8 & 1;
        C1157z c1157z = C1157z.f3959m;
        if (i9 == 0) {
            this.spotlight = c1157z;
        } else {
            this.spotlight = list;
        }
        if ((i8 & 2) == 0) {
            this.newest = c1157z;
        } else {
            this.newest = list2;
        }
        if ((i8 & 4) == 0) {
            this.popular = c1157z;
        } else {
            this.popular = list3;
        }
        if ((i8 & 8) == 0) {
            this.movies = c1157z;
        } else {
            this.movies = list4;
        }
        if ((i8 & 16) == 0) {
            this.topRated = c1157z;
        } else {
            this.topRated = list5;
        }
        if ((i8 & 32) == 0) {
            this.upcoming = c1157z;
        } else {
            this.upcoming = list6;
        }
    }

    public HomeCollections(List<Media> list, List<Media> list2, List<Media> list3, List<Media> list4, List<Media> list5, List<Media> list6) {
        AbstractC5444k.m9028h(list, "spotlight");
        AbstractC5444k.m9028h(list2, "newest");
        AbstractC5444k.m9028h(list3, "popular");
        AbstractC5444k.m9028h(list4, "movies");
        AbstractC5444k.m9028h(list5, "topRated");
        AbstractC5444k.m9028h(list6, "upcoming");
        this.spotlight = list;
        this.newest = list2;
        this.popular = list3;
        this.movies = list4;
        this.topRated = list5;
        this.upcoming = list6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ HomeCollections(List list, List list2, List list3, List list4, List list5, List list6, int i8, AbstractC5439f abstractC5439f) {
        this(r9 != 0 ? r0 : list, (i8 & 2) != 0 ? r0 : list2, (i8 & 4) != 0 ? r0 : list3, (i8 & 8) != 0 ? r0 : list4, (i8 & 16) != 0 ? r0 : list5, (i8 & 32) != 0 ? r0 : list6);
        int i9 = i8 & 1;
        C1157z c1157z = C1157z.f3959m;
    }
}

package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;

/* loaded from: classes.dex */
public final class HomeCollectionsData {
    private final Page movies;
    private final SchedulePage newest;
    private final Page popular;
    private final Page spotlight;
    private final Page topRated;
    private final Page upcoming;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return HomeCollectionsData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    public HomeCollectionsData() {
        this((Page) null, (SchedulePage) null, (Page) null, (Page) null, (Page) null, (Page) null, 63, (AbstractC5439f) null);
    }

    public static /* synthetic */ HomeCollectionsData copy$default(HomeCollectionsData homeCollectionsData, Page page, SchedulePage schedulePage, Page page2, Page page3, Page page4, Page page5, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            page = homeCollectionsData.spotlight;
        }
        if ((i8 & 2) != 0) {
            schedulePage = homeCollectionsData.newest;
        }
        if ((i8 & 4) != 0) {
            page2 = homeCollectionsData.popular;
        }
        if ((i8 & 8) != 0) {
            page3 = homeCollectionsData.movies;
        }
        if ((i8 & 16) != 0) {
            page4 = homeCollectionsData.topRated;
        }
        if ((i8 & 32) != 0) {
            page5 = homeCollectionsData.upcoming;
        }
        Page page6 = page4;
        Page page7 = page5;
        return homeCollectionsData.copy(page, schedulePage, page2, page3, page6, page7);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(HomeCollectionsData homeCollectionsData, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || homeCollectionsData.spotlight != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 0, Page$$serializer.INSTANCE, homeCollectionsData.spotlight);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || homeCollectionsData.newest != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, SchedulePage$$serializer.INSTANCE, homeCollectionsData.newest);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || homeCollectionsData.popular != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 2, Page$$serializer.INSTANCE, homeCollectionsData.popular);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 3) || homeCollectionsData.movies != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 3, Page$$serializer.INSTANCE, homeCollectionsData.movies);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 4) || homeCollectionsData.topRated != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 4, Page$$serializer.INSTANCE, homeCollectionsData.topRated);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 5) && homeCollectionsData.upcoming == null) {
            return;
        }
        interfaceC11322b.mo16150F(serialDescriptor, 5, Page$$serializer.INSTANCE, homeCollectionsData.upcoming);
    }

    public final Page component1() {
        return this.spotlight;
    }

    public final SchedulePage component2() {
        return this.newest;
    }

    public final Page component3() {
        return this.popular;
    }

    public final Page component4() {
        return this.movies;
    }

    public final Page component5() {
        return this.topRated;
    }

    public final Page component6() {
        return this.upcoming;
    }

    public final HomeCollectionsData copy(Page page, SchedulePage schedulePage, Page page2, Page page3, Page page4, Page page5) {
        return new HomeCollectionsData(page, schedulePage, page2, page3, page4, page5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeCollectionsData)) {
            return false;
        }
        HomeCollectionsData homeCollectionsData = (HomeCollectionsData) obj;
        return AbstractC5444k.m9023c(this.spotlight, homeCollectionsData.spotlight) && AbstractC5444k.m9023c(this.newest, homeCollectionsData.newest) && AbstractC5444k.m9023c(this.popular, homeCollectionsData.popular) && AbstractC5444k.m9023c(this.movies, homeCollectionsData.movies) && AbstractC5444k.m9023c(this.topRated, homeCollectionsData.topRated) && AbstractC5444k.m9023c(this.upcoming, homeCollectionsData.upcoming);
    }

    public final Page getMovies() {
        return this.movies;
    }

    public final SchedulePage getNewest() {
        return this.newest;
    }

    public final Page getPopular() {
        return this.popular;
    }

    public final Page getSpotlight() {
        return this.spotlight;
    }

    public final Page getTopRated() {
        return this.topRated;
    }

    public final Page getUpcoming() {
        return this.upcoming;
    }

    public int hashCode() {
        Page page = this.spotlight;
        int hashCode = (page == null ? 0 : page.hashCode()) * 31;
        SchedulePage schedulePage = this.newest;
        int hashCode2 = (hashCode + (schedulePage == null ? 0 : schedulePage.hashCode())) * 31;
        Page page2 = this.popular;
        int hashCode3 = (hashCode2 + (page2 == null ? 0 : page2.hashCode())) * 31;
        Page page3 = this.movies;
        int hashCode4 = (hashCode3 + (page3 == null ? 0 : page3.hashCode())) * 31;
        Page page4 = this.topRated;
        int hashCode5 = (hashCode4 + (page4 == null ? 0 : page4.hashCode())) * 31;
        Page page5 = this.upcoming;
        return hashCode5 + (page5 != null ? page5.hashCode() : 0);
    }

    public String toString() {
        return "HomeCollectionsData(spotlight=" + this.spotlight + ", newest=" + this.newest + ", popular=" + this.popular + ", movies=" + this.movies + ", topRated=" + this.topRated + ", upcoming=" + this.upcoming + ")";
    }

    public /* synthetic */ HomeCollectionsData(int i8, Page page, SchedulePage schedulePage, Page page2, Page page3, Page page4, Page page5, AbstractC11581Z abstractC11581Z) {
        if ((i8 & 1) == 0) {
            this.spotlight = null;
        } else {
            this.spotlight = page;
        }
        if ((i8 & 2) == 0) {
            this.newest = null;
        } else {
            this.newest = schedulePage;
        }
        if ((i8 & 4) == 0) {
            this.popular = null;
        } else {
            this.popular = page2;
        }
        if ((i8 & 8) == 0) {
            this.movies = null;
        } else {
            this.movies = page3;
        }
        if ((i8 & 16) == 0) {
            this.topRated = null;
        } else {
            this.topRated = page4;
        }
        if ((i8 & 32) == 0) {
            this.upcoming = null;
        } else {
            this.upcoming = page5;
        }
    }

    public HomeCollectionsData(Page page, SchedulePage schedulePage, Page page2, Page page3, Page page4, Page page5) {
        this.spotlight = page;
        this.newest = schedulePage;
        this.popular = page2;
        this.movies = page3;
        this.topRated = page4;
        this.upcoming = page5;
    }

    public /* synthetic */ HomeCollectionsData(Page page, SchedulePage schedulePage, Page page2, Page page3, Page page4, Page page5, int i8, AbstractC5439f abstractC5439f) {
        this((i8 & 1) != 0 ? null : page, (i8 & 2) != 0 ? null : schedulePage, (i8 & 4) != 0 ? null : page2, (i8 & 8) != 0 ? null : page3, (i8 & 16) != 0 ? null : page4, (i8 & 32) != 0 ? null : page5);
    }
}

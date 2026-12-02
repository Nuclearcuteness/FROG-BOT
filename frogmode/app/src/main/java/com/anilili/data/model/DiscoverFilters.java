package com.anilili.data.model;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p005A4.C0159g;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.AbstractC1148q;
import p050F6.C1120B;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;
import p414v7.C11588d;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class DiscoverFilters {
    private static final InterfaceC0908g[] $childSerializers;
    private final String country;
    private final boolean dubbedOnly;
    private final Integer episodesMax;
    private final Integer episodesMin;
    private final Set<String> excludedGenres;
    private final Set<String> excludedTags;
    private final String format;
    private final Set<String> genres;
    private final WatchedFilter hideWatched;
    private final Integer minimumScore;
    private final String query;
    private final String season;
    private final String sort;
    private final String source;
    private final String status;
    private final Integer studioId;
    private final String studioName;
    private final Set<String> tags;
    private final Integer year;
    private final Integer yearFrom;
    private final Integer yearTo;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return DiscoverFilters$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        $childSerializers = new InterfaceC0908g[]{null, AbstractC12295c.m19506A(enumC0909h, new C0159g(17)), AbstractC12295c.m19506A(enumC0909h, new C0159g(18)), AbstractC12295c.m19506A(enumC0909h, new C0159g(19)), AbstractC12295c.m19506A(enumC0909h, new C0159g(20)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, AbstractC12295c.m19506A(enumC0909h, new C0159g(21)), null};
    }

    public DiscoverFilters() {
        this((String) null, (Set) null, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, (String) null, 2097151, (AbstractC5439f) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(C11589d0.f49223a, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new C11588d(C11589d0.f49223a, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new C11588d(C11589d0.f49223a, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new C11588d(C11589d0.f49223a, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return WatchedFilter.Companion.serializer();
    }

    public static /* synthetic */ DiscoverFilters copy$default(DiscoverFilters discoverFilters, String str, Set set, Set set2, Set set3, Set set4, Integer num, String str2, Integer num2, String str3, Integer num3, Integer num4, String str4, String str5, String str6, String str7, Integer num5, Integer num6, Integer num7, boolean z8, WatchedFilter watchedFilter, String str8, int i8, Object obj) {
        String str9;
        WatchedFilter watchedFilter2;
        String str10 = (i8 & 1) != 0 ? discoverFilters.query : str;
        Set set5 = (i8 & 2) != 0 ? discoverFilters.genres : set;
        Set set6 = (i8 & 4) != 0 ? discoverFilters.tags : set2;
        Set set7 = (i8 & 8) != 0 ? discoverFilters.excludedGenres : set3;
        Set set8 = (i8 & 16) != 0 ? discoverFilters.excludedTags : set4;
        Integer num8 = (i8 & 32) != 0 ? discoverFilters.studioId : num;
        String str11 = (i8 & 64) != 0 ? discoverFilters.studioName : str2;
        Integer num9 = (i8 & 128) != 0 ? discoverFilters.year : num2;
        String str12 = (i8 & 256) != 0 ? discoverFilters.season : str3;
        Integer num10 = (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? discoverFilters.yearFrom : num3;
        Integer num11 = (i8 & 1024) != 0 ? discoverFilters.yearTo : num4;
        String str13 = (i8 & 2048) != 0 ? discoverFilters.status : str4;
        String str14 = (i8 & 4096) != 0 ? discoverFilters.format : str5;
        String str15 = (i8 & 8192) != 0 ? discoverFilters.country : str6;
        String str16 = str10;
        String str17 = (i8 & 16384) != 0 ? discoverFilters.source : str7;
        Integer num12 = (i8 & 32768) != 0 ? discoverFilters.episodesMin : num5;
        Integer num13 = (i8 & 65536) != 0 ? discoverFilters.episodesMax : num6;
        Integer num14 = (i8 & 131072) != 0 ? discoverFilters.minimumScore : num7;
        boolean z9 = (i8 & 262144) != 0 ? discoverFilters.dubbedOnly : z8;
        WatchedFilter watchedFilter3 = (i8 & 524288) != 0 ? discoverFilters.hideWatched : watchedFilter;
        if ((i8 & 1048576) != 0) {
            watchedFilter2 = watchedFilter3;
            str9 = discoverFilters.sort;
        } else {
            str9 = str8;
            watchedFilter2 = watchedFilter3;
        }
        return discoverFilters.copy(str16, set5, set6, set7, set8, num8, str11, num9, str12, num10, num11, str13, str14, str15, str17, num12, num13, num14, z9, watchedFilter2, str9);
    }

    public static final /* synthetic */ void write$Self$app_mobileRelease(DiscoverFilters discoverFilters, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        if (interfaceC11322b.mo16156n(serialDescriptor, 0) || !AbstractC5444k.m9023c(discoverFilters.query, "")) {
            interfaceC11322b.mo16149E(serialDescriptor, 0, discoverFilters.query);
        }
        boolean mo16156n = interfaceC11322b.mo16156n(serialDescriptor, 1);
        C1120B c1120b = C1120B.f3914m;
        if (mo16156n || !AbstractC5444k.m9023c(discoverFilters.genres, c1120b)) {
            interfaceC11322b.mo16154i(serialDescriptor, 1, (KSerializer) interfaceC0908gArr[1].getValue(), discoverFilters.genres);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 2) || !AbstractC5444k.m9023c(discoverFilters.tags, c1120b)) {
            interfaceC11322b.mo16154i(serialDescriptor, 2, (KSerializer) interfaceC0908gArr[2].getValue(), discoverFilters.tags);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 3) || !AbstractC5444k.m9023c(discoverFilters.excludedGenres, c1120b)) {
            interfaceC11322b.mo16154i(serialDescriptor, 3, (KSerializer) interfaceC0908gArr[3].getValue(), discoverFilters.excludedGenres);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 4) || !AbstractC5444k.m9023c(discoverFilters.excludedTags, c1120b)) {
            interfaceC11322b.mo16154i(serialDescriptor, 4, (KSerializer) interfaceC0908gArr[4].getValue(), discoverFilters.excludedTags);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 5) || discoverFilters.studioId != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 5, C11561E.f49173a, discoverFilters.studioId);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 6) || discoverFilters.studioName != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 6, C11589d0.f49223a, discoverFilters.studioName);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 7) || discoverFilters.year != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 7, C11561E.f49173a, discoverFilters.year);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 8) || discoverFilters.season != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 8, C11589d0.f49223a, discoverFilters.season);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 9) || discoverFilters.yearFrom != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 9, C11561E.f49173a, discoverFilters.yearFrom);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 10) || discoverFilters.yearTo != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 10, C11561E.f49173a, discoverFilters.yearTo);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 11) || discoverFilters.status != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 11, C11589d0.f49223a, discoverFilters.status);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 12) || discoverFilters.format != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 12, C11589d0.f49223a, discoverFilters.format);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 13) || discoverFilters.country != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 13, C11589d0.f49223a, discoverFilters.country);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 14) || discoverFilters.source != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 14, C11589d0.f49223a, discoverFilters.source);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 15) || discoverFilters.episodesMin != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 15, C11561E.f49173a, discoverFilters.episodesMin);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 16) || discoverFilters.episodesMax != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 16, C11561E.f49173a, discoverFilters.episodesMax);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 17) || discoverFilters.minimumScore != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 17, C11561E.f49173a, discoverFilters.minimumScore);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 18) || discoverFilters.dubbedOnly) {
            interfaceC11322b.mo16148C(serialDescriptor, 18, discoverFilters.dubbedOnly);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 19) || discoverFilters.hideWatched != WatchedFilter.OFF) {
            interfaceC11322b.mo16154i(serialDescriptor, 19, (KSerializer) interfaceC0908gArr[19].getValue(), discoverFilters.hideWatched);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 20) && AbstractC5444k.m9023c(discoverFilters.sort, "TRENDING_DESC")) {
            return;
        }
        interfaceC11322b.mo16149E(serialDescriptor, 20, discoverFilters.sort);
    }

    public final String component1() {
        return this.query;
    }

    public final Integer component10() {
        return this.yearFrom;
    }

    public final Integer component11() {
        return this.yearTo;
    }

    public final String component12() {
        return this.status;
    }

    public final String component13() {
        return this.format;
    }

    public final String component14() {
        return this.country;
    }

    public final String component15() {
        return this.source;
    }

    public final Integer component16() {
        return this.episodesMin;
    }

    public final Integer component17() {
        return this.episodesMax;
    }

    public final Integer component18() {
        return this.minimumScore;
    }

    public final boolean component19() {
        return this.dubbedOnly;
    }

    public final Set<String> component2() {
        return this.genres;
    }

    public final WatchedFilter component20() {
        return this.hideWatched;
    }

    public final String component21() {
        return this.sort;
    }

    public final Set<String> component3() {
        return this.tags;
    }

    public final Set<String> component4() {
        return this.excludedGenres;
    }

    public final Set<String> component5() {
        return this.excludedTags;
    }

    public final Integer component6() {
        return this.studioId;
    }

    public final String component7() {
        return this.studioName;
    }

    public final Integer component8() {
        return this.year;
    }

    public final String component9() {
        return this.season;
    }

    public final DiscoverFilters copy(String str, Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, Integer num, String str2, Integer num2, String str3, Integer num3, Integer num4, String str4, String str5, String str6, String str7, Integer num5, Integer num6, Integer num7, boolean z8, WatchedFilter watchedFilter, String str8) {
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(set, "genres");
        AbstractC5444k.m9028h(set2, "tags");
        AbstractC5444k.m9028h(set3, "excludedGenres");
        AbstractC5444k.m9028h(set4, "excludedTags");
        AbstractC5444k.m9028h(watchedFilter, "hideWatched");
        AbstractC5444k.m9028h(str8, "sort");
        return new DiscoverFilters(str, set, set2, set3, set4, num, str2, num2, str3, num3, num4, str4, str5, str6, str7, num5, num6, num7, z8, watchedFilter, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscoverFilters)) {
            return false;
        }
        DiscoverFilters discoverFilters = (DiscoverFilters) obj;
        return AbstractC5444k.m9023c(this.query, discoverFilters.query) && AbstractC5444k.m9023c(this.genres, discoverFilters.genres) && AbstractC5444k.m9023c(this.tags, discoverFilters.tags) && AbstractC5444k.m9023c(this.excludedGenres, discoverFilters.excludedGenres) && AbstractC5444k.m9023c(this.excludedTags, discoverFilters.excludedTags) && AbstractC5444k.m9023c(this.studioId, discoverFilters.studioId) && AbstractC5444k.m9023c(this.studioName, discoverFilters.studioName) && AbstractC5444k.m9023c(this.year, discoverFilters.year) && AbstractC5444k.m9023c(this.season, discoverFilters.season) && AbstractC5444k.m9023c(this.yearFrom, discoverFilters.yearFrom) && AbstractC5444k.m9023c(this.yearTo, discoverFilters.yearTo) && AbstractC5444k.m9023c(this.status, discoverFilters.status) && AbstractC5444k.m9023c(this.format, discoverFilters.format) && AbstractC5444k.m9023c(this.country, discoverFilters.country) && AbstractC5444k.m9023c(this.source, discoverFilters.source) && AbstractC5444k.m9023c(this.episodesMin, discoverFilters.episodesMin) && AbstractC5444k.m9023c(this.episodesMax, discoverFilters.episodesMax) && AbstractC5444k.m9023c(this.minimumScore, discoverFilters.minimumScore) && this.dubbedOnly == discoverFilters.dubbedOnly && this.hideWatched == discoverFilters.hideWatched && AbstractC5444k.m9023c(this.sort, discoverFilters.sort);
    }

    public final int getActiveCount() {
        int i8;
        int i9;
        int size = this.excludedTags.size() + this.excludedGenres.size() + this.tags.size() + this.genres.size();
        List m2345h0 = AbstractC1148q.m2345h0(this.studioId, this.year, this.season, this.status, this.format, this.country, this.source, this.minimumScore);
        if ((m2345h0 instanceof Collection) && m2345h0.isEmpty()) {
            i8 = 0;
        } else {
            Iterator it = m2345h0.iterator();
            i8 = 0;
            while (it.hasNext()) {
                if (it.next() != null && (i8 = i8 + 1) < 0) {
                    AbstractC1148q.m2352o0();
                    throw null;
                }
            }
        }
        int i10 = size + i8;
        Integer num = this.yearFrom;
        if (num == null) {
            num = this.yearTo;
        }
        Integer num2 = this.episodesMin;
        if (num2 == null) {
            num2 = this.episodesMax;
        }
        List m2345h02 = AbstractC1148q.m2345h0(num, num2);
        if ((m2345h02 instanceof Collection) && m2345h02.isEmpty()) {
            i9 = 0;
        } else {
            Iterator it2 = m2345h02.iterator();
            i9 = 0;
            while (it2.hasNext()) {
                if (((Integer) it2.next()) != null && (i9 = i9 + 1) < 0) {
                    AbstractC1148q.m2352o0();
                    throw null;
                }
            }
        }
        return i10 + i9 + (this.dubbedOnly ? 1 : 0) + (this.hideWatched != WatchedFilter.OFF ? 1 : 0);
    }

    public final String getCountry() {
        return this.country;
    }

    public final boolean getDubbedOnly() {
        return this.dubbedOnly;
    }

    public final Integer getEpisodesMax() {
        return this.episodesMax;
    }

    public final Integer getEpisodesMin() {
        return this.episodesMin;
    }

    public final Set<String> getExcludedGenres() {
        return this.excludedGenres;
    }

    public final Set<String> getExcludedTags() {
        return this.excludedTags;
    }

    public final String getFormat() {
        return this.format;
    }

    public final Set<String> getGenres() {
        return this.genres;
    }

    public final WatchedFilter getHideWatched() {
        return this.hideWatched;
    }

    public final Integer getMinimumScore() {
        return this.minimumScore;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getSeason() {
        return this.season;
    }

    public final String getSort() {
        return this.sort;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getStudioId() {
        return this.studioId;
    }

    public final String getStudioName() {
        return this.studioName;
    }

    public final Set<String> getTags() {
        return this.tags;
    }

    public final Integer getYear() {
        return this.year;
    }

    public final Integer getYearFrom() {
        return this.yearFrom;
    }

    public final Integer getYearTo() {
        return this.yearTo;
    }

    public int hashCode() {
        int hashCode = (this.excludedTags.hashCode() + ((this.excludedGenres.hashCode() + ((this.tags.hashCode() + ((this.genres.hashCode() + (this.query.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        Integer num = this.studioId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.studioName;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.year;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.season;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.yearFrom;
        int hashCode6 = (hashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.yearTo;
        int hashCode7 = (hashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.status;
        int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.format;
        int hashCode9 = (hashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.country;
        int hashCode10 = (hashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.source;
        int hashCode11 = (hashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num5 = this.episodesMin;
        int hashCode12 = (hashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.episodesMax;
        int hashCode13 = (hashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.minimumScore;
        return this.sort.hashCode() + ((this.hideWatched.hashCode() + ((((hashCode13 + (num7 != null ? num7.hashCode() : 0)) * 31) + (this.dubbedOnly ? 1231 : 1237)) * 31)) * 31);
    }

    public String toString() {
        String str = this.query;
        Set<String> set = this.genres;
        Set<String> set2 = this.tags;
        Set<String> set3 = this.excludedGenres;
        Set<String> set4 = this.excludedTags;
        Integer num = this.studioId;
        String str2 = this.studioName;
        Integer num2 = this.year;
        String str3 = this.season;
        Integer num3 = this.yearFrom;
        Integer num4 = this.yearTo;
        String str4 = this.status;
        String str5 = this.format;
        String str6 = this.country;
        String str7 = this.source;
        Integer num5 = this.episodesMin;
        Integer num6 = this.episodesMax;
        Integer num7 = this.minimumScore;
        boolean z8 = this.dubbedOnly;
        WatchedFilter watchedFilter = this.hideWatched;
        String str8 = this.sort;
        StringBuilder sb = new StringBuilder("DiscoverFilters(query=");
        sb.append(str);
        sb.append(", genres=");
        sb.append(set);
        sb.append(", tags=");
        sb.append(set2);
        sb.append(", excludedGenres=");
        sb.append(set3);
        sb.append(", excludedTags=");
        sb.append(set4);
        sb.append(", studioId=");
        sb.append(num);
        sb.append(", studioName=");
        sb.append(str2);
        sb.append(", year=");
        sb.append(num2);
        sb.append(", season=");
        sb.append(str3);
        sb.append(", yearFrom=");
        sb.append(num3);
        sb.append(", yearTo=");
        sb.append(num4);
        sb.append(", status=");
        sb.append(str4);
        sb.append(", format=");
        AbstractC0203L.m525z(sb, str5, ", country=", str6, ", source=");
        sb.append(str7);
        sb.append(", episodesMin=");
        sb.append(num5);
        sb.append(", episodesMax=");
        sb.append(num6);
        sb.append(", minimumScore=");
        sb.append(num7);
        sb.append(", dubbedOnly=");
        sb.append(z8);
        sb.append(", hideWatched=");
        sb.append(watchedFilter);
        sb.append(", sort=");
        return AbstractC5147m.m8448s(sb, str8, ")");
    }

    public /* synthetic */ DiscoverFilters(int i8, String str, Set set, Set set2, Set set3, Set set4, Integer num, String str2, Integer num2, String str3, Integer num3, Integer num4, String str4, String str5, String str6, String str7, Integer num5, Integer num6, Integer num7, boolean z8, WatchedFilter watchedFilter, String str8, AbstractC11581Z abstractC11581Z) {
        this.query = (i8 & 1) == 0 ? "" : str;
        int i9 = i8 & 2;
        C1120B c1120b = C1120B.f3914m;
        if (i9 == 0) {
            this.genres = c1120b;
        } else {
            this.genres = set;
        }
        if ((i8 & 4) == 0) {
            this.tags = c1120b;
        } else {
            this.tags = set2;
        }
        if ((i8 & 8) == 0) {
            this.excludedGenres = c1120b;
        } else {
            this.excludedGenres = set3;
        }
        if ((i8 & 16) == 0) {
            this.excludedTags = c1120b;
        } else {
            this.excludedTags = set4;
        }
        if ((i8 & 32) == 0) {
            this.studioId = null;
        } else {
            this.studioId = num;
        }
        if ((i8 & 64) == 0) {
            this.studioName = null;
        } else {
            this.studioName = str2;
        }
        if ((i8 & 128) == 0) {
            this.year = null;
        } else {
            this.year = num2;
        }
        if ((i8 & 256) == 0) {
            this.season = null;
        } else {
            this.season = str3;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.yearFrom = null;
        } else {
            this.yearFrom = num3;
        }
        if ((i8 & 1024) == 0) {
            this.yearTo = null;
        } else {
            this.yearTo = num4;
        }
        if ((i8 & 2048) == 0) {
            this.status = null;
        } else {
            this.status = str4;
        }
        if ((i8 & 4096) == 0) {
            this.format = null;
        } else {
            this.format = str5;
        }
        if ((i8 & 8192) == 0) {
            this.country = null;
        } else {
            this.country = str6;
        }
        if ((i8 & 16384) == 0) {
            this.source = null;
        } else {
            this.source = str7;
        }
        if ((32768 & i8) == 0) {
            this.episodesMin = null;
        } else {
            this.episodesMin = num5;
        }
        if ((65536 & i8) == 0) {
            this.episodesMax = null;
        } else {
            this.episodesMax = num6;
        }
        if ((131072 & i8) == 0) {
            this.minimumScore = null;
        } else {
            this.minimumScore = num7;
        }
        this.dubbedOnly = (262144 & i8) == 0 ? false : z8;
        this.hideWatched = (524288 & i8) == 0 ? WatchedFilter.OFF : watchedFilter;
        this.sort = (i8 & 1048576) == 0 ? "TRENDING_DESC" : str8;
    }

    public DiscoverFilters(String str, Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, Integer num, String str2, Integer num2, String str3, Integer num3, Integer num4, String str4, String str5, String str6, String str7, Integer num5, Integer num6, Integer num7, boolean z8, WatchedFilter watchedFilter, String str8) {
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(set, "genres");
        AbstractC5444k.m9028h(set2, "tags");
        AbstractC5444k.m9028h(set3, "excludedGenres");
        AbstractC5444k.m9028h(set4, "excludedTags");
        AbstractC5444k.m9028h(watchedFilter, "hideWatched");
        AbstractC5444k.m9028h(str8, "sort");
        this.query = str;
        this.genres = set;
        this.tags = set2;
        this.excludedGenres = set3;
        this.excludedTags = set4;
        this.studioId = num;
        this.studioName = str2;
        this.year = num2;
        this.season = str3;
        this.yearFrom = num3;
        this.yearTo = num4;
        this.status = str4;
        this.format = str5;
        this.country = str6;
        this.source = str7;
        this.episodesMin = num5;
        this.episodesMax = num6;
        this.minimumScore = num7;
        this.dubbedOnly = z8;
        this.hideWatched = watchedFilter;
        this.sort = str8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ DiscoverFilters(String str, Set set, Set set2, Set set3, Set set4, Integer num, String str2, Integer num2, String str3, Integer num3, Integer num4, String str4, String str5, String str6, String str7, Integer num5, Integer num6, Integer num7, boolean z8, WatchedFilter watchedFilter, String str8, int i8, AbstractC5439f abstractC5439f) {
        this(r1, r2 != 0 ? r3 : set, (i8 & 4) != 0 ? r3 : set2, (i8 & 8) != 0 ? r3 : set3, (i8 & 16) == 0 ? set4 : r3, (i8 & 32) != 0 ? null : num, (i8 & 64) != 0 ? null : str2, (i8 & 128) != 0 ? null : num2, (i8 & 256) != 0 ? null : str3, (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? null : num3, (i8 & 1024) != 0 ? null : num4, (i8 & 2048) != 0 ? null : str4, (i8 & 4096) != 0 ? null : str5, (i8 & 8192) != 0 ? null : str6, (i8 & 16384) != 0 ? null : str7, (i8 & 32768) != 0 ? null : num5, (i8 & 65536) != 0 ? null : num6, (i8 & 131072) != 0 ? null : num7, (i8 & 262144) != 0 ? false : z8, (i8 & 524288) != 0 ? WatchedFilter.OFF : watchedFilter, (i8 & 1048576) != 0 ? "TRENDING_DESC" : str8);
        String str9 = (i8 & 1) != 0 ? "" : str;
        int i9 = i8 & 2;
        Set set5 = C1120B.f3914m;
    }
}

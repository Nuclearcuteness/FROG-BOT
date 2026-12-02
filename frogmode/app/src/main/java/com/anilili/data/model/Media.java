package com.anilili.data.model;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p039E4.C0863y;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;
import p414v7.C11588d;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;

/* loaded from: classes.dex */
public final class Media {
    private static final InterfaceC0908g[] $childSerializers;
    private final Integer averageScore;
    private final String bannerImage;
    private final String countryOfOrigin;
    private final CoverImage coverImage;
    private final String description;
    private final Integer duration;
    private final FuzzyDate endDate;
    private final Integer episodes;
    private final Integer favourites;
    private final String format;
    private final List<String> genres;

    /* renamed from: id */
    private final int f26542id;
    private final Integer idMal;
    private final boolean isAdult;
    private final Integer meanScore;
    private final NextAiringEpisode nextAiringEpisode;
    private final Integer popularity;
    private final MediaRelationConnection relations;
    private final String season;
    private final Integer seasonYear;
    private final FuzzyDate startDate;
    private final String status;
    private final List<StreamingEpisode> streamingEpisodes;
    private final StudioConnection studios;
    private final List<MediaTag> tags;
    private final MediaTitle title;
    private final Trailer trailer;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return Media$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(AbstractC5439f abstractC5439f) {
            this();
        }
    }

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        $childSerializers = new InterfaceC0908g[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, AbstractC12295c.m19506A(enumC0909h, new C0863y(8)), AbstractC12295c.m19506A(enumC0909h, new C0863y(9)), null, null, null, null, null, null, AbstractC12295c.m19506A(enumC0909h, new C0863y(10))};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Media(int i8, int i9, Integer num, MediaTitle mediaTitle, String str, CoverImage coverImage, String str2, String str3, String str4, Integer num2, Integer num3, Integer num4, String str5, Integer num5, Integer num6, Integer num7, Integer num8, boolean z8, String str6, List list, List list2, StudioConnection studioConnection, NextAiringEpisode nextAiringEpisode, FuzzyDate fuzzyDate, FuzzyDate fuzzyDate2, Trailer trailer, MediaRelationConnection mediaRelationConnection, List list3, AbstractC11581Z abstractC11581Z) {
        List list4 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        int i10 = 1;
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, Media$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f26542id = i9;
        if ((i8 & 2) == 0) {
            this.idMal = null;
        } else {
            this.idMal = num;
        }
        if ((i8 & 4) == 0) {
            this.title = new MediaTitle((String) null, (String) null, (String) null, (String) null, 15, (AbstractC5439f) null);
        } else {
            this.title = mediaTitle;
        }
        if ((i8 & 8) == 0) {
            this.description = null;
        } else {
            this.description = str;
        }
        if ((i8 & 16) == 0) {
            this.coverImage = new CoverImage((String) null, (String) null, (String) null, 7, (AbstractC5439f) null);
        } else {
            this.coverImage = coverImage;
        }
        if ((i8 & 32) == 0) {
            this.bannerImage = null;
        } else {
            this.bannerImage = str2;
        }
        if ((i8 & 64) == 0) {
            this.format = null;
        } else {
            this.format = str3;
        }
        if ((i8 & 128) == 0) {
            this.season = null;
        } else {
            this.season = str4;
        }
        if ((i8 & 256) == 0) {
            this.seasonYear = null;
        } else {
            this.seasonYear = num2;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.episodes = null;
        } else {
            this.episodes = num3;
        }
        if ((i8 & 1024) == 0) {
            this.duration = null;
        } else {
            this.duration = num4;
        }
        if ((i8 & 2048) == 0) {
            this.status = null;
        } else {
            this.status = str5;
        }
        if ((i8 & 4096) == 0) {
            this.averageScore = null;
        } else {
            this.averageScore = num5;
        }
        if ((i8 & 8192) == 0) {
            this.meanScore = null;
        } else {
            this.meanScore = num6;
        }
        if ((i8 & 16384) == 0) {
            this.popularity = null;
        } else {
            this.popularity = num7;
        }
        if ((32768 & i8) == 0) {
            this.favourites = null;
        } else {
            this.favourites = num8;
        }
        this.isAdult = (65536 & i8) == 0 ? false : z8;
        if ((131072 & i8) == 0) {
            this.countryOfOrigin = null;
        } else {
            this.countryOfOrigin = str6;
        }
        int i11 = 262144 & i8;
        C1157z c1157z = C1157z.f3959m;
        if (i11 == 0) {
            this.genres = c1157z;
        } else {
            this.genres = list;
        }
        if ((524288 & i8) == 0) {
            this.tags = c1157z;
        } else {
            this.tags = list2;
        }
        this.studios = (1048576 & i8) == 0 ? new StudioConnection(list4, i10, (AbstractC5439f) (objArr3 == true ? 1 : 0)) : studioConnection;
        if ((2097152 & i8) == 0) {
            this.nextAiringEpisode = null;
        } else {
            this.nextAiringEpisode = nextAiringEpisode;
        }
        if ((4194304 & i8) == 0) {
            this.startDate = null;
        } else {
            this.startDate = fuzzyDate;
        }
        if ((8388608 & i8) == 0) {
            this.endDate = null;
        } else {
            this.endDate = fuzzyDate2;
        }
        if ((16777216 & i8) == 0) {
            this.trailer = null;
        } else {
            this.trailer = trailer;
        }
        this.relations = (33554432 & i8) == 0 ? new MediaRelationConnection((List) (objArr2 == true ? 1 : 0), i10, (AbstractC5439f) (objArr == true ? 1 : 0)) : mediaRelationConnection;
        if ((i8 & 67108864) == 0) {
            this.streamingEpisodes = c1157z;
        } else {
            this.streamingEpisodes = list3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new C11588d(C11589d0.f49223a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new C11588d(MediaTag$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new C11588d(StreamingEpisode$$serializer.INSTANCE, 0);
    }

    public static /* synthetic */ Media copy$default(Media media, int i8, Integer num, MediaTitle mediaTitle, String str, CoverImage coverImage, String str2, String str3, String str4, Integer num2, Integer num3, Integer num4, String str5, Integer num5, Integer num6, Integer num7, Integer num8, boolean z8, String str6, List list, List list2, StudioConnection studioConnection, NextAiringEpisode nextAiringEpisode, FuzzyDate fuzzyDate, FuzzyDate fuzzyDate2, Trailer trailer, MediaRelationConnection mediaRelationConnection, List list3, int i9, Object obj) {
        List list4;
        MediaRelationConnection mediaRelationConnection2;
        int i10 = (i9 & 1) != 0 ? media.f26542id : i8;
        Integer num9 = (i9 & 2) != 0 ? media.idMal : num;
        MediaTitle mediaTitle2 = (i9 & 4) != 0 ? media.title : mediaTitle;
        String str7 = (i9 & 8) != 0 ? media.description : str;
        CoverImage coverImage2 = (i9 & 16) != 0 ? media.coverImage : coverImage;
        String str8 = (i9 & 32) != 0 ? media.bannerImage : str2;
        String str9 = (i9 & 64) != 0 ? media.format : str3;
        String str10 = (i9 & 128) != 0 ? media.season : str4;
        Integer num10 = (i9 & 256) != 0 ? media.seasonYear : num2;
        Integer num11 = (i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? media.episodes : num3;
        Integer num12 = (i9 & 1024) != 0 ? media.duration : num4;
        String str11 = (i9 & 2048) != 0 ? media.status : str5;
        Integer num13 = (i9 & 4096) != 0 ? media.averageScore : num5;
        Integer num14 = (i9 & 8192) != 0 ? media.meanScore : num6;
        int i11 = i10;
        Integer num15 = (i9 & 16384) != 0 ? media.popularity : num7;
        Integer num16 = (i9 & 32768) != 0 ? media.favourites : num8;
        boolean z9 = (i9 & 65536) != 0 ? media.isAdult : z8;
        String str12 = (i9 & 131072) != 0 ? media.countryOfOrigin : str6;
        List list5 = (i9 & 262144) != 0 ? media.genres : list;
        List list6 = (i9 & 524288) != 0 ? media.tags : list2;
        StudioConnection studioConnection2 = (i9 & 1048576) != 0 ? media.studios : studioConnection;
        NextAiringEpisode nextAiringEpisode2 = (i9 & 2097152) != 0 ? media.nextAiringEpisode : nextAiringEpisode;
        FuzzyDate fuzzyDate3 = (i9 & 4194304) != 0 ? media.startDate : fuzzyDate;
        FuzzyDate fuzzyDate4 = (i9 & 8388608) != 0 ? media.endDate : fuzzyDate2;
        Trailer trailer2 = (i9 & 16777216) != 0 ? media.trailer : trailer;
        MediaRelationConnection mediaRelationConnection3 = (i9 & 33554432) != 0 ? media.relations : mediaRelationConnection;
        if ((i9 & 67108864) != 0) {
            mediaRelationConnection2 = mediaRelationConnection3;
            list4 = media.streamingEpisodes;
        } else {
            list4 = list3;
            mediaRelationConnection2 = mediaRelationConnection3;
        }
        return media.copy(i11, num9, mediaTitle2, str7, coverImage2, str8, str9, str10, num10, num11, num12, str11, num13, num14, num15, num16, z9, str12, list5, list6, studioConnection2, nextAiringEpisode2, fuzzyDate3, fuzzyDate4, trailer2, mediaRelationConnection2, list4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r11.coverImage, new com.anilili.data.model.CoverImage((java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 7, (p195W6.AbstractC5439f) null)) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r11.title, new com.anilili.data.model.MediaTitle((java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 15, (p195W6.AbstractC5439f) null)) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void write$Self$app_mobileRelease(Media media, InterfaceC11322b interfaceC11322b, SerialDescriptor serialDescriptor) {
        InterfaceC0908g[] interfaceC0908gArr = $childSerializers;
        interfaceC11322b.mo16158r(0, media.f26542id, serialDescriptor);
        int i8 = 1;
        if (interfaceC11322b.mo16156n(serialDescriptor, 1) || media.idMal != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 1, C11561E.f49173a, media.idMal);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 2)) {
        }
        interfaceC11322b.mo16154i(serialDescriptor, 2, MediaTitle$$serializer.INSTANCE, media.title);
        if (interfaceC11322b.mo16156n(serialDescriptor, 3) || media.description != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 3, C11589d0.f49223a, media.description);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 4)) {
        }
        interfaceC11322b.mo16154i(serialDescriptor, 4, CoverImage$$serializer.INSTANCE, media.coverImage);
        if (interfaceC11322b.mo16156n(serialDescriptor, 5) || media.bannerImage != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 5, C11589d0.f49223a, media.bannerImage);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 6) || media.format != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 6, C11589d0.f49223a, media.format);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 7) || media.season != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 7, C11589d0.f49223a, media.season);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 8) || media.seasonYear != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 8, C11561E.f49173a, media.seasonYear);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 9) || media.episodes != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 9, C11561E.f49173a, media.episodes);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 10) || media.duration != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 10, C11561E.f49173a, media.duration);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 11) || media.status != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 11, C11589d0.f49223a, media.status);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 12) || media.averageScore != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 12, C11561E.f49173a, media.averageScore);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 13) || media.meanScore != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 13, C11561E.f49173a, media.meanScore);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 14) || media.popularity != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 14, C11561E.f49173a, media.popularity);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 15) || media.favourites != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 15, C11561E.f49173a, media.favourites);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 16) || media.isAdult) {
            interfaceC11322b.mo16148C(serialDescriptor, 16, media.isAdult);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 17) || media.countryOfOrigin != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 17, C11589d0.f49223a, media.countryOfOrigin);
        }
        boolean mo16156n = interfaceC11322b.mo16156n(serialDescriptor, 18);
        C1157z c1157z = C1157z.f3959m;
        if (mo16156n || !AbstractC5444k.m9023c(media.genres, c1157z)) {
            interfaceC11322b.mo16154i(serialDescriptor, 18, (KSerializer) interfaceC0908gArr[18].getValue(), media.genres);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 19) || !AbstractC5444k.m9023c(media.tags, c1157z)) {
            interfaceC11322b.mo16154i(serialDescriptor, 19, (KSerializer) interfaceC0908gArr[19].getValue(), media.tags);
        }
        List list = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (interfaceC11322b.mo16156n(serialDescriptor, 20) || !AbstractC5444k.m9023c(media.studios, new StudioConnection(list, i8, (AbstractC5439f) (objArr3 == true ? 1 : 0)))) {
            interfaceC11322b.mo16154i(serialDescriptor, 20, StudioConnection$$serializer.INSTANCE, media.studios);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 21) || media.nextAiringEpisode != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 21, NextAiringEpisode$$serializer.INSTANCE, media.nextAiringEpisode);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 22) || media.startDate != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 22, FuzzyDate$$serializer.INSTANCE, media.startDate);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 23) || media.endDate != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 23, FuzzyDate$$serializer.INSTANCE, media.endDate);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 24) || media.trailer != null) {
            interfaceC11322b.mo16150F(serialDescriptor, 24, Trailer$$serializer.INSTANCE, media.trailer);
        }
        if (interfaceC11322b.mo16156n(serialDescriptor, 25) || !AbstractC5444k.m9023c(media.relations, new MediaRelationConnection((List) (objArr2 == true ? 1 : 0), i8, (AbstractC5439f) (objArr == true ? 1 : 0)))) {
            interfaceC11322b.mo16154i(serialDescriptor, 25, MediaRelationConnection$$serializer.INSTANCE, media.relations);
        }
        if (!interfaceC11322b.mo16156n(serialDescriptor, 26) && AbstractC5444k.m9023c(media.streamingEpisodes, c1157z)) {
            return;
        }
        interfaceC11322b.mo16154i(serialDescriptor, 26, (KSerializer) interfaceC0908gArr[26].getValue(), media.streamingEpisodes);
    }

    public final int component1() {
        return this.f26542id;
    }

    public final Integer component10() {
        return this.episodes;
    }

    public final Integer component11() {
        return this.duration;
    }

    public final String component12() {
        return this.status;
    }

    public final Integer component13() {
        return this.averageScore;
    }

    public final Integer component14() {
        return this.meanScore;
    }

    public final Integer component15() {
        return this.popularity;
    }

    public final Integer component16() {
        return this.favourites;
    }

    public final boolean component17() {
        return this.isAdult;
    }

    public final String component18() {
        return this.countryOfOrigin;
    }

    public final List<String> component19() {
        return this.genres;
    }

    public final Integer component2() {
        return this.idMal;
    }

    public final List<MediaTag> component20() {
        return this.tags;
    }

    public final StudioConnection component21() {
        return this.studios;
    }

    public final NextAiringEpisode component22() {
        return this.nextAiringEpisode;
    }

    public final FuzzyDate component23() {
        return this.startDate;
    }

    public final FuzzyDate component24() {
        return this.endDate;
    }

    public final Trailer component25() {
        return this.trailer;
    }

    public final MediaRelationConnection component26() {
        return this.relations;
    }

    public final List<StreamingEpisode> component27() {
        return this.streamingEpisodes;
    }

    public final MediaTitle component3() {
        return this.title;
    }

    public final String component4() {
        return this.description;
    }

    public final CoverImage component5() {
        return this.coverImage;
    }

    public final String component6() {
        return this.bannerImage;
    }

    public final String component7() {
        return this.format;
    }

    public final String component8() {
        return this.season;
    }

    public final Integer component9() {
        return this.seasonYear;
    }

    public final Media copy(int i8, Integer num, MediaTitle mediaTitle, String str, CoverImage coverImage, String str2, String str3, String str4, Integer num2, Integer num3, Integer num4, String str5, Integer num5, Integer num6, Integer num7, Integer num8, boolean z8, String str6, List<String> list, List<MediaTag> list2, StudioConnection studioConnection, NextAiringEpisode nextAiringEpisode, FuzzyDate fuzzyDate, FuzzyDate fuzzyDate2, Trailer trailer, MediaRelationConnection mediaRelationConnection, List<StreamingEpisode> list3) {
        AbstractC5444k.m9028h(mediaTitle, "title");
        AbstractC5444k.m9028h(coverImage, "coverImage");
        AbstractC5444k.m9028h(list, "genres");
        AbstractC5444k.m9028h(list2, "tags");
        AbstractC5444k.m9028h(studioConnection, "studios");
        AbstractC5444k.m9028h(mediaRelationConnection, "relations");
        AbstractC5444k.m9028h(list3, "streamingEpisodes");
        return new Media(i8, num, mediaTitle, str, coverImage, str2, str3, str4, num2, num3, num4, str5, num5, num6, num7, num8, z8, str6, list, list2, studioConnection, nextAiringEpisode, fuzzyDate, fuzzyDate2, trailer, mediaRelationConnection, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Media)) {
            return false;
        }
        Media media = (Media) obj;
        return this.f26542id == media.f26542id && AbstractC5444k.m9023c(this.idMal, media.idMal) && AbstractC5444k.m9023c(this.title, media.title) && AbstractC5444k.m9023c(this.description, media.description) && AbstractC5444k.m9023c(this.coverImage, media.coverImage) && AbstractC5444k.m9023c(this.bannerImage, media.bannerImage) && AbstractC5444k.m9023c(this.format, media.format) && AbstractC5444k.m9023c(this.season, media.season) && AbstractC5444k.m9023c(this.seasonYear, media.seasonYear) && AbstractC5444k.m9023c(this.episodes, media.episodes) && AbstractC5444k.m9023c(this.duration, media.duration) && AbstractC5444k.m9023c(this.status, media.status) && AbstractC5444k.m9023c(this.averageScore, media.averageScore) && AbstractC5444k.m9023c(this.meanScore, media.meanScore) && AbstractC5444k.m9023c(this.popularity, media.popularity) && AbstractC5444k.m9023c(this.favourites, media.favourites) && this.isAdult == media.isAdult && AbstractC5444k.m9023c(this.countryOfOrigin, media.countryOfOrigin) && AbstractC5444k.m9023c(this.genres, media.genres) && AbstractC5444k.m9023c(this.tags, media.tags) && AbstractC5444k.m9023c(this.studios, media.studios) && AbstractC5444k.m9023c(this.nextAiringEpisode, media.nextAiringEpisode) && AbstractC5444k.m9023c(this.startDate, media.startDate) && AbstractC5444k.m9023c(this.endDate, media.endDate) && AbstractC5444k.m9023c(this.trailer, media.trailer) && AbstractC5444k.m9023c(this.relations, media.relations) && AbstractC5444k.m9023c(this.streamingEpisodes, media.streamingEpisodes);
    }

    public final Integer getAiredEpisodes() {
        Integer episode;
        NextAiringEpisode nextAiringEpisode = this.nextAiringEpisode;
        if (nextAiringEpisode != null && (episode = nextAiringEpisode.getEpisode()) != null) {
            Integer valueOf = Integer.valueOf(episode.intValue() - 1);
            if (valueOf.intValue() > 0) {
                return valueOf;
            }
        }
        return null;
    }

    public final Integer getAverageScore() {
        return this.averageScore;
    }

    public final String getBannerImage() {
        return this.bannerImage;
    }

    public final String getCountryOfOrigin() {
        return this.countryOfOrigin;
    }

    public final CoverImage getCoverImage() {
        return this.coverImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final FuzzyDate getEndDate() {
        return this.endDate;
    }

    public final Integer getEpisodes() {
        return this.episodes;
    }

    public final Integer getFavourites() {
        return this.favourites;
    }

    public final String getFormat() {
        return this.format;
    }

    public final List<String> getGenres() {
        return this.genres;
    }

    public final String getHeroImage() {
        String str = this.bannerImage;
        if (str != null) {
            return str;
        }
        Trailer trailer = this.trailer;
        String thumbnail = trailer != null ? trailer.getThumbnail() : null;
        if (thumbnail != null) {
            return thumbnail;
        }
        String extraLarge = this.coverImage.getExtraLarge();
        return extraLarge == null ? this.coverImage.getBest() : extraLarge;
    }

    public final int getId() {
        return this.f26542id;
    }

    public final Integer getIdMal() {
        return this.idMal;
    }

    public final Integer getMeanScore() {
        return this.meanScore;
    }

    public final NextAiringEpisode getNextAiringEpisode() {
        return this.nextAiringEpisode;
    }

    public final Integer getPopularity() {
        return this.popularity;
    }

    public final MediaRelationConnection getRelations() {
        return this.relations;
    }

    public final String getSeason() {
        return this.season;
    }

    public final Integer getSeasonYear() {
        return this.seasonYear;
    }

    public final FuzzyDate getStartDate() {
        return this.startDate;
    }

    public final String getStatus() {
        return this.status;
    }

    public final List<StreamingEpisode> getStreamingEpisodes() {
        return this.streamingEpisodes;
    }

    public final StudioConnection getStudios() {
        return this.studios;
    }

    public final List<MediaTag> getTags() {
        return this.tags;
    }

    public final MediaTitle getTitle() {
        return this.title;
    }

    public final Trailer getTrailer() {
        return this.trailer;
    }

    public int hashCode() {
        int i8 = this.f26542id * 31;
        Integer num = this.idMal;
        int hashCode = (this.title.hashCode() + ((i8 + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        String str = this.description;
        int hashCode2 = (this.coverImage.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.bannerImage;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.format;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.season;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.seasonYear;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.episodes;
        int hashCode7 = (hashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.duration;
        int hashCode8 = (hashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.status;
        int hashCode9 = (hashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num5 = this.averageScore;
        int hashCode10 = (hashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.meanScore;
        int hashCode11 = (hashCode10 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.popularity;
        int hashCode12 = (hashCode11 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.favourites;
        int m17930l = (AbstractC10980c.m17930l(this.isAdult) + ((hashCode12 + (num8 == null ? 0 : num8.hashCode())) * 31)) * 31;
        String str6 = this.countryOfOrigin;
        int hashCode13 = (this.studios.hashCode() + AbstractC10303E.m16462p(AbstractC10303E.m16462p((m17930l + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.genres), 31, this.tags)) * 31;
        NextAiringEpisode nextAiringEpisode = this.nextAiringEpisode;
        int hashCode14 = (hashCode13 + (nextAiringEpisode == null ? 0 : nextAiringEpisode.hashCode())) * 31;
        FuzzyDate fuzzyDate = this.startDate;
        int hashCode15 = (hashCode14 + (fuzzyDate == null ? 0 : fuzzyDate.hashCode())) * 31;
        FuzzyDate fuzzyDate2 = this.endDate;
        int hashCode16 = (hashCode15 + (fuzzyDate2 == null ? 0 : fuzzyDate2.hashCode())) * 31;
        Trailer trailer = this.trailer;
        int hashCode17 = trailer != null ? trailer.hashCode() : 0;
        return this.streamingEpisodes.hashCode() + ((this.relations.hashCode() + ((hashCode16 + hashCode17) * 31)) * 31);
    }

    public final boolean isAdult() {
        return this.isAdult;
    }

    public String toString() {
        int i8 = this.f26542id;
        Integer num = this.idMal;
        MediaTitle mediaTitle = this.title;
        String str = this.description;
        CoverImage coverImage = this.coverImage;
        String str2 = this.bannerImage;
        String str3 = this.format;
        String str4 = this.season;
        Integer num2 = this.seasonYear;
        Integer num3 = this.episodes;
        Integer num4 = this.duration;
        String str5 = this.status;
        Integer num5 = this.averageScore;
        Integer num6 = this.meanScore;
        Integer num7 = this.popularity;
        Integer num8 = this.favourites;
        boolean z8 = this.isAdult;
        String str6 = this.countryOfOrigin;
        List<String> list = this.genres;
        List<MediaTag> list2 = this.tags;
        StudioConnection studioConnection = this.studios;
        NextAiringEpisode nextAiringEpisode = this.nextAiringEpisode;
        FuzzyDate fuzzyDate = this.startDate;
        FuzzyDate fuzzyDate2 = this.endDate;
        Trailer trailer = this.trailer;
        MediaRelationConnection mediaRelationConnection = this.relations;
        List<StreamingEpisode> list3 = this.streamingEpisodes;
        StringBuilder sb = new StringBuilder("Media(id=");
        sb.append(i8);
        sb.append(", idMal=");
        sb.append(num);
        sb.append(", title=");
        sb.append(mediaTitle);
        sb.append(", description=");
        sb.append(str);
        sb.append(", coverImage=");
        sb.append(coverImage);
        sb.append(", bannerImage=");
        sb.append(str2);
        sb.append(", format=");
        AbstractC0203L.m525z(sb, str3, ", season=", str4, ", seasonYear=");
        sb.append(num2);
        sb.append(", episodes=");
        sb.append(num3);
        sb.append(", duration=");
        sb.append(num4);
        sb.append(", status=");
        sb.append(str5);
        sb.append(", averageScore=");
        sb.append(num5);
        sb.append(", meanScore=");
        sb.append(num6);
        sb.append(", popularity=");
        sb.append(num7);
        sb.append(", favourites=");
        sb.append(num8);
        sb.append(", isAdult=");
        sb.append(z8);
        sb.append(", countryOfOrigin=");
        sb.append(str6);
        sb.append(", genres=");
        sb.append(list);
        sb.append(", tags=");
        sb.append(list2);
        sb.append(", studios=");
        sb.append(studioConnection);
        sb.append(", nextAiringEpisode=");
        sb.append(nextAiringEpisode);
        sb.append(", startDate=");
        sb.append(fuzzyDate);
        sb.append(", endDate=");
        sb.append(fuzzyDate2);
        sb.append(", trailer=");
        sb.append(trailer);
        sb.append(", relations=");
        sb.append(mediaRelationConnection);
        sb.append(", streamingEpisodes=");
        return AbstractC0165m.m379B(sb, list3, ")");
    }

    public Media(int i8, Integer num, MediaTitle mediaTitle, String str, CoverImage coverImage, String str2, String str3, String str4, Integer num2, Integer num3, Integer num4, String str5, Integer num5, Integer num6, Integer num7, Integer num8, boolean z8, String str6, List<String> list, List<MediaTag> list2, StudioConnection studioConnection, NextAiringEpisode nextAiringEpisode, FuzzyDate fuzzyDate, FuzzyDate fuzzyDate2, Trailer trailer, MediaRelationConnection mediaRelationConnection, List<StreamingEpisode> list3) {
        AbstractC5444k.m9028h(mediaTitle, "title");
        AbstractC5444k.m9028h(coverImage, "coverImage");
        AbstractC5444k.m9028h(list, "genres");
        AbstractC5444k.m9028h(list2, "tags");
        AbstractC5444k.m9028h(studioConnection, "studios");
        AbstractC5444k.m9028h(mediaRelationConnection, "relations");
        AbstractC5444k.m9028h(list3, "streamingEpisodes");
        this.f26542id = i8;
        this.idMal = num;
        this.title = mediaTitle;
        this.description = str;
        this.coverImage = coverImage;
        this.bannerImage = str2;
        this.format = str3;
        this.season = str4;
        this.seasonYear = num2;
        this.episodes = num3;
        this.duration = num4;
        this.status = str5;
        this.averageScore = num5;
        this.meanScore = num6;
        this.popularity = num7;
        this.favourites = num8;
        this.isAdult = z8;
        this.countryOfOrigin = str6;
        this.genres = list;
        this.tags = list2;
        this.studios = studioConnection;
        this.nextAiringEpisode = nextAiringEpisode;
        this.startDate = fuzzyDate;
        this.endDate = fuzzyDate2;
        this.trailer = trailer;
        this.relations = mediaRelationConnection;
        this.streamingEpisodes = list3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Media(int i8, Integer num, MediaTitle mediaTitle, String str, CoverImage coverImage, String str2, String str3, String str4, Integer num2, Integer num3, Integer num4, String str5, Integer num5, Integer num6, Integer num7, Integer num8, boolean z8, String str6, List list, List list2, StudioConnection studioConnection, NextAiringEpisode nextAiringEpisode, FuzzyDate fuzzyDate, FuzzyDate fuzzyDate2, Trailer trailer, MediaRelationConnection mediaRelationConnection, List list3, int i9, AbstractC5439f abstractC5439f) {
        this(i8, r28, r4, r3, r6, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r21, r29, r30, r22, r23, r24, r0, (i9 & 67108864) != 0 ? r20 : list3);
        Integer num9;
        StudioConnection studioConnection2;
        NextAiringEpisode nextAiringEpisode2;
        MediaRelationConnection mediaRelationConnection2;
        Integer num10 = (i9 & 2) != 0 ? null : num;
        MediaTitle mediaTitle2 = (i9 & 4) != 0 ? new MediaTitle((String) null, (String) null, (String) null, (String) null, 15, (AbstractC5439f) null) : mediaTitle;
        String str7 = (i9 & 8) != 0 ? null : str;
        CoverImage coverImage2 = (i9 & 16) != 0 ? new CoverImage((String) null, (String) null, (String) null, 7, (AbstractC5439f) null) : coverImage;
        String str8 = (i9 & 32) != 0 ? null : str2;
        String str9 = (i9 & 64) != 0 ? null : str3;
        String str10 = (i9 & 128) != 0 ? null : str4;
        Integer num11 = (i9 & 256) != 0 ? null : num2;
        Integer num12 = (i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? null : num3;
        Integer num13 = (i9 & 1024) != 0 ? null : num4;
        String str11 = (i9 & 2048) != 0 ? null : str5;
        Integer num14 = (i9 & 4096) != 0 ? null : num5;
        Integer num15 = (i9 & 8192) != 0 ? null : num6;
        Integer num16 = (i9 & 16384) != 0 ? null : num7;
        Integer num17 = (i9 & 32768) != 0 ? null : num8;
        boolean z9 = (i9 & 65536) != 0 ? false : z8;
        String str12 = (i9 & 131072) != 0 ? null : str6;
        int i10 = i9 & 262144;
        C1157z c1157z = C1157z.f3959m;
        List list4 = i10 != 0 ? c1157z : list;
        List list5 = (i9 & 524288) != 0 ? c1157z : list2;
        int i11 = 1;
        if ((i9 & 1048576) != 0) {
            num9 = num10;
            studioConnection2 = new StudioConnection((List) null, i11, (AbstractC5439f) (0 == true ? 1 : 0));
        } else {
            num9 = num10;
            studioConnection2 = studioConnection;
        }
        NextAiringEpisode nextAiringEpisode3 = (i9 & 2097152) != 0 ? null : nextAiringEpisode;
        FuzzyDate fuzzyDate3 = (i9 & 4194304) != 0 ? null : fuzzyDate;
        FuzzyDate fuzzyDate4 = (i9 & 8388608) != 0 ? null : fuzzyDate2;
        Trailer trailer2 = (i9 & 16777216) != 0 ? null : trailer;
        StudioConnection studioConnection3 = studioConnection2;
        if ((i9 & 33554432) != 0) {
            nextAiringEpisode2 = nextAiringEpisode3;
            mediaRelationConnection2 = new MediaRelationConnection((List) null, i11, (AbstractC5439f) (0 == true ? 1 : 0));
        } else {
            nextAiringEpisode2 = nextAiringEpisode3;
            mediaRelationConnection2 = mediaRelationConnection;
        }
    }
}

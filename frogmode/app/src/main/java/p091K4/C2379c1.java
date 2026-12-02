package p091K4;

import com.anilili.data.model.AiringCountEntry;
import com.anilili.data.model.AiringCountMedia;
import com.anilili.data.model.AiringCountPage;
import com.anilili.data.model.AiringDayCount;
import com.anilili.data.model.CustomListNamesSerializer;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.GqlAiringCountsResponse;
import com.anilili.data.model.GraphQLRequest;
import com.anilili.data.model.MediaPage;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.Serializable;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlinx.serialization.KSerializer;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p042E7.C0937j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p129P.AbstractC3488b;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p195W6.C5456w;
import p195W6.C5457x;
import p241b7.C6433e;
import p241b7.C6434f;
import p241b7.C6438j;
import p247c4.C6505n;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7050q;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7691l;
import p304j$.util.concurrent.ConcurrentHashMap;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p375q7.C10725c;
import p375q7.C10730h;
import p375q7.InterfaceC10727e;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p445z3.C12387i;
import p446z4.C12438e;
import p446z4.EnumC12436d;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12481b;

/* renamed from: K4.c1 */
/* loaded from: classes.dex */
public final class C2379c1 {

    /* renamed from: o */
    public static final Set f8572o = AbstractC1130L.m2244W("CURRENT", "REPEATING", "PLANNING", "PAUSED", "COMPLETED", "DROPPED");

    /* renamed from: p */
    public static final Set f8573p = AbstractC1130L.m2244W("MANGA", "NOVEL", "ONE_SHOT");

    /* renamed from: a */
    public final C12470D f8574a;

    /* renamed from: b */
    public final C11862s f8575b;

    /* renamed from: c */
    public final String f8576c = "https://graphql.anilist.co";

    /* renamed from: d */
    public final C12468B f8577d;

    /* renamed from: e */
    public final C10725c f8578e;

    /* renamed from: f */
    public final C10730h f8579f;

    /* renamed from: g */
    public long f8580g;

    /* renamed from: h */
    public volatile int f8581h;

    /* renamed from: i */
    public volatile long f8582i;

    /* renamed from: j */
    public volatile int f8583j;

    /* renamed from: k */
    public final ConcurrentHashMap f8584k;

    /* renamed from: l */
    public final String f8585l;

    /* renamed from: m */
    public final String f8586m;

    /* renamed from: n */
    public final String f8587n;

    public C2379c1(C12470D c12470d, C11862s c11862s) {
        this.f8574a = c12470d;
        this.f8575b = c11862s;
        Pattern pattern = C12468B.f52508d;
        this.f8577d = AbstractC12474H.m19727g("application/json; charset=utf-8");
        this.f8578e = new C10725c();
        this.f8579f = new C10730h(2);
        this.f8581h = Integer.MAX_VALUE;
        this.f8583j = 30;
        this.f8584k = new ConcurrentHashMap();
        this.f8585l = "id\nidMal\ntitle { romaji english native userPreferred }\ncoverImage { large extraLarge color }\nbannerImage\ntrailer { thumbnail }\nformat\nseason\nseasonYear\nepisodes\nduration\nstatus\naverageScore\npopularity\nisAdult\ncountryOfOrigin\ngenres\nstudios(isMain: true) { nodes { id name isAnimationStudio } }\nnextAiringEpisode { episode airingAt timeUntilAiring }\nstartDate { year month day }";
        this.f8586m = AbstractC7050q.m12378t0("\n        id\nidMal\ntitle { romaji english native userPreferred }\ncoverImage { large extraLarge color }\nbannerImage\ntrailer { thumbnail }\nformat\nseason\nseasonYear\nepisodes\nduration\nstatus\naverageScore\npopularity\nisAdult\ncountryOfOrigin\ngenres\nstudios(isMain: true) { nodes { id name isAnimationStudio } }\nnextAiringEpisode { episode airingAt timeUntilAiring }\nstartDate { year month day }\n        description(asHtml: false)\n    ");
        this.f8587n = AbstractC7050q.m12378t0("\n        id\n        idMal\n        title { romaji english native userPreferred }\n        description(asHtml: false)\n        coverImage { large extraLarge color }\n        bannerImage\n        format\n        season\n        seasonYear\n        episodes\n        duration\n        status\n        averageScore\n        meanScore\n        popularity\n        favourites\n        isAdult\n        countryOfOrigin\n        genres\n        tags { name rank isMediaSpoiler isGeneralSpoiler }\n        studios { nodes { id name isAnimationStudio } }\n        trailer { id site thumbnail }\n        nextAiringEpisode { episode airingAt timeUntilAiring }\n        startDate { year month day }\n        endDate { year month day }\n        streamingEpisodes { title thumbnail url site }\n        relations {\n          edges {\n            relationType\n            node { id\nidMal\ntitle { romaji english native userPreferred }\ncoverImage { large extraLarge color }\nbannerImage\ntrailer { thumbnail }\nformat\nseason\nseasonYear\nepisodes\nduration\nstatus\naverageScore\npopularity\nisAdult\ncountryOfOrigin\ngenres\nstudios(isMain: true) { nodes { id name isAnimationStudio } }\nnextAiringEpisode { episode airingAt timeUntilAiring }\nstartDate { year month day } }\n          }\n        }\n    ");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m4506a(C2379c1 c2379c1, List list, AbstractC3097c abstractC3097c) {
        C2630u0 c2630u0;
        int i8;
        List list2;
        KSerializer kSerializer;
        C11862s c11862s;
        Map<String, AiringCountPage> data;
        C6433e it;
        int i9;
        AiringDayCount airingDayCount;
        c2379c1.getClass();
        if (abstractC3097c instanceof C2630u0) {
            c2630u0 = (C2630u0) abstractC3097c;
            int i10 = c2630u0.f9445u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2630u0.f9445u = i10 - Integer.MIN_VALUE;
                Object obj = c2630u0.f9443s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2630u0.f9445u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    StringBuilder sb = new StringBuilder("query {\n");
                    int i11 = 0;
                    for (Object obj2 : list) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        C6438j c6438j = (C6438j) obj2;
                        sb.append("  d" + i11 + ": Page(page: 1, perPage: 50) { pageInfo { hasNextPage } ");
                        sb.append("airingSchedules(airingAt_greater: " + (c6438j.m11009a() - 1) + ", ");
                        sb.append("airingAt_lesser: " + (c6438j.m11010h() + 1) + ", sort: TIME) ");
                        sb.append("{ airingAt media { id isAdult } } }\n");
                        i11 = i12;
                    }
                    sb.append("}");
                    String sb2 = sb.toString();
                    KSerializer serializer = GqlAiringCountsResponse.Companion.serializer();
                    C11869z c11869z = new C11869z(new LinkedHashMap());
                    c2630u0.f9440p = list;
                    C11862s c11862s2 = c2379c1.f8575b;
                    c2630u0.f9441q = c11862s2;
                    c2630u0.f9442r = serializer;
                    c2630u0.f9445u = 1;
                    obj = c2379c1.m4516k(sb2, c11869z, false, c2630u0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    list2 = list;
                    kSerializer = serializer;
                    c11862s = c11862s2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kSerializer = c2630u0.f9442r;
                    c11862s = c2630u0.f9441q;
                    list2 = c2630u0.f9440p;
                    AbstractC4759u.m7881Y(obj);
                }
                data = ((GqlAiringCountsResponse) c11862s.m19038b((String) obj, kSerializer)).getData();
                if (data == null) {
                    data = C1119A.f3913m;
                }
                C6434f m2343f0 = AbstractC1148q.m2343f0(list2);
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2343f0, 10));
                it = m2343f0.iterator();
                while (it.f25940o) {
                    AiringCountPage airingCountPage = data.get("d" + it.mo2221a());
                    if (airingCountPage == null) {
                        airingDayCount = null;
                    } else {
                        List<AiringCountEntry> airingSchedules = airingCountPage.getAiringSchedules();
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : airingSchedules) {
                            AiringCountEntry airingCountEntry = (AiringCountEntry) obj3;
                            Long l8 = new Long(airingCountEntry.getAiringAt());
                            AiringCountMedia media = airingCountEntry.getMedia();
                            if (hashSet.add(new C0911j(l8, media != null ? new Integer(media.getId()) : null))) {
                                arrayList2.add(obj3);
                            }
                        }
                        int size = arrayList2.size();
                        if (arrayList2.isEmpty()) {
                            i9 = 0;
                        } else {
                            int size2 = arrayList2.size();
                            i9 = 0;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj4 = arrayList2.get(i13);
                                i13++;
                                AiringCountMedia media2 = ((AiringCountEntry) obj4).getMedia();
                                if (media2 == null || !media2.isAdult()) {
                                    i9++;
                                    if (i9 < 0) {
                                        AbstractC1148q.m2352o0();
                                        throw null;
                                    }
                                }
                            }
                        }
                        airingDayCount = new AiringDayCount(size, i9, airingCountPage.getPageInfo().getHasNextPage());
                    }
                    arrayList.add(airingDayCount);
                }
                return arrayList;
            }
        }
        c2630u0 = new C2630u0(c2379c1, abstractC3097c);
        Object obj5 = c2630u0.f9443s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2630u0.f9445u;
        if (i8 != 0) {
        }
        data = ((GqlAiringCountsResponse) c11862s.m19038b((String) obj5, kSerializer)).getData();
        if (data == null) {
        }
        C6434f m2343f02 = AbstractC1148q.m2343f0(list2);
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2343f02, 10));
        it = m2343f02.iterator();
        while (it.f25940o) {
        }
        return arrayList3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Integer] */
    /* renamed from: b */
    public static final void m4507b(C2379c1 c2379c1, String str, int i8) {
        AbstractC11857n abstractC11857n;
        AbstractC11857n abstractC11857n2;
        AbstractC11857n abstractC11857n3 = (AbstractC11857n) AbstractC11858o.m19053j(c2379c1.f8575b.m19040d(str)).get("data");
        Object m19051h = (abstractC11857n3 == null || (abstractC11857n = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n3).get("SaveMediaListEntry")) == null || (abstractC11857n2 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n).get("repeat")) == null) ? 0 : AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n2));
        if (m19051h != 0 && m19051h.intValue() == i8) {
            return;
        }
        if (m19051h == 0) {
            m19051h = "missing";
        }
        throw new IllegalStateException(("AniList confirmed repeat " + m19051h + " after requesting " + i8).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4508c(C2379c1 c2379c1, int i8, AbstractC3097c abstractC3097c) {
        C2700z0 c2700z0;
        int i9;
        C11862s c11862s;
        C11869z c11869z;
        AbstractC11857n abstractC11857n;
        Integer m19051h;
        int intValue;
        AbstractC11857n abstractC11857n2;
        String m19048e;
        List list;
        AbstractC11857n abstractC11857n3;
        if (abstractC3097c instanceof C2700z0) {
            c2700z0 = (C2700z0) abstractC3097c;
            int i10 = c2700z0.f9648r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2700z0.f9648r = i10 - Integer.MIN_VALUE;
                Object obj = c2700z0.f9646p;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c2700z0.f9648r;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C11837A c11837a = new C11837A();
                    AbstractC10108l.m16138q0(c11837a, "mediaId", new Integer(i8));
                    C11869z m19033a = c11837a.m19033a();
                    c2700z0.f9648r = 1;
                    obj = c2379c1.m4516k("query ($mediaId: Int) {\n  Media(id: $mediaId, type: ANIME) {\n    mediaListEntry { id status hiddenFromStatusLists customLists(asArray: true) }\n  }\n}", m19033a, true, c2700z0);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c11862s = c2379c1.f8575b;
                AbstractC11857n abstractC11857n4 = (AbstractC11857n) AbstractC11858o.m19053j(c11862s.m19040d((String) obj)).get("data");
                AbstractC11857n abstractC11857n5 = (abstractC11857n4 != null || (abstractC11857n3 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n4).get("Media")) == null) ? null : (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n3).get("mediaListEntry");
                c11869z = !(abstractC11857n5 instanceof C11869z) ? (C11869z) abstractC11857n5 : null;
                if (c11869z != null && (abstractC11857n = (AbstractC11857n) c11869z.get("id")) != null && (m19051h = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n))) != null) {
                    intValue = m19051h.intValue();
                    abstractC11857n2 = (AbstractC11857n) c11869z.get("status");
                    if (abstractC11857n2 != null && (m19048e = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n2))) != null) {
                        AbstractC11857n abstractC11857n6 = (AbstractC11857n) c11869z.get("customLists");
                        list = abstractC11857n6 != null ? (List) c11862s.m19037a(CustomListNamesSerializer.INSTANCE, abstractC11857n6) : null;
                        if (list == null) {
                            list = C1157z.f3959m;
                        }
                        AbstractC11857n abstractC11857n7 = (AbstractC11857n) c11869z.get("hiddenFromStatusLists");
                        return new C2602s0(intValue, m19048e, abstractC11857n7 == null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n7)), Boolean.TRUE) : false, list);
                    }
                }
                return null;
            }
        }
        c2700z0 = new C2700z0(c2379c1, abstractC3097c);
        Object obj3 = c2700z0.f9646p;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c2700z0.f9648r;
        if (i9 != 0) {
        }
        c11862s = c2379c1.f8575b;
        AbstractC11857n abstractC11857n42 = (AbstractC11857n) AbstractC11858o.m19053j(c11862s.m19040d((String) obj3)).get("data");
        if (abstractC11857n42 != null) {
        }
        if (!(abstractC11857n5 instanceof C11869z)) {
        }
        if (c11869z != null) {
            intValue = m19051h.intValue();
            abstractC11857n2 = (AbstractC11857n) c11869z.get("status");
            if (abstractC11857n2 != null) {
                AbstractC11857n abstractC11857n62 = (AbstractC11857n) c11869z.get("customLists");
                if (abstractC11857n62 != null) {
                }
                if (list == null) {
                }
                AbstractC11857n abstractC11857n72 = (AbstractC11857n) c11869z.get("hiddenFromStatusLists");
                return new C2602s0(intValue, m19048e, abstractC11857n72 == null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n72)), Boolean.TRUE) : false, list);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4509d(C2379c1 c2379c1, int i8, AbstractC3097c abstractC3097c) {
        C2106I0 c2106i0;
        int i9;
        C11869z c11869z;
        AbstractC11857n abstractC11857n;
        Integer m19051h;
        int intValue;
        AbstractC11857n abstractC11857n2;
        String m19048e;
        Integer m19051h2;
        Integer m19051h3;
        AbstractC11857n abstractC11857n3;
        if (abstractC3097c instanceof C2106I0) {
            c2106i0 = (C2106I0) abstractC3097c;
            int i10 = c2106i0.f7631r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2106i0.f7631r = i10 - Integer.MIN_VALUE;
                Object obj = c2106i0.f7629p;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c2106i0.f7631r;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C11837A c11837a = new C11837A();
                    AbstractC10108l.m16138q0(c11837a, "mediaId", new Integer(i8));
                    C11869z m19033a = c11837a.m19033a();
                    c2106i0.f7631r = 1;
                    obj = c2379c1.m4516k("query ($mediaId: Int) {\n  Media(id: $mediaId, type: ANIME) {\n    mediaListEntry {\n      id status progress repeat\n      startedAt { year month day } completedAt { year month day }\n    }\n  }\n}", m19033a, true, c2106i0);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                AbstractC11857n abstractC11857n4 = (AbstractC11857n) AbstractC11858o.m19053j(c2379c1.f8575b.m19040d((String) obj)).get("data");
                AbstractC11857n abstractC11857n5 = (abstractC11857n4 != null || (abstractC11857n3 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n4).get("Media")) == null) ? null : (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n3).get("mediaListEntry");
                c11869z = !(abstractC11857n5 instanceof C11869z) ? (C11869z) abstractC11857n5 : null;
                if (c11869z != null && (abstractC11857n = (AbstractC11857n) c11869z.get("id")) != null && (m19051h = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n))) != null) {
                    intValue = m19051h.intValue();
                    abstractC11857n2 = (AbstractC11857n) c11869z.get("status");
                    if (abstractC11857n2 != null && (m19048e = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n2))) != null) {
                        AbstractC11857n abstractC11857n6 = (AbstractC11857n) c11869z.get("progress");
                        int intValue2 = (abstractC11857n6 != null || (m19051h3 = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n6))) == null) ? 0 : m19051h3.intValue();
                        AbstractC11857n abstractC11857n7 = (AbstractC11857n) c11869z.get("repeat");
                        int intValue3 = (abstractC11857n7 != null || (m19051h2 = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n7))) == null) ? 0 : m19051h2.intValue();
                        Object obj3 = c11869z.get("startedAt");
                        C2568p8 m4383a = AbstractC2217Q.m4383a(!(obj3 instanceof C11869z) ? (C11869z) obj3 : null);
                        Object obj4 = c11869z.get("completedAt");
                        return new C2443g9(intValue, m19048e, intValue2, intValue3, m4383a, AbstractC2217Q.m4383a(obj4 instanceof C11869z ? (C11869z) obj4 : null));
                    }
                }
                return null;
            }
        }
        c2106i0 = new C2106I0(c2379c1, abstractC3097c);
        Object obj5 = c2106i0.f7629p;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c2106i0.f7631r;
        if (i9 != 0) {
        }
        AbstractC11857n abstractC11857n42 = (AbstractC11857n) AbstractC11858o.m19053j(c2379c1.f8575b.m19040d((String) obj5)).get("data");
        if (abstractC11857n42 != null) {
        }
        if (!(abstractC11857n5 instanceof C11869z)) {
        }
        if (c11869z != null) {
            intValue = m19051h.intValue();
            abstractC11857n2 = (AbstractC11857n) c11869z.get("status");
            if (abstractC11857n2 != null) {
                AbstractC11857n abstractC11857n62 = (AbstractC11857n) c11869z.get("progress");
                if (abstractC11857n62 != null) {
                }
                AbstractC11857n abstractC11857n72 = (AbstractC11857n) c11869z.get("repeat");
                if (abstractC11857n72 != null) {
                }
                Object obj32 = c11869z.get("startedAt");
                C2568p8 m4383a2 = AbstractC2217Q.m4383a(!(obj32 instanceof C11869z) ? (C11869z) obj32 : null);
                Object obj42 = c11869z.get("completedAt");
                return new C2443g9(intValue, m19048e, intValue2, intValue3, m4383a2, AbstractC2217Q.m4383a(obj42 instanceof C11869z ? (C11869z) obj42 : null));
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final Object m4510e(C2379c1 c2379c1, int i8, boolean z8, C2285V0 c2285v0) {
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16138q0(c11837a, "mediaId", new Integer(i8));
        AbstractC10108l.m16137p0(c11837a, "hidden", Boolean.valueOf(z8));
        Object m4516k = c2379c1.m4516k("mutation ($mediaId: Int, $hidden: Boolean) {\n  SaveMediaListEntry(mediaId: $mediaId, hiddenFromStatusLists: $hidden) { id }\n}", c11837a.m19033a(), true, c2285v0);
        return m4516k == EnumC2975a.f10724m ? m4516k : C0900B.f3255a;
    }

    /* renamed from: g */
    public static Object m4511g(C2379c1 c2379c1, String str, String str2, C2349a c2349a, int i8, boolean z8, AbstractC3103i abstractC3103i, int i9) {
        String str3;
        if ((i9 & 2) != 0) {
            str2 = null;
        }
        String str4 = (i9 & 4) != 0 ? null : "MOVIE";
        if ((i9 & 8) != 0) {
            c2349a = null;
        }
        String concat = str2 != null ? ", status: ".concat(str2) : "";
        if (c2349a != null) {
            str3 = ", season: " + c2349a.m4492a() + ", seasonYear: " + c2349a.m4493b();
        } else {
            str3 = "";
        }
        String concat2 = str4 != null ? ", format: ".concat(str4) : "";
        String str5 = z8 ? ", isAdult: false" : "";
        StringBuilder m519t = AbstractC0203L.m519t("\n            query ($page: Int, $perPage: Int) {\n              Page(page: $page, perPage: $perPage) {\n                pageInfo { hasNextPage currentPage }\n                media(type: ANIME, sort: [", str, "]", concat, concat2);
        m519t.append(str3);
        m519t.append(str5);
        m519t.append(") { ");
        m519t.append(c2379c1.f8585l);
        m519t.append(" }\n              }\n            }\n        ");
        String m12378t0 = AbstractC7050q.m12378t0(m519t.toString());
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16138q0(c11837a, "page", new Integer(i8));
        AbstractC10108l.m16138q0(c11837a, "perPage", new Integer(30));
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2176N0(c2379c1, m12378t0, c11837a.m19033a(), i8, null), abstractC3103i);
    }

    /* renamed from: i */
    public static /* synthetic */ Object m4512i(C2379c1 c2379c1, DiscoverFilters discoverFilters, int i8, boolean z8, Set set, Set set2, AbstractC3097c abstractC3097c, int i9) {
        int i10 = i9 & 16;
        C1120B c1120b = C1120B.f3914m;
        if (i10 != 0) {
            set = c1120b;
        }
        if ((i9 & 32) != 0) {
            set2 = c1120b;
        }
        return c2379c1.m4514h(discoverFilters, i8, 30, z8, set, set2, abstractC3097c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x004b, code lost:
    
        if (r4.m17199d(r2) == r3) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099 A[Catch: all -> 0x010a, TryCatch #0 {all -> 0x010a, blocks: (B:17:0x004f, B:21:0x0064, B:25:0x0071, B:38:0x0099, B:41:0x00a6, B:42:0x00aa, B:45:0x00b5), top: B:16:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4513f(AbstractC3097c abstractC3097c) {
        C2686y0 c2686y0;
        int i8;
        C10725c c10725c;
        long currentTimeMillis;
        int i9;
        long j8;
        int i10;
        long j9;
        long currentTimeMillis2;
        try {
            if (abstractC3097c instanceof C2686y0) {
                c2686y0 = (C2686y0) abstractC3097c;
                int i11 = c2686y0.f9618s;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c2686y0.f9618s = i11 - Integer.MIN_VALUE;
                    Object obj = c2686y0.f9616q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c2686y0.f9618s;
                    C0900B c0900b = C0900B.f3255a;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c10725c = this.f8578e;
                        c2686y0.f9615p = c10725c;
                        c2686y0.f9618s = 1;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            return c0900b;
                        }
                        c10725c = c2686y0.f9615p;
                        AbstractC4759u.m7881Y(obj);
                    }
                    currentTimeMillis = System.currentTimeMillis();
                    i9 = this.f8581h;
                    long j10 = this.f8582i;
                    j8 = this.f8580g;
                    i10 = this.f8583j;
                    long min = (i9 <= 0 || currentTimeMillis >= j10) ? currentTimeMillis : Math.min(j10, currentTimeMillis + 60000);
                    if (i10 < 1) {
                        i10 = 1;
                    }
                    long j11 = 100;
                    j9 = (60000 / i10) + 100;
                    if (j9 < 100) {
                        j11 = j9;
                    }
                    boolean z8 = currentTimeMillis >= j10;
                    if (i9 != Integer.MAX_VALUE && z8 && i9 <= 8) {
                        if (i9 > 0) {
                            long j12 = (j10 - currentTimeMillis) / i9;
                            if (j12 > 3000) {
                                j12 = 3000;
                            }
                            j11 = Math.max(j11, j12);
                        }
                        if (j8 > currentTimeMillis + 63000) {
                            j8 = currentTimeMillis;
                        }
                        long max = Math.max(min, j8);
                        Long valueOf = Long.valueOf(max);
                        Long valueOf2 = Long.valueOf(max + j11);
                        long longValue = valueOf.longValue();
                        this.f8580g = valueOf2.longValue();
                        c10725c.m17201f(null);
                        currentTimeMillis2 = longValue - System.currentTimeMillis();
                        if (currentTimeMillis2 > 0) {
                            if (currentTimeMillis2 >= 750) {
                                C3057n0 c3057n0 = C3057n0.f11008a;
                                int i12 = this.f8581h;
                                StringBuilder sb = new StringBuilder("AniList throttle waiting ");
                                sb.append(currentTimeMillis2);
                                sb.append("ms (remaining=");
                                sb.append(i12);
                                AbstractC10303E.m16442F(sb, ")", c3057n0);
                            }
                            c2686y0.f9615p = null;
                            c2686y0.f9618s = 2;
                            if (AbstractC7635F.m13231l(currentTimeMillis2, c2686y0) == enumC2975a) {
                                return enumC2975a;
                            }
                        }
                        return c0900b;
                    }
                    j11 = 100;
                    if (j8 > currentTimeMillis + 63000) {
                    }
                    long max2 = Math.max(min, j8);
                    Long valueOf3 = Long.valueOf(max2);
                    Long valueOf22 = Long.valueOf(max2 + j11);
                    long longValue2 = valueOf3.longValue();
                    this.f8580g = valueOf22.longValue();
                    c10725c.m17201f(null);
                    currentTimeMillis2 = longValue2 - System.currentTimeMillis();
                    if (currentTimeMillis2 > 0) {
                    }
                    return c0900b;
                }
            }
            currentTimeMillis = System.currentTimeMillis();
            i9 = this.f8581h;
            long j102 = this.f8582i;
            j8 = this.f8580g;
            i10 = this.f8583j;
            if (i9 <= 0) {
            }
            if (i10 < 1) {
            }
            long j112 = 100;
            j9 = (60000 / i10) + 100;
            if (j9 < 100) {
            }
            if (currentTimeMillis >= j102) {
            }
            if (i9 != Integer.MAX_VALUE) {
                if (i9 > 0) {
                }
                if (j8 > currentTimeMillis + 63000) {
                }
                long max22 = Math.max(min, j8);
                Long valueOf32 = Long.valueOf(max22);
                Long valueOf222 = Long.valueOf(max22 + j112);
                long longValue22 = valueOf32.longValue();
                this.f8580g = valueOf222.longValue();
                c10725c.m17201f(null);
                currentTimeMillis2 = longValue22 - System.currentTimeMillis();
                if (currentTimeMillis2 > 0) {
                }
                return c0900b;
            }
            j112 = 100;
            if (j8 > currentTimeMillis + 63000) {
            }
            long max222 = Math.max(min, j8);
            Long valueOf322 = Long.valueOf(max222);
            Long valueOf2222 = Long.valueOf(max222 + j112);
            long longValue222 = valueOf322.longValue();
            this.f8580g = valueOf2222.longValue();
            c10725c.m17201f(null);
            currentTimeMillis2 = longValue222 - System.currentTimeMillis();
            if (currentTimeMillis2 > 0) {
            }
            return c0900b;
        } catch (Throwable th) {
            c10725c.m17201f(null);
            throw th;
        }
        c2686y0 = new C2686y0(this, abstractC3097c);
        Object obj2 = c2686y0.f9616q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2686y0.f9618s;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x040a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x040b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x031e  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4514h(DiscoverFilters discoverFilters, int i8, int i9, boolean z8, Set set, Set set2, AbstractC3097c abstractC3097c) {
        C2022C0 c2022c0;
        Object obj;
        int i10;
        String m12378t0;
        int i11;
        int i12;
        boolean z9;
        Set set3;
        Set set4;
        DiscoverFilters discoverFilters2;
        List list;
        Object obj2;
        Integer studioId;
        Set set5;
        String obj3;
        Integer year;
        String season;
        Integer yearFrom;
        Integer yearTo;
        String status;
        String format;
        String country;
        String source;
        Integer episodesMin;
        Integer episodesMax;
        Integer minimumScore;
        List list2;
        if (abstractC3097c instanceof C2022C0) {
            c2022c0 = (C2022C0) abstractC3097c;
            int i13 = c2022c0.f7336y;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c2022c0.f7336y = i13 - Integer.MIN_VALUE;
                Object obj4 = c2022c0.f7334w;
                obj = EnumC2975a.f10724m;
                i10 = c2022c0.f7336y;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj4);
                    m12378t0 = AbstractC7050q.m12378t0("\n            query (\n              $search: String,\n              $page: Int,\n              $perPage: Int,\n              $genres: [String],\n              $tags: [String],\n              $excludedGenres: [String],\n              $excludedTags: [String],\n              $mediaIds: [Int],\n              $excludedIds: [Int],\n              $year: Int,\n              $season: MediaSeason,\n              $startedAfter: FuzzyDateInt,\n              $startedBefore: FuzzyDateInt,\n              $status: MediaStatus,\n              $format: MediaFormat,\n              $country: CountryCode,\n              $source: MediaSource,\n              $episodesMin: Int,\n              $episodesMax: Int,\n              $minimumScore: Int,\n              $sort: [MediaSort],\n              $isAdult: Boolean\n            ) {\n              Page(page: $page, perPage: $perPage) {\n                pageInfo { hasNextPage currentPage total }\n                media(\n                  search: $search,\n                  type: ANIME,\n                  genre_in: $genres,\n                  tag_in: $tags,\n                  genre_not_in: $excludedGenres,\n                  tag_not_in: $excludedTags,\n                  id_in: $mediaIds,\n                  id_not_in: $excludedIds,\n                  seasonYear: $year,\n                  season: $season,\n                  startDate_greater: $startedAfter,\n                  startDate_lesser: $startedBefore,\n                  status: $status,\n                  format: $format,\n                  countryOfOrigin: $country,\n                  source: $source,\n                  episodes_greater: $episodesMin,\n                  episodes_lesser: $episodesMax,\n                  averageScore_greater: $minimumScore,\n                  sort: $sort,\n                  isAdult: $isAdult\n                ) { " + this.f8585l + " }\n              }\n            }\n        ");
                    Integer studioId2 = discoverFilters.getStudioId();
                    if (studioId2 != null) {
                        if (studioId2.intValue() <= 0) {
                            studioId2 = null;
                        }
                        if (studioId2 != null) {
                            int intValue = studioId2.intValue();
                            c2022c0.f7327p = discoverFilters;
                            c2022c0.f7328q = set;
                            c2022c0.f7329r = set2;
                            c2022c0.f7330s = m12378t0;
                            i11 = i8;
                            c2022c0.f7331t = i11;
                            i12 = i9;
                            c2022c0.f7332u = i12;
                            z9 = z8;
                            c2022c0.f7333v = z9;
                            c2022c0.f7336y = 1;
                            Object m4515j = m4515j(intValue, c2022c0);
                            if (m4515j != obj) {
                                set3 = set;
                                discoverFilters2 = discoverFilters;
                                obj2 = m4515j;
                                set4 = set2;
                            }
                        }
                    }
                    i11 = i8;
                    i12 = i9;
                    z9 = z8;
                    set3 = set;
                    set4 = set2;
                    discoverFilters2 = discoverFilters;
                    list = null;
                    studioId = discoverFilters2.getStudioId();
                    C1157z c1157z = C1157z.f3959m;
                    if (studioId == null && ((list2 = list) == null || list2.isEmpty())) {
                        return new MediaPage((List) c1157z, false, i11, 0, 8, (AbstractC5439f) null);
                    }
                    AbstractC5444k.m9028h(set3, "dubbedIds");
                    if (discoverFilters2.getDubbedOnly()) {
                        if (list != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj5 : list) {
                                if (set3.contains(Integer.valueOf(((Number) obj5).intValue()))) {
                                    arrayList.add(obj5);
                                }
                            }
                            list = arrayList;
                            if (list == null && list.isEmpty()) {
                                return new MediaPage((List) c1157z, false, i11, 0, 8, (AbstractC5439f) null);
                            }
                            set5 = set4;
                            AbstractC5444k.m9028h(set5, "excludedIds");
                            C11837A c11837a = new C11837A();
                            obj3 = AbstractC7049p.m12333E1(discoverFilters2.getQuery()).toString();
                            if (obj3.length() <= 0) {
                                obj3 = null;
                            }
                            if (obj3 != null) {
                                AbstractC10108l.m16139r0(c11837a, "search", obj3);
                            }
                            AbstractC10108l.m16138q0(c11837a, "page", Integer.valueOf(i11));
                            AbstractC10108l.m16138q0(c11837a, "perPage", Integer.valueOf(i12));
                            if (z9) {
                                AbstractC10108l.m16137p0(c11837a, "isAdult", Boolean.FALSE);
                            }
                            if (!discoverFilters2.getGenres().isEmpty()) {
                                ArrayList arrayList2 = new ArrayList();
                                Iterator<T> it = discoverFilters2.getGenres().iterator();
                                while (it.hasNext()) {
                                    AbstractC11841E m19045b = AbstractC11858o.m19045b((String) it.next());
                                    AbstractC5444k.m9028h(m19045b, "element");
                                    arrayList2.add(m19045b);
                                }
                                c11837a.m19034b("genres", new C11849f(arrayList2));
                            }
                            if (!discoverFilters2.getTags().isEmpty()) {
                                ArrayList arrayList3 = new ArrayList();
                                Iterator<T> it2 = discoverFilters2.getTags().iterator();
                                while (it2.hasNext()) {
                                    AbstractC11841E m19045b2 = AbstractC11858o.m19045b((String) it2.next());
                                    AbstractC5444k.m9028h(m19045b2, "element");
                                    arrayList3.add(m19045b2);
                                }
                                c11837a.m19034b("tags", new C11849f(arrayList3));
                            }
                            if (!discoverFilters2.getExcludedGenres().isEmpty()) {
                                ArrayList arrayList4 = new ArrayList();
                                Iterator<T> it3 = discoverFilters2.getExcludedGenres().iterator();
                                while (it3.hasNext()) {
                                    AbstractC11841E m19045b3 = AbstractC11858o.m19045b((String) it3.next());
                                    AbstractC5444k.m9028h(m19045b3, "element");
                                    arrayList4.add(m19045b3);
                                }
                                c11837a.m19034b("excludedGenres", new C11849f(arrayList4));
                            }
                            if (!discoverFilters2.getExcludedTags().isEmpty()) {
                                ArrayList arrayList5 = new ArrayList();
                                Iterator<T> it4 = discoverFilters2.getExcludedTags().iterator();
                                while (it4.hasNext()) {
                                    AbstractC11841E m19045b4 = AbstractC11858o.m19045b((String) it4.next());
                                    AbstractC5444k.m9028h(m19045b4, "element");
                                    arrayList5.add(m19045b4);
                                }
                                c11837a.m19034b("excludedTags", new C11849f(arrayList5));
                            }
                            if (list != null) {
                                if (list.isEmpty()) {
                                    list = null;
                                }
                                if (list != null) {
                                    ArrayList arrayList6 = new ArrayList();
                                    Iterator it5 = list.iterator();
                                    while (it5.hasNext()) {
                                        AbstractC11841E m19044a = AbstractC11858o.m19044a((Number) it5.next());
                                        AbstractC5444k.m9028h(m19044a, "element");
                                        arrayList6.add(m19044a);
                                    }
                                    c11837a.m19034b("mediaIds", new C11849f(arrayList6));
                                }
                            }
                            if (!set5.isEmpty()) {
                                ArrayList arrayList7 = new ArrayList();
                                Iterator it6 = AbstractC1147p.m2323i1(set5).iterator();
                                while (it6.hasNext()) {
                                    AbstractC11841E m19044a2 = AbstractC11858o.m19044a((Number) it6.next());
                                    AbstractC5444k.m9028h(m19044a2, "element");
                                    arrayList7.add(m19044a2);
                                }
                                c11837a.m19034b("excludedIds", new C11849f(arrayList7));
                            }
                            year = discoverFilters2.getYear();
                            if (year != null) {
                                AbstractC10108l.m16138q0(c11837a, "year", Integer.valueOf(year.intValue()));
                            }
                            season = discoverFilters2.getSeason();
                            if (season != null) {
                                AbstractC10108l.m16139r0(c11837a, "season", season);
                            }
                            yearFrom = discoverFilters2.getYearFrom();
                            if (yearFrom != null) {
                                AbstractC10108l.m16138q0(c11837a, "startedAfter", Integer.valueOf(yearFrom.intValue() * 10000));
                            }
                            yearTo = discoverFilters2.getYearTo();
                            if (yearTo != null) {
                                AbstractC10108l.m16138q0(c11837a, "startedBefore", Integer.valueOf((yearTo.intValue() + 1) * 10000));
                            }
                            status = discoverFilters2.getStatus();
                            if (status != null) {
                                AbstractC10108l.m16139r0(c11837a, "status", status);
                            }
                            format = discoverFilters2.getFormat();
                            if (format != null) {
                                AbstractC10108l.m16139r0(c11837a, "format", format);
                            }
                            country = discoverFilters2.getCountry();
                            if (country != null) {
                                AbstractC10108l.m16139r0(c11837a, "country", country);
                            }
                            source = discoverFilters2.getSource();
                            if (source != null) {
                                AbstractC10108l.m16139r0(c11837a, "source", source);
                            }
                            episodesMin = discoverFilters2.getEpisodesMin();
                            if (episodesMin != null) {
                                int intValue2 = episodesMin.intValue() - 1;
                                if (intValue2 < 0) {
                                    intValue2 = 0;
                                }
                                AbstractC10108l.m16138q0(c11837a, "episodesMin", Integer.valueOf(intValue2));
                            }
                            episodesMax = discoverFilters2.getEpisodesMax();
                            if (episodesMax != null) {
                                AbstractC10108l.m16138q0(c11837a, "episodesMax", Integer.valueOf(episodesMax.intValue() + 1));
                            }
                            minimumScore = discoverFilters2.getMinimumScore();
                            if (minimumScore != null) {
                                int intValue3 = minimumScore.intValue() - 1;
                                AbstractC10108l.m16138q0(c11837a, "minimumScore", Integer.valueOf(intValue3 >= 0 ? intValue3 : 0));
                            }
                            ArrayList arrayList8 = new ArrayList();
                            AbstractC11841E m19045b5 = AbstractC11858o.m19045b(discoverFilters2.getSort());
                            AbstractC5444k.m9028h(m19045b5, "element");
                            arrayList8.add(m19045b5);
                            c11837a.m19034b("sort", new C11849f(arrayList8));
                            C11869z m19033a = c11837a.m19033a();
                            c2022c0.f7327p = null;
                            c2022c0.f7328q = null;
                            c2022c0.f7329r = null;
                            c2022c0.f7330s = null;
                            c2022c0.f7336y = 2;
                            Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2176N0(this, m12378t0, m19033a, i11, null), c2022c0);
                            return m13216H != obj ? obj : m13216H;
                        }
                        list = AbstractC1147p.m2332r1(set3);
                    }
                    if (list == null) {
                    }
                    set5 = set4;
                    AbstractC5444k.m9028h(set5, "excludedIds");
                    C11837A c11837a2 = new C11837A();
                    obj3 = AbstractC7049p.m12333E1(discoverFilters2.getQuery()).toString();
                    if (obj3.length() <= 0) {
                    }
                    if (obj3 != null) {
                    }
                    AbstractC10108l.m16138q0(c11837a2, "page", Integer.valueOf(i11));
                    AbstractC10108l.m16138q0(c11837a2, "perPage", Integer.valueOf(i12));
                    if (z9) {
                    }
                    if (!discoverFilters2.getGenres().isEmpty()) {
                    }
                    if (!discoverFilters2.getTags().isEmpty()) {
                    }
                    if (!discoverFilters2.getExcludedGenres().isEmpty()) {
                    }
                    if (!discoverFilters2.getExcludedTags().isEmpty()) {
                    }
                    if (list != null) {
                    }
                    if (!set5.isEmpty()) {
                    }
                    year = discoverFilters2.getYear();
                    if (year != null) {
                    }
                    season = discoverFilters2.getSeason();
                    if (season != null) {
                    }
                    yearFrom = discoverFilters2.getYearFrom();
                    if (yearFrom != null) {
                    }
                    yearTo = discoverFilters2.getYearTo();
                    if (yearTo != null) {
                    }
                    status = discoverFilters2.getStatus();
                    if (status != null) {
                    }
                    format = discoverFilters2.getFormat();
                    if (format != null) {
                    }
                    country = discoverFilters2.getCountry();
                    if (country != null) {
                    }
                    source = discoverFilters2.getSource();
                    if (source != null) {
                    }
                    episodesMin = discoverFilters2.getEpisodesMin();
                    if (episodesMin != null) {
                    }
                    episodesMax = discoverFilters2.getEpisodesMax();
                    if (episodesMax != null) {
                    }
                    minimumScore = discoverFilters2.getMinimumScore();
                    if (minimumScore != null) {
                    }
                    ArrayList arrayList82 = new ArrayList();
                    AbstractC11841E m19045b52 = AbstractC11858o.m19045b(discoverFilters2.getSort());
                    AbstractC5444k.m9028h(m19045b52, "element");
                    arrayList82.add(m19045b52);
                    c11837a2.m19034b("sort", new C11849f(arrayList82));
                    C11869z m19033a2 = c11837a2.m19033a();
                    c2022c0.f7327p = null;
                    c2022c0.f7328q = null;
                    c2022c0.f7329r = null;
                    c2022c0.f7330s = null;
                    c2022c0.f7336y = 2;
                    Object m13216H2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2176N0(this, m12378t0, m19033a2, i11, null), c2022c0);
                    if (m13216H2 != obj) {
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj4);
                        return obj4;
                    }
                    boolean z10 = c2022c0.f7333v;
                    int i14 = c2022c0.f7332u;
                    int i15 = c2022c0.f7331t;
                    m12378t0 = c2022c0.f7330s;
                    Set set6 = c2022c0.f7329r;
                    set3 = c2022c0.f7328q;
                    discoverFilters2 = c2022c0.f7327p;
                    AbstractC4759u.m7881Y(obj4);
                    obj2 = obj4;
                    set4 = set6;
                    z9 = z10;
                    i12 = i14;
                    i11 = i15;
                }
                list = (List) obj2;
                studioId = discoverFilters2.getStudioId();
                C1157z c1157z2 = C1157z.f3959m;
                if (studioId == null) {
                }
                AbstractC5444k.m9028h(set3, "dubbedIds");
                if (discoverFilters2.getDubbedOnly()) {
                }
                if (list == null) {
                }
                set5 = set4;
                AbstractC5444k.m9028h(set5, "excludedIds");
                C11837A c11837a22 = new C11837A();
                obj3 = AbstractC7049p.m12333E1(discoverFilters2.getQuery()).toString();
                if (obj3.length() <= 0) {
                }
                if (obj3 != null) {
                }
                AbstractC10108l.m16138q0(c11837a22, "page", Integer.valueOf(i11));
                AbstractC10108l.m16138q0(c11837a22, "perPage", Integer.valueOf(i12));
                if (z9) {
                }
                if (!discoverFilters2.getGenres().isEmpty()) {
                }
                if (!discoverFilters2.getTags().isEmpty()) {
                }
                if (!discoverFilters2.getExcludedGenres().isEmpty()) {
                }
                if (!discoverFilters2.getExcludedTags().isEmpty()) {
                }
                if (list != null) {
                }
                if (!set5.isEmpty()) {
                }
                year = discoverFilters2.getYear();
                if (year != null) {
                }
                season = discoverFilters2.getSeason();
                if (season != null) {
                }
                yearFrom = discoverFilters2.getYearFrom();
                if (yearFrom != null) {
                }
                yearTo = discoverFilters2.getYearTo();
                if (yearTo != null) {
                }
                status = discoverFilters2.getStatus();
                if (status != null) {
                }
                format = discoverFilters2.getFormat();
                if (format != null) {
                }
                country = discoverFilters2.getCountry();
                if (country != null) {
                }
                source = discoverFilters2.getSource();
                if (source != null) {
                }
                episodesMin = discoverFilters2.getEpisodesMin();
                if (episodesMin != null) {
                }
                episodesMax = discoverFilters2.getEpisodesMax();
                if (episodesMax != null) {
                }
                minimumScore = discoverFilters2.getMinimumScore();
                if (minimumScore != null) {
                }
                ArrayList arrayList822 = new ArrayList();
                AbstractC11841E m19045b522 = AbstractC11858o.m19045b(discoverFilters2.getSort());
                AbstractC5444k.m9028h(m19045b522, "element");
                arrayList822.add(m19045b522);
                c11837a22.m19034b("sort", new C11849f(arrayList822));
                C11869z m19033a22 = c11837a22.m19033a();
                c2022c0.f7327p = null;
                c2022c0.f7328q = null;
                c2022c0.f7329r = null;
                c2022c0.f7330s = null;
                c2022c0.f7336y = 2;
                Object m13216H22 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2176N0(this, m12378t0, m19033a22, i11, null), c2022c0);
                if (m13216H22 != obj) {
                }
            }
        }
        c2022c0 = new C2022C0(this, abstractC3097c);
        Object obj42 = c2022c0.f7334w;
        obj = EnumC2975a.f10724m;
        i10 = c2022c0.f7336y;
        if (i10 != 0) {
        }
        list = (List) obj2;
        studioId = discoverFilters2.getStudioId();
        C1157z c1157z22 = C1157z.f3959m;
        if (studioId == null) {
        }
        AbstractC5444k.m9028h(set3, "dubbedIds");
        if (discoverFilters2.getDubbedOnly()) {
        }
        if (list == null) {
        }
        set5 = set4;
        AbstractC5444k.m9028h(set5, "excludedIds");
        C11837A c11837a222 = new C11837A();
        obj3 = AbstractC7049p.m12333E1(discoverFilters2.getQuery()).toString();
        if (obj3.length() <= 0) {
        }
        if (obj3 != null) {
        }
        AbstractC10108l.m16138q0(c11837a222, "page", Integer.valueOf(i11));
        AbstractC10108l.m16138q0(c11837a222, "perPage", Integer.valueOf(i12));
        if (z9) {
        }
        if (!discoverFilters2.getGenres().isEmpty()) {
        }
        if (!discoverFilters2.getTags().isEmpty()) {
        }
        if (!discoverFilters2.getExcludedGenres().isEmpty()) {
        }
        if (!discoverFilters2.getExcludedTags().isEmpty()) {
        }
        if (list != null) {
        }
        if (!set5.isEmpty()) {
        }
        year = discoverFilters2.getYear();
        if (year != null) {
        }
        season = discoverFilters2.getSeason();
        if (season != null) {
        }
        yearFrom = discoverFilters2.getYearFrom();
        if (yearFrom != null) {
        }
        yearTo = discoverFilters2.getYearTo();
        if (yearTo != null) {
        }
        status = discoverFilters2.getStatus();
        if (status != null) {
        }
        format = discoverFilters2.getFormat();
        if (format != null) {
        }
        country = discoverFilters2.getCountry();
        if (country != null) {
        }
        source = discoverFilters2.getSource();
        if (source != null) {
        }
        episodesMin = discoverFilters2.getEpisodesMin();
        if (episodesMin != null) {
        }
        episodesMax = discoverFilters2.getEpisodesMax();
        if (episodesMax != null) {
        }
        minimumScore = discoverFilters2.getMinimumScore();
        if (minimumScore != null) {
        }
        ArrayList arrayList8222 = new ArrayList();
        AbstractC11841E m19045b5222 = AbstractC11858o.m19045b(discoverFilters2.getSort());
        AbstractC5444k.m9028h(m19045b5222, "element");
        arrayList8222.add(m19045b5222);
        c11837a222.m19034b("sort", new C11849f(arrayList8222));
        C11869z m19033a222 = c11837a222.m19033a();
        c2022c0.f7327p = null;
        c2022c0.f7328q = null;
        c2022c0.f7329r = null;
        c2022c0.f7330s = null;
        c2022c0.f7336y = 2;
        Object m13216H222 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2176N0(this, m12378t0, m19033a222, i11, null), c2022c0);
        if (m13216H222 != obj) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015d A[EDGE_INSN: B:58:0x015d->B:59:0x015d BREAK  A[LOOP:0: B:19:0x00db->B:53:0x0158], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0176 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0177 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4515j(int i8, AbstractC3097c abstractC3097c) {
        C2092H0 c2092h0;
        int i9;
        C11862s c11862s;
        ArrayList arrayList;
        C6433e it;
        boolean z8;
        List<AbstractC11857n> list;
        AbstractC11857n abstractC11857n;
        int i10 = i8;
        if (abstractC3097c instanceof C2092H0) {
            c2092h0 = (C2092H0) abstractC3097c;
            int i11 = c2092h0.f7591t;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2092h0.f7591t = i11 - Integer.MIN_VALUE;
                Object obj = c2092h0.f7589r;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c2092h0.f7591t;
                ConcurrentHashMap concurrentHashMap = this.f8584k;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    List list2 = (List) concurrentHashMap.get(new Integer(i10));
                    if (list2 != null) {
                        return list2;
                    }
                    String m12378t0 = AbstractC7050q.m12378t0("\n            query ($studioId: Int) {\n              Studio(id: $studioId) {\n                " + AbstractC1147p.m2306R0(new C6434f(1, 20, 1), "\n", null, null, 0, null, new C2601s(6), 30) + "\n              }\n            }\n        ");
                    C11837A c11837a = new C11837A();
                    AbstractC10108l.m16138q0(c11837a, "studioId", new Integer(i10));
                    C11869z m19033a = c11837a.m19033a();
                    C11862s c11862s2 = this.f8575b;
                    c2092h0.f7588q = c11862s2;
                    c2092h0.f7587p = i10;
                    c2092h0.f7591t = 1;
                    obj = m4516k(m12378t0, m19033a, false, c2092h0);
                    if (obj == obj2) {
                        return obj2;
                    }
                    c11862s = c11862s2;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c2092h0.f7587p;
                    c11862s = c2092h0.f7588q;
                    AbstractC4759u.m7881Y(obj);
                }
                Object obj3 = AbstractC11858o.m19053j(c11862s.m19040d((String) obj)).get("data");
                C11869z c11869z = !(obj3 instanceof C11869z) ? (C11869z) obj3 : null;
                AbstractC11857n abstractC11857n2 = c11869z == null ? (AbstractC11857n) c11869z.get("Studio") : null;
                C11869z c11869z2 = !(abstractC11857n2 instanceof C11869z) ? (C11869z) abstractC11857n2 : null;
                C6434f c6434f = new C6434f(1, 20, 1);
                arrayList = new ArrayList();
                it = c6434f.iterator();
                while (true) {
                    z8 = it.f25940o;
                    list = C1157z.f3959m;
                    if (z8) {
                        break;
                    }
                    AbstractC11857n abstractC11857n3 = c11869z2 != null ? (AbstractC11857n) c11869z2.get("p" + it.mo2221a()) : null;
                    C11869z c11869z3 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
                    AbstractC11857n abstractC11857n4 = c11869z3 != null ? (AbstractC11857n) c11869z3.get("nodes") : null;
                    List list3 = abstractC11857n4 instanceof C11849f ? (C11849f) abstractC11857n4 : null;
                    if (list3 != null) {
                        list = list3;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (AbstractC11857n abstractC11857n5 : list) {
                        C11869z c11869z4 = abstractC11857n5 instanceof C11869z ? (C11869z) abstractC11857n5 : null;
                        Integer m19051h = (c11869z4 == null || (abstractC11857n = (AbstractC11857n) c11869z4.get("id")) == null) ? null : AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n));
                        if (m19051h != null) {
                            arrayList2.add(m19051h);
                        }
                    }
                    AbstractC1154w.m2361v0(arrayList, arrayList2);
                }
                concurrentHashMap.putIfAbsent(new Integer(i10), AbstractC1147p.m2295G0(arrayList));
                List list4 = (List) concurrentHashMap.get(new Integer(i10));
                return list4 != null ? list : list4;
            }
        }
        c2092h0 = new C2092H0(this, abstractC3097c);
        Object obj4 = c2092h0.f7589r;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c2092h0.f7591t;
        ConcurrentHashMap concurrentHashMap2 = this.f8584k;
        if (i9 != 0) {
        }
        Object obj32 = AbstractC11858o.m19053j(c11862s.m19040d((String) obj4)).get("data");
        if (!(obj32 instanceof C11869z)) {
        }
        if (c11869z == null) {
        }
        if (!(abstractC11857n2 instanceof C11869z)) {
        }
        C6434f c6434f2 = new C6434f(1, 20, 1);
        arrayList = new ArrayList();
        it = c6434f2.iterator();
        while (true) {
            z8 = it.f25940o;
            list = C1157z.f3959m;
            if (z8) {
            }
            AbstractC1154w.m2361v0(arrayList, arrayList2);
        }
        concurrentHashMap2.putIfAbsent(new Integer(i10), AbstractC1147p.m2295G0(arrayList));
        List list42 = (List) concurrentHashMap2.get(new Integer(i10));
        if (list42 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x036e A[Catch: all -> 0x0282, TryCatch #1 {all -> 0x0282, blocks: (B:77:0x0253, B:94:0x0289, B:96:0x028d, B:100:0x0298, B:103:0x02a4, B:105:0x02aa, B:109:0x02b8, B:111:0x02ca, B:114:0x02e0, B:116:0x02e8, B:120:0x02f3, B:121:0x0312, B:124:0x0313, B:128:0x0320, B:129:0x0346, B:130:0x0347, B:131:0x036d, B:132:0x036e, B:133:0x0384), top: B:76:0x0253 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x028d A[Catch: all -> 0x0282, TRY_LEAVE, TryCatch #1 {all -> 0x0282, blocks: (B:77:0x0253, B:94:0x0289, B:96:0x028d, B:100:0x0298, B:103:0x02a4, B:105:0x02aa, B:109:0x02b8, B:111:0x02ca, B:114:0x02e0, B:116:0x02e8, B:120:0x02f3, B:121:0x0312, B:124:0x0313, B:128:0x0320, B:129:0x0346, B:130:0x0347, B:131:0x036d, B:132:0x036e, B:133:0x0384), top: B:76:0x0253 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r7v19, types: [q7.e] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r8v28, types: [q7.e] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0275 -> B:14:0x0279). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4516k(String str, C11869z c11869z, boolean z8, InterfaceC2717d interfaceC2717d) {
        C2162M0 c2162m0;
        int i8;
        InterfaceC10727e interfaceC10727e;
        C5455v c5455v;
        C2162M0 c2162m02;
        String str2;
        boolean z9;
        String str3;
        C5455v c5455v2;
        C5456w c5456w;
        boolean z10;
        String m19737c;
        String m19737c2;
        String m19737c3;
        C2162M0 c2162m03;
        C12476J c12476j;
        String m19744m;
        int i9;
        String str4;
        String m2306R0;
        long longValue;
        Long m12395M0;
        Long m12395M02;
        Integer m12394L0;
        C5455v c5455v3;
        C12472F c12472f;
        String str5;
        C10730h c10730h;
        C12472F c12472f2;
        C5456w c5456w2;
        C12472F c12472f3;
        String m19668c;
        C5456w c5456w3;
        C2379c1 c2379c1 = this;
        int i10 = 1;
        int i11 = 0;
        try {
            if (interfaceC2717d instanceof C2162M0) {
                c2162m0 = (C2162M0) interfaceC2717d;
                int i12 = c2162m0.f7866x;
                if ((i12 & Integer.MIN_VALUE) != 0) {
                    c2162m0.f7866x = i12 - Integer.MIN_VALUE;
                    Object obj = c2162m0.f7864v;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c2162m0.f7866x;
                    Throwable th = null;
                    ?? r72 = 0;
                    Throwable th2 = null;
                    int i13 = 3;
                    int i14 = 2;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        String m19039c = c2379c1.f8575b.m19039c(GraphQLRequest.Companion.serializer(), new GraphQLRequest(str, c11869z));
                        c5455v = new C5455v();
                        c2162m02 = c2162m0;
                        str2 = m19039c;
                        z9 = z8;
                        c12472f3 = new C12472F();
                        c12472f3.m19719i(c2379c1.f8576c);
                        c12472f3.m19717g("POST", C12481b.m19748d(str2, c2379c1.f8577d));
                        c12472f3.m19715e("Accept", "application/json");
                        c12472f3.m19715e("User-Agent", "Frog Anime/0.1.14 Android (AniList client 45552)");
                        c12472f3.m19715e("Referer", "android-app://com.miruronative");
                        C12438e c12438e = C12438e.f52436a;
                        m19668c = C12438e.m19668c();
                        if (!z9) {
                        }
                        if (m19668c != null) {
                        }
                        c5456w3 = new C5456w();
                        c5456w3.f22112m = -1L;
                        c10730h = c2379c1.f8579f;
                        c2162m02.f7859q = str2;
                        c2162m02.f7860r = c5455v;
                        c2162m02.f7861s = c12472f3;
                        c2162m02.f7862t = c5456w3;
                        c2162m02.f7863u = c10730h;
                        c2162m02.f7858p = z9;
                        c2162m02.f7866x = i10;
                        if (c10730h.m17203a(c2162m02) != enumC2975a) {
                        }
                        return enumC2975a;
                    }
                    if (i8 == 1) {
                        z10 = c2162m0.f7858p;
                        ?? r8 = c2162m0.f7863u;
                        c5456w2 = (C5456w) c2162m0.f7862t;
                        c12472f2 = (C12472F) c2162m0.f7861s;
                        C5455v c5455v4 = c2162m0.f7860r;
                        String str6 = c2162m0.f7859q;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            c10730h = r8;
                            str5 = str6;
                            c5455v3 = c5455v4;
                            c2162m0.f7859q = str5;
                            c2162m0.f7860r = c5455v3;
                            c2162m0.f7861s = c12472f2;
                            c2162m0.f7862t = c5456w2;
                            c2162m0.f7863u = c10730h;
                            c2162m0.f7858p = z10;
                            c2162m0.f7866x = i14;
                            if (c2379c1.m4513f(c2162m0) != enumC2975a) {
                            }
                            return enumC2975a;
                        } catch (InterruptedIOException e3) {
                            e = e3;
                            InterfaceC2723j interfaceC2723j = c2162m0.f11112n;
                            AbstractC5444k.m9025e(interfaceC2723j);
                            AbstractC7635F.m13232m(interfaceC2723j);
                            throw new IOException("AniList is unreachable (timeout). Your network may be blocking anilist.co — try private DNS (dns.google) or a VPN.", e);
                        } catch (UnknownHostException e8) {
                            e = e8;
                            InterfaceC2723j interfaceC2723j2 = c2162m0.f11112n;
                            AbstractC5444k.m9025e(interfaceC2723j2);
                            AbstractC7635F.m13232m(interfaceC2723j2);
                            throw new IOException("AniList is unreachable (DNS). Your network may be blocking anilist.co — try private DNS (dns.google) or a VPN.", e);
                        }
                    }
                    if (i8 == 2) {
                        z10 = c2162m0.f7858p;
                        interfaceC10727e = c2162m0.f7863u;
                        c5456w = (C5456w) c2162m0.f7862t;
                        c12472f = (C12472F) c2162m0.f7861s;
                        c5455v3 = c2162m0.f7860r;
                        str5 = c2162m0.f7859q;
                        AbstractC4759u.m7881Y(obj);
                        C0937j m19710b = c2379c1.f8574a.m19710b(c12472f.m19712b());
                        c2162m0.f7859q = str5;
                        c2162m0.f7860r = c5455v3;
                        c2162m0.f7861s = c5456w;
                        c2162m0.f7862t = interfaceC10727e;
                        c2162m0.f7863u = r72;
                        c2162m0.f7858p = z10;
                        c2162m0.f7866x = i13;
                        C7691l c7691l = new C7691l(i10, AbstractC4759u.m7870L(c2162m0));
                        c7691l.m13310u();
                        C5457x c5457x = new C5457x();
                        c7691l.m13312w(new C2393d1(m19710b, c5457x, i11));
                        m19710b.m2009e(new C6505n(c7691l, c5457x));
                        obj = c7691l.m13309t();
                        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                        if (obj != enumC2975a) {
                        }
                        return enumC2975a;
                    }
                    if (i8 == 3) {
                        z10 = c2162m0.f7858p;
                        interfaceC10727e = (InterfaceC10727e) c2162m0.f7862t;
                        c5456w = (C5456w) c2162m0.f7861s;
                        c5455v2 = c2162m0.f7860r;
                        str3 = c2162m0.f7859q;
                        AbstractC4759u.m7881Y(obj);
                        C12476J c12476j2 = (C12476J) obj;
                        m19737c = C12476J.m19737c("X-RateLimit-Limit", c12476j2);
                        m19737c2 = C12476J.m19737c("X-RateLimit-Remaining", c12476j2);
                        m19737c3 = C12476J.m19737c("X-RateLimit-Reset", c12476j2);
                        if (m19737c != null) {
                        }
                        if (m19737c2 != null) {
                            c2379c1.f8581h = m12394L0.intValue();
                        }
                        if (m19737c3 != null) {
                        }
                        c2162m03 = c2162m0;
                        c12476j = (C12476J) obj;
                        ((C10730h) interfaceC10727e).m17205c();
                        if (c12476j.f52603p == 429) {
                        }
                        AbstractC12477K abstractC12477K = c12476j.f52606s;
                        if (abstractC12477K == null) {
                        }
                        String str7 = "";
                        if (m19744m == null) {
                        }
                        List m4384b = AbstractC2217Q.m4384b(m19744m);
                        i9 = c12476j.f52603p;
                        if (i9 != 401) {
                        }
                    } else {
                        if (i8 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z11 = c2162m0.f7858p;
                        C5455v c5455v5 = c2162m0.f7860r;
                        String str8 = c2162m0.f7859q;
                        AbstractC4759u.m7881Y(obj);
                        C2379c1 c2379c12 = c2379c1;
                        z9 = z11;
                        c5455v = c5455v5;
                        c2162m02 = c2162m0;
                        c2379c1 = c2379c12;
                        str2 = str8;
                        i10 = 1;
                        i11 = 0;
                        th = null;
                        i13 = 3;
                        i14 = 2;
                        c12472f3 = new C12472F();
                        c12472f3.m19719i(c2379c1.f8576c);
                        c12472f3.m19717g("POST", C12481b.m19748d(str2, c2379c1.f8577d));
                        c12472f3.m19715e("Accept", "application/json");
                        c12472f3.m19715e("User-Agent", "Frog Anime/0.1.14 Android (AniList client 45552)");
                        c12472f3.m19715e("Referer", "android-app://com.miruronative");
                        C12438e c12438e2 = C12438e.f52436a;
                        m19668c = C12438e.m19668c();
                        if (!z9 && m19668c == null) {
                            EnumC3170a enumC3170a = EnumC3170a.f11435v0;
                            C12387i c12387i = EnumC12436d.f52427n;
                            Object[] objArr = new Object[i10];
                            objArr[i11] = "AniList";
                            AbstractC3656a.m6785J(enumC3170a, objArr, "A request that needs the account was made with no token held.", null, null, 12);
                            throw th;
                        }
                        try {
                            if (m19668c != null) {
                                c12472f3.m19715e("Authorization", "Bearer ".concat(m19668c));
                            }
                            c10730h = c2379c1.f8579f;
                            c2162m02.f7859q = str2;
                            c2162m02.f7860r = c5455v;
                            c2162m02.f7861s = c12472f3;
                            c2162m02.f7862t = c5456w3;
                            c2162m02.f7863u = c10730h;
                            c2162m02.f7858p = z9;
                            c2162m02.f7866x = i10;
                            if (c10730h.m17203a(c2162m02) != enumC2975a) {
                                c12472f2 = c12472f3;
                                c5456w2 = c5456w3;
                                c5455v3 = c5455v;
                                str5 = str2;
                                c2162m0 = c2162m02;
                                z10 = z9;
                                th2 = th;
                                try {
                                    c2162m0.f7859q = str5;
                                    c2162m0.f7860r = c5455v3;
                                    c2162m0.f7861s = c12472f2;
                                    c2162m0.f7862t = c5456w2;
                                    c2162m0.f7863u = c10730h;
                                    c2162m0.f7858p = z10;
                                    c2162m0.f7866x = i14;
                                    if (c2379c1.m4513f(c2162m0) != enumC2975a) {
                                        C12472F c12472f4 = c12472f2;
                                        c5456w = c5456w2;
                                        interfaceC10727e = c10730h;
                                        c12472f = c12472f4;
                                        r72 = th2;
                                        C0937j m19710b2 = c2379c1.f8574a.m19710b(c12472f.m19712b());
                                        c2162m0.f7859q = str5;
                                        c2162m0.f7860r = c5455v3;
                                        c2162m0.f7861s = c5456w;
                                        c2162m0.f7862t = interfaceC10727e;
                                        c2162m0.f7863u = r72;
                                        c2162m0.f7858p = z10;
                                        c2162m0.f7866x = i13;
                                        C7691l c7691l2 = new C7691l(i10, AbstractC4759u.m7870L(c2162m0));
                                        c7691l2.m13310u();
                                        C5457x c5457x2 = new C5457x();
                                        c7691l2.m13312w(new C2393d1(m19710b2, c5457x2, i11));
                                        m19710b2.m2009e(new C6505n(c7691l2, c5457x2));
                                        obj = c7691l2.m13309t();
                                        EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
                                        if (obj != enumC2975a) {
                                            try {
                                                c5455v2 = c5455v3;
                                                str3 = str5;
                                                try {
                                                    try {
                                                        C12476J c12476j22 = (C12476J) obj;
                                                        m19737c = C12476J.m19737c("X-RateLimit-Limit", c12476j22);
                                                        m19737c2 = C12476J.m19737c("X-RateLimit-Remaining", c12476j22);
                                                        m19737c3 = C12476J.m19737c("X-RateLimit-Reset", c12476j22);
                                                        if (m19737c != null) {
                                                            try {
                                                                Integer m12394L02 = AbstractC7056w.m12394L0(m19737c);
                                                                if (m12394L02 != null) {
                                                                    if (m12394L02.intValue() <= 0) {
                                                                        m12394L02 = null;
                                                                    }
                                                                    if (m12394L02 != null) {
                                                                        c2379c1.f8583j = m12394L02.intValue();
                                                                    }
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                c2162m03 = c2162m0;
                                                                c2162m0 = c2162m03;
                                                                try {
                                                                    ((C10730h) interfaceC10727e).m17205c();
                                                                    throw th;
                                                                } catch (InterruptedIOException e9) {
                                                                    e = e9;
                                                                    InterfaceC2723j interfaceC2723j3 = c2162m0.f11112n;
                                                                    AbstractC5444k.m9025e(interfaceC2723j3);
                                                                    AbstractC7635F.m13232m(interfaceC2723j3);
                                                                    throw new IOException("AniList is unreachable (timeout). Your network may be blocking anilist.co — try private DNS (dns.google) or a VPN.", e);
                                                                } catch (UnknownHostException e10) {
                                                                    e = e10;
                                                                    InterfaceC2723j interfaceC2723j22 = c2162m0.f11112n;
                                                                    AbstractC5444k.m9025e(interfaceC2723j22);
                                                                    AbstractC7635F.m13232m(interfaceC2723j22);
                                                                    throw new IOException("AniList is unreachable (DNS). Your network may be blocking anilist.co — try private DNS (dns.google) or a VPN.", e);
                                                                }
                                                            }
                                                        }
                                                        if (m19737c2 != null && (m12394L0 = AbstractC7056w.m12394L0(m19737c2)) != null) {
                                                            c2379c1.f8581h = m12394L0.intValue();
                                                        }
                                                        if (m19737c3 != null || (m12395M02 = AbstractC7056w.m12395M0(m19737c3)) == null) {
                                                            c2162m03 = c2162m0;
                                                        } else {
                                                            try {
                                                                long longValue2 = m12395M02.longValue();
                                                                c2379c1.f8582i = longValue2 * 1000;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                c2162m0 = c2162m03;
                                                                ((C10730h) interfaceC10727e).m17205c();
                                                                throw th;
                                                            }
                                                            c2162m03 = c2162m0;
                                                        }
                                                        if (c12476j.f52603p == 429 || c5455v2.f22111m >= i14) {
                                                            AbstractC12477K abstractC12477K2 = c12476j.f52606s;
                                                            m19744m = abstractC12477K2 == null ? abstractC12477K2.m19744m() : null;
                                                            String str72 = "";
                                                            if (m19744m == null) {
                                                                m19744m = "";
                                                            }
                                                            List m4384b2 = AbstractC2217Q.m4384b(m19744m);
                                                            i9 = c12476j.f52603p;
                                                            if (i9 != 401) {
                                                                EnumC3170a enumC3170a2 = EnumC3170a.f11435v0;
                                                                C12387i c12387i2 = EnumC12436d.f52427n;
                                                                AbstractC3656a.m6785J(enumC3170a2, new Object[]{"AniList"}, "AniList answered 401: the sign-in expired or was revoked.", null, null, 12);
                                                                throw null;
                                                            }
                                                            if (i9 == 429) {
                                                                EnumC3170a enumC3170a3 = EnumC3170a.f11443z0;
                                                                C12387i c12387i3 = EnumC12436d.f52427n;
                                                                AbstractC3656a.m6785J(enumC3170a3, new Object[]{"AniList"}, "AniList refused 2 attempts with 429; the limit is per account and IP, and degrades to about 30 a minute.", null, AbstractC1125G.m2225d0(new C0911j("retryAfterMs", new Long(c5456w.f22112m))), 4);
                                                                throw null;
                                                            }
                                                            if (c12476j.m19739e()) {
                                                                if (m4384b2.isEmpty()) {
                                                                    c12476j.close();
                                                                    return m19744m;
                                                                }
                                                                throw new IOException("AniList GraphQL error: " + AbstractC1147p.m2306R0(m4384b2, "; ", null, null, 0, null, null, 62));
                                                            }
                                                            List list = !m4384b2.isEmpty() ? m4384b2 : null;
                                                            if (list == null || (m2306R0 = AbstractC1147p.m2306R0(list, "; ", null, null, 0, null, null, 62)) == null) {
                                                                str4 = null;
                                                            } else {
                                                                str4 = ": " + m2306R0;
                                                            }
                                                            if (str4 == null) {
                                                                str4 = "";
                                                            }
                                                            int i15 = c12476j.f52603p;
                                                            if (i15 == 403 && m4384b2.isEmpty()) {
                                                                str72 = " AniList may be unavailable or this network may be blocked; try again or switch networks.";
                                                            }
                                                            throw new IOException("AniList HTTP " + i15 + str4 + "." + str72);
                                                        }
                                                        try {
                                                            try {
                                                                String m19737c4 = C12476J.m19737c("Retry-After", c12476j);
                                                                longValue = (m19737c4 == null || (m12395M0 = AbstractC7056w.m12395M0(m19737c4)) == null) ? 10L : m12395M0.longValue();
                                                                if (longValue < 1) {
                                                                    longValue = 1;
                                                                }
                                                                if (longValue > 9223372036854775L) {
                                                                    longValue = 9223372036854775L;
                                                                }
                                                                c2379c12.f8582i = Math.max(c2379c1.f8582i, System.currentTimeMillis() + c5456w.f22112m);
                                                                c12476j.close();
                                                                c5455v2.f22111m++;
                                                                long j8 = c5456w.f22112m;
                                                                c2162m03.f7859q = str3;
                                                                c2162m03.f7860r = c5455v2;
                                                                c2162m03.f7861s = null;
                                                                c2162m03.f7862t = null;
                                                                c2162m03.f7858p = z10;
                                                                c2162m03.f7866x = 4;
                                                                if (AbstractC7635F.m13231l(j8, c2162m03) != enumC2975a) {
                                                                    z9 = z10;
                                                                    c5455v = c5455v2;
                                                                    str8 = str3;
                                                                    c2162m02 = c2162m03;
                                                                    c2379c1 = c2379c12;
                                                                    str2 = str8;
                                                                    i10 = 1;
                                                                    i11 = 0;
                                                                    th = null;
                                                                    i13 = 3;
                                                                    i14 = 2;
                                                                    c12472f3 = new C12472F();
                                                                    c12472f3.m19719i(c2379c1.f8576c);
                                                                    c12472f3.m19717g("POST", C12481b.m19748d(str2, c2379c1.f8577d));
                                                                    c12472f3.m19715e("Accept", "application/json");
                                                                    c12472f3.m19715e("User-Agent", "Frog Anime/0.1.14 Android (AniList client 45552)");
                                                                    c12472f3.m19715e("Referer", "android-app://com.miruronative");
                                                                    C12438e c12438e22 = C12438e.f52436a;
                                                                    m19668c = C12438e.m19668c();
                                                                    if (!z9) {
                                                                    }
                                                                    if (m19668c != null) {
                                                                    }
                                                                    c5456w3 = new C5456w();
                                                                    c5456w3.f22112m = -1L;
                                                                    c10730h = c2379c1.f8579f;
                                                                    c2162m02.f7859q = str2;
                                                                    c2162m02.f7860r = c5455v;
                                                                    c2162m02.f7861s = c12472f3;
                                                                    c2162m02.f7862t = c5456w3;
                                                                    c2162m02.f7863u = c10730h;
                                                                    c2162m02.f7858p = z9;
                                                                    c2162m02.f7866x = i10;
                                                                    if (c10730h.m17203a(c2162m02) != enumC2975a) {
                                                                    }
                                                                }
                                                                return enumC2975a;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                Throwable th6 = th;
                                                                try {
                                                                    throw th6;
                                                                } catch (Throwable th7) {
                                                                    AbstractC3488b.m6408s(c12476j, th6);
                                                                    throw th7;
                                                                }
                                                            }
                                                            c2379c12 = this;
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                        }
                                                        c5456w.f22112m = longValue * 1000;
                                                        c2379c1.f8581h = 0;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                    }
                                                    ((C10730h) interfaceC10727e).m17205c();
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                }
                                            } catch (InterruptedIOException e11) {
                                                e = e11;
                                                c2162m0 = c2162m03;
                                                InterfaceC2723j interfaceC2723j32 = c2162m0.f11112n;
                                                AbstractC5444k.m9025e(interfaceC2723j32);
                                                AbstractC7635F.m13232m(interfaceC2723j32);
                                                throw new IOException("AniList is unreachable (timeout). Your network may be blocking anilist.co — try private DNS (dns.google) or a VPN.", e);
                                            } catch (UnknownHostException e12) {
                                                e = e12;
                                                c2162m0 = c2162m03;
                                                InterfaceC2723j interfaceC2723j222 = c2162m0.f11112n;
                                                AbstractC5444k.m9025e(interfaceC2723j222);
                                                AbstractC7635F.m13232m(interfaceC2723j222);
                                                throw new IOException("AniList is unreachable (DNS). Your network may be blocking anilist.co — try private DNS (dns.google) or a VPN.", e);
                                            }
                                            c12476j = (C12476J) obj;
                                        }
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    interfaceC10727e = c10730h;
                                    ((C10730h) interfaceC10727e).m17205c();
                                    throw th;
                                }
                            }
                            return enumC2975a;
                        } catch (InterruptedIOException e13) {
                            e = e13;
                            c2162m0 = c2162m02;
                            InterfaceC2723j interfaceC2723j322 = c2162m0.f11112n;
                            AbstractC5444k.m9025e(interfaceC2723j322);
                            AbstractC7635F.m13232m(interfaceC2723j322);
                            throw new IOException("AniList is unreachable (timeout). Your network may be blocking anilist.co — try private DNS (dns.google) or a VPN.", e);
                        } catch (UnknownHostException e14) {
                            e = e14;
                            c2162m0 = c2162m02;
                            InterfaceC2723j interfaceC2723j2222 = c2162m0.f11112n;
                            AbstractC5444k.m9025e(interfaceC2723j2222);
                            AbstractC7635F.m13232m(interfaceC2723j2222);
                            throw new IOException("AniList is unreachable (DNS). Your network may be blocking anilist.co — try private DNS (dns.google) or a VPN.", e);
                        }
                        c5456w3 = new C5456w();
                        c5456w3.f22112m = -1L;
                    }
                }
            }
            if (i8 != 0) {
            }
        } catch (Throwable th12) {
            th = th12;
        }
        c2162m0 = new C2162M0(c2379c1, interfaceC2717d);
        Object obj2 = c2162m0.f7864v;
        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
        i8 = c2162m0.f7866x;
        Throwable th13 = null;
        ?? r722 = 0;
        Throwable th22 = null;
        int i132 = 3;
        int i142 = 2;
    }

    /* renamed from: l */
    public final Object m4517l(int i8, AbstractC3097c abstractC3097c) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2337Z0(this, i8, null), abstractC3097c);
    }

    /* renamed from: m */
    public final Object m4518m(AbstractC3097c abstractC3097c) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2351a1(this, null), abstractC3097c);
    }
}

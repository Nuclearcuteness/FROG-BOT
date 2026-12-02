package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.ProviderData;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p070I0.C1554K;
import p091K4.C2188Nc;
import p091K4.C2574q0;
import p100L4.C2880c2;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p193W4.C5370l1;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p273f5.C7200F0;
import p322k7.C9528m0;
import p437y4.C12144J1;
import p437y4.C12263z1;

/* renamed from: i5.L8 */
/* loaded from: classes3.dex */
public abstract class AbstractC7913L8 {

    /* renamed from: a */
    public static final Set f32795a = AbstractC1130L.m2244W("FINISHED", "RELEASING", "HIATUS");

    /* renamed from: a */
    public static final String m13529a(SkipTimes skipTimes) {
        if (skipTimes == null) {
            return "intro=none outro=none";
        }
        Object introStart = skipTimes.getIntroStart();
        if (introStart == null) {
            introStart = "none";
        }
        Object introEnd = skipTimes.getIntroEnd();
        if (introEnd == null) {
            introEnd = "none";
        }
        Object outroStart = skipTimes.getOutroStart();
        if (outroStart == null) {
            outroStart = "none";
        }
        Double outroEnd = skipTimes.getOutroEnd();
        String str = "intro=" + introStart + "-" + introEnd + " outro=" + outroStart + "-" + (outroEnd != null ? outroEnd : "none");
        return str == null ? "intro=none outro=none" : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.ArrayList] */
    /* renamed from: b */
    public static List m13530b(EpisodesResult episodesResult, double d8, List list) {
        Iterable arrayList;
        C1157z c1157z = C1157z.f3959m;
        C7200F0 c7200f0 = new C7200F0(1, C12144J1.f51226a, C12144J1.class, "score", "score(Ljava/lang/String;)D", 0, 15);
        AbstractC5444k.m9028h(episodesResult, "episodes");
        AbstractC5444k.m9028h(list, "priority");
        List<ProviderData> providers = episodesResult.getProviders();
        ArrayList arrayList2 = new ArrayList();
        for (ProviderData providerData : providers) {
            List<Category> categories = providerData.getCategories();
            ArrayList arrayList3 = new ArrayList();
            for (Category category : categories) {
                List<EpisodeItem> episodes = providerData.episodes(category);
                List<EpisodeItem> list2 = episodes;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((EpisodeItem) it.next()).getNumber() == d8) {
                            C12263z1 c12263z1 = C12263z1.f51811a;
                            List m19483k = C12263z1.m19483k(providerData.getName(), category);
                            arrayList = new ArrayList(AbstractC1149r.m2354q0(m19483k, 10));
                            Iterator it2 = m19483k.iterator();
                            while (it2.hasNext()) {
                                ?? r13 = arrayList;
                                r13.add(new C7994U7(providerData.getName(), category, true, episodes.size(), (SourceVariant) it2.next(), false));
                                arrayList = r13;
                            }
                            AbstractC1154w.m2361v0(arrayList3, arrayList);
                        }
                    }
                }
                arrayList = c1157z;
                AbstractC1154w.m2361v0(arrayList3, arrayList);
            }
            AbstractC1154w.m2361v0(arrayList2, arrayList3);
        }
        int i8 = 1;
        return AbstractC1147p.m2324j1(arrayList2, new C7903K8(2, new C7903K8(i8, new C7903K8(0, new C2574q0(new C1554K(29, new C2188Nc(i8, list)), 5, c7200f0)))));
    }

    /* renamed from: c */
    public static final StreamItem m13531c(ArrayList arrayList) {
        Object obj;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (((StreamItem) obj2).isHls()) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                StreamItem streamItem = (StreamItem) next;
                Integer height = streamItem.getHeight();
                int intValue = (height != null ? height.intValue() : 0) + (streamItem.isActive() ? 100000 : 0);
                do {
                    Object next2 = it.next();
                    StreamItem streamItem2 = (StreamItem) next2;
                    Integer height2 = streamItem2.getHeight();
                    int intValue2 = (height2 != null ? height2.intValue() : 0) + (streamItem2.isActive() ? 100000 : 0);
                    if (intValue < intValue2) {
                        next = next2;
                        intValue = intValue2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (StreamItem) obj;
    }

    /* renamed from: d */
    public static final List m13532d(List list, Integer num, Double d8) {
        if (num != null && num.intValue() > 0) {
            List list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((EpisodeItem) obj).getNumber() <= num.intValue()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() != list.size() && !arrayList.isEmpty()) {
                if (d8 != null && (!(list2 instanceof Collection) || !list2.isEmpty())) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (AbstractC5444k.m9021a(((EpisodeItem) it.next()).getNumber(), d8)) {
                            if (!arrayList.isEmpty()) {
                                int size = arrayList.size();
                                int i8 = 0;
                                while (i8 < size) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    if (AbstractC5444k.m9021a(((EpisodeItem) obj2).getNumber(), d8)) {
                                    }
                                }
                            }
                        }
                    }
                }
                return arrayList;
            }
        }
        return list;
    }

    /* renamed from: e */
    public static final StreamItem m13533e(String str, SourcesResult sourcesResult, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        Object obj;
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourcesResult, "sources");
        AbstractC5444k.m9028h(linkedHashSet, "refusedUrls");
        AbstractC5444k.m9028h(linkedHashSet2, "refusedHosts");
        C1326d m13541m = m13541m(sourcesResult, str);
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        ListIterator listIterator = m13541m.listIterator(0);
        while (true) {
            C1325c c1325c = (C1325c) listIterator;
            if (!c1325c.hasNext()) {
                break;
            }
            Object next = c1325c.next();
            if (!linkedHashSet.contains(((StreamItem) next).getUrl())) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i8);
            i8++;
            if (!AbstractC1147p.m2294F0(linkedHashSet2, m13544p(((StreamItem) obj).getUrl()))) {
                break;
            }
        }
        StreamItem streamItem = (StreamItem) obj;
        if (streamItem != null) {
            return streamItem;
        }
        StreamItem streamItem2 = (StreamItem) AbstractC1147p.m2301M0(arrayList);
        return streamItem2 == null ? m13538j(sourcesResult, str) : streamItem2;
    }

    /* renamed from: f */
    public static final boolean m13534f(SourcesResult sourcesResult, String str) {
        AbstractC5444k.m9028h(str, "currentUrl");
        if (AbstractC7049p.m12354c1(str)) {
            return false;
        }
        List<StreamItem> streams = sourcesResult.getStreams();
        if ((streams instanceof Collection) && streams.isEmpty()) {
            return false;
        }
        Iterator<T> it = streams.iterator();
        while (it.hasNext()) {
            if (!AbstractC5444k.m9023c(((StreamItem) it.next()).getUrl(), str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static final boolean m13535g(Double d8, List list) {
        if (d8 == null) {
            return true;
        }
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (AbstractC5444k.m9021a(((EpisodeItem) it.next()).getNumber(), d8)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public static final List m13536h(EpisodesResult episodesResult, Category category, String str) {
        List m13537i = m13537i(episodesResult, category, str);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : m13537i) {
            if (hashSet.add(Double.valueOf(((EpisodeItem) obj).getNumber()))) {
                arrayList.add(obj);
            }
        }
        return AbstractC1147p.m2324j1(arrayList, new C7926N1(3));
    }

    /* renamed from: i */
    public static final List m13537i(EpisodesResult episodesResult, Category category, String str) {
        List<EpisodeItem> list;
        ProviderData provider = episodesResult.provider(str);
        if (provider != null) {
            C12263z1 c12263z1 = C12263z1.f51811a;
            list = provider.episodes(C12263z1.m19474b(str, category));
        } else {
            list = null;
        }
        return list == null ? C1157z.f3959m : list;
    }

    /* renamed from: j */
    public static final StreamItem m13538j(SourcesResult sourcesResult, String str) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourcesResult, "sources");
        List<StreamItem> streams = sourcesResult.getStreams();
        ArrayList arrayList = new ArrayList();
        for (Object obj : streams) {
            if (!((StreamItem) obj).isEmbed()) {
                arrayList.add(obj);
            }
        }
        List<StreamItem> embedStreams = sourcesResult.getEmbedStreams();
        Object obj2 = null;
        if (str.equals("kiwi")) {
            StreamItem m13531c = m13531c(arrayList);
            if (m13531c != null || (m13531c = (StreamItem) AbstractC1147p.m2301M0(arrayList)) != null) {
                return m13531c;
            }
            Iterator<T> it = embedStreams.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((StreamItem) next).isActive()) {
                    obj2 = next;
                    break;
                }
            }
            StreamItem streamItem = (StreamItem) obj2;
            return streamItem == null ? (StreamItem) AbstractC1147p.m2301M0(embedStreams) : streamItem;
        }
        if (str.equals("ally")) {
            int size = arrayList.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    break;
                }
                Object obj3 = arrayList.get(i8);
                i8++;
                if (!((StreamItem) obj3).isHls()) {
                    obj2 = obj3;
                    break;
                }
            }
            StreamItem streamItem2 = (StreamItem) obj2;
            if (streamItem2 != null) {
                return streamItem2;
            }
            StreamItem m13531c2 = m13531c(arrayList);
            return m13531c2 == null ? (StreamItem) AbstractC1147p.m2301M0(embedStreams) : m13531c2;
        }
        StreamItem m13531c3 = m13531c(arrayList);
        if (m13531c3 != null || (m13531c3 = (StreamItem) AbstractC1147p.m2301M0(arrayList)) != null) {
            return m13531c3;
        }
        Iterator<T> it2 = embedStreams.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((StreamItem) next2).isActive()) {
                obj2 = next2;
                break;
            }
        }
        StreamItem streamItem3 = (StreamItem) obj2;
        if (streamItem3 != null) {
            return streamItem3;
        }
        StreamItem streamItem4 = (StreamItem) AbstractC1147p.m2301M0(embedStreams);
        return streamItem4 == null ? (StreamItem) AbstractC1147p.m2301M0(sourcesResult.getStreams()) : streamItem4;
    }

    /* renamed from: k */
    public static final String m13539k(String str, Category category, EpisodesResult episodesResult, Double d8) {
        ProviderData provider;
        AbstractC5444k.m9028h(str, "preferred");
        AbstractC5444k.m9028h(category, "category");
        AbstractC5444k.m9028h(episodesResult, "episodes");
        if (!str.equals("auto") && (provider = episodesResult.provider(str)) != null) {
            C12263z1 c12263z1 = C12263z1.f51811a;
            List<EpisodeItem> episodes = provider.episodes(C12263z1.m19474b(str, category));
            if (!episodes.isEmpty()) {
                if (d8 != null) {
                    List<EpisodeItem> list = episodes;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5444k.m9021a(((EpisodeItem) it.next()).getNumber(), d8)) {
                            }
                        }
                    }
                }
            }
            return "auto";
        }
        return str;
    }

    /* renamed from: l */
    public static final String m13540l(String str, String str2) {
        String str3;
        String obj;
        AbstractC5444k.m9028h(str2, "routeProvider");
        if (str == null || (obj = AbstractC7049p.m12333E1(str).toString()) == null) {
            str3 = null;
        } else {
            str3 = obj.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(str3, "toLowerCase(...)");
        }
        if (str3 == null) {
            str3 = "";
        }
        if (!AbstractC7049p.m12354c1(str3) && !str3.equals("auto")) {
            return str3;
        }
        String lowerCase = AbstractC7049p.m12333E1(str2).toString().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return AbstractC7049p.m12354c1(lowerCase) ? "auto" : lowerCase;
    }

    /* renamed from: m */
    public static final C1326d m13541m(SourcesResult sourcesResult, String str) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourcesResult, "sources");
        List<StreamItem> streams = sourcesResult.getStreams();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : streams) {
            if (hashSet.add(((StreamItem) obj).getUrl())) {
                arrayList.add(obj);
            }
        }
        ArrayList m2334t1 = AbstractC1147p.m2334t1(arrayList);
        C1326d m7859A = AbstractC4759u.m7859A();
        while (!m2334t1.isEmpty()) {
            SourcesResult sourcesResult2 = sourcesResult;
            StreamItem m13538j = m13538j(SourcesResult.copy$default(sourcesResult2, m2334t1, null, null, null, 0L, 30, null), str);
            if (m13538j == null) {
                break;
            }
            m7859A.add(m13538j);
            AbstractC1154w.m2364y0(new C5370l1(18, m13538j), m2334t1);
            sourcesResult = sourcesResult2;
        }
        return AbstractC4759u.m7898t(m7859A);
    }

    /* renamed from: n */
    public static final List m13542n(List list, List list2) {
        AbstractC5444k.m9028h(list, "current");
        List list3 = list2;
        if (!list3.isEmpty()) {
            list = list3;
        }
        return list;
    }

    /* renamed from: o */
    public static boolean m13543o(double d8, long j8, long j9) {
        return d8 >= 1.0d && d8 % 1.0d == 0.0d && j9 >= 60000 && j8 > 0 && ((double) j8) / ((double) j9) >= ((double) AbstractC3487a.m6301E(((Number) ((C9528m0) C2880c2.f10095D.f40064m).getValue()).intValue(), 50, 95)) / 100.0d;
    }

    /* renamed from: p */
    public static final String m13544p(String str) {
        AbstractC5444k.m9028h(str, "url");
        String m12374w1 = AbstractC7049p.m12374w1(str, "://", "");
        if (m12374w1.length() == 0) {
            return null;
        }
        String m12376y1 = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
        String m12373v1 = AbstractC7049p.m12373v1('@', m12376y1, m12376y1);
        String lowerCase = AbstractC7049p.m12376y1(':', m12373v1, m12373v1).toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String m12363l1 = AbstractC7049p.m12363l1(lowerCase, "www.");
        if (m12363l1.length() > 0) {
            return m12363l1;
        }
        return null;
    }
}

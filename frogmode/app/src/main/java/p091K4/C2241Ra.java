package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.StreamItem;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p005A4.AbstractC0165m;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p109M4.C3057n0;
import p159S4.AbstractC4069E1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p304j$.util.DesugarCollections;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.Ra */
/* loaded from: classes.dex */
public final class C2241Ra {

    /* renamed from: e */
    public static final List f8128e = AbstractC1148q.m2345h0("hindi", "tamil", "telugu");

    /* renamed from: a */
    public final C12470D f8129a;

    /* renamed from: b */
    public final String f8130b = "https://www.rareanimes.mov";

    /* renamed from: c */
    public final Map f8131c;

    /* renamed from: d */
    public final Map f8132d;

    public C2241Ra(C12470D c12470d) {
        this.f8129a = c12470d;
        Map synchronizedMap = DesugarCollections.synchronizedMap(new C2093H1(64, 3));
        AbstractC5444k.m9027g(synchronizedMap, "synchronizedMap(...)");
        this.f8131c = synchronizedMap;
        Map synchronizedMap2 = DesugarCollections.synchronizedMap(new C2093H1(128, 3));
        AbstractC5444k.m9027g(synchronizedMap2, "synchronizedMap(...)");
        this.f8132d = synchronizedMap2;
    }

    /* renamed from: a */
    public static final List m4392a(HashMap hashMap, C2241Ra c2241Ra, HashMap hashMap2, AtomicReference atomicReference, C2130Ja c2130Ja) {
        List list;
        synchronized (hashMap) {
            list = (List) hashMap.get(c2130Ja.m4264b());
        }
        if (list != null) {
            return list;
        }
        C7047n c7047n = C2158La.f7839a;
        ArrayList m4305f = C2158La.m4305f(m4393b(hashMap2, c2241Ra, atomicReference, c2130Ja));
        synchronized (hashMap) {
            hashMap.put(c2130Ja.m4264b(), m4305f);
        }
        return m4305f;
    }

    /* renamed from: b */
    public static final String m4393b(HashMap hashMap, C2241Ra c2241Ra, AtomicReference atomicReference, C2130Ja c2130Ja) {
        String str;
        Object m7903z;
        synchronized (hashMap) {
            str = (String) hashMap.get(c2130Ja.m4264b());
        }
        if (str != null) {
            return str;
        }
        try {
            m7903z = c2241Ra.m4397f(c2130Ja.m4264b(), c2241Ra.f8130b.concat("/"));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC0165m.m383F(atomicReference, m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = "";
        }
        String str2 = (String) m7903z;
        synchronized (hashMap) {
            hashMap.put(c2130Ja.m4264b(), str2);
        }
        return str2;
    }

    /* renamed from: d */
    public static Integer m4394d(Media media) {
        Integer episode;
        Integer episodes = media.getEpisodes();
        if (episodes != null) {
            if (episodes.intValue() <= 0) {
                episodes = null;
            }
            if (episodes != null) {
                return episodes;
            }
        }
        NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
        if (nextAiringEpisode != null && (episode = nextAiringEpisode.getEpisode()) != null) {
            int intValue = episode.intValue() - 1;
            Integer valueOf = Integer.valueOf(intValue);
            if (intValue > 0) {
                return valueOf;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cb, code lost:
    
        if (r7.m4340a().size() >= (r13.intValue() - 2)) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02fe  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v0, types: [K4.Ra] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2200Oa m4395c(Media media) {
        C2200Oa c2200Oa;
        String m4263a;
        C2200Oa c2200Oa2;
        Throwable th;
        List m4340a;
        List m4340a2;
        C2200Oa c2200Oa3;
        Integer m4394d;
        Integer valueOf = Integer.valueOf(media.getId());
        Map map = this.f8131c;
        C2200Oa c2200Oa4 = (C2200Oa) map.get(valueOf);
        if (c2200Oa4 != null) {
            return c2200Oa4;
        }
        Integer valueOf2 = Integer.valueOf(media.getId());
        Map map2 = this.f8132d;
        Long l8 = (Long) map2.get(valueOf2);
        if (l8 != null) {
            if (System.currentTimeMillis() - l8.longValue() < 21600000) {
                throw new IllegalStateException("RareAnimes has no entry for this title");
            }
        }
        List list = null;
        C2200Oa c2200Oa5 = null;
        AtomicReference atomicReference = new AtomicReference(null);
        List m4399h = m4399h(media, 1, atomicReference);
        if (m4399h.isEmpty()) {
            Throwable th2 = (Throwable) atomicReference.get();
            if (th2 != null) {
                throw th2;
            }
        } else {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            List list2 = m4399h;
            Iterator it = AbstractC1147p.m2326l1(list2, 6).iterator();
            while (true) {
                if (!it.hasNext()) {
                    c2200Oa = null;
                    break;
                }
                C2130Ja c2130Ja = (C2130Ja) it.next();
                List m4392a = m4392a(hashMap2, this, hashMap, atomicReference, c2130Ja);
                if (!m4392a.isEmpty()) {
                    list = m4392a;
                }
                c2200Oa = list != null ? new C2200Oa(c2130Ja.m4263a(), list) : null;
                if (c2200Oa != null) {
                    break;
                }
                list = null;
            }
            Integer m4394d2 = m4394d(media);
            if (c2200Oa != null) {
                if (m4394d2 != null) {
                }
                c2200Oa5 = c2200Oa;
            }
            if (c2200Oa == null && (AbstractC7056w.m12384B0(media.getFormat(), "MOVIE", true) || ((m4394d = m4394d(media)) != null && m4394d.intValue() == 1))) {
                Iterator it2 = AbstractC1147p.m2326l1(list2, 6).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        c2200Oa3 = null;
                        break;
                    }
                    C2130Ja c2130Ja2 = (C2130Ja) it2.next();
                    C7047n c7047n = C2158La.f7839a;
                    C2116Ia m4306g = C2158La.m4306g(m4393b(hashMap, this, atomicReference, c2130Ja2));
                    c2200Oa3 = m4306g != null ? new C2200Oa(c2130Ja2.m4263a(), AbstractC4759u.m7871M(m4306g)) : null;
                    if (c2200Oa3 != null) {
                        break;
                    }
                }
                if (c2200Oa3 != null) {
                    c2200Oa5 = c2200Oa3;
                }
            }
            C7047n c7047n2 = C2158La.f7839a;
            if (c2200Oa == null || (m4263a = c2200Oa.m4341b()) == null) {
                m4263a = ((C2130Ja) AbstractC1147p.m2299K0(m4399h)).m4263a();
            }
            String m4311l = C2158La.m4311l(m4263a);
            ArrayList m2317c1 = AbstractC1147p.m2317c1(m4399h, m4399h(media, 5, atomicReference));
            ArrayList arrayList = new ArrayList();
            int size = m2317c1.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = m2317c1.get(i8);
                i8++;
                C7047n c7047n3 = C2158La.f7839a;
                ArrayList arrayList2 = m2317c1;
                if (AbstractC7056w.m12384B0(C2158La.m4311l(((C2130Ja) obj).m4263a()), m4311l, true)) {
                    arrayList.add(obj);
                }
                m2317c1 = arrayList2;
            }
            C2214Pa c2214Pa = new C2214Pa(hashMap2, (C2241Ra) this, hashMap, atomicReference);
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                C2130Ja c2130Ja3 = (C2130Ja) obj2;
                C7047n c7047n4 = C2158La.f7839a;
                Integer m4309j = C2158La.m4309j(c2130Ja3.m4263a());
                C0911j c0911j = m4309j != null ? new C0911j(Integer.valueOf(m4309j.intValue()), c2130Ja3) : null;
                if (c0911j != null) {
                    arrayList3.add(c0911j);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList3.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj3 = arrayList3.get(i10);
                i10++;
                if (hashSet.add(Integer.valueOf(((Number) ((C0911j) obj3).f3268m).intValue()))) {
                    arrayList4.add(obj3);
                }
            }
            List<C0911j> m2324j1 = AbstractC1147p.m2324j1(arrayList4, new C2133K(29));
            ArrayList arrayList5 = new ArrayList();
            for (C0911j c0911j2 : m2324j1) {
                if (((Number) c0911j2.f3268m).intValue() == arrayList5.size() + 1) {
                    arrayList5.add(c0911j2);
                }
            }
            if (arrayList5.size() >= 2) {
                arrayList5.subList(Math.min(arrayList5.size(), 24), arrayList5.size()).clear();
                m4398g(arrayList5, 4, Long.MAX_VALUE, new C0158f(10, c2214Pa));
                ?? arrayList6 = new ArrayList();
                int size4 = arrayList5.size();
                int i11 = 1;
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayList5.get(i12);
                    i12++;
                    Iterator it3 = AbstractC1147p.m2324j1((Iterable) c2214Pa.mo350c((C2130Ja) ((C0911j) obj4).f3269n), new C2228Qa(0)).iterator();
                    while (it3.hasNext()) {
                        arrayList6.add(C2116Ia.m4258a((C2116Ia) it3.next(), i11));
                        i11++;
                    }
                }
                if (!arrayList6.isEmpty()) {
                    if (m4394d2 != null && arrayList6.size() < m4394d2.intValue() - 2) {
                        C3057n0.f11008a.m5415e("RareAnimes stitched only " + arrayList6.size() + "/" + m4394d2 + " episodes; numbering may drift");
                    }
                    if (m4394d2 != null) {
                        arrayList6 = AbstractC1147p.m2326l1(arrayList6, m4394d2.intValue());
                    }
                    c2200Oa2 = new C2200Oa(AbstractC0203L.m511l(arrayList5.size(), " season posts"), arrayList6);
                    if (c2200Oa2 != null) {
                        if (c2200Oa2.m4340a().size() > ((c2200Oa == null || (m4340a2 = c2200Oa.m4340a()) == null) ? 0 : m4340a2.size())) {
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            int size5 = c2200Oa2.m4340a().size();
                            int id = media.getId();
                            int size6 = (c2200Oa == null || (m4340a = c2200Oa.m4340a()) == null) ? 0 : m4340a.size();
                            StringBuilder m517r = AbstractC0203L.m517r(size5, id, "RareAnimes stitched ", " episodes for id=", " (best single post had ");
                            m517r.append(size6);
                            m517r.append(", AniList expects ");
                            m517r.append(m4394d2);
                            m517r.append(")");
                            c3057n0.m5415e(m517r.toString());
                            c2200Oa5 = c2200Oa2;
                        }
                    }
                    if (c2200Oa == null && (th = (Throwable) atomicReference.get()) != null) {
                        throw th;
                    }
                    c2200Oa5 = c2200Oa;
                }
            }
            c2200Oa2 = null;
            if (c2200Oa2 != null) {
            }
            if (c2200Oa == null) {
                throw th;
            }
            c2200Oa5 = c2200Oa;
        }
        if (c2200Oa5 != null) {
            map.put(Integer.valueOf(media.getId()), c2200Oa5);
            return c2200Oa5;
        }
        map2.put(Integer.valueOf(media.getId()), Long.valueOf(System.currentTimeMillis()));
        throw new IllegalStateException("RareAnimes has no entry for this title");
    }

    /* renamed from: e */
    public final String m4396e(int i8, String str) {
        String encode = URLEncoder.encode(str, StandardCharsets.UTF_8.name());
        AbstractC5444k.m9027g(encode, "encode(...)");
        String str2 = this.f8130b + "/search/" + encode + "/feed/rss2/";
        return i8 > 1 ? AbstractC4069E1.m7231q(str2, i8, "?paged=") : str2;
    }

    /* renamed from: f */
    public final String m4397f(String str, String str2) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "text/html,application/xhtml+xml,*/*");
        if (str2 != null) {
            c12472f.m19715e("Referer", str2);
        }
        c12472f.m19714d();
        C12476J m2010f = this.f8129a.m19710b(c12472f.m19712b()).m2010f();
        try {
            if (m2010f.m19739e()) {
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
                m2010f.close();
                return m19744m;
            }
            throw new IllegalStateException(("RareAnimes HTTP " + m2010f.f52603p + " for " + str).toString());
        } finally {
        }
    }

    /* renamed from: g */
    public final List m4398g(List list, int i8, long j8, InterfaceC5042c interfaceC5042c) {
        Object m7903z;
        boolean isEmpty = list.isEmpty();
        C1157z c1157z = C1157z.f3959m;
        if (isEmpty) {
            return c1157z;
        }
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.min(i8, list.size()));
        try {
            try {
                List list2 = list;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new CallableC2065F1(this, interfaceC5042c, it.next(), 1));
                }
                List invokeAll = j8 == Long.MAX_VALUE ? newFixedThreadPool.invokeAll(arrayList) : newFixedThreadPool.invokeAll(arrayList, j8, TimeUnit.MILLISECONDS);
                AbstractC5444k.m9025e(invokeAll);
                List list3 = invokeAll;
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    try {
                        m7903z = ((Future) it2.next()).get();
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    arrayList2.add(m7903z);
                }
                newFixedThreadPool.shutdownNow();
                return arrayList2;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                newFixedThreadPool.shutdownNow();
                return c1157z;
            }
        } catch (Throwable th2) {
            newFixedThreadPool.shutdownNow();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public final List m4399h(Media media, int i8, AtomicReference atomicReference) {
        Integer m4394d;
        int i9 = 0;
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = m2276j0.get(i10);
            i10++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        List<String> m2295G0 = AbstractC1147p.m2295G0(arrayList);
        if (m2295G0.isEmpty()) {
            return C1157z.f3959m;
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : m2295G0) {
            C7047n c7047n = C2158La.f7839a;
            AbstractC1154w.m2361v0(arrayList2, AbstractC1148q.m2345h0(C2158La.m4300a(str), AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(':', str, str)).toString(), str));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList2.get(i11);
            i11++;
            if (((String) obj2).length() >= 3) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj3 = arrayList3.get(i12);
            i12++;
            String lowerCase = ((String) obj3).toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList4.add(obj3);
            }
        }
        ArrayList m2355r0 = AbstractC1149r.m2355r0(AbstractC1147p.m2297I0(m4398g(AbstractC1147p.m2326l1(arrayList4, 4), 4, Long.MAX_VALUE, new C2186Na(this, i8, atomicReference, i9))));
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        int size4 = m2355r0.size();
        int i13 = 0;
        while (i13 < size4) {
            Object obj4 = m2355r0.get(i13);
            i13++;
            if (hashSet2.add(((C2130Ja) obj4).m4264b())) {
                arrayList5.add(obj4);
            }
        }
        C7047n c7047n2 = C2158La.f7839a;
        if (AbstractC7056w.m12384B0(media.getFormat(), "MOVIE", true) || ((m4394d = m4394d(media)) != null && m4394d.intValue() == 1)) {
            i9 = 1;
        }
        return C2158La.m4307h(m2295G0, arrayList5, i9 ^ 1);
    }

    /* renamed from: i */
    public final StreamItem m4400i(String str, String str2) {
        String str3 = str2;
        String m4397f = m4397f(str, this.f8130b.concat("/"));
        C7047n c7047n = C2158La.f7839a;
        String m4302c = C2158La.m4302c(m4397f);
        if (m4302c == null) {
            throw new IllegalStateException("codedew page has no argon embed");
        }
        String m4740c = AbstractC2510l6.m4740c(m4397f(m4302c, "https://codedew.com/"));
        if (m4740c == null) {
            throw new IllegalStateException("argon embed has no juicycodes blob");
        }
        AbstractC2510l6.m4738a(AbstractC2510l6.m4739b(m4740c));
        if (str3.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String valueOf = String.valueOf(str3.charAt(0));
            AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = valueOf.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            sb.append((Object) upperCase);
            String substring = str3.substring(1);
            AbstractC5444k.m9027g(substring, "substring(...)");
            sb.append(substring);
            str3 = sb.toString();
        }
        return new StreamItem(m4302c, "embed", "MultiQuality", str3, "https://codedew.com/", false, null, null, null, null, false, 0L, null, null, 16128, null);
    }
}

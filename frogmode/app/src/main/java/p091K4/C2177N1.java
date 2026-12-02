package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.StreamItem;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p005A4.C0163k;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p070I0.C1554K;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p304j$.util.DesugarCollections;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: K4.N1 */
/* loaded from: classes.dex */
public final class C2177N1 {

    /* renamed from: a */
    public final C12470D f7919a;

    /* renamed from: b */
    public final String f7920b;

    /* renamed from: c */
    public final Map f7921c;

    /* renamed from: d */
    public final Map f7922d;

    public C2177N1(C12470D c12470d, int i8) {
        switch (i8) {
            case 1:
                this.f7919a = c12470d;
                this.f7920b = "https://toonhub4u.co";
                Map synchronizedMap = DesugarCollections.synchronizedMap(new C2093H1(64, 4));
                AbstractC5444k.m9027g(synchronizedMap, "synchronizedMap(...)");
                this.f7921c = synchronizedMap;
                Map synchronizedMap2 = DesugarCollections.synchronizedMap(new C2093H1(128, 4));
                AbstractC5444k.m9027g(synchronizedMap2, "synchronizedMap(...)");
                this.f7922d = synchronizedMap2;
                break;
            default:
                this.f7919a = c12470d;
                this.f7920b = "https://animeheaven.me";
                Map synchronizedMap3 = DesugarCollections.synchronizedMap(new C2093H1(64, 1));
                AbstractC5444k.m9027g(synchronizedMap3, "synchronizedMap(...)");
                this.f7921c = synchronizedMap3;
                Map synchronizedMap4 = DesugarCollections.synchronizedMap(new C2093H1(128, 1));
                AbstractC5444k.m9027g(synchronizedMap4, "synchronizedMap(...)");
                this.f7922d = synchronizedMap4;
                break;
        }
    }

    /* renamed from: a */
    public static final int m4325a(C2177N1 c2177n1, Media media, String str) {
        c2177n1.getClass();
        C7047n c7047n = AbstractC2017B9.f7277a;
        Integer m4172l = AbstractC2017B9.m4172l(m4327j(media));
        if (m4172l == null) {
            return 1;
        }
        int intValue = m4172l.intValue();
        Integer m4173m = AbstractC2017B9.m4173m(str);
        return (m4173m != null ? m4173m.intValue() : 1) == intValue ? 2 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
    
        if (r4 > 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r0 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r1 = r0;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m4326f(Media media) {
        Integer episode;
        if (!AbstractC7056w.m12384B0(media.getFormat(), "MOVIE", true)) {
            Integer episodes = media.getEpisodes();
            Integer num = null;
            if (episodes != null) {
                if (episodes.intValue() <= 0) {
                    episodes = null;
                }
            }
            NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
            if (nextAiringEpisode != null && (episode = nextAiringEpisode.getEpisode()) != null) {
                int intValue = episode.intValue() - 1;
                episodes = Integer.valueOf(intValue);
            }
            if (num == null || num.intValue() != 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public static List m4327j(Media media) {
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2276j0.get(i8);
            i8++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC1147p.m2295G0(arrayList);
    }

    /* renamed from: k */
    public static List m4328k(Media media) {
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2276j0.get(i8);
            i8++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC1147p.m2295G0(arrayList);
    }

    /* renamed from: l */
    public static StreamItem m4329l(C2020Bc c2020Bc, String str) {
        return new StreamItem(c2020Bc.m4180d(), "embed", c2020Bc.m4179c(), "Hindi", str, false, null, c2020Bc.m4178b(), null, null, false, 0L, null, null, 16128, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0296 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.List] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2163M1 m4330b(Media media) {
        C1157z c1157z;
        String str;
        ?? r02;
        C2163M1 c2163m1;
        Object obj;
        Object m7903z;
        Throwable m1988a;
        String str2;
        Throwable th;
        ArrayList arrayList;
        Double valueOf;
        Object m7903z2;
        int i8 = 1;
        Integer valueOf2 = Integer.valueOf(media.getId());
        Map map = this.f7921c;
        C2163M1 c2163m12 = (C2163M1) map.get(valueOf2);
        if (c2163m12 != null) {
            return c2163m12;
        }
        Integer valueOf3 = Integer.valueOf(media.getId());
        Map map2 = this.f7922d;
        Long l8 = (Long) map2.get(valueOf3);
        if (l8 != null) {
            if (System.currentTimeMillis() - l8.longValue() < 21600000) {
                throw new IllegalStateException("AnimeHeaven has no entry for this title");
            }
        }
        List<String> m4327j = m4327j(media);
        ArrayList arrayList2 = new ArrayList();
        for (String str3 : m4327j) {
            AbstractC1154w.m2361v0(arrayList2, AbstractC1148q.m2345h0(AbstractC2017B9.m4165e(str3), AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(':', str3, str3)).toString(), str3));
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList2.get(i9);
            i9++;
            if (((String) obj2).length() >= 3) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = arrayList3.get(i10);
            i10++;
            String lowerCase = ((String) obj3).toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList4.add(obj3);
            }
        }
        Iterator it = AbstractC1147p.m2326l1(arrayList4, 3).iterator();
        Throwable th2 = null;
        while (true) {
            boolean hasNext = it.hasNext();
            c1157z = C1157z.f3959m;
            str = this.f7920b;
            if (!hasNext) {
                r02 = 0;
                break;
            }
            String str4 = (String) it.next();
            try {
                C7047n c7047n = AbstractC2149L1.f7788a;
                String encode = URLEncoder.encode(str4, StandardCharsets.UTF_8.name());
                AbstractC5444k.m9027g(encode, "encode(...)");
                m7903z2 = AbstractC2149L1.m4291b(m4333e(str + "/search.php?s=" + encode, str + "/", null));
            } catch (Throwable th3) {
                m7903z2 = AbstractC4759u.m7903z(th3);
            }
            Throwable m1988a2 = C0914m.m1988a(m7903z2);
            if (m1988a2 != null) {
                th2 = m1988a2;
            }
            if (m7903z2 instanceof C0913l) {
                m7903z2 = c1157z;
            }
            if (((List) m7903z2).isEmpty()) {
                m7903z2 = null;
            }
            r02 = (List) m7903z2;
            if (r02 != 0) {
                break;
            }
        }
        if (r02 != 0) {
            c1157z = r02;
        }
        if (c1157z.isEmpty() && th2 != null) {
            throw th2;
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : c1157z) {
            if (hashSet2.add(((C2135K1) obj4).m4280a())) {
                arrayList5.add(obj4);
            }
        }
        ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
        int size3 = arrayList5.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj5 = arrayList5.get(i11);
            i11 += i8;
            C2135K1 c2135k1 = (C2135K1) obj5;
            String m4281b = c2135k1.m4281b();
            List<String> m4327j2 = m4327j(media);
            ArrayList arrayList7 = new ArrayList();
            for (String str5 : m4327j2) {
                AbstractC1154w.m2361v0(arrayList7, AbstractC1148q.m2345h0(str5, AbstractC2017B9.m4165e(str5)));
            }
            Iterator it2 = arrayList7.iterator();
            if (it2.hasNext()) {
                ArrayList arrayList8 = arrayList5;
                double m4176p = AbstractC2017B9.m4176p((String) it2.next(), m4281b);
                while (it2.hasNext()) {
                    m4176p = Math.max(m4176p, AbstractC2017B9.m4176p((String) it2.next(), m4281b));
                    th2 = th2;
                    it2 = it2;
                    arrayList8 = arrayList8;
                }
                th = th2;
                arrayList = arrayList8;
                valueOf = Double.valueOf(m4176p);
            } else {
                arrayList = arrayList5;
                th = th2;
                valueOf = null;
            }
            arrayList6.add(new C0911j(c2135k1, Double.valueOf(valueOf != null ? valueOf.doubleValue() : 0.0d)));
            th2 = th;
            arrayList5 = arrayList;
            i8 = 1;
        }
        Throwable th4 = th2;
        ArrayList arrayList9 = new ArrayList();
        int size4 = arrayList6.size();
        int i12 = 0;
        while (i12 < size4) {
            Object obj6 = arrayList6.get(i12);
            i12++;
            if (((Number) ((C0911j) obj6).f3269n).doubleValue() >= 0.28d) {
                arrayList9.add(obj6);
            }
        }
        Iterator it3 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList9, new C1554K(4, new C2574q0(this, 1, media))), 3).iterator();
        Throwable th5 = th4;
        while (true) {
            if (it3.hasNext()) {
                C2135K1 c2135k12 = (C2135K1) ((C0911j) it3.next()).f3268m;
                try {
                    obj = null;
                    try {
                        m7903z = m4333e(str + "/" + c2135k12.m4280a(), str + "/", null);
                    } catch (Throwable th6) {
                        th = th6;
                        m7903z = AbstractC4759u.m7903z(th);
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        str2 = (String) m7903z;
                        if (str2 == null) {
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    obj = null;
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    th5 = m1988a;
                }
                if (m7903z instanceof C0913l) {
                    m7903z = obj;
                }
                str2 = (String) m7903z;
                if (str2 == null) {
                    List m4290a = AbstractC2149L1.m4290a(str2);
                    if (!m4290a.isEmpty()) {
                        c2163m1 = new C2163M1(c2135k12.m4281b(), c2135k12.m4280a(), m4290a);
                        break;
                    }
                }
            } else {
                if (th5 != null) {
                    throw th5;
                }
                c2163m1 = null;
            }
        }
        if (c2163m1 != null) {
            map.put(Integer.valueOf(media.getId()), c2163m1);
            return c2163m1;
        }
        map2.put(Integer.valueOf(media.getId()), Long.valueOf(System.currentTimeMillis()));
        throw new IllegalStateException("AnimeHeaven has no entry for this title");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x034c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[LOOP:8: B:124:0x02d7->B:153:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0277  */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.List] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2062Ec m4331c(Media media) {
        C2062Ec c2062Ec;
        Object m7903z;
        ArrayList arrayList;
        int i8;
        ArrayList arrayList2;
        int i9;
        Throwable th;
        List list;
        Double valueOf;
        double d8;
        Object m7903z2;
        int i10 = 1;
        Integer valueOf2 = Integer.valueOf(media.getId());
        Map map = this.f7921c;
        C2062Ec c2062Ec2 = (C2062Ec) map.get(valueOf2);
        if (c2062Ec2 != null) {
            return c2062Ec2;
        }
        Integer valueOf3 = Integer.valueOf(media.getId());
        Map map2 = this.f7922d;
        Long l8 = (Long) map2.get(valueOf3);
        if (l8 != null) {
            if (System.currentTimeMillis() - l8.longValue() < 21600000) {
                throw new IllegalStateException("ToonHub has no entry for this title");
            }
        }
        List<String> m4328k = m4328k(media);
        ArrayList arrayList3 = new ArrayList();
        for (String str : m4328k) {
            AbstractC1154w.m2361v0(arrayList3, AbstractC1148q.m2345h0(AbstractC2017B9.m4165e(str), AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(':', str, str)).toString(), str));
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList3.get(i11);
            i11++;
            if (((String) obj).length() >= 3) {
                arrayList4.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        int size2 = arrayList4.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList4.get(i12);
            i12++;
            String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList5.add(obj2);
            }
        }
        List m2326l1 = AbstractC1147p.m2326l1(arrayList5, 3);
        ArrayList arrayList6 = new ArrayList();
        Iterator it = m2326l1.iterator();
        Throwable th2 = null;
        while (true) {
            boolean hasNext = it.hasNext();
            String str2 = this.f7920b;
            if (!hasNext) {
                if (arrayList6.isEmpty() && th2 != null) {
                    throw th2;
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int size3 = arrayList6.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj3 = arrayList6.get(i13);
                    i13++;
                    if (hashSet2.add(((C2034Cc) obj3).m4205b())) {
                        arrayList7.add(obj3);
                    }
                }
                ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(arrayList7, 10));
                int size4 = arrayList7.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj4 = arrayList7.get(i14);
                    int i15 = i14 + i10;
                    C2034Cc c2034Cc = (C2034Cc) obj4;
                    List m4328k2 = m4328k(media);
                    Iterator it2 = m4328k2.iterator();
                    if (it2.hasNext()) {
                        String str3 = (String) it2.next();
                        C7047n c7047n = AbstractC2017B9.f7277a;
                        i8 = size4;
                        arrayList2 = arrayList7;
                        double m4176p = AbstractC2017B9.m4176p(str3, c2034Cc.m4204a());
                        C7047n c7047n2 = C2048Dc.f7424a;
                        i9 = i15;
                        double max = Math.max(m4176p, AbstractC2017B9.m4176p(str3, C2048Dc.m4222h(c2034Cc.m4204a())));
                        while (it2.hasNext()) {
                            String str4 = (String) it2.next();
                            C7047n c7047n3 = AbstractC2017B9.f7277a;
                            double m4176p2 = AbstractC2017B9.m4176p(str4, c2034Cc.m4204a());
                            C7047n c7047n4 = C2048Dc.f7424a;
                            max = Math.max(max, Math.max(m4176p2, AbstractC2017B9.m4176p(str4, C2048Dc.m4222h(c2034Cc.m4204a()))));
                            m4328k2 = m4328k2;
                            th2 = th2;
                            it2 = it2;
                        }
                        th = th2;
                        list = m4328k2;
                        valueOf = Double.valueOf(max);
                    } else {
                        i8 = size4;
                        arrayList2 = arrayList7;
                        i9 = i15;
                        th = th2;
                        list = m4328k2;
                        valueOf = null;
                    }
                    double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
                    if (m4326f(media)) {
                        if (AbstractC7049p.m12340O0(c2034Cc.m4204a(), "movie", true)) {
                            d8 = 1.1d;
                            doubleValue *= d8;
                        }
                        if (doubleValue <= 1.0d) {
                        }
                        arrayList8.add(new C0911j(c2034Cc, Double.valueOf(doubleValue)));
                        arrayList7 = arrayList2;
                        size4 = i8;
                        i14 = i9;
                        th2 = th;
                        i10 = 1;
                    } else {
                        Integer m4227c = AbstractC2051E1.m4227c(list);
                        int intValue = m4227c != null ? m4227c.intValue() : 1;
                        C7047n c7047n5 = C2048Dc.f7424a;
                        Integer m4221g = C2048Dc.m4221g(c2034Cc.m4204a());
                        if (m4221g != null) {
                            d8 = m4221g.intValue() == intValue ? 1.2d : 0.45d;
                            doubleValue *= d8;
                        }
                        if (doubleValue <= 1.0d) {
                            doubleValue = 1.0d;
                        }
                        arrayList8.add(new C0911j(c2034Cc, Double.valueOf(doubleValue)));
                        arrayList7 = arrayList2;
                        size4 = i8;
                        i14 = i9;
                        th2 = th;
                        i10 = 1;
                    }
                }
                Throwable th3 = th2;
                ArrayList arrayList9 = new ArrayList();
                int size5 = arrayList8.size();
                int i16 = 0;
                while (i16 < size5) {
                    Object obj5 = arrayList8.get(i16);
                    i16++;
                    if (((Number) ((C0911j) obj5).f3269n).doubleValue() >= 0.28d) {
                        arrayList9.add(obj5);
                    }
                }
                Iterator it3 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList9, new C2228Qa(9)), 5).iterator();
                Throwable th4 = th3;
                while (true) {
                    if (it3.hasNext()) {
                        C2034Cc c2034Cc2 = (C2034Cc) ((C0911j) it3.next()).f3268m;
                        try {
                            m7903z = m4332d(c2034Cc2.m4205b(), str2 + "/");
                        } catch (Throwable th5) {
                            m7903z = AbstractC4759u.m7903z(th5);
                        }
                        Throwable m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                            th4 = m1988a;
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = "";
                        }
                        String str5 = (String) m7903z;
                        C7047n c7047n6 = C2048Dc.f7424a;
                        ArrayList m4217c = C2048Dc.m4217c(str5, str2);
                        if (m4217c.isEmpty() && m4326f(media)) {
                            List m4218d = C2048Dc.m4218d(str5, str2);
                            if (m4218d.isEmpty()) {
                                m4218d = null;
                            }
                            if (m4218d != null) {
                                arrayList = AbstractC4759u.m7871M(new C2712zc(1, m4218d));
                                if (arrayList.isEmpty()) {
                                    c2062Ec = new C2062Ec(c2034Cc2.m4204a(), c2034Cc2.m4205b(), arrayList);
                                    break;
                                }
                            }
                        }
                        arrayList = m4217c;
                        if (arrayList.isEmpty()) {
                        }
                    } else {
                        if (th4 != null) {
                            throw th4;
                        }
                        c2062Ec = null;
                    }
                }
                if (c2062Ec != null) {
                    map.put(Integer.valueOf(media.getId()), c2062Ec);
                    return c2062Ec;
                }
                map2.put(Integer.valueOf(media.getId()), Long.valueOf(System.currentTimeMillis()));
                throw new IllegalStateException("ToonHub has no entry for this title");
            }
            String str6 = (String) it.next();
            try {
                C7047n c7047n7 = C2048Dc.f7424a;
                m7903z2 = C2048Dc.m4220f(m4332d(m4336i(str6), str2 + "/"));
            } catch (Throwable th6) {
                m7903z2 = AbstractC4759u.m7903z(th6);
            }
            if (m7903z2 == null) {
                throw new IllegalStateException(("ToonHub search for \"" + str6 + "\" did not answer with JSON").toString());
            }
            Throwable m1988a2 = C0914m.m1988a(m7903z2);
            if (m1988a2 != null) {
                th2 = m1988a2;
            }
            C1157z c1157z = C1157z.f3959m;
            if (m7903z2 instanceof C0913l) {
                m7903z2 = c1157z;
            }
            AbstractC1154w.m2361v0(arrayList6, (Iterable) m7903z2);
        }
    }

    /* renamed from: d */
    public String m4332d(String str, String str2) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "text/html,application/xhtml+xml,*/*");
        if (str2 != null) {
            c12472f.m19715e("Referer", str2);
        }
        c12472f.m19714d();
        C12476J m2010f = this.f7919a.m19710b(c12472f.m19712b()).m2010f();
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
            throw new IllegalStateException(("ToonHub HTTP " + m2010f.f52603p + " for " + str).toString());
        } finally {
        }
    }

    /* renamed from: e */
    public String m4333e(String str, String str2, String str3) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "text/html,application/xhtml+xml,*/*");
        if (str2 != null) {
            c12472f.m19715e("Referer", str2);
        }
        if (str3 != null) {
            c12472f.m19715e("Cookie", str3);
        }
        c12472f.m19714d();
        C12476J m2010f = this.f7919a.m19710b(c12472f.m19712b()).m2010f();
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
            throw new IllegalStateException(("AnimeHeaven HTTP " + m2010f.f52603p + " for " + str).toString());
        } finally {
        }
    }

    /* renamed from: g */
    public List m4334g(List list, C0163k c0163k) {
        ArrayList arrayList;
        Object m7903z;
        if (list.isEmpty()) {
            return C1157z.f3959m;
        }
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.min(4, list.size()));
        try {
            try {
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new CallableC2065F1(this, c0163k, it.next(), 2));
                }
                List invokeAll = newFixedThreadPool.invokeAll(arrayList2, 6000L, TimeUnit.MILLISECONDS);
                AbstractC5444k.m9027g(invokeAll, "invokeAll(...)");
                List list3 = invokeAll;
                arrayList = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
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
                    arrayList.add(m7903z);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                int size = list.size();
                arrayList = new ArrayList(size);
                for (int i8 = 0; i8 < size; i8++) {
                    arrayList.add(null);
                }
            }
            newFixedThreadPool.shutdownNow();
            return arrayList;
        } catch (Throwable th2) {
            newFixedThreadPool.shutdownNow();
            throw th2;
        }
    }

    /* renamed from: h */
    public ArrayList m4335h(String str, String str2) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "text/html,application/xhtml+xml,*/*");
        c12472f.m19715e("Referer", str2);
        c12472f.m19714d();
        C12476J m2010f = this.f7919a.m19710b(c12472f.m19712b()).m2010f();
        try {
            if (!m2010f.m19739e()) {
                throw new IllegalStateException(("ToonHub player HTTP " + m2010f.f52603p + " for " + str).toString());
            }
            String str3 = ((C12505z) m2010f.f52600m.f5254b).f52740i;
            C7047n c7047n = C2048Dc.f7424a;
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            List m4219e = C2048Dc.m4219e(m19744m, str3);
            List m4334g = m4334g(m4219e, new C0163k(8, this, str3));
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m4334g, 10));
            int i8 = 0;
            for (Object obj : m4334g) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                StreamItem streamItem = (StreamItem) obj;
                if (streamItem == null) {
                    streamItem = m4329l((C2020Bc) m4219e.get(i8), str3);
                }
                arrayList.add(streamItem);
                i8 = i9;
            }
            m2010f.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(m2010f, th);
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public String m4336i(String str) {
        String encode = URLEncoder.encode(str, StandardCharsets.UTF_8.name());
        AbstractC5444k.m9027g(encode, "encode(...)");
        return this.f7920b + "/wp-json/wp/v2/search?search=" + encode + "&per_page=20";
    }
}

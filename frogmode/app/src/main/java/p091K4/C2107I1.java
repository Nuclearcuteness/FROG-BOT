package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p304j$.util.DesugarCollections;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.I1 */
/* loaded from: classes.dex */
public final class C2107I1 {

    /* renamed from: d */
    public static final List f7632d = AbstractC1147p.m2332r1(new C6434f(0, 10, 1));

    /* renamed from: a */
    public final C12470D f7633a;

    /* renamed from: b */
    public final Map f7634b;

    /* renamed from: c */
    public final Map f7635c;

    public C2107I1(C12470D c12470d) {
        this.f7633a = c12470d;
        Map synchronizedMap = DesugarCollections.synchronizedMap(new C2093H1(64, 0));
        AbstractC5444k.m9027g(synchronizedMap, "synchronizedMap(...)");
        this.f7634b = synchronizedMap;
        Map synchronizedMap2 = DesugarCollections.synchronizedMap(new C2093H1(128, 0));
        AbstractC5444k.m9027g(synchronizedMap2, "synchronizedMap(...)");
        this.f7635c = synchronizedMap2;
    }

    /* renamed from: b */
    public static Integer m4254b(Media media) {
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

    /* renamed from: d */
    public static List m4255d(Media media) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.util.List] */
    /* renamed from: a */
    public final C2079G1 m4256a(Media media) {
        C1157z c1157z;
        ?? r02;
        C2079G1 c2079g1;
        Object m7903z;
        Integer m4254b;
        ArrayList arrayList;
        Throwable th;
        int i8;
        Double valueOf;
        Integer m4254b2;
        Object m7903z2;
        int i9 = 1;
        Integer valueOf2 = Integer.valueOf(media.getId());
        Map map = this.f7634b;
        C2079G1 c2079g12 = (C2079G1) map.get(valueOf2);
        if (c2079g12 != null) {
            return c2079g12;
        }
        Integer valueOf3 = Integer.valueOf(media.getId());
        Map map2 = this.f7635c;
        Long l8 = (Long) map2.get(valueOf3);
        if (l8 != null) {
            if (System.currentTimeMillis() - l8.longValue() < 21600000) {
                throw new IllegalStateException("AnimeDekho has no entry for this title");
            }
        }
        List<String> m4255d = m4255d(media);
        ArrayList arrayList2 = new ArrayList();
        for (String str : m4255d) {
            AbstractC1154w.m2361v0(arrayList2, AbstractC1148q.m2345h0(AbstractC2017B9.m4165e(str), AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(':', str, str)).toString(), str));
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            if (((String) obj).length() >= 3) {
                arrayList3.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList3.get(i11);
            i11++;
            String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList4.add(obj2);
            }
        }
        Iterator it = AbstractC1147p.m2326l1(arrayList4, 3).iterator();
        Throwable th2 = null;
        while (true) {
            boolean hasNext = it.hasNext();
            c1157z = C1157z.f3959m;
            if (!hasNext) {
                r02 = 0;
                break;
            }
            String str2 = (String) it.next();
            try {
                C7047n c7047n = AbstractC2051E1.f7446a;
                String encode = URLEncoder.encode(str2, StandardCharsets.UTF_8.name());
                AbstractC5444k.m9027g(encode, "encode(...)");
                m7903z2 = AbstractC2051E1.m4225a(m4257c("https://animedekho.app/?s=" + encode, "https://animedekho.app/"));
            } catch (Throwable th3) {
                m7903z2 = AbstractC4759u.m7903z(th3);
            }
            Throwable m1988a = C0914m.m1988a(m7903z2);
            if (m1988a != null) {
                th2 = m1988a;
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
        for (Object obj3 : c1157z) {
            if (hashSet2.add(((C2023C1) obj3).m4198b())) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
        int size3 = arrayList5.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj4 = arrayList5.get(i12);
            i12 += i9;
            C2023C1 c2023c1 = (C2023C1) obj4;
            Iterator it2 = m4255d(media).iterator();
            if (it2.hasNext()) {
                String str3 = (String) it2.next();
                C7047n c7047n2 = AbstractC2017B9.f7277a;
                double m4176p = AbstractC2017B9.m4176p(str3, c2023c1.m4197a());
                while (it2.hasNext()) {
                    String str4 = (String) it2.next();
                    C7047n c7047n3 = AbstractC2017B9.f7277a;
                    m4176p = Math.max(m4176p, AbstractC2017B9.m4176p(str4, c2023c1.m4197a()));
                    arrayList5 = arrayList5;
                    th2 = th2;
                    size3 = size3;
                }
                arrayList = arrayList5;
                th = th2;
                i8 = size3;
                valueOf = Double.valueOf(m4176p);
            } else {
                arrayList = arrayList5;
                th = th2;
                i8 = size3;
                valueOf = null;
            }
            double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
            boolean z8 = AbstractC7056w.m12384B0(media.getFormat(), "MOVIE", true) || ((m4254b2 = m4254b(media)) != null && m4254b2.intValue() == 1);
            boolean m12340O0 = AbstractC7049p.m12340O0(c2023c1.m4198b(), "/movie", true);
            boolean m12340O02 = AbstractC7049p.m12340O0(c2023c1.m4198b(), "/series", true);
            double d8 = 1.0d;
            double d9 = 1.12d;
            if ((!z8 || !m12340O0) && (z8 || !m12340O02)) {
                d9 = 0.65d;
                if ((!z8 || !m12340O02) && (z8 || !m12340O0)) {
                    d9 = 1.0d;
                }
            }
            double d10 = doubleValue * d9;
            if (d10 <= 1.0d) {
                d8 = d10;
            }
            arrayList6.add(new C0911j(c2023c1, Double.valueOf(d8)));
            arrayList5 = arrayList;
            th2 = th;
            size3 = i8;
            i9 = 1;
        }
        Throwable th4 = th2;
        ArrayList arrayList7 = new ArrayList();
        int size4 = arrayList6.size();
        int i13 = 0;
        while (i13 < size4) {
            Object obj5 = arrayList6.get(i13);
            i13++;
            if (((Number) ((C0911j) obj5).f3269n).doubleValue() >= 0.28d) {
                arrayList7.add(obj5);
            }
        }
        List m2324j1 = AbstractC1147p.m2324j1(arrayList7, new C2133K(8));
        Integer m4254b3 = m4254b(media);
        C7047n c7047n4 = AbstractC2051E1.f7446a;
        Integer m4227c = AbstractC2051E1.m4227c(m4255d(media));
        Iterator it3 = AbstractC1147p.m2326l1(m2324j1, 4).iterator();
        Throwable th5 = th4;
        while (true) {
            if (it3.hasNext()) {
                C2023C1 c2023c12 = (C2023C1) ((C0911j) it3.next()).f3268m;
                try {
                    m7903z = m4257c(c2023c12.m4198b(), "https://animedekho.app/");
                } catch (Throwable th6) {
                    m7903z = AbstractC4759u.m7903z(th6);
                }
                Throwable m1988a2 = C0914m.m1988a(m7903z);
                if (m1988a2 != null) {
                    th5 = m1988a2;
                }
                if (m7903z instanceof C0913l) {
                    m7903z = "";
                }
                String str5 = (String) m7903z;
                ArrayList m4226b = AbstractC2051E1.m4226b(str5);
                C2037D1 m4228d = AbstractC2051E1.m4228d(m4226b, m4227c, m4254b3, media.getSeasonYear());
                if (m4228d != null && !m4228d.m4208a().isEmpty()) {
                    List m4208a = m4228d.m4208a();
                    if (m4254b3 != null) {
                        m4208a = AbstractC1147p.m2326l1(m4208a, m4254b3.intValue());
                    }
                    c2079g1 = new C2079G1(c2023c12.m4197a(), m4208a);
                } else if (m4226b.isEmpty() && (AbstractC7056w.m12384B0(media.getFormat(), "MOVIE", true) || ((m4254b = m4254b(media)) != null && m4254b.intValue() == 1))) {
                    if (AbstractC2051E1.m4229e(str5) != null) {
                        c2079g1 = new C2079G1(c2023c12.m4197a(), AbstractC4759u.m7871M(new C2009B1(1, 1, c2023c12.m4198b())));
                        break;
                    }
                }
            } else {
                if (th5 != null) {
                    throw th5;
                }
                c2079g1 = null;
            }
        }
        if (c2079g1 != null) {
            map.put(Integer.valueOf(media.getId()), c2079g1);
            return c2079g1;
        }
        map2.put(Integer.valueOf(media.getId()), Long.valueOf(System.currentTimeMillis()));
        throw new IllegalStateException("AnimeDekho has no entry for this title");
    }

    /* renamed from: c */
    public final String m4257c(String str, String str2) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "text/html,application/xhtml+xml,*/*");
        if (str2 != null) {
            c12472f.m19715e("Referer", str2);
        }
        c12472f.m19714d();
        C12476J m2010f = this.f7633a.m19710b(c12472f.m19712b()).m2010f();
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
            throw new IllegalStateException(("AnimeDekho HTTP " + m2010f.f52603p + " for " + str).toString());
        } finally {
        }
    }
}

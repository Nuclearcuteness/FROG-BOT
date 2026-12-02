package p091K4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p068H7.C1497g;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p304j$.util.DesugarCollections;
import p333m0.AbstractC10108l;
import p423w7.AbstractC11857n;
import p423w7.C11837A;
import p423w7.C11862s;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12481b;
import p449z7.C12505z;

/* renamed from: K4.q7 */
/* loaded from: classes.dex */
public final class C2581q7 {

    /* renamed from: d */
    public static final C12468B f9284d;

    /* renamed from: a */
    public final C12470D f9285a;

    /* renamed from: b */
    public final C11862s f9286b;

    /* renamed from: c */
    public final Map f9287c = DesugarCollections.synchronizedMap(new C2110I4(100, 0.75f, true, 1));

    static {
        Pattern pattern = C12468B.f52508d;
        f9284d = AbstractC12474H.m19727g("application/json; charset=utf-8");
    }

    public C2581q7(C12470D c12470d, C11862s c11862s) {
        this.f9285a = c12470d;
        this.f9286b = c11862s;
    }

    /* renamed from: a */
    public static double m4811a(Media media, C2567p7 c2567p7) {
        Double valueOf;
        String str;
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
        Iterator it = arrayList.iterator();
        String str2 = null;
        if (it.hasNext()) {
            String str3 = (String) it.next();
            C7047n c7047n = AbstractC2017B9.f7277a;
            double m4176p = AbstractC2017B9.m4176p(str3, c2567p7.m4796b());
            while (it.hasNext()) {
                String str4 = (String) it.next();
                C7047n c7047n2 = AbstractC2017B9.f7277a;
                m4176p = Math.max(m4176p, AbstractC2017B9.m4176p(str4, c2567p7.m4796b()));
            }
            valueOf = Double.valueOf(m4176p);
        } else {
            valueOf = null;
        }
        double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
        Integer seasonYear = media.getSeasonYear();
        if (seasonYear != null) {
            int intValue = seasonYear.intValue();
            Integer m4798d = c2567p7.m4798d();
            if (m4798d != null) {
                doubleValue *= intValue == m4798d.intValue() ? 1.15d : 0.55d;
            }
        }
        String format = media.getFormat();
        if (format != null) {
            str = format.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(str, "toLowerCase(...)");
        } else {
            str = null;
        }
        String m4797c = c2567p7.m4797c();
        if (m4797c != null) {
            str2 = m4797c.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(str2, "toLowerCase(...)");
        }
        if (str != null && str2 != null && !str.equals(str2) && (!AbstractC7056w.m12391I0(str, "tv", false) || !str2.equals("tv"))) {
            doubleValue *= 0.7d;
        }
        if (doubleValue > 1.0d) {
            return 1.0d;
        }
        return doubleValue;
    }

    /* renamed from: b */
    public static String m4812b(String str, int i8, String str2) {
        StringBuilder m8450u = AbstractC5147m.m8450u("https://kaa.lt/api/show/", i8, str, "/episodes?ep=", "&lang=");
        m8450u.append(str2);
        return m8450u.toString();
    }

    /* renamed from: e */
    public static C12472F m4813e(String str) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "application/json,text/html,*/*");
        c12472f.m19715e("Referer", "https://kaa.lt/");
        return c12472f;
    }

    /* renamed from: c */
    public final String m4814c(C1497g c1497g) {
        C12476J m2010f = this.f9285a.m19710b(c1497g).m2010f();
        try {
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            if (m2010f.m19739e()) {
                m2010f.close();
                return m19744m;
            }
            throw new IllegalStateException(("HTTP " + m2010f.f52603p + " fetching " + ((C12505z) c1497g.f5254b)).toString());
        } finally {
        }
    }

    /* renamed from: d */
    public final AbstractC11857n m4815d(String str) {
        C12472F m4813e = m4813e(str);
        m4813e.m19714d();
        return this.f9286b.m19040d(m4814c(m4813e.m19712b()));
    }

    /* renamed from: f */
    public final C2567p7 m4816f(Media media) {
        Object obj;
        Object m7903z;
        Integer valueOf = Integer.valueOf(media.getId());
        Map map = this.f9287c;
        C2567p7 c2567p7 = (C2567p7) map.get(valueOf);
        if (c2567p7 != null) {
            return c2567p7;
        }
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = m2276j0.get(i9);
            i9++;
            if (!AbstractC7049p.m12354c1((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        List m2295G0 = AbstractC1147p.m2295G0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = m2295G0.iterator();
        while (it.hasNext()) {
            try {
                m7903z = m4817g((String) it.next());
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            Object obj3 = C1157z.f3959m;
            if (m7903z instanceof C0913l) {
                m7903z = obj3;
            }
            AbstractC1154w.m2361v0(arrayList2, (Iterable) m7903z);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i8 < size2) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            if (hashSet.add(((C2567p7) obj4).m4795a())) {
                arrayList3.add(obj4);
            }
        }
        Iterator it2 = arrayList3.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (it2.hasNext()) {
                double m4811a = m4811a(media, (C2567p7) next);
                do {
                    Object next2 = it2.next();
                    double m4811a2 = m4811a(media, (C2567p7) next2);
                    if (Double.compare(m4811a, m4811a2) < 0) {
                        next = next2;
                        m4811a = m4811a2;
                    }
                } while (it2.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        C2567p7 c2567p72 = (C2567p7) obj;
        if (c2567p72 == null) {
            throw new IllegalStateException("KickAssAnime match not found");
        }
        if (m4811a(media, c2567p72) < 0.28d) {
            throw new IllegalStateException("KickAssAnime title match was too weak");
        }
        map.put(Integer.valueOf(media.getId()), c2567p72);
        return c2567p72;
    }

    /* renamed from: g */
    public final List m4817g(String str) {
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16139r0(c11837a, "query", str);
        C12473G m19748d = C12481b.m19748d(c11837a.m19033a().toString(), f9284d);
        C12472F m4813e = m4813e("https://kaa.lt/api/fsearch");
        m4813e.m19715e("Content-Type", "application/json");
        m4813e.m19717g("POST", m19748d);
        return AbstractC4587d.m7636N(this.f9286b.m19040d(m4814c(m4813e.m19712b())));
    }
}

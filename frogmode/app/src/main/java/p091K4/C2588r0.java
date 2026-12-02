package p091K4;

import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p068H7.C1497g;
import p070I0.C1554K;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p266e7.C7047n;
import p300i5.AbstractC7972S3;
import p304j$.util.Map;
import p304j$.util.concurrent.ConcurrentHashMap;
import p423w7.C11862s;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: K4.r0 */
/* loaded from: classes.dex */
public final class C2588r0 {

    /* renamed from: a */
    public final C12470D f9312a;

    /* renamed from: b */
    public final C11862s f9313b;

    /* renamed from: c */
    public final String f9314c = "https://anidb.app";

    /* renamed from: d */
    public final String f9315d = "https://play.anidb.app/api";

    /* renamed from: e */
    public final String f9316e = "https://anilab2.amdapi.click/api";

    /* renamed from: f */
    public final ConcurrentHashMap f9317f = new ConcurrentHashMap();

    /* renamed from: g */
    public final ConcurrentHashMap f9318g = new ConcurrentHashMap();

    /* renamed from: h */
    public final ConcurrentHashMap f9319h = new ConcurrentHashMap();

    /* renamed from: i */
    public final ConcurrentHashMap f9320i = new ConcurrentHashMap();

    public C2588r0(C12470D c12470d, C11862s c11862s) {
        this.f9312a = c12470d;
        this.f9313b = c11862s;
    }

    /* renamed from: e */
    public static String m4820e(C2588r0 c2588r0, String str, String str2, String str3, int i8) {
        String str4 = (i8 & 16) != 0 ? (i8 & 8) == 0 ? "XMLHttpRequest" : null : "PLAY";
        c2588r0.getClass();
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Miruro Android/1.0");
        c12472f.m19715e("Accept", str3);
        if (str2 != null) {
            c12472f.m19715e("Referer", str2);
        }
        if (str4 != null) {
            c12472f.m19715e("X-Requested-With", str4);
        }
        c12472f.m19714d();
        C1497g m19712b = c12472f.m19712b();
        C12476J m2010f = c2588r0.f9312a.m19710b(m19712b).m2010f();
        try {
            String str5 = ((C12505z) m19712b.f5254b).f52735d;
            String str6 = ((C12505z) m2010f.f52600m.f5254b).f52735d;
            if (!AbstractC5444k.m9023c(str6, str5)) {
                throw new IllegalStateException(("AniDB App host " + str5 + " now redirects to " + str6).toString());
            }
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            if (AbstractC5427e.m8891C(m19744m)) {
                throw new IllegalStateException("AniDB App blocked this resolver with a Cloudflare challenge");
            }
            if (m2010f.m19739e()) {
                m2010f.close();
                return m19744m;
            }
            throw new IllegalStateException(("AniDB App HTTP " + m2010f.f52603p).toString());
        } finally {
        }
    }

    /* renamed from: i */
    public static List m4821i(Media media) {
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getUserPreferred(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2276j0, 10));
        int size = m2276j0.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m2276j0.get(i9);
            i9++;
            AbstractC0165m.m382E((String) obj, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i8 < size2) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (((String) obj2).length() >= 2) {
                arrayList2.add(obj2);
            }
        }
        return AbstractC1147p.m2295G0(arrayList2);
    }

    /* renamed from: a */
    public final String m4822a(String str) {
        return m4820e(this, AbstractC0203L.m515p(new StringBuilder(), this.f9316e, "/", str), null, "application/json, */*", 24);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f9, code lost:
    
        if (p194W5.AbstractC5427e.m8900M(r15.getFormat(), r9.m4743c()) != false) goto L56;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer m4823b(Media media) {
        C11862s c11862s;
        List list;
        C2518m0 c2518m0;
        Double valueOf;
        Object m7903z;
        Object m7903z2;
        Iterator it = m4821i(media).iterator();
        Throwable th = null;
        while (true) {
            boolean hasNext = it.hasNext();
            c11862s = this.f9313b;
            if (!hasNext) {
                list = null;
                break;
            }
            try {
                String encode = URLEncoder.encode((String) it.next(), StandardCharsets.UTF_8.name());
                AbstractC5444k.m9027g(encode, "encode(...)");
                m7903z2 = AbstractC5427e.m8925i(c11862s.m19040d(m4822a("search?query=" + encode + "&page=1")));
            } catch (Throwable th2) {
                m7903z2 = AbstractC4759u.m7903z(th2);
            }
            Throwable m1988a = C0914m.m1988a(m7903z2);
            if (m1988a != null) {
                th = m1988a;
            }
            if (m7903z2 instanceof C0913l) {
                m7903z2 = null;
            }
            list = (List) m7903z2;
            if (list == null || list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                break;
            }
        }
        if (list == null) {
            if (th == null) {
                return null;
            }
            throw th;
        }
        Integer seasonYear = media.getSeasonYear();
        if (seasonYear == null) {
            FuzzyDate startDate = media.getStartDate();
            seasonYear = startDate != null ? startDate.getYear() : null;
        }
        List m2326l1 = AbstractC1147p.m2326l1(list, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = m2326l1.iterator();
        int i8 = 0;
        while (it2.hasNext()) {
            try {
                m7903z = AbstractC5427e.m8924h(c11862s.m19040d(m4822a("post?id=" + ((Number) it2.next()).intValue())));
            } catch (Throwable th3) {
                m7903z = AbstractC4759u.m7903z(th3);
            }
            Throwable m1988a2 = C0914m.m1988a(m7903z);
            if (m1988a2 != null) {
                th = m1988a2;
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            C2518m0 c2518m02 = (C2518m0) m7903z;
            if (c2518m02 != null) {
                i8++;
                if (AbstractC5427e.m8913Z(seasonYear, c2518m02.m4744d()) <= 1) {
                }
            }
            c2518m02 = null;
            if (c2518m02 != null) {
                arrayList.add(c2518m02);
            }
        }
        if (i8 == 0 && th != null) {
            throw th;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            C2518m0 c2518m03 = (C2518m0) obj;
            Iterator it3 = m4821i(media).iterator();
            if (it3.hasNext()) {
                String str = (String) it3.next();
                C7047n c7047n = AbstractC2017B9.f7277a;
                double m4176p = AbstractC2017B9.m4176p(str, c2518m03.m4742b());
                while (it3.hasNext()) {
                    String str2 = (String) it3.next();
                    C7047n c7047n2 = AbstractC2017B9.f7277a;
                    m4176p = Math.max(m4176p, AbstractC2017B9.m4176p(str2, c2518m03.m4742b()));
                }
                valueOf = Double.valueOf(m4176p);
            } else {
                valueOf = null;
            }
            arrayList2.add(new C0911j(c2518m03, Double.valueOf(valueOf != null ? valueOf.doubleValue() : 0.0d)));
        }
        C0911j c0911j = (C0911j) AbstractC1147p.m2322h1(arrayList2);
        if (c0911j != null) {
            if (AbstractC5427e.m8913Z(seasonYear, ((C2518m0) c0911j.f3268m).m4744d()) != 0) {
                c0911j = null;
            }
            if (c0911j != null) {
                return Integer.valueOf(((C2518m0) c0911j.f3268m).m4741a());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            if (((Number) ((C0911j) obj2).f3269n).doubleValue() >= 0.28d) {
                arrayList3.add(obj2);
            }
        }
        C0911j c0911j2 = (C0911j) AbstractC1147p.m2301M0(AbstractC1147p.m2324j1(arrayList3, new C1554K(3, new C2560p0(0, seasonYear))));
        if (c0911j2 == null || (c2518m0 = (C2518m0) c0911j2.f3268m) == null) {
            return null;
        }
        return Integer.valueOf(c2518m0.m4741a());
    }

    /* renamed from: c */
    public final List m4824c(int i8) {
        ConcurrentHashMap concurrentHashMap = this.f9319h;
        List list = (List) concurrentHashMap.get(Integer.valueOf(i8));
        if (list != null) {
            return list;
        }
        List m8930n = AbstractC5427e.m8930n(this.f9313b.m19040d(m4826f("anime/" + i8 + "/episodes")));
        if (!m8930n.isEmpty()) {
            concurrentHashMap.put(Integer.valueOf(i8), m8930n);
        }
        return m8930n;
    }

    /* renamed from: d */
    public final Integer m4825d(Media media) {
        String str;
        Object m7903z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = m4821i(media).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            str = this.f9314c;
            if (!hasNext) {
                break;
            }
            String encode = URLEncoder.encode((String) it.next(), StandardCharsets.UTF_8.name());
            AbstractC5444k.m9027g(encode, "encode(...)");
            for (C2476j0 c2476j0 : AbstractC5427e.m8902O(m4820e(this, AbstractC5147m.m8428G(str, "/search/suggestions?q=", encode), str.concat("/home"), "text/html, */*", 16))) {
                Map.EL.putIfAbsent(linkedHashMap, c2476j0.m4694b(), c2476j0);
            }
        }
        Collection values = linkedHashMap.values();
        AbstractC5444k.m9027g(values, "<get-values>(...)");
        Throwable th = null;
        int i8 = 0;
        for (C2476j0 c2476j02 : AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(values, new C2574q0(this, 0, media)), 8)) {
            try {
                m7903z = m4820e(this, str + "/anime/" + c2476j02.m4694b(), str + "/home", "text/html, */*", 24);
            } catch (Throwable th2) {
                m7903z = AbstractC4759u.m7903z(th2);
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                th = m1988a;
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            String str2 = (String) m7903z;
            if (str2 != null) {
                i8++;
                C2490k0 m8931o = AbstractC5427e.m8931o(str2);
                Integer m4711a = m8931o.m4711a();
                boolean z8 = m4711a != null && m4711a.intValue() == media.getId();
                boolean z9 = m8931o.m4711a() == null && media.getIdMal() != null && AbstractC5444k.m9023c(m8931o.m4712b(), media.getIdMal());
                if (z8 || z9) {
                    return Integer.valueOf(c2476j02.m4693a() + 1000000000);
                }
            }
        }
        if (i8 != 0 || th == null) {
            return null;
        }
        throw th;
    }

    /* renamed from: f */
    public final String m4826f(String str) {
        return m4820e(this, AbstractC0203L.m515p(new StringBuilder(), this.f9315d, "/", str), "https://play.app/", "application/json, */*", 8);
    }

    /* renamed from: g */
    public final int m4827g(Media media) {
        Object m7903z;
        Object m7903z2;
        ConcurrentHashMap concurrentHashMap = this.f9317f;
        Integer num = (Integer) concurrentHashMap.get(Integer.valueOf(media.getId()));
        if (num != null) {
            return num.intValue();
        }
        ConcurrentHashMap concurrentHashMap2 = this.f9318g;
        Integer num2 = (Integer) concurrentHashMap2.get(Integer.valueOf(media.getId()));
        if (num2 != null) {
            return num2.intValue();
        }
        try {
            m7903z = m4825d(media);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        boolean z8 = m7903z instanceof C0913l;
        Integer num3 = (Integer) (z8 ? null : m7903z);
        if (num3 != null) {
            int intValue = num3.intValue();
            concurrentHashMap.put(Integer.valueOf(media.getId()), Integer.valueOf(intValue));
            return intValue;
        }
        if (!z8) {
            throw new IllegalStateException(("AniDB App match not found for AniList " + media.getId()).toString());
        }
        try {
            m7903z2 = m4823b(media);
        } catch (Throwable th2) {
            m7903z2 = AbstractC4759u.m7903z(th2);
        }
        Throwable m1988a = C0914m.m1988a(m7903z2);
        if (m1988a != null) {
            IllegalStateException illegalStateException = new IllegalStateException("AniDB App identity lookup failed", C0914m.m1988a(m7903z));
            AbstractC7972S3.m13597l(illegalStateException, m1988a);
            throw illegalStateException;
        }
        Integer num4 = (Integer) m7903z2;
        if (num4 != null) {
            int intValue2 = num4.intValue();
            concurrentHashMap2.put(Integer.valueOf(media.getId()), num4);
            return intValue2;
        }
        throw new IllegalStateException(("AniDB App match not found for AniList " + media.getId()).toString());
    }

    /* renamed from: h */
    public final List m4828h(C2532n0 c2532n0) {
        ConcurrentHashMap concurrentHashMap = this.f9320i;
        List list = (List) concurrentHashMap.get(Integer.valueOf(c2532n0.m4755a()));
        if (list != null) {
            return list;
        }
        ArrayList m8904Q = AbstractC5427e.m8904Q(this.f9313b.m19040d(m4826f("episode/" + c2532n0.m4755a() + "/servers")));
        if (!m8904Q.isEmpty()) {
            concurrentHashMap.put(Integer.valueOf(c2532n0.m4755a()), m8904Q);
        }
        return m8904Q;
    }
}

package p091K4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import p005A4.AbstractC0165m;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p068H7.C1497g;
import p174U3.AbstractC4759u;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p266e7.C7047n;
import p304j$.util.concurrent.ConcurrentHashMap;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11858o;
import p423w7.C11862s;
import p423w7.C11869z;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12481b;
import p449z7.C12503x;
import p449z7.C12505z;

/* renamed from: K4.c2 */
/* loaded from: classes.dex */
public final class C2380c2 {

    /* renamed from: g */
    public static final C12468B f8588g;

    /* renamed from: h */
    public static final C12468B f8589h;

    /* renamed from: a */
    public final C12470D f8590a;

    /* renamed from: b */
    public final C11862s f8591b;

    /* renamed from: d */
    public volatile C2366b2 f8593d;

    /* renamed from: e */
    public volatile String f8594e;

    /* renamed from: c */
    public final ConcurrentHashMap f8592c = new ConcurrentHashMap();

    /* renamed from: f */
    public final Object f8595f = new Object();

    static {
        Pattern pattern = C12468B.f52508d;
        f8588g = AbstractC12474H.m19727g("application/json");
        f8589h = AbstractC12474H.m19727g("application/x-www-form-urlencoded");
    }

    public C2380c2(C12470D c12470d, C11862s c11862s) {
        this.f8590a = c12470d;
        this.f8591b = c11862s;
    }

    /* renamed from: b */
    public static C12503x m4519b() {
        C5144k0 c5144k0 = new C5144k0(4);
        c5144k0.m8398b("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c5144k0.m8398b("Accept", "application/json, text/plain, */*");
        c5144k0.m8398b("Referer", "https://www.animeonsen.xyz/");
        c5144k0.m8398b("Origin", "https://www.animeonsen.xyz");
        return c5144k0.m8404h();
    }

    /* renamed from: e */
    public static double m4520e(String str, List list) {
        Double valueOf;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            double m4176p = AbstractC2017B9.m4176p((String) it.next(), str);
            while (it.hasNext()) {
                m4176p = Math.max(m4176p, AbstractC2017B9.m4176p((String) it.next(), str));
            }
            valueOf = Double.valueOf(m4176p);
        } else {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.doubleValue();
        }
        return 0.0d;
    }

    /* renamed from: a */
    public final C11869z m4521a(String str) {
        String m19048e;
        String str2;
        Integer m19051h;
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://api.animeonsen.xyz/v4/" + str);
        c12472f.m19716f(m4519b());
        synchronized (this.f8595f) {
            C2366b2 c2366b2 = this.f8593d;
            if (c2366b2 != null) {
                if (System.currentTimeMillis() >= c2366b2.m4496a()) {
                    c2366b2 = null;
                }
                if (c2366b2 != null) {
                    str2 = c2366b2.m4497b();
                }
            }
            C12472F c12472f2 = new C12472F();
            c12472f2.m19719i("https://auth.animeonsen.xyz/oauth/token");
            c12472f2.m19716f(m4519b());
            c12472f2.m19717g("POST", C12481b.m19748d("client_id=f296be26-28b5-4358-b5a1-6259575e23b7&client_secret=349038c4157d0480784753841217270c3c5b35f4281eaee029de21cb04084235&grant_type=client_credentials", f8589h));
            C11869z m4523d = m4523d(c12472f2.m19712b());
            if (m4523d == null) {
                throw new IllegalStateException("AnimeOnsen token response was not JSON");
            }
            Object obj = m4523d.get("access_token");
            AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
            if (abstractC11841E == null || (m19048e = AbstractC11858o.m19048e(abstractC11841E)) == null) {
                throw new IllegalStateException("AnimeOnsen token response carried no access_token");
            }
            Object obj2 = m4523d.get("expires_in");
            AbstractC11841E abstractC11841E2 = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
            this.f8593d = new C2366b2((System.currentTimeMillis() + (((abstractC11841E2 == null || (m19051h = AbstractC11858o.m19051h(abstractC11841E2)) == null) ? 3600 : m19051h.intValue()) * 1000)) - 60000, m19048e);
            str2 = m19048e;
        }
        c12472f.m19715e("Authorization", "Bearer " + str2);
        c12472f.m19714d();
        return m4523d(c12472f.m19712b());
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x023e, code lost:
    
        if ((r0 != null ? r0.doubleValue() : 0.0d) >= 0.6d) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[LOOP:4: B:50:0x00ee->B:74:?, LOOP_END, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2312X1 m4522c(Media media) {
        Object next;
        Double valueOf;
        Double valueOf2;
        C2312X1 c2312x1;
        Double valueOf3;
        Object m7903z;
        C2312X1 c2312x12;
        Object m7903z2;
        ConcurrentHashMap concurrentHashMap = this.f8592c;
        C2312X1 c2312x13 = (C2312X1) concurrentHashMap.get(Integer.valueOf(media.getId()));
        if (c2312x13 != null) {
            return c2312x13;
        }
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getUserPreferred()});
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
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        List<String> m2295G0 = AbstractC1147p.m2295G0(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (String str : m2295G0) {
            try {
                C7047n c7047n = AbstractC2299W1.f8329a;
                m7903z2 = AbstractC2299W1.m4439b(m4524f(str));
            } catch (Throwable th) {
                m7903z2 = AbstractC4759u.m7903z(th);
            }
            Object obj3 = C1157z.f3959m;
            if (m7903z2 instanceof C0913l) {
                m7903z2 = obj3;
            }
            AbstractC1154w.m2361v0(arrayList3, (Iterable) m7903z2);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        while (i8 < size3) {
            Object obj4 = arrayList3.get(i8);
            i8++;
            if (hashSet.add(((C2286V1) obj4).m4432a())) {
                arrayList4.add(obj4);
            }
        }
        if (arrayList4.isEmpty()) {
            throw new IllegalStateException("AnimeOnsen has no entry for this title");
        }
        Integer idMal = media.getIdMal();
        if (idMal != null) {
            for (C2286V1 c2286v1 : AbstractC1147p.m2326l1(arrayList4, 3)) {
                try {
                    C7047n c7047n2 = AbstractC2299W1.f8329a;
                    m7903z = AbstractC2299W1.m4438a(m4521a("content/" + c2286v1.m4432a() + "/extensive"));
                } catch (Throwable th2) {
                    m7903z = AbstractC4759u.m7903z(th2);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                C2273U1 c2273u1 = (C2273U1) m7903z;
                if (c2273u1 != null) {
                    if (!AbstractC5444k.m9023c(c2273u1.m4430b(), idMal)) {
                        c2273u1 = null;
                    }
                    if (c2273u1 != null) {
                        c2312x12 = new C2312X1(c2286v1.m4432a(), c2273u1.m4429a());
                        if (c2312x12 == null) {
                            c2312x1 = c2312x12;
                            break;
                        }
                    }
                }
                c2312x12 = null;
                if (c2312x12 == null) {
                }
            }
            c2312x1 = null;
        } else {
            Iterator it = arrayList4.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Iterator it2 = ((C2286V1) next).m4433b().iterator();
                    if (it2.hasNext()) {
                        double m4520e = m4520e((String) it2.next(), m2295G0);
                        while (it2.hasNext()) {
                            m4520e = Math.max(m4520e, m4520e((String) it2.next(), m2295G0));
                        }
                        valueOf = Double.valueOf(m4520e);
                    } else {
                        valueOf = null;
                    }
                    double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
                    do {
                        Object next2 = it.next();
                        Iterator it3 = ((C2286V1) next2).m4433b().iterator();
                        if (it3.hasNext()) {
                            double m4520e2 = m4520e((String) it3.next(), m2295G0);
                            while (it3.hasNext()) {
                                m4520e2 = Math.max(m4520e2, m4520e((String) it3.next(), m2295G0));
                            }
                            valueOf2 = Double.valueOf(m4520e2);
                        } else {
                            valueOf2 = null;
                        }
                        double doubleValue2 = valueOf2 != null ? valueOf2.doubleValue() : 0.0d;
                        if (Double.compare(doubleValue, doubleValue2) < 0) {
                            next = next2;
                            doubleValue = doubleValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            C2286V1 c2286v12 = (C2286V1) next;
            if (c2286v12 != null) {
                Iterator it4 = c2286v12.m4433b().iterator();
                if (it4.hasNext()) {
                    double m4520e3 = m4520e((String) it4.next(), m2295G0);
                    while (it4.hasNext()) {
                        m4520e3 = Math.max(m4520e3, m4520e((String) it4.next(), m2295G0));
                    }
                    valueOf3 = Double.valueOf(m4520e3);
                } else {
                    valueOf3 = null;
                }
            }
            c2286v12 = null;
            if (c2286v12 != null) {
                C7047n c7047n3 = AbstractC2299W1.f8329a;
                c2312x1 = new C2312X1(c2286v12.m4432a(), AbstractC2299W1.m4438a(m4521a("content/" + c2286v12.m4432a() + "/extensive")).m4429a());
            }
            c2312x1 = null;
        }
        if (c2312x1 == null) {
            throw new IllegalStateException("AnimeOnsen has no confirmed match for this title");
        }
        if (c2312x1.m4447a() <= 0) {
            throw new IllegalStateException("AnimeOnsen lists no episodes for this title");
        }
        concurrentHashMap.put(Integer.valueOf(media.getId()), c2312x1);
        return c2312x1;
    }

    /* renamed from: d */
    public final C11869z m4523d(C1497g c1497g) {
        Object m7903z;
        C12476J m2010f = this.f8590a.m19710b(c1497g).m2010f();
        try {
            if (!m2010f.m19739e()) {
                throw new IllegalStateException(("AnimeOnsen answered HTTP " + m2010f.f52603p + " for " + ((C12505z) c1497g.f5254b).m19787b()).toString());
            }
            Object obj = null;
            try {
                C11862s c11862s = this.f8591b;
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
                Object m19040d = c11862s.m19040d(m19744m);
                m7903z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (!(m7903z instanceof C0913l)) {
                obj = m7903z;
            }
            C11869z c11869z = (C11869z) obj;
            m2010f.close();
            return c11869z;
        } finally {
        }
    }

    /* renamed from: f */
    public final C11869z m4524f(String str) {
        String str2;
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://search.animeonsen.xyz/indexes/content/search");
        c12472f.m19716f(m4519b());
        synchronized (this.f8595f) {
            str2 = this.f8594e;
            if (str2 == null) {
                C12472F c12472f2 = new C12472F();
                c12472f2.m19719i("https://www.animeonsen.xyz/");
                c12472f2.m19716f(m4519b());
                c12472f2.m19714d();
                C12476J m2010f = this.f8590a.m19710b(c12472f2.m19712b()).m2010f();
                try {
                    if (!m2010f.m19739e()) {
                        throw new IllegalStateException(("AnimeOnsen landing page answered HTTP " + m2010f.f52603p).toString());
                    }
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    m2010f.close();
                    str2 = AbstractC2299W1.m4440c(m19744m);
                    if (str2 == null) {
                        throw new IllegalStateException("AnimeOnsen published no search token");
                    }
                    this.f8594e = str2;
                } finally {
                }
            }
        }
        c12472f.m19715e("Authorization", "Bearer ".concat(str2));
        c12472f.m19717g("POST", C12481b.m19748d(this.f8591b.m19039c(C2352a2.Companion.serializer(), new C2352a2(str)), f8588g));
        return m4523d(c12472f.m19712b());
    }
}

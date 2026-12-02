package p091K4;

import android.content.SharedPreferences;
import com.anilili.data.model.Media;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import p005A4.AbstractC0165m;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p009B0.C0307x;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1120B;
import p050F6.C1157z;
import p059G6.C1326d;
import p068H7.C1497g;
import p070I0.C1639s;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p129P.AbstractC3488b;
import p136P7.C3591m;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p304j$.util.Map;
import p304j$.util.concurrent.ConcurrentHashMap;
import p311j5.AbstractC8939a;
import p333m0.AbstractC10108l;
import p357o7.ExecutorC10362d;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12481b;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: K4.g0 */
/* loaded from: classes.dex */
public final class C2434g0 {

    /* renamed from: j */
    public static final C12468B f8805j;

    /* renamed from: k */
    public static final C7047n f8806k;

    /* renamed from: l */
    public static final C7047n f8807l;

    /* renamed from: a */
    public final C12470D f8808a;

    /* renamed from: b */
    public final C11862s f8809b;

    /* renamed from: c */
    public final C2244S f8810c;

    /* renamed from: d */
    public final C2587r f8811d;

    /* renamed from: e */
    public final C2643v f8812e;

    /* renamed from: f */
    public final InterfaceC5044e f8813f;

    /* renamed from: g */
    public final ConcurrentHashMap f8814g;

    /* renamed from: h */
    public final C2147L f8815h;

    /* renamed from: i */
    public final C2021C f8816i;

    static {
        Pattern pattern = C12468B.f52508d;
        f8805j = AbstractC12474H.m19727g("application/json");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f8806k = AbstractC8939a.m14909c("\\.(?:m3u8|mp4)(?:[?#]|$)");
        f8807l = AbstractC8939a.m14909c("(?:player|embed)[^/?]*\\.html(?:[?#]|$)");
    }

    public C2434g0(C12470D c12470d, C11862s c11862s, C0307x c0307x) {
        C2587r c2587r = new C2587r();
        C2643v c2643v = new C2643v();
        C1639s c1639s = new C1639s(2, C2503l.f9042a, C2503l.class, "request", "request(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 1);
        C2244S c2244s = AbstractC2217Q.f8065a;
        AbstractC5444k.m9028h(c2244s, "protocol");
        this.f8808a = c12470d;
        this.f8809b = c11862s;
        this.f8810c = c2244s;
        this.f8811d = c2587r;
        this.f8812e = c2643v;
        this.f8813f = c1639s;
        this.f8814g = new ConcurrentHashMap();
        this.f8815h = new C2147L(c12470d, c11862s, c2244s, c0307x);
        this.f8816i = new C2021C(c12470d, c11862s);
    }

    /* renamed from: d */
    public static C2310X m4621d(C11869z c11869z) {
        boolean z8;
        Object obj = c11869z.get("errors");
        Iterable<AbstractC11857n> iterable = obj instanceof C11849f ? (C11849f) obj : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n : iterable) {
            C11869z c11869z2 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            if (c11869z2 != null) {
                arrayList.add(c11869z2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z9 = false;
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            String m4626t = m4626t("message", (C11869z) obj2);
            if (m4626t != null) {
                arrayList2.add(m4626t);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj3 = arrayList.get(i9);
            i9++;
            Object obj4 = ((C11869z) obj3).get("extensions");
            C11869z c11869z3 = obj4 instanceof C11869z ? (C11869z) obj4 : null;
            AbstractC11857n abstractC11857n2 = c11869z3 != null ? (AbstractC11857n) c11869z3.get("exception") : null;
            C11869z c11869z4 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
            AbstractC1154w.m2361v0(arrayList3, AbstractC1145n.m2276j0(new String[]{c11869z3 != null ? m4626t("code", c11869z3) : null, c11869z4 != null ? m4626t("code", c11869z4) : null}));
        }
        String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2317c1(arrayList2, arrayList3), "; ", null, null, 0, null, null, 62);
        if (AbstractC7049p.m12354c1(m2306R0)) {
            m2306R0 = "Unknown AllAnime route error";
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList2, arrayList3);
        if (!m2317c1.isEmpty()) {
            int size3 = m2317c1.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj5 = m2317c1.get(i10);
                i10++;
                if (AbstractC7049p.m12340O0((String) obj5, "NEED_CAPTCHA", true)) {
                    z8 = true;
                    break;
                }
            }
        }
        z8 = false;
        if (!arrayList3.isEmpty()) {
            int size4 = arrayList3.size();
            int i11 = 0;
            while (i11 < size4) {
                Object obj6 = arrayList3.get(i11);
                i11++;
                if (AbstractC7056w.m12391I0((String) obj6, "AA_CRYPTO", true)) {
                    break;
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size5 = arrayList2.size();
            int i12 = 0;
            while (i12 < size5) {
                Object obj7 = arrayList2.get(i12);
                i12++;
                if (AbstractC7049p.m12340O0((String) obj7, "AA_CRYPTO", true)) {
                    z9 = true;
                }
            }
        }
        return new C2310X(m2306R0, z8, z9);
    }

    /* renamed from: j */
    public static Integer m4622j(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19051h(abstractC11841E);
        }
        return null;
    }

    /* renamed from: k */
    public static void m4623k(String str, Throwable th) {
        try {
            C3057n0.f11008a.m5419t(str, th);
        } catch (Throwable th2) {
            AbstractC4759u.m7903z(th2);
        }
    }

    /* renamed from: m */
    public static String m4624m(String str, String str2) {
        if (str2 == null || AbstractC7049p.m12354c1(str2)) {
            str2 = null;
        }
        if (AbstractC7049p.m12354c1(str)) {
            str = null;
        }
        return AbstractC1147p.m2306R0(AbstractC1147p.m2297I0(AbstractC1148q.m2345h0("MKissa", str2, str)), " ", null, null, 0, null, null, 62);
    }

    /* renamed from: s */
    public static StreamItem m4625s(String str, String str2, String str3, String str4) {
        return new StreamItem(str, str2, str3, str4, "https://allanime.day/", false, null, null, null, null, false, 0L, null, null, 16128, null);
    }

    /* renamed from: t */
    public static String m4626t(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }

    /* renamed from: u */
    public static List m4627u(Media media) {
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

    /* renamed from: a */
    public final void m4628a(C12472F c12472f) {
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        this.f8810c.getClass();
        c12472f.m19715e("Referer", "https://youtu-chan.com/");
        c12472f.m19715e("Origin", "https://youtu-chan.com");
        c12472f.m19715e("Accept", "application/json, */*");
    }

    /* renamed from: b */
    public final Object m4629b(String str, C12473G c12473g) {
        Object m7903z;
        Object m7903z2;
        C2643v c2643v = this.f8812e;
        c2643v.getClass();
        AbstractC5444k.m9028h(str, "endpoint");
        InterfaceC5040a interfaceC5040a = c2643v.f9480b;
        long longValue = ((Number) interfaceC5040a.mo15a()).longValue();
        ConcurrentHashMap concurrentHashMap = c2643v.f9481c;
        Long l8 = (Long) concurrentHashMap.get(str);
        if (longValue < (l8 != null ? l8.longValue() : 0L)) {
            return AbstractC4759u.m7903z(new IllegalStateException("AllAnime catalog route is cooling down after an outage"));
        }
        try {
            m7903z = m4636l(str, c12473g);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            concurrentHashMap.remove(str);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null && AbstractC4802a.m7952w(m1988a)) {
            concurrentHashMap.put(str, Long.valueOf(((Number) interfaceC5040a.mo15a()).longValue() + c2643v.f9479a));
            try {
                C12504y c12504y = new C12504y();
                c12504y.m19782i(null, str);
                m7903z2 = c12504y.m19777d().f52735d;
            } catch (Throwable th2) {
                m7903z2 = AbstractC4759u.m7903z(th2);
            }
            if (m7903z2 instanceof C0913l) {
                m7903z2 = "unknown";
            }
            m4623k("AllAnime catalog route on " + ((String) m7903z2) + " cooling down after an outage", m1988a);
        }
        return m7903z;
    }

    /* renamed from: c */
    public final void m4630c(C12472F c12472f, String str) {
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        C2244S c2244s = this.f8810c;
        c12472f.m19715e("Origin", c2244s.f8140a);
        c12472f.m19715e("Referer", c2244s.f8140a.concat("/anime/"));
        c12472f.m19715e("Accept", "application/json, */*");
        c12472f.m19715e("x-build-id", str);
    }

    /* renamed from: e */
    public final String m4631e(C1497g c1497g) {
        C12476J m2010f = this.f8808a.m19710b(c1497g).m2010f();
        try {
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            if (!m2010f.m19739e()) {
                throw new C2035D(m2010f.f52603p, AbstractC7049p.m12332D1(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, m19744m));
            }
            m2010f.close();
            return m19744m;
        } finally {
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [E6.g, java.lang.Object] */
    /* renamed from: f */
    public final C2323Y m4632f(String str, String str2, int i8, C2531n c2531n) {
        C2119J c2119j;
        String str3;
        String str4;
        C2531n c2531n2;
        int i9;
        Object m7903z;
        C3591m m5105j;
        C2284V e3 = null;
        int i10 = 0;
        while (i10 < 3) {
            C2147L c2147l = this.f8815h;
            boolean z8 = i10 > 0;
            synchronized (c2147l) {
                if (!z8) {
                    C2119J c2119j2 = c2147l.f7785f;
                    if (c2119j2 != null) {
                        if (((Number) c2147l.f7784e.mo15a()).longValue() >= c2119j2.m4261c()) {
                            c2119j2 = null;
                        }
                        if (c2119j2 != null) {
                            c2119j = c2119j2;
                            str3 = str;
                            str4 = str2;
                            c2531n2 = c2531n;
                            i9 = i8;
                        }
                    }
                }
                C2105I m4288e = c2147l.m4288e(z8);
                if (m4288e == null) {
                    throw new IllegalStateException("Unable to obtain MKissa build material");
                }
                C2077G m4284a = c2147l.m4284a(m4288e);
                if (m4284a == null) {
                    c2147l.f7782c.getClass();
                    if (AbstractC7049p.m12354c1("")) {
                        c2147l.f7783d.m738q();
                        m4288e = c2147l.m4288e(true);
                        if (m4288e == null) {
                            throw new IllegalStateException("Unable to refresh MKissa build material");
                        }
                        m4284a = c2147l.m4284a(m4288e);
                    }
                }
                C2077G c2077g = m4284a;
                C2105I c2105i = m4288e;
                if (c2077g == null) {
                    throw new IllegalStateException("Unable to obtain MKissa crypto material");
                }
                try {
                    String m4247c = c2077g.m4247c();
                    AbstractC5444k.m9028h(m4247c, "value");
                    C3591m c3591m = C3591m.f12992p;
                    m5105j = C2792A.m5105j(m4247c);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m5105j == null) {
                    throw new IllegalArgumentException("Invalid Base64");
                }
                m7903z = m5105j.mo6604r();
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                byte[] bArr = (byte[]) m7903z;
                if (bArr == null) {
                    throw new IllegalStateException("MKissa returned invalid key material");
                }
                byte[] m4345c = C2203P.m4345c(c2105i.m4253b(), bArr);
                if (m4345c == null) {
                    throw new IllegalStateException("MKissa returned incomplete key material");
                }
                if (!c2105i.m4252a().m4606c().isEmpty()) {
                    C0307x c0307x = c2147l.f7783d;
                    String m4289f = c2147l.m4289f(c2105i.m4252a());
                    c0307x.getClass();
                    AbstractC5444k.m9028h(m4289f, "value");
                    ((SharedPreferences) c0307x.f990n.getValue()).edit().putString("mkissa_client_build", m4289f).apply();
                }
                C2119J c2119j3 = new C2119J(c2077g.m4245a(), 21600000 + ((Number) c2147l.f7784e.mo15a()).longValue(), c2105i.m4252a().m4604a(), m4345c);
                c2147l.f7785f = c2119j3;
                C3057n0.f11008a.m5415e("AllAnime MKissa crypto ready build=" + c2119j3.m4259a() + " epoch=" + c2119j3.m4260b());
                c2119j = c2119j3;
                str3 = str;
                str4 = str2;
                i9 = i8;
                c2531n2 = c2531n;
            }
            try {
                return m4633g(str3, str4, i9, c2531n2, c2119j);
            } catch (C2284V e8) {
                e3 = e8;
                this.f8815h.m4287d(i10 >= 1);
                i10++;
                m4623k("AllAnime current crypto rejected attempt=" + i10, e3);
            }
        }
        if (e3 == null) {
            throw new IllegalStateException("AllAnime current crypto failed");
        }
        throw e3;
    }

    /* renamed from: g */
    public final C2323Y m4633g(String str, String str2, int i8, C2531n c2531n, C2119J c2119j) {
        C1497g m19712b;
        AbstractC11857n abstractC11857n;
        byte[] m4262d = c2119j.m4262d();
        long m4260b = c2119j.m4260b();
        String m4259a = c2119j.m4259a();
        C2244S c2244s = this.f8810c;
        c2244s.getClass();
        String str3 = c2244s.f8141b;
        String m4349h = C2203P.m4349h(m4262d, m4260b, m4259a, str3);
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16139r0(c11837a, "showId", str);
        AbstractC10108l.m16139r0(c11837a, "translationType", AbstractC5444k.m9023c(str2, "dub") ? "dub" : "sub");
        AbstractC10108l.m16139r0(c11837a, "episodeString", String.valueOf(i8));
        C11869z m19033a = c11837a.m19033a();
        C11837A c11837a2 = new C11837A();
        C11837A c11837a3 = new C11837A();
        AbstractC10108l.m16138q0(c11837a3, "version", 1);
        c2244s.getClass();
        AbstractC10108l.m16139r0(c11837a3, "sha256Hash", "f4662f4b7510b26795dd53ef824a0bf1740fbbc5d1273fab18222ac831bca8d0");
        c11837a2.m19034b("persistedQuery", c11837a3.m19033a());
        AbstractC10108l.m16139r0(c11837a2, "k", str3);
        AbstractC10108l.m16139r0(c11837a2, "aaReq", m4349h);
        if (c2531n != null) {
            C11837A c11837a4 = new C11837A();
            AbstractC10108l.m16139r0(c11837a4, "token", c2531n.f9130a);
            AbstractC10108l.m16139r0(c11837a4, "provider", c2531n.f9131b);
            c11837a2.m19034b("captcha", c11837a4.m19033a());
        }
        C11869z m19033a2 = c11837a2.m19033a();
        if (c2531n == null) {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, "https://api.mkissa.net/api");
            C12504y m19791f = c12504y.m19777d().m19791f();
            m19791f.m19776c("variables", m19033a.toString());
            m19791f.m19776c("extensions", m19033a2.toString());
            C12505z m19777d = m19791f.m19777d();
            C12472F c12472f = new C12472F();
            c12472f.f52579a = m19777d;
            c12472f.m19714d();
            m4630c(c12472f, c2119j.m4259a());
            m19712b = c12472f.m19712b();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C12473G m19748d = C12481b.m19748d(new C11869z(linkedHashMap).toString(), f8805j);
            C12472F c12472f2 = new C12472F();
            c12472f2.m19719i("https://api.mkissa.net/api");
            c12472f2.m19717g("POST", m19748d);
            m4630c(c12472f2, c2119j.m4259a());
            c12472f2.m19715e("Content-Type", "application/json");
            m19712b = c12472f2.m19712b();
        }
        String m4631e = m4631e(m19712b);
        C11862s c11862s = this.f8809b;
        AbstractC11857n m19040d = c11862s.m19040d(m4631e);
        C11869z c11869z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
        if (c11869z == null) {
            throw new IllegalStateException("AllAnime returned invalid source data");
        }
        C2310X m4621d = m4621d(c11869z);
        if (m4621d != null) {
            String m4445b = m4621d.m4445b();
            if (m4621d.m4446c()) {
                throw new C2517m(true);
            }
            if (m4621d.m4444a()) {
                AbstractC5444k.m9028h(m4445b, "message");
                throw new C2284V(m4445b);
            }
            if (AbstractC7049p.m12340O0(m4445b, "too many requests", true)) {
                throw new C2297W(m4445b);
            }
            throw new IllegalStateException("AllAnime current route error: ".concat(AbstractC7049p.m12332D1(240, m4445b)).toString());
        }
        Object obj = c11869z.get("data");
        C11869z c11869z2 = obj instanceof C11869z ? (C11869z) obj : null;
        if (c11869z2 == null) {
            throw new IllegalStateException("AllAnime returned no source data");
        }
        String m4626t = m4626t("tobeparsed", c11869z2);
        if (m4626t == null || AbstractC7049p.m12354c1(m4626t)) {
            abstractC11857n = (AbstractC11857n) c11869z2.get("episode");
            if (abstractC11857n == null) {
                throw new IllegalStateException("AllAnime current source payload missing");
            }
        } else {
            String m4344b = C2203P.m4344b(m4626t, c2119j.m4262d());
            if (m4344b == null || (abstractC11857n = c11862s.m19040d(m4344b)) == null) {
                throw new C2284V("AllAnime current response could not be decrypted");
            }
        }
        List m4789d = AbstractC2559p.m4789d(abstractC11857n);
        if (!m4789d.isEmpty()) {
            return new C2323Y(m4789d, AbstractC2559p.m4790e(abstractC11857n), EnumC2336Z.f8424m);
        }
        C11869z c11869z3 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        Set keySet = c11869z3 != null ? c11869z3.f50184m.keySet() : null;
        if (keySet == null) {
            keySet = C1120B.f3914m;
        }
        List m2323i1 = AbstractC1147p.m2323i1(keySet);
        StringBuilder m519t = AbstractC0203L.m519t("AllAnime current source payload empty show=", str, " audio=", str2, " episode=");
        m519t.append(i8);
        m519t.append(" keys=");
        m519t.append(m2323i1);
        throw new IllegalStateException(m519t.toString().toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ed, code lost:
    
        if (r4 != null) goto L33;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2323Y m4634h(String str, int i8, String str2) {
        AbstractC11857n abstractC11857n;
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16139r0(c11837a, "showId", str);
        AbstractC10108l.m16139r0(c11837a, "translationType", AbstractC5444k.m9023c(str2, "dub") ? "dub" : "sub");
        AbstractC10108l.m16139r0(c11837a, "episodeString", String.valueOf(i8));
        C11869z m19033a = c11837a.m19033a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0158f c0158f = new C0158f(8, this);
        C11837A c11837a2 = new C11837A();
        c0158f.mo350c(c11837a2);
        C11869z c11869z = new C11869z(linkedHashMap);
        this.f8810c.getClass();
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, "https://api.allanime.day/api");
        C12504y m19791f = c12504y.m19777d().m19791f();
        m19791f.m19776c("variables", m19033a.toString());
        m19791f.m19776c("extensions", c11869z.toString());
        C12505z m19777d = m19791f.m19777d();
        C12472F c12472f = new C12472F();
        c12472f.f52579a = m19777d;
        c12472f.m19714d();
        m4628a(c12472f);
        AbstractC11857n m19040d = this.f8809b.m19040d(m4631e(c12472f.m19712b()));
        C11869z c11869z2 = m19040d instanceof C11869z ? (C11869z) m19040d : null;
        if (c11869z2 == null) {
            throw new IllegalStateException("AllAnime returned invalid legacy source data");
        }
        C2310X m4621d = m4621d(c11869z2);
        if (m4621d != null) {
            if (m4621d.m4446c()) {
                throw new C2517m(false);
            }
            throw new IllegalStateException("AllAnime legacy route error: ".concat(AbstractC7049p.m12332D1(240, m4621d.m4445b())));
        }
        Object obj = c11869z2.get("data");
        C11869z c11869z3 = obj instanceof C11869z ? (C11869z) obj : null;
        if (c11869z3 == null) {
            throw new IllegalStateException("AllAnime returned no legacy source data");
        }
        String m4626t = m4626t("tobeparsed", c11869z3);
        if (m4626t != null) {
            String str3 = AbstractC7049p.m12354c1(m4626t) ? null : m4626t;
            if (str3 != null) {
                abstractC11857n = AbstractC2559p.m4787b(str3);
            }
        }
        abstractC11857n = (AbstractC11857n) c11869z3.get("episode");
        return new C2323Y(AbstractC2559p.m4789d(abstractC11857n), AbstractC2559p.m4790e(abstractC11857n), EnumC2336Z.f8425n);
    }

    /* renamed from: i */
    public final C2323Y m4635i(String str, int i8, String str2) {
        Object m7903z;
        Object m7903z2;
        C2587r c2587r = this.f8811d;
        if (((Number) c2587r.f9310b.mo15a()).longValue() < c2587r.f9311c) {
            IllegalStateException illegalStateException = new IllegalStateException("AllAnime current route temporarily suppressed after a protocol mismatch");
            this.f8810c.getClass();
            m4623k("AllAnime mkissa-dynamic-v1 current route skipped show=" + str + " audio=" + str2 + " episode=" + i8 + "; using legacy", illegalStateException);
            return m4634h(str, i8, str2);
        }
        try {
            this.f8810c.getClass();
            try {
                m7903z2 = m4632f(str, str2, i8, null);
            } catch (Throwable th) {
                m7903z2 = AbstractC4759u.m7903z(th);
            }
            Throwable m1988a = C0914m.m1988a(m7903z2);
            if (m1988a != null) {
                if (m1988a instanceof C2517m) {
                    throw m1988a;
                }
                if (m1988a instanceof C2297W) {
                    throw m1988a;
                }
                if (AbstractC4802a.m7952w(m1988a)) {
                    throw m1988a;
                }
                this.f8811d.getClass();
                if (C2587r.m4818a(m1988a)) {
                    throw m1988a;
                }
                m4623k("AllAnime mkissa-dynamic-v1 current source route failed; retrying once", m1988a);
                m7903z2 = m4632f(str, str2, i8, null);
            }
            m7903z = (C2323Y) m7903z2;
        } catch (Throwable th2) {
            m7903z = AbstractC4759u.m7903z(th2);
        }
        C2323Y c2323y = (C2323Y) (m7903z instanceof C0913l ? null : m7903z);
        if (c2323y != null) {
            C2323Y c2323y2 = c2323y.m4467a().isEmpty() ? null : c2323y;
            if (c2323y2 != null) {
                this.f8811d.m4819b();
                return c2323y2;
            }
        }
        Throwable m1988a2 = C0914m.m1988a(m7903z);
        if (m1988a2 == null) {
            m1988a2 = new IllegalStateException("AllAnime current source route returned no sources");
        }
        if (m1988a2 instanceof C2517m) {
            throw m1988a2;
        }
        C2587r c2587r2 = this.f8811d;
        synchronized (c2587r2) {
            if (C2587r.m4818a(m1988a2)) {
                c2587r2.f9311c = ((Number) c2587r2.f9310b.mo15a()).longValue() + c2587r2.f9309a;
                this.f8810c.getClass();
                m4623k("AllAnime mkissa-dynamic-v1 current route disabled temporarily after protocol mismatch", m1988a2);
            }
        }
        this.f8810c.getClass();
        m4623k("AllAnime mkissa-dynamic-v1 current route failed show=" + str + " audio=" + str2 + " episode=" + i8 + "; trying legacy", m1988a2);
        return m4634h(str, i8, str2);
    }

    /* renamed from: l */
    public final C11869z m4636l(String str, C12473G c12473g) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19717g("POST", c12473g);
        m4628a(c12472f);
        AbstractC11857n m19040d = this.f8809b.m19040d(m4631e(c12472f.m19712b()));
        C11869z c11869z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
        if (c11869z == null) {
            throw new IllegalStateException("MKissa returned invalid catalog data");
        }
        C2310X m4621d = m4621d(c11869z);
        if (m4621d == null) {
            return c11869z;
        }
        throw new IllegalStateException("MKissa catalog route error: ".concat(AbstractC7049p.m12332D1(240, m4621d.m4445b())).toString());
    }

    /* renamed from: n */
    public final C2258T m4637n(String str, Media media) {
        Object next;
        Double valueOf;
        Double valueOf2;
        Double valueOf3;
        Object obj;
        Object m7903z;
        Object m7903z2;
        List<String> m4627u = m4627u(media);
        ArrayList arrayList = new ArrayList();
        for (String str2 : m4627u) {
            try {
                String str3 = "AllAnime title search query=" + AbstractC7049p.m12332D1(80, str2);
                try {
                    m7903z2 = m4638o(str2, str, media.isAdult());
                } catch (Throwable th) {
                    m7903z2 = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z2);
                if (m1988a != null) {
                    if (m1988a instanceof C2297W) {
                        throw m1988a;
                    }
                    if (AbstractC4802a.m7952w(m1988a)) {
                        throw m1988a;
                    }
                    m4623k(str3 + " failed; retrying once", m1988a);
                    m7903z2 = m4638o(str2, str, media.isAdult());
                }
                m7903z = (List) m7903z2;
            } catch (Throwable th2) {
                m7903z = AbstractC4759u.m7903z(th2);
            }
            Throwable m1988a2 = C0914m.m1988a(m7903z);
            if (m1988a2 != null) {
                m4623k("AllAnime title search failed query=".concat(AbstractC7049p.m12332D1(80, str2)), m1988a2);
            }
            C1157z c1157z = C1157z.f3959m;
            if (m7903z instanceof C0913l) {
                m7903z = c1157z;
            }
            AbstractC1154w.m2361v0(arrayList, (Iterable) m7903z);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            if (hashSet.add(((C2258T) obj2).m4414b())) {
                arrayList2.add(obj2);
            }
        }
        Integer idMal = media.getIdMal();
        if (idMal != null) {
            int intValue = idMal.intValue();
            int size2 = arrayList2.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList2.get(i10);
                i10++;
                Integer m4415c = ((C2258T) obj).m4415c();
                if (m4415c != null && m4415c.intValue() == intValue) {
                    break;
                }
            }
            C2258T c2258t = (C2258T) obj;
            if (c2258t != null) {
                return c2258t;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        while (i8 < size3) {
            Object obj3 = arrayList2.get(i8);
            i8++;
            Integer m4415c2 = ((C2258T) obj3).m4415c();
            Integer idMal2 = media.getIdMal();
            if (m4415c2 == null || idMal2 == null || m4415c2.equals(idMal2)) {
                arrayList3.add(obj3);
            }
        }
        Iterator it = arrayList3.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                C2258T c2258t2 = (C2258T) next;
                Iterator it2 = m4627u(media).iterator();
                if (it2.hasNext()) {
                    String str4 = (String) it2.next();
                    C7047n c7047n = AbstractC2017B9.f7277a;
                    double m4175o = AbstractC2017B9.m4175o(str4, c2258t2.m4416d());
                    String m4413a = c2258t2.m4413a();
                    if (m4413a == null) {
                        m4413a = "";
                    }
                    double max = Math.max(m4175o, AbstractC2017B9.m4175o(str4, m4413a));
                    while (it2.hasNext()) {
                        String str5 = (String) it2.next();
                        C7047n c7047n2 = AbstractC2017B9.f7277a;
                        double m4175o2 = AbstractC2017B9.m4175o(str5, c2258t2.m4416d());
                        String m4413a2 = c2258t2.m4413a();
                        if (m4413a2 == null) {
                            m4413a2 = "";
                        }
                        max = Math.max(max, Math.max(m4175o2, AbstractC2017B9.m4175o(str5, m4413a2)));
                    }
                    valueOf = Double.valueOf(max);
                } else {
                    valueOf = null;
                }
                double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
                do {
                    Object next2 = it.next();
                    C2258T c2258t3 = (C2258T) next2;
                    Iterator it3 = m4627u(media).iterator();
                    if (it3.hasNext()) {
                        String str6 = (String) it3.next();
                        C7047n c7047n3 = AbstractC2017B9.f7277a;
                        double m4175o3 = AbstractC2017B9.m4175o(str6, c2258t3.m4416d());
                        String m4413a3 = c2258t3.m4413a();
                        if (m4413a3 == null) {
                            m4413a3 = "";
                        }
                        double max2 = Math.max(m4175o3, AbstractC2017B9.m4175o(str6, m4413a3));
                        while (it3.hasNext()) {
                            String str7 = (String) it3.next();
                            C7047n c7047n4 = AbstractC2017B9.f7277a;
                            double m4175o4 = AbstractC2017B9.m4175o(str7, c2258t3.m4416d());
                            String m4413a4 = c2258t3.m4413a();
                            if (m4413a4 == null) {
                                m4413a4 = "";
                            }
                            max2 = Math.max(max2, Math.max(m4175o4, AbstractC2017B9.m4175o(str7, m4413a4)));
                        }
                        valueOf2 = Double.valueOf(max2);
                    } else {
                        valueOf2 = null;
                    }
                    double doubleValue2 = valueOf2 != null ? valueOf2.doubleValue() : 0.0d;
                    if (Double.compare(doubleValue, doubleValue2) < 0) {
                        doubleValue = doubleValue2;
                        next = next2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        C2258T c2258t4 = (C2258T) next;
        if (c2258t4 == null) {
            throw new IllegalStateException("AllAnime match not found");
        }
        Iterator it4 = m4627u(media).iterator();
        if (it4.hasNext()) {
            String str8 = (String) it4.next();
            C7047n c7047n5 = AbstractC2017B9.f7277a;
            double m4175o5 = AbstractC2017B9.m4175o(str8, c2258t4.m4416d());
            String m4413a5 = c2258t4.m4413a();
            if (m4413a5 == null) {
                m4413a5 = "";
            }
            double max3 = Math.max(m4175o5, AbstractC2017B9.m4175o(str8, m4413a5));
            while (it4.hasNext()) {
                String str9 = (String) it4.next();
                C7047n c7047n6 = AbstractC2017B9.f7277a;
                double m4175o6 = AbstractC2017B9.m4175o(str9, c2258t4.m4416d());
                String m4413a6 = c2258t4.m4413a();
                if (m4413a6 == null) {
                    m4413a6 = "";
                }
                max3 = Math.max(max3, Math.max(m4175o6, AbstractC2017B9.m4175o(str9, m4413a6)));
            }
            valueOf3 = Double.valueOf(max3);
        } else {
            valueOf3 = null;
        }
        if ((valueOf3 != null ? valueOf3.doubleValue() : 0.0d) >= 0.35d) {
            return c2258t4;
        }
        throw new IllegalStateException("AllAnime title match was too weak");
    }

    /* renamed from: o */
    public final ArrayList m4638o(String str, String str2, boolean z8) {
        String m4626t;
        C2258T c2258t;
        Integer m4622j;
        Integer m4622j2;
        C11837A c11837a = new C11837A();
        C11837A c11837a2 = new C11837A();
        AbstractC10108l.m16137p0(c11837a2, "allowAdult", Boolean.valueOf(z8));
        AbstractC10108l.m16137p0(c11837a2, "allowUnknown", Boolean.FALSE);
        AbstractC10108l.m16139r0(c11837a2, "query", str);
        c11837a.m19034b("search", c11837a2.m19033a());
        AbstractC10108l.m16138q0(c11837a, "limit", 20);
        AbstractC10108l.m16138q0(c11837a, "page", 1);
        AbstractC10108l.m16139r0(c11837a, "translationType", AbstractC5444k.m9023c(str2, "dub") ? "dub" : "sub");
        AbstractC10108l.m16139r0(c11837a, "countryOrigin", "ALL");
        C11869z m19033a = c11837a.m19033a();
        C11837A c11837a3 = new C11837A();
        AbstractC10108l.m16139r0(c11837a3, "query", "query($search: SearchInput, $limit: Int, $page: Int, $translationType: VaildTranslationTypeEnumType, $countryOrigin: VaildCountryOriginEnumType) { shows(search: $search, limit: $limit, page: $page, translationType: $translationType, countryOrigin: $countryOrigin) { edges { _id name englishName malId availableEpisodes } } }");
        c11837a3.m19034b("variables", m19033a);
        C12473G m19748d = C12481b.m19748d(c11837a3.m19033a().toString(), f8805j);
        this.f8810c.getClass();
        Object m4629b = m4629b("https://api.mkissa.net/api", m19748d);
        C11869z c11869z = (C11869z) (m4629b instanceof C0913l ? null : m4629b);
        if (c11869z == null) {
            Throwable m1988a = C0914m.m1988a(m4629b);
            AbstractC5444k.m9025e(m1988a);
            m4623k("MKissa current catalog route failed; trying legacy AllAnime", m1988a);
            Object m4629b2 = m4629b("https://api.allanime.day/api", m19748d);
            AbstractC4759u.m7881Y(m4629b2);
            c11869z = (C11869z) m4629b2;
        }
        Object obj = c11869z.get("data");
        C11869z c11869z2 = obj instanceof C11869z ? (C11869z) obj : null;
        AbstractC11857n abstractC11857n = c11869z2 != null ? (AbstractC11857n) c11869z2.get("shows") : null;
        C11869z c11869z3 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        AbstractC11857n abstractC11857n2 = c11869z3 != null ? (AbstractC11857n) c11869z3.get("edges") : null;
        Iterable<AbstractC11857n> iterable = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n3 : iterable) {
            C11869z c11869z4 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
            if (c11869z4 == null || (m4626t = m4626t("_id", c11869z4)) == null) {
                c2258t = null;
            } else {
                String m4626t2 = m4626t("name", c11869z4);
                String str3 = m4626t2 == null ? m4626t : m4626t2;
                String m4626t3 = m4626t("englishName", c11869z4);
                Integer m4622j3 = m4622j("malId", c11869z4);
                Object obj2 = c11869z4.get("availableEpisodes");
                C11869z c11869z5 = obj2 instanceof C11869z ? (C11869z) obj2 : null;
                int i8 = 0;
                int intValue = (c11869z5 == null || (m4622j2 = m4622j("sub", c11869z5)) == null) ? 0 : m4622j2.intValue();
                Object obj3 = c11869z4.get("availableEpisodes");
                C11869z c11869z6 = obj3 instanceof C11869z ? (C11869z) obj3 : null;
                if (c11869z6 != null && (m4622j = m4622j("dub", c11869z6)) != null) {
                    i8 = m4622j.intValue();
                }
                c2258t = new C2258T(intValue, i8, m4622j3, m4626t, str3, m4626t3);
            }
            if (c2258t != null) {
                arrayList.add(c2258t);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4639p(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C2350a0 c2350a0;
        EnumC2975a enumC2975a;
        int i9;
        int i10;
        String str3;
        String str4;
        C2378c0 c2378c0;
        String str5;
        int i11;
        int i12;
        String str6;
        String str7;
        C2323Y c2323y;
        C2531n c2531n;
        if (abstractC3097c instanceof C2350a0) {
            c2350a0 = (C2350a0) abstractC3097c;
            int i13 = c2350a0.f8459u;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c2350a0.f8459u = i13 - Integer.MIN_VALUE;
                C2350a0 c2350a02 = c2350a0;
                Object obj = c2350a02.f8457s;
                enumC2975a = EnumC2975a.f10724m;
                i9 = c2350a02.f8459u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    try {
                        ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                        i10 = i8;
                        str3 = str;
                        str4 = str2;
                        try {
                            c2378c0 = new C2378c0(this, str3, str4, i10, null);
                        } catch (C2517m e3) {
                            e = e3;
                        }
                        try {
                            c2350a02.f8454p = str3;
                            str4 = str2;
                            try {
                                c2350a02.f8455q = str4;
                                i10 = i8;
                                c2350a02.f8456r = i10;
                                c2350a02.f8459u = 1;
                                obj = AbstractC7635F.m13216H(executorC10362d, c2378c0, c2350a02);
                                if (obj != enumC2975a) {
                                    str5 = str3;
                                    i11 = i10;
                                }
                            } catch (C2517m e8) {
                                e = e8;
                                i10 = i8;
                                if (!e.f9086m) {
                                }
                            }
                        } catch (C2517m e9) {
                            e = e9;
                            i10 = i8;
                            str4 = str2;
                            if (!e.f9086m) {
                            }
                        }
                    } catch (C2517m e10) {
                        e = e10;
                        i10 = i8;
                        str3 = str;
                    }
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            return obj;
                        }
                        i11 = c2350a02.f8456r;
                        str4 = c2350a02.f8454p;
                        AbstractC4759u.m7881Y(obj);
                        c2323y = (C2323Y) obj;
                        int i14 = i11;
                        C2323Y c2323y2 = c2323y;
                        ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                        C2364b0 c2364b0 = new C2364b0(this, c2323y2, str4, i14, null);
                        c2350a02.f8454p = null;
                        c2350a02.f8455q = null;
                        c2350a02.f8459u = 4;
                        Object m13216H = AbstractC7635F.m13216H(executorC10362d2, c2364b0, c2350a02);
                        return m13216H != enumC2975a ? enumC2975a : m13216H;
                    }
                    int i15 = c2350a02.f8456r;
                    String str8 = c2350a02.f8455q;
                    String str9 = c2350a02.f8454p;
                    AbstractC4759u.m7881Y(obj);
                    str6 = str8;
                    str7 = str9;
                    i12 = i15;
                    c2531n = (C2531n) obj;
                    if (c2531n != null) {
                        throw new IllegalStateException("AllAnime security check was cancelled");
                    }
                    ExecutorC10362d executorC10362d3 = AbstractC7655P.f31476b;
                    C2392d0 c2392d0 = new C2392d0(c2531n, this, str7, str6, i12, null);
                    c2350a02.f8454p = str6;
                    c2350a02.f8455q = null;
                    c2350a02.f8456r = i12;
                    c2350a02.f8459u = 3;
                    obj = AbstractC7635F.m13216H(executorC10362d3, c2392d0, c2350a02);
                    if (obj != enumC2975a) {
                        str4 = str6;
                        i11 = i12;
                        c2323y = (C2323Y) obj;
                        int i142 = i11;
                        C2323Y c2323y22 = c2323y;
                        ExecutorC10362d executorC10362d22 = AbstractC7655P.f31476b;
                        C2364b0 c2364b02 = new C2364b0(this, c2323y22, str4, i142, null);
                        c2350a02.f8454p = null;
                        c2350a02.f8455q = null;
                        c2350a02.f8459u = 4;
                        Object m13216H2 = AbstractC7635F.m13216H(executorC10362d22, c2364b02, c2350a02);
                        if (m13216H2 != enumC2975a) {
                        }
                    }
                }
                i11 = c2350a02.f8456r;
                str4 = c2350a02.f8455q;
                str5 = c2350a02.f8454p;
                try {
                    AbstractC4759u.m7881Y(obj);
                } catch (C2517m e11) {
                    e = e11;
                    String str10 = str5;
                    i10 = i11;
                    str3 = str10;
                    if (!e.f9086m) {
                        throw e;
                    }
                    this.f8810c.getClass();
                    c2350a02.f8454p = str3;
                    c2350a02.f8455q = str4;
                    c2350a02.f8456r = i10;
                    c2350a02.f8459u = 2;
                    obj = this.f8813f.mo3i("https://api.mkissa.net/captcha/turnstile", c2350a02);
                    if (obj != enumC2975a) {
                        i12 = i10;
                        str6 = str4;
                        str7 = str3;
                        c2531n = (C2531n) obj;
                        if (c2531n != null) {
                        }
                    }
                }
                c2323y = (C2323Y) obj;
                int i1422 = i11;
                C2323Y c2323y222 = c2323y;
                ExecutorC10362d executorC10362d222 = AbstractC7655P.f31476b;
                C2364b0 c2364b022 = new C2364b0(this, c2323y222, str4, i1422, null);
                c2350a02.f8454p = null;
                c2350a02.f8455q = null;
                c2350a02.f8459u = 4;
                Object m13216H22 = AbstractC7635F.m13216H(executorC10362d222, c2364b022, c2350a02);
                if (m13216H22 != enumC2975a) {
                }
            }
        }
        c2350a0 = new C2350a0(this, abstractC3097c);
        C2350a0 c2350a022 = c2350a0;
        Object obj2 = c2350a022.f8457s;
        enumC2975a = EnumC2975a.f10724m;
        i9 = c2350a022.f8459u;
        if (i9 != 0) {
        }
        c2323y = (C2323Y) obj2;
        int i14222 = i11;
        C2323Y c2323y2222 = c2323y;
        ExecutorC10362d executorC10362d2222 = AbstractC7655P.f31476b;
        C2364b0 c2364b0222 = new C2364b0(this, c2323y2222, str4, i14222, null);
        c2350a022.f8454p = null;
        c2350a022.f8455q = null;
        c2350a022.f8459u = 4;
        Object m13216H222 = AbstractC7635F.m13216H(executorC10362d2222, c2364b0222, c2350a022);
        if (m13216H222 != enumC2975a) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:247|248|(11:250|(1:252)(7:269|(1:271)(1:278)|(1:273)|274|275|276|277)|253|254|255|(1:257)|258|(1:260)|261|(2:263|264)(1:266)|265)|279|253|254|255|(0)|258|(0)|261|(0)(0)|265) */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x04fd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x04a3, code lost:
    
        if (r2.f52603p != 206) goto L231;
     */
    /* JADX WARN: Removed duplicated region for block: B:257:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0553 A[SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SourcesResult m4640q(C2323Y c2323y, String str, int i8) {
        C2244S c2244s;
        StreamItem copy;
        ArrayList arrayList;
        int i9;
        int i10;
        Object m7903z;
        Throwable m1988a;
        C12472F c12472f;
        C12476J m2010f;
        Throwable th;
        boolean z8;
        String lowerCase;
        ArrayList arrayList2;
        Iterator it;
        ArrayList arrayList3;
        String str2;
        String str3;
        Object obj;
        C2271U c2271u;
        C11869z c11869z;
        List list;
        String str4;
        Iterator it2;
        ArrayList arrayList4;
        String str5;
        String str6;
        List m7898t;
        String m4626t;
        C2434g0 c2434g0 = this;
        c2323y.getClass();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList m2334t1 = AbstractC1147p.m2334t1(c2323y.m4468b());
        boolean z9 = true;
        Iterator it3 = AbstractC1147p.m2324j1(c2323y.m4467a(), new C2133K(true ? 1 : 0)).iterator();
        while (true) {
            boolean hasNext = it3.hasNext();
            String str7 = "";
            c2244s = c2434g0.f8810c;
            if (!hasNext) {
                break;
            }
            C2545o c2545o = (C2545o) it3.next();
            if (AbstractC7056w.m12384B0(c2545o.m4775b(), "Ss-Hls", z9)) {
                arrayList2 = arrayList6;
                it = it3;
            } else {
                List list2 = AbstractC2559p.f9221a;
                String m4786a = AbstractC2559p.m4786a(c2545o.m4778e());
                String str8 = "hls";
                it = it3;
                String str9 = "mp4";
                if (!AbstractC2559p.m4788c(c2545o.m4778e())) {
                    arrayList3 = arrayList6;
                    if (AbstractC7056w.m12391I0(m4786a, "http://", false) || AbstractC7056w.m12391I0(m4786a, "https://", false)) {
                        c2434g0 = this;
                        C2021C c2021c = c2434g0.f8816i;
                        c2021c.getClass();
                        String lowerCase2 = m4786a.toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                        List list3 = C2021C.f7321i;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it4 = list3.iterator();
                            while (it4.hasNext()) {
                                if (AbstractC7049p.m12340O0(lowerCase2, (CharSequence) it4.next(), false)) {
                                    break;
                                }
                            }
                        }
                        if (!AbstractC7049p.m12340O0(lowerCase2, "dood", false) && !AbstractC7049p.m12340O0(lowerCase2, "ok.ru", false) && !AbstractC7049p.m12340O0(lowerCase2, "okru", false) && !AbstractC7049p.m12340O0(lowerCase2, "mp4upload.com", false) && !AbstractC7049p.m12340O0(lowerCase2, "streamlare.com", false)) {
                            if (f8806k.m12322a(m4786a) || (AbstractC7056w.m12384B0(c2545o.m4777d(), "player", true) && !f8807l.m12322a(m4786a))) {
                                arrayList2 = arrayList3;
                                str3 = "mp4";
                            } else {
                                str3 = "mp4";
                                if (AbstractC7056w.m12384B0(c2545o.m4774a(), str3, true) || AbstractC7056w.m12384B0(c2545o.m4774a(), "m3u8", true)) {
                                    arrayList2 = arrayList3;
                                } else {
                                    String m4775b = c2545o.m4775b();
                                    str2 = AbstractC7049p.m12354c1(m4775b) ? "MKissa embed" : m4775b;
                                    c2244s.getClass();
                                    arrayList2 = arrayList3;
                                    arrayList2.add(m4625s(m4786a, "embed", str2, str));
                                }
                            }
                            String str10 = (AbstractC7049p.m12340O0(m4786a, ".m3u8", true) || AbstractC7056w.m12384B0(c2545o.m4774a(), "m3u8", true)) ? "hls" : str3;
                            String m4624m = m4624m(c2545o.m4775b(), c2545o.m4776c());
                            c2244s.getClass();
                            arrayList5.add(m4625s(m4786a, str10, m4624m, str));
                        }
                        arrayList2 = arrayList3;
                        List m4191j = c2021c.m4191j(m4786a, c2545o.m4775b(), str);
                        if (m4191j.isEmpty()) {
                            String m4775b2 = c2545o.m4775b();
                            str2 = AbstractC7049p.m12354c1(m4775b2) ? "MKissa embed" : m4775b2;
                            c2244s.getClass();
                            arrayList2.add(m4625s(m4786a, "embed", str2, str));
                        } else {
                            AbstractC1154w.m2361v0(arrayList5, m4191j);
                        }
                    }
                } else if (AbstractC7049p.m12340O0(m4786a, "/clock", false) || AbstractC7056w.m12391I0(m4786a, "/apivtwo/", false)) {
                    String m4775b3 = c2545o.m4775b();
                    AbstractC5444k.m9028h(str, "audio");
                    AbstractC5444k.m9028h(m4775b3, "fallbackName");
                    c2244s.getClass();
                    String m4161a = AbstractC2017B9.m4161a(AbstractC7049p.m12364m1("https://allanime.day/", "/"), m4786a);
                    C12472F c12472f2 = new C12472F();
                    c12472f2.m19719i(m4161a);
                    c12472f2.m19714d();
                    c12472f2.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                    c12472f2.m19715e("Referer", "https://allanime.day/");
                    c12472f2.m19715e("Accept", "application/json, */*");
                    try {
                        Object m19040d = c2434g0.f8809b.m19040d(c2434g0.m4631e(c12472f2.m19712b()));
                        obj = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                    } catch (Throwable th2) {
                        obj = AbstractC4759u.m7903z(th2);
                    }
                    boolean z10 = obj instanceof C0913l;
                    Object obj2 = obj;
                    if (z10) {
                        obj2 = null;
                    }
                    C11869z c11869z2 = (C11869z) obj2;
                    List list4 = C1157z.f3959m;
                    if (c11869z2 == null) {
                        c2271u = new C2271U(list4, list4);
                        arrayList3 = arrayList6;
                    } else {
                        Object obj3 = c11869z2.get("links");
                        List list5 = obj3 instanceof C11849f ? (C11849f) obj3 : null;
                        if (list5 == null) {
                            list5 = list4;
                        }
                        ArrayList arrayList7 = new ArrayList();
                        Iterator it5 = list5.iterator();
                        while (it5.hasNext()) {
                            AbstractC11857n abstractC11857n = (AbstractC11857n) it5.next();
                            C11869z c11869z3 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
                            if (c11869z3 == null) {
                                c11869z = c11869z2;
                                arrayList4 = arrayList6;
                                str5 = str8;
                                str6 = str9;
                                m7898t = list4;
                                list = m7898t;
                                str4 = str7;
                                it2 = it5;
                            } else {
                                C1326d m7859A = AbstractC4759u.m7859A();
                                c11869z = c11869z2;
                                String m4626t2 = m4626t("link", c11869z3);
                                if (m4626t2 == null) {
                                    m4626t2 = m4626t("url", c11869z3);
                                }
                                list = list4;
                                str4 = str7;
                                String str11 = m4626t2;
                                it2 = it5;
                                arrayList4 = arrayList6;
                                if (str11 == null || AbstractC7049p.m12354c1(str11)) {
                                    str5 = str8;
                                    str6 = str9;
                                } else {
                                    str6 = str9;
                                    Object obj4 = c11869z3.get(str8);
                                    str5 = str8;
                                    AbstractC11841E abstractC11841E = obj4 instanceof AbstractC11841E ? (AbstractC11841E) obj4 : null;
                                    boolean z11 = AbstractC5444k.m9023c(abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null, "true") || AbstractC7049p.m12340O0(str11, ".m3u8", true) || AbstractC7049p.m12340O0(str11, "repackager.wixmp", true);
                                    Object obj5 = c11869z3.get("dash");
                                    boolean z12 = z11;
                                    AbstractC11841E abstractC11841E2 = obj5 instanceof AbstractC11841E ? (AbstractC11841E) obj5 : null;
                                    m7859A.add(m4625s(str11, z12 ? str5 : AbstractC5444k.m9023c(abstractC11841E2 != null ? AbstractC11858o.m19048e(abstractC11841E2) : null, "true") && AbstractC7049p.m12340O0(str11, ".mpd", true) ? "dash" : str6, m4624m(m4775b3, m4626t("resolutionStr", c11869z3)), str));
                                }
                                Object obj6 = c11869z3.get("portData");
                                C11869z c11869z4 = obj6 instanceof C11869z ? (C11869z) obj6 : null;
                                AbstractC11857n abstractC11857n2 = c11869z4 != null ? (AbstractC11857n) c11869z4.get("streams") : null;
                                List<AbstractC11857n> list6 = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
                                if (list6 == null) {
                                    list6 = list;
                                }
                                for (AbstractC11857n abstractC11857n3 : list6) {
                                    C11869z c11869z5 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
                                    if (c11869z5 != null && (m4626t = m4626t("url", c11869z5)) != null) {
                                        String m4626t3 = m4626t("format", c11869z5);
                                        if (m4626t3 == null) {
                                            m4626t3 = str4;
                                        }
                                        String str12 = (m4626t3.equals("adaptive_hls") || AbstractC7049p.m12340O0(m4626t, ".m3u8", true)) ? str5 : (m4626t3.equals("adaptive_dash") || AbstractC7049p.m12340O0(m4626t, ".mpd", true)) ? "dash" : null;
                                        if (str12 != null) {
                                            m7859A.add(m4625s(m4626t, str12, m4624m(m4775b3, m4626t("resolutionStr", c11869z3)), str));
                                        }
                                    }
                                }
                                m7898t = AbstractC4759u.m7898t(m7859A);
                            }
                            AbstractC1154w.m2361v0(arrayList7, m7898t);
                            c11869z2 = c11869z;
                            it5 = it2;
                            list4 = list;
                            str7 = str4;
                            arrayList6 = arrayList4;
                            str9 = str6;
                            str8 = str5;
                        }
                        arrayList3 = arrayList6;
                        c2271u = new C2271U(arrayList7, AbstractC2559p.m4790e(c11869z2));
                    }
                    AbstractC1154w.m2361v0(arrayList5, c2271u.m4427a());
                    AbstractC1154w.m2361v0(m2334t1, c2271u.m4428b());
                } else {
                    arrayList3 = arrayList6;
                }
                c2434g0 = this;
                arrayList2 = arrayList3;
            }
            arrayList6 = arrayList2;
            it3 = it;
            z9 = true;
        }
        ArrayList arrayList8 = arrayList6;
        HashSet hashSet = new HashSet();
        ArrayList arrayList9 = new ArrayList();
        int size = arrayList5.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj7 = arrayList5.get(i11);
            i11++;
            if (hashSet.add(((StreamItem) obj7).getUrl())) {
                arrayList9.add(obj7);
            }
        }
        ArrayList arrayList10 = new ArrayList();
        int size2 = arrayList9.size();
        for (int i12 = 0; i12 < size2; i12 = i10) {
            Object obj8 = arrayList9.get(i12);
            int i13 = i12 + 1;
            StreamItem streamItem = (StreamItem) obj8;
            AbstractC5444k.m9028h(streamItem, "item");
            try {
                c12472f = new C12472F();
                c12472f.m19719i(streamItem.getUrl());
                c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                String referer = streamItem.getReferer();
                if (referer == null) {
                    c2244s.getClass();
                    referer = "https://allanime.day/";
                }
                c12472f.m19715e("Referer", referer);
                arrayList = arrayList9;
            } catch (Throwable th3) {
                th = th3;
                arrayList = arrayList9;
            }
            try {
                i9 = size2;
                try {
                    i10 = i13;
                    try {
                        Map.EL.forEach(streamItem.getHeaders(), new C2671x(new C2007B(c12472f, 1), 1));
                        if (!streamItem.isHls()) {
                            c12472f.m19715e("Range", "bytes=0-1");
                        }
                        C12470D c12470d = c2434g0.f8808a;
                        c12472f.m19714d();
                        m2010f = c12470d.m19710b(c12472f.m19712b()).m2010f();
                        try {
                            if (!m2010f.m19739e()) {
                                try {
                                } catch (Throwable th4) {
                                    th = th4;
                                    try {
                                        throw th;
                                    } catch (Throwable th5) {
                                        AbstractC3488b.m6408s(m2010f, th);
                                        throw th5;
                                    }
                                }
                            }
                            String m19737c = C12476J.m19737c("Content-Type", m2010f);
                            if (m19737c == null) {
                                m19737c = "";
                            }
                            lowerCase = m19737c.toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        m7903z = AbstractC4759u.m7903z(th);
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        Boolean bool = Boolean.FALSE;
                        if (m7903z instanceof C0913l) {
                        }
                        if (!((Boolean) m7903z).booleanValue()) {
                        }
                        arrayList9 = arrayList;
                        size2 = i9;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    i10 = i13;
                    m7903z = AbstractC4759u.m7903z(th);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    Boolean bool2 = Boolean.FALSE;
                    if (m7903z instanceof C0913l) {
                    }
                    if (!((Boolean) m7903z).booleanValue()) {
                    }
                    arrayList9 = arrayList;
                    size2 = i9;
                }
            } catch (Throwable th9) {
                th = th9;
                i9 = size2;
                i10 = i13;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                Boolean bool22 = Boolean.FALSE;
                if (m7903z instanceof C0913l) {
                }
                if (!((Boolean) m7903z).booleanValue()) {
                }
                arrayList9 = arrayList;
                size2 = i9;
            }
            try {
                if (!AbstractC7049p.m12340O0(lowerCase, "text/html", false)) {
                    if (streamItem.isHls()) {
                        AbstractC12477K abstractC12477K = m2010f.f52606s;
                        String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                        if (m19744m == null) {
                            m19744m = "";
                        }
                        z8 = AbstractC7056w.m12391I0(AbstractC7049p.m12337I1(m19744m).toString(), "#EXTM3U", false);
                    } else {
                        z8 = true;
                    }
                    m2010f.close();
                    m7903z = Boolean.valueOf(z8);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                        String m12374w1 = AbstractC7049p.m12374w1(streamItem.getUrl(), "://", streamItem.getUrl());
                        m4623k("AllAnime direct stream probe failed host=".concat(AbstractC7049p.m12332D1(120, AbstractC7049p.m12376y1('/', m12374w1, m12374w1))), m1988a);
                    }
                    Boolean bool222 = Boolean.FALSE;
                    if (m7903z instanceof C0913l) {
                        m7903z = bool222;
                    }
                    if (!((Boolean) m7903z).booleanValue()) {
                        arrayList10.add(obj8);
                    }
                    arrayList9 = arrayList;
                    size2 = i9;
                }
                z8 = false;
                m2010f.close();
                m7903z = Boolean.valueOf(z8);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                Boolean bool2222 = Boolean.FALSE;
                if (m7903z instanceof C0913l) {
                }
                if (!((Boolean) m7903z).booleanValue()) {
                }
                arrayList9 = arrayList;
                size2 = i9;
            } catch (Throwable th10) {
                th = th10;
                th = th;
                throw th;
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList11 = new ArrayList();
        int size3 = arrayList8.size();
        int i14 = 0;
        while (i14 < size3) {
            Object obj9 = arrayList8.get(i14);
            i14++;
            if (hashSet2.add(((StreamItem) obj9).getUrl())) {
                arrayList11.add(obj9);
            }
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList10, arrayList11);
        ArrayList arrayList12 = new ArrayList(AbstractC1149r.m2354q0(m2317c1, 10));
        int size4 = m2317c1.size();
        int i15 = 0;
        int i16 = 0;
        while (i15 < size4) {
            Object obj10 = m2317c1.get(i15);
            i15++;
            int i17 = i16 + 1;
            if (i16 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            copy = r21.copy((r32 & 1) != 0 ? r21.url : null, (r32 & 2) != 0 ? r21.type : null, (r32 & 4) != 0 ? r21.quality : null, (r32 & 8) != 0 ? r21.audio : null, (r32 & 16) != 0 ? r21.referer : null, (r32 & 32) != 0 ? r21.isActive : i16 == 0, (r32 & 64) != 0 ? r21.width : null, (r32 & 128) != 0 ? r21.height : null, (r32 & 256) != 0 ? r21.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? r21.headers : null, (r32 & 1024) != 0 ? r21.avoidCronet : false, (r32 & 2048) != 0 ? r21.clipStartMs : 0L, (r32 & 4096) != 0 ? r21.clipEndMs : null, (r32 & 8192) != 0 ? ((StreamItem) obj10).verifiedFile : null);
            arrayList12.add(copy);
            i16 = i17;
        }
        if (arrayList12.isEmpty()) {
            throw new IllegalStateException(AbstractC0165m.m414z("AllAnime episode ", i8, " has no playable sources"));
        }
        ArrayList arrayList13 = new ArrayList(AbstractC1149r.m2354q0(m2334t1, 10));
        int size5 = m2334t1.size();
        int i18 = 0;
        while (i18 < size5) {
            Object obj11 = m2334t1.get(i18);
            i18++;
            SubtitleItem subtitleItem = (SubtitleItem) obj11;
            C7047n c7047n = AbstractC2017B9.f7277a;
            c2244s.getClass();
            arrayList13.add(SubtitleItem.copy$default(subtitleItem, AbstractC2017B9.m4161a("https://allanime.day/", subtitleItem.getUrl()), null, null, null, null, null, 62, null));
        }
        HashSet hashSet3 = new HashSet();
        ArrayList arrayList14 = new ArrayList();
        int size6 = arrayList13.size();
        int i19 = 0;
        while (i19 < size6) {
            Object obj12 = arrayList13.get(i19);
            i19++;
            if (hashSet3.add(((SubtitleItem) obj12).getUrl())) {
                arrayList14.add(obj12);
            }
        }
        return new SourcesResult(arrayList12, arrayList14, null, null, 0L, 16, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r10 == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4641r(Media media, String str, int i8, AbstractC3097c abstractC3097c) {
        C2406e0 c2406e0;
        int i9;
        if (abstractC3097c instanceof C2406e0) {
            c2406e0 = (C2406e0) abstractC3097c;
            int i10 = c2406e0.f8717t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2406e0.f8717t = i10 - Integer.MIN_VALUE;
                Object obj = c2406e0.f8715r;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c2406e0.f8717t;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C2420f0 c2420f0 = new C2420f0(this, media, str, null);
                    c2406e0.f8713p = str;
                    c2406e0.f8714q = i8;
                    c2406e0.f8717t = 1;
                    obj = AbstractC7635F.m13216H(executorC10362d, c2420f0, c2406e0);
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    i8 = c2406e0.f8714q;
                    str = c2406e0.f8713p;
                    AbstractC4759u.m7881Y(obj);
                }
                c2406e0.f8713p = null;
                c2406e0.f8717t = 2;
                Object m4639p = m4639p(i8, c2406e0, (String) obj, str);
                return m4639p != obj2 ? obj2 : m4639p;
            }
        }
        c2406e0 = new C2406e0(this, abstractC3097c);
        Object obj3 = c2406e0.f8715r;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c2406e0.f8717t;
        if (i9 != 0) {
        }
        c2406e0.f8713p = null;
        c2406e0.f8717t = 2;
        Object m4639p2 = m4639p(i8, c2406e0, (String) obj3, str);
        if (m4639p2 != obj22) {
        }
    }
}

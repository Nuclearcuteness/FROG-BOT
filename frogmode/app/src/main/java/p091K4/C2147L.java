package p091K4;

import android.content.SharedPreferences;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009B0.C0307x;
import p013B4.C0340b;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p068H7.C1497g;
import p109M4.C3057n0;
import p129P.AbstractC3487a;
import p152R6.C3998j;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.C7045l;
import p266e7.C7047n;
import p311j5.AbstractC8939a;
import p395t2.AbstractC10980c;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11858o;
import p423w7.C11862s;
import p423w7.C11869z;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: K4.L */
/* loaded from: classes.dex */
public final class C2147L {

    /* renamed from: g */
    public static final C7047n f7778g = AbstractC8939a.m14907a("import\\(\"([^\"]*/entry/app\\.[^\"]*\\.js)\"\\)");

    /* renamed from: h */
    public static final C7047n f7779h = AbstractC8939a.m14907a("[\"'](\\.\\.?/[\\w./-]+\\.js)[\"']");

    /* renamed from: a */
    public final C12470D f7780a;

    /* renamed from: b */
    public final C11862s f7781b;

    /* renamed from: c */
    public final C2244S f7782c;

    /* renamed from: d */
    public final C0307x f7783d;

    /* renamed from: e */
    public final InterfaceC5040a f7784e;

    /* renamed from: f */
    public volatile C2119J f7785f;

    public C2147L(C12470D c12470d, C11862s c11862s, C2244S c2244s, C0307x c0307x) {
        C2063F c2063f = C2063F.f7495u;
        this.f7780a = c12470d;
        this.f7781b = c11862s;
        this.f7782c = c2244s;
        this.f7783d = c0307x;
        this.f7784e = c2063f;
    }

    /* renamed from: g */
    public static void m4283g(C12472F c12472f) {
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "text/html,application/xhtml+xml,application/json,*/*");
    }

    /* renamed from: a */
    public final C2077G m4284a(C2105I c2105i) {
        InterfaceC5040a interfaceC5040a = this.f7784e;
        C2091H m4285b = m4285b(c2105i, C2203P.m4347e(((Number) interfaceC5040a.mo15a()).longValue()));
        C2077G m4248a = m4285b.m4248a();
        if (m4248a != null) {
            return m4248a;
        }
        if (m4285b.m4249b()) {
            return m4285b(c2105i, C2203P.m4350i(((Number) interfaceC5040a.mo15a()).longValue())).m4248a();
        }
        return null;
    }

    /* renamed from: b */
    public final C2091H m4285b(C2105I c2105i, List list) {
        Object m7903z;
        String m4604a = c2105i.m4252a().m4604a();
        C2244S c2244s = this.f7782c;
        String str = c2244s.f8140a;
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, str);
        C12505z m19777d = c12504y.m19777d();
        Iterator it = list.iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            long longValue = ((Number) it.next()).longValue();
            C12472F c12472f = new C12472F();
            AbstractC5444k.m9028h(m4604a, "build");
            StringBuilder m8452w = AbstractC5147m.m8452w("https://api.mkissa.net/client-crypto/v1/bootstrap?buildId=", m4604a, "&k=");
            String str2 = c2244s.f8141b;
            m8452w.append(str2);
            c12472f.m19719i(m8452w.toString());
            c12472f.m19714d();
            m4283g(c12472f);
            c12472f.m19715e("x-build-id", m4604a);
            c12472f.m19715e("x-aa-boot", C2203P.m4343a(c2105i.m4253b(), m4604a, longValue, c2244s.f8142c, m19777d.f52735d, str2, c2105i.m4252a().m4605b()));
            String str3 = c2244s.f8140a;
            c12472f.m19715e("Origin", str3);
            c12472f.m19715e("Referer", str3.concat("/"));
            C12476J m2010f = this.f7780a.m19710b(c12472f.m19712b()).m2010f();
            try {
                boolean m19739e = m2010f.m19739e();
                String str4 = "";
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                if (m19739e) {
                    try {
                        C11862s c11862s = this.f7781b;
                        String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                        if (m19744m != null) {
                            str4 = m19744m;
                        }
                        m7903z = AbstractC11858o.m19053j(c11862s.m19040d(str4));
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    C11869z c11869z = (C11869z) m7903z;
                    if (c11869z != null) {
                        Object obj = c11869z.get("epoch");
                        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
                        Long m19055l = abstractC11841E != null ? AbstractC11858o.m19055l(abstractC11841E) : null;
                        if (m19055l != null) {
                            long longValue2 = m19055l.longValue();
                            Object obj2 = c11869z.get("partB");
                            AbstractC11841E abstractC11841E2 = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                            String m19048e = abstractC11841E2 != null ? AbstractC11858o.m19048e(abstractC11841E2) : null;
                            if (m19048e != null) {
                                Object obj3 = c11869z.get("k");
                                AbstractC11841E abstractC11841E3 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                                C2077G c2077g = new C2077G(longValue2, m19048e, abstractC11841E3 != null ? AbstractC11858o.m19048e(abstractC11841E3) : null);
                                if (c2077g.m4246b() == null || AbstractC5444k.m9023c(c2077g.m4246b(), str2)) {
                                    C2091H c2091h = new C2091H(c2077g, false);
                                    m2010f.close();
                                    return c2091h;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    String m19744m2 = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m2 != null) {
                        str4 = m19744m2;
                    }
                    String m12332D1 = AbstractC7049p.m12332D1(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, str4);
                    int i8 = m2010f.f52603p;
                    if (i8 != 403 && i8 != 404) {
                        throw new C2035D(i8, m12332D1);
                    }
                    C3057n0.f11008a.m5415e("AllAnime MKissa bootstrap refused status=" + i8 + " build=" + m4604a + " epoch=" + longValue + " body=" + AbstractC7049p.m12332D1(120, m12332D1));
                    z8 = true;
                }
                m2010f.close();
            } finally {
            }
        }
        return new C2091H(null, z8);
    }

    /* renamed from: c */
    public final String m4286c(C1497g c1497g) {
        Object m7903z;
        C12476J m2010f;
        try {
            m2010f = this.f7780a.m19710b(c1497g).m2010f();
            try {
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!m2010f.m19739e()) {
            m2010f.close();
            return null;
        }
        AbstractC12477K abstractC12477K = m2010f.f52606s;
        m7903z = abstractC12477K != null ? abstractC12477K.m19744m() : null;
        m2010f.close();
        return (String) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* renamed from: d */
    public final synchronized void m4287d(boolean z8) {
        this.f7785f = null;
        if (z8) {
            this.f7783d.m738q();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0102, code lost:
    
        if (r14 != null) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Type inference failed for: r14v14, types: [E6.g, java.lang.Object] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2105I m4288e(boolean z8) {
        C2105I c2105i;
        C7045l m12323b;
        String str;
        C2419f m4660b;
        byte[] m4346d;
        C2419f c2419f;
        byte[] m4346d2;
        Object m7903z;
        C2189O c2189o;
        Object m7903z2;
        int i8 = 3;
        int i9 = 0;
        C2244S c2244s = this.f7782c;
        c2244s.getClass();
        if (!AbstractC7049p.m12354c1("") && !AbstractC7049p.m12354c1("")) {
            try {
                ArrayList m12339N0 = AbstractC7049p.m12339N0(2, "");
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12339N0, 10));
                int size = m12339N0.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = m12339N0.get(i10);
                    i10++;
                    AbstractC3487a.m6356w(16);
                    arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) obj, 16)));
                }
                m7903z2 = AbstractC1147p.m2328n1(arrayList);
            } catch (Throwable th) {
                m7903z2 = AbstractC4759u.m7903z(th);
            }
            if (m7903z2 instanceof C0913l) {
                m7903z2 = null;
            }
            byte[] bArr = (byte[]) m7903z2;
            if (bArr != null) {
                c2105i = new C2105I(new C2419f(), bArr);
                if (c2105i == null) {
                    return c2105i;
                }
                if (!z8) {
                    String string = ((SharedPreferences) this.f7783d.f990n.getValue()).getString("mkissa_client_build", "");
                    if (string == null) {
                        string = "";
                    }
                    List m12370s1 = AbstractC7049p.m12370s1(string, new String[]{"|"}, 3, 2);
                    String str2 = (String) AbstractC1147p.m2302N0(0, m12370s1);
                    if (str2 != null) {
                        if (AbstractC7049p.m12354c1(str2)) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            String str3 = (String) AbstractC1147p.m2302N0(1, m12370s1);
                            List m12369r1 = AbstractC7049p.m12369r1(str3 != null ? str3 : "", new char[]{','}, 0, 6);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : m12369r1) {
                                if (!AbstractC7049p.m12354c1((String) obj2)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            if (arrayList2.size() == 4) {
                                String str4 = (String) AbstractC1147p.m2302N0(2, m12370s1);
                                if (str4 != null) {
                                    try {
                                        m7903z = (C2189O) this.f7781b.m19038b(str4, C2189O.Companion.serializer());
                                    } catch (Throwable th2) {
                                        m7903z = AbstractC4759u.m7903z(th2);
                                    }
                                    if (m7903z instanceof C0913l) {
                                        m7903z = null;
                                    }
                                    c2189o = (C2189O) m7903z;
                                }
                                C2189O.Companion.getClass();
                                c2189o = C2175N.m4324a();
                                c2419f = new C2419f(str2, arrayList2, c2189o);
                                if (c2419f != null && (m4346d2 = C2203P.m4346d(c2419f.m4604a(), c2419f.m4606c(), c2419f.m4605b())) != null) {
                                    return new C2105I(c2419f, m4346d2);
                                }
                            }
                        }
                    }
                    c2419f = null;
                    if (c2419f != null) {
                        return new C2105I(c2419f, m4346d2);
                    }
                }
                C12472F c12472f = new C12472F();
                c12472f.m19719i(c2244s.f8140a.concat("/"));
                c12472f.m19714d();
                m4283g(c12472f);
                String m4286c = m4286c(c12472f.m19712b());
                if (m4286c != null && (m12323b = f7778g.m12323b(m4286c, 0)) != null && (str = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
                    C12504y c12504y = new C12504y();
                    c12504y.m19782i(null, str);
                    C12505z m19777d = c12504y.m19777d();
                    C12472F c12472f2 = new C12472F();
                    c12472f2.f52579a = m19777d;
                    c12472f2.m19714d();
                    m4283g(c12472f2);
                    String m4286c2 = m4286c(c12472f2.m19712b());
                    if (m4286c2 != null) {
                        Iterator it = AbstractC6904o.m12198A0(new C3998j(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(C7047n.m12321c(f7779h, m4286c2), new C2601s(i8)), new C0340b(22)), new C2133K(i9), 1), 40).iterator();
                        while (it.hasNext()) {
                            C12505z m19796k = m19777d.m19796k((String) it.next());
                            if (m19796k != null) {
                                C12472F c12472f3 = new C12472F();
                                c12472f3.f52579a = m19796k;
                                c12472f3.m19714d();
                                m4283g(c12472f3);
                                String m4286c3 = m4286c(c12472f3.m19712b());
                                if (m4286c3 != null && AbstractC7049p.m12340O0(m4286c3, "aaReq", false) && (m4660b = C2447h.f8863a.m4660b(m4286c3)) != null) {
                                    AbstractC10980c.m17938t("AllAnime MKissa live build discovered build=", m4660b.m4604a(), C3057n0.f11008a);
                                    break;
                                }
                            }
                        }
                    }
                }
                m4660b = null;
                if (m4660b == null || (m4346d = C2203P.m4346d(m4660b.m4604a(), m4660b.m4606c(), m4660b.m4605b())) == null) {
                    return null;
                }
                return new C2105I(m4660b, m4346d);
            }
        }
        c2105i = null;
        if (c2105i == null) {
        }
    }

    /* renamed from: f */
    public final String m4289f(C2419f c2419f) {
        return c2419f.m4604a() + "|" + AbstractC1147p.m2306R0(c2419f.m4606c(), ",", null, null, 0, null, null, 62) + "|" + this.f7781b.m19039c(C2189O.Companion.serializer(), c2419f.m4605b());
    }
}

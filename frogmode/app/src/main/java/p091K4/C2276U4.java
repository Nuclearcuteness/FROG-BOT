package p091K4;

import android.content.SharedPreferences;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1148q;
import p051F7.C1164g;
import p068H7.C1497g;
import p109M4.C3057n0;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.C7703r;
import p293h7.C7716x0;
import p293h7.InterfaceC7701q;
import p304j$.util.concurrent.ConcurrentHashMap;
import p322k7.C9528m0;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.C12505z;
import p449z7.InterfaceC12467A;

/* renamed from: K4.U4 */
/* loaded from: classes.dex */
public final class C2276U4 implements InterfaceC12467A {

    /* renamed from: a */
    public static final Set f8249a = AbstractC1130L.m2244W(403, 503);

    /* renamed from: b */
    public static final List f8250b = AbstractC1148q.m2345h0("cloudflare", "cloudflare-nginx");

    /* renamed from: c */
    public static final List f8251c = AbstractC1148q.m2345h0("challenge-platform", "cf_chl_opt", "cf-challenge", "Just a moment", "__cf_chl");

    /* renamed from: b */
    public static C1497g m4431b(C1497g c1497g, C2208P4 c2208p4) {
        String m19768a = ((C12503x) c1497g.f5255c).m19768a("Cookie");
        if (m19768a == null || AbstractC7049p.m12354c1(m19768a)) {
            m19768a = null;
        }
        String m4356a = m19768a == null ? c2208p4.m4356a() : AbstractC5147m.m8428G(m19768a, "; ", c2208p4.m4356a());
        C12472F m3225k = c1497g.m3225k();
        m3225k.m19715e("Cookie", m4356a);
        m3225k.m19715e("User-Agent", c2208p4.m4358c());
        return m3225k.m19712b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v7, types: [h7.q] */
    /* JADX WARN: Type inference failed for: r9v8, types: [h7.q] */
    @Override // p449z7.InterfaceC12467A
    /* renamed from: a */
    public final C12476J mo1178a(C1164g c1164g) {
        String string;
        String string2;
        Object m7903z;
        C1497g c1497g = c1164g.f3971e;
        String str = ((C12505z) c1497g.f5254b).f52735d;
        SharedPreferences sharedPreferences = AbstractC2235R4.f8113a;
        AbstractC5444k.m9028h(str, "host");
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        ConcurrentHashMap concurrentHashMap = AbstractC2235R4.f8116d;
        C2208P4 c2208p4 = (C2208P4) concurrentHashMap.get(lowerCase);
        if (c2208p4 == null) {
            SharedPreferences sharedPreferences2 = AbstractC2235R4.f8113a;
            if (sharedPreferences2 != null && (string = sharedPreferences2.getString(lowerCase.concat(".cookie"), null)) != null) {
                if (AbstractC7049p.m12354c1(string)) {
                    string = null;
                }
                if (string != null && (string2 = sharedPreferences2.getString(lowerCase.concat(".agent"), null)) != null) {
                    if (AbstractC7049p.m12354c1(string2)) {
                        string2 = null;
                    }
                    if (string2 != null) {
                        c2208p4 = new C2208P4(sharedPreferences2.getLong(lowerCase.concat(".earned"), 0L), string, string2);
                        if (c2208p4.m4357b() <= 0 || System.currentTimeMillis() - c2208p4.m4357b() > 604800000) {
                            AbstractC2235R4.m4390a(str);
                        } else {
                            concurrentHashMap.put(lowerCase, c2208p4);
                        }
                    }
                }
            }
            c2208p4 = null;
        } else if (c2208p4.m4357b() <= 0 || System.currentTimeMillis() - c2208p4.m4357b() > 604800000) {
            AbstractC2235R4.m4390a(lowerCase);
            c2208p4 = null;
        }
        C12476J m2381b = c1164g.m2381b(c2208p4 != null ? m4431b(c1497g, c2208p4) : c1497g);
        if (f8249a.contains(Integer.valueOf(m2381b.f52603p))) {
            String m19737c = C12476J.m19737c("Server", m2381b);
            if (m19737c == null) {
                m19737c = "";
            }
            String lowerCase2 = m19737c.toLowerCase(locale);
            AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
            List list = f8250b;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (AbstractC7049p.m12340O0(lowerCase2, (String) it.next(), false)) {
                        String m19737c2 = C12476J.m19737c("cf-mitigated", m2381b);
                        if (m19737c2 == null || AbstractC7049p.m12354c1(m19737c2)) {
                            try {
                                m7903z = m2381b.m19741l(65536L).m19744m();
                            } catch (Throwable th) {
                                m7903z = AbstractC4759u.m7903z(th);
                            }
                            if (m7903z instanceof C0913l) {
                                m7903z = null;
                            }
                            String str2 = (String) m7903z;
                            String str3 = str2 != null ? str2 : "";
                            List list2 = f8251c;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    if (AbstractC7049p.m12340O0(str3, (String) it2.next(), true)) {
                                    }
                                }
                            }
                        }
                        if (c2208p4 != null) {
                            AbstractC2235R4.m4390a(str);
                        }
                        C2180N4 c2180n4 = C2180N4.f7940a;
                        String str4 = ((C12505z) c1497g.f5254b).f52740i;
                        String lowerCase3 = str.toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                        ConcurrentHashMap concurrentHashMap2 = C2180N4.f7943d;
                        ?? r9 = (InterfaceC7701q) concurrentHashMap2.get(lowerCase3);
                        if (r9 == 0) {
                            C7703r m13220a = AbstractC7635F.m13220a();
                            synchronized (c2180n4) {
                                if (C2180N4.f7945f != null) {
                                    C7703r c7703r = new C7703r(true);
                                    c7703r.m13340Y(null);
                                    r9 = c7703r;
                                } else {
                                    InterfaceC7701q interfaceC7701q = (InterfaceC7701q) concurrentHashMap2.putIfAbsent(lowerCase3, m13220a);
                                    if (interfaceC7701q != null) {
                                        r9 = interfaceC7701q;
                                    } else {
                                        long j8 = C2180N4.f7944e + 1;
                                        C2180N4.f7944e = j8;
                                        C2166M4 c2166m4 = new C2166M4(j8, lowerCase3, str4);
                                        C2180N4.f7945f = new C0911j(c2166m4, m13220a);
                                        C9528m0 c9528m0 = C2180N4.f7941b;
                                        c9528m0.getClass();
                                        c9528m0.m15773k(null, c2166m4);
                                        AbstractC3656a.m6791P(EnumC3170a.f11442z, new Object[0], null, null, AbstractC1125G.m2226e0(new C0911j("host", lowerCase3), new C0911j("event", "cloudflare.challenge.shown")), 6);
                                        r9 = m13220a;
                                    }
                                }
                            }
                        }
                        C2208P4 c2208p42 = (C2208P4) AbstractC6463r.m11171E(new C2263T4(r9, null));
                        if (c2208p42 == null) {
                            C3057n0.m5402f(C3057n0.f11008a, "cloudflare", "cloudflare.challenge.unresolved", AbstractC1125G.m2226e0(new C0911j("host", str), new C0911j("code", Integer.valueOf(m2381b.f52603p)), new C0911j("stillOpen", Boolean.valueOf(!((C7716x0) r9).m13342a0()))), 8);
                            return m2381b;
                        }
                        m2381b.close();
                        return c1164g.m2381b(m4431b(c1497g, c2208p42));
                    }
                }
            }
        }
        return m2381b;
    }
}

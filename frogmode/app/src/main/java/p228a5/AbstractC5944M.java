package p228a5;

import android.content.Context;
import android.net.Uri;
import android.webkit.CookieManager;
import android.widget.Toast;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p069I.AbstractC1523g;
import p091K4.C2409e3;
import p109M4.C3036d;
import p109M4.C3057n0;
import p129P.AbstractC3489c;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p150R4.AbstractC3853Z;
import p150R4.C3859a1;
import p150R4.C3867c;
import p150R4.C3920m2;
import p150R4.C3979y1;
import p159S4.AbstractC4069E1;
import p162T.AbstractC4358f3;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7050q;
import p266e7.AbstractC7056w;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;

/* renamed from: a5.M */
/* loaded from: classes3.dex */
public abstract class AbstractC5944M {

    /* renamed from: a */
    public static final Set f23518a = AbstractC1130L.m2244W(23, 66, 160, 96, 109);

    /* renamed from: a */
    public static final void m9840a(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        c5155q.m8509a0(1320693735);
        int i9 = i8 | (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | (c5155q.m8524i(interfaceC5040a2) ? 32 : 16) | (c5155q.m8520g(interfaceC7738q) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p = (C10257p) m8497O;
            c5155q.m8536q(false);
            AbstractC4358f3.m7462a(interfaceC7738q, AbstractC1523g.m3266b(16), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p, 0L, 8, 0.0f, null, AbstractC6929b.m12224b(1394500290, new C3920m2(c10257p, interfaceC5040a, interfaceC5040a2, 5), c5155q), c5155q, 12607488 | ((i9 >> 6) & 14), 104);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C5920A(c10257p, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, c0900b);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(interfaceC5040a, interfaceC5040a2, interfaceC7738q, i8);
        }
    }

    /* renamed from: b */
    public static final void m9841b(EnumC6018x enumC6018x, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        c5155q.m8509a0(2015196221);
        if ((((c5155q.m8516e(enumC6018x == null ? -1 : enumC6018x.ordinal()) ? 4 : 2) | i8 | (c5155q.m8524i(interfaceC5040a) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4358f3.m7462a(AbstractC6079e.f24408c, null, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n, 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-957556840, new C3979y1(enumC6018x, 5, interfaceC5040a), c5155q), c5155q, 12582918, 122);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(enumC6018x, interfaceC5040a, i8, 9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x029d  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9842c(String str, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        boolean z8;
        Object obj;
        int i10;
        InterfaceC5122Z interfaceC5122Z;
        ?? r13;
        InterfaceC5040a interfaceC5040a2;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        InterfaceC5122Z interfaceC5122Z4;
        Object obj2;
        InterfaceC5122Z interfaceC5122Z5;
        Object obj3;
        Integer num;
        Boolean bool;
        C5130d0 c5130d0;
        int i11;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        String str2;
        Object obj4;
        boolean m8520g;
        Object m8497O;
        InterfaceC5122Z interfaceC5122Z8;
        AbstractC5444k.m9028h(str, "authorizeUrl");
        AbstractC5444k.m9028h(interfaceC5042c, "isRedirect");
        AbstractC5444k.m9028h(interfaceC5042c2, "extractResult");
        AbstractC5444k.m9028h(interfaceC5042c3, "onResult");
        AbstractC5444k.m9028h(interfaceC5040a, "onCancel");
        c5155q.m8509a0(-433966464);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        int i12 = i9 | (c5155q.m8524i(interfaceC5042c) ? 32 : 16);
        if ((i8 & 384) == 0) {
            i12 |= c5155q.m8524i(interfaceC5042c2) ? 256 : 128;
        }
        int i13 = i12 | (c5155q.m8524i(interfaceC5042c3) ? 2048 : 1024);
        if ((i8 & 24576) == 0) {
            i13 |= c5155q.m8524i(interfaceC5040a) ? 16384 : 8192;
        }
        if ((i13 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            AbstractC3853Z.m7068a(0, c5155q);
            c5155q.m8506Y(5004770);
            int i14 = i13 & 14;
            boolean z9 = i14 == 4;
            Object m8497O2 = c5155q.m8497O();
            Object obj5 = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (z9 || m8497O2 == obj5) {
                m8497O2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z9 = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z10 = i14 == 4;
            Object m8497O3 = c5155q.m8497O();
            if (z10 || m8497O3 == obj5) {
                m8497O3 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z10 = (InterfaceC5122Z) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z11 = i14 == 4;
            Object m8497O4 = c5155q.m8497O();
            if (z11 || m8497O4 == obj5) {
                m8497O4 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) m8497O4;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z12 = i14 == 4;
            Object m8497O5 = c5155q.m8497O();
            if (z12 || m8497O5 == obj5) {
                m8497O5 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) m8497O5;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z13 = i14 == 4;
            int i15 = i13;
            Object m8497O6 = c5155q.m8497O();
            if (z13 || m8497O6 == obj5) {
                m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) m8497O6;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z14 = i14 == 4;
            Object m8497O7 = c5155q.m8497O();
            if (z14 || m8497O7 == obj5) {
                z8 = false;
                m8497O7 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O7);
            } else {
                z8 = false;
            }
            C5130d0 c5130d02 = (C5130d0) m8497O7;
            c5155q.m8536q(z8);
            c5155q.m8506Y(5004770);
            boolean z15 = i14 == 4;
            Object m8497O8 = c5155q.m8497O();
            if (z15 || m8497O8 == obj5) {
                m8497O8 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O8);
            }
            InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) m8497O8;
            boolean m16445I = AbstractC10303E.m16445I(c5155q, false, -1633490746, interfaceC5122Z10) | c5155q.m8520g(interfaceC5122Z9);
            Object m8497O9 = c5155q.m8497O();
            if (m16445I || m8497O9 == obj5) {
                m8497O9 = new C6022z(interfaceC5122Z10, interfaceC5122Z9, 0);
                c5155q.m8525i0(m8497O9);
            }
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O9;
            boolean m16445I2 = AbstractC10303E.m16445I(c5155q, false, -1224400529, interfaceC5122Z10) | c5155q.m8520g(interfaceC5040a3) | c5155q.m8520g(interfaceC5122Z14) | c5155q.m8520g(interfaceC5122Z9) | ((i15 & 57344) == 16384);
            Object m8497O10 = c5155q.m8497O();
            if (m16445I2 || m8497O10 == obj5) {
                obj = obj5;
                i10 = i14;
                interfaceC5122Z = interfaceC5122Z12;
                r13 = 0;
                m8497O10 = new C2409e3(interfaceC5040a3, interfaceC5040a, interfaceC5122Z10, interfaceC5122Z14, interfaceC5122Z9, 2);
                interfaceC5040a2 = interfaceC5040a3;
                interfaceC5122Z2 = interfaceC5122Z9;
                interfaceC5122Z3 = interfaceC5122Z14;
                interfaceC5122Z4 = interfaceC5122Z10;
                c5155q.m8525i0(m8497O10);
            } else {
                interfaceC5122Z4 = interfaceC5122Z10;
                interfaceC5122Z2 = interfaceC5122Z9;
                interfaceC5122Z3 = interfaceC5122Z14;
                obj = obj5;
                i10 = i14;
                interfaceC5040a2 = interfaceC5040a3;
                interfaceC5122Z = interfaceC5122Z12;
                r13 = 0;
            }
            c5155q.m8536q(r13);
            AbstractC3489c.m6447a(r13, (InterfaceC5040a) m8497O10, c5155q, r13, 1);
            Boolean valueOf = Boolean.valueOf(((Boolean) interfaceC5122Z11.getValue()).booleanValue());
            Integer m7229o = AbstractC4069E1.m7229o(c5130d02, c5155q, -1224400529);
            InterfaceC5122Z interfaceC5122Z15 = interfaceC5122Z;
            boolean m8520g2 = c5155q.m8520g(interfaceC5122Z11) | c5155q.m8520g(interfaceC5122Z2) | (i10 == 4) | c5155q.m8520g(interfaceC5122Z15);
            Object m8497O11 = c5155q.m8497O();
            if (m8520g2) {
                obj2 = obj;
            } else {
                obj2 = obj;
                if (m8497O11 != obj2) {
                    c5130d0 = c5130d02;
                    bool = valueOf;
                    num = m7229o;
                    obj4 = m8497O11;
                    interfaceC5122Z7 = interfaceC5122Z11;
                    interfaceC5122Z5 = interfaceC5122Z13;
                    obj3 = obj2;
                    interfaceC5122Z6 = interfaceC5122Z15;
                    i11 = i10;
                    str2 = str;
                    c5155q.m8536q(false);
                    AbstractC5157r.m8588i(str2, bool, num, (InterfaceC5044e) obj4, c5155q);
                    Integer m7229o2 = AbstractC4069E1.m7229o(c5130d0, c5155q, -1224400529);
                    m8520g = c5155q.m8520g(interfaceC5122Z7) | c5155q.m8520g(interfaceC5122Z6) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z3) | (i11 != 4) | c5155q.m8520g(interfaceC5122Z4) | c5155q.m8520g(interfaceC5122Z5);
                    m8497O = c5155q.m8497O();
                    if (!m8520g || m8497O == obj3) {
                        InterfaceC5122Z interfaceC5122Z16 = interfaceC5122Z3;
                        C5926D c5926d = new C5926D(str2, interfaceC5122Z7, interfaceC5122Z6, interfaceC5122Z2, interfaceC5122Z16, interfaceC5122Z4, interfaceC5122Z5, null);
                        interfaceC5122Z8 = interfaceC5122Z16;
                        c5155q.m8525i0(c5926d);
                        m8497O = c5926d;
                    } else {
                        interfaceC5122Z8 = interfaceC5122Z3;
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8586h(str2, m7229o2, (InterfaceC5044e) m8497O, c5155q);
                    AbstractC4358f3.m7462a(AbstractC6079e.f24408c, null, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n, 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(2038468741, new C5940K(c3679c, str2, c5130d0, interfaceC5122Z2, interfaceC5122Z7, interfaceC5122Z6, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5122Z4, interfaceC5122Z8, interfaceC5122Z5, interfaceC5040a, interfaceC5040a2), c5155q), c5155q, 12582918, 122);
                }
            }
            bool = valueOf;
            c5130d0 = c5130d02;
            interfaceC5122Z7 = interfaceC5122Z11;
            num = m7229o;
            interfaceC5122Z5 = interfaceC5122Z13;
            obj3 = obj2;
            InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z2;
            i11 = i10;
            str2 = str;
            obj4 = new C5924C(str2, interfaceC5122Z7, interfaceC5122Z17, interfaceC5122Z15, null);
            interfaceC5122Z2 = interfaceC5122Z17;
            interfaceC5122Z6 = interfaceC5122Z15;
            c5155q.m8525i0(obj4);
            c5155q.m8536q(false);
            AbstractC5157r.m8588i(str2, bool, num, (InterfaceC5044e) obj4, c5155q);
            Integer m7229o22 = AbstractC4069E1.m7229o(c5130d0, c5155q, -1224400529);
            m8520g = c5155q.m8520g(interfaceC5122Z7) | c5155q.m8520g(interfaceC5122Z6) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z3) | (i11 != 4) | c5155q.m8520g(interfaceC5122Z4) | c5155q.m8520g(interfaceC5122Z5);
            m8497O = c5155q.m8497O();
            if (m8520g) {
            }
            InterfaceC5122Z interfaceC5122Z162 = interfaceC5122Z3;
            C5926D c5926d2 = new C5926D(str2, interfaceC5122Z7, interfaceC5122Z6, interfaceC5122Z2, interfaceC5122Z162, interfaceC5122Z4, interfaceC5122Z5, null);
            interfaceC5122Z8 = interfaceC5122Z162;
            c5155q.m8525i0(c5926d2);
            m8497O = c5926d2;
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(str2, m7229o22, (InterfaceC5044e) m8497O, c5155q);
            AbstractC4358f3.m7462a(AbstractC6079e.f24408c, null, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n, 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(2038468741, new C5940K(c3679c, str2, c5130d0, interfaceC5122Z2, interfaceC5122Z7, interfaceC5122Z6, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5122Z4, interfaceC5122Z8, interfaceC5122Z5, interfaceC5040a, interfaceC5040a2), c5155q), c5155q, 12582918, 122);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3867c(str, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5040a, i8);
        }
    }

    /* renamed from: d */
    public static final void m9843d(InterfaceC5122Z interfaceC5122Z, boolean z8) {
        interfaceC5122Z.setValue(Boolean.valueOf(z8));
    }

    /* renamed from: e */
    public static final String m9844e(String str) {
        Object m7903z;
        if (str != null) {
            try {
                m7903z = Uri.parse(str).getHost();
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            String str2 = (String) m7903z;
            if (str2 != null) {
                return str2;
            }
        }
        return "none";
    }

    /* renamed from: f */
    public static final void m9845f() {
        Object m7903z;
        CookieManager cookieManager = CookieManager.getInstance();
        int i8 = 0;
        for (String str : AbstractC1148q.m2345h0("anilist.co", "myanimelist.net")) {
            String m8443n = AbstractC5147m.m8443n("https://", str, "/");
            try {
                m7903z = cookieManager.getCookie(m8443n);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            String str2 = (String) m7903z;
            if (str2 != null) {
                for (String str3 : AbstractC7049p.m12369r1(str2, new char[]{';'}, 0, 6)) {
                    String obj = AbstractC7049p.m12333E1(AbstractC7049p.m12376y1('=', str3, str3)).toString();
                    if (obj.length() > 0) {
                        Iterator it = m9847h(str).iterator();
                        while (it.hasNext()) {
                            try {
                                cookieManager.setCookie(m8443n, obj + "=; Path=/; Max-Age=0" + ((String) it.next()));
                            } catch (Throwable th2) {
                                AbstractC4759u.m7903z(th2);
                            }
                        }
                        i8++;
                    }
                }
            }
        }
        try {
            cookieManager.flush();
        } catch (Throwable th3) {
            AbstractC4759u.m7903z(th3);
        }
        AbstractC10303E.m16439C("LoginWebView account-site cookies purged after profile switch count=", i8, C3057n0.f11008a);
    }

    /* renamed from: g */
    public static final void m9846g(Context context, String str) {
        AbstractC5444k.m9028h(context, "context");
        Toast.makeText(context, str.concat(" connected"), 0).show();
    }

    /* renamed from: h */
    public static final List m9847h(String str) {
        String lowerCase = AbstractC7049p.m12338J1(AbstractC10980c.m17932n(str, "host", str), '.').toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() == 0 || AbstractC7056w.m12394L0(lowerCase) != null) {
            return AbstractC4759u.m7871M("");
        }
        List m12369r1 = AbstractC7049p.m12369r1(lowerCase, new char[]{'.'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m12369r1) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < 2) {
            return AbstractC4759u.m7871M("");
        }
        ArrayList m2348k0 = AbstractC1148q.m2348k0("");
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            List m2296H0 = AbstractC1147p.m2296H0(arrayList, i8);
            if (m2296H0.size() < 2) {
                break;
            }
            m2348k0.add("; Domain=." + AbstractC1147p.m2306R0(m2296H0, ".", null, null, 0, null, null, 62));
        }
        return m2348k0;
    }

    /* renamed from: i */
    public static String m9848i(String str, int i8, String str2) {
        boolean z8 = (i8 & 4) == 0;
        boolean z9 = (i8 & 8) == 0;
        boolean z10 = (i8 & 16) == 0;
        AbstractC5444k.m9028h(str2, "value");
        String quote = JSONObject.quote(str);
        String quote2 = JSONObject.quote(str2);
        String str3 = z8 ? "el.dispatchEvent(new Event('change', { bubbles: true }));" : "";
        StringBuilder m519t = AbstractC0203L.m519t("\n        (function() {\n          var el = document.querySelector('[data-miruro-tv-editor-id=\"' + ", quote, " + '\"]');\n          if (!el) return false;\n          var value = ", quote2, ";\n          if (el.isContentEditable) {\n            el.textContent = value;\n          } else {\n            var proto = el.tagName.toLowerCase() === 'textarea'\n              ? window.HTMLTextAreaElement.prototype : window.HTMLInputElement.prototype;\n            var setter = Object.getOwnPropertyDescriptor(proto, 'value').set;\n            setter.call(el, value);\n          }\n          el.dispatchEvent(new Event('input', { bubbles: true }));\n          ");
        m519t.append(str3);
        m519t.append("\n          if (");
        m519t.append(z9);
        m519t.append(") {\n            var fields = Array.prototype.filter.call(\n              document.querySelectorAll('input,textarea,[contenteditable=\"true\"]'),\n              function(candidate) {\n                var tag = (candidate.tagName || '').toLowerCase();\n                var type = (candidate.type || 'text').toLowerCase();\n                return !candidate.disabled && !candidate.readOnly &&\n                  (candidate.isContentEditable || tag === 'textarea' ||\n                    (tag === 'input' && ['hidden','button','checkbox','radio','submit','reset','file','image','range','color'].indexOf(type) < 0));\n              }\n            );\n            var next = fields[fields.indexOf(el) + 1];\n            // \"Next\" is an explicit request to keep typing, so this is one of the two paths\n            // allowed to reopen the editor from a focus change.\n            if (next) { window.__miruroTvOpenOnFocus = true; next.focus(); return true; }\n          }\n          if (");
        m519t.append(z10);
        m519t.append(") {\n            if (window.__miruroTvFocusAfter) {\n              window.__miruroTvFocusAfter(el);\n              // Some TV IMEs replay their confirming key after the native editor closes. Restore\n              // the intended form action once that replay has finished so focus cannot escape to\n              // an unrelated page control (AniList's floating forum menu is a common example).\n              window.setTimeout(function() {\n                if (el.isConnected && window.__miruroTvFocusAfter) {\n                  window.__miruroTvFocusAfter(el);\n                }\n              }, 180);\n            } else {\n              el.blur();\n            }\n          }\n          return true;\n        })();\n    ");
        return AbstractC7050q.m12378t0(m519t.toString());
    }
}

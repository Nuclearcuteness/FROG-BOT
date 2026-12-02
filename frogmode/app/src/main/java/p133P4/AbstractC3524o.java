package p133P4;

import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import p008B.AbstractC0203L;
import p013B4.C0339a;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p091K4.AbstractC2235R4;
import p091K4.C2166M4;
import p091K4.C2180N4;
import p091K4.C2208P4;
import p091K4.C2657w;
import p091K4.C2679x7;
import p093K6.C2720g;
import p109M4.C3036d;
import p109M4.C3057n0;
import p117N4.C3173d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p278g1.C7388o;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: P4.o */
/* loaded from: classes.dex */
public abstract class AbstractC3524o {

    /* renamed from: a */
    public static final List f12810a = AbstractC1148q.m2345h0("#challenge-form", "#challenge-running", "#challenge-stage", "#cf-challenge-running", ".cf-turnstile", "iframe[src*='challenges.cloudflare.com']");

    /* renamed from: a */
    public static final void m6505a(C2166M4 c2166m4, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        c5155q.m8509a0(1998056827);
        int i9 = (c5155q.m8520g(c2166m4) ? 4 : 2) | i8 | (c5155q.m8524i(interfaceC5042c) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC6463r.m11186f(interfaceC5040a, new C7388o(3), AbstractC6929b.m12224b(-2036659438, new C3520k(interfaceC5040a, c2166m4, interfaceC5042c, 1), c5155q), c5155q, ((i9 >> 6) & 14) | 432, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d((Object) c2166m4, interfaceC5042c, interfaceC5040a, i8, 2);
        }
    }

    /* renamed from: b */
    public static final void m6506b(int i8, C5155q c5155q) {
        c5155q.m8509a0(2081067783);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C2166M4 c2166m4 = (C2166M4) AbstractC5157r.m8606z(C2180N4.f7942c, c5155q).getValue();
            if (c2166m4 != null) {
                c5155q.m8506Y(5004770);
                boolean m8520g = c5155q.m8520g(c2166m4);
                Object m8497O = c5155q.m8497O();
                Object obj = C5145l.f20694a;
                if (m8520g || m8497O == obj) {
                    m8497O = new C2679x7(4, c2166m4);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
                c5155q.m8536q(false);
                c5155q.m8506Y(5004770);
                boolean m8520g2 = c5155q.m8520g(c2166m4);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g2 || m8497O2 == obj) {
                    m8497O2 = new C0339a(3, c2166m4);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                m6505a(c2166m4, interfaceC5042c, (InterfaceC5040a) m8497O2, c5155q, 0);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2720g(i8, 2);
        }
    }

    /* renamed from: c */
    public static final void m6507c(int i8, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, C5155q c5155q, String str, String str2) {
        c5155q.m8509a0(669890066);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8520g(str2) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5040a, c5155q);
            InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = new C3173d(29);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10256a = AbstractC6093a.m10256a(fillElement, (InterfaceC5042c) m8497O);
            c5155q.m8506Y(-1224400529);
            boolean m8520g = ((i9 & 112) == 32) | c5155q.m8520g(m8571Z) | ((i9 & 14) == 4) | c5155q.m8520g(m8571Z2);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = new C2657w(str2, m8571Z, str, m8571Z2);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = new C3518i(0);
                c5155q.m8525i0(m507h);
            }
            c5155q.m8536q(false);
            AbstractC6102a.m10280a(interfaceC5042c2, m10256a, (InterfaceC5042c) m507h, null, c5155q, 3072, 20);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3519j(str, str2, interfaceC5042c, interfaceC5040a, i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (r0 != null) goto L38;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6508d(AtomicBoolean atomicBoolean, String str, String str2, InterfaceC5122Z interfaceC5122Z, String str3) {
        Object m7903z;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        SharedPreferences.Editor putString2;
        SharedPreferences.Editor putLong;
        Object m7903z2;
        if (atomicBoolean.get()) {
            return;
        }
        SharedPreferences sharedPreferences = AbstractC2235R4.f8113a;
        try {
            m7903z = CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        C2208P4 c2208p4 = null;
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        String str4 = (String) m7903z;
        if (str4 == null || AbstractC7049p.m12354c1(str4) || !AbstractC7049p.m12340O0(str4, "cf_clearance", false)) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            C0911j c0911j = new C0911j("host", str2);
            if (str4 == null) {
                str4 = "";
            }
            List<String> m12369r1 = AbstractC7049p.m12369r1(str4, new char[]{';'}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (String str5 : m12369r1) {
                String obj = AbstractC7049p.m12333E1(AbstractC7049p.m12376y1('=', str5, str5)).toString();
                if (AbstractC7049p.m12354c1(obj)) {
                    obj = null;
                }
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            C3057n0.m5402f(c3057n0, "cloudflare", "cloudflare.clearance.absent", AbstractC1125G.m2226e0(c0911j, new C0911j("cookies", AbstractC1147p.m2306R0(arrayList, "|", null, null, 0, null, null, 62))), 8);
        } else {
            String str6 = AbstractC2235R4.f8114b;
            if (str6 == null) {
                Context context = AbstractC2235R4.f8115c;
                if (context != null) {
                    try {
                        m7903z2 = WebSettings.getDefaultUserAgent(context);
                    } catch (Throwable th2) {
                        m7903z2 = AbstractC4759u.m7903z(th2);
                    }
                    if (m7903z2 instanceof C0913l) {
                        m7903z2 = null;
                    }
                    str6 = (String) m7903z2;
                    if (str6 != null) {
                        AbstractC2235R4.f8114b = str6;
                    }
                }
                str6 = null;
            }
            c2208p4 = new C2208P4(System.currentTimeMillis(), str4, str6);
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            AbstractC2235R4.f8116d.put(lowerCase, c2208p4);
            SharedPreferences sharedPreferences2 = AbstractC2235R4.f8113a;
            if (sharedPreferences2 != null && (edit = sharedPreferences2.edit()) != null && (putString = edit.putString(lowerCase.concat(".cookie"), c2208p4.m4356a())) != null && (putString2 = putString.putString(lowerCase.concat(".agent"), c2208p4.m4358c())) != null && (putLong = putString2.putLong(lowerCase.concat(".earned"), c2208p4.m4357b())) != null) {
                putLong.apply();
            }
            C3057n0.m5402f(C3057n0.f11008a, "cloudflare", "cloudflare.clearance.saved", AbstractC10303E.m16471y("host", lowerCase), 8);
        }
        if (c2208p4 != null && atomicBoolean.compareAndSet(false, true)) {
            C3057n0.m5402f(C3057n0.f11008a, "cloudflare", "cloudflare.challenge.cleared", AbstractC1125G.m2226e0(new C0911j("host", str2), new C0911j("at", str3)), 8);
            ((InterfaceC5042c) interfaceC5122Z.getValue()).mo350c(c2208p4);
        }
    }
}

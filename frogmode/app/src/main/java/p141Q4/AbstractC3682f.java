package p141Q4;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p008B.AbstractC0203L;
import p022C4.C0462b;
import p022C4.EnumC0461a;
import p039E4.C0863y;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p100L4.C2880c2;
import p100L4.EnumC2944v;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p350o0.AbstractC10331a;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p407v.AbstractC11365d;
import p407v.AbstractC11371g;

/* renamed from: Q4.f */
/* loaded from: classes.dex */
public abstract class AbstractC3682f {

    /* renamed from: a */
    public static final C5115V0 f13371a = new C5115V0(new C0863y(28));

    /* renamed from: b */
    public static final float f13372b = 20;

    /* renamed from: c */
    public static final float f13373c;

    /* renamed from: d */
    public static final long f13374d;

    /* renamed from: e */
    public static final float f13375e;

    /* renamed from: f */
    public static final float f13376f;

    /* renamed from: g */
    public static final float f13377g;

    /* renamed from: h */
    public static final long f13378h;

    /* renamed from: i */
    public static final C1522f f13379i;

    static {
        float f8 = 2;
        f13373c = f8;
        long j8 = C10548x.f44717e;
        f13374d = C10548x.m17061c(0.92f, j8);
        f13375e = 4;
        f13376f = (float) 1.5d;
        f13377g = f8;
        f13378h = C10548x.m17061c(0.85f, j8);
        float f9 = 12;
        f13379i = AbstractC1523g.m3267c(f9, f9, 0.0f, 12);
    }

    /* renamed from: a */
    public static final InterfaceC7738q m6848a(InterfaceC7738q interfaceC7738q, boolean z8, InterfaceC10521b0 interfaceC10521b0, float f8, C5155q c5155q, int i8, int i9) {
        C5155q c5155q2;
        AbstractC5444k.m9028h(interfaceC7738q, "$this$focusHalo");
        AbstractC5444k.m9028h(interfaceC10521b0, "shape");
        c5155q.m8506Y(477452832);
        if ((i9 & 4) != 0) {
            f8 = f13375e;
        }
        boolean m6843e = ((C3679c) c5155q.m8530l(f13371a)).m6843e();
        c5155q.m8506Y(-729322491);
        float f9 = 0.0f;
        if (m6843e) {
            c5155q2 = c5155q;
            if (z8) {
                f9 = 1.0f;
            }
        } else {
            c5155q2 = c5155q;
            f9 = ((Number) AbstractC11371g.m18591b(z8 ? 1.0f : 0.0f, AbstractC11365d.m18587r(140, 0, null, 6), "focus-halo", c5155q2, 3120, 20).getValue()).floatValue();
        }
        c5155q2.m8536q(false);
        c5155q2.m8506Y(-1746271574);
        boolean z9 = true;
        boolean z10 = (((i8 & 7168) ^ 3072) > 2048 && c5155q2.m8514d(f8)) || (i8 & 3072) == 2048;
        if ((((i8 & 896) ^ 384) <= 256 || !c5155q2.m8520g(interfaceC10521b0)) && (i8 & 384) != 256) {
            z9 = false;
        }
        boolean m8514d = z10 | z9 | c5155q2.m8514d(f9);
        Object m8497O = c5155q2.m8497O();
        if (m8514d || m8497O == C5145l.f20694a) {
            m8497O = new C3680d(f8, f9, 1, interfaceC10521b0);
            c5155q2.m8525i0(m8497O);
        }
        c5155q2.m8536q(false);
        InterfaceC7738q m10253b = AbstractC6092a.m10253b(interfaceC7738q, (InterfaceC5042c) m8497O);
        c5155q2.m8536q(false);
        return m10253b;
    }

    /* renamed from: b */
    public static final long m6849b(float f8, long j8) {
        return AbstractC10331a.m16523b(j8) > 0.0f ? AbstractC8970b.m15017b(AbstractC10331a.m16523b(j8) + f8, AbstractC10331a.m16524c(j8) + f8) : j8;
    }

    /* renamed from: c */
    public static final InterfaceC7738q m6850c(InterfaceC7738q interfaceC7738q, InterfaceC10521b0 interfaceC10521b0, float f8, C5155q c5155q, int i8, int i9) {
        float f9;
        C5155q c5155q2;
        InterfaceC10521b0 interfaceC10521b02;
        int i10;
        C7735n c7735n;
        float floatValue;
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        c5155q.m8506Y(1879084434);
        InterfaceC10521b0 m3266b = (i9 & 1) != 0 ? AbstractC1523g.m3266b(12) : interfaceC10521b0;
        int i11 = i9 & 2;
        C5115V0 c5115v0 = f13371a;
        if (i11 != 0) {
            f9 = ((C3679c) c5155q.m8530l(c5115v0)).m6847i() ? 1.06f : 1.025f;
        } else {
            f9 = f8;
        }
        boolean z8 = (i9 & 4) != 0;
        c5155q.m8506Y(1849434622);
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
        c5155q.m8536q(false);
        C3679c c3679c = (C3679c) c5155q.m8530l(c5115v0);
        boolean m6843e = c3679c.m6843e();
        long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
        c5155q.m8506Y(1913904112);
        boolean m6847i = c3679c.m6847i();
        C7735n c7735n2 = C7735n.f31624m;
        if (m6847i) {
            c5155q.m8506Y(1913911164);
            if (m6843e) {
                c7735n = c7735n2;
                floatValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 1.0f : 0.0f;
                i10 = 5004770;
            } else {
                i10 = 5004770;
                c7735n = c7735n2;
                floatValue = ((Number) AbstractC11371g.m18591b(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 1.0f : 0.0f, AbstractC11365d.m18587r(140, 0, null, 6), "focus-highlight", c5155q, 3120, 20).getValue()).floatValue();
            }
            Object m507h = AbstractC0203L.m507h(i10, c5155q, false);
            if (m507h == c5112u) {
                m507h = new C3681e(0, interfaceC5122Z);
                c5155q.m8525i0(m507h);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(m6848a(AbstractC7739r.m13361d(AbstractC6093a.m10258c(interfaceC7738q, (InterfaceC5042c) m507h), ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 1.0f : 0.0f).mo483j(m6843e ? c7735n : AbstractC10108l.m16142u0(c7735n, ((f9 - 1.0f) * floatValue) + 1.0f)), ((Boolean) interfaceC5122Z.getValue()).booleanValue(), m3266b, f13376f, c5155q, ((i8 << 3) & 896) | 3072, 0), m3266b);
            c5155q.m8536q(false);
            c5155q.m8536q(false);
            return m16047N;
        }
        c5155q.m8536q(false);
        c5155q.m8506Y(1913931509);
        long j9 = f13374d;
        float f10 = f13373c;
        if (m6843e) {
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3681e(1, interfaceC5122Z);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q mo483j = AbstractC6093a.m10258c(interfaceC7738q, (InterfaceC5042c) m8497O2).mo483j((((Boolean) interfaceC5122Z.getValue()).booleanValue() && z8) ? AbstractC10102f.m16044K(c7735n2, f10, j9, m3266b) : c7735n2);
            c5155q.m8536q(false);
            c5155q.m8536q(false);
            return mo483j;
        }
        c5155q.m8536q(false);
        InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 1.0f : 0.0f, AbstractC11365d.m18587r(140, 0, null, 6), "focus-highlight", c5155q, 3120, 20);
        c5155q.m8506Y(5004770);
        Object m8497O3 = c5155q.m8497O();
        if (m8497O3 == c5112u) {
            m8497O3 = new C3681e(2, interfaceC5122Z);
            c5155q.m8525i0(m8497O3);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m16142u0 = AbstractC10108l.m16142u0(AbstractC7739r.m13361d(AbstractC6093a.m10258c(interfaceC7738q, (InterfaceC5042c) m8497O3), ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 1.0f : 0.0f), (((Number) m18591b.getValue()).floatValue() * (f9 - 1.0f)) + 1.0f);
        float floatValue2 = ((Number) m18591b.getValue()).floatValue() * f13372b;
        if (Float.compare(floatValue2, 0) <= 0) {
            c5155q2 = c5155q;
            interfaceC10521b02 = m3266b;
        } else {
            c5155q2 = c5155q;
            InterfaceC10521b0 interfaceC10521b03 = m3266b;
            interfaceC10521b02 = interfaceC10521b03;
            m16142u0 = m16142u0.mo483j(new ShadowGraphicsLayerElement(floatValue2, interfaceC10521b03, false, j8, j8));
        }
        InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC10102f.m16047N(m16142u0, interfaceC10521b02), f10, C10548x.m17061c(z8 ? ((Number) m18591b.getValue()).floatValue() * C10548x.m17063e(j9) : 0.0f, j9), interfaceC10521b02);
        c5155q2.m8536q(false);
        return m16044K;
    }

    /* renamed from: d */
    public static final C5115V0 m6851d() {
        return f13371a;
    }

    /* renamed from: e */
    public static final C3679c m6852e(C5155q c5155q) {
        c5155q.m8506Y(-1467100632);
        Configuration configuration = (Configuration) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a);
        Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        int i8 = configuration.uiMode & 15;
        Object applicationContext = context.getApplicationContext();
        c5155q.m8506Y(5004770);
        boolean m8520g = c5155q.m8520g(applicationContext);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8520g || m8497O == obj) {
            Object systemService = context.getApplicationContext().getSystemService("activity");
            m8497O = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            c5155q.m8525i0(m8497O);
        }
        ActivityManager activityManager = (ActivityManager) m8497O;
        c5155q.m8536q(false);
        boolean z8 = activityManager != null && activityManager.isLowRamDevice();
        Integer valueOf = activityManager != null ? Integer.valueOf(activityManager.getMemoryClass()) : null;
        float floatValue = ((Number) c5155q.m8530l(AbstractC3676Q.f13356a)).floatValue();
        C0462b m6854g = m6854g(c5155q);
        InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10087B1, c5155q);
        int i9 = configuration.screenWidthDp;
        EnumC2944v enumC2944v = (EnumC2944v) m8606z.getValue();
        c5155q.m8506Y(-1224400529);
        boolean m8516e = c5155q.m8516e(i9) | c5155q.m8516e(i8) | c5155q.m8522h(z8) | c5155q.m8520g(valueOf) | c5155q.m8514d(floatValue) | c5155q.m8520g(m6854g) | c5155q.m8516e(enumC2944v.ordinal());
        Object m8497O2 = c5155q.m8497O();
        if (m8516e || m8497O2 == obj) {
            int i10 = configuration.screenWidthDp;
            EnumC2944v enumC2944v2 = (EnumC2944v) m8606z.getValue();
            AbstractC5444k.m9028h(m6854g, "signals");
            AbstractC5444k.m9028h(enumC2944v2, "preference");
            EnumC0461a m9575S = AbstractC5779a.m9575S(i8, i10, m6854g, enumC2944v2);
            Object c3679c = new C3679c(m9575S != null ? EnumC3683g.f13382o : i10 >= 600 ? EnumC3683g.f13381n : EnumC3683g.f13380m, i10, z8, valueOf, floatValue, m9575S);
            c5155q.m8525i0(c3679c);
            m8497O2 = c3679c;
        }
        C3679c c3679c2 = (C3679c) m8497O2;
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        return c3679c2;
    }

    /* renamed from: f */
    public static final boolean m6853f(C5155q c5155q) {
        c5155q.m8506Y(1255276728);
        Configuration configuration = (Configuration) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a);
        C0462b m6854g = m6854g(c5155q);
        InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10087B1, c5155q);
        int i8 = configuration.uiMode & 15;
        int i9 = configuration.screenWidthDp;
        EnumC2944v enumC2944v = (EnumC2944v) m8606z.getValue();
        c5155q.m8506Y(-1224400529);
        boolean m8516e = c5155q.m8516e(i9) | c5155q.m8516e(i8) | c5155q.m8520g(m6854g) | c5155q.m8516e(enumC2944v.ordinal());
        Object m8497O = c5155q.m8497O();
        if (m8516e || m8497O == C5145l.f20694a) {
            m8497O = Boolean.valueOf(AbstractC5779a.m9575S(i8, configuration.screenWidthDp, m6854g, (EnumC2944v) m8606z.getValue()) != null);
            c5155q.m8525i0(m8497O);
        }
        boolean booleanValue = ((Boolean) m8497O).booleanValue();
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        return booleanValue;
    }

    /* renamed from: g */
    public static final C0462b m6854g(C5155q c5155q) {
        c5155q.m8506Y(-1441263858);
        Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10097D1, c5155q);
        Object applicationContext = context.getApplicationContext();
        c5155q.m8506Y(5004770);
        boolean m8520g = c5155q.m8520g(applicationContext);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8520g || m8497O == obj) {
            Context applicationContext2 = context.getApplicationContext();
            AbstractC5444k.m9027g(applicationContext2, "getApplicationContext(...)");
            m8497O = AbstractC5779a.m9568K(applicationContext2);
            c5155q.m8525i0(m8497O);
        }
        C0462b c0462b = (C0462b) m8497O;
        c5155q.m8536q(false);
        boolean booleanValue = ((Boolean) m8606z.getValue()).booleanValue();
        c5155q.m8506Y(-1633490746);
        boolean m8522h = c5155q.m8522h(booleanValue) | c5155q.m8520g(c0462b);
        Object m8497O2 = c5155q.m8497O();
        if (m8522h || m8497O2 == obj) {
            m8497O2 = C0462b.m1163a(c0462b, ((Boolean) m8606z.getValue()).booleanValue());
            c5155q.m8525i0(m8497O2);
        }
        C0462b c0462b2 = (C0462b) m8497O2;
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        return c0462b2;
    }
}

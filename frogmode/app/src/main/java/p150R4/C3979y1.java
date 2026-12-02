package p150R4;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import com.anilili.data.model.Media;
import com.anilili.data.model.UserAvatar;
import com.anilili.data.model.Viewer;
import com.google.android.gms.internal.cast.AbstractC6581D;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0265x0;
import p008B.C0269z0;
import p015B6.C0367e;
import p015B6.C0374l;
import p041E6.C0900B;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p085J7.AbstractC1965l;
import p100L4.EnumC2941u;
import p109M4.C3016L;
import p125O4.C3374e0;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p140Q3.AbstractC3656a;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p153R7.AbstractC4002a;
import p159S4.AbstractC4069E1;
import p159S4.C4155i0;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4254I0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4352e2;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4425t0;
import p162T.C4224C0;
import p162T.C4272L3;
import p162T.C4370i0;
import p169T7.AbstractC4587d;
import p176U5.AbstractC4802a;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5399s2;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p219Z4.AbstractC5819c;
import p219Z4.C5831o;
import p228a5.AbstractC5927D0;
import p228a5.AbstractC5988i;
import p228a5.AbstractC5998n;
import p228a5.C5922B;
import p228a5.EnumC6012u;
import p228a5.EnumC6018x;
import p235b1.C6307i;
import p257d5.C6871i;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.AbstractC6963J0;
import p264e5.AbstractC6990f;
import p264e5.AbstractC7027x0;
import p264e5.C6961I0;
import p266e7.AbstractC7049p;
import p273f5.C7301t1;
import p282g5.AbstractC7506l;
import p282g5.C7503i;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC8134j3;
import p300i5.C8125i4;
import p320k5.C9002A7;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9384q0;
import p320k5.C9456y0;
import p320k5.C9462y6;
import p320k5.InterfaceC9110M7;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.C9897i;
import p329l5.C9952o0;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.C10519a0;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p420w4.C11823r;
import p420w4.C11824s;
import p420w4.C11825t;
import p442z0.AbstractC12295c;
import p445z3.C12363D;

/* renamed from: R4.y1 */
/* loaded from: classes3.dex */
public final class C3979y1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14643m;

    /* renamed from: n */
    public final /* synthetic */ Object f14644n;

    /* renamed from: o */
    public final /* synthetic */ Object f14645o;

    public /* synthetic */ C3979y1(Object obj, int i8, Object obj2) {
        this.f14643m = i8;
        this.f14644n = obj;
        this.f14645o = obj2;
    }

    /* renamed from: f */
    private final Object m7118f(Object obj, Object obj2) {
        C11428g m7661w;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float f8 = AbstractC8134j3.f34648a;
            C5128c0 c5128c0 = (C5128c0) this.f14645o;
            float m8386f = c5128c0.m8386f();
            if (m8386f <= 0.001f) {
                m7661w = AbstractC4002a.m7180v();
            } else if (m8386f < 0.5f) {
                m7661w = AbstractC3656a.f13260a;
                if (m7661w == null) {
                    C11427f c11427f = new C11427f("AutoMirrored.Filled.VolumeDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                    int i8 = AbstractC11418H.f48460a;
                    C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                    C5144k0 m504e = AbstractC0203L.m504e(18.5f, 12.0f);
                    m504e.m8407k(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
                    m504e.m8421y(8.05f);
                    m504e.m8407k(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
                    m504e.m8405i();
                    m504e.m8413q(5.0f, 9.0f);
                    m504e.m8421y(6.0f);
                    m504e.m8410n(4.0f);
                    m504e.m8412p(5.0f, 5.0f);
                    m504e.m8420x(4.0f);
                    m504e.m8411o(9.0f, 9.0f);
                    m504e.m8409m(5.0f);
                    m504e.m8405i();
                    C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
                    m7661w = c11427f.m18651b();
                    AbstractC3656a.f13260a = m7661w;
                }
            } else {
                m7661w = AbstractC4587d.m7661w();
            }
            AbstractC4239F0.m7398b(m7661w, c5128c0.m8386f() > 0.001f ? "Mute" : "Unmute", null, ((C3693q) this.f14644n).m6864f(C10548x.f44717e), c5155q, 0, 4);
        }
        return C0900B.f3255a;
    }

    /* renamed from: g */
    private final Object m7119g(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C5130d0 c5130d0 = (C5130d0) this.f14645o;
            Integer valueOf = Integer.valueOf(c5130d0.m8389f());
            c5155q.m8506Y(-1633490746);
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f14644n;
            boolean m8520g = c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(c5130d0);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C8125i4(interfaceC5122Z, c5130d0, null);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O, c5155q, valueOf);
        }
        return C0900B.f3255a;
    }

    /* renamed from: h */
    private final Object m7120h(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(5004770);
            C9384q0 c9384q0 = (C9384q0) this.f14644n;
            boolean m8520g = c5155q.m8520g(c9384q0);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C0374l(25, c9384q0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, null, false, null, AbstractC6929b.m12224b(2077826911, new C9952o0(0, (C9180U6) this.f14645o), c5155q), c5155q, 196608, 30);
        }
        return C0900B.f3255a;
    }

    /* renamed from: j */
    private final Object m7121j(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9456y0 c9456y0 = (C9456y0) ((InterfaceC5122Z) this.f14645o).getValue();
            C9384q0 c9384q0 = (C9384q0) this.f14644n;
            String m12078D = AbstractC6773z.m12078D(c9456y0, c9384q0);
            if (m12078D == null) {
                m12078D = AbstractC5147m.m8443n("FrogMode ", c9384q0.f39606a, " is available");
            }
            AbstractC4237E3.m7395b(m12078D, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41707f, c5155q, 0, 1572864, 65534);
        }
        return C0900B.f3255a;
    }

    /* renamed from: k */
    private final Object m7122k(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.m10214e(c7735n, 1.0f), 12);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), C7723b.f31608v, c5155q, 6);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C0269z0 c0269z0 = C0269z0.f889a;
            EnumC2941u enumC2941u = EnumC2941u.f10623o;
            EnumC2941u enumC2941u2 = (EnumC2941u) this.f14644n;
            boolean z8 = enumC2941u2 == enumC2941u;
            c5155q.m8506Y(5004770);
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f14645o;
            boolean m8520g = c5155q.m8520g(interfaceC5042c);
            Object m8497O = c5155q.m8497O();
            Object obj3 = C5145l.f20694a;
            if (m8520g || m8497O == obj3) {
                m8497O = new C3974x1(interfaceC5042c, 27);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15941c("Oldest first", z8, (InterfaceC5040a) m8497O, c0269z0.mo536a(c7735n, 1.0f, true), 0, c5155q, 6, 16);
            boolean z9 = enumC2941u2 == EnumC2941u.f10624p;
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(interfaceC5042c);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj3) {
                m8497O2 = new C3974x1(interfaceC5042c, 28);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15941c("Newest first", z9, (InterfaceC5040a) m8497O2, c0269z0.mo536a(c7735n, 1.0f, true), 0, c5155q, 6, 16);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }

    /* renamed from: m */
    private final Object m7123m(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4237E3.m7395b(((C9132P2) this.f14644n).f38352c, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 6, 0.0f, 0.0f, 13), ((C9180U6) this.f14645o).f38630k, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, AbstractC9820Z7.f41702a, c5155q, 48, 1575984, 55288);
        }
        return C0900B.f3255a;
    }

    /* renamed from: n */
    private final Object m7124n(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C11428g m8935s = AbstractC5427e.m8935s();
            c5155q.m8506Y(-1633490746);
            C5399s2 c5399s2 = (C5399s2) this.f14644n;
            boolean m8524i = c5155q.m8524i(c5399s2);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C4155i0(c5399s2, 19, (InterfaceC5122Z) this.f14645o);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15954p(m8935s, "Remove saved chapter", (InterfaceC5040a) m8497O, null, 0L, c5155q, 48, 24);
        }
        return C0900B.f3255a;
    }

    /* renamed from: o */
    private final Object m7125o(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C11428g m8935s = AbstractC5427e.m8935s();
            c5155q.m8506Y(-1633490746);
            C9462y6 c9462y6 = (C9462y6) this.f14644n;
            boolean m8524i = c5155q.m8524i(c9462y6);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C4155i0(c9462y6, 21, (InterfaceC5122Z) this.f14645o);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15954p(m8935s, "Remove download", (InterfaceC5040a) m8497O, null, 0L, c5155q, 48, 24);
        }
        return C0900B.f3255a;
    }

    /* renamed from: p */
    private final Object m7126p(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(5004770);
            C9181U7 c9181u7 = (C9181U7) this.f14645o;
            boolean m8520g = c5155q.m8520g(c9181u7);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C9897i(11, c9181u7);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC6581D.m11778c((String) this.f14644n, true, (InterfaceC5040a) m8497O, c5155q, 48, 0);
        }
        return C0900B.f3255a;
    }

    /* renamed from: q */
    private final Object m7127q(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC6581D.m11776a((C9181U7) this.f14644n, ((C9002A7) ((InterfaceC9110M7) this.f14645o)).f37690a, c5155q, 0);
        }
        return C0900B.f3255a;
    }

    /* renamed from: r */
    private final Object m7128r(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(5004770);
            C12363D c12363d = (C12363D) this.f14645o;
            boolean m8524i = c5155q.m8524i(c12363d);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C11825t(c12363d, 3);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC6581D.m11778c((String) this.f14644n, false, (InterfaceC5040a) m8497O, c5155q, 0, 2);
        }
        return C0900B.f3255a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3617M c3617m;
        String str;
        UserAvatar avatar;
        boolean z8;
        int i8 = 9;
        int i9 = 10;
        Object obj3 = C5145l.f20694a;
        C7735n c7735n = C7735n.f31624m;
        C0900B c0900b = C0900B.f3255a;
        Object obj4 = this.f14645o;
        Object obj5 = this.f14644n;
        int i10 = 2;
        switch (this.f14643m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4239F0.m7398b(AbstractC4802a.m7944o(), "Clear filter", AbstractC6079e.m10221l(c7735n, 20), ((C3693q) obj5).m6864f(((C4370i0) obj4).f16786s), c5155q, 432, 0);
                }
                return c0900b;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC12295c.m19524a(AbstractC6075a.m10198i(AbstractC6079e.f24408c, 48, 27), null, false, AbstractC6929b.m12224b(-309474700, new C3016L((InterfaceC7738q) obj5, 4, (C6928a) obj4), c5155q2), c5155q2, 3078, 6);
                }
                return c0900b;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    String preferred = ((Media) obj5).getTitle().getPreferred();
                    C3679c c3679c = (C3679c) obj4;
                    if (c3679c.m6847i() || c3679c.m6845g()) {
                        c5155q3.m8506Y(-1646287697);
                        c3617m = ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16142c;
                        c5155q3.m8536q(false);
                    } else {
                        c5155q3.m8506Y(-1646189427);
                        c3617m = ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16144e;
                        c5155q3.m8536q(false);
                    }
                    AbstractC3489c.m6469l(preferred, C3617M.m6723a(c3617m, 0L, 0L, C4871t.f19476w, null, 0L, null, null, 5, AbstractC3488b.m6368I((c3679c.m6847i() || c3679c.m6845g()) ? 42 : 34), null, 16613371), 2, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 7, 0.0f, 0.0f, 13), C10548x.f44717e, 0L, 0L, c5155q3, 28032, 96);
                }
                return c0900b;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C5831o c5831o = (C5831o) obj5;
                    AbstractC4237E3.m7395b(AbstractC5147m.m8442m(c5831o.f23011a, " is signed in"), null, 0L, 0L, C4871t.f19476w, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q4.m8530l(AbstractC4277M3.f16205a)).f16145f, c5155q4, 196608, 0, 64990);
                    AbstractC1965l.m4107a(c5831o.f23012b + " is now connected on that television.", c5155q4, 0);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q4);
                    AbstractC4362g2.m7466a((InterfaceC5040a) obj4, AbstractC3692p.m6856a(AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, (float) 20, 0.0f, 0.0f, 13), m6858c, AbstractC1523g.m3266b((float) 24), 0.0f, c5155q4, 6, 4), false, null, m6858c.m6860b(AbstractC4233E.m7386a(c5155q4)), null, null, null, AbstractC5819c.f22975d, c5155q4, 805306368, 492);
                }
                return c0900b;
            case 4:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4239F0.m7398b((C11428g) obj5, (String) obj4, AbstractC6079e.m10221l(c7735n, 20), 0L, c5155q5, 384, 8);
                }
                return c0900b;
            case 5:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    C7735n c7735n2 = C7735n.f31624m;
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6079e.f24408c, 48);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f810e, C7723b.f31612z, c5155q6, 54);
                    int i11 = c5155q6.f20740P;
                    InterfaceC5142j0 m8533n = c5155q6.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q6, m10197h);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q6.m8513c0();
                    if (c5155q6.f20739O) {
                        c5155q6.m8532m(c1388j);
                    } else {
                        c5155q6.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q6, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q6, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q6.f20739O || !AbstractC5444k.m9023c(c5155q6.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q6, i11, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q6, m13360c);
                    EnumC6018x enumC6018x = (EnumC6018x) obj5;
                    if (enumC6018x == null) {
                        c5155q6.m8506Y(88186825);
                        AbstractC4352e2.m7457b(0.0f, 0, 0, 31, 0L, 0L, c5155q6, null);
                        c5155q6 = c5155q6;
                        AbstractC4237E3.m7395b("Opening secure login…", AbstractC6075a.m10201l(c7735n2, 0.0f, 20, 0.0f, 0.0f, 13), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q6.m8530l(AbstractC4277M3.f16205a)).f16147h, c5155q6, 54, 0, 65532);
                        c5155q6.m8536q(false);
                    } else {
                        Object m506g = AbstractC0203L.m506g(88504885, 1849434622, c5155q6);
                        if (m506g == obj3) {
                            m506g = AbstractC0203L.m520u(c5155q6);
                        }
                        C10257p c10257p = (C10257p) m506g;
                        c5155q6.m8536q(false);
                        AbstractC4237E3.m7395b(enumC6018x.f23938m, null, 0L, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q6.m8530l(AbstractC4277M3.f16205a)).f16146g, c5155q6, 0, 0, 65022);
                        float f8 = 20;
                        AbstractC4237E3.m7395b(enumC6018x.f23939n, AbstractC6075a.m10201l(c7735n2, 0.0f, 8, 0.0f, f8, 5), ((C4370i0) c5155q6.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, null, c5155q6, 48, 0, 130552);
                        C3693q m6858c2 = AbstractC3692p.m6858c(c5155q6);
                        AbstractC4362g2.m7466a((InterfaceC5040a) obj4, AbstractC3692p.m6856a(AbstractC6093a.m10257b(c7735n2, c10257p), m6858c2, AbstractC1523g.m3266b(f8), 0.0f, c5155q6, 0, 4), false, null, m6858c2.m6860b(AbstractC4233E.m7386a(c5155q6)), null, null, null, AbstractC5998n.f23804d, c5155q6, 805306368, 492);
                        c5155q6.m8506Y(5004770);
                        Object m8497O = c5155q6.m8497O();
                        if (m8497O == obj3) {
                            m8497O = new C5922B(c10257p, null);
                            c5155q6.m8525i0(m8497O);
                        }
                        c5155q6.m8536q(false);
                        AbstractC5157r.m8584g((InterfaceC5044e) m8497O, c5155q6, enumC6018x);
                        c5155q6.m8536q(false);
                    }
                    c5155q6.m8536q(true);
                }
                return c0900b;
            case 6:
                C5155q c5155q7 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    float f9 = 5;
                    InterfaceC7738q m10200k = AbstractC6075a.m10200k(c7735n, f9, f9, 12, f9);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31609w, c5155q7, 54);
                    int i12 = c5155q7.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q7.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q7, m10200k);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q7.m8513c0();
                    if (c5155q7.f20739O) {
                        c5155q7.m8532m(c1388j2);
                    } else {
                        c5155q7.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q7, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q7, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q7.f20739O || !AbstractC5444k.m9023c(c5155q7.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q7, i12, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q7, m13360c2);
                    Viewer viewer = (Viewer) obj4;
                    AbstractC5988i.m9859c((viewer == null || (avatar = viewer.getAvatar()) == null) ? null : avatar.getLarge(), AbstractC6079e.m10221l(c7735n, 26), AbstractC1523g.f5359a, c5155q7, 48);
                    if (viewer == null || (str = viewer.getName()) == null) {
                        str = "Account";
                    }
                    AbstractC4237E3.m7395b(str, AbstractC6079e.m10227r(c7735n, 0.0f, 110, 1), ((C3693q) obj5).m6864f(((C10548x) c5155q7.m8530l(AbstractC4425t0.f17068a)).f44723a), 0L, C4871t.f19475v, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q7.m8530l(AbstractC4277M3.f16205a)).f16152m, c5155q7, 196656, 3120, 55256);
                    c5155q7.m8536q(true);
                }
                return c0900b;
            case 7:
                C5155q c5155q8 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    EnumC6012u enumC6012u = (EnumC6012u) obj5;
                    String str2 = enumC6012u.f23899n;
                    Integer num = (Integer) ((Map) obj4).get(enumC6012u);
                    AbstractC4237E3.m7395b(AbstractC4069E1.m7231q(str2, num != null ? num.intValue() : 0, "  "), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q8, 0, 0, 131070);
                }
                return c0900b;
            case 8:
                C5155q c5155q9 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    C6871i c6871i = (C6871i) obj5;
                    List m2345h0 = AbstractC1148q.m2345h0(c6871i.f27513d, c6871i.f27519j, c6871i.f27521l, ((Boolean) ((InterfaceC5122Z) obj4).getValue()).booleanValue() ? "No browser is available to open the source." : "");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj6 : m2345h0) {
                        if (!AbstractC7049p.m12354c1((String) obj6)) {
                            arrayList.add(obj6);
                        }
                    }
                    AbstractC4237E3.m7395b(AbstractC1147p.m2306R0(arrayList, "\n\n", null, null, 0, null, null, 62), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q9, 0, 0, 131070);
                }
                return c0900b;
            case 9:
                C5155q c5155q10 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    float f10 = AbstractC7027x0.f28337a;
                    boolean booleanValue = ((Boolean) ((InterfaceC5122Z) obj4).getValue()).booleanValue();
                    C7735n c7735n3 = C7735n.f31624m;
                    if (booleanValue) {
                        c5155q10.m8506Y(103622171);
                        AbstractC4352e2.m7457b(2, 0, 390, 26, 0L, 0L, c5155q10, AbstractC6079e.m10221l(c7735n3, 22));
                        c5155q10.m8536q(false);
                    } else {
                        C6961I0 c6961i0 = (C6961I0) obj5;
                        if (((String) c6961i0.f27910B.getValue()).length() > 0) {
                            c5155q10.m8506Y(-1082419500);
                            C3693q m6858c3 = AbstractC3692p.m6858c(c5155q10);
                            C4224C0 m6866h = m6858c3.m6866h(AbstractC4362g2.m7474i(c5155q10));
                            c5155q10.m8506Y(5004770);
                            boolean m8524i = c5155q10.m8524i(c6961i0);
                            Object m8497O2 = c5155q10.m8497O();
                            if (m8524i || m8497O2 == obj3) {
                                C0367e c0367e = new C0367e(0, c6961i0, C6961I0.class, "clearStudio", "clearStudio()V", 0, 19);
                                c5155q10.m8525i0(c0367e);
                                m8497O2 = c0367e;
                            }
                            c5155q10.m8536q(false);
                            AbstractC4362g2.m7468c((InterfaceC5040a) ((AbstractC5442i) m8497O2), AbstractC3692p.m6856a(c7735n3, m6858c3, AbstractC1523g.f5359a, 0.0f, c5155q10, 6, 4), false, m6866h, AbstractC6990f.f28159u, c5155q10, 196608, 20);
                            c5155q10.m8536q(false);
                        } else {
                            c5155q10.m8506Y(-1081793920);
                            c5155q10.m8536q(false);
                        }
                    }
                }
                return c0900b;
            case 10:
                C5155q c5155q11 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q11.m8487E()) {
                    c5155q11.m8500S();
                } else {
                    C7735n c7735n4 = C7735n.f31624m;
                    float f11 = 16;
                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n4, 1.0f), AbstractC7027x0.f28337a), f11, 0.0f, 2);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q11, 48);
                    int i13 = c5155q11.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q11.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q11, m10199j);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q11.m8513c0();
                    if (c5155q11.f20739O) {
                        c5155q11.m8532m(c1388j3);
                    } else {
                        c5155q11.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q11, m589b2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q11, m8533n3);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q11.f20739O || !AbstractC5444k.m9023c(c5155q11.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q11, i13, c1386i3);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q11, m13360c3);
                    AbstractC4239F0.m7398b(AbstractC4881d.m8074H(), null, AbstractC6079e.m10221l(c7735n4, 18), 0L, c5155q11, 432, 8);
                    String m12278c = AbstractC6963J0.m12278c((String) obj5, ((C6961I0) obj4).m12260k().getYear());
                    C3617M c3617m2 = ((C4272L3) c5155q11.m8530l(AbstractC4277M3.f16205a)).f16148i;
                    C4871t c4871t = C4871t.f19475v;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    AbstractC4237E3.m7395b(m12278c, AbstractC6075a.m10201l(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 10, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, c4871t, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m2, c5155q11, 196608, 3120, 55260);
                    AbstractC4239F0.m7398b(AbstractC3656a.m6817x(), "Left for the previous season", null, 0L, c5155q11, 48, 12);
                    AbstractC4239F0.m7398b(AbstractC4002a.m7174p(), "Right for the next season", AbstractC6075a.m10201l(c7735n4, f11, 0.0f, 0.0f, 0.0f, 14), 0L, c5155q11, 432, 8);
                    c5155q11.m8536q(true);
                }
                return c0900b;
            case 11:
                C5155q c5155q12 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    AbstractC4239F0.m7398b(((C7301t1) obj4).f29988c, null, AbstractC6079e.m10221l(c7735n, 26), ((C3693q) obj5).m6864f(((C10548x) c5155q12.m8530l(AbstractC7506l.f30966a)).f44723a), c5155q12, 432, 0);
                }
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q13.m8487E()) {
                    c5155q13.m8500S();
                } else {
                    C7735n c7735n5 = C7735n.f31624m;
                    FillElement fillElement = AbstractC6079e.f24408c;
                    C0222c c0222c = AbstractC0240l.f808c;
                    C7728g c7728g = C7723b.f31611y;
                    C0181A m591a2 = AbstractC0266y.m591a(c0222c, c7728g, c5155q13, 0);
                    int i14 = c5155q13.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q13.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q13, fillElement);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j4 = C1390k.f4891b;
                    c5155q13.m8513c0();
                    if (c5155q13.f20739O) {
                        c5155q13.m8532m(c1388j4);
                    } else {
                        c5155q13.m8531l0();
                    }
                    C1386i c1386i4 = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i4, c5155q13, m591a2);
                    C1386i c1386i5 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i5, c5155q13, m8533n4);
                    C1386i c1386i6 = C1390k.f4896g;
                    if (c5155q13.f20739O || !AbstractC5444k.m9023c(c5155q13.m8497O(), Integer.valueOf(i14))) {
                        AbstractC10303E.m16437A(i14, c5155q13, i14, c1386i6);
                    }
                    C1386i c1386i7 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i7, c5155q13, m13360c4);
                    c5155q13.m8506Y(-801251312);
                    C7301t1 c7301t1 = (C7301t1) obj5;
                    if (c7301t1 == null) {
                        z8 = false;
                    } else {
                        float f12 = 26;
                        InterfaceC7738q m10200k2 = AbstractC6075a.m10200k(c7735n5, f12, 22, f12, 10);
                        C0181A m591a3 = AbstractC0266y.m591a(c0222c, c7728g, c5155q13, 0);
                        int i15 = c5155q13.f20740P;
                        InterfaceC5142j0 m8533n5 = c5155q13.m8533n();
                        InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q13, m10200k2);
                        c5155q13.m8513c0();
                        if (c5155q13.f20739O) {
                            c5155q13.m8532m(c1388j4);
                        } else {
                            c5155q13.m8531l0();
                        }
                        AbstractC5157r.m8579d0(c1386i4, c5155q13, m591a3);
                        AbstractC5157r.m8579d0(c1386i5, c5155q13, m8533n5);
                        if (c5155q13.f20739O || !AbstractC5444k.m9023c(c5155q13.m8497O(), Integer.valueOf(i15))) {
                            AbstractC10303E.m16437A(i15, c5155q13, i15, c1386i6);
                        }
                        AbstractC5157r.m8579d0(c1386i7, c5155q13, m13360c5);
                        C5115V0 c5115v0 = AbstractC4277M3.f16205a;
                        C3617M c3617m3 = ((C4272L3) c5155q13.m8530l(c5115v0)).f16145f;
                        C4871t c4871t2 = C4871t.f19476w;
                        C5115V0 c5115v02 = AbstractC4380k0.f16860a;
                        AbstractC4237E3.m7395b(c7301t1.f29987b, null, ((C4370i0) c5155q13.m8530l(c5115v02)).f16784q, 0L, c4871t2, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m3, c5155q13, 196608, 0, 65498);
                        c5155q13.m8506Y(1571518814);
                        String str3 = c7301t1.f29989d;
                        if (!AbstractC7049p.m12354c1(str3)) {
                            AbstractC4237E3.m7395b(str3, AbstractC6075a.m10201l(c7735n5, 0.0f, 3, 0.0f, 0.0f, 13), ((C4370i0) c5155q13.m8530l(c5115v02)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q13.m8530l(c5115v0)).f16150k, c5155q13, 48, 0, 65528);
                        }
                        z8 = false;
                        c5155q13.m8536q(false);
                        c5155q13.m8536q(true);
                    }
                    c5155q13.m8536q(z8);
                    InterfaceC7738q m388K = AbstractC0165m.m388K(c7735n5);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, z8);
                    int i16 = c5155q13.f20740P;
                    InterfaceC5142j0 m8533n6 = c5155q13.m8533n();
                    InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q13, m388K);
                    c5155q13.m8513c0();
                    if (c5155q13.f20739O) {
                        c5155q13.m8532m(c1388j4);
                    } else {
                        c5155q13.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i4, c5155q13, m587e);
                    AbstractC5157r.m8579d0(c1386i5, c5155q13, m8533n6);
                    if (c5155q13.f20739O || !AbstractC5444k.m9023c(c5155q13.m8497O(), Integer.valueOf(i16))) {
                        AbstractC10303E.m16437A(i16, c5155q13, i16, c1386i6);
                    }
                    AbstractC5157r.m8579d0(c1386i7, c5155q13, m13360c6);
                    ((C6928a) obj4).mo3i(c5155q13, 0);
                    c5155q13.m8536q(true);
                    c5155q13.m8536q(true);
                }
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q14.m8487E()) {
                    c5155q14.m8500S();
                } else {
                    AbstractC4254I0.m7402a(((C7503i) obj5).f30948a, null, null, (C6928a) obj4, c5155q14, 0, 6);
                }
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && c5155q15.m8487E()) {
                    c5155q15.m8500S();
                } else {
                    c5155q15.m8506Y(-1581834229);
                    C3374e0 c3374e0 = (C3374e0) obj5;
                    long j8 = (c3374e0 == null || c3374e0.f12183i <= c3374e0.f12184j || c3374e0.f12185k) ? C10548x.f44717e : ((C4370i0) c5155q15.m8530l(AbstractC4380k0.f16860a)).f16790w;
                    c5155q15.m8536q(false);
                    AbstractC4237E3.m7395b((String) obj4, AbstractC6075a.m10198i(c7735n, 14, 9), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q15.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q15, 48, 0, 65528);
                }
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && c5155q16.m8487E()) {
                    c5155q16.m8500S();
                } else {
                    AbstractC4237E3.m7395b((String) obj4, null, C10548x.f44717e, AbstractC3488b.m6368I(18), C4871t.f19475v, null, 0L, null, AbstractC3488b.m6368I(21), 2, false, 1, 0, null, C3617M.m6723a((C3617M) c5155q16.m8530l(AbstractC4237E3.f15929a), 0L, 0L, null, null, 0L, (C10519a0) obj5, null, 0, 0L, null, 16769023), c5155q16, 200064, 3126, 54226);
                }
                return c0900b;
            case 16:
                return m7118f(obj, obj2);
            case 17:
                C5155q c5155q17 = (C5155q) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && c5155q17.m8487E()) {
                    c5155q17.m8500S();
                } else {
                    AbstractC4254I0.m7402a((C4370i0) obj4, null, (C4272L3) c5155q17.m8530l(AbstractC4277M3.f16205a), (C6928a) obj5, c5155q17, 0, 2);
                }
                return c0900b;
            case 18:
                return m7119g(obj, obj2);
            case 19:
                return m7120h(obj, obj2);
            case 20:
                return m7121j(obj, obj2);
            case 21:
                return m7122k(obj, obj2);
            case 22:
                return m7123m(obj, obj2);
            case 23:
                return m7124n(obj, obj2);
            case 24:
                return m7125o(obj, obj2);
            case 25:
                return m7126p(obj, obj2);
            case 26:
                C5155q c5155q18 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q18.m8487E()) {
                    c5155q18.m8500S();
                } else {
                    AbstractC7585p.m13184c((String) obj4, ((C9462y6) obj5).f39950d, AbstractC6079e.f24408c, null, C1029i.f3680b, c5155q18, 1573248, 4024);
                }
                return c0900b;
            case 27:
                return m7127q(obj, obj2);
            case 28:
                return m7128r(obj, obj2);
            default:
                C5155q c5155q19 = (C5155q) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && c5155q19.m8487E()) {
                    c5155q19.m8500S();
                } else {
                    c5155q19.m8506Y(5004770);
                    C12363D c12363d = (C12363D) obj5;
                    boolean m8524i2 = c5155q19.m8524i(c12363d);
                    Object m8497O3 = c5155q19.m8497O();
                    if (m8524i2 || m8497O3 == obj3) {
                        m8497O3 = new C11823r(c12363d, i8);
                        c5155q19.m8525i0(m8497O3);
                    }
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O3;
                    c5155q19.m8536q(false);
                    c5155q19.m8506Y(-1633490746);
                    Context context = (Context) obj4;
                    boolean m8524i3 = c5155q19.m8524i(c12363d) | c5155q19.m8524i(context);
                    Object m8497O4 = c5155q19.m8497O();
                    if (m8524i3 || m8497O4 == obj3) {
                        m8497O4 = new C11824s(c12363d, context, i10);
                        c5155q19.m8525i0(m8497O4);
                    }
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O4;
                    c5155q19.m8536q(false);
                    c5155q19.m8506Y(5004770);
                    boolean m8524i4 = c5155q19.m8524i(c12363d);
                    Object m8497O5 = c5155q19.m8497O();
                    if (m8524i4 || m8497O5 == obj3) {
                        m8497O5 = new C11823r(c12363d, i9);
                        c5155q19.m8525i0(m8497O5);
                    }
                    InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O5;
                    c5155q19.m8536q(false);
                    c5155q19.m8506Y(5004770);
                    boolean m8524i5 = c5155q19.m8524i(c12363d);
                    Object m8497O6 = c5155q19.m8497O();
                    if (m8524i5 || m8497O6 == obj3) {
                        m8497O6 = new C11823r(c12363d, 11);
                        c5155q19.m8525i0(m8497O6);
                    }
                    c5155q19.m8536q(false);
                    AbstractC5927D0.m9820j(interfaceC5042c, interfaceC5042c2, interfaceC5042c3, (InterfaceC5042c) m8497O6, null, null, c5155q19, 0, 48);
                }
                return c0900b;
        }
    }

    public /* synthetic */ C3979y1(Object obj, boolean z8, Object obj2, int i8) {
        this.f14643m = i8;
        this.f14645o = obj;
        this.f14644n = obj2;
    }
}

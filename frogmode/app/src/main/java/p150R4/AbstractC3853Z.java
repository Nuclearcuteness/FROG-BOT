package p150R4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p093K6.C2715b;
import p100L4.C2880c2;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p141Q4.C3695s;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5173z;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.InterfaceC6447b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p407v.AbstractC11365d;
import p407v.AbstractC11371g;

/* renamed from: R4.Z */
/* loaded from: classes.dex */
public abstract class AbstractC3853Z {

    /* renamed from: a */
    public static final C5173z f14014a = new C5173z(new C3829T(0));

    /* renamed from: b */
    public static final C5115V0 f14015b = new C5115V0(new C3829T(1));

    /* renamed from: c */
    public static final C5173z f14016c = new C5173z(new C3829T(2));

    /* renamed from: d */
    public static final C5115V0 f14017d = new C5115V0(new C3829T(3));

    /* renamed from: e */
    public static final float f14018e = 48;

    /* renamed from: f */
    public static final float f14019f = 82;

    /* renamed from: a */
    public static final void m7068a(int i8, C5155q c5155q) {
        c5155q.m8509a0(-1248384969);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3863b0 c3863b0 = (C3863b0) c5155q.m8530l(f14017d);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(c3863b0);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C0158f(20, c3863b0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8576c(c3863b0, (InterfaceC5042c) m8497O, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2715b(i8, 7);
        }
    }

    /* renamed from: b */
    public static final void m7069b(final boolean z8, final C6928a c6928a, C5155q c5155q, final int i8, final int i9) {
        C5155q c5155q2;
        c5155q.m8509a0(830163334);
        if ((((((i9 & 1) == 0 && c5155q.m8522h(z8)) ? 4 : 2) | i8) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) != 0 && !c5155q.m8485C()) {
                c5155q.m8500S();
                int i10 = i9 & 1;
            } else if ((i9 & 1) != 0) {
                z8 = ((Boolean) c5155q.m8530l(f14014a)).booleanValue();
            }
            c5155q.m8537r();
            c5155q2 = c5155q;
            InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(z8 ? 0.0f : 1.0f, AbstractC11365d.m18587r(220, 0, null, 6), "topBarShift", c5155q2, 3120, 20);
            c5155q2.m8506Y(5004770);
            boolean m8520g = c5155q2.m8520g(m18591b);
            Object m8497O = c5155q2.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C3841W(m18591b);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O;
            c5155q2.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, interfaceC0997J);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC0203L.m521v(6, c5155q2, c6928a, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(z8, c6928a, i8, i9) { // from class: R4.U

                /* renamed from: m */
                public final /* synthetic */ boolean f13922m;

                /* renamed from: n */
                public final /* synthetic */ C6928a f13923n;

                /* renamed from: o */
                public final /* synthetic */ int f13924o;

                {
                    this.f13924o = i9;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(49);
                    C6928a c6928a2 = this.f13923n;
                    int i12 = this.f13924o;
                    AbstractC3853Z.m7069b(this.f13922m, c6928a2, (C5155q) obj, m8587h0, i12);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: c */
    public static final void m7070c(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(1539901471);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-1918400976);
            if (!((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
                c6928a.mo3i(c5155q, 6);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3695s(c6928a, i8, 2);
                    return;
                }
                return;
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.f24408c, 0.0f, f14019f, 0.0f, 0.0f, 13);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC0203L.m521v(6, c5155q, c6928a, true);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C3695s(c6928a, i8, 3);
        }
    }

    /* renamed from: d */
    public static final C5115V0 m7071d() {
        return f14015b;
    }

    /* renamed from: e */
    public static final C0911j m7072e(boolean z8, C5155q c5155q) {
        Object m506g = AbstractC0203L.m506g(-437912360, 1849434622, c5155q);
        Object obj = C5145l.f20694a;
        if (m506g == obj) {
            m506g = new C3858a0();
            c5155q.m8525i0(m506g);
        }
        C3858a0 c3858a0 = (C3858a0) m506g;
        c5155q.m8536q(false);
        float mo627y = ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo627y(24);
        InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10289n0, c5155q);
        Boolean bool = (Boolean) m8606z.getValue();
        bool.getClass();
        c5155q.m8506Y(-1633490746);
        boolean m8520g = c5155q.m8520g(m8606z);
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == obj) {
            m8497O = new C3845X(c3858a0, m8606z, null);
            c5155q.m8525i0(m8497O);
        }
        c5155q.m8536q(false);
        AbstractC5157r.m8584g((InterfaceC5044e) m8497O, c5155q, bool);
        boolean booleanValue = ((Boolean) m8606z.getValue()).booleanValue();
        c5155q.m8506Y(-1224400529);
        boolean m8522h = c5155q.m8522h(booleanValue) | c5155q.m8522h(z8) | c5155q.m8514d(mo627y);
        Object m8497O2 = c5155q.m8497O();
        if (m8522h || m8497O2 == obj) {
            m8497O2 = new C3849Y(z8, mo627y, c3858a0, m8606z);
            c5155q.m8525i0(m8497O2);
        }
        c5155q.m8536q(false);
        C0911j c0911j = new C0911j(c3858a0, (C3849Y) m8497O2);
        c5155q.m8536q(false);
        return c0911j;
    }
}

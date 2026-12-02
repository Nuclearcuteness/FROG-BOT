package p420w4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.LayoutWeightElement;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p008B.InterfaceC0251q0;
import p013B4.C0339a;
import p015B6.C0377o;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p100L4.EnumC2950x;
import p141Q4.C3679c;
import p141Q4.C3699w;
import p141Q4.C3702z;
import p150R4.AbstractC3821Q2;
import p150R4.C3824R2;
import p150R4.C3837V;
import p153R7.AbstractC4002a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.InterfaceC5441h;
import p248c5.C6532O;
import p273f5.C7290q;
import p282g5.AbstractC7501g;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p329l5.C9743R2;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p445z3.C12363D;

/* renamed from: w4.Z */
/* loaded from: classes.dex */
public final class C11792Z implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ C3702z f49968A;

    /* renamed from: B */
    public final /* synthetic */ boolean f49969B;

    /* renamed from: C */
    public final /* synthetic */ boolean f49970C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5042c f49971D;

    /* renamed from: E */
    public final /* synthetic */ C3824R2 f49972E;

    /* renamed from: F */
    public final /* synthetic */ int f49973F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5122Z f49974G;

    /* renamed from: m */
    public final /* synthetic */ C3679c f49975m;

    /* renamed from: n */
    public final /* synthetic */ boolean f49976n;

    /* renamed from: o */
    public final /* synthetic */ String f49977o;

    /* renamed from: p */
    public final /* synthetic */ boolean f49978p;

    /* renamed from: q */
    public final /* synthetic */ C0377o f49979q;

    /* renamed from: r */
    public final /* synthetic */ boolean f49980r;

    /* renamed from: s */
    public final /* synthetic */ C12363D f49981s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f49982t;

    /* renamed from: u */
    public final /* synthetic */ C6532O f49983u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f49984v;

    /* renamed from: w */
    public final /* synthetic */ C10257p f49985w;

    /* renamed from: x */
    public final /* synthetic */ C3699w f49986x;

    /* renamed from: y */
    public final /* synthetic */ C3699w f49987y;

    /* renamed from: z */
    public final /* synthetic */ C3702z f49988z;

    public C11792Z(C3679c c3679c, boolean z8, String str, boolean z9, C0377o c0377o, boolean z10, C12363D c12363d, InterfaceC5040a interfaceC5040a, C6532O c6532o, InterfaceC5122Z interfaceC5122Z, C10257p c10257p, C3699w c3699w, C3699w c3699w2, C3702z c3702z, C3702z c3702z2, boolean z11, boolean z12, InterfaceC5042c interfaceC5042c, C3824R2 c3824r2, int i8, InterfaceC5122Z interfaceC5122Z2) {
        this.f49975m = c3679c;
        this.f49976n = z8;
        this.f49977o = str;
        this.f49978p = z9;
        this.f49979q = c0377o;
        this.f49980r = z10;
        this.f49981s = c12363d;
        this.f49982t = interfaceC5040a;
        this.f49983u = c6532o;
        this.f49984v = interfaceC5122Z;
        this.f49985w = c10257p;
        this.f49986x = c3699w;
        this.f49987y = c3699w2;
        this.f49988z = c3702z;
        this.f49968A = c3702z2;
        this.f49969B = z11;
        this.f49970C = z12;
        this.f49971D = interfaceC5042c;
        this.f49972E = c3824r2;
        this.f49973F = i8;
        this.f49974G = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C7735n c7735n;
        boolean z8;
        C10257p c10257p;
        InterfaceC5122Z interfaceC5122Z;
        boolean z9;
        Object obj4;
        int i8;
        boolean z10;
        InterfaceC5040a interfaceC5040a;
        InterfaceC5441h interfaceC5441h;
        C0377o c0377o;
        InterfaceC0251q0 interfaceC0251q0 = (InterfaceC0251q0) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(interfaceC0251q0, "innerPadding");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(interfaceC0251q0) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3679c c3679c = this.f49975m;
            boolean z11 = c3679c.m6847i() && (this.f49976n || AbstractC5444k.m9023c(this.f49977o, "detail/{id}"));
            C7735n c7735n2 = C7735n.f31624m;
            boolean z12 = this.f49978p;
            InterfaceC7738q m13013b = AbstractC7501g.m13013b((!z12 || (c0377o = this.f49979q) == null) ? AbstractC6079e.f24408c : AbstractC4002a.m7181w(AbstractC6079e.f24408c, c0377o));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m13013b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C6076b c6076b = C6076b.f24403a;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.f24408c, 0.0f, 0.0f, 0.0f, this.f49980r ? 0 : interfaceC0251q0.mo564a(), 7);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31608v, c5155q, 0);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            c5155q.m8506Y(-1312685854);
            C5112U c5112u = C5145l.f20694a;
            String str = this.f49977o;
            C12363D c12363d = this.f49981s;
            InterfaceC5040a interfaceC5040a2 = this.f49982t;
            C10257p c10257p2 = this.f49985w;
            C3699w c3699w = this.f49986x;
            boolean z13 = this.f49969B;
            InterfaceC5122Z interfaceC5122Z2 = this.f49974G;
            if (z13 && c3679c.m6844f() && !c3679c.m6847i()) {
                List list = AbstractC11802e0.f50029a;
                EnumC2950x enumC2950x = (EnumC2950x) interfaceC5122Z2.getValue();
                c5155q.m8506Y(5004770);
                boolean m8524i = c5155q.m8524i(c12363d);
                Object m8497O = c5155q.m8497O();
                Object obj5 = m8497O;
                if (m8524i || m8497O == c5112u) {
                    C9743R2 c9743r2 = new C9743R2(4, c12363d);
                    c5155q.m8525i0(c9743r2);
                    obj5 = c9743r2;
                }
                c5155q.m8536q(false);
                z8 = z12;
                interfaceC5122Z = interfaceC5122Z2;
                c7735n = c7735n2;
                AbstractC11802e0.m19017b(str, enumC2950x, (InterfaceC5042c) ((AbstractC5442i) obj5), interfaceC5040a2, c10257p2, c3699w, AbstractC6079e.m10212c(c7735n2, 1.0f), c5155q, 1597440);
                c10257p = c10257p2;
            } else {
                c7735n = c7735n2;
                z8 = z12;
                c10257p = c10257p2;
                interfaceC5122Z = interfaceC5122Z2;
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            final C6532O c6532o = this.f49983u;
            boolean m8524i2 = c5155q.m8524i(c6532o);
            final InterfaceC5122Z interfaceC5122Z3 = this.f49984v;
            boolean m8520g = m8524i2 | c5155q.m8520g(interfaceC5122Z3);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == c5112u) {
                z9 = false;
                final boolean z14 = false ? 1 : 0;
                InterfaceC5040a interfaceC5040a3 = new InterfaceC5040a() { // from class: w4.Y
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        C0900B c0900b = C0900B.f3255a;
                        InterfaceC5122Z interfaceC5122Z4 = interfaceC5122Z3;
                        C6532O c6532o2 = c6532o;
                        switch (z14) {
                            case 0:
                                c6532o2.m11471f();
                                List list2 = AbstractC11802e0.f50029a;
                                interfaceC5122Z4.setValue(Boolean.TRUE);
                                break;
                            default:
                                c6532o2.m11471f();
                                List list3 = AbstractC11802e0.f50029a;
                                interfaceC5122Z4.setValue(Boolean.TRUE);
                                break;
                        }
                        return c0900b;
                    }
                };
                c5155q.m8525i0(interfaceC5040a3);
                obj4 = interfaceC5040a3;
            } else {
                z9 = false;
                obj4 = m8497O2;
            }
            InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) obj4;
            c5155q.m8536q(z9);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            int i11 = this.f49973F;
            boolean z15 = z8 && i11 >= 0;
            boolean z16 = i11 > 0;
            if (i11 < 0 || i11 >= AbstractC1148q.m2344g0(AbstractC11802e0.f50029a)) {
                i8 = -1633490746;
                z10 = false;
            } else {
                i8 = -1633490746;
                z10 = true;
            }
            c5155q.m8506Y(i8);
            boolean m8516e = c5155q.m8516e(i11) | c5155q.m8524i(c12363d);
            Object m8497O3 = c5155q.m8497O();
            Object obj6 = m8497O3;
            if (m8516e || m8497O3 == c5112u) {
                C3837V c3837v = new C3837V(i11, c12363d, 1);
                c5155q.m8525i0(c3837v);
                obj6 = c3837v;
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj6;
            c5155q.m8536q(false);
            C3824R2 c3824r2 = this.f49972E;
            InterfaceC7738q m7052b = AbstractC3821Q2.m7052b(layoutWeightElement, c3824r2, z15, z16, z10, interfaceC5042c);
            boolean z17 = this.f49970C;
            InterfaceC5042c interfaceC5042c2 = this.f49971D;
            C3699w c3699w2 = this.f49987y;
            C3702z c3702z = this.f49988z;
            C3702z c3702z2 = this.f49968A;
            AbstractC11802e0.m19016a(c12363d, z17, interfaceC5042c2, c3699w, c3699w2, c3702z, c3702z2, interfaceC5040a4, interfaceC5040a2, c3824r2, m7052b, c5155q, 0);
            C5155q c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8506Y(1697918065);
            if (z11) {
                EnumC2950x enumC2950x2 = (EnumC2950x) interfaceC5122Z.getValue();
                c5155q2.m8506Y(5004770);
                boolean m8524i3 = c5155q2.m8524i(c12363d);
                Object m8497O4 = c5155q2.m8497O();
                if (m8524i3 || m8497O4 == c5112u) {
                    m8497O4 = new C9743R2(5, c12363d);
                    c5155q2.m8525i0(m8497O4);
                }
                c5155q2.m8536q(false);
                InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) ((AbstractC5442i) m8497O4);
                c5155q2.m8506Y(5004770);
                boolean m8524i4 = c5155q2.m8524i(c12363d);
                Object m8497O5 = c5155q2.m8497O();
                if (m8524i4 || m8497O5 == c5112u) {
                    m8497O5 = new C0339a(15, c12363d);
                    c5155q2.m8525i0(m8497O5);
                }
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O5;
                c5155q2.m8536q(false);
                c5155q2.m8506Y(-1633490746);
                boolean m8524i5 = c5155q2.m8524i(c6532o) | c5155q2.m8520g(interfaceC5122Z3);
                Object m8497O6 = c5155q2.m8497O();
                if (m8524i5 || m8497O6 == c5112u) {
                    interfaceC5040a = interfaceC5040a2;
                    final int i12 = 1;
                    m8497O6 = new InterfaceC5040a() { // from class: w4.Y
                        @Override // p186V6.InterfaceC5040a
                        /* renamed from: a */
                        public final Object mo15a() {
                            C0900B c0900b = C0900B.f3255a;
                            InterfaceC5122Z interfaceC5122Z4 = interfaceC5122Z3;
                            C6532O c6532o2 = c6532o;
                            switch (i12) {
                                case 0:
                                    c6532o2.m11471f();
                                    List list2 = AbstractC11802e0.f50029a;
                                    interfaceC5122Z4.setValue(Boolean.TRUE);
                                    break;
                                default:
                                    c6532o2.m11471f();
                                    List list3 = AbstractC11802e0.f50029a;
                                    interfaceC5122Z4.setValue(Boolean.TRUE);
                                    break;
                            }
                            return c0900b;
                        }
                    };
                    c5155q2.m8525i0(m8497O6);
                } else {
                    interfaceC5040a = interfaceC5040a2;
                }
                InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O6;
                c5155q2.m8536q(false);
                if (AbstractC5444k.m9023c(str, "home")) {
                    c5155q2.m8506Y(1097173034);
                    c5155q2.m8506Y(5004770);
                    boolean m8520g2 = c5155q2.m8520g(c3702z);
                    Object m8497O7 = c5155q2.m8497O();
                    if (m8520g2 || m8497O7 == c5112u) {
                        m8497O7 = new C7290q(15, c3702z);
                        c5155q2.m8525i0(m8497O7);
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(false);
                    interfaceC5441h = (AbstractC5442i) m8497O7;
                } else if (AbstractC5444k.m9023c(str, "detail/{id}")) {
                    c5155q2.m8506Y(1097244520);
                    c5155q2.m8506Y(5004770);
                    boolean m8520g3 = c5155q2.m8520g(c3702z2);
                    Object m8497O8 = c5155q2.m8497O();
                    if (m8520g3 || m8497O8 == c5112u) {
                        m8497O8 = new C7290q(16, c3702z2);
                        c5155q2.m8525i0(m8497O8);
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(false);
                    interfaceC5441h = (AbstractC5442i) m8497O8;
                } else {
                    c5155q2.m8506Y(1097308379);
                    c5155q2.m8536q(false);
                    interfaceC5441h = null;
                }
                AbstractC11802e0.m19018c(str, enumC2950x2, interfaceC5042c3, interfaceC5040a, interfaceC5040a5, interfaceC5040a6, c10257p, c3699w, c3699w2, (InterfaceC5040a) interfaceC5441h, c6076b.mo590a(c7735n, C7723b.f31600n), c5155q2, 1572864);
                c5155q2 = c5155q2;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        return C0900B.f3255a;
    }
}

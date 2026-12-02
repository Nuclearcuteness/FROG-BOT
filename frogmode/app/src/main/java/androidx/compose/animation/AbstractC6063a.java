package androidx.compose.animation;

import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.LinkedHashMap;
import p004A3.C0113E;
import p043F.C0977p;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p106M1.AbstractC2997b;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.C6457l;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.C10100d;
import p349o.AbstractC10303E;
import p399u.AbstractC11155I;
import p399u.C11147A;
import p399u.C11150D;
import p399u.C11153G;
import p399u.C11154H;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11162P;
import p399u.C11167V;
import p399u.C11176c;
import p399u.C11179d0;
import p399u.C11183f0;
import p399u.C11192o;
import p399u.C11193p;
import p399u.C11195r;
import p399u.C11196s;
import p399u.C11197t;
import p399u.C11198u;
import p399u.C11199v;
import p399u.C11200w;
import p399u.C11201x;
import p399u.C11203z;
import p399u.EnumC11149C;
import p407v.AbstractC11324A0;
import p407v.AbstractC11330D0;
import p407v.AbstractC11344K0;
import p407v.AbstractC11365d;
import p407v.C11328C0;
import p407v.C11347N;
import p407v.C11368e0;
import p407v.C11388o0;
import p407v.C11400u0;

/* renamed from: androidx.compose.animation.a */
/* loaded from: classes.dex */
public abstract class AbstractC6063a {
    /* renamed from: a */
    public static final void m10168a(C11400u0 c11400u0, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, C11160N c11160n, C11161O c11161o, InterfaceC5044e interfaceC5044e, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        int i10;
        int i11;
        C11400u0 c11400u02;
        Object obj;
        C11388o0 c11388o0;
        C11388o0 c11388o02;
        C11388o0 c11388o03;
        boolean z8;
        C11388o0 c11388o04;
        C11388o0 c11388o05;
        C11388o0 c11388o06;
        C11388o0 c11388o07;
        C11388o0 c11388o08;
        C11161O c11161o2;
        C11160N c11160n2;
        boolean z9;
        C6928a c6928a2 = c6928a;
        c5155q.m8509a0(-891967166);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c11400u0) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(c11160n) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8520g(c11161o) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8524i(interfaceC5044e) ? 131072 : 65536;
        }
        int i12 = i9 | 1572864;
        if ((12582912 & i8) == 0) {
            i12 |= c5155q.m8524i(c6928a2) ? 8388608 : 4194304;
        }
        int i13 = i12;
        if ((4793491 & i13) == 4793490 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean booleanValue = ((Boolean) interfaceC5042c.mo350c(c11400u0.f48377d.getValue())).booleanValue();
            AbstractC2997b abstractC2997b = c11400u0.f48374a;
            if (booleanValue || ((Boolean) interfaceC5042c.mo350c(abstractC2997b.mo5284c())).booleanValue() || c11400u0.m18631g() || c11400u0.m18628d()) {
                c5155q.m8506Y(1787977937);
                int i14 = i13 & 14;
                int i15 = i14 | 48;
                int i16 = i15 & 14;
                boolean z10 = ((i16 ^ 6) > 4 && c5155q.m8520g(c11400u0)) || (i15 & 6) == 4;
                Object m8497O = c5155q.m8497O();
                Object obj2 = C5145l.f20694a;
                if (z10 || m8497O == obj2) {
                    m8497O = abstractC2997b.mo5284c();
                    c5155q.m8525i0(m8497O);
                }
                if (c11400u0.m18631g()) {
                    m8497O = abstractC2997b.mo5284c();
                }
                c5155q.m8506Y(-466616829);
                EnumC11149C m10173f = m10173f(c11400u0, interfaceC5042c, m8497O, c5155q);
                c5155q.m8536q(false);
                Object value = c11400u0.f48377d.getValue();
                c5155q.m8506Y(-466616829);
                EnumC11149C m10173f2 = m10173f(c11400u0, interfaceC5042c, value, c5155q);
                c5155q.m8536q(false);
                int i17 = i16 | 3072;
                Object obj3 = AbstractC11324A0.f48062a;
                int i18 = (i17 & 14) ^ 6;
                boolean z11 = (i18 > 4 && c5155q.m8520g(c11400u0)) || (i17 & 6) == 4;
                Object m8497O2 = c5155q.m8497O();
                if (z11 || m8497O2 == obj2) {
                    i10 = i17;
                    i11 = i13;
                    m8497O2 = new C11400u0(new C11347N(m10173f), c11400u0, AbstractC5147m.m8448s(new StringBuilder(), c11400u0.f48376c, " > EnterExitTransition"));
                    c5155q.m8525i0(m8497O2);
                } else {
                    i10 = i17;
                    i11 = i13;
                }
                C11400u0 c11400u03 = (C11400u0) m8497O2;
                boolean m8520g = ((i18 > 4 && c5155q.m8520g(c11400u0)) || (i10 & 6) == 4) | c5155q.m8520g(c11400u03);
                Object m8497O3 = c5155q.m8497O();
                if (m8520g || m8497O3 == obj2) {
                    m8497O3 = new C0113E(c11400u0, 24, c11400u03);
                    c5155q.m8525i0(m8497O3);
                }
                AbstractC5157r.m8576c(c11400u03, (InterfaceC5042c) m8497O3, c5155q);
                if (c11400u0.m18631g()) {
                    c11400u03.m18636l(m10173f, m10173f2);
                } else {
                    c11400u03.m18641q(m10173f2);
                    c11400u03.f48384k.setValue(Boolean.FALSE);
                }
                InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5044e, c5155q);
                Object mo5284c = c11400u03.f48374a.mo5284c();
                C5136g0 c5136g0 = c11400u03.f48377d;
                Object mo3i = interfaceC5044e.mo3i(mo5284c, c5136g0.getValue());
                boolean m8520g2 = c5155q.m8520g(c11400u03) | c5155q.m8520g(m8571Z);
                Object m8497O4 = c5155q.m8497O();
                if (m8520g2 || m8497O4 == obj2) {
                    m8497O4 = new C11195r(c11400u03, m8571Z, null);
                    c5155q.m8525i0(m8497O4);
                }
                InterfaceC5122Z m8566U = AbstractC5157r.m8566U((InterfaceC5044e) m8497O4, c5155q, mo3i);
                AbstractC2997b abstractC2997b2 = c11400u03.f48374a;
                Object mo5284c2 = abstractC2997b2.mo5284c();
                EnumC11149C enumC11149C = EnumC11149C.f47458o;
                if (mo5284c2 == enumC11149C && c5136g0.getValue() == enumC11149C && ((Boolean) m8566U.getValue()).booleanValue()) {
                    c5155q.m8506Y(1790256282);
                    c5155q.m8536q(false);
                    c6928a2 = c6928a;
                    z9 = false;
                } else {
                    c5155q.m8506Y(1788869559);
                    boolean z12 = i14 == 4;
                    Object m8497O5 = c5155q.m8497O();
                    if (z12 || m8497O5 == obj2) {
                        m8497O5 = new C11203z();
                        c5155q.m8525i0(m8497O5);
                    }
                    C11203z c11203z = (C11203z) m8497O5;
                    C11328C0 c11328c0 = AbstractC11155I.f47475a;
                    C11153G c11153g = C11153G.f47472n;
                    boolean m8520g3 = c5155q.m8520g(c11400u03);
                    Object m8497O6 = c5155q.m8497O();
                    C5112U c5112u = C5112U.f20651r;
                    if (m8520g3 || m8497O6 == obj2) {
                        m8497O6 = AbstractC5157r.m8564S(c11160n, c5112u);
                        c5155q.m8525i0(m8497O6);
                    }
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O6;
                    Object mo5284c3 = abstractC2997b2.mo5284c();
                    Object value2 = c5136g0.getValue();
                    EnumC11149C enumC11149C2 = EnumC11149C.f47457n;
                    if (mo5284c3 == value2 && abstractC2997b2.mo5284c() == enumC11149C2) {
                        if (c11400u03.m18631g()) {
                            interfaceC5122Z.setValue(c11160n);
                        } else {
                            interfaceC5122Z.setValue(C11160N.f47500b);
                        }
                    } else if (c5136g0.getValue() == enumC11149C2) {
                        interfaceC5122Z.setValue(((C11160N) interfaceC5122Z.getValue()).m18405a(c11160n));
                    }
                    C11160N c11160n3 = (C11160N) interfaceC5122Z.getValue();
                    boolean m8520g4 = c5155q.m8520g(c11400u03);
                    Object m8497O7 = c5155q.m8497O();
                    if (m8520g4 || m8497O7 == obj2) {
                        m8497O7 = AbstractC5157r.m8564S(c11161o, c5112u);
                        c5155q.m8525i0(m8497O7);
                    }
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O7;
                    if (abstractC2997b2.mo5284c() == c5136g0.getValue() && abstractC2997b2.mo5284c() == enumC11149C2) {
                        if (c11400u03.m18631g()) {
                            interfaceC5122Z2.setValue(c11161o);
                        } else {
                            interfaceC5122Z2.setValue(C11161O.f47502b);
                        }
                    } else if (c5136g0.getValue() != enumC11149C2) {
                        interfaceC5122Z2.setValue(((C11161O) interfaceC5122Z2.getValue()).m18406a(c11161o));
                    }
                    C11161O c11161o3 = (C11161O) interfaceC5122Z2.getValue();
                    C11183f0 c11183f0 = c11160n3.f47501a;
                    boolean z13 = (c11183f0.f47569b == null && c11161o3.f47504a.f47569b == null) ? false : true;
                    boolean z14 = (c11183f0.f47570c == null && c11161o3.f47504a.f47570c == null) ? false : true;
                    if (z13) {
                        c5155q.m8506Y(-821375963);
                        C11328C0 c11328c02 = AbstractC11330D0.f48076g;
                        Object m8497O8 = c5155q.m8497O();
                        if (m8497O8 == obj2) {
                            m8497O8 = "Built-in slide";
                            c5155q.m8525i0("Built-in slide");
                        }
                        c11400u02 = c11400u03;
                        obj = obj2;
                        C11388o0 m18537a = AbstractC11324A0.m18537a(c11400u02, c11328c02, (String) m8497O8, c5155q, 384, 0);
                        c5155q.m8536q(false);
                        c11388o0 = m18537a;
                    } else {
                        c11400u02 = c11400u03;
                        obj = obj2;
                        c5155q.m8506Y(-821278096);
                        c5155q.m8536q(false);
                        c11388o0 = null;
                    }
                    if (z14) {
                        c5155q.m8506Y(-821202177);
                        C11328C0 c11328c03 = AbstractC11330D0.f48077h;
                        Object m8497O9 = c5155q.m8497O();
                        if (m8497O9 == obj) {
                            m8497O9 = "Built-in shrink/expand";
                            c5155q.m8525i0("Built-in shrink/expand");
                        }
                        C11388o0 m18537a2 = AbstractC11324A0.m18537a(c11400u02, c11328c03, (String) m8497O9, c5155q, 384, 0);
                        c5155q.m8536q(false);
                        c11388o02 = m18537a2;
                    } else {
                        c5155q.m8506Y(-821099041);
                        c5155q.m8536q(false);
                        c11388o02 = null;
                    }
                    if (z14) {
                        c5155q.m8506Y(-821034002);
                        C11328C0 c11328c04 = AbstractC11330D0.f48076g;
                        Object m8497O10 = c5155q.m8497O();
                        if (m8497O10 == obj) {
                            m8497O10 = "Built-in InterruptionHandlingOffset";
                            c5155q.m8525i0("Built-in InterruptionHandlingOffset");
                        }
                        C11388o0 m18537a3 = AbstractC11324A0.m18537a(c11400u02, c11328c04, (String) m8497O10, c5155q, 384, 0);
                        c5155q.m8536q(false);
                        c11388o03 = m18537a3;
                    } else {
                        c5155q.m8506Y(-820883777);
                        c5155q.m8536q(false);
                        c11388o03 = null;
                    }
                    C11183f0 c11183f02 = c11161o3.f47504a;
                    boolean z15 = !z14;
                    boolean z16 = (c11183f0.f47568a == null && c11161o3.f47504a.f47568a == null) ? false : true;
                    boolean z17 = (c11183f0.f47571d == null && c11161o3.f47504a.f47571d == null) ? false : true;
                    if (z16) {
                        c5155q.m8506Y(-675389204);
                        C11328C0 c11328c05 = AbstractC11330D0.f48070a;
                        Object m8497O11 = c5155q.m8497O();
                        if (m8497O11 == obj) {
                            m8497O11 = "Built-in alpha";
                            c5155q.m8525i0("Built-in alpha");
                        }
                        z8 = z15;
                        C11388o0 m18537a4 = AbstractC11324A0.m18537a(c11400u02, c11328c05, (String) m8497O11, c5155q, 384, 0);
                        c5155q.m8536q(false);
                        c11388o04 = m18537a4;
                    } else {
                        z8 = z15;
                        c5155q.m8506Y(-675252433);
                        c5155q.m8536q(false);
                        c11388o04 = null;
                    }
                    if (z17) {
                        c5155q.m8506Y(-675193780);
                        C11328C0 c11328c06 = AbstractC11330D0.f48070a;
                        Object m8497O12 = c5155q.m8497O();
                        if (m8497O12 == obj) {
                            m8497O12 = "Built-in scale";
                            c5155q.m8525i0("Built-in scale");
                        }
                        c11388o05 = c11388o04;
                        C11388o0 m18537a5 = AbstractC11324A0.m18537a(c11400u02, c11328c06, (String) m8497O12, c5155q, 384, 0);
                        c5155q.m8536q(false);
                        c11388o06 = m18537a5;
                    } else {
                        c11388o05 = c11388o04;
                        c5155q.m8506Y(-675057009);
                        c5155q.m8536q(false);
                        c11388o06 = null;
                    }
                    if (z17) {
                        c5155q.m8506Y(-674987940);
                        c11388o07 = c11388o06;
                        c11388o08 = AbstractC11324A0.m18537a(c11400u02, AbstractC11155I.f47475a, "TransformOriginInterruptionHandling", c5155q, 384, 0);
                        c5155q.m8536q(false);
                    } else {
                        c11388o07 = c11388o06;
                        c5155q.m8506Y(-674835793);
                        c5155q.m8536q(false);
                        c11388o08 = null;
                    }
                    boolean m8524i = c5155q.m8524i(c11388o05) | c5155q.m8520g(c11160n3) | c5155q.m8520g(c11161o3) | c5155q.m8524i(c11388o07) | c5155q.m8520g(c11400u02) | c5155q.m8524i(c11388o08);
                    Object m8497O13 = c5155q.m8497O();
                    if (m8524i || m8497O13 == obj) {
                        c11161o2 = c11161o3;
                        c11160n2 = c11160n3;
                        m8497O13 = new C11150D(c11388o05, c11388o07, c11400u02, c11160n2, c11161o2, c11388o08);
                        c5155q.m8525i0(m8497O13);
                    } else {
                        c11161o2 = c11161o3;
                        c11160n2 = c11160n3;
                    }
                    C11150D c11150d = (C11150D) m8497O13;
                    C7735n c7735n = C7735n.f31624m;
                    boolean m8522h = c5155q.m8522h(z8) | c5155q.m8520g(c11153g);
                    Object m8497O14 = c5155q.m8497O();
                    if (m8522h || m8497O14 == obj) {
                        m8497O14 = new C11154H(c11153g, z8);
                        c5155q.m8525i0(m8497O14);
                    }
                    InterfaceC7738q mo483j = AbstractC6096a.m10266a(c7735n, (InterfaceC5042c) m8497O14).mo483j(new EnterExitTransitionElement(c11400u02, c11388o02, c11388o03, c11388o0, c11160n2, c11161o2, c11153g, c11150d));
                    c5155q.m8506Y(1581766416);
                    c5155q.m8536q(false);
                    InterfaceC7738q mo483j2 = interfaceC7738q.mo483j(mo483j.mo483j(c7735n));
                    Object m8497O15 = c5155q.m8497O();
                    if (m8497O15 == obj) {
                        m8497O15 = new C11192o(c11203z);
                        c5155q.m8525i0(m8497O15);
                    }
                    C11192o c11192o = (C11192o) m8497O15;
                    int i19 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j2);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c11192o);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i19))) {
                        AbstractC10303E.m16437A(i19, c5155q, i19, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    c6928a2 = c6928a;
                    c6928a2.mo360e(c11203z, c5155q, Integer.valueOf((i11 >> 18) & 112));
                    c5155q.m8536q(true);
                    z9 = false;
                    c5155q.m8536q(false);
                }
                c5155q.m8536q(z9);
            } else {
                c5155q.m8506Y(1790262234);
                c5155q.m8536q(false);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C11193p(c11400u0, interfaceC5042c, interfaceC7738q, c11160n, c11161o, interfaceC5044e, c6928a2, i8);
        }
    }

    /* renamed from: b */
    public static final void m10169b(C11347N c11347n, InterfaceC7738q interfaceC7738q, C11160N c11160n, C11161O c11161o, String str, C6928a c6928a, C5155q c5155q, int i8) {
        C11160N c11160n2;
        String str2;
        c5155q.m8509a0(-222898426);
        int i9 = i8 | (c5155q.m8520g(c11347n) ? 4 : 2) | 24960;
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c11160n2 = c11160n;
            str2 = str;
        } else {
            C11160N m18405a = AbstractC11155I.m18401b(null, 3).m18405a(AbstractC11155I.m18400a());
            m10172e(AbstractC11324A0.m18539c(c11347n, "AnimatedVisibility", c5155q, (i9 & 14) | 48), C11176c.f47537q, interfaceC7738q, m18405a, c11161o, c6928a, c5155q, 224688);
            c11160n2 = m18405a;
            str2 = "AnimatedVisibility";
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C11199v(c11347n, interfaceC7738q, c11160n2, c11161o, str2, c6928a, i8);
        }
    }

    /* renamed from: c */
    public static final void m10170c(boolean z8, C7735n c7735n, C11160N c11160n, C11161O c11161o, String str, C6928a c6928a, C5155q c5155q, int i8) {
        C11160N c11160n2;
        C11161O c11161o2;
        String str2;
        C7735n c7735n2;
        int i9 = 1;
        c5155q.m8509a0(1766503102);
        int i10 = i8 | (c5155q.m8522h(z8) ? 32 : 16) | 224640;
        if ((599185 & i10) == 599184 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
            c11160n2 = c11160n;
            c11161o2 = c11161o;
            str2 = str;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            C7729h c7729h = C7723b.f31610x;
            C11160N m18401b = AbstractC11155I.m18401b(null, 3);
            Object obj = AbstractC11344K0.f48129a;
            C11368e0 m18586q = AbstractC11365d.m18586q(0.0f, 400.0f, 1, new C6457l(AbstractC3487a.m6332g(1, 1)));
            C11176c c11176c = C11176c.f47540t;
            C7729h c7729h2 = C7723b.f31608v;
            boolean m9023c = AbstractC5444k.m9023c(c7729h, c7729h2);
            C7730i c7730i = C7723b.f31603q;
            C7730i c7730i2 = C7723b.f31606t;
            C7730i c7730i3 = C7723b.f31600n;
            C11160N m18405a = m18401b.m18405a(new C11160N(new C11183f0((C11162P) null, (C11179d0) null, new C11147A(m9023c ? c7730i3 : AbstractC5444k.m9023c(c7729h, c7729h) ? c7730i2 : c7730i, new C10100d(c11176c, i9), m18586q), (C11167V) null, (LinkedHashMap) null, 59)));
            C11161O m18402c = AbstractC11155I.m18402c(null, 3);
            C11368e0 m18586q2 = AbstractC11365d.m18586q(0.0f, 400.0f, 1, new C6457l(AbstractC3487a.m6332g(1, 1)));
            C11176c c11176c2 = C11176c.f47542v;
            if (AbstractC5444k.m9023c(c7729h, c7729h2)) {
                c7730i = c7730i3;
            } else if (AbstractC5444k.m9023c(c7729h, c7729h)) {
                c7730i = c7730i2;
            }
            C11161O m18406a = m18402c.m18406a(new C11161O(new C11183f0((C11162P) null, (C11179d0) null, new C11147A(c7730i, new C10100d(c11176c2, 2), m18586q2), (C11167V) null, (LinkedHashMap) null, 59)));
            m10172e(AbstractC11324A0.m18540d(Boolean.valueOf(z8), "AnimatedVisibility", c5155q, ((i10 >> 3) & 14) | 48, 0), C11176c.f47536p, c7735n3, m18405a, m18406a, c6928a, c5155q, 224688);
            c11160n2 = m18405a;
            c11161o2 = m18406a;
            str2 = "AnimatedVisibility";
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C11198u(z8, c7735n2, c11160n2, c11161o2, str2, c6928a, i8);
        }
    }

    /* renamed from: d */
    public static final void m10171d(boolean z8, InterfaceC7738q interfaceC7738q, C11160N c11160n, C11161O c11161o, String str, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        int i10;
        C6928a c6928a2;
        C11161O m18406a;
        InterfaceC7738q interfaceC7738q2;
        C11160N c11160n2;
        String str2;
        c5155q.m8509a0(2088733774);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        int i12 = i9 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(c11160n) ? 256 : 128;
        }
        int i13 = i9 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8520g(c11161o) ? 2048 : 1024;
        }
        int i14 = i10 | 24576;
        if ((196608 & i8) == 0) {
            c6928a2 = c6928a;
            i14 |= c5155q.m8524i(c6928a2) ? 131072 : 65536;
        } else {
            c6928a2 = c6928a;
        }
        if ((74899 & i14) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
            c11160n2 = c11160n;
            m18406a = c11161o;
            str2 = str;
        } else {
            if (i11 != 0) {
                interfaceC7738q = C7735n.f31624m;
            }
            if (i12 != 0) {
                c11160n = AbstractC11155I.m18401b(null, 3).m18405a(AbstractC11155I.m18400a());
            }
            m18406a = i13 != 0 ? AbstractC11155I.m18403d().m18406a(AbstractC11155I.m18402c(null, 3)) : c11161o;
            int i15 = i14;
            int i16 = i15 << 3;
            int i17 = (i16 & 57344) | (i16 & 896) | 48 | (i16 & 7168) | (i15 & 458752);
            interfaceC7738q2 = interfaceC7738q;
            c11160n2 = c11160n;
            m10172e(AbstractC11324A0.m18540d(Boolean.valueOf(z8), "AnimatedVisibility", c5155q, (i14 & 14) | ((i14 >> 9) & 112), 0), C11196s.f47607o, interfaceC7738q2, c11160n2, m18406a, c6928a2, c5155q, i17);
            str2 = "AnimatedVisibility";
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C11197t(z8, interfaceC7738q2, c11160n2, m18406a, str2, c6928a, i8, i9);
        }
    }

    /* renamed from: e */
    public static final void m10172e(C11400u0 c11400u0, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, C11160N c11160n, C11161O c11161o, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        C11160N c11160n2;
        C11161O c11161o2;
        C6928a c6928a2;
        c5155q.m8509a0(429978603);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c11400u0) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            c11160n2 = c11160n;
            i9 |= c5155q.m8520g(c11160n2) ? 2048 : 1024;
        } else {
            c11160n2 = c11160n;
        }
        if ((i8 & 24576) == 0) {
            c11161o2 = c11161o;
            i9 |= c5155q.m8520g(c11161o2) ? 16384 : 8192;
        } else {
            c11161o2 = c11161o;
        }
        if ((i8 & 196608) == 0) {
            c6928a2 = c6928a;
            i9 |= c5155q.m8524i(c6928a2) ? 131072 : 65536;
        } else {
            c6928a2 = c6928a;
        }
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i10 = i9 & 112;
            int i11 = i9 & 14;
            boolean z8 = (i10 == 32) | (i11 == 4);
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C0977p(interfaceC5042c, c11400u0);
                c5155q.m8525i0(m8497O);
            }
            m10168a(c11400u0, interfaceC5042c, AbstractC6100a.m10273b(interfaceC7738q, (InterfaceC5045f) m8497O), c11160n2, c11161o2, C11200w.f47633n, c6928a2, c5155q, 196608 | i11 | i10 | (i9 & 7168) | (57344 & i9) | ((i9 << 6) & 29360128));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C11201x(c11400u0, interfaceC5042c, interfaceC7738q, c11160n, c11161o, c6928a, i8);
        }
    }

    /* renamed from: f */
    public static final EnumC11149C m10173f(C11400u0 c11400u0, InterfaceC5042c interfaceC5042c, Object obj, C5155q c5155q) {
        c5155q.m8504W(-902048200, c11400u0);
        boolean m18631g = c11400u0.m18631g();
        EnumC11149C enumC11149C = EnumC11149C.f47456m;
        EnumC11149C enumC11149C2 = EnumC11149C.f47458o;
        EnumC11149C enumC11149C3 = EnumC11149C.f47457n;
        AbstractC2997b abstractC2997b = c11400u0.f48374a;
        if (m18631g) {
            c5155q.m8506Y(2101296683);
            c5155q.m8536q(false);
            if (((Boolean) interfaceC5042c.mo350c(obj)).booleanValue()) {
                enumC11149C = enumC11149C3;
            } else if (((Boolean) interfaceC5042c.mo350c(abstractC2997b.mo5284c())).booleanValue()) {
                enumC11149C = enumC11149C2;
            }
        } else {
            c5155q.m8506Y(2101530516);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            if (((Boolean) interfaceC5042c.mo350c(abstractC2997b.mo5284c())).booleanValue()) {
                interfaceC5122Z.setValue(Boolean.TRUE);
            }
            if (((Boolean) interfaceC5042c.mo350c(obj)).booleanValue()) {
                enumC11149C = enumC11149C3;
            } else if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                enumC11149C = enumC11149C2;
            }
            c5155q.m8536q(false);
        }
        c5155q.m8536q(false);
        return enumC11149C;
    }
}

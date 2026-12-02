package p150R4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.focus.AbstractC6093a;
import java.util.Iterator;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0222c;
import p008B.C0265x0;
import p008B.C0269z0;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p109M4.C3020P;
import p121O0.C3220h;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4358f3;
import p162T.AbstractC4380k0;
import p162T.AbstractC4425t0;
import p162T.C4370i0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.C10548x;

/* renamed from: R4.p3 */
/* loaded from: classes3.dex */
public abstract class AbstractC3936p3 {

    /* renamed from: a */
    public static final List f14398a = AbstractC1148q.m2345h0("abcdef", "ghijkl", "mnopqr", "stuvwx", "yz0123", "456789");

    /* renamed from: b */
    public static final C1522f f14399b = AbstractC1523g.m3266b(8);

    /* renamed from: c */
    public static final float f14400c = 6;

    /* renamed from: d */
    public static final float f14401d = 44;

    /* renamed from: a */
    public static final void m7116a(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8) {
        InterfaceC5040a interfaceC5040a2;
        int i9;
        InterfaceC7738q interfaceC7738q2;
        c5155q.m8509a0(1278403489);
        if ((i8 & 6) == 0) {
            interfaceC5040a2 = interfaceC5040a;
            i9 = (c5155q.m8524i(interfaceC5040a2) ? 4 : 2) | i8;
        } else {
            interfaceC5040a2 = interfaceC5040a;
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i9 |= c5155q.m8520g(interfaceC7738q2) ? 32 : 16;
        } else {
            interfaceC7738q2 = interfaceC7738q;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C1522f c1522f = f14399b;
            AbstractC4358f3.m7462a(AbstractC6065a.m10179e(AbstractC3692p.m6856a(interfaceC7738q2, m6858c, c1522f, 1.04f, c5155q, ((i9 >> 3) & 14) | 3456, 0), false, null, new C3220h(0), interfaceC5040a2, 3), c1522f, m6858c.m6859a(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p), m6858c.m6864f(((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a), 0.0f, 0.0f, null, AbstractC6929b.m12224b(-544128602, new C3926n3(c6928a, 0), c5155q), c5155q, 12582960, 112);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3921m3(interfaceC5040a, interfaceC7738q, c6928a, i8, 0);
        }
    }

    /* renamed from: b */
    public static final void m7117b(InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC7738q interfaceC7738q, boolean z8, C10257p c10257p, C5155q c5155q, int i8) {
        boolean z9;
        boolean z10;
        AbstractC5444k.m9028h(interfaceC5042c, "onKey");
        AbstractC5444k.m9028h(interfaceC5040a, "onBackspace");
        AbstractC5444k.m9028h(interfaceC5040a2, "onClear");
        c5155q.m8509a0(1007332725);
        if (((i8 | (c5155q.m8520g(interfaceC7738q) ? 2048 : 1024) | (c5155q.m8522h(z8) ? 16384 : 8192)) & 74899) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q mo483j = interfaceC7738q.mo483j(AbstractC6079e.f24408c);
            C0222c c0222c = AbstractC0240l.f806a;
            float f8 = f14400c;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(f8), C7723b.f31611y, c5155q, 6);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(1922941021);
            Iterator it = f14398a.iterator();
            int i10 = 0;
            while (true) {
                boolean hasNext = it.hasNext();
                C5112U c5112u = C5145l.f20694a;
                C0269z0 c0269z0 = C0269z0.f889a;
                C7729h c7729h = C7723b.f31608v;
                if (hasNext) {
                    Object next = it.next();
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    String str = (String) next;
                    InterfaceC7738q m388K = AbstractC0165m.m388K(AbstractC6079e.m10214e(c7735n, 1.0f));
                    Iterator it2 = it;
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), c7729h, c5155q, 6);
                    int i12 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m388K);
                    InterfaceC1392l.f4899d.getClass();
                    int i13 = i10;
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q.m8513c0();
                    float f9 = f8;
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j2);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q, i12, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
                    c5155q.m8506Y(1237212490);
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < str.length()) {
                        char charAt = str.charAt(i14);
                        int i16 = i15 + 1;
                        c5155q.m8506Y(-1633490746);
                        Object m8490H = c5155q.m8490H();
                        if ((m8490H instanceof Character) && charAt == ((Character) m8490H).charValue()) {
                            z9 = false;
                        } else {
                            c5155q.m8527j0(Character.valueOf(charAt));
                            z9 = true;
                        }
                        Object m8497O = c5155q.m8497O();
                        if (z9 || m8497O == c5112u) {
                            z10 = false;
                            m8497O = new C3911k3(interfaceC5042c, charAt, 0);
                            c5155q.m8525i0(m8497O);
                        } else {
                            z10 = false;
                        }
                        InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O;
                        c5155q.m8536q(z10);
                        int i17 = i14;
                        m7116a(interfaceC5040a3, AbstractC6079e.m10212c(c0269z0.mo536a(c7735n, 1.0f, true), 1.0f).mo483j((i13 == 0 && i15 == 0 && c10257p != null) ? AbstractC6093a.m10257b(c7735n, c10257p) : c7735n), AbstractC6929b.m12224b(-866276183, new C3931o3(charAt), c5155q), c5155q, 384);
                        i14 = i17 + 1;
                        i15 = i16;
                    }
                    c5155q.m8536q(false);
                    c5155q.m8536q(true);
                    i10 = i11;
                    it = it2;
                    f8 = f9;
                } else {
                    c5155q.m8536q(false);
                    InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), c7729h, c5155q, 6);
                    int i18 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10214e);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j3);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n3);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i18))) {
                        AbstractC10303E.m16437A(i18, c5155q, i18, c1386i3);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c3);
                    c5155q.m8506Y(5004770);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8497O2 == c5112u) {
                        m8497O2 = new C3974x1(interfaceC5042c, 3);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q mo536a = c0269z0.mo536a(c7735n, 3.0f, true);
                    float f10 = f14401d;
                    m7116a((InterfaceC5040a) m8497O2, AbstractC6079e.m10216g(mo536a, f10), AbstractC6929b.m12224b(1546709936, new C3020P(3, z8), c5155q), c5155q, 384);
                    m7116a(interfaceC5040a, AbstractC6079e.m10216g(c0269z0.mo536a(c7735n, 1.5f, true), f10), AbstractC6929b.m12224b(137703257, new C3020P(4, z8), c5155q), c5155q, 390);
                    m7116a(interfaceC5040a2, AbstractC6079e.m10216g(c0269z0.mo536a(c7735n, 1.5f, true), f10), AbstractC6929b.m12224b(-830257672, new C3020P(5, z8), c5155q), c5155q, 390);
                    c5155q.m8536q(true);
                    c5155q.m8536q(true);
                }
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3916l3(interfaceC5042c, interfaceC5040a, interfaceC5040a2, interfaceC7738q, z8, c10257p, i8);
        }
    }
}

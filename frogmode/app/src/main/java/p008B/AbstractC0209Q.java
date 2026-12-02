package p008B;

import java.util.ArrayList;
import java.util.List;
import p044F0.AbstractC1007U;
import p044F0.C1000M;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p384s.C10828h;
import p407v.AbstractC11375i;

/* renamed from: B.Q */
/* loaded from: classes3.dex */
public abstract class AbstractC0209Q {

    /* renamed from: a */
    public static final C0189E f724a = new C0189E(C7723b.f31608v);

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0050  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m529a(InterfaceC7738q interfaceC7738q, InterfaceC0226e interfaceC0226e, InterfaceC0232h interfaceC0232h, int i8, int i9, C0216Y c0216y, C6928a c6928a, C5155q c5155q, int i10, int i11) {
        InterfaceC7738q interfaceC7738q2;
        int i12;
        InterfaceC0226e interfaceC0226e2;
        int i13;
        InterfaceC0232h interfaceC0232h2;
        int i14;
        InterfaceC7738q interfaceC7738q3;
        InterfaceC0226e interfaceC0226e3;
        InterfaceC0232h interfaceC0232h3;
        Object m8497O;
        Object obj;
        boolean m8520g;
        int i15;
        boolean z8;
        Object c0215x;
        Object m8497O2;
        C6928a c6928a2;
        Object obj2;
        boolean m8520g2;
        Object m8497O3;
        int i16;
        C0216Y c0216y2;
        InterfaceC0226e interfaceC0226e4;
        InterfaceC0232h interfaceC0232h4;
        int i17;
        int i18;
        C5154p0 m8541v;
        c5155q.m8509a0(437853230);
        int i19 = i11 & 1;
        if (i19 != 0) {
            i12 = i10 | 6;
            interfaceC7738q2 = interfaceC7738q;
        } else if ((i10 & 6) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i12 = (c5155q.m8520g(interfaceC7738q2) ? 4 : 2) | i10;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            interfaceC0226e2 = interfaceC0226e;
            i12 |= c5155q.m8520g(interfaceC0226e2) ? 32 : 16;
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                interfaceC0232h2 = interfaceC0232h;
                i12 |= c5155q.m8520g(interfaceC0232h2) ? 256 : 128;
                i14 = i12 | 224256;
                if ((599187 & i14) == 599186 || !c5155q.m8487E()) {
                    interfaceC7738q3 = i19 != 0 ? C7735n.f31624m : interfaceC7738q2;
                    interfaceC0226e3 = i20 != 0 ? AbstractC0240l.f806a : interfaceC0226e2;
                    interfaceC0232h3 = i13 != 0 ? AbstractC0240l.f808c : interfaceC0232h2;
                    C0216Y c0216y3 = C0216Y.f759b;
                    m8497O = c5155q.m8497O();
                    obj = C5145l.f20694a;
                    if (m8497O == obj) {
                        m8497O = new C0211T();
                        c5155q.m8525i0(m8497O);
                    }
                    C0211T c0211t = (C0211T) m8497O;
                    int i21 = i14 >> 3;
                    m8520g = ((((i21 & 14) ^ 6) <= 4 && c5155q.m8520g(interfaceC0226e3)) || (i21 & 6) == 4) | ((((i21 & 112) ^ 48) <= 32 && c5155q.m8520g(interfaceC0232h3)) || (i21 & 48) == 32) | c5155q.m8520g(c0211t);
                    Object m8497O4 = c5155q.m8497O();
                    if (!m8520g || m8497O4 == obj) {
                        i15 = 0;
                        z8 = true;
                        c0215x = new C0215X(interfaceC0226e3, interfaceC0232h3, interfaceC0226e3.mo534a(), f724a, interfaceC0232h3.mo534a(), c0211t);
                        c5155q.m8525i0(c0215x);
                    } else {
                        c0215x = m8497O4;
                        i15 = 0;
                        z8 = true;
                    }
                    C0215X c0215x2 = (C0215X) c0215x;
                    m8497O2 = c5155q.m8497O();
                    if (m8497O2 == obj) {
                        ArrayList arrayList = new ArrayList();
                        c6928a2 = c6928a;
                        arrayList.add(new C6928a(new C0206N(c6928a2, 0, (byte) 0), z8, -139531073));
                        AbstractC11375i.m18602c(2);
                        c5155q.m8525i0(arrayList);
                        obj2 = arrayList;
                    } else {
                        c6928a2 = c6928a;
                        obj2 = m8497O2;
                    }
                    C6928a c6928a3 = new C6928a(new C0236j(2, (List) obj2), z8, -1953651383);
                    m8520g2 = c5155q.m8520g(c0215x2);
                    m8497O3 = c5155q.m8497O();
                    if (!m8520g2 || m8497O3 == obj) {
                        m8497O3 = new C1000M(c0215x2);
                        c5155q.m8525i0(m8497O3);
                    }
                    InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O3;
                    i16 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q3);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, interfaceC0997J);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i16))) {
                        AbstractC10303E.m16437A(i16, c5155q, i16, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    AbstractC0203L.m521v(i15, c5155q, c6928a3, z8);
                    c0216y2 = c0216y3;
                    interfaceC0226e4 = interfaceC0226e3;
                    interfaceC0232h4 = interfaceC0232h3;
                    i17 = Integer.MAX_VALUE;
                    i18 = Integer.MAX_VALUE;
                } else {
                    c5155q.m8500S();
                    i18 = i9;
                    c0216y2 = c0216y;
                    c6928a2 = c6928a;
                    interfaceC7738q3 = interfaceC7738q2;
                    interfaceC0226e4 = interfaceC0226e2;
                    interfaceC0232h4 = interfaceC0232h2;
                    i17 = i8;
                }
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C0205M(interfaceC7738q3, interfaceC0226e4, interfaceC0232h4, i17, i18, c0216y2, c6928a2, i10, i11);
                    return;
                }
                return;
            }
            interfaceC0232h2 = interfaceC0232h;
            i14 = i12 | 224256;
            if ((599187 & i14) == 599186) {
            }
            if (i19 != 0) {
            }
            if (i20 != 0) {
            }
            if (i13 != 0) {
            }
            C0216Y c0216y32 = C0216Y.f759b;
            m8497O = c5155q.m8497O();
            obj = C5145l.f20694a;
            if (m8497O == obj) {
            }
            C0211T c0211t2 = (C0211T) m8497O;
            int i212 = i14 >> 3;
            m8520g = ((((i212 & 14) ^ 6) <= 4 && c5155q.m8520g(interfaceC0226e3)) || (i212 & 6) == 4) | ((((i212 & 112) ^ 48) <= 32 && c5155q.m8520g(interfaceC0232h3)) || (i212 & 48) == 32) | c5155q.m8520g(c0211t2);
            Object m8497O42 = c5155q.m8497O();
            if (m8520g) {
            }
            i15 = 0;
            z8 = true;
            c0215x = new C0215X(interfaceC0226e3, interfaceC0232h3, interfaceC0226e3.mo534a(), f724a, interfaceC0232h3.mo534a(), c0211t2);
            c5155q.m8525i0(c0215x);
            C0215X c0215x22 = (C0215X) c0215x;
            m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj) {
            }
            C6928a c6928a32 = new C6928a(new C0236j(2, (List) obj2), z8, -1953651383);
            m8520g2 = c5155q.m8520g(c0215x22);
            m8497O3 = c5155q.m8497O();
            if (!m8520g2) {
            }
            m8497O3 = new C1000M(c0215x22);
            c5155q.m8525i0(m8497O3);
            InterfaceC0997J interfaceC0997J2 = (InterfaceC0997J) m8497O3;
            i16 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, interfaceC7738q3);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, interfaceC0997J2);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
            C1386i c1386i2 = C1390k.f4896g;
            if (!c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i16, c5155q, i16, c1386i2);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
            AbstractC0203L.m521v(i15, c5155q, c6928a32, z8);
            c0216y2 = c0216y32;
            interfaceC0226e4 = interfaceC0226e3;
            interfaceC0232h4 = interfaceC0232h3;
            i17 = Integer.MAX_VALUE;
            i18 = Integer.MAX_VALUE;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        interfaceC0226e2 = interfaceC0226e;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        interfaceC0232h2 = interfaceC0232h;
        i14 = i12 | 224256;
        if ((599187 & i14) == 599186) {
        }
        if (i19 != 0) {
        }
        if (i20 != 0) {
        }
        if (i13 != 0) {
        }
        C0216Y c0216y322 = C0216Y.f759b;
        m8497O = c5155q.m8497O();
        obj = C5145l.f20694a;
        if (m8497O == obj) {
        }
        C0211T c0211t22 = (C0211T) m8497O;
        int i2122 = i14 >> 3;
        m8520g = ((((i2122 & 14) ^ 6) <= 4 && c5155q.m8520g(interfaceC0226e3)) || (i2122 & 6) == 4) | ((((i2122 & 112) ^ 48) <= 32 && c5155q.m8520g(interfaceC0232h3)) || (i2122 & 48) == 32) | c5155q.m8520g(c0211t22);
        Object m8497O422 = c5155q.m8497O();
        if (m8520g) {
        }
        i15 = 0;
        z8 = true;
        c0215x = new C0215X(interfaceC0226e3, interfaceC0232h3, interfaceC0226e3.mo534a(), f724a, interfaceC0232h3.mo534a(), c0211t22);
        c5155q.m8525i0(c0215x);
        C0215X c0215x222 = (C0215X) c0215x;
        m8497O2 = c5155q.m8497O();
        if (m8497O2 == obj) {
        }
        C6928a c6928a322 = new C6928a(new C0236j(2, (List) obj2), z8, -1953651383);
        m8520g2 = c5155q.m8520g(c0215x222);
        m8497O3 = c5155q.m8497O();
        if (!m8520g2) {
        }
        m8497O3 = new C1000M(c0215x222);
        c5155q.m8525i0(m8497O3);
        InterfaceC0997J interfaceC0997J22 = (InterfaceC0997J) m8497O3;
        i16 = c5155q.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, interfaceC7738q3);
        InterfaceC1392l.f4899d.getClass();
        InterfaceC5040a interfaceC5040a22 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, interfaceC0997J22);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n22);
        C1386i c1386i22 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i16, c5155q, i16, c1386i22);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c22);
        AbstractC0203L.m521v(i15, c5155q, c6928a322, z8);
        c0216y2 = c0216y322;
        interfaceC0226e4 = interfaceC0226e3;
        interfaceC0232h4 = interfaceC0232h3;
        i17 = Integer.MAX_VALUE;
        i18 = Integer.MAX_VALUE;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: b */
    public static final long m530b(List list, InterfaceC5045f interfaceC5045f, InterfaceC5045f interfaceC5045f2, int i8, int i9, int i10, C0211T c0211t) {
        boolean z8;
        List list2 = list;
        if (list2.isEmpty()) {
            return C10828h.m17389a(0, 0);
        }
        int i11 = Integer.MAX_VALUE;
        C0201K c0201k = new C0201K(c0211t, AbstractC3489c.m6449b(0, i8, 0, Integer.MAX_VALUE), i9, i10);
        InterfaceC0996I interfaceC0996I = (InterfaceC0996I) AbstractC1147p.m2302N0(0, list2);
        int intValue = interfaceC0996I != null ? ((Number) interfaceC5045f2.mo360e(interfaceC0996I, 0, Integer.valueOf(i8))).intValue() : 0;
        int intValue2 = interfaceC0996I != null ? ((Number) interfaceC5045f.mo360e(interfaceC0996I, 0, Integer.valueOf(intValue))).intValue() : 0;
        int i12 = 0;
        if (c0201k.m495b(list2.size() > 1, 0, C10828h.m17389a(i8, Integer.MAX_VALUE), interfaceC0996I == null ? null : new C10828h(C10828h.m17389a(intValue2, intValue)), 0, 0, 0, false, false).f695b) {
            C10828h m532a = c0211t.m532a(0, 0, interfaceC0996I != null);
            return C10828h.m17389a(m532a != null ? (int) (m532a.f46051a & 4294967295L) : 0, 0);
        }
        int size = list2.size();
        int i13 = i8;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i15 >= size) {
                break;
            }
            int i19 = i13 - intValue2;
            int i20 = i15 + 1;
            int max = Math.max(i14, intValue);
            InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) AbstractC1147p.m2302N0(i20, list2);
            int intValue3 = interfaceC0996I2 != null ? ((Number) interfaceC5045f2.mo360e(interfaceC0996I2, Integer.valueOf(i20), Integer.valueOf(i8))).intValue() : 0;
            int intValue4 = interfaceC0996I2 != null ? ((Number) interfaceC5045f.mo360e(interfaceC0996I2, Integer.valueOf(i20), Integer.valueOf(intValue3))).intValue() + i9 : 0;
            if (i15 + 2 < list2.size()) {
                i15 = i20;
                z8 = true;
            } else {
                i15 = i20;
                z8 = false;
            }
            int i21 = i15 - i18;
            int i22 = i17;
            int i23 = intValue4;
            C0199J m495b = c0201k.m495b(z8, i21, C10828h.m17389a(i19, i11), interfaceC0996I2 == null ? null : new C10828h(C10828h.m17389a(intValue4, intValue3)), i22, i12, max, false, false);
            if (m495b.f694a) {
                int i24 = max + i10 + i12;
                C0197I m494a = c0201k.m494a(m495b, interfaceC0996I2 != null, i22, i24, i19, i21);
                int i25 = i23 - i9;
                i17 = i22 + 1;
                if (m495b.f695b) {
                    if (m494a != null && !m494a.f691d) {
                        i24 += ((int) (m494a.f690c & 4294967295L)) + i10;
                    }
                    i12 = i24;
                    i16 = i15;
                } else {
                    i13 = i8;
                    i18 = i15;
                    intValue2 = i25;
                    i12 = i24;
                    max = 0;
                }
            } else {
                intValue2 = i23;
                i13 = i19;
                i17 = i22;
            }
            list2 = list;
            intValue = intValue3;
            i16 = i15;
            i14 = max;
            i11 = Integer.MAX_VALUE;
        }
        return C10828h.m17389a(i12 - i10, i16);
    }

    /* renamed from: c */
    public static final void m531c(InterfaceC0996I interfaceC0996I, C0215X c0215x, long j8, InterfaceC5042c interfaceC5042c) {
        if (AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I)) != 0.0f) {
            c0215x.getClass();
            interfaceC0996I.mo2099W(interfaceC0996I.mo2097O(Integer.MAX_VALUE));
            return;
        }
        AbstractC5779a.m9560A(interfaceC0996I);
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
        interfaceC5042c.mo350c(mo2100d);
        c0215x.getClass();
        mo2100d.mo2117a0();
        mo2100d.mo2116Z();
    }
}

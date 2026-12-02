package p044F0;

import p001A0.C0020b;
import p062H0.AbstractC1383g0;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5151o;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10336f;

/* renamed from: F0.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC1022e0 {

    /* renamed from: a */
    public static final C1001N f3668a = new C1001N(6);

    /* renamed from: a */
    public static final long m2123a(float f8, float f9) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
        int i8 = AbstractC1016b0.f3653b;
        return floatToRawIntBits;
    }

    /* renamed from: b */
    public static final void m2124b(C1028h0 c1028h0, InterfaceC7738q interfaceC7738q, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-511989831);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c1028h0) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5044e) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i10 = c5155q.f20740P;
            C5151o m8570Y = AbstractC5157r.m8570Y(c5155q);
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            C1388j c1388j = C1388j.f4887q;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1028h0.f3676c, c5155q, c1028h0);
            AbstractC5157r.m8579d0(c1028h0.f3677d, c5155q, m8570Y);
            AbstractC5157r.m8579d0(c1028h0.f3678e, c5155q, interfaceC5044e);
            InterfaceC1392l.f4899d.getClass();
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            c5155q.m8536q(true);
            if (c5155q.m8487E()) {
                c5155q.m8506Y(-26502501);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-26580342);
                boolean m8524i = c5155q.m8524i(c1028h0);
                Object m8497O = c5155q.m8497O();
                if (m8524i || m8497O == C5145l.f20694a) {
                    m8497O = new C0020b(5, c1028h0);
                    c5155q.m8525i0(m8497O);
                }
                AbstractC5157r.m8591k((InterfaceC5040a) m8497O, c5155q);
                c5155q.m8536q(false);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1020d0(c1028h0, interfaceC7738q, interfaceC5044e, i8, 0);
        }
    }

    /* renamed from: c */
    public static final void m2125c(InterfaceC7738q interfaceC7738q, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8, int i9) {
        int i10;
        c5155q.m8509a0(-1298353104);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(interfaceC5044e) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i11 != 0) {
                interfaceC7738q = C7735n.f31624m;
            }
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = new C1028h0(C1001N.f3631n);
                c5155q.m8525i0(m8497O);
            }
            m2124b((C1028h0) m8497O, interfaceC7738q, interfaceC5044e, c5155q, (i10 << 3) & 1008);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1018c0(interfaceC7738q, interfaceC5044e, i8, i9);
        }
    }

    /* renamed from: d */
    public static final C10334d m2126d(InterfaceC1041r interfaceC1041r) {
        InterfaceC1041r mo2091i = interfaceC1041r.mo2091i();
        return mo2091i != null ? mo2091i.mo2082A(interfaceC1041r, true) : new C10334d(0.0f, 0.0f, (int) (interfaceC1041r.mo2084K() >> 32), (int) (interfaceC1041r.mo2084K() & 4294967295L));
    }

    /* renamed from: e */
    public static final C10334d m2127e(InterfaceC1041r interfaceC1041r) {
        InterfaceC1041r m2128f = m2128f(interfaceC1041r);
        float mo2084K = (int) (m2128f.mo2084K() >> 32);
        float mo2084K2 = (int) (m2128f.mo2084K() & 4294967295L);
        C10334d mo2082A = m2128f(interfaceC1041r).mo2082A(interfaceC1041r, true);
        float f8 = mo2082A.f44135a;
        if (f8 < 0.0f) {
            f8 = 0.0f;
        }
        if (f8 > mo2084K) {
            f8 = mo2084K;
        }
        float f9 = mo2082A.f44136b;
        if (f9 < 0.0f) {
            f9 = 0.0f;
        }
        if (f9 > mo2084K2) {
            f9 = mo2084K2;
        }
        float f10 = mo2082A.f44137c;
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 <= mo2084K) {
            mo2084K = f10;
        }
        float f11 = mo2082A.f44138d;
        float f12 = f11 >= 0.0f ? f11 : 0.0f;
        if (f12 <= mo2084K2) {
            mo2084K2 = f12;
        }
        if (f8 == mo2084K || f9 == mo2084K2) {
            return C10334d.f44134e;
        }
        long mo2090g = m2128f.mo2090g(AbstractC10102f.m16042I(f8, f9));
        long mo2090g2 = m2128f.mo2090g(AbstractC10102f.m16042I(mo2084K, f9));
        long mo2090g3 = m2128f.mo2090g(AbstractC10102f.m16042I(mo2084K, mo2084K2));
        long mo2090g4 = m2128f.mo2090g(AbstractC10102f.m16042I(f8, mo2084K2));
        float m16533f = C10333c.m16533f(mo2090g);
        float m16533f2 = C10333c.m16533f(mo2090g2);
        float m16533f3 = C10333c.m16533f(mo2090g4);
        float m16533f4 = C10333c.m16533f(mo2090g3);
        float min = Math.min(m16533f, Math.min(m16533f2, Math.min(m16533f3, m16533f4)));
        float max = Math.max(m16533f, Math.max(m16533f2, Math.max(m16533f3, m16533f4)));
        float m16534g = C10333c.m16534g(mo2090g);
        float m16534g2 = C10333c.m16534g(mo2090g2);
        float m16534g3 = C10333c.m16534g(mo2090g4);
        float m16534g4 = C10333c.m16534g(mo2090g3);
        return new C10334d(min, Math.min(m16534g, Math.min(m16534g2, Math.min(m16534g3, m16534g4))), max, Math.max(m16534g, Math.max(m16534g2, Math.max(m16534g3, m16534g4))));
    }

    /* renamed from: f */
    public static final InterfaceC1041r m2128f(InterfaceC1041r interfaceC1041r) {
        InterfaceC1041r interfaceC1041r2;
        InterfaceC1041r mo2091i = interfaceC1041r.mo2091i();
        while (true) {
            InterfaceC1041r interfaceC1041r3 = mo2091i;
            interfaceC1041r2 = interfaceC1041r;
            interfaceC1041r = interfaceC1041r3;
            if (interfaceC1041r == null) {
                break;
            }
            mo2091i = interfaceC1041r.mo2091i();
        }
        AbstractC1383g0 abstractC1383g0 = interfaceC1041r2 instanceof AbstractC1383g0 ? (AbstractC1383g0) interfaceC1041r2 : null;
        if (abstractC1383g0 == null) {
            return interfaceC1041r2;
        }
        AbstractC1383g0 abstractC1383g02 = abstractC1383g0.f4876z;
        while (true) {
            AbstractC1383g0 abstractC1383g03 = abstractC1383g02;
            AbstractC1383g0 abstractC1383g04 = abstractC1383g0;
            abstractC1383g0 = abstractC1383g03;
            if (abstractC1383g0 == null) {
                return abstractC1383g04;
            }
            abstractC1383g02 = abstractC1383g0.f4876z;
        }
    }

    /* renamed from: g */
    public static final long m2129g(long j8, long j9) {
        float m16555e = C10336f.m16555e(j8);
        long j10 = AbstractC1016b0.f3652a;
        if (j9 == j10) {
            AbstractC5779a.m9577U("ScaleFactor is unspecified");
            throw null;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32)) * m16555e;
        float m16552b = C10336f.m16552b(j8);
        if (j9 != j10) {
            return AbstractC10102f.m16043J(intBitsToFloat, Float.intBitsToFloat((int) (j9 & 4294967295L)) * m16552b);
        }
        AbstractC5779a.m9577U("ScaleFactor is unspecified");
        throw null;
    }
}

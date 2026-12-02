package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.p231ui.layout.AbstractC6100a;
import p004A3.C0109A;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p008B.C0248p;
import p044F0.C1043t;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p078J.C1866k0;
import p129P.AbstractC3488b;
import p179V.AbstractC4837r;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p368q0.AbstractC10659c;
import p399u.C11196s;
import p407v.AbstractC11323A;
import p407v.AbstractC11324A0;
import p407v.AbstractC11330D0;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11328C0;
import p407v.C11400u0;
import p407v.InterfaceC11390p0;

/* renamed from: T.o3 */
/* loaded from: classes3.dex */
public abstract class AbstractC4403o3 {

    /* renamed from: a */
    public static final float f16974a;

    /* renamed from: b */
    public static final float f16975b;

    /* renamed from: c */
    public static final float f16976c;

    /* renamed from: d */
    public static final float f16977d;

    /* renamed from: e */
    public static final long f16978e;

    static {
        float f8 = AbstractC4837r.f19385a;
        f16974a = AbstractC4837r.f19386b;
        f16975b = 16;
        f16976c = 14;
        f16977d = 6;
        f16978e = AbstractC3488b.m6368I(20);
    }

    /* renamed from: a */
    public static final void m7498a(int i8, long j8, long j9, InterfaceC5040a interfaceC5040a, C5155q c5155q, C6928a c6928a, C7735n c7735n, boolean z8, boolean z9) {
        int i9;
        c5155q.m8509a0(-202735880);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(c7735n) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8522h(z9) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8518f(j8) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8518f(j9) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i9 |= c5155q.m8520g(null) ? 1048576 : 524288;
        }
        if ((12582912 & i8) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 8388608 : 4194304;
        }
        if ((4793491 & i9) == 4793490 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8502U();
            if ((i8 & 1) != 0 && !c5155q.m8485C()) {
                c5155q.m8500S();
            }
            c5155q.m8537r();
            int i10 = i9 >> 12;
            m7500c(j8, j9, z8, AbstractC6929b.m12224b(-551896140, new C4383k3(c7735n, z8, AbstractC4367h2.m7481a(true, 0.0f, j8, c5155q, ((i9 >> 6) & 896) | 6, 2), z9, interfaceC5040a, c6928a), c5155q), c5155q, (i10 & 112) | (i10 & 14) | 3072 | ((i9 << 6) & 896));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4388l3(i8, j8, j9, interfaceC5040a, c6928a, c7735n, z8, z9);
        }
    }

    /* renamed from: b */
    public static final void m7499b(int i8, long j8, long j9, InterfaceC5040a interfaceC5040a, C5155q c5155q, C6928a c6928a, C7735n c7735n, boolean z8, boolean z9) {
        int i9;
        C7735n c7735n2;
        long j10;
        boolean z10;
        long j11;
        c5155q.m8509a0(-350627181);
        int i10 = i8 | (c5155q.m8522h(z8) ? 4 : 2) | (c5155q.m8524i(interfaceC5040a) ? 32 : 16) | 724352 | (c5155q.m8518f(j9) ? 8388608 : 4194304) | 100663296;
        if ((38347923 & i10) == 38347922 && c5155q.m8487E()) {
            c5155q.m8500S();
            j11 = j8;
            c7735n2 = c7735n;
            z10 = z9;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                i9 = i10 & (-3670017);
                c7735n2 = C7735n.f31624m;
                j10 = ((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a;
                z10 = true;
            } else {
                c5155q.m8500S();
                i9 = i10 & (-3670017);
                j10 = j8;
                c7735n2 = c7735n;
                z10 = z9;
            }
            c5155q.m8537r();
            c5155q.m8506Y(79583089);
            C6928a m12224b = c6928a == null ? null : AbstractC6929b.m12224b(708874428, new C4334b(c6928a, 1), c5155q);
            c5155q.m8536q(false);
            m7498a(((i9 >> 6) & 458752) | (i9 & 14) | 12582912 | (i9 & 112) | 3456 | 1572864, j10, j9, interfaceC5040a, c5155q, AbstractC6929b.m12224b(1540996038, new C1043t(4, m12224b), c5155q), c7735n2, z8, z10);
            j11 = j10;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4378j3(i8, j11, j9, interfaceC5040a, c6928a, c7735n2, z8, z10);
        }
    }

    /* renamed from: c */
    public static final void m7500c(long j8, long j9, boolean z8, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        boolean z9;
        boolean z10;
        C11326B0 m18587r;
        c5155q.m8509a0(735731848);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8518f(j8) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8518f(j9) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            z9 = z8;
            i9 |= c5155q.m8522h(z9) ? 256 : 128;
        } else {
            z9 = z8;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 2048 : 1024;
        }
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i10 = i9 >> 6;
            C11400u0 m18540d = AbstractC11324A0.m18540d(Boolean.valueOf(z9), null, c5155q, i10 & 14, 2);
            C5136g0 c5136g0 = m18540d.f48377d;
            boolean booleanValue = ((Boolean) c5136g0.getValue()).booleanValue();
            c5155q.m8506Y(-1997025499);
            long j10 = booleanValue ? j8 : j9;
            c5155q.m8536q(false);
            AbstractC10659c m17065g = C10548x.m17065g(j10);
            boolean m8520g = c5155q.m8520g(m17065g);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                C11196s c11196s = C11196s.f47608p;
                C0109A c0109a = new C0109A(29, m17065g);
                C11328C0 c11328c0 = AbstractC11330D0.f48070a;
                C11328C0 c11328c02 = new C11328C0(c11196s, c0109a);
                c5155q.m8525i0(c11328c02);
                m8497O = c11328c02;
            }
            C11328C0 c11328c03 = (C11328C0) m8497O;
            boolean booleanValue2 = ((Boolean) m18540d.f48374a.mo5284c()).booleanValue();
            c5155q.m8506Y(-1997025499);
            long j11 = booleanValue2 ? j8 : j9;
            c5155q.m8536q(false);
            C10548x c10548x = new C10548x(j11);
            boolean booleanValue3 = ((Boolean) c5136g0.getValue()).booleanValue();
            c5155q.m8506Y(-1997025499);
            long j12 = booleanValue3 ? j8 : j9;
            c5155q.m8536q(false);
            C10548x c10548x2 = new C10548x(j12);
            InterfaceC11390p0 m18630f = m18540d.m18630f();
            c5155q.m8506Y(-899623535);
            if (m18630f.mo18413b(Boolean.FALSE, Boolean.TRUE)) {
                m18587r = new C11326B0(150, 100, AbstractC11323A.f48061d);
                z10 = false;
            } else {
                z10 = false;
                m18587r = AbstractC11365d.m18587r(100, 0, AbstractC11323A.f48061d, 2);
            }
            c5155q.m8536q(z10);
            AbstractC5157r.m8572a(AbstractC0203L.m505f(((C10548x) AbstractC11324A0.m18538b(m18540d, c10548x, c10548x2, m18587r, c11328c03, c5155q, 0).f48342v.getValue()).f44723a, AbstractC4425t0.f17068a), c6928a, c5155q, (i10 & 112) | 8);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4398n3(j8, j9, z9, c6928a, i8);
        }
    }

    /* renamed from: d */
    public static final void m7501d(C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(514131524);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c6928a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(null) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i10 = i9 & 14;
            boolean z8 = ((i9 & 112) == 32) | (i10 == 4);
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C1866k0(2, c6928a);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O;
            C7735n c7735n = C7735n.f31624m;
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, interfaceC0997J);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            c5155q.m8506Y(871566271);
            C7730i c7730i = C7723b.f31599m;
            if (c6928a != null) {
                InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6100a.m10274c(c7735n, "text"), f16975b, 0.0f, 2);
                InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                int i12 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10199j);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                AbstractC0203L.m521v(i10, c5155q, c6928a, true);
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(871570579);
            c5155q.m8536q(false);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0248p(c6928a, i8, 2);
        }
    }
}

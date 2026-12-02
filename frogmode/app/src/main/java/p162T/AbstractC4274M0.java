package p162T;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import p004A3.C0150x;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0253r0;
import p008B.C0265x0;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1555K0;
import p078J.C1806G;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.InterfaceC10521b0;
import p407v.AbstractC11323A;
import p407v.AbstractC11324A0;
import p407v.AbstractC11330D0;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11328C0;
import p407v.C11347N;
import p407v.C11394r0;
import p407v.C11400u0;
import p407v.InterfaceC11390p0;
import p415w.C11633D0;

/* renamed from: T.M0 */
/* loaded from: classes3.dex */
public abstract class AbstractC4274M0 {

    /* renamed from: a */
    public static final float f16164a;

    /* renamed from: b */
    public static final float f16165b;

    /* renamed from: c */
    public static final float f16166c = 12;

    /* renamed from: d */
    public static final float f16167d = 8;

    /* renamed from: e */
    public static final float f16168e = 112;

    /* renamed from: f */
    public static final float f16169f = 280;

    static {
        float f8 = 48;
        f16164a = f8;
        f16165b = f8;
    }

    /* renamed from: a */
    public static final void m7416a(InterfaceC7738q interfaceC7738q, C11347N c11347n, InterfaceC5122Z interfaceC5122Z, C11633D0 c11633d0, InterfaceC10521b0 interfaceC10521b0, long j8, float f8, float f9, C6928a c6928a, C5155q c5155q, int i8) {
        Float f10;
        C11326B0 m18587r;
        boolean z8;
        C11326B0 m18587r2;
        c5155q.m8509a0(-151448888);
        int i9 = i8 | (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | (c5155q.m8520g(c11347n) ? 32 : 16) | (c5155q.m8520g(c11633d0) ? 2048 : 1024) | (c5155q.m8520g(interfaceC10521b0) ? 16384 : 8192) | (c5155q.m8518f(j8) ? 131072 : 65536) | (c5155q.m8514d(f8) ? 1048576 : 524288) | (c5155q.m8514d(f9) ? 8388608 : 4194304) | (c5155q.m8520g(null) ? 67108864 : 33554432) | (c5155q.m8524i(c6928a) ? 536870912 : 268435456);
        if ((i9 & 306783379) == 306783378 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C11400u0 m18539c = AbstractC11324A0.m18539c(c11347n, "DropDownMenu", c5155q, (((i9 >> 3) & 14) | 48) & 126);
            C11328C0 c11328c0 = AbstractC11330D0.f48070a;
            boolean booleanValue = ((Boolean) m18539c.f48374a.mo5284c()).booleanValue();
            c5155q.m8506Y(2139028452);
            float f11 = booleanValue ? 1.0f : 0.8f;
            c5155q.m8536q(false);
            Float valueOf = Float.valueOf(f11);
            C5136g0 c5136g0 = m18539c.f48377d;
            boolean booleanValue2 = ((Boolean) c5136g0.getValue()).booleanValue();
            c5155q.m8506Y(2139028452);
            float f12 = booleanValue2 ? 1.0f : 0.8f;
            c5155q.m8536q(false);
            Float valueOf2 = Float.valueOf(f12);
            InterfaceC11390p0 m18630f = m18539c.m18630f();
            c5155q.m8506Y(1033023423);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            if (m18630f.mo18413b(bool, bool2)) {
                f10 = valueOf2;
                m18587r = AbstractC11365d.m18587r(120, 0, AbstractC11323A.f48059b, 2);
            } else {
                f10 = valueOf2;
                m18587r = AbstractC11365d.m18587r(1, 74, null, 4);
            }
            c5155q.m8536q(false);
            C11394r0 m18538b = AbstractC11324A0.m18538b(m18539c, valueOf, f10, m18587r, c11328c0, c5155q, 0);
            boolean booleanValue3 = ((Boolean) m18539c.f48374a.mo5284c()).booleanValue();
            c5155q.m8506Y(-249413128);
            float f13 = booleanValue3 ? 1.0f : 0.0f;
            c5155q.m8536q(false);
            Float valueOf3 = Float.valueOf(f13);
            boolean booleanValue4 = ((Boolean) c5136g0.getValue()).booleanValue();
            c5155q.m8506Y(-249413128);
            float f14 = booleanValue4 ? 1.0f : 0.0f;
            c5155q.m8536q(false);
            Float valueOf4 = Float.valueOf(f14);
            InterfaceC11390p0 m18630f2 = m18539c.m18630f();
            c5155q.m8506Y(-1355418157);
            if (m18630f2.mo18413b(bool, bool2)) {
                z8 = false;
                m18587r2 = AbstractC11365d.m18587r(30, 0, null, 6);
            } else {
                z8 = false;
                m18587r2 = AbstractC11365d.m18587r(75, 0, null, 6);
            }
            C11326B0 c11326b0 = m18587r2;
            c5155q.m8536q(z8);
            C11394r0 m18538b2 = AbstractC11324A0.m18538b(m18539c, valueOf3, valueOf4, c11326b0, c11328c0, c5155q, 0);
            boolean booleanValue5 = ((Boolean) c5155q.m8530l(AbstractC1555K0.f5456a)).booleanValue();
            C7735n c7735n = C7735n.f31624m;
            boolean m8522h = c5155q.m8522h(booleanValue5) | c5155q.m8520g(m18538b);
            if ((i9 & 112) == 32) {
                z8 = true;
            }
            boolean m8520g = m8522h | z8 | c5155q.m8520g(m18538b2);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                Object c1806g = new C1806G(booleanValue5, c11347n, interfaceC5122Z, m18538b, m18538b2);
                c5155q.m8525i0(c1806g);
                m8497O = c1806g;
            }
            int i10 = i9 >> 9;
            int i11 = i9 >> 6;
            AbstractC4358f3.m7462a(AbstractC6096a.m10266a(c7735n, (InterfaceC5042c) m8497O), interfaceC10521b0, j8, 0L, f8, f9, null, AbstractC6929b.m12224b(1573559053, new C0150x(interfaceC7738q, c11633d0, c6928a, 4), c5155q), c5155q, (i10 & 896) | (i10 & 112) | 12582912 | (57344 & i11) | (458752 & i11) | (i11 & 3670016), 8);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4374j(interfaceC7738q, c11347n, interfaceC5122Z, c11633d0, interfaceC10521b0, j8, f8, f9, c6928a, i8);
        }
    }

    /* renamed from: b */
    public static final void m7417b(C6928a c6928a, InterfaceC5040a interfaceC5040a, C7735n c7735n, C6928a c6928a2, C6928a c6928a3, boolean z8, C4264K0 c4264k0, C0253r0 c0253r0, C5155q c5155q, int i8) {
        int i9;
        C5155q c5155q2;
        c5155q.m8509a0(-1564716777);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c6928a) ? 4 : 2) | i8;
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
            i9 |= c5155q.m8524i(c6928a2) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8524i(c6928a3) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8522h(z8) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i9 |= c5155q.m8520g(c4264k0) ? 1048576 : 524288;
        }
        if ((12582912 & i8) == 0) {
            i9 |= c5155q.m8520g(c0253r0) ? 8388608 : 4194304;
        }
        if ((100663296 & i8) == 0) {
            i9 |= c5155q.m8520g(null) ? 67108864 : 33554432;
        }
        if ((i9 & 38347923) == 38347922 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            InterfaceC7738q m10196g = AbstractC6075a.m10196g(AbstractC6079e.m10224o(AbstractC6079e.m10214e(AbstractC6065a.m10178d(c7735n, null, AbstractC4367h2.m7481a(true, 0.0f, 0L, c5155q, 6, 6), z8, null, null, interfaceC5040a, 24), 1.0f), f16168e, f16169f, 8), c0253r0);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10196g);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q2 = c5155q;
            AbstractC4237E3.m7394a(((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m, AbstractC6929b.m12224b(1065051884, new C4269L0(c6928a2, c4264k0, z8, c6928a3, c6928a), c5155q2), c5155q2, 48);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4268L(c6928a, interfaceC5040a, c7735n, c6928a2, c6928a3, z8, c4264k0, c0253r0, i8);
        }
    }
}

package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import p000A.C0001b;
import p000A.C0005f;
import p000A.C0009j;
import p000A.C0013n;
import p000A.C0015p;
import p000A.InterfaceC0011l;
import p008B.AbstractC0203L;
import p008B.C0253r0;
import p050F6.AbstractC1147p;
import p121O0.AbstractC3225m;
import p137Q0.C3617M;
import p179V.AbstractC4820a;
import p179V.AbstractC4830k;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5173z;
import p188W.InterfaceC5122Z;
import p244c1.C6450e;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p277g0.C7365r;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p407v.AbstractC11330D0;
import p407v.C11363c;
import p407v.C11383m;
import p415w.C11700w;

/* renamed from: T.h0 */
/* loaded from: classes3.dex */
public abstract class AbstractC4365h0 {

    /* renamed from: a */
    public static final float f16721a;

    /* renamed from: b */
    public static final C0253r0 f16722b;

    /* renamed from: c */
    public static final C0253r0 f16723c;

    static {
        float f8 = 8;
        f16721a = f8;
        f16722b = AbstractC6075a.m10190a(2, f8);
        f16723c = AbstractC6075a.m10190a(2, f8);
        AbstractC6075a.m10190a(2, f8);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0053  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7476a(InterfaceC5040a interfaceC5040a, C6928a c6928a, InterfaceC7738q interfaceC7738q, boolean z8, C6928a c6928a2, C6928a c6928a3, InterfaceC10521b0 interfaceC10521b0, C4290Q c4290q, C4309V c4309v, C11700w c11700w, C5155q c5155q, int i8, int i9) {
        C6928a c6928a4;
        int i10;
        int i11;
        C6928a c6928a5;
        InterfaceC10521b0 interfaceC10521b02;
        C11700w c11700w2;
        C4309V c4309v2;
        boolean z9;
        boolean z10;
        C6928a c6928a6;
        InterfaceC10521b0 interfaceC10521b03;
        C4309V c4309v3;
        C11700w c11700w3;
        C5154p0 m8541v;
        c5155q.m8509a0(313450168);
        int i12 = i8 | (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | (c5155q.m8520g(interfaceC7738q) ? 256 : 128);
        int i13 = i12 | 3072;
        int i14 = i9 & 32;
        if (i14 != 0) {
            i13 = 199680 | i12;
        } else if ((i8 & 196608) == 0) {
            c6928a4 = c6928a3;
            i13 |= c5155q.m8524i(c6928a4) ? 131072 : 65536;
            i10 = i13 | 524288 | (!c5155q.m8520g(c4290q) ? 8388608 : 4194304) | 301989888;
            if ((306783379 & i10) == 306783378 || !c5155q.m8487E()) {
                c5155q.m8502U();
                if ((i8 & 1) != 0 || c5155q.m8485C()) {
                    if (i14 != 0) {
                        c6928a4 = null;
                    }
                    float f8 = AbstractC4439w.f17146a;
                    float f9 = AbstractC4820a.f19177a;
                    InterfaceC10521b0 m7516a = AbstractC4447x2.m7516a(11, c5155q);
                    float f10 = AbstractC4820a.f19179c;
                    C4309V c4309v4 = new C4309V(f10, f10, f10, f10, AbstractC4820a.f19178b, f10);
                    long m7493d = AbstractC4380k0.m7493d(AbstractC4820a.f19184h, c5155q);
                    C10548x.m17061c(AbstractC4820a.f19180d, AbstractC4380k0.m7493d(AbstractC4820a.f19183g, c5155q));
                    C11700w m16105H = AbstractC10108l.m16105H(AbstractC4820a.f19181e, m7493d);
                    i11 = i10 & (-2117599233);
                    c6928a5 = c6928a4;
                    interfaceC10521b02 = m7516a;
                    c11700w2 = m16105H;
                    c4309v2 = c4309v4;
                    z9 = true;
                } else {
                    c5155q.m8500S();
                    interfaceC10521b02 = interfaceC10521b0;
                    c4309v2 = c4309v;
                    c11700w2 = c11700w;
                    i11 = i10 & (-2117599233);
                    c6928a5 = c6928a4;
                    z9 = z8;
                }
                c5155q.m8537r();
                C3617M m7418a = AbstractC4277M3.m7418a(AbstractC4820a.f19186j, c5155q);
                int i15 = ((i11 >> 6) & 14) | ((i11 << 3) & 112);
                int i16 = i11 << 6;
                C6928a c6928a7 = c6928a5;
                m7477b(interfaceC7738q, interfaceC5040a, z9, c6928a, m7418a, !z9 ? c4290q.f16253b : c4290q.f16257f, c6928a2, c6928a7, interfaceC10521b02, c4290q, c4309v2, c11700w2, AbstractC4439w.f17146a, f16722b, c5155q, i15 | 1576320 | (29360128 & i16) | (i16 & 1879048192), 28032);
                z10 = z9;
                c6928a6 = c6928a7;
                interfaceC10521b03 = interfaceC10521b02;
                c4309v3 = c4309v2;
                c11700w3 = c11700w2;
            } else {
                c5155q.m8500S();
                z10 = z8;
                interfaceC10521b03 = interfaceC10521b0;
                c4309v3 = c4309v;
                c11700w3 = c11700w;
                c6928a6 = c6928a4;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C4313W(interfaceC5040a, c6928a, interfaceC7738q, z10, c6928a2, c6928a6, interfaceC10521b03, c4290q, c4309v3, c11700w3, i8, i9);
                return;
            }
            return;
        }
        c6928a4 = c6928a3;
        i10 = i13 | 524288 | (!c5155q.m8520g(c4290q) ? 8388608 : 4194304) | 301989888;
        if ((306783379 & i10) == 306783378) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        if (i14 != 0) {
        }
        float f82 = AbstractC4439w.f17146a;
        float f92 = AbstractC4820a.f19177a;
        InterfaceC10521b0 m7516a2 = AbstractC4447x2.m7516a(11, c5155q);
        float f102 = AbstractC4820a.f19179c;
        C4309V c4309v42 = new C4309V(f102, f102, f102, f102, AbstractC4820a.f19178b, f102);
        long m7493d2 = AbstractC4380k0.m7493d(AbstractC4820a.f19184h, c5155q);
        C10548x.m17061c(AbstractC4820a.f19180d, AbstractC4380k0.m7493d(AbstractC4820a.f19183g, c5155q));
        C11700w m16105H2 = AbstractC10108l.m16105H(AbstractC4820a.f19181e, m7493d2);
        i11 = i10 & (-2117599233);
        c6928a5 = c6928a4;
        interfaceC10521b02 = m7516a2;
        c11700w2 = m16105H2;
        c4309v2 = c4309v42;
        z9 = true;
        c5155q.m8537r();
        C3617M m7418a2 = AbstractC4277M3.m7418a(AbstractC4820a.f19186j, c5155q);
        int i152 = ((i11 >> 6) & 14) | ((i11 << 3) & 112);
        int i162 = i11 << 6;
        C6928a c6928a72 = c6928a5;
        m7477b(interfaceC7738q, interfaceC5040a, z9, c6928a, m7418a2, !z9 ? c4290q.f16253b : c4290q.f16257f, c6928a2, c6928a72, interfaceC10521b02, c4290q, c4309v2, c11700w2, AbstractC4439w.f17146a, f16722b, c5155q, i152 | 1576320 | (29360128 & i162) | (i162 & 1879048192), 28032);
        z10 = z9;
        c6928a6 = c6928a72;
        interfaceC10521b03 = interfaceC10521b02;
        c4309v3 = c4309v2;
        c11700w3 = c11700w2;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* renamed from: b */
    public static final void m7477b(InterfaceC7738q interfaceC7738q, InterfaceC5040a interfaceC5040a, boolean z8, C6928a c6928a, C3617M c3617m, long j8, C6928a c6928a2, C6928a c6928a3, InterfaceC10521b0 interfaceC10521b0, C4290Q c4290q, C4309V c4309v, C11700w c11700w, float f8, C0253r0 c0253r0, C5155q c5155q, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        C0013n c0013n;
        InterfaceC5122Z interfaceC5122Z;
        C11363c c11363c;
        int i13;
        boolean z9;
        C11383m c11383m;
        ?? r9;
        c5155q.m8509a0(1400504719);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8522h(z8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8520g(c3617m) ? 16384 : 8192;
        }
        if ((i8 & 196608) == 0) {
            i10 |= c5155q.m8518f(j8) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i10 |= c5155q.m8524i(c6928a2) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i10 |= c5155q.m8524i(c6928a3) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i10 |= c5155q.m8520g(interfaceC10521b0) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i10 |= c5155q.m8520g(c4290q) ? 536870912 : 268435456;
        }
        if ((i9 & 6) == 0) {
            i11 = i9 | (c5155q.m8520g(c4309v) ? 4 : 2);
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8520g(c11700w) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q.m8514d(f8) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i11 |= c5155q.m8520g(c0253r0) ? 2048 : 1024;
        }
        int i14 = i10;
        if ((i9 & 24576) == 0) {
            i11 |= c5155q.m8520g(null) ? 16384 : 8192;
        }
        int i15 = i11;
        if ((i14 & 306783379) == 306783378 && (i15 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1985614987);
            Object obj = C5145l.f20694a;
            Object m8497O = c5155q.m8497O();
            if (m8497O == obj) {
                m8497O = AbstractC10303E.m16463q(c5155q);
            }
            C0013n c0013n2 = (C0013n) m8497O;
            c5155q.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(interfaceC7738q, false, C4317X.f16400o);
            long j9 = z8 ? c4290q.f16252a : c4290q.f16256e;
            c5155q.m8506Y(1985624506);
            if (c4309v == null) {
                c0013n = c0013n2;
                i13 = i14;
                c11383m = null;
                r9 = 0;
            } else {
                int i16 = ((i14 >> 6) & 14) | ((i15 << 6) & 896);
                Object m8497O2 = c5155q.m8497O();
                if (m8497O2 == obj) {
                    m8497O2 = new C7365r();
                    c5155q.m8525i0(m8497O2);
                }
                C7365r c7365r = (C7365r) m8497O2;
                Object m8497O3 = c5155q.m8497O();
                if (m8497O3 == obj) {
                    m8497O3 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                    c5155q.m8525i0(m8497O3);
                }
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
                boolean m8520g = c5155q.m8520g(c0013n2);
                Object m8497O4 = c5155q.m8497O();
                if (m8520g || m8497O4 == obj) {
                    i12 = i16;
                    m8497O4 = new C4301T(c0013n2, c7365r, null);
                    c5155q.m8525i0(m8497O4);
                } else {
                    i12 = i16;
                }
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q, c0013n2);
                InterfaceC0011l interfaceC0011l = (InterfaceC0011l) AbstractC1147p.m2308T0(c7365r);
                float f9 = !z8 ? c4309v.f16340f : interfaceC0011l instanceof C0015p ? c4309v.f16336b : interfaceC0011l instanceof C0009j ? c4309v.f16338d : interfaceC0011l instanceof C0005f ? c4309v.f16337c : interfaceC0011l instanceof C0001b ? c4309v.f16339e : c4309v.f16335a;
                Object m8497O5 = c5155q.m8497O();
                if (m8497O5 == obj) {
                    c0013n = c0013n2;
                    interfaceC5122Z = interfaceC5122Z2;
                    m8497O5 = new C11363c(new C6450e(f9), AbstractC11330D0.f48072c, null, 12);
                    c5155q.m8525i0(m8497O5);
                } else {
                    c0013n = c0013n2;
                    interfaceC5122Z = interfaceC5122Z2;
                }
                C11363c c11363c2 = (C11363c) m8497O5;
                C6450e c6450e = new C6450e(f9);
                boolean m8524i = c5155q.m8524i(c11363c2) | c5155q.m8514d(f9) | ((((i12 & 14) ^ 6) > 4 && c5155q.m8522h(z8)) || (i12 & 6) == 4) | c5155q.m8524i(interfaceC0011l);
                Object m8497O6 = c5155q.m8497O();
                if (m8524i || m8497O6 == obj) {
                    c11363c = c11363c2;
                    float f10 = f9;
                    i13 = i14;
                    z9 = false;
                    C4305U c4305u = new C4305U(c11363c, f10, z8, interfaceC0011l, interfaceC5122Z, null);
                    c5155q.m8525i0(c4305u);
                    m8497O6 = c4305u;
                } else {
                    c11363c = c11363c2;
                    i13 = i14;
                    z9 = false;
                }
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O6, c5155q, c6450e);
                c11383m = c11363c.f48220c;
                r9 = z9;
            }
            c5155q.m8536q(r9);
            AbstractC4358f3.m7463b(interfaceC5040a, m5612a, z8, interfaceC10521b0, j9, 0L, c11383m != null ? ((C6450e) c11383m.f48299n.getValue()).f25985m : (float) r9, c11700w, c0013n, AbstractC6929b.m12224b(-1985962652, new C4321Y(c6928a, c3617m, j8, c6928a2, c6928a3, c4290q, z8, f8, c0253r0), c5155q), c5155q, ((i13 >> 15) & 7168) | ((i13 >> 3) & 14) | (i13 & 896) | ((i15 << 21) & 234881024), 96);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4325Z(interfaceC7738q, interfaceC5040a, z8, c6928a, c3617m, j8, c6928a2, c6928a3, interfaceC10521b0, c4290q, c4309v, c11700w, f8, c0253r0, i8, i9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00dc  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7478c(boolean z8, InterfaceC5040a interfaceC5040a, C6928a c6928a, InterfaceC7738q interfaceC7738q, boolean z9, C6928a c6928a2, C6928a c6928a3, InterfaceC10521b0 interfaceC10521b0, C4417r2 c4417r2, C4432u2 c4432u2, C11700w c11700w, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        C6928a c6928a4;
        int i11;
        C6928a c6928a5;
        InterfaceC10521b0 interfaceC10521b02;
        C11700w c11700w2;
        int i12;
        int i13;
        int i14;
        InterfaceC10521b0 interfaceC10521b03;
        C6928a c6928a6;
        InterfaceC10521b0 interfaceC10521b04;
        C6928a c6928a7;
        int i15;
        boolean z10;
        C11700w c11700w3;
        C4432u2 c4432u22;
        boolean z11;
        C5154p0 m8541v;
        int i16;
        c5155q.m8509a0(-1711985619);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 |= c5155q.m8520g(interfaceC7738q2) ? 2048 : 1024;
        } else {
            interfaceC7738q2 = interfaceC7738q;
        }
        int i17 = i10 | 24576;
        int i18 = 32 & i9;
        if (i18 != 0) {
            i17 = 221184 | i10;
        } else if ((i8 & 196608) == 0) {
            c6928a4 = c6928a2;
            i17 |= c5155q.m8524i(c6928a4) ? 131072 : 65536;
            i11 = i9 & 64;
            if (i11 == 0) {
                i17 |= 1572864;
                c6928a5 = c6928a3;
            } else {
                c6928a5 = c6928a3;
                if ((i8 & 1572864) == 0) {
                    i17 |= c5155q.m8524i(c6928a5) ? 1048576 : 524288;
                }
            }
            if ((i8 & 12582912) != 0) {
                if ((i9 & 128) == 0) {
                    interfaceC10521b02 = interfaceC10521b0;
                    if (c5155q.m8520g(interfaceC10521b02)) {
                        i16 = 8388608;
                        i17 |= i16;
                    }
                } else {
                    interfaceC10521b02 = interfaceC10521b0;
                }
                i16 = 4194304;
                i17 |= i16;
            } else {
                interfaceC10521b02 = interfaceC10521b0;
            }
            if ((i8 & 100663296) == 0) {
                i17 |= c5155q.m8520g(c4417r2) ? 67108864 : 33554432;
            }
            if ((i8 & 805306368) == 0) {
                i17 |= 268435456;
            }
            if ((i9 & 1024) != 0) {
                c11700w2 = c11700w;
                if (c5155q.m8520g(c11700w2)) {
                    i12 = 4;
                    i13 = i12 | 48;
                    if ((i17 & 306783379) != 306783378 && (i13 & 19) == 18 && c5155q.m8487E()) {
                        c5155q.m8500S();
                        z11 = z9;
                        c6928a7 = c6928a5;
                        interfaceC10521b04 = interfaceC10521b02;
                        c6928a6 = c6928a4;
                        c11700w3 = c11700w2;
                        c4432u22 = c4432u2;
                    } else {
                        c5155q.m8502U();
                        if ((i8 & 1) != 0 || c5155q.m8485C()) {
                            if (i18 != 0) {
                                c6928a4 = null;
                            }
                            C6928a c6928a8 = i11 != 0 ? null : c6928a5;
                            if ((128 & i9) != 0) {
                                float f8 = AbstractC4219B0.f15810a;
                                float f9 = AbstractC4830k.f19289a;
                                int i19 = i17 & (-29360129);
                                interfaceC10521b03 = AbstractC4447x2.m7516a(11, c5155q);
                                i14 = i19;
                            } else {
                                i14 = i17;
                                interfaceC10521b03 = interfaceC10521b02;
                            }
                            float f10 = AbstractC4219B0.f15810a;
                            float f11 = AbstractC4830k.f19291c;
                            C4432u2 c4432u23 = new C4432u2(f11, AbstractC4830k.f19297i, AbstractC4830k.f19294f, AbstractC4830k.f19295g, AbstractC4830k.f19290b, f11);
                            int i20 = i14 & (-1879048193);
                            if ((i9 & 1024) != 0) {
                                c11700w2 = AbstractC4219B0.m7372a(z8, 0L, 0L, c5155q, 252);
                                i13 = 48;
                            }
                            c6928a6 = c6928a4;
                            interfaceC10521b04 = interfaceC10521b03;
                            c6928a7 = c6928a8;
                            i15 = i20;
                            z10 = true;
                            c11700w3 = c11700w2;
                            c4432u22 = c4432u23;
                        } else {
                            c5155q.m8500S();
                            if ((128 & i9) != 0) {
                                i17 &= -29360129;
                            }
                            i15 = i17 & (-1879048193);
                            z10 = z9;
                            c6928a7 = c6928a5;
                            interfaceC10521b04 = interfaceC10521b02;
                            c6928a6 = c6928a4;
                            if ((1024 & i9) != 0) {
                                i13 = 48;
                            }
                            c11700w3 = c11700w2;
                            c4432u22 = c4432u2;
                        }
                        c5155q.m8537r();
                        int i21 = i15 << 3;
                        int i22 = i15 << 6;
                        m7479d(z8, interfaceC7738q2, interfaceC5040a, z10, c6928a, AbstractC4277M3.m7418a(AbstractC4830k.f19304p, c5155q), c6928a6, c6928a7, interfaceC10521b04, c4417r2, c4432u22, c11700w3, AbstractC4219B0.f15810a, f16723c, c5155q, (i15 & 14) | 12582912 | ((i15 >> 6) & 112) | (i21 & 896) | ((i15 >> 3) & 7168) | (i22 & 57344) | (i21 & 3670016) | (234881024 & i22) | (1879048192 & i22), ((i15 >> 24) & 14) | 27648 | ((i13 << 6) & 896) | 196608);
                        z11 = z10;
                    }
                    m8541v = c5155q.m8541v();
                    if (m8541v != null) {
                        m8541v.f20721d = new C4350e0(z8, interfaceC5040a, c6928a, interfaceC7738q, z11, c6928a6, c6928a7, interfaceC10521b04, c4417r2, c4432u22, c11700w3, i8, i9);
                        return;
                    }
                    return;
                }
            } else {
                c11700w2 = c11700w;
            }
            i12 = 2;
            i13 = i12 | 48;
            if ((i17 & 306783379) != 306783378) {
            }
            c5155q.m8502U();
            if ((i8 & 1) != 0) {
            }
            if (i18 != 0) {
            }
            if (i11 != 0) {
            }
            if ((128 & i9) != 0) {
            }
            float f102 = AbstractC4219B0.f15810a;
            float f112 = AbstractC4830k.f19291c;
            C4432u2 c4432u232 = new C4432u2(f112, AbstractC4830k.f19297i, AbstractC4830k.f19294f, AbstractC4830k.f19295g, AbstractC4830k.f19290b, f112);
            int i202 = i14 & (-1879048193);
            if ((i9 & 1024) != 0) {
            }
            c6928a6 = c6928a4;
            interfaceC10521b04 = interfaceC10521b03;
            c6928a7 = c6928a8;
            i15 = i202;
            z10 = true;
            c11700w3 = c11700w2;
            c4432u22 = c4432u232;
            c5155q.m8537r();
            int i212 = i15 << 3;
            int i222 = i15 << 6;
            m7479d(z8, interfaceC7738q2, interfaceC5040a, z10, c6928a, AbstractC4277M3.m7418a(AbstractC4830k.f19304p, c5155q), c6928a6, c6928a7, interfaceC10521b04, c4417r2, c4432u22, c11700w3, AbstractC4219B0.f15810a, f16723c, c5155q, (i15 & 14) | 12582912 | ((i15 >> 6) & 112) | (i212 & 896) | ((i15 >> 3) & 7168) | (i222 & 57344) | (i212 & 3670016) | (234881024 & i222) | (1879048192 & i222), ((i15 >> 24) & 14) | 27648 | ((i13 << 6) & 896) | 196608);
            z11 = z10;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        c6928a4 = c6928a2;
        i11 = i9 & 64;
        if (i11 == 0) {
        }
        if ((i8 & 12582912) != 0) {
        }
        if ((i8 & 100663296) == 0) {
        }
        if ((i8 & 805306368) == 0) {
        }
        if ((i9 & 1024) != 0) {
        }
        i12 = 2;
        i13 = i12 | 48;
        if ((i17 & 306783379) != 306783378) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        if (i18 != 0) {
        }
        if (i11 != 0) {
        }
        if ((128 & i9) != 0) {
        }
        float f1022 = AbstractC4219B0.f15810a;
        float f1122 = AbstractC4830k.f19291c;
        C4432u2 c4432u2322 = new C4432u2(f1122, AbstractC4830k.f19297i, AbstractC4830k.f19294f, AbstractC4830k.f19295g, AbstractC4830k.f19290b, f1122);
        int i2022 = i14 & (-1879048193);
        if ((i9 & 1024) != 0) {
        }
        c6928a6 = c6928a4;
        interfaceC10521b04 = interfaceC10521b03;
        c6928a7 = c6928a8;
        i15 = i2022;
        z10 = true;
        c11700w3 = c11700w2;
        c4432u22 = c4432u2322;
        c5155q.m8537r();
        int i2122 = i15 << 3;
        int i2222 = i15 << 6;
        m7479d(z8, interfaceC7738q2, interfaceC5040a, z10, c6928a, AbstractC4277M3.m7418a(AbstractC4830k.f19304p, c5155q), c6928a6, c6928a7, interfaceC10521b04, c4417r2, c4432u22, c11700w3, AbstractC4219B0.f15810a, f16723c, c5155q, (i15 & 14) | 12582912 | ((i15 >> 6) & 112) | (i2122 & 896) | ((i15 >> 3) & 7168) | (i2222 & 57344) | (i2122 & 3670016) | (234881024 & i2222) | (1879048192 & i2222), ((i15 >> 24) & 14) | 27648 | ((i13 << 6) & 896) | 196608);
        z11 = z10;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: d */
    public static final void m7479d(boolean z8, InterfaceC7738q interfaceC7738q, InterfaceC5040a interfaceC5040a, boolean z9, C6928a c6928a, C3617M c3617m, C6928a c6928a2, C6928a c6928a3, InterfaceC10521b0 interfaceC10521b0, C4417r2 c4417r2, C4432u2 c4432u2, C11700w c11700w, float f8, C0253r0 c0253r0, C5155q c5155q, int i8, int i9) {
        int i10;
        int i11;
        C0013n c0013n;
        C11363c c11363c;
        long j8;
        C11383m c11383m;
        c5155q.m8509a0(402951308);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8522h(z9) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 16384 : 8192;
        }
        if ((i8 & 196608) == 0) {
            i10 |= c5155q.m8520g(c3617m) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i10 |= c5155q.m8524i(c6928a2) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i10 |= c5155q.m8524i(null) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i10 |= c5155q.m8524i(c6928a3) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i10 |= c5155q.m8520g(interfaceC10521b0) ? 536870912 : 268435456;
        }
        if ((i9 & 6) == 0) {
            i11 = i9 | (c5155q.m8520g(c4417r2) ? 4 : 2);
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8520g(c4432u2) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q.m8520g(c11700w) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i11 |= c5155q.m8514d(f8) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i11 |= c5155q.m8520g(c0253r0) ? 16384 : 8192;
        }
        if ((i9 & 196608) == 0) {
            i11 |= c5155q.m8520g(null) ? 131072 : 65536;
        }
        if ((306783379 & i10) == 306783378 && (i11 & 74899) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(2072749057);
            Object obj = C5145l.f20694a;
            Object m8497O = c5155q.m8497O();
            if (m8497O == obj) {
                m8497O = AbstractC10303E.m16463q(c5155q);
            }
            C0013n c0013n2 = (C0013n) m8497O;
            int i12 = i10;
            c5155q.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(interfaceC7738q, false, C4317X.f16401p);
            long j9 = !z9 ? z8 ? c4417r2.f17044j : c4417r2.f17039e : !z8 ? c4417r2.f17035a : c4417r2.f17043i;
            c5155q.m8506Y(2072762384);
            if (c4432u2 == null) {
                c0013n = c0013n2;
                j8 = j9;
                c11383m = null;
            } else {
                int i13 = ((i12 >> 9) & 14) | ((i11 << 3) & 896);
                Object m8497O2 = c5155q.m8497O();
                if (m8497O2 == obj) {
                    m8497O2 = new C7365r();
                    c5155q.m8525i0(m8497O2);
                }
                C7365r c7365r = (C7365r) m8497O2;
                Object m8497O3 = c5155q.m8497O();
                if (m8497O3 == obj) {
                    m8497O3 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                    c5155q.m8525i0(m8497O3);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O3;
                boolean m8520g = c5155q.m8520g(c0013n2);
                Object m8497O4 = c5155q.m8497O();
                if (m8520g || m8497O4 == obj) {
                    m8497O4 = new C4422s2(c0013n2, c7365r, null);
                    c5155q.m8525i0(m8497O4);
                }
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q, c0013n2);
                InterfaceC0011l interfaceC0011l = (InterfaceC0011l) AbstractC1147p.m2308T0(c7365r);
                float f9 = !z9 ? c4432u2.f17110f : interfaceC0011l instanceof C0015p ? c4432u2.f17106b : interfaceC0011l instanceof C0009j ? c4432u2.f17108d : interfaceC0011l instanceof C0005f ? c4432u2.f17107c : interfaceC0011l instanceof C0001b ? c4432u2.f17109e : c4432u2.f17105a;
                Object m8497O5 = c5155q.m8497O();
                if (m8497O5 == obj) {
                    c0013n = c0013n2;
                    m8497O5 = new C11363c(new C6450e(f9), AbstractC11330D0.f48072c, null, 12);
                    c5155q.m8525i0(m8497O5);
                } else {
                    c0013n = c0013n2;
                }
                C11363c c11363c2 = (C11363c) m8497O5;
                C6450e c6450e = new C6450e(f9);
                boolean m8524i = c5155q.m8524i(c11363c2) | c5155q.m8514d(f9) | ((((i13 & 14) ^ 6) > 4 && c5155q.m8522h(z9)) || (i13 & 6) == 4) | c5155q.m8524i(interfaceC0011l);
                Object m8497O6 = c5155q.m8497O();
                if (m8524i || m8497O6 == obj) {
                    c11363c = c11363c2;
                    j8 = j9;
                    Object c4427t2 = new C4427t2(c11363c, f9, z9, interfaceC0011l, interfaceC5122Z, null);
                    c5155q.m8525i0(c4427t2);
                    m8497O6 = c4427t2;
                } else {
                    c11363c = c11363c2;
                    j8 = j9;
                }
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O6, c5155q, c6450e);
                c11383m = c11363c.f48220c;
            }
            c5155q.m8536q(false);
            float f10 = c11383m != null ? ((C6450e) c11383m.f48299n.getValue()).f25985m : 0;
            C6928a m12224b = AbstractC6929b.m12224b(-577614814, new C4355f0(c4417r2, z9, z8, c6928a, c3617m, c6928a2, c6928a3, f8, c0253r0), c5155q);
            C5173z c5173z = AbstractC4358f3.f16663a;
            long m7491b = AbstractC4380k0.m7491b(j8, c5155q);
            AbstractC5148m0 abstractC5148m0 = AbstractC4358f3.f16663a;
            float f11 = ((C6450e) c5155q.m8530l(abstractC5148m0)).f25985m + 0;
            AbstractC5157r.m8574b(new C5150n0[]{AbstractC0203L.m505f(m7491b, AbstractC4425t0.f17068a), abstractC5148m0.mo8381a(new C6450e(f11))}, AbstractC6929b.m12224b(-1164547968, new C4353e3(m5612a, interfaceC10521b0, j8, f11, c11700w, z8, c0013n, z9, interfaceC5040a, f10, m12224b), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4360g0(z8, interfaceC7738q, interfaceC5040a, z9, c6928a, c3617m, c6928a2, c6928a3, interfaceC10521b0, c4417r2, c4432u2, c11700w, f8, c0253r0, i8, i9);
        }
    }

    /* renamed from: e */
    public static final void m7480e(C6928a c6928a, C3617M c3617m, long j8, C6928a c6928a2, C6928a c6928a3, long j9, long j10, float f8, C0253r0 c0253r0, C5155q c5155q, int i8) {
        C6928a c6928a4;
        int i9;
        C6928a c6928a5;
        C6928a c6928a6;
        long j11;
        long j12;
        c5155q.m8509a0(-782878228);
        if ((i8 & 6) == 0) {
            c6928a4 = c6928a;
            i9 = (c5155q.m8524i(c6928a4) ? 4 : 2) | i8;
        } else {
            c6928a4 = c6928a;
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(c3617m) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8518f(j8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            c6928a5 = c6928a2;
            i9 |= c5155q.m8524i(c6928a5) ? 2048 : 1024;
        } else {
            c6928a5 = c6928a2;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8524i(null) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            c6928a6 = c6928a3;
            i9 |= c5155q.m8524i(c6928a6) ? 131072 : 65536;
        } else {
            c6928a6 = c6928a3;
        }
        if ((1572864 & i8) == 0) {
            j11 = j9;
            i9 |= c5155q.m8518f(j11) ? 1048576 : 524288;
        } else {
            j11 = j9;
        }
        if ((12582912 & i8) == 0) {
            j12 = j10;
            i9 |= c5155q.m8518f(j12) ? 8388608 : 4194304;
        } else {
            j12 = j10;
        }
        if ((100663296 & i8) == 0) {
            i9 |= c5155q.m8514d(f8) ? 67108864 : 33554432;
        }
        if ((805306368 & i8) == 0) {
            i9 |= c5155q.m8520g(c0253r0) ? 536870912 : 268435456;
        }
        if ((i9 & 306783379) == 306783378 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC5157r.m8574b(new C5150n0[]{AbstractC0203L.m505f(j8, AbstractC4425t0.f17068a), AbstractC4237E3.f15929a.mo8381a(c3617m)}, AbstractC6929b.m12224b(1748799148, new C4340c0(f8, c0253r0, c6928a5, c6928a6, j11, c6928a4, j12), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4345d0(c6928a, c3617m, j8, c6928a2, c6928a3, j9, j10, f8, c0253r0, i8);
        }
    }
}

package p162T;

import p008B.C0253r0;
import p017C.C0402b;
import p070I0.AbstractC1652w0;
import p170U.C4635v;
import p179V.AbstractC4832m;
import p179V.AbstractC4833n;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p278g1.AbstractC7382i;
import p278g1.C7396w;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p359p0.C10529f0;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p407v.C11347N;
import p415w.C11633D0;

/* renamed from: T.m */
/* loaded from: classes3.dex */
public abstract class AbstractC4389m {

    /* renamed from: a */
    public static final C7396w f16909a = new C7396w(14);

    /* JADX WARN: Removed duplicated region for block: B:21:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7494a(boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, long j8, C11633D0 c11633d0, C7396w c7396w, InterfaceC10521b0 interfaceC10521b0, long j9, float f8, float f9, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        InterfaceC5040a interfaceC5040a2;
        InterfaceC7738q interfaceC7738q2;
        int i10;
        long floatToRawIntBits;
        C7396w c7396w2;
        InterfaceC7738q interfaceC7738q3;
        int i11;
        C11633D0 c11633d02;
        float f10;
        InterfaceC10521b0 interfaceC10521b02;
        long j10;
        float f11;
        Object m8497O;
        Object obj;
        C11347N c11347n;
        Object m8497O2;
        boolean m8520g;
        Object m8497O3;
        long j11;
        C7396w c7396w3;
        C11633D0 c11633d03;
        InterfaceC10521b0 interfaceC10521b03;
        long j12;
        float f12;
        float f13;
        C5154p0 m8541v;
        int i12 = 0;
        c5155q.m8509a0(1431928300);
        int i13 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        if ((i8 & 48) == 0) {
            interfaceC5040a2 = interfaceC5040a;
            i13 |= c5155q.m8524i(interfaceC5040a2) ? 32 : 16;
        } else {
            interfaceC5040a2 = interfaceC5040a;
        }
        int i14 = i9 & 4;
        if (i14 != 0) {
            i13 |= 384;
        } else if ((i8 & 384) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i13 |= c5155q.m8520g(interfaceC7738q2) ? 256 : 128;
            i10 = i13 | 910896128;
            if ((306783379 & i10) == 306783378 || !c5155q.m8487E()) {
                c5155q.m8502U();
                if ((i8 & 1) != 0 || c5155q.m8485C()) {
                    InterfaceC7738q interfaceC7738q4 = i14 == 0 ? C7735n.f31624m : interfaceC7738q2;
                    float f14 = 0;
                    floatToRawIntBits = (Float.floatToRawIntBits(f14) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32);
                    C11633D0 m15009J = AbstractC8970b.m15009J(c5155q);
                    c7396w2 = f16909a;
                    float f15 = AbstractC4259J0.f16035a;
                    InterfaceC10521b0 m7516a = AbstractC4447x2.m7516a(AbstractC4833n.f19324b, c5155q);
                    long m7493d = AbstractC4380k0.m7493d(37, c5155q);
                    interfaceC7738q3 = interfaceC7738q4;
                    i11 = i10 & (-33087489);
                    c11633d02 = m15009J;
                    f10 = AbstractC4259J0.f16035a;
                    interfaceC10521b02 = m7516a;
                    j10 = m7493d;
                    f11 = AbstractC4259J0.f16036b;
                } else {
                    c5155q.m8500S();
                    i11 = i10 & (-33087489);
                    c11633d02 = c11633d0;
                    c7396w2 = c7396w;
                    interfaceC10521b02 = interfaceC10521b0;
                    j10 = j9;
                    f10 = f8;
                    f11 = f9;
                    interfaceC7738q3 = interfaceC7738q2;
                    floatToRawIntBits = j8;
                }
                c5155q.m8537r();
                m8497O = c5155q.m8497O();
                obj = C5145l.f20694a;
                if (m8497O == obj) {
                    m8497O = new C11347N(Boolean.FALSE);
                    c5155q.m8525i0(m8497O);
                }
                c11347n = (C11347N) m8497O;
                c11347n.f48134c.setValue(Boolean.valueOf(z8));
                if (!((Boolean) c11347n.f48133b.getValue()).booleanValue() || ((Boolean) c11347n.f48134c.getValue()).booleanValue()) {
                    m8497O2 = c5155q.m8497O();
                    if (m8497O2 == obj) {
                        m8497O2 = AbstractC5157r.m8564S(new C10529f0(C10529f0.f44683b), C5112U.f20651r);
                        c5155q.m8525i0(m8497O2);
                    }
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
                    InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
                    m8520g = c5155q.m8520g(interfaceC6447b);
                    m8497O3 = c5155q.m8497O();
                    if (!m8520g || m8497O3 == obj) {
                        m8497O3 = new C4635v(floatToRawIntBits, interfaceC6447b, new C4384l(i12, interfaceC5122Z));
                        c5155q.m8525i0(m8497O3);
                    }
                    AbstractC7382i.m12761a((C4635v) m8497O3, interfaceC5040a2, c7396w2, AbstractC6929b.m12224b(2126968933, new C4374j(interfaceC7738q3, c11347n, interfaceC5122Z, c11633d02, interfaceC10521b02, j10, f10, f11, c6928a), c5155q), c5155q, (i11 & 112) | 3456, 0);
                }
                j11 = floatToRawIntBits;
                c7396w3 = c7396w2;
                c11633d03 = c11633d02;
                interfaceC10521b03 = interfaceC10521b02;
                j12 = j10;
                f12 = f10;
                f13 = f11;
            } else {
                c5155q.m8500S();
                j11 = j8;
                c11633d03 = c11633d0;
                interfaceC10521b03 = interfaceC10521b0;
                j12 = j9;
                f12 = f8;
                f13 = f9;
                interfaceC7738q3 = interfaceC7738q2;
                c7396w3 = c7396w;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C4379k(z8, interfaceC5040a, interfaceC7738q3, j11, c11633d03, c7396w3, interfaceC10521b03, j12, f12, f13, c6928a, i8, i9);
                return;
            }
            return;
        }
        interfaceC7738q2 = interfaceC7738q;
        i10 = i13 | 910896128;
        if ((306783379 & i10) == 306783378) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        if (i14 == 0) {
        }
        float f142 = 0;
        floatToRawIntBits = (Float.floatToRawIntBits(f142) & 4294967295L) | (Float.floatToRawIntBits(f142) << 32);
        C11633D0 m15009J2 = AbstractC8970b.m15009J(c5155q);
        c7396w2 = f16909a;
        float f152 = AbstractC4259J0.f16035a;
        InterfaceC10521b0 m7516a2 = AbstractC4447x2.m7516a(AbstractC4833n.f19324b, c5155q);
        long m7493d2 = AbstractC4380k0.m7493d(37, c5155q);
        interfaceC7738q3 = interfaceC7738q4;
        i11 = i10 & (-33087489);
        c11633d02 = m15009J2;
        f10 = AbstractC4259J0.f16035a;
        interfaceC10521b02 = m7516a2;
        j10 = m7493d2;
        f11 = AbstractC4259J0.f16036b;
        c5155q.m8537r();
        m8497O = c5155q.m8497O();
        obj = C5145l.f20694a;
        if (m8497O == obj) {
        }
        c11347n = (C11347N) m8497O;
        c11347n.f48134c.setValue(Boolean.valueOf(z8));
        if (!((Boolean) c11347n.f48133b.getValue()).booleanValue()) {
        }
        m8497O2 = c5155q.m8497O();
        if (m8497O2 == obj) {
        }
        InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O2;
        InterfaceC6447b interfaceC6447b2 = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
        m8520g = c5155q.m8520g(interfaceC6447b2);
        m8497O3 = c5155q.m8497O();
        if (!m8520g) {
        }
        m8497O3 = new C4635v(floatToRawIntBits, interfaceC6447b2, new C4384l(i12, interfaceC5122Z2));
        c5155q.m8525i0(m8497O3);
        AbstractC7382i.m12761a((C4635v) m8497O3, interfaceC5040a2, c7396w2, AbstractC6929b.m12224b(2126968933, new C4374j(interfaceC7738q3, c11347n, interfaceC5122Z2, c11633d02, interfaceC10521b02, j10, f10, f11, c6928a), c5155q), c5155q, (i11 & 112) | 3456, 0);
        j11 = floatToRawIntBits;
        c7396w3 = c7396w2;
        c11633d03 = c11633d02;
        interfaceC10521b03 = interfaceC10521b02;
        j12 = j10;
        f12 = f10;
        f13 = f11;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x005e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7495b(C6928a c6928a, InterfaceC5040a interfaceC5040a, C7735n c7735n, C6928a c6928a2, C6928a c6928a3, boolean z8, C4264K0 c4264k0, C0253r0 c0253r0, C5155q c5155q, int i8, int i9) {
        int i10;
        C6928a c6928a4;
        int i11;
        C6928a c6928a5;
        int i12;
        boolean z9;
        int i13;
        C4264K0 c4264k02;
        C4264K0 c4264k03;
        int i14;
        C0253r0 c0253r02;
        C7735n c7735n2;
        C4264K0 c4264k04;
        C0253r0 c0253r03;
        C4264K0 c4264k05;
        boolean z10;
        C6928a c6928a6;
        C7735n c7735n3;
        C5154p0 m8541v;
        c5155q.m8509a0(1826340448);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(c6928a) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        int i15 = i10 | 384;
        int i16 = i9 & 8;
        if (i16 != 0) {
            i15 = i10 | 3456;
        } else if ((i8 & 3072) == 0) {
            c6928a4 = c6928a2;
            i15 |= c5155q.m8524i(c6928a4) ? 2048 : 1024;
            i11 = i9 & 16;
            if (i11 == 0) {
                i15 |= 24576;
            } else if ((i8 & 24576) == 0) {
                c6928a5 = c6928a3;
                i15 |= c5155q.m8524i(c6928a5) ? 16384 : 8192;
                i12 = i9 & 32;
                if (i12 != 0) {
                    i15 |= 196608;
                } else if ((196608 & i8) == 0) {
                    z9 = z8;
                    i15 |= c5155q.m8522h(z9) ? 131072 : 65536;
                    if ((1572864 & i8) == 0) {
                        i15 |= 524288;
                    }
                    i13 = i15 | 113246208;
                    if ((38347923 & i13) == 38347922 || !c5155q.m8487E()) {
                        c5155q.m8502U();
                        if ((i8 & 1) != 0 || c5155q.m8485C()) {
                            C7735n c7735n4 = C7735n.f31624m;
                            if (i16 != 0) {
                                c6928a4 = null;
                            }
                            if (i11 != 0) {
                                c6928a5 = null;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            float f8 = AbstractC4259J0.f16035a;
                            C4370i0 c4370i0 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
                            c4264k02 = c4370i0.f16764T;
                            if (c4264k02 != null) {
                                c4264k03 = new C4264K0(AbstractC4380k0.m7492c(c4370i0, AbstractC4832m.f19320i), AbstractC4380k0.m7492c(c4370i0, AbstractC4832m.f19321j), AbstractC4380k0.m7492c(c4370i0, AbstractC4832m.f19322k), C10548x.m17061c(AbstractC4832m.f19312a, AbstractC4380k0.m7492c(c4370i0, AbstractC4832m.f19317f)), C10548x.m17061c(AbstractC4832m.f19313b, AbstractC4380k0.m7492c(c4370i0, AbstractC4832m.f19318g)), C10548x.m17061c(AbstractC4832m.f19314c, AbstractC4380k0.m7492c(c4370i0, AbstractC4832m.f19319h)));
                                c4370i0.f16764T = c4264k03;
                            } else {
                                c4264k03 = c4264k02;
                            }
                            i14 = i13 & (-3670017);
                            c0253r02 = AbstractC4259J0.f16037c;
                            c7735n2 = c7735n4;
                            c4264k04 = c4264k03;
                        } else {
                            c5155q.m8500S();
                            i14 = i13 & (-3670017);
                            c7735n2 = c7735n;
                            c4264k04 = c4264k0;
                            c0253r02 = c0253r0;
                        }
                        C6928a c6928a7 = c6928a4;
                        C6928a c6928a8 = c6928a5;
                        boolean z11 = z9;
                        c5155q.m8537r();
                        AbstractC4274M0.m7417b(c6928a, interfaceC5040a, c7735n2, c6928a7, c6928a8, z11, c4264k04, c0253r02, c5155q, i14 & 268435454);
                        c0253r03 = c0253r02;
                        c4264k05 = c4264k04;
                        z10 = z11;
                        c6928a6 = c6928a8;
                        c6928a4 = c6928a7;
                        c7735n3 = c7735n2;
                    } else {
                        c5155q.m8500S();
                        c7735n3 = c7735n;
                        c4264k05 = c4264k0;
                        c0253r03 = c0253r0;
                        c6928a6 = c6928a5;
                        z10 = z9;
                    }
                    m8541v = c5155q.m8541v();
                    if (m8541v == null) {
                        m8541v.f20721d = new C0402b(c6928a, interfaceC5040a, c7735n3, c6928a4, c6928a6, z10, c4264k05, c0253r03, i8, i9);
                        return;
                    }
                    return;
                }
                z9 = z8;
                if ((1572864 & i8) == 0) {
                }
                i13 = i15 | 113246208;
                if ((38347923 & i13) == 38347922) {
                }
                c5155q.m8502U();
                if ((i8 & 1) != 0) {
                }
                C7735n c7735n42 = C7735n.f31624m;
                if (i16 != 0) {
                }
                if (i11 != 0) {
                }
                if (i12 != 0) {
                }
                float f82 = AbstractC4259J0.f16035a;
                C4370i0 c4370i02 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
                c4264k02 = c4370i02.f16764T;
                if (c4264k02 != null) {
                }
                i14 = i13 & (-3670017);
                c0253r02 = AbstractC4259J0.f16037c;
                c7735n2 = c7735n42;
                c4264k04 = c4264k03;
                C6928a c6928a72 = c6928a4;
                C6928a c6928a82 = c6928a5;
                boolean z112 = z9;
                c5155q.m8537r();
                AbstractC4274M0.m7417b(c6928a, interfaceC5040a, c7735n2, c6928a72, c6928a82, z112, c4264k04, c0253r02, c5155q, i14 & 268435454);
                c0253r03 = c0253r02;
                c4264k05 = c4264k04;
                z10 = z112;
                c6928a6 = c6928a82;
                c6928a4 = c6928a72;
                c7735n3 = c7735n2;
                m8541v = c5155q.m8541v();
                if (m8541v == null) {
                }
            }
            c6928a5 = c6928a3;
            i12 = i9 & 32;
            if (i12 != 0) {
            }
            z9 = z8;
            if ((1572864 & i8) == 0) {
            }
            i13 = i15 | 113246208;
            if ((38347923 & i13) == 38347922) {
            }
            c5155q.m8502U();
            if ((i8 & 1) != 0) {
            }
            C7735n c7735n422 = C7735n.f31624m;
            if (i16 != 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            float f822 = AbstractC4259J0.f16035a;
            C4370i0 c4370i022 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
            c4264k02 = c4370i022.f16764T;
            if (c4264k02 != null) {
            }
            i14 = i13 & (-3670017);
            c0253r02 = AbstractC4259J0.f16037c;
            c7735n2 = c7735n422;
            c4264k04 = c4264k03;
            C6928a c6928a722 = c6928a4;
            C6928a c6928a822 = c6928a5;
            boolean z1122 = z9;
            c5155q.m8537r();
            AbstractC4274M0.m7417b(c6928a, interfaceC5040a, c7735n2, c6928a722, c6928a822, z1122, c4264k04, c0253r02, c5155q, i14 & 268435454);
            c0253r03 = c0253r02;
            c4264k05 = c4264k04;
            z10 = z1122;
            c6928a6 = c6928a822;
            c6928a4 = c6928a722;
            c7735n3 = c7735n2;
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
            }
        }
        c6928a4 = c6928a2;
        i11 = i9 & 16;
        if (i11 == 0) {
        }
        c6928a5 = c6928a3;
        i12 = i9 & 32;
        if (i12 != 0) {
        }
        z9 = z8;
        if ((1572864 & i8) == 0) {
        }
        i13 = i15 | 113246208;
        if ((38347923 & i13) == 38347922) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        C7735n c7735n4222 = C7735n.f31624m;
        if (i16 != 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        float f8222 = AbstractC4259J0.f16035a;
        C4370i0 c4370i0222 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
        c4264k02 = c4370i0222.f16764T;
        if (c4264k02 != null) {
        }
        i14 = i13 & (-3670017);
        c0253r02 = AbstractC4259J0.f16037c;
        c7735n2 = c7735n4222;
        c4264k04 = c4264k03;
        C6928a c6928a7222 = c6928a4;
        C6928a c6928a8222 = c6928a5;
        boolean z11222 = z9;
        c5155q.m8537r();
        AbstractC4274M0.m7417b(c6928a, interfaceC5040a, c7735n2, c6928a7222, c6928a8222, z11222, c4264k04, c0253r02, c5155q, i14 & 268435454);
        c0253r03 = c0253r02;
        c4264k05 = c4264k04;
        z10 = z11222;
        c6928a6 = c6928a8222;
        c6928a4 = c6928a7222;
        c7735n3 = c7735n2;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }
}

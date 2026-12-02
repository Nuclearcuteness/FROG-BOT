package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.layout.AbstractC6100a;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import p000A.C0013n;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p008B.C0253r0;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0997J;
import p058G5.AbstractC1302e;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p078J.C1856f0;
import p078J.C1858g0;
import p112N.AbstractC3126X;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p170U.AbstractC4610W;
import p179V.AbstractC4816B;
import p180V0.C4873v;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p189W0.C5185K;
import p189W0.InterfaceC5186L;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;
import p244c1.C6460o;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.InterfaceC10521b0;

/* renamed from: T.P1 */
/* loaded from: classes3.dex */
public abstract class AbstractC4288P1 {

    /* renamed from: a */
    public static final float f16249a = 4;

    /* renamed from: b */
    public static final long f16250b;

    static {
        C4873v c4873v = AbstractC4816B.f19110a;
        long j8 = AbstractC4816B.f19132l;
        AbstractC3488b.m6407r(j8);
        f16250b = AbstractC3488b.m6380U(C6460o.m11153c(j8) / 2, 1095216660480L & j8);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0270  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7427a(String str, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, boolean z8, C3617M c3617m, InterfaceC5044e interfaceC5044e, C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C6928a c6928a4, boolean z9, InterfaceC5186L interfaceC5186L, C1858g0 c1858g0, C1856f0 c1856f0, boolean z10, int i8, int i9, InterfaceC10521b0 interfaceC10521b0, C4458z3 c4458z3, C5155q c5155q, int i10, int i11, int i12) {
        String str2;
        int i13;
        InterfaceC5042c interfaceC5042c2;
        int i14;
        int i15;
        boolean z11;
        InterfaceC5044e interfaceC5044e2;
        C6928a c6928a5;
        C6928a c6928a6;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        InterfaceC7738q interfaceC7738q2;
        C3617M c3617m2;
        InterfaceC10521b0 interfaceC10521b02;
        InterfaceC10521b0 interfaceC10521b03;
        InterfaceC5186L interfaceC5186L2;
        boolean z12;
        C6928a c6928a7;
        C6928a c6928a8;
        C6928a c6928a9;
        C6928a c6928a10;
        C1858g0 c1858g02;
        C1856f0 c1856f02;
        boolean z13;
        int i30;
        int i31;
        C4458z3 c4458z32;
        InterfaceC5044e interfaceC5044e3;
        boolean z14;
        Object m8497O;
        long m6725b;
        C4458z3 c4458z33;
        InterfaceC7738q interfaceC7738q3;
        C3617M c3617m3;
        InterfaceC5044e interfaceC5044e4;
        boolean z15;
        boolean z16;
        C1858g0 c1858g03;
        C1856f0 c1856f03;
        int i32;
        int i33;
        InterfaceC5186L interfaceC5186L3;
        C6928a c6928a11;
        C6928a c6928a12;
        C6928a c6928a13;
        C6928a c6928a14;
        InterfaceC10521b0 interfaceC10521b04;
        C5154p0 m8541v;
        c5155q.m8509a0(-1922450045);
        if ((i10 & 6) == 0) {
            str2 = str;
            i13 = (c5155q.m8520g(str2) ? 4 : 2) | i10;
        } else {
            str2 = str;
            i13 = i10;
        }
        char c6 = 16;
        if ((i10 & 48) == 0) {
            interfaceC5042c2 = interfaceC5042c;
            i13 |= c5155q.m8524i(interfaceC5042c2) ? 32 : 16;
        } else {
            interfaceC5042c2 = interfaceC5042c;
        }
        int i34 = 4 & i12;
        if (i34 != 0) {
            i13 |= 384;
            i14 = 1;
        } else {
            i14 = 1;
            if ((i10 & 384) == 0) {
                i13 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
            }
        }
        int i35 = i12 & 8;
        if (i35 != 0) {
            i13 |= 3072;
            z11 = z8;
            i15 = 306783379;
        } else {
            i15 = 306783379;
            if ((i10 & 3072) == 0) {
                z11 = z8;
                i13 |= c5155q.m8522h(z11) ? 2048 : 1024;
            } else {
                z11 = z8;
            }
        }
        int i36 = i13 | 24576;
        if ((i10 & 196608) == 0) {
            i36 = 90112 | i13;
        }
        int i37 = i12 & 64;
        if (i37 != 0) {
            i36 |= 1572864;
            interfaceC5044e2 = interfaceC5044e;
        } else {
            interfaceC5044e2 = interfaceC5044e;
            if ((i10 & 1572864) == 0) {
                i36 |= c5155q.m8524i(interfaceC5044e2) ? 1048576 : 524288;
            }
        }
        int i38 = i12 & 128;
        if (i38 != 0) {
            i36 |= 12582912;
            c6928a5 = c6928a;
        } else {
            c6928a5 = c6928a;
            if ((i10 & 12582912) == 0) {
                i36 |= c5155q.m8524i(c6928a5) ? 8388608 : 4194304;
            }
        }
        int i39 = i12 & 256;
        int i40 = 33554432;
        if (i39 != 0) {
            i36 |= 100663296;
            c6928a6 = c6928a2;
        } else {
            c6928a6 = c6928a2;
            if ((i10 & 100663296) == 0) {
                i36 |= c5155q.m8524i(c6928a6) ? 67108864 : 33554432;
            }
        }
        int i41 = i12 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i41 != 0) {
            i36 |= 805306368;
        } else if ((i10 & 805306368) == 0) {
            i16 = i41;
            i36 |= c5155q.m8524i(c6928a3) ? 536870912 : 268435456;
            int i42 = i11 | 54;
            i17 = i12 & 4096;
            if (i17 == 0) {
                i18 = i17;
                i19 = i11 | 438;
            } else {
                i18 = i17;
                if ((i11 & 384) == 0) {
                    i42 |= c5155q.m8524i(c6928a4) ? 256 : 128;
                }
                i19 = i42;
            }
            i20 = i12 & 8192;
            if (i20 == 0) {
                i21 = i19 | 3072;
            } else {
                i21 = i19 | (c5155q.m8522h(z9) ? 2048 : 1024);
            }
            i22 = i12 & 16384;
            if (i22 == 0) {
                i23 = i21 | 24576;
            } else {
                i23 = i21 | (c5155q.m8520g(interfaceC5186L) ? 16384 : 8192);
            }
            i24 = i12 & 32768;
            if (i24 == 0) {
                i23 |= 196608;
            } else if ((i11 & 196608) == 0) {
                i25 = i23 | (c5155q.m8520g(c1858g0) ? 131072 : 65536);
                i26 = i12 & 65536;
                if (i26 != 0) {
                    i27 = i25 | 1572864;
                } else {
                    i27 = i25 | (c5155q.m8520g(c1856f0) ? 1048576 : 524288);
                }
                i28 = i12 & 131072;
                if (i28 != 0) {
                    i27 |= 12582912;
                } else if ((i11 & 12582912) == 0) {
                    i27 |= c5155q.m8522h(z10) ? 8388608 : 4194304;
                }
                if ((i11 & 100663296) == 0) {
                    if ((i12 & 262144) == 0 && c5155q.m8516e(i8)) {
                        i40 = 67108864;
                    }
                    i27 |= i40;
                }
                i29 = i12 & 524288;
                if (i29 != 0) {
                    i27 |= 805306368;
                } else if ((i11 & 805306368) == 0) {
                    i27 |= c5155q.m8516e(i9) ? 536870912 : 268435456;
                }
                if ((i12 & 2097152) == 0 && c5155q.m8520g(interfaceC10521b0)) {
                    c6 = ' ';
                }
                int i43 = 6 | c6 | (((i12 & 4194304) == 0 || !c5155q.m8520g(c4458z3)) ? 128 : 256);
                if ((i36 & i15) != 306783378 && (i27 & i15) == 306783378 && (i43 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                    interfaceC7738q3 = interfaceC7738q;
                    z15 = z9;
                    interfaceC5186L3 = interfaceC5186L;
                    c1858g03 = c1858g0;
                    c1856f03 = c1856f0;
                    z13 = z10;
                    i32 = i8;
                    i33 = i9;
                    interfaceC10521b04 = interfaceC10521b0;
                    c4458z33 = c4458z3;
                    z16 = z11;
                    c6928a11 = c6928a5;
                    c6928a12 = c6928a6;
                    c6928a13 = c6928a3;
                    c6928a14 = c6928a4;
                    interfaceC5044e4 = interfaceC5044e2;
                    c3617m3 = c3617m;
                } else {
                    c5155q.m8502U();
                    if ((i10 & 1) != 0 || c5155q.m8485C()) {
                        interfaceC7738q2 = i34 != 0 ? C7735n.f31624m : interfaceC7738q;
                        if (i35 != 0) {
                            z11 = true;
                        }
                        c3617m2 = (C3617M) c5155q.m8530l(AbstractC4237E3.f15929a);
                        if (i37 != 0) {
                            interfaceC5044e2 = null;
                        }
                        if (i38 != 0) {
                            c6928a5 = null;
                        }
                        if (i39 != 0) {
                            c6928a6 = null;
                        }
                        C6928a c6928a15 = i16 != 0 ? null : c6928a3;
                        C6928a c6928a16 = i18 == 0 ? c6928a4 : null;
                        boolean z17 = i20 != 0 ? false : z9;
                        InterfaceC5186L interfaceC5186L4 = i22 != 0 ? C5185K.f20900a : interfaceC5186L;
                        C1858g0 c1858g04 = i24 != 0 ? C1858g0.f6627c : c1858g0;
                        C1856f0 c1856f04 = i26 != 0 ? C1856f0.f6623c : c1856f0;
                        boolean z18 = i28 != 0 ? false : z10;
                        int i44 = (i12 & 262144) != 0 ? z18 ? 1 : Integer.MAX_VALUE : i8;
                        if (i29 == 0) {
                            i14 = i9;
                        }
                        if ((i12 & 2097152) != 0) {
                            C4255I1 c4255i1 = C4255I1.f16011a;
                            interfaceC10521b02 = AbstractC4447x2.m7516a(3, c5155q);
                        } else {
                            interfaceC10521b02 = interfaceC10521b0;
                        }
                        if ((i12 & 4194304) != 0) {
                            C4255I1 c4255i12 = C4255I1.f16011a;
                            interfaceC10521b03 = interfaceC10521b02;
                            interfaceC5186L2 = interfaceC5186L4;
                            z12 = z11;
                            c6928a7 = c6928a15;
                            c6928a8 = c6928a5;
                            c6928a9 = c6928a6;
                            c6928a10 = c6928a16;
                            c1858g02 = c1858g04;
                            c1856f02 = c1856f04;
                            z13 = z18;
                            i30 = i14;
                            i31 = i44;
                            c4458z32 = C4255I1.m7404d((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a), c5155q);
                            interfaceC5044e3 = interfaceC5044e2;
                            z14 = z17;
                            interfaceC7738q2 = interfaceC7738q2;
                        } else {
                            interfaceC10521b03 = interfaceC10521b02;
                            interfaceC5186L2 = interfaceC5186L4;
                            z12 = z11;
                            c6928a7 = c6928a15;
                            c6928a8 = c6928a5;
                            c6928a9 = c6928a6;
                            c6928a10 = c6928a16;
                            c1858g02 = c1858g04;
                            c1856f02 = c1856f04;
                            z13 = z18;
                            i30 = i14;
                            i31 = i44;
                            c4458z32 = c4458z3;
                            interfaceC5044e3 = interfaceC5044e2;
                            z14 = z17;
                        }
                    } else {
                        c5155q.m8500S();
                        interfaceC7738q2 = interfaceC7738q;
                        c3617m2 = c3617m;
                        c6928a7 = c6928a3;
                        c6928a10 = c6928a4;
                        z14 = z9;
                        interfaceC5186L2 = interfaceC5186L;
                        c1858g02 = c1858g0;
                        c1856f02 = c1856f0;
                        z13 = z10;
                        i31 = i8;
                        i30 = i9;
                        interfaceC10521b03 = interfaceC10521b0;
                        c4458z32 = c4458z3;
                        interfaceC5044e3 = interfaceC5044e2;
                        z12 = z11;
                        c6928a8 = c6928a5;
                        c6928a9 = c6928a6;
                    }
                    c5155q.m8537r();
                    c5155q.m8506Y(30062948);
                    m8497O = c5155q.m8497O();
                    if (m8497O == C5145l.f20694a) {
                        m8497O = AbstractC10303E.m16463q(c5155q);
                    }
                    C0013n c0013n = (C0013n) m8497O;
                    boolean z19 = false;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(30069058);
                    m6725b = c3617m2.m6725b();
                    if (m6725b == 16) {
                        m6725b = !z12 ? c4458z32.f17239c : z14 ? c4458z32.f17240d : ((Boolean) AbstractC1302e.m2732l(c0013n, c5155q, 0).getValue()).booleanValue() ? c4458z32.f17237a : c4458z32.f17238b;
                        z19 = false;
                    }
                    c5155q.m8536q(z19);
                    c4458z33 = c4458z32;
                    InterfaceC5042c interfaceC5042c3 = interfaceC5042c2;
                    interfaceC7738q3 = interfaceC7738q2;
                    AbstractC5157r.m8572a(AbstractC3126X.f11199a.mo8381a(c4458z32.f17247k), AbstractC6929b.m12224b(-1886965181, new C4270L1(interfaceC7738q3, interfaceC5044e3, (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f), z14, c4458z33, str2, interfaceC5042c3, z12, c3617m2.m6727d(new C3617M(m6725b, 0L, null, null, 0L, null, null, 0, 0L, 16777214)), c1858g02, c1856f02, z13, i31, i30, interfaceC5186L2, c0013n, c6928a8, c6928a9, c6928a7, c6928a10, interfaceC10521b03), c5155q), c5155q, 56);
                    c3617m3 = c3617m2;
                    interfaceC5044e4 = interfaceC5044e3;
                    z15 = z14;
                    z16 = z12;
                    c1858g03 = c1858g02;
                    c1856f03 = c1856f02;
                    i32 = i31;
                    i33 = i30;
                    interfaceC5186L3 = interfaceC5186L2;
                    c6928a11 = c6928a8;
                    c6928a12 = c6928a9;
                    c6928a13 = c6928a7;
                    c6928a14 = c6928a10;
                    interfaceC10521b04 = interfaceC10521b03;
                }
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C4275M1(str, interfaceC5042c, interfaceC7738q3, z16, c3617m3, interfaceC5044e4, c6928a11, c6928a12, c6928a13, c6928a14, z15, interfaceC5186L3, c1858g03, c1856f03, z13, i32, i33, interfaceC10521b04, c4458z33, i10, i11, i12);
                    return;
                }
                return;
            }
            i25 = i23;
            i26 = i12 & 65536;
            if (i26 != 0) {
            }
            i28 = i12 & 131072;
            if (i28 != 0) {
            }
            if ((i11 & 100663296) == 0) {
            }
            i29 = i12 & 524288;
            if (i29 != 0) {
            }
            if ((i12 & 2097152) == 0) {
                c6 = ' ';
            }
            int i432 = 6 | c6 | (((i12 & 4194304) == 0 || !c5155q.m8520g(c4458z3)) ? 128 : 256);
            if ((i36 & i15) != 306783378) {
            }
            c5155q.m8502U();
            if ((i10 & 1) != 0) {
            }
            if (i34 != 0) {
            }
            if (i35 != 0) {
            }
            c3617m2 = (C3617M) c5155q.m8530l(AbstractC4237E3.f15929a);
            if (i37 != 0) {
            }
            if (i38 != 0) {
            }
            if (i39 != 0) {
            }
            if (i16 != 0) {
            }
            if (i18 == 0) {
            }
            if (i20 != 0) {
            }
            if (i22 != 0) {
            }
            if (i24 != 0) {
            }
            if (i26 != 0) {
            }
            if (i28 != 0) {
            }
            if ((i12 & 262144) != 0) {
            }
            if (i29 == 0) {
            }
            if ((i12 & 2097152) != 0) {
            }
            if ((i12 & 4194304) != 0) {
            }
            c5155q.m8537r();
            c5155q.m8506Y(30062948);
            m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
            }
            C0013n c0013n2 = (C0013n) m8497O;
            boolean z192 = false;
            c5155q.m8536q(false);
            c5155q.m8506Y(30069058);
            m6725b = c3617m2.m6725b();
            if (m6725b == 16) {
            }
            c5155q.m8536q(z192);
            c4458z33 = c4458z32;
            InterfaceC5042c interfaceC5042c32 = interfaceC5042c2;
            interfaceC7738q3 = interfaceC7738q2;
            AbstractC5157r.m8572a(AbstractC3126X.f11199a.mo8381a(c4458z32.f17247k), AbstractC6929b.m12224b(-1886965181, new C4270L1(interfaceC7738q3, interfaceC5044e3, (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f), z14, c4458z33, str2, interfaceC5042c32, z12, c3617m2.m6727d(new C3617M(m6725b, 0L, null, null, 0L, null, null, 0, 0L, 16777214)), c1858g02, c1856f02, z13, i31, i30, interfaceC5186L2, c0013n2, c6928a8, c6928a9, c6928a7, c6928a10, interfaceC10521b03), c5155q), c5155q, 56);
            c3617m3 = c3617m2;
            interfaceC5044e4 = interfaceC5044e3;
            z15 = z14;
            z16 = z12;
            c1858g03 = c1858g02;
            c1856f03 = c1856f02;
            i32 = i31;
            i33 = i30;
            interfaceC5186L3 = interfaceC5186L2;
            c6928a11 = c6928a8;
            c6928a12 = c6928a9;
            c6928a13 = c6928a7;
            c6928a14 = c6928a10;
            interfaceC10521b04 = interfaceC10521b03;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        i16 = i41;
        int i422 = i11 | 54;
        i17 = i12 & 4096;
        if (i17 == 0) {
        }
        i20 = i12 & 8192;
        if (i20 == 0) {
        }
        i22 = i12 & 16384;
        if (i22 == 0) {
        }
        i24 = i12 & 32768;
        if (i24 == 0) {
        }
        i25 = i23;
        i26 = i12 & 65536;
        if (i26 != 0) {
        }
        i28 = i12 & 131072;
        if (i28 != 0) {
        }
        if ((i11 & 100663296) == 0) {
        }
        i29 = i12 & 524288;
        if (i29 != 0) {
        }
        if ((i12 & 2097152) == 0) {
        }
        int i4322 = 6 | c6 | (((i12 & 4194304) == 0 || !c5155q.m8520g(c4458z3)) ? 128 : 256);
        if ((i36 & i15) != 306783378) {
        }
        c5155q.m8502U();
        if ((i10 & 1) != 0) {
        }
        if (i34 != 0) {
        }
        if (i35 != 0) {
        }
        c3617m2 = (C3617M) c5155q.m8530l(AbstractC4237E3.f15929a);
        if (i37 != 0) {
        }
        if (i38 != 0) {
        }
        if (i39 != 0) {
        }
        if (i16 != 0) {
        }
        if (i18 == 0) {
        }
        if (i20 != 0) {
        }
        if (i22 != 0) {
        }
        if (i24 != 0) {
        }
        if (i26 != 0) {
        }
        if (i28 != 0) {
        }
        if ((i12 & 262144) != 0) {
        }
        if (i29 == 0) {
        }
        if ((i12 & 2097152) != 0) {
        }
        if ((i12 & 4194304) != 0) {
        }
        c5155q.m8537r();
        c5155q.m8506Y(30062948);
        m8497O = c5155q.m8497O();
        if (m8497O == C5145l.f20694a) {
        }
        C0013n c0013n22 = (C0013n) m8497O;
        boolean z1922 = false;
        c5155q.m8536q(false);
        c5155q.m8506Y(30069058);
        m6725b = c3617m2.m6725b();
        if (m6725b == 16) {
        }
        c5155q.m8536q(z1922);
        c4458z33 = c4458z32;
        InterfaceC5042c interfaceC5042c322 = interfaceC5042c2;
        interfaceC7738q3 = interfaceC7738q2;
        AbstractC5157r.m8572a(AbstractC3126X.f11199a.mo8381a(c4458z32.f17247k), AbstractC6929b.m12224b(-1886965181, new C4270L1(interfaceC7738q3, interfaceC5044e3, (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f), z14, c4458z33, str2, interfaceC5042c322, z12, c3617m2.m6727d(new C3617M(m6725b, 0L, null, null, 0L, null, null, 0, 0L, 16777214)), c1858g02, c1856f02, z13, i31, i30, interfaceC5186L2, c0013n22, c6928a8, c6928a9, c6928a7, c6928a10, interfaceC10521b03), c5155q), c5155q, 56);
        c3617m3 = c3617m2;
        interfaceC5044e4 = interfaceC5044e3;
        z15 = z14;
        z16 = z12;
        c1858g03 = c1858g02;
        c1856f03 = c1856f02;
        i32 = i31;
        i33 = i30;
        interfaceC5186L3 = interfaceC5186L2;
        c6928a11 = c6928a8;
        c6928a12 = c6928a9;
        c6928a13 = c6928a7;
        c6928a14 = c6928a10;
        interfaceC10521b04 = interfaceC10521b03;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* renamed from: b */
    public static final void m7428b(InterfaceC5044e interfaceC5044e, C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C6928a c6928a4, C6928a c6928a5, C6928a c6928a6, boolean z8, float f8, InterfaceC5042c interfaceC5042c, C6928a c6928a7, C6928a c6928a8, C0253r0 c0253r0, C5155q c5155q, int i8, int i9) {
        int i10;
        int i11;
        C0253r0 c0253r02;
        EnumC6458m enumC6458m;
        C6928a c6928a9;
        float f9;
        C6928a c6928a10;
        C6928a c6928a11;
        float f10;
        C6928a c6928a12;
        boolean z9;
        C7735n c7735n = C7735n.f31624m;
        c5155q.m8509a0(1408290209);
        if ((i8 & 6) == 0) {
            i10 = i8 | (c5155q.m8520g(c7735n) ? 4 : 2);
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(interfaceC5044e) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8524i(c6928a2) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8524i(c6928a3) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i10 |= c5155q.m8524i(c6928a4) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i10 |= c5155q.m8524i(c6928a5) ? 1048576 : 524288;
        }
        if ((12582912 & i8) == 0) {
            i10 |= c5155q.m8524i(c6928a6) ? 8388608 : 4194304;
        }
        if ((100663296 & i8) == 0) {
            i10 |= c5155q.m8522h(z8) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i10 |= c5155q.m8514d(f8) ? 536870912 : 268435456;
        }
        if ((i9 & 6) == 0) {
            i11 = i9 | (c5155q.m8524i(interfaceC5042c) ? 4 : 2);
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8524i(c6928a7) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q.m8524i(c6928a8) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            c0253r02 = c0253r0;
            i11 |= c5155q.m8520g(c0253r02) ? 2048 : 1024;
        } else {
            c0253r02 = c0253r0;
        }
        int i12 = i11;
        if ((i10 & 306783379) == 306783378 && (i12 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c6928a11 = c6928a2;
            c6928a12 = c6928a8;
            c6928a9 = c6928a5;
            f10 = f8;
        } else {
            boolean z10 = ((i12 & 14) == 4) | ((i10 & 234881024) == 67108864) | ((i10 & 1879048192) == 536870912) | ((i12 & 7168) == 2048);
            Object m8497O = c5155q.m8497O();
            if (z10 || m8497O == C5145l.f20694a) {
                m8497O = new C4295R1(interfaceC5042c, z8, f8, c0253r02);
                c5155q.m8525i0(m8497O);
            }
            C4295R1 c4295r1 = (C4295R1) m8497O;
            EnumC6458m enumC6458m2 = (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l);
            int i13 = c5155q.f20740P;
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
            AbstractC5157r.m8579d0(c1386i, c5155q, c4295r1);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q, i13, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            c6928a7.mo3i(c5155q, Integer.valueOf((i12 >> 3) & 14));
            c5155q.m8506Y(250370369);
            C7730i c7730i = C7723b.f31603q;
            if (c6928a3 != null) {
                InterfaceC7738q mo483j = AbstractC6100a.m10274c(c7735n, "Leading").mo483j(AbstractC4610W.f17887i);
                InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                int i14 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, mo483j);
                c5155q.m8513c0();
                enumC6458m = enumC6458m2;
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                    AbstractC10303E.m16437A(i14, c5155q, i14, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                AbstractC0203L.m521v((i10 >> 12) & 14, c5155q, c6928a3, true);
            } else {
                enumC6458m = enumC6458m2;
            }
            ?? r15 = 0;
            c5155q.m8536q(false);
            c5155q.m8506Y(250379492);
            if (c6928a4 != null) {
                InterfaceC7738q mo483j2 = AbstractC6100a.m10274c(c7735n, "Trailing").mo483j(AbstractC4610W.f17887i);
                InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
                int i15 = c5155q.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, mo483j2);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e2);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                    AbstractC10303E.m16437A(i15, c5155q, i15, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
                AbstractC0203L.m521v((i10 >> 15) & 14, c5155q, c6928a4, true);
                r15 = 0;
            }
            c5155q.m8536q(r15);
            EnumC6458m enumC6458m3 = enumC6458m;
            float m10195f = AbstractC6075a.m10195f(c0253r02, enumC6458m3);
            float m10194e = AbstractC6075a.m10194e(c0253r02, enumC6458m3);
            if (c6928a3 != null) {
                m10195f -= AbstractC4610W.f17881c;
                float f11 = (float) r15;
                if (m10195f < f11) {
                    m10195f = f11;
                }
            }
            float f12 = m10195f;
            if (c6928a4 != null) {
                m10194e -= AbstractC4610W.f17881c;
                float f13 = 0;
                if (m10194e < f13) {
                    m10194e = f13;
                }
            }
            c5155q.m8506Y(250410106);
            C7730i c7730i2 = C7723b.f31599m;
            if (c6928a5 != null) {
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10228s(AbstractC6079e.m10218i(AbstractC6100a.m10274c(c7735n, "Prefix"), AbstractC4610W.f17884f, 0.0f, 2)), f12, 0.0f, AbstractC4610W.f17883e, 0.0f, 10);
                InterfaceC0997J m587e3 = AbstractC0254s.m587e(c7730i2, false);
                int i16 = c5155q.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10201l);
                c5155q.m8513c0();
                f9 = m10194e;
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e3);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n4);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i16))) {
                    AbstractC10303E.m16437A(i16, c5155q, i16, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c4);
                c6928a9 = c6928a5;
                AbstractC0203L.m521v((i10 >> 18) & 14, c5155q, c6928a9, true);
            } else {
                c6928a9 = c6928a5;
                f9 = m10194e;
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(250422072);
            if (c6928a6 != null) {
                InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(AbstractC6079e.m10228s(AbstractC6079e.m10218i(AbstractC6100a.m10274c(c7735n, "Suffix"), AbstractC4610W.f17884f, 0.0f, 2)), AbstractC4610W.f17883e, 0.0f, f9, 0.0f, 10);
                InterfaceC0997J m587e4 = AbstractC0254s.m587e(c7730i2, false);
                int i17 = c5155q.f20740P;
                InterfaceC5142j0 m8533n5 = c5155q.m8533n();
                InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q, m10201l2);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e4);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n5);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i17))) {
                    AbstractC10303E.m16437A(i17, c5155q, i17, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c5);
                c6928a10 = c6928a6;
                AbstractC0203L.m521v((i10 >> 21) & 14, c5155q, c6928a10, true);
            } else {
                c6928a10 = c6928a6;
            }
            c5155q.m8536q(false);
            float f14 = AbstractC4610W.f17884f;
            InterfaceC7738q m10201l3 = AbstractC6075a.m10201l(AbstractC6079e.m10228s(AbstractC6079e.m10218i(c7735n, f14, 0.0f, 2)), c6928a9 == null ? f12 : 0, 0.0f, c6928a10 == null ? f9 : 0, 0.0f, 10);
            c5155q.m8506Y(250444361);
            if (c6928a != null) {
                c6928a.mo360e(AbstractC6100a.m10274c(c7735n, "Hint").mo483j(m10201l3), c5155q, Integer.valueOf((i10 >> 3) & 112));
            }
            c5155q.m8536q(false);
            InterfaceC7738q mo483j3 = AbstractC6100a.m10274c(c7735n, "TextField").mo483j(m10201l3);
            InterfaceC0997J m587e5 = AbstractC0254s.m587e(c7730i2, true);
            int i18 = c5155q.f20740P;
            InterfaceC5142j0 m8533n6 = c5155q.m8533n();
            InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q, mo483j3);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e5);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n6);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i18))) {
                AbstractC10303E.m16437A(i18, c5155q, i18, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c6);
            interfaceC5044e.mo3i(c5155q, Integer.valueOf((i10 >> 3) & 14));
            c5155q.m8536q(true);
            c5155q.m8506Y(250455481);
            if (c6928a2 != null) {
                f10 = f8;
                InterfaceC7738q m10274c = AbstractC6100a.m10274c(AbstractC6079e.m10228s(AbstractC6079e.m10218i(c7735n, AbstractC3489c.m6458f0(f14, AbstractC4610W.f17885g, f10), 0.0f, 2)), "Label");
                InterfaceC0997J m587e6 = AbstractC0254s.m587e(c7730i2, false);
                int i19 = c5155q.f20740P;
                InterfaceC5142j0 m8533n7 = c5155q.m8533n();
                InterfaceC7738q m13360c7 = AbstractC7739r.m13360c(c5155q, m10274c);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e6);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n7);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i19))) {
                    AbstractC10303E.m16437A(i19, c5155q, i19, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c7);
                c6928a11 = c6928a2;
                AbstractC0203L.m521v((i10 >> 9) & 14, c5155q, c6928a11, true);
            } else {
                c6928a11 = c6928a2;
                f10 = f8;
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(250473414);
            if (c6928a8 != null) {
                InterfaceC7738q m10228s = AbstractC6079e.m10228s(AbstractC6079e.m10218i(AbstractC6100a.m10274c(c7735n, "Supporting"), AbstractC4610W.f17886h, 0.0f, 2));
                float f15 = AbstractC4610W.f17880b;
                InterfaceC7738q m10196g = AbstractC6075a.m10196g(m10228s, new C0253r0(f15, AbstractC4610W.f17882d, f15, 0));
                InterfaceC0997J m587e7 = AbstractC0254s.m587e(c7730i2, false);
                int i20 = c5155q.f20740P;
                InterfaceC5142j0 m8533n8 = c5155q.m8533n();
                InterfaceC7738q m13360c8 = AbstractC7739r.m13360c(c5155q, m10196g);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e7);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n8);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i20))) {
                    AbstractC10303E.m16437A(i20, c5155q, i20, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c8);
                c6928a12 = c6928a8;
                z9 = true;
                AbstractC0203L.m521v((i12 >> 6) & 14, c5155q, c6928a12, true);
            } else {
                c6928a12 = c6928a8;
                z9 = true;
            }
            c5155q.m8536q(false);
            c5155q.m8536q(z9);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4280N1(interfaceC5044e, c6928a, c6928a11, c6928a3, c6928a4, c6928a9, c6928a6, z8, f10, interfaceC5042c, c6928a7, c6928a12, c0253r02, i8, i9);
        }
    }

    /* renamed from: c */
    public static final int m7429c(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, float f8, long j8, float f9, C0253r0 c0253r0) {
        int[] iArr = {i14, i10, i11, AbstractC3489c.m6460g0(f8, i13, 0)};
        for (int i16 = 0; i16 < 4; i16++) {
            i12 = Math.max(i12, iArr[i16]);
        }
        float f10 = c0253r0.f845b * f9;
        return Math.max(C6446a.m11062i(j8), Math.max(i8, Math.max(i9, AbstractC5779a.m9570M(AbstractC3489c.m6458f0(f10, Math.max(f10, i13 / 2.0f), f8) + i12 + (c0253r0.f847d * f9)))) + i15);
    }

    /* renamed from: d */
    public static final int m7430d(int i8, int i9, int i10, int i11, int i12, int i13, int i14, float f8, long j8, float f9, C0253r0 c0253r0) {
        int i15 = i10 + i11;
        int max = Math.max(i12 + i15, Math.max(i14 + i15, AbstractC3489c.m6460g0(f8, i13, 0))) + i8 + i9;
        EnumC6458m enumC6458m = EnumC6458m.f25999m;
        return Math.max(max, Math.max(AbstractC5779a.m9570M((i13 + ((c0253r0.mo565b(enumC6458m) + c0253r0.mo567d(enumC6458m)) * f9)) * f8), C6446a.m11063j(j8)));
    }

    /* renamed from: e */
    public static final int m7431e(boolean z8, int i8, int i9, AbstractC1007U abstractC1007U, AbstractC1007U abstractC1007U2) {
        if (z8) {
            i9 = Math.round((1 + 0.0f) * ((i8 - abstractC1007U2.f3639n) / 2.0f));
        }
        float f8 = AbstractC4610W.f17880b;
        return Math.max(i9, (abstractC1007U != null ? abstractC1007U.f3639n : 0) / 2);
    }
}

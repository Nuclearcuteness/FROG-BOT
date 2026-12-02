package p078J;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p000A.C0013n;
import p004A3.C0137k;
import p004A3.C0139m;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p189W0.C5176B;
import p189W0.C5185K;
import p189W0.C5199m;
import p189W0.C5200n;
import p189W0.C5201o;
import p189W0.InterfaceC5186L;
import p198X0.C5608b;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p359p0.C10525d0;

/* renamed from: J.j */
/* loaded from: classes3.dex */
public abstract class AbstractC1863j {
    static {
        float f8 = 40;
        AbstractC3488b.m6390d(f8, f8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x02a3, code lost:
    
        if (r5 == r3) goto L186;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m3925a(String str, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, boolean z8, C3617M c3617m, C1858g0 c1858g0, C1856f0 c1856f0, boolean z9, int i8, int i9, InterfaceC5186L interfaceC5186L, C1859h c1859h, C0013n c0013n, C10525d0 c10525d0, C6928a c6928a, C5155q c5155q, int i10, int i11, int i12) {
        int i13;
        boolean z10;
        int i14;
        C1858g0 c1858g02;
        int i15;
        C1856f0 c1856f02;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Object obj;
        int i25;
        int i26;
        C1859h c1859h2;
        C6928a c6928a2;
        int i27;
        int i28;
        C1856f0 c1856f03;
        C0013n c0013n2;
        boolean z11;
        InterfaceC5186L interfaceC5186L2;
        int i29;
        C1858g0 c1858g03;
        Object m8497O;
        Object obj2;
        C5112U c5112u;
        boolean m8520g;
        Object obj3;
        boolean z12;
        Object m8497O2;
        int i30;
        boolean m8520g2;
        Object m8497O3;
        C1858g0 c1858g04;
        InterfaceC5186L interfaceC5186L3;
        C1859h c1859h3;
        C0013n c0013n3;
        C1856f0 c1856f04;
        boolean z13;
        C6928a c6928a3;
        int i31;
        int i32;
        C5154p0 m8541v;
        int i33;
        c5155q.m8509a0(945255183);
        if ((i10 & 6) == 0) {
            i13 = (c5155q.m8520g(str) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i13 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        int i34 = i12 & 8;
        if (i34 != 0) {
            i13 |= 3072;
        } else if ((i10 & 3072) == 0) {
            z10 = z8;
            i13 |= c5155q.m8522h(z10) ? 2048 : 1024;
            if ((i12 & 16) == 0) {
                i13 |= 24576;
            } else if ((i10 & 24576) == 0) {
                i13 |= c5155q.m8522h(false) ? 16384 : 8192;
            }
            if ((i10 & 196608) == 0) {
                i13 |= c5155q.m8520g(c3617m) ? 131072 : 65536;
            }
            i14 = i12 & 64;
            if (i14 == 0) {
                i13 |= 1572864;
                c1858g02 = c1858g0;
            } else {
                c1858g02 = c1858g0;
                if ((i10 & 1572864) == 0) {
                    i13 |= c5155q.m8520g(c1858g02) ? 1048576 : 524288;
                }
            }
            i15 = i12 & 128;
            if (i15 == 0) {
                i13 |= 12582912;
                c1856f02 = c1856f0;
            } else {
                c1856f02 = c1856f0;
                if ((i10 & 12582912) == 0) {
                    i13 |= c5155q.m8520g(c1856f02) ? 8388608 : 4194304;
                }
            }
            if ((i10 & 100663296) == 0) {
                i13 |= c5155q.m8522h(z9) ? 67108864 : 33554432;
            }
            if ((i10 & 805306368) != 0) {
                if ((i12 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
                    i16 = i8;
                    if (c5155q.m8516e(i16)) {
                        i33 = 536870912;
                        i13 |= i33;
                    }
                } else {
                    i16 = i8;
                }
                i33 = 268435456;
                i13 |= i33;
            } else {
                i16 = i8;
            }
            i17 = i13;
            i18 = i12 & 1024;
            if (i18 == 0) {
                i20 = i11 | 6;
                i19 = i18;
            } else {
                i19 = i18;
                i20 = i11 | (c5155q.m8516e(i9) ? 4 : 2);
            }
            i21 = i12 & 2048;
            if (i21 == 0) {
                i23 = i20 | 48;
                i22 = i21;
            } else {
                i22 = i21;
                i23 = i20 | (c5155q.m8520g(interfaceC5186L) ? 32 : 16);
            }
            int i35 = i23;
            int i36 = i35 | 384;
            i24 = i12 & 8192;
            if (i24 == 0) {
                obj = c10525d0;
                i36 = i35 | 3456;
            } else {
                if ((i11 & 3072) == 0) {
                    i36 |= c5155q.m8520g(c0013n) ? 2048 : 1024;
                }
                obj = c10525d0;
            }
            i25 = i36 | (c5155q.m8520g(obj) ? 16384 : 8192);
            i26 = i12 & 32768;
            if (i26 == 0) {
                i25 |= 196608;
            } else if ((i11 & 196608) == 0) {
                i25 |= c5155q.m8524i(c6928a) ? 131072 : 65536;
            }
            if ((i17 & 306783379) != 306783378 && (i25 & 74899) == 74898 && c5155q.m8487E()) {
                c5155q.m8500S();
                i32 = i9;
                interfaceC5186L3 = interfaceC5186L;
                c1859h3 = c1859h;
                c6928a3 = c6928a;
                z13 = z10;
                c1858g04 = c1858g02;
                c1856f04 = c1856f02;
                c0013n3 = c0013n;
                i31 = i16;
            } else {
                c5155q.m8502U();
                if ((i10 & 1) != 0 || c5155q.m8485C()) {
                    boolean z14 = i34 == 0 ? true : z8;
                    C1858g0 c1858g05 = i14 == 0 ? C1858g0.f6627c : c1858g02;
                    if (i15 != 0) {
                        c1856f02 = C1856f0.f6623c;
                    }
                    if ((i12 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
                        i16 = z9 ? 1 : Integer.MAX_VALUE;
                        i17 &= -1879048193;
                    }
                    int i37 = i19 == 0 ? 1 : i9;
                    InterfaceC5186L interfaceC5186L4 = i22 == 0 ? C5185K.f20900a : interfaceC5186L;
                    c1859h2 = C1859h.f6630o;
                    C0013n c0013n4 = i24 == 0 ? null : c0013n;
                    if (i26 == 0) {
                        i27 = i16;
                        i28 = i37;
                        c6928a2 = AbstractC1875p.f6740a;
                        c0013n2 = c0013n4;
                        c1856f03 = c1856f02;
                        interfaceC5186L2 = interfaceC5186L4;
                        z11 = z14;
                        c1858g03 = c1858g05;
                        i29 = i17;
                    } else {
                        c6928a2 = c6928a;
                        i27 = i16;
                        i28 = i37;
                        c1856f03 = c1856f02;
                        c0013n2 = c0013n4;
                        z11 = z14;
                        interfaceC5186L2 = interfaceC5186L4;
                        i29 = i17;
                        c1858g03 = c1858g05;
                    }
                } else {
                    c5155q.m8500S();
                    if ((i12 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
                        i29 = i17 & (-1879048193);
                        i28 = i9;
                        interfaceC5186L2 = interfaceC5186L;
                        c1859h2 = c1859h;
                        c0013n2 = c0013n;
                        c6928a2 = c6928a;
                        i27 = i16;
                        c1858g03 = c1858g02;
                        c1856f03 = c1856f02;
                    } else {
                        i28 = i9;
                        interfaceC5186L2 = interfaceC5186L;
                        c1859h2 = c1859h;
                        c0013n2 = c0013n;
                        c6928a2 = c6928a;
                        i27 = i16;
                        c1858g03 = c1858g02;
                        c1856f03 = c1856f02;
                        i29 = i17;
                    }
                    z11 = z8;
                }
                c5155q.m8537r();
                m8497O = c5155q.m8497O();
                obj2 = C5145l.f20694a;
                c5112u = C5112U.f20651r;
                if (m8497O == obj2) {
                    m8497O = AbstractC5157r.m8564S(new C5176B(str, 0L, 6), c5112u);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
                C5176B c5176b = (C5176B) interfaceC5122Z.getValue();
                int i38 = i29;
                C5176B c5176b2 = new C5176B(new C3625f(str, null, 6), c5176b.f20868b, c5176b.f20869c);
                m8520g = c5155q.m8520g(c5176b2);
                Object m8497O4 = c5155q.m8497O();
                if (m8520g) {
                    obj3 = obj2;
                } else {
                    obj3 = obj2;
                }
                m8497O4 = new C0137k(c5176b2, 6, interfaceC5122Z);
                c5155q.m8525i0(m8497O4);
                AbstractC5157r.m8591k((InterfaceC5040a) m8497O4, c5155q);
                z12 = (i38 & 14) != 4;
                m8497O2 = c5155q.m8497O();
                if (!z12 || m8497O2 == obj3) {
                    m8497O2 = AbstractC5157r.m8564S(str, c5112u);
                    c5155q.m8525i0(m8497O2);
                }
                Object obj4 = (InterfaceC5122Z) m8497O2;
                c1858g03.getClass();
                Object obj5 = obj3;
                i30 = c1858g03.f6628a;
                C5201o c5201o = new C5201o(i30);
                if (i30 == -1) {
                    c5201o = null;
                }
                int i39 = c5201o == null ? c5201o.f20947a : 0;
                int i40 = c1858g03.f6629b;
                C5199m c5199m = i40 != -1 ? null : new C5199m(i40);
                C5200n c5200n = new C5200n(z9, i39, true, 1, c5199m == null ? c5199m.f20939a : 1, C5608b.f22428o);
                boolean z15 = !z9;
                int i41 = i25;
                boolean z16 = z11;
                int i42 = !z9 ? 1 : i28;
                int i43 = !z9 ? 1 : i27;
                m8520g2 = c5155q.m8520g(obj4) | ((i38 & 112) != 32);
                m8497O3 = c5155q.m8497O();
                if (!m8520g2 || m8497O3 == obj5) {
                    m8497O3 = new C0139m(interfaceC5042c, interfaceC5122Z, obj4, 3);
                    c5155q.m8525i0(m8497O3);
                }
                int i44 = i41 << 9;
                int i45 = i43;
                InterfaceC5186L interfaceC5186L5 = interfaceC5186L2;
                C1859h c1859h4 = c1859h2;
                C0013n c0013n5 = c0013n2;
                C1858g0 c1858g06 = c1858g03;
                C1856f0 c1856f05 = c1856f03;
                C6928a c6928a4 = c6928a2;
                AbstractC1852d0.m3899b(c5176b2, (InterfaceC5042c) m8497O3, interfaceC7738q, c3617m, interfaceC5186L5, c1859h4, c0013n5, c10525d0, z15, i45, i42, c5200n, c1856f05, z16, c6928a4, c5155q, (i38 & 896) | ((i38 >> 6) & 7168) | (i44 & 57344) | 196608 | (3670016 & i44) | (i44 & 29360128), (i38 & 57344) | ((i38 >> 15) & 896) | (i38 & 7168) | (i41 & 458752));
                c1858g04 = c1858g06;
                interfaceC5186L3 = interfaceC5186L5;
                c1859h3 = c1859h4;
                c0013n3 = c0013n5;
                c1856f04 = c1856f05;
                z13 = z16;
                c6928a3 = c6928a4;
                i31 = i27;
                i32 = i28;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C1861i(str, interfaceC5042c, interfaceC7738q, z13, c3617m, c1858g04, c1856f04, z9, i31, i32, interfaceC5186L3, c1859h3, c0013n3, c10525d0, c6928a3, i10, i11, i12);
                return;
            }
            return;
        }
        z10 = z8;
        if ((i12 & 16) == 0) {
        }
        if ((i10 & 196608) == 0) {
        }
        i14 = i12 & 64;
        if (i14 == 0) {
        }
        i15 = i12 & 128;
        if (i15 == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) != 0) {
        }
        i17 = i13;
        i18 = i12 & 1024;
        if (i18 == 0) {
        }
        i21 = i12 & 2048;
        if (i21 == 0) {
        }
        int i352 = i23;
        int i362 = i352 | 384;
        i24 = i12 & 8192;
        if (i24 == 0) {
        }
        i25 = i362 | (c5155q.m8520g(obj) ? 16384 : 8192);
        i26 = i12 & 32768;
        if (i26 == 0) {
        }
        if ((i17 & 306783379) != 306783378) {
        }
        c5155q.m8502U();
        if ((i10 & 1) != 0) {
        }
        if (i34 == 0) {
        }
        if (i14 == 0) {
        }
        if (i15 != 0) {
        }
        if ((i12 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
        }
        if (i19 == 0) {
        }
        if (i22 == 0) {
        }
        c1859h2 = C1859h.f6630o;
        if (i24 == 0) {
        }
        if (i26 == 0) {
        }
        c5155q.m8537r();
        m8497O = c5155q.m8497O();
        obj2 = C5145l.f20694a;
        c5112u = C5112U.f20651r;
        if (m8497O == obj2) {
        }
        InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
        C5176B c5176b3 = (C5176B) interfaceC5122Z2.getValue();
        int i382 = i29;
        C5176B c5176b22 = new C5176B(new C3625f(str, null, 6), c5176b3.f20868b, c5176b3.f20869c);
        m8520g = c5155q.m8520g(c5176b22);
        Object m8497O42 = c5155q.m8497O();
        if (m8520g) {
        }
        m8497O42 = new C0137k(c5176b22, 6, interfaceC5122Z2);
        c5155q.m8525i0(m8497O42);
        AbstractC5157r.m8591k((InterfaceC5040a) m8497O42, c5155q);
        if ((i382 & 14) != 4) {
        }
        m8497O2 = c5155q.m8497O();
        if (!z12) {
        }
        m8497O2 = AbstractC5157r.m8564S(str, c5112u);
        c5155q.m8525i0(m8497O2);
        Object obj42 = (InterfaceC5122Z) m8497O2;
        c1858g03.getClass();
        Object obj52 = obj3;
        i30 = c1858g03.f6628a;
        C5201o c5201o2 = new C5201o(i30);
        if (i30 == -1) {
        }
        if (c5201o2 == null) {
        }
        int i402 = c1858g03.f6629b;
        if (i402 != -1) {
        }
        C5200n c5200n2 = new C5200n(z9, i39, true, 1, c5199m == null ? c5199m.f20939a : 1, C5608b.f22428o);
        boolean z152 = !z9;
        int i412 = i25;
        boolean z162 = z11;
        if (!z9) {
        }
        if (!z9) {
        }
        m8520g2 = c5155q.m8520g(obj42) | ((i382 & 112) != 32);
        m8497O3 = c5155q.m8497O();
        if (!m8520g2) {
        }
        m8497O3 = new C0139m(interfaceC5042c, interfaceC5122Z2, obj42, 3);
        c5155q.m8525i0(m8497O3);
        int i442 = i412 << 9;
        int i452 = i43;
        InterfaceC5186L interfaceC5186L52 = interfaceC5186L2;
        C1859h c1859h42 = c1859h2;
        C0013n c0013n52 = c0013n2;
        C1858g0 c1858g062 = c1858g03;
        C1856f0 c1856f052 = c1856f03;
        C6928a c6928a42 = c6928a2;
        AbstractC1852d0.m3899b(c5176b22, (InterfaceC5042c) m8497O3, interfaceC7738q, c3617m, interfaceC5186L52, c1859h42, c0013n52, c10525d0, z152, i452, i42, c5200n2, c1856f052, z162, c6928a42, c5155q, (i382 & 896) | ((i382 >> 6) & 7168) | (i442 & 57344) | 196608 | (3670016 & i442) | (i442 & 29360128), (i382 & 57344) | ((i382 >> 15) & 896) | (i382 & 7168) | (i412 & 458752));
        c1858g04 = c1858g062;
        interfaceC5186L3 = interfaceC5186L52;
        c1859h3 = c1859h42;
        c0013n3 = c0013n52;
        c1856f04 = c1856f052;
        z13 = z162;
        c6928a3 = c6928a42;
        i31 = i27;
        i32 = i28;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }
}

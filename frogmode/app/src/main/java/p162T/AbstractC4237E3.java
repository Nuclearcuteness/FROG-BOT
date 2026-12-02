package p162T;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p017C.C0414n;
import p050F6.C1119A;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p174U3.AbstractC4759u;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5173z;
import p235b1.C6307i;
import p244c1.C6460o;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p359p0.C10548x;

/* renamed from: T.E3 */
/* loaded from: classes.dex */
public abstract class AbstractC4237E3 {

    /* renamed from: a */
    public static final C5173z f15929a = new C5173z(C4375j0.f16827y);

    /* renamed from: a */
    public static final void m7394a(C3617M c3617m, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8) {
        c5155q.m8509a0(-460300127);
        int i9 = (c5155q.m8520g(c3617m) ? 4 : 2) | i8;
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5044e) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C5173z c5173z = f15929a;
            AbstractC5157r.m8572a(c5173z.mo8381a(((C3617M) c5155q.m8530l(c5173z)).m6727d(c3617m)), interfaceC5044e, c5155q, (i9 & 112) | 8);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0414n(c3617m, interfaceC5044e, i8, 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0248  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7395b(String str, InterfaceC7738q interfaceC7738q, long j8, long j9, C4871t c4871t, AbstractC4860i abstractC4860i, long j10, C6307i c6307i, long j11, int i8, boolean z8, int i9, int i10, InterfaceC5042c interfaceC5042c, C3617M c3617m, C5155q c5155q, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        long j12;
        int i17;
        C4871t c4871t2;
        int i18;
        AbstractC4860i abstractC4860i2;
        int i19;
        int i20;
        int i21;
        C6307i c6307i2;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z9;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        InterfaceC7738q interfaceC7738q2;
        long j13;
        long j14;
        long j15;
        int i32;
        int i33;
        int i34;
        InterfaceC5042c interfaceC5042c2;
        C3617M c3617m2;
        long m6725b;
        InterfaceC7738q interfaceC7738q3;
        boolean z10;
        InterfaceC7738q interfaceC7738q4;
        C3617M c3617m3;
        InterfaceC5042c interfaceC5042c3;
        AbstractC4860i abstractC4860i3;
        long j16;
        boolean z11;
        long j17;
        int i35;
        C6307i c6307i3;
        int i36;
        long j18;
        long j19;
        C5154p0 m8541v;
        c5155q.m8509a0(-2055108902);
        if ((i11 & 6) == 0) {
            i14 = (c5155q.m8520g(str) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i37 = i13 & 2;
        if (i37 != 0) {
            i14 |= 48;
        } else if ((i11 & 48) == 0) {
            i14 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= 384;
            } else if ((i11 & 384) == 0) {
                i14 |= c5155q.m8518f(j8) ? 256 : 128;
            }
            i16 = i13 & 8;
            if (i16 == 0) {
                i14 |= 3072;
                j12 = j9;
            } else {
                j12 = j9;
                if ((i11 & 3072) == 0) {
                    i14 |= c5155q.m8518f(j12) ? 2048 : 1024;
                }
            }
            int i38 = i14 | 24576;
            i17 = i13 & 32;
            if (i17 == 0) {
                i38 = 221184 | i14;
            } else if ((i11 & 196608) == 0) {
                c4871t2 = c4871t;
                i38 |= c5155q.m8520g(c4871t2) ? 131072 : 65536;
                i18 = i13 & 64;
                int i39 = 524288;
                if (i18 != 0) {
                    i38 |= 1572864;
                    abstractC4860i2 = abstractC4860i;
                } else {
                    abstractC4860i2 = abstractC4860i;
                    if ((i11 & 1572864) == 0) {
                        i38 |= c5155q.m8520g(abstractC4860i2) ? 1048576 : 524288;
                    }
                }
                i19 = i13 & 128;
                if (i19 != 0) {
                    i38 |= 12582912;
                } else if ((i11 & 12582912) == 0) {
                    i38 |= c5155q.m8518f(j10) ? 8388608 : 4194304;
                }
                i20 = 100663296 | i38;
                i21 = i13 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                if (i21 != 0) {
                    i20 = 905969664 | i38;
                } else if ((805306368 & i11) == 0) {
                    c6307i2 = c6307i;
                    i20 |= c5155q.m8520g(c6307i2) ? 536870912 : 268435456;
                    i22 = i13 & 1024;
                    if (i22 == 0) {
                        i23 = i12 | 6;
                    } else if ((i12 & 6) == 0) {
                        i23 = i12 | (c5155q.m8518f(j11) ? 4 : 2);
                    } else {
                        i23 = i12;
                    }
                    i24 = i13 & 2048;
                    if (i24 == 0) {
                        i23 |= 48;
                        i25 = i24;
                    } else if ((i12 & 48) == 0) {
                        i25 = i24;
                        i23 |= c5155q.m8516e(i8) ? 32 : 16;
                    } else {
                        i25 = i24;
                    }
                    int i40 = i23;
                    i26 = i13 & 4096;
                    if (i26 == 0) {
                        i40 |= 384;
                    } else if ((i12 & 384) == 0) {
                        z9 = z8;
                        i40 |= c5155q.m8522h(z9) ? 256 : 128;
                        i27 = i13 & 8192;
                        if (i27 != 0) {
                            i28 = i40 | 3072;
                        } else {
                            int i41 = i40;
                            if ((i12 & 3072) == 0) {
                                i28 = i41 | (c5155q.m8516e(i9) ? 2048 : 1024);
                            } else {
                                i28 = i41;
                            }
                        }
                        i29 = i13 & 16384;
                        if (i29 != 0) {
                            i30 = i28 | 24576;
                        } else {
                            i30 = i28;
                            if ((i12 & 24576) == 0) {
                                i30 |= c5155q.m8516e(i10) ? 16384 : 8192;
                                i31 = i13 & 32768;
                                if (i31 == 0) {
                                    i30 |= 196608;
                                } else if ((i12 & 196608) == 0) {
                                    i30 |= c5155q.m8524i(interfaceC5042c) ? 131072 : 65536;
                                }
                                if ((i12 & 1572864) == 0) {
                                    if ((i13 & 65536) == 0 && c5155q.m8520g(c3617m)) {
                                        i39 = 1048576;
                                    }
                                    i30 |= i39;
                                }
                                if ((i20 & 306783379) != 306783378 && (i30 & 599187) == 599186 && c5155q.m8487E()) {
                                    c5155q.m8500S();
                                    interfaceC7738q4 = interfaceC7738q;
                                    j16 = j8;
                                    i35 = i8;
                                    i33 = i9;
                                    i36 = i10;
                                    interfaceC5042c3 = interfaceC5042c;
                                    c3617m3 = c3617m;
                                    z11 = z9;
                                    j17 = j12;
                                    abstractC4860i3 = abstractC4860i2;
                                    j18 = j11;
                                    c6307i3 = c6307i2;
                                    j19 = j10;
                                } else {
                                    c5155q.m8502U();
                                    if ((i11 & 1) != 0 || c5155q.m8485C()) {
                                        interfaceC7738q2 = i37 == 0 ? C7735n.f31624m : interfaceC7738q;
                                        j13 = i15 == 0 ? C10548x.f44721i : j8;
                                        if (i16 != 0) {
                                            j12 = C6460o.f26004c;
                                        }
                                        if (i17 != 0) {
                                            c4871t2 = null;
                                        }
                                        if (i18 != 0) {
                                            abstractC4860i2 = null;
                                        }
                                        j14 = i19 == 0 ? C6460o.f26004c : j10;
                                        if (i21 != 0) {
                                            c6307i2 = null;
                                        }
                                        j15 = i22 == 0 ? C6460o.f26004c : j11;
                                        i32 = i25 == 0 ? 1 : i8;
                                        if (i26 != 0) {
                                            z9 = true;
                                        }
                                        i33 = i27 == 0 ? Integer.MAX_VALUE : i9;
                                        i34 = i29 == 0 ? i10 : 1;
                                        interfaceC5042c2 = i31 == 0 ? interfaceC5042c : null;
                                        if ((i13 & 65536) != 0) {
                                            c3617m2 = (C3617M) c5155q.m8530l(f15929a);
                                            i30 &= -3670017;
                                            c5155q.m8537r();
                                            c5155q.m8506Y(-1827892941);
                                            if (j13 != 16) {
                                                interfaceC7738q3 = interfaceC7738q2;
                                                m6725b = j13;
                                                z10 = false;
                                            } else {
                                                c5155q.m8506Y(-1827892168);
                                                m6725b = c3617m2.m6725b();
                                                if (m6725b != 16) {
                                                    interfaceC7738q3 = interfaceC7738q2;
                                                } else {
                                                    interfaceC7738q3 = interfaceC7738q2;
                                                    m6725b = ((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a;
                                                }
                                                z10 = false;
                                                c5155q.m8536q(false);
                                            }
                                            c5155q.m8536q(z10);
                                            int i42 = (i20 & 126) | ((i30 >> 6) & 7168);
                                            int i43 = i30 << 9;
                                            InterfaceC7738q interfaceC7738q5 = interfaceC7738q3;
                                            AbstractC4759u.m7887e(str, interfaceC7738q5, C3617M.m6724e(c3617m2, m6725b, j12, c4871t2, abstractC4860i2, j14, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), interfaceC5042c2, i32, z9, i33, i34, c5155q, i42 | (i43 & 57344) | (i43 & 458752) | (i43 & 3670016) | (i43 & 29360128), 256);
                                            interfaceC7738q4 = interfaceC7738q5;
                                            c3617m3 = c3617m2;
                                            interfaceC5042c3 = interfaceC5042c2;
                                            abstractC4860i3 = abstractC4860i2;
                                            j16 = j13;
                                            long j20 = j15;
                                            z11 = z9;
                                            j17 = j12;
                                            i35 = i32;
                                            c6307i3 = c6307i2;
                                            i36 = i34;
                                            j18 = j20;
                                            j19 = j14;
                                        }
                                    } else {
                                        c5155q.m8500S();
                                        if ((i13 & 65536) != 0) {
                                            i30 &= -3670017;
                                        }
                                        interfaceC7738q2 = interfaceC7738q;
                                        j13 = j8;
                                        j14 = j10;
                                        j15 = j11;
                                        i32 = i8;
                                        i33 = i9;
                                        i34 = i10;
                                        interfaceC5042c2 = interfaceC5042c;
                                    }
                                    c3617m2 = c3617m;
                                    c5155q.m8537r();
                                    c5155q.m8506Y(-1827892941);
                                    if (j13 != 16) {
                                    }
                                    c5155q.m8536q(z10);
                                    int i422 = (i20 & 126) | ((i30 >> 6) & 7168);
                                    int i432 = i30 << 9;
                                    InterfaceC7738q interfaceC7738q52 = interfaceC7738q3;
                                    AbstractC4759u.m7887e(str, interfaceC7738q52, C3617M.m6724e(c3617m2, m6725b, j12, c4871t2, abstractC4860i2, j14, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), interfaceC5042c2, i32, z9, i33, i34, c5155q, i422 | (i432 & 57344) | (i432 & 458752) | (i432 & 3670016) | (i432 & 29360128), 256);
                                    interfaceC7738q4 = interfaceC7738q52;
                                    c3617m3 = c3617m2;
                                    interfaceC5042c3 = interfaceC5042c2;
                                    abstractC4860i3 = abstractC4860i2;
                                    j16 = j13;
                                    long j202 = j15;
                                    z11 = z9;
                                    j17 = j12;
                                    i35 = i32;
                                    c6307i3 = c6307i2;
                                    i36 = i34;
                                    j18 = j202;
                                    j19 = j14;
                                }
                                m8541v = c5155q.m8541v();
                                if (m8541v == null) {
                                    m8541v.f20721d = new C4227C3(str, interfaceC7738q4, j16, j17, c4871t2, abstractC4860i3, j19, c6307i3, j18, i35, z11, i33, i36, interfaceC5042c3, c3617m3, i11, i12, i13);
                                    return;
                                }
                                return;
                            }
                        }
                        i31 = i13 & 32768;
                        if (i31 == 0) {
                        }
                        if ((i12 & 1572864) == 0) {
                        }
                        if ((i20 & 306783379) != 306783378) {
                        }
                        c5155q.m8502U();
                        if ((i11 & 1) != 0) {
                        }
                        if (i37 == 0) {
                        }
                        if (i15 == 0) {
                        }
                        if (i16 != 0) {
                        }
                        if (i17 != 0) {
                        }
                        if (i18 != 0) {
                        }
                        if (i19 == 0) {
                        }
                        if (i21 != 0) {
                        }
                        if (i22 == 0) {
                        }
                        if (i25 == 0) {
                        }
                        if (i26 != 0) {
                        }
                        if (i27 == 0) {
                        }
                        if (i29 == 0) {
                        }
                        if (i31 == 0) {
                        }
                        if ((i13 & 65536) != 0) {
                        }
                        c3617m2 = c3617m;
                        c5155q.m8537r();
                        c5155q.m8506Y(-1827892941);
                        if (j13 != 16) {
                        }
                        c5155q.m8536q(z10);
                        int i4222 = (i20 & 126) | ((i30 >> 6) & 7168);
                        int i4322 = i30 << 9;
                        InterfaceC7738q interfaceC7738q522 = interfaceC7738q3;
                        AbstractC4759u.m7887e(str, interfaceC7738q522, C3617M.m6724e(c3617m2, m6725b, j12, c4871t2, abstractC4860i2, j14, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), interfaceC5042c2, i32, z9, i33, i34, c5155q, i4222 | (i4322 & 57344) | (i4322 & 458752) | (i4322 & 3670016) | (i4322 & 29360128), 256);
                        interfaceC7738q4 = interfaceC7738q522;
                        c3617m3 = c3617m2;
                        interfaceC5042c3 = interfaceC5042c2;
                        abstractC4860i3 = abstractC4860i2;
                        j16 = j13;
                        long j2022 = j15;
                        z11 = z9;
                        j17 = j12;
                        i35 = i32;
                        c6307i3 = c6307i2;
                        i36 = i34;
                        j18 = j2022;
                        j19 = j14;
                        m8541v = c5155q.m8541v();
                        if (m8541v == null) {
                        }
                    }
                    z9 = z8;
                    i27 = i13 & 8192;
                    if (i27 != 0) {
                    }
                    i29 = i13 & 16384;
                    if (i29 != 0) {
                    }
                    i31 = i13 & 32768;
                    if (i31 == 0) {
                    }
                    if ((i12 & 1572864) == 0) {
                    }
                    if ((i20 & 306783379) != 306783378) {
                    }
                    c5155q.m8502U();
                    if ((i11 & 1) != 0) {
                    }
                    if (i37 == 0) {
                    }
                    if (i15 == 0) {
                    }
                    if (i16 != 0) {
                    }
                    if (i17 != 0) {
                    }
                    if (i18 != 0) {
                    }
                    if (i19 == 0) {
                    }
                    if (i21 != 0) {
                    }
                    if (i22 == 0) {
                    }
                    if (i25 == 0) {
                    }
                    if (i26 != 0) {
                    }
                    if (i27 == 0) {
                    }
                    if (i29 == 0) {
                    }
                    if (i31 == 0) {
                    }
                    if ((i13 & 65536) != 0) {
                    }
                    c3617m2 = c3617m;
                    c5155q.m8537r();
                    c5155q.m8506Y(-1827892941);
                    if (j13 != 16) {
                    }
                    c5155q.m8536q(z10);
                    int i42222 = (i20 & 126) | ((i30 >> 6) & 7168);
                    int i43222 = i30 << 9;
                    InterfaceC7738q interfaceC7738q5222 = interfaceC7738q3;
                    AbstractC4759u.m7887e(str, interfaceC7738q5222, C3617M.m6724e(c3617m2, m6725b, j12, c4871t2, abstractC4860i2, j14, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), interfaceC5042c2, i32, z9, i33, i34, c5155q, i42222 | (i43222 & 57344) | (i43222 & 458752) | (i43222 & 3670016) | (i43222 & 29360128), 256);
                    interfaceC7738q4 = interfaceC7738q5222;
                    c3617m3 = c3617m2;
                    interfaceC5042c3 = interfaceC5042c2;
                    abstractC4860i3 = abstractC4860i2;
                    j16 = j13;
                    long j20222 = j15;
                    z11 = z9;
                    j17 = j12;
                    i35 = i32;
                    c6307i3 = c6307i2;
                    i36 = i34;
                    j18 = j20222;
                    j19 = j14;
                    m8541v = c5155q.m8541v();
                    if (m8541v == null) {
                    }
                }
                c6307i2 = c6307i;
                i22 = i13 & 1024;
                if (i22 == 0) {
                }
                i24 = i13 & 2048;
                if (i24 == 0) {
                }
                int i402 = i23;
                i26 = i13 & 4096;
                if (i26 == 0) {
                }
                z9 = z8;
                i27 = i13 & 8192;
                if (i27 != 0) {
                }
                i29 = i13 & 16384;
                if (i29 != 0) {
                }
                i31 = i13 & 32768;
                if (i31 == 0) {
                }
                if ((i12 & 1572864) == 0) {
                }
                if ((i20 & 306783379) != 306783378) {
                }
                c5155q.m8502U();
                if ((i11 & 1) != 0) {
                }
                if (i37 == 0) {
                }
                if (i15 == 0) {
                }
                if (i16 != 0) {
                }
                if (i17 != 0) {
                }
                if (i18 != 0) {
                }
                if (i19 == 0) {
                }
                if (i21 != 0) {
                }
                if (i22 == 0) {
                }
                if (i25 == 0) {
                }
                if (i26 != 0) {
                }
                if (i27 == 0) {
                }
                if (i29 == 0) {
                }
                if (i31 == 0) {
                }
                if ((i13 & 65536) != 0) {
                }
                c3617m2 = c3617m;
                c5155q.m8537r();
                c5155q.m8506Y(-1827892941);
                if (j13 != 16) {
                }
                c5155q.m8536q(z10);
                int i422222 = (i20 & 126) | ((i30 >> 6) & 7168);
                int i432222 = i30 << 9;
                InterfaceC7738q interfaceC7738q52222 = interfaceC7738q3;
                AbstractC4759u.m7887e(str, interfaceC7738q52222, C3617M.m6724e(c3617m2, m6725b, j12, c4871t2, abstractC4860i2, j14, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), interfaceC5042c2, i32, z9, i33, i34, c5155q, i422222 | (i432222 & 57344) | (i432222 & 458752) | (i432222 & 3670016) | (i432222 & 29360128), 256);
                interfaceC7738q4 = interfaceC7738q52222;
                c3617m3 = c3617m2;
                interfaceC5042c3 = interfaceC5042c2;
                abstractC4860i3 = abstractC4860i2;
                j16 = j13;
                long j202222 = j15;
                z11 = z9;
                j17 = j12;
                i35 = i32;
                c6307i3 = c6307i2;
                i36 = i34;
                j18 = j202222;
                j19 = j14;
                m8541v = c5155q.m8541v();
                if (m8541v == null) {
                }
            }
            c4871t2 = c4871t;
            i18 = i13 & 64;
            int i392 = 524288;
            if (i18 != 0) {
            }
            i19 = i13 & 128;
            if (i19 != 0) {
            }
            i20 = 100663296 | i38;
            i21 = i13 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
            if (i21 != 0) {
            }
            c6307i2 = c6307i;
            i22 = i13 & 1024;
            if (i22 == 0) {
            }
            i24 = i13 & 2048;
            if (i24 == 0) {
            }
            int i4022 = i23;
            i26 = i13 & 4096;
            if (i26 == 0) {
            }
            z9 = z8;
            i27 = i13 & 8192;
            if (i27 != 0) {
            }
            i29 = i13 & 16384;
            if (i29 != 0) {
            }
            i31 = i13 & 32768;
            if (i31 == 0) {
            }
            if ((i12 & 1572864) == 0) {
            }
            if ((i20 & 306783379) != 306783378) {
            }
            c5155q.m8502U();
            if ((i11 & 1) != 0) {
            }
            if (i37 == 0) {
            }
            if (i15 == 0) {
            }
            if (i16 != 0) {
            }
            if (i17 != 0) {
            }
            if (i18 != 0) {
            }
            if (i19 == 0) {
            }
            if (i21 != 0) {
            }
            if (i22 == 0) {
            }
            if (i25 == 0) {
            }
            if (i26 != 0) {
            }
            if (i27 == 0) {
            }
            if (i29 == 0) {
            }
            if (i31 == 0) {
            }
            if ((i13 & 65536) != 0) {
            }
            c3617m2 = c3617m;
            c5155q.m8537r();
            c5155q.m8506Y(-1827892941);
            if (j13 != 16) {
            }
            c5155q.m8536q(z10);
            int i4222222 = (i20 & 126) | ((i30 >> 6) & 7168);
            int i4322222 = i30 << 9;
            InterfaceC7738q interfaceC7738q522222 = interfaceC7738q3;
            AbstractC4759u.m7887e(str, interfaceC7738q522222, C3617M.m6724e(c3617m2, m6725b, j12, c4871t2, abstractC4860i2, j14, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), interfaceC5042c2, i32, z9, i33, i34, c5155q, i4222222 | (i4322222 & 57344) | (i4322222 & 458752) | (i4322222 & 3670016) | (i4322222 & 29360128), 256);
            interfaceC7738q4 = interfaceC7738q522222;
            c3617m3 = c3617m2;
            interfaceC5042c3 = interfaceC5042c2;
            abstractC4860i3 = abstractC4860i2;
            j16 = j13;
            long j2022222 = j15;
            z11 = z9;
            j17 = j12;
            i35 = i32;
            c6307i3 = c6307i2;
            i36 = i34;
            j18 = j2022222;
            j19 = j14;
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
            }
        }
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        i16 = i13 & 8;
        if (i16 == 0) {
        }
        int i382 = i14 | 24576;
        i17 = i13 & 32;
        if (i17 == 0) {
        }
        c4871t2 = c4871t;
        i18 = i13 & 64;
        int i3922 = 524288;
        if (i18 != 0) {
        }
        i19 = i13 & 128;
        if (i19 != 0) {
        }
        i20 = 100663296 | i382;
        i21 = i13 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i21 != 0) {
        }
        c6307i2 = c6307i;
        i22 = i13 & 1024;
        if (i22 == 0) {
        }
        i24 = i13 & 2048;
        if (i24 == 0) {
        }
        int i40222 = i23;
        i26 = i13 & 4096;
        if (i26 == 0) {
        }
        z9 = z8;
        i27 = i13 & 8192;
        if (i27 != 0) {
        }
        i29 = i13 & 16384;
        if (i29 != 0) {
        }
        i31 = i13 & 32768;
        if (i31 == 0) {
        }
        if ((i12 & 1572864) == 0) {
        }
        if ((i20 & 306783379) != 306783378) {
        }
        c5155q.m8502U();
        if ((i11 & 1) != 0) {
        }
        if (i37 == 0) {
        }
        if (i15 == 0) {
        }
        if (i16 != 0) {
        }
        if (i17 != 0) {
        }
        if (i18 != 0) {
        }
        if (i19 == 0) {
        }
        if (i21 != 0) {
        }
        if (i22 == 0) {
        }
        if (i25 == 0) {
        }
        if (i26 != 0) {
        }
        if (i27 == 0) {
        }
        if (i29 == 0) {
        }
        if (i31 == 0) {
        }
        if ((i13 & 65536) != 0) {
        }
        c3617m2 = c3617m;
        c5155q.m8537r();
        c5155q.m8506Y(-1827892941);
        if (j13 != 16) {
        }
        c5155q.m8536q(z10);
        int i42222222 = (i20 & 126) | ((i30 >> 6) & 7168);
        int i43222222 = i30 << 9;
        InterfaceC7738q interfaceC7738q5222222 = interfaceC7738q3;
        AbstractC4759u.m7887e(str, interfaceC7738q5222222, C3617M.m6724e(c3617m2, m6725b, j12, c4871t2, abstractC4860i2, j14, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), interfaceC5042c2, i32, z9, i33, i34, c5155q, i42222222 | (i43222222 & 57344) | (i43222222 & 458752) | (i43222222 & 3670016) | (i43222222 & 29360128), 256);
        interfaceC7738q4 = interfaceC7738q5222222;
        c3617m3 = c3617m2;
        interfaceC5042c3 = interfaceC5042c2;
        abstractC4860i3 = abstractC4860i2;
        j16 = j13;
        long j20222222 = j15;
        z11 = z9;
        j17 = j12;
        i35 = i32;
        c6307i3 = c6307i2;
        i36 = i34;
        j18 = j20222222;
        j19 = j14;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7396c(C3625f c3625f, InterfaceC7738q interfaceC7738q, long j8, long j9, C4871t c4871t, long j10, C6307i c6307i, long j11, int i8, boolean z8, int i9, int i10, C1119A c1119a, C4317X c4317x, C3617M c3617m, C5155q c5155q, int i11, int i12, int i13) {
        int i14;
        long j12;
        int i15;
        C4871t c4871t2;
        int i16;
        long j13;
        int i17;
        C6307i c6307i2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        InterfaceC7738q interfaceC7738q2;
        long j14;
        boolean z9;
        int i25;
        C3617M c3617m2;
        int i26;
        C4317X c4317x2;
        long j15;
        C1119A c1119a2;
        int i27;
        long m6725b;
        int i28;
        boolean z10;
        C3617M c3617m3;
        C1119A c1119a3;
        C4317X c4317x3;
        InterfaceC7738q interfaceC7738q3;
        int i29;
        int i30;
        long j16;
        int i31;
        boolean z11;
        C6307i c6307i3;
        long j17;
        C4871t c4871t3;
        long j18;
        C5154p0 m8541v;
        c5155q.m8509a0(2027001676);
        int i32 = (c5155q.m8520g(c3625f) ? 4 : 2) | i11;
        int i33 = i13 & 2;
        if (i33 != 0) {
            i32 |= 48;
        } else if ((i11 & 48) == 0) {
            i32 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
            i14 = i13 & 4;
            if (i14 == 0) {
                i32 |= 384;
            } else if ((i11 & 384) == 0) {
                j12 = j8;
                i32 |= c5155q.m8518f(j12) ? 256 : 128;
                int i34 = i32 | 27648;
                i15 = i13 & 32;
                if (i15 != 0) {
                    i34 = 224256 | i32;
                } else if ((196608 & i11) == 0) {
                    c4871t2 = c4871t;
                    i34 |= c5155q.m8520g(c4871t2) ? 131072 : 65536;
                    int i35 = i34 | 1572864;
                    i16 = i13 & 128;
                    int i36 = 4194304;
                    if (i16 == 0) {
                        i35 = i34 | 14155776;
                        j13 = j10;
                    } else {
                        j13 = j10;
                        if ((12582912 & i11) == 0) {
                            i35 |= c5155q.m8518f(j13) ? 8388608 : 4194304;
                        }
                    }
                    int i37 = i35 | 100663296;
                    i17 = i13 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    if (i17 == 0) {
                        i18 = i35 | 905969664;
                        c6307i2 = c6307i;
                    } else {
                        c6307i2 = c6307i;
                        i18 = i37 | (c5155q.m8520g(c6307i2) ? 536870912 : 268435456);
                    }
                    int i38 = i12 | 6;
                    i19 = i13 & 2048;
                    if (i19 == 0) {
                        i38 = i12 | 54;
                    } else if ((i12 & 48) == 0) {
                        i38 |= c5155q.m8516e(i8) ? 32 : 16;
                    }
                    int i39 = i38;
                    i20 = i13 & 4096;
                    if (i20 == 0) {
                        i21 = i39 | 384;
                    } else {
                        int i40 = i39;
                        if ((i12 & 384) == 0) {
                            i40 |= c5155q.m8522h(z8) ? 256 : 128;
                        }
                        i21 = i40;
                    }
                    i22 = i13 & 8192;
                    if (i22 == 0) {
                        i23 = i21 | 3072;
                    } else {
                        i23 = i21;
                        if ((i12 & 3072) == 0) {
                            i23 |= c5155q.m8516e(i9) ? 2048 : 1024;
                            int i41 = i23 | 1794048;
                            if ((i13 & 131072) == 0 && c5155q.m8520g(c3617m)) {
                                i36 = 8388608;
                            }
                            i24 = i41 | i36;
                            if ((i18 & 306783379) != 306783378 && (i24 & 4793491) == 4793490 && c5155q.m8487E()) {
                                c5155q.m8500S();
                                interfaceC7738q3 = interfaceC7738q;
                                i29 = i9;
                                i30 = i10;
                                c1119a3 = c1119a;
                                c4317x3 = c4317x;
                                c3617m3 = c3617m;
                                c4871t3 = c4871t2;
                                c6307i3 = c6307i2;
                                j16 = j12;
                                j18 = j9;
                                j17 = j11;
                                i31 = i8;
                                z11 = z8;
                            } else {
                                c5155q.m8502U();
                                if ((i11 & 1) != 0 || c5155q.m8485C()) {
                                    interfaceC7738q2 = i33 != 0 ? C7735n.f31624m : interfaceC7738q;
                                    if (i14 != 0) {
                                        j12 = C10548x.f44721i;
                                    }
                                    j14 = C6460o.f26004c;
                                    if (i15 != 0) {
                                        c4871t2 = null;
                                    }
                                    if (i16 != 0) {
                                        j13 = j14;
                                    }
                                    if (i17 != 0) {
                                        c6307i2 = null;
                                    }
                                    int i42 = i19 != 0 ? 1 : i8;
                                    z9 = i20 != 0 ? true : z8;
                                    i25 = i22 != 0 ? Integer.MAX_VALUE : i9;
                                    C1119A c1119a4 = C1119A.f3913m;
                                    C4317X c4317x4 = C4317X.f16408w;
                                    if ((i13 & 131072) != 0) {
                                        i24 &= -29360129;
                                        c3617m2 = (C3617M) c5155q.m8530l(f15929a);
                                    } else {
                                        c3617m2 = c3617m;
                                    }
                                    i26 = i42;
                                    c4317x2 = c4317x4;
                                    j15 = j14;
                                    c1119a2 = c1119a4;
                                    i27 = 1;
                                } else {
                                    c5155q.m8500S();
                                    if ((i13 & 131072) != 0) {
                                        i24 &= -29360129;
                                    }
                                    interfaceC7738q2 = interfaceC7738q;
                                    j14 = j9;
                                    j15 = j11;
                                    i26 = i8;
                                    z9 = z8;
                                    i25 = i9;
                                    i27 = i10;
                                    c1119a2 = c1119a;
                                    c4317x2 = c4317x;
                                    c3617m2 = c3617m;
                                }
                                c5155q.m8537r();
                                InterfaceC7738q interfaceC7738q4 = interfaceC7738q2;
                                c5155q.m8506Y(-1827697581);
                                if (j12 != 16) {
                                    i28 = i26;
                                    m6725b = j12;
                                    z10 = false;
                                } else {
                                    c5155q.m8506Y(-1827696808);
                                    m6725b = c3617m2.m6725b();
                                    if (m6725b != 16) {
                                        i28 = i26;
                                    } else {
                                        i28 = i26;
                                        m6725b = ((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a;
                                    }
                                    z10 = false;
                                    c5155q.m8536q(false);
                                }
                                c5155q.m8536q(z10);
                                C3617M c3617m4 = c3617m2;
                                int i43 = i24 << 9;
                                int i44 = i28;
                                int i45 = i25;
                                boolean z12 = z9;
                                int i46 = i27;
                                C1119A c1119a5 = c1119a2;
                                C4317X c4317x5 = c4317x2;
                                AbstractC4759u.m7886d(c3625f, interfaceC7738q4, C3617M.m6724e(c3617m4, m6725b, j14, c4871t2, null, j13, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), c4317x5, i44, z12, i45, i46, c1119a5, c5155q, (i18 & 126) | 3072 | (i43 & 57344) | (i43 & 458752) | (i43 & 3670016) | 113246208);
                                c3617m3 = c3617m4;
                                c1119a3 = c1119a2;
                                c4317x3 = c4317x2;
                                interfaceC7738q3 = interfaceC7738q4;
                                i29 = i25;
                                i30 = i27;
                                j16 = j12;
                                i31 = i44;
                                z11 = z9;
                                c6307i3 = c6307i2;
                                j17 = j15;
                                c4871t3 = c4871t2;
                                j18 = j14;
                            }
                            m8541v = c5155q.m8541v();
                            if (m8541v != null) {
                                m8541v.f20721d = new C4232D3(c3625f, interfaceC7738q3, j16, j18, c4871t3, j13, c6307i3, j17, i31, z11, i29, i30, c1119a3, c4317x3, c3617m3, i11, i12, i13);
                                return;
                            }
                            return;
                        }
                    }
                    int i412 = i23 | 1794048;
                    if ((i13 & 131072) == 0) {
                        i36 = 8388608;
                    }
                    i24 = i412 | i36;
                    if ((i18 & 306783379) != 306783378) {
                    }
                    c5155q.m8502U();
                    if ((i11 & 1) != 0) {
                    }
                    if (i33 != 0) {
                    }
                    if (i14 != 0) {
                    }
                    j14 = C6460o.f26004c;
                    if (i15 != 0) {
                    }
                    if (i16 != 0) {
                    }
                    if (i17 != 0) {
                    }
                    if (i19 != 0) {
                    }
                    if (i20 != 0) {
                    }
                    if (i22 != 0) {
                    }
                    C1119A c1119a42 = C1119A.f3913m;
                    C4317X c4317x42 = C4317X.f16408w;
                    if ((i13 & 131072) != 0) {
                    }
                    i26 = i42;
                    c4317x2 = c4317x42;
                    j15 = j14;
                    c1119a2 = c1119a42;
                    i27 = 1;
                    c5155q.m8537r();
                    InterfaceC7738q interfaceC7738q42 = interfaceC7738q2;
                    c5155q.m8506Y(-1827697581);
                    if (j12 != 16) {
                    }
                    c5155q.m8536q(z10);
                    C3617M c3617m42 = c3617m2;
                    int i432 = i24 << 9;
                    int i442 = i28;
                    int i452 = i25;
                    boolean z122 = z9;
                    int i462 = i27;
                    C1119A c1119a52 = c1119a2;
                    C4317X c4317x52 = c4317x2;
                    AbstractC4759u.m7886d(c3625f, interfaceC7738q42, C3617M.m6724e(c3617m42, m6725b, j14, c4871t2, null, j13, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), c4317x52, i442, z122, i452, i462, c1119a52, c5155q, (i18 & 126) | 3072 | (i432 & 57344) | (i432 & 458752) | (i432 & 3670016) | 113246208);
                    c3617m3 = c3617m42;
                    c1119a3 = c1119a2;
                    c4317x3 = c4317x2;
                    interfaceC7738q3 = interfaceC7738q42;
                    i29 = i25;
                    i30 = i27;
                    j16 = j12;
                    i31 = i442;
                    z11 = z9;
                    c6307i3 = c6307i2;
                    j17 = j15;
                    c4871t3 = c4871t2;
                    j18 = j14;
                    m8541v = c5155q.m8541v();
                    if (m8541v != null) {
                    }
                }
                c4871t2 = c4871t;
                int i352 = i34 | 1572864;
                i16 = i13 & 128;
                int i362 = 4194304;
                if (i16 == 0) {
                }
                int i372 = i352 | 100663296;
                i17 = i13 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                if (i17 == 0) {
                }
                int i382 = i12 | 6;
                i19 = i13 & 2048;
                if (i19 == 0) {
                }
                int i392 = i382;
                i20 = i13 & 4096;
                if (i20 == 0) {
                }
                i22 = i13 & 8192;
                if (i22 == 0) {
                }
                int i4122 = i23 | 1794048;
                if ((i13 & 131072) == 0) {
                }
                i24 = i4122 | i362;
                if ((i18 & 306783379) != 306783378) {
                }
                c5155q.m8502U();
                if ((i11 & 1) != 0) {
                }
                if (i33 != 0) {
                }
                if (i14 != 0) {
                }
                j14 = C6460o.f26004c;
                if (i15 != 0) {
                }
                if (i16 != 0) {
                }
                if (i17 != 0) {
                }
                if (i19 != 0) {
                }
                if (i20 != 0) {
                }
                if (i22 != 0) {
                }
                C1119A c1119a422 = C1119A.f3913m;
                C4317X c4317x422 = C4317X.f16408w;
                if ((i13 & 131072) != 0) {
                }
                i26 = i42;
                c4317x2 = c4317x422;
                j15 = j14;
                c1119a2 = c1119a422;
                i27 = 1;
                c5155q.m8537r();
                InterfaceC7738q interfaceC7738q422 = interfaceC7738q2;
                c5155q.m8506Y(-1827697581);
                if (j12 != 16) {
                }
                c5155q.m8536q(z10);
                C3617M c3617m422 = c3617m2;
                int i4322 = i24 << 9;
                int i4422 = i28;
                int i4522 = i25;
                boolean z1222 = z9;
                int i4622 = i27;
                C1119A c1119a522 = c1119a2;
                C4317X c4317x522 = c4317x2;
                AbstractC4759u.m7886d(c3625f, interfaceC7738q422, C3617M.m6724e(c3617m422, m6725b, j14, c4871t2, null, j13, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), c4317x522, i4422, z1222, i4522, i4622, c1119a522, c5155q, (i18 & 126) | 3072 | (i4322 & 57344) | (i4322 & 458752) | (i4322 & 3670016) | 113246208);
                c3617m3 = c3617m422;
                c1119a3 = c1119a2;
                c4317x3 = c4317x2;
                interfaceC7738q3 = interfaceC7738q422;
                i29 = i25;
                i30 = i27;
                j16 = j12;
                i31 = i4422;
                z11 = z9;
                c6307i3 = c6307i2;
                j17 = j15;
                c4871t3 = c4871t2;
                j18 = j14;
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                }
            }
            j12 = j8;
            int i342 = i32 | 27648;
            i15 = i13 & 32;
            if (i15 != 0) {
            }
            c4871t2 = c4871t;
            int i3522 = i342 | 1572864;
            i16 = i13 & 128;
            int i3622 = 4194304;
            if (i16 == 0) {
            }
            int i3722 = i3522 | 100663296;
            i17 = i13 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
            if (i17 == 0) {
            }
            int i3822 = i12 | 6;
            i19 = i13 & 2048;
            if (i19 == 0) {
            }
            int i3922 = i3822;
            i20 = i13 & 4096;
            if (i20 == 0) {
            }
            i22 = i13 & 8192;
            if (i22 == 0) {
            }
            int i41222 = i23 | 1794048;
            if ((i13 & 131072) == 0) {
            }
            i24 = i41222 | i3622;
            if ((i18 & 306783379) != 306783378) {
            }
            c5155q.m8502U();
            if ((i11 & 1) != 0) {
            }
            if (i33 != 0) {
            }
            if (i14 != 0) {
            }
            j14 = C6460o.f26004c;
            if (i15 != 0) {
            }
            if (i16 != 0) {
            }
            if (i17 != 0) {
            }
            if (i19 != 0) {
            }
            if (i20 != 0) {
            }
            if (i22 != 0) {
            }
            C1119A c1119a4222 = C1119A.f3913m;
            C4317X c4317x4222 = C4317X.f16408w;
            if ((i13 & 131072) != 0) {
            }
            i26 = i42;
            c4317x2 = c4317x4222;
            j15 = j14;
            c1119a2 = c1119a4222;
            i27 = 1;
            c5155q.m8537r();
            InterfaceC7738q interfaceC7738q4222 = interfaceC7738q2;
            c5155q.m8506Y(-1827697581);
            if (j12 != 16) {
            }
            c5155q.m8536q(z10);
            C3617M c3617m4222 = c3617m2;
            int i43222 = i24 << 9;
            int i44222 = i28;
            int i45222 = i25;
            boolean z12222 = z9;
            int i46222 = i27;
            C1119A c1119a5222 = c1119a2;
            C4317X c4317x5222 = c4317x2;
            AbstractC4759u.m7886d(c3625f, interfaceC7738q4222, C3617M.m6724e(c3617m4222, m6725b, j14, c4871t2, null, j13, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), c4317x5222, i44222, z12222, i45222, i46222, c1119a5222, c5155q, (i18 & 126) | 3072 | (i43222 & 57344) | (i43222 & 458752) | (i43222 & 3670016) | 113246208);
            c3617m3 = c3617m4222;
            c1119a3 = c1119a2;
            c4317x3 = c4317x2;
            interfaceC7738q3 = interfaceC7738q4222;
            i29 = i25;
            i30 = i27;
            j16 = j12;
            i31 = i44222;
            z11 = z9;
            c6307i3 = c6307i2;
            j17 = j15;
            c4871t3 = c4871t2;
            j18 = j14;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        i14 = i13 & 4;
        if (i14 == 0) {
        }
        j12 = j8;
        int i3422 = i32 | 27648;
        i15 = i13 & 32;
        if (i15 != 0) {
        }
        c4871t2 = c4871t;
        int i35222 = i3422 | 1572864;
        i16 = i13 & 128;
        int i36222 = 4194304;
        if (i16 == 0) {
        }
        int i37222 = i35222 | 100663296;
        i17 = i13 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i17 == 0) {
        }
        int i38222 = i12 | 6;
        i19 = i13 & 2048;
        if (i19 == 0) {
        }
        int i39222 = i38222;
        i20 = i13 & 4096;
        if (i20 == 0) {
        }
        i22 = i13 & 8192;
        if (i22 == 0) {
        }
        int i412222 = i23 | 1794048;
        if ((i13 & 131072) == 0) {
        }
        i24 = i412222 | i36222;
        if ((i18 & 306783379) != 306783378) {
        }
        c5155q.m8502U();
        if ((i11 & 1) != 0) {
        }
        if (i33 != 0) {
        }
        if (i14 != 0) {
        }
        j14 = C6460o.f26004c;
        if (i15 != 0) {
        }
        if (i16 != 0) {
        }
        if (i17 != 0) {
        }
        if (i19 != 0) {
        }
        if (i20 != 0) {
        }
        if (i22 != 0) {
        }
        C1119A c1119a42222 = C1119A.f3913m;
        C4317X c4317x42222 = C4317X.f16408w;
        if ((i13 & 131072) != 0) {
        }
        i26 = i42;
        c4317x2 = c4317x42222;
        j15 = j14;
        c1119a2 = c1119a42222;
        i27 = 1;
        c5155q.m8537r();
        InterfaceC7738q interfaceC7738q42222 = interfaceC7738q2;
        c5155q.m8506Y(-1827697581);
        if (j12 != 16) {
        }
        c5155q.m8536q(z10);
        C3617M c3617m42222 = c3617m2;
        int i432222 = i24 << 9;
        int i442222 = i28;
        int i452222 = i25;
        boolean z122222 = z9;
        int i462222 = i27;
        C1119A c1119a52222 = c1119a2;
        C4317X c4317x52222 = c4317x2;
        AbstractC4759u.m7886d(c3625f, interfaceC7738q42222, C3617M.m6724e(c3617m42222, m6725b, j14, c4871t2, null, j13, c6307i2 != null ? c6307i2.f25490a : Integer.MIN_VALUE, j15, 16609104), c4317x52222, i442222, z122222, i452222, i462222, c1119a52222, c5155q, (i18 & 126) | 3072 | (i432222 & 57344) | (i432222 & 458752) | (i432222 & 3670016) | 113246208);
        c3617m3 = c3617m42222;
        c1119a3 = c1119a2;
        c4317x3 = c4317x2;
        interfaceC7738q3 = interfaceC7738q42222;
        i29 = i25;
        i30 = i27;
        j16 = j12;
        i31 = i442222;
        z11 = z9;
        c6307i3 = c6307i2;
        j17 = j15;
        c4871t3 = c4871t2;
        j18 = j14;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }
}

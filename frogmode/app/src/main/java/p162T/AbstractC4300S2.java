package p162T;

import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.p231ui.layout.AbstractC6100a;
import androidx.compose.p231ui.layout.AbstractC6101b;
import p000A.C0013n;
import p008B.AbstractC0254s;
import p009B0.AbstractC0276G;
import p009B0.C0293j;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p078J.C1817L0;
import p078J.C1866k0;
import p078J.C1893y;
import p112N.C3135i;
import p121O0.AbstractC3225m;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p170U.AbstractC4616c;
import p179V.AbstractC4841v;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p241b7.C6429a;
import p241b7.C6433e;
import p241b7.C6434f;
import p244c1.EnumC6458m;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p415w.C11705y0;
import p432y.AbstractC11977U;
import p432y.EnumC11999d0;

/* renamed from: T.S2 */
/* loaded from: classes3.dex */
public abstract class AbstractC4300S2 {

    /* renamed from: a */
    public static final float f16296a = AbstractC4841v.f19404d;

    /* renamed from: b */
    public static final float f16297b;

    /* renamed from: c */
    public static final long f16298c;

    /* renamed from: d */
    public static final float f16299d;

    /* renamed from: e */
    public static final float f16300e;

    static {
        float f8 = AbstractC4841v.f19403c;
        f16297b = f8;
        f16298c = AbstractC3488b.m6390d(f8, AbstractC4841v.f19402b);
        f16299d = AbstractC4841v.f19401a;
        f16300e = 2;
    }

    /* renamed from: a */
    public static final void m7442a(float f8, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, boolean z8, InterfaceC5040a interfaceC5040a, C4231D2 c4231d2, C0013n c0013n, int i8, C6928a c6928a, C6928a c6928a2, C6429a c6429a, C5155q c5155q, int i9, int i10) {
        int i11;
        C4231D2 c4231d22;
        C0013n c0013n2;
        C6928a c6928a3;
        int i12;
        c5155q.m8509a0(1191170377);
        if ((i9 & 6) == 0) {
            i11 = (c5155q.m8514d(f8) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i11 |= c5155q.m8522h(z8) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i11 |= c5155q.m8524i(interfaceC5040a) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            c4231d22 = c4231d2;
            i11 |= c5155q.m8520g(c4231d22) ? 131072 : 65536;
        } else {
            c4231d22 = c4231d2;
        }
        if ((1572864 & i9) == 0) {
            c0013n2 = c0013n;
            i11 |= c5155q.m8520g(c0013n2) ? 1048576 : 524288;
        } else {
            c0013n2 = c0013n;
        }
        if ((12582912 & i9) == 0) {
            i11 |= c5155q.m8516e(i8) ? 8388608 : 4194304;
        }
        if ((100663296 & i9) == 0) {
            c6928a3 = c6928a;
            i11 |= c5155q.m8524i(c6928a3) ? 67108864 : 33554432;
        } else {
            c6928a3 = c6928a;
        }
        if ((i9 & 805306368) == 0) {
            i11 |= c5155q.m8524i(c6928a2) ? 536870912 : 268435456;
        }
        if ((i10 & 6) == 0) {
            i12 = i10 | (c5155q.m8520g(c6429a) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i11 & 306783379) == 306783378 && (i12 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8502U();
            if ((i9 & 1) != 0 && !c5155q.m8485C()) {
                c5155q.m8500S();
            }
            c5155q.m8537r();
            boolean z9 = ((29360128 & i11) == 8388608) | ((((i12 & 14) ^ 6) > 4 && c5155q.m8520g(c6429a)) || (i12 & 6) == 4);
            Object m8497O = c5155q.m8497O();
            if (z9 || m8497O == C5145l.f20694a) {
                m8497O = new C4312V2(f8, i8, interfaceC5040a, c6429a);
                c5155q.m8525i0(m8497O);
            }
            C4312V2 c4312v2 = (C4312V2) m8497O;
            c4312v2.f16352n = interfaceC5040a;
            c4312v2.f16355q = interfaceC5042c;
            c4312v2.m7450c(f8);
            int i13 = ((i11 >> 3) & 1008) | ((i11 >> 6) & 57344);
            int i14 = i11 >> 9;
            m7444c(c4312v2, interfaceC7738q, z8, null, c0013n2, c6928a3, c6928a2, c5155q, i13 | (458752 & i14) | (i14 & 3670016));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4276M2(f8, interfaceC5042c, interfaceC7738q, z8, interfaceC5040a, c4231d22, c0013n, i8, c6928a, c6928a2, c6429a, i9, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x006d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7443b(float f8, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, boolean z8, C6429a c6429a, int i8, InterfaceC5040a interfaceC5040a, C4231D2 c4231d2, C0013n c0013n, C5155q c5155q, int i9, int i10) {
        boolean z9;
        int i11;
        C6429a c6429a2;
        int i12;
        int i13;
        int i14;
        int i15;
        InterfaceC5040a interfaceC5040a2;
        int i16;
        C4231D2 c4231d22;
        int i17;
        int i18;
        C4231D2 c4231d23;
        Object m8497O;
        InterfaceC5040a interfaceC5040a3;
        C0013n c0013n2;
        int i19;
        boolean z10;
        int i20;
        C4231D2 c4231d24;
        C4231D2 c4231d25;
        C0013n c0013n3;
        int i21;
        InterfaceC5040a interfaceC5040a4;
        boolean z11;
        C5154p0 m8541v;
        c5155q.m8509a0(-202044027);
        int i22 = i9 | (c5155q.m8514d(f8) ? 4 : 2) | (c5155q.m8524i(interfaceC5042c) ? 32 : 16) | (c5155q.m8520g(interfaceC7738q) ? 256 : 128);
        int i23 = i10 & 8;
        if (i23 != 0) {
            i11 = i22 | 3072;
            z9 = z8;
        } else {
            z9 = z8;
            i11 = i22 | (c5155q.m8522h(z9) ? 2048 : 1024);
        }
        if ((i10 & 16) == 0) {
            c6429a2 = c6429a;
            if (c5155q.m8520g(c6429a2)) {
                i12 = 16384;
                int i24 = i11 | i12;
                i13 = 32 & i10;
                if (i13 == 0) {
                    i24 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i14 = i8;
                    i24 |= c5155q.m8516e(i14) ? 131072 : 65536;
                    i15 = i10 & 64;
                    if (i15 != 0) {
                        i16 = i24 | 1572864;
                        interfaceC5040a2 = interfaceC5040a;
                    } else {
                        interfaceC5040a2 = interfaceC5040a;
                        i16 = i24 | (c5155q.m8524i(interfaceC5040a2) ? 1048576 : 524288);
                    }
                    if ((i10 & 128) == 0) {
                        c4231d22 = c4231d2;
                        if (c5155q.m8520g(c4231d22)) {
                            i17 = 8388608;
                            i18 = i16 | i17 | 100663296;
                            if ((i18 & 38347923) == 38347922 || !c5155q.m8487E()) {
                                c5155q.m8502U();
                                if ((i9 & 1) != 0 || c5155q.m8485C()) {
                                    if (i23 != 0) {
                                        z9 = true;
                                    }
                                    if ((i10 & 16) != 0) {
                                        i18 &= -57345;
                                        c6429a2 = new C6429a(0.0f, 1.0f);
                                    }
                                    if (i13 != 0) {
                                        i14 = 0;
                                    }
                                    if (i15 != 0) {
                                        interfaceC5040a2 = null;
                                    }
                                    if ((128 & i10) == 0) {
                                        C4266K2 c4266k2 = C4266K2.f16088a;
                                        c4231d23 = C4266K2.m7407c(c5155q);
                                        i18 &= -29360129;
                                    } else {
                                        c4231d23 = c4231d22;
                                    }
                                    m8497O = c5155q.m8497O();
                                    if (m8497O == C5145l.f20694a) {
                                        m8497O = AbstractC10303E.m16463q(c5155q);
                                    }
                                    interfaceC5040a3 = interfaceC5040a2;
                                    c0013n2 = (C0013n) m8497O;
                                    i19 = i18;
                                    z10 = z9;
                                    i20 = i14;
                                    c4231d24 = c4231d23;
                                } else {
                                    c5155q.m8500S();
                                    if ((i10 & 16) != 0) {
                                        i18 &= -57345;
                                    }
                                    if ((128 & i10) != 0) {
                                        i18 &= -29360129;
                                    }
                                    c0013n2 = c0013n;
                                    interfaceC5040a3 = interfaceC5040a2;
                                    i19 = i18;
                                    i20 = i14;
                                    c4231d24 = c4231d22;
                                    z10 = z9;
                                }
                                c5155q.m8537r();
                                int i25 = i19 >> 6;
                                m7442a(f8, interfaceC5042c, interfaceC7738q, z10, interfaceC5040a3, c4231d24, c0013n2, i20, AbstractC6929b.m12224b(308249025, new C1817L0(c0013n2, c4231d24, z10), c5155q), AbstractC6929b.m12224b(-1843234110, new C3135i(c4231d24, z10), c5155q), c6429a2, c5155q, (i19 & 14) | 905969664 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i25) | (i25 & 458752) | 1572864 | ((i19 << 6) & 29360128), (i19 >> 12) & 14);
                                c4231d25 = c4231d24;
                                c0013n3 = c0013n2;
                                i21 = i20;
                                interfaceC5040a4 = interfaceC5040a3;
                                z11 = z10;
                            } else {
                                c5155q.m8500S();
                                interfaceC5040a4 = interfaceC5040a2;
                                c4231d25 = c4231d22;
                                z11 = z9;
                                i21 = i14;
                                c0013n3 = c0013n;
                            }
                            C6429a c6429a3 = c6429a2;
                            m8541v = c5155q.m8541v();
                            if (m8541v == null) {
                                m8541v.f20721d = new C4271L2(f8, interfaceC5042c, interfaceC7738q, z11, c6429a3, i21, interfaceC5040a4, c4231d25, c0013n3, i9, i10);
                                return;
                            }
                            return;
                        }
                    } else {
                        c4231d22 = c4231d2;
                    }
                    i17 = 4194304;
                    i18 = i16 | i17 | 100663296;
                    if ((i18 & 38347923) == 38347922) {
                    }
                    c5155q.m8502U();
                    if ((i9 & 1) != 0) {
                    }
                    if (i23 != 0) {
                    }
                    if ((i10 & 16) != 0) {
                    }
                    if (i13 != 0) {
                    }
                    if (i15 != 0) {
                    }
                    if ((128 & i10) == 0) {
                    }
                    m8497O = c5155q.m8497O();
                    if (m8497O == C5145l.f20694a) {
                    }
                    interfaceC5040a3 = interfaceC5040a2;
                    c0013n2 = (C0013n) m8497O;
                    i19 = i18;
                    z10 = z9;
                    i20 = i14;
                    c4231d24 = c4231d23;
                    c5155q.m8537r();
                    int i252 = i19 >> 6;
                    m7442a(f8, interfaceC5042c, interfaceC7738q, z10, interfaceC5040a3, c4231d24, c0013n2, i20, AbstractC6929b.m12224b(308249025, new C1817L0(c0013n2, c4231d24, z10), c5155q), AbstractC6929b.m12224b(-1843234110, new C3135i(c4231d24, z10), c5155q), c6429a2, c5155q, (i19 & 14) | 905969664 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i252) | (i252 & 458752) | 1572864 | ((i19 << 6) & 29360128), (i19 >> 12) & 14);
                    c4231d25 = c4231d24;
                    c0013n3 = c0013n2;
                    i21 = i20;
                    interfaceC5040a4 = interfaceC5040a3;
                    z11 = z10;
                    C6429a c6429a32 = c6429a2;
                    m8541v = c5155q.m8541v();
                    if (m8541v == null) {
                    }
                }
                i14 = i8;
                i15 = i10 & 64;
                if (i15 != 0) {
                }
                if ((i10 & 128) == 0) {
                }
                i17 = 4194304;
                i18 = i16 | i17 | 100663296;
                if ((i18 & 38347923) == 38347922) {
                }
                c5155q.m8502U();
                if ((i9 & 1) != 0) {
                }
                if (i23 != 0) {
                }
                if ((i10 & 16) != 0) {
                }
                if (i13 != 0) {
                }
                if (i15 != 0) {
                }
                if ((128 & i10) == 0) {
                }
                m8497O = c5155q.m8497O();
                if (m8497O == C5145l.f20694a) {
                }
                interfaceC5040a3 = interfaceC5040a2;
                c0013n2 = (C0013n) m8497O;
                i19 = i18;
                z10 = z9;
                i20 = i14;
                c4231d24 = c4231d23;
                c5155q.m8537r();
                int i2522 = i19 >> 6;
                m7442a(f8, interfaceC5042c, interfaceC7738q, z10, interfaceC5040a3, c4231d24, c0013n2, i20, AbstractC6929b.m12224b(308249025, new C1817L0(c0013n2, c4231d24, z10), c5155q), AbstractC6929b.m12224b(-1843234110, new C3135i(c4231d24, z10), c5155q), c6429a2, c5155q, (i19 & 14) | 905969664 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i2522) | (i2522 & 458752) | 1572864 | ((i19 << 6) & 29360128), (i19 >> 12) & 14);
                c4231d25 = c4231d24;
                c0013n3 = c0013n2;
                i21 = i20;
                interfaceC5040a4 = interfaceC5040a3;
                z11 = z10;
                C6429a c6429a322 = c6429a2;
                m8541v = c5155q.m8541v();
                if (m8541v == null) {
                }
            }
        } else {
            c6429a2 = c6429a;
        }
        i12 = 8192;
        int i242 = i11 | i12;
        i13 = 32 & i10;
        if (i13 == 0) {
        }
        i14 = i8;
        i15 = i10 & 64;
        if (i15 != 0) {
        }
        if ((i10 & 128) == 0) {
        }
        i17 = 4194304;
        i18 = i16 | i17 | 100663296;
        if ((i18 & 38347923) == 38347922) {
        }
        c5155q.m8502U();
        if ((i9 & 1) != 0) {
        }
        if (i23 != 0) {
        }
        if ((i10 & 16) != 0) {
        }
        if (i13 != 0) {
        }
        if (i15 != 0) {
        }
        if ((128 & i10) == 0) {
        }
        m8497O = c5155q.m8497O();
        if (m8497O == C5145l.f20694a) {
        }
        interfaceC5040a3 = interfaceC5040a2;
        c0013n2 = (C0013n) m8497O;
        i19 = i18;
        z10 = z9;
        i20 = i14;
        c4231d24 = c4231d23;
        c5155q.m8537r();
        int i25222 = i19 >> 6;
        m7442a(f8, interfaceC5042c, interfaceC7738q, z10, interfaceC5040a3, c4231d24, c0013n2, i20, AbstractC6929b.m12224b(308249025, new C1817L0(c0013n2, c4231d24, z10), c5155q), AbstractC6929b.m12224b(-1843234110, new C3135i(c4231d24, z10), c5155q), c6429a2, c5155q, (i19 & 14) | 905969664 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i25222) | (i25222 & 458752) | 1572864 | ((i19 << 6) & 29360128), (i19 >> 12) & 14);
        c4231d25 = c4231d24;
        c0013n3 = c0013n2;
        i21 = i20;
        interfaceC5040a4 = interfaceC5040a3;
        z11 = z10;
        C6429a c6429a3222 = c6429a2;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: c */
    public static final void m7444c(C4312V2 c4312v2, InterfaceC7738q interfaceC7738q, boolean z8, C4231D2 c4231d2, C0013n c0013n, C6928a c6928a, C6928a c6928a2, C5155q c5155q, int i8) {
        int i9;
        int i10;
        C4231D2 m7407c;
        C4231D2 c4231d22;
        c5155q.m8509a0(-1303883986);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c4312v2) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8522h(z8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8520g(c0013n) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i9 |= c5155q.m8524i(c6928a2) ? 1048576 : 524288;
        }
        if ((599187 & i9) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
            c4231d22 = c4231d2;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                C4266K2 c4266k2 = C4266K2.f16088a;
                i10 = i9 & (-7169);
                m7407c = C4266K2.m7407c(c5155q);
            } else {
                c5155q.m8500S();
                i10 = i9 & (-7169);
                m7407c = c4231d2;
            }
            c5155q.m8537r();
            if (c4312v2.f16351m < 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            int i11 = i10 >> 3;
            m7445d(interfaceC7738q, c4312v2, z8, c0013n, c6928a, c6928a2, c5155q, (i10 & 896) | (i11 & 14) | ((i10 << 3) & 112) | (i11 & 7168) | (57344 & i11) | (i11 & 458752));
            c4231d22 = m7407c;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1893y(c4312v2, interfaceC7738q, z8, c4231d22, c0013n, c6928a, c6928a2, i8);
        }
    }

    /* renamed from: d */
    public static final void m7445d(InterfaceC7738q interfaceC7738q, C4312V2 c4312v2, boolean z8, C0013n c0013n, C6928a c6928a, C6928a c6928a2, C5155q c5155q, int i8) {
        int i9;
        InterfaceC7738q interfaceC7738q2;
        boolean z9;
        c5155q.m8509a0(1390990089);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(c4312v2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8522h(z8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(c0013n) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8524i(c6928a2) ? 131072 : 65536;
        }
        int i10 = i9;
        if ((i10 & 74899) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c4312v2.f16358t = c5155q.m8530l(AbstractC1652w0.f5732l) == EnumC6458m.f26000n;
            C7735n c7735n = C7735n.f31624m;
            if (z8) {
                C4296R2 c4296r2 = new C4296R2(c4312v2, null);
                C0293j c0293j = AbstractC0276G.f900a;
                interfaceC7738q2 = new SuspendPointerInputElement(c4312v2, c0013n, null, c4296r2, 4);
            } else {
                interfaceC7738q2 = c7735n;
            }
            EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
            InterfaceC7738q interfaceC7738q3 = interfaceC7738q2;
            boolean z10 = c4312v2.f16358t;
            boolean booleanValue = ((Boolean) c4312v2.f16361w.getValue()).booleanValue();
            boolean m8524i = c5155q.m8524i(c4312v2);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8524i || m8497O == c5112u) {
                m8497O = new C4289P2(c4312v2, null);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC7738q m19202a = AbstractC11977U.m19202a(c7735n, c4312v2, enumC11999d0, z8, c0013n, booleanValue, (InterfaceC5045f) m8497O, z10, 32);
            C5115V0 c5115v0 = AbstractC4244G0.f15954a;
            InterfaceC7738q mo483j = AbstractC3225m.m5612a(AbstractC6079e.m10220k(interfaceC7738q.mo483j(MinimumInteractiveModifier.f24482m), f16297b, f16296a, 0.0f, 0.0f, 12), false, new C4215A1(z8, c4312v2, 1)).mo483j(AbstractC4616c.f17898b);
            float m8386f = c4312v2.f16354p.m8386f();
            C6429a c6429a = c4312v2.f16353o;
            InterfaceC7738q mo483j2 = AbstractC6070f.m10183b(AbstractC3225m.m5612a(mo483j, true, new C11705y0(m8386f, new C6429a(c6429a.f25931a, c6429a.f25932b), c4312v2.f16351m)), z8, c0013n).mo483j(interfaceC7738q3).mo483j(m19202a);
            boolean m8524i2 = c5155q.m8524i(c4312v2);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i2 || m8497O2 == c5112u) {
                m8497O2 = new C1866k0(1, c4312v2);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O2;
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j2);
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
            InterfaceC7738q m10230u = AbstractC6079e.m10230u(AbstractC6100a.m10274c(c7735n, EnumC4236E2.f15926m), C7723b.f31612z, false);
            boolean m8524i3 = c5155q.m8524i(c4312v2);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i3 || m8497O3 == c5112u) {
                z9 = false;
                m8497O3 = new C4281N2(c4312v2, 0);
                c5155q.m8525i0(m8497O3);
            } else {
                z9 = false;
            }
            InterfaceC7738q m10276a = AbstractC6101b.m10276a(m10230u, (InterfaceC5042c) m8497O3);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, z9);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10276a);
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
            int i13 = (i10 >> 3) & 14;
            c6928a.mo360e(c4312v2, c5155q, Integer.valueOf(((i10 >> 9) & 112) | i13));
            c5155q.m8536q(true);
            InterfaceC7738q m10274c = AbstractC6100a.m10274c(c7735n, EnumC4236E2.f15927n);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10274c);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e2);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
            c6928a2.mo360e(c4312v2, c5155q, Integer.valueOf(i13 | ((i10 >> 12) & 112)));
            c5155q.m8536q(true);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4225C1(interfaceC7738q, c4312v2, z8, c0013n, c6928a, c6928a2, i8);
        }
    }

    /* renamed from: e */
    public static final float m7446e(float f8, float[] fArr, float f9, float f10) {
        Float valueOf;
        if (fArr.length == 0) {
            valueOf = null;
        } else {
            float f11 = fArr[0];
            int length = fArr.length - 1;
            if (length == 0) {
                valueOf = Float.valueOf(f11);
            } else {
                float abs = Math.abs(AbstractC3489c.m6458f0(f9, f10, f11) - f8);
                C6433e it = new C6434f(1, length, 1).iterator();
                while (it.f25940o) {
                    float f12 = fArr[it.mo2221a()];
                    float abs2 = Math.abs(AbstractC3489c.m6458f0(f9, f10, f12) - f8);
                    if (Float.compare(abs, abs2) > 0) {
                        f11 = f12;
                        abs = abs2;
                    }
                }
                valueOf = Float.valueOf(f11);
            }
        }
        return valueOf != null ? AbstractC3489c.m6458f0(f9, f10, valueOf.floatValue()) : f8;
    }
}

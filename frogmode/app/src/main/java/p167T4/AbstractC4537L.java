package p167T4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import java.util.Locale;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p109M4.C3010F;
import p109M4.C3012H;
import p109M4.C3014J;
import p109M4.C3018N;
import p109M4.C3020P;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p150R4.C3866b3;
import p150R4.C3943r0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4425t0;
import p162T.C4272L3;
import p162T.C4370i0;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p282g5.AbstractC7502h;
import p282g5.AbstractC7504j;
import p282g5.C7503i;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;

/* renamed from: T4.L */
/* loaded from: classes3.dex */
public abstract class AbstractC4537L {

    /* renamed from: a */
    public static final float f17555a = 12;

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0084  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7583a(final String str, final boolean z8, final InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, String str2, String str3, boolean z9, boolean z10, InterfaceC5044e interfaceC5044e, C5155q c5155q, final int i8, final int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        int i11;
        String str4;
        int i12;
        String str5;
        int i13;
        int i14;
        boolean z11;
        int i15;
        int i16;
        boolean z12;
        int i17;
        int i18;
        int i19;
        final String str6;
        final InterfaceC7738q interfaceC7738q3;
        final InterfaceC5044e interfaceC5044e2;
        final String str7;
        final boolean z13;
        final boolean z14;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(interfaceC5040a, "onSelect");
        c5155q.m8509a0(-1935316610);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        int i20 = i10 | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        int i21 = i9 & 8;
        if (i21 != 0) {
            i11 = i20 | 3072;
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i11 = i20 | (c5155q.m8520g(interfaceC7738q2) ? 2048 : 1024);
        }
        int i22 = i9 & 16;
        if (i22 != 0) {
            i11 |= 24576;
        } else if ((i8 & 24576) == 0) {
            str4 = str2;
            i11 |= c5155q.m8520g(str4) ? 16384 : 8192;
            i12 = i9 & 32;
            if (i12 == 0) {
                i13 = i11 | 196608;
                str5 = str3;
            } else {
                str5 = str3;
                i13 = i11 | (c5155q.m8520g(str5) ? 131072 : 65536);
            }
            i14 = i9 & 64;
            if (i14 == 0) {
                i15 = i13 | 1572864;
                z11 = z9;
            } else {
                z11 = z9;
                i15 = i13 | (c5155q.m8522h(z11) ? 1048576 : 524288);
            }
            int i23 = 12582912 | i15;
            i16 = i9 & 256;
            if (i16 == 0) {
                i23 = 113246208 | i15;
            } else if ((100663296 & i8) == 0) {
                z12 = z10;
                i23 |= c5155q.m8522h(z12) ? 67108864 : 33554432;
                i17 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                if (i17 != 0) {
                    i19 = i23 | 805306368;
                    i18 = i17;
                } else {
                    i18 = i17;
                    i19 = i23 | (c5155q.m8524i(interfaceC5044e) ? 536870912 : 268435456);
                }
                if ((i19 & 306783379) == 306783378 || !c5155q.m8487E()) {
                    if (i21 != 0) {
                        interfaceC7738q2 = C7735n.f31624m;
                    }
                    String str8 = i22 != 0 ? null : str4;
                    String str9 = i12 != 0 ? null : str5;
                    if (i14 != 0) {
                        z11 = true;
                    }
                    boolean z15 = i16 != 0 ? true : z12;
                    InterfaceC5044e interfaceC5044e3 = i18 != 0 ? null : interfaceC5044e;
                    int i24 = i19 >> 9;
                    boolean z16 = z11;
                    m7585c(str, str8, z8, z16, interfaceC5040a, 3, !z15 && z8, interfaceC7738q2, 0L, interfaceC5044e3, AbstractC6929b.m12224b(1534749148, new C3018N(str9, 4), c5155q), AbstractC6929b.m12224b(-1577985413, new C3020P(7, z8), c5155q), c5155q, (i19 & 14) | (i24 & 112) | ((i19 << 3) & 896) | (i24 & 7168) | (57344 & (i19 << 6)) | ((i19 << 12) & 29360128) | (1879048192 & i19), 54, 256);
                    str6 = str8;
                    interfaceC7738q3 = interfaceC7738q2;
                    interfaceC5044e2 = interfaceC5044e3;
                    str7 = str9;
                    z13 = z15;
                    z14 = z16;
                } else {
                    c5155q.m8500S();
                    z13 = z12;
                    interfaceC7738q3 = interfaceC7738q2;
                    str6 = str4;
                    str7 = str5;
                    z14 = z11;
                    interfaceC5044e2 = interfaceC5044e;
                }
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new InterfaceC5044e() { // from class: T4.B
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                            InterfaceC5044e interfaceC5044e4 = interfaceC5044e2;
                            AbstractC4537L.m7583a(str, z8, interfaceC5040a, interfaceC7738q3, str6, str7, z14, z13, interfaceC5044e4, (C5155q) obj, m8587h0, i9);
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            z12 = z10;
            i17 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
            if (i17 != 0) {
            }
            if ((i19 & 306783379) == 306783378) {
            }
            if (i21 != 0) {
            }
            if (i22 != 0) {
            }
            if (i12 != 0) {
            }
            if (i14 != 0) {
            }
            if (i16 != 0) {
            }
            if (i18 != 0) {
            }
            if (z15) {
            }
            int i242 = i19 >> 9;
            boolean z162 = z11;
            m7585c(str, str8, z8, z162, interfaceC5040a, 3, !z15 && z8, interfaceC7738q2, 0L, interfaceC5044e3, AbstractC6929b.m12224b(1534749148, new C3018N(str9, 4), c5155q), AbstractC6929b.m12224b(-1577985413, new C3020P(7, z8), c5155q), c5155q, (i19 & 14) | (i242 & 112) | ((i19 << 3) & 896) | (i242 & 7168) | (57344 & (i19 << 6)) | ((i19 << 12) & 29360128) | (1879048192 & i19), 54, 256);
            str6 = str8;
            interfaceC7738q3 = interfaceC7738q2;
            interfaceC5044e2 = interfaceC5044e3;
            str7 = str9;
            z13 = z15;
            z14 = z162;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        str4 = str2;
        i12 = i9 & 32;
        if (i12 == 0) {
        }
        i14 = i9 & 64;
        if (i14 == 0) {
        }
        int i232 = 12582912 | i15;
        i16 = i9 & 256;
        if (i16 == 0) {
        }
        z12 = z10;
        i17 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i17 != 0) {
        }
        if ((i19 & 306783379) == 306783378) {
        }
        if (i21 != 0) {
        }
        if (i22 != 0) {
        }
        if (i12 != 0) {
        }
        if (i14 != 0) {
        }
        if (i16 != 0) {
        }
        if (i18 != 0) {
        }
        if (z15) {
        }
        int i2422 = i19 >> 9;
        boolean z1622 = z11;
        m7585c(str, str8, z8, z1622, interfaceC5040a, 3, !z15 && z8, interfaceC7738q2, 0L, interfaceC5044e3, AbstractC6929b.m12224b(1534749148, new C3018N(str9, 4), c5155q), AbstractC6929b.m12224b(-1577985413, new C3020P(7, z8), c5155q), c5155q, (i19 & 14) | (i2422 & 112) | ((i19 << 3) & 896) | (i2422 & 7168) | (57344 & (i19 << 6)) | ((i19 << 12) & 29360128) | (1879048192 & i19), 54, 256);
        str6 = str8;
        interfaceC7738q3 = interfaceC7738q2;
        interfaceC5044e2 = interfaceC5044e3;
        str7 = str9;
        z13 = z15;
        z14 = z1622;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: b */
    public static final void m7584b(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str) {
        int i10;
        int i11;
        InterfaceC7738q interfaceC7738q2;
        AbstractC5444k.m9028h(str, "text");
        c5155q.m8509a0(1065762916);
        if ((i8 & 6) == 0) {
            i10 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i10 = i8;
        }
        int i12 = i9 & 2;
        if (i12 != 0) {
            i11 = i10 | 48;
        } else {
            i11 = i10 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16);
        }
        if ((i11 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            InterfaceC7738q interfaceC7738q3 = i12 != 0 ? C7735n.f31624m : interfaceC7738q;
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(interfaceC7738q3, 0.0f, 7, 0.0f, 0.0f, 13), AbstractC7504j.m13023a(c5155q).f30949b, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, i11 & 14, 0, 65528);
            interfaceC7738q2 = interfaceC7738q3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4529D(str, interfaceC7738q2, i8, i9, 0);
        }
    }

    /* renamed from: c */
    public static final void m7585c(final String str, final String str2, final boolean z8, final boolean z9, final InterfaceC5040a interfaceC5040a, final int i8, final boolean z10, final InterfaceC7738q interfaceC7738q, long j8, InterfaceC5044e interfaceC5044e, C6928a c6928a, final C6928a c6928a2, C5155q c5155q, final int i9, final int i10, final int i11) {
        int i12;
        long j9;
        int i13;
        int i14;
        InterfaceC5044e interfaceC5044e2;
        C3679c c3679c;
        long m7593k;
        long j10;
        long j11;
        boolean z11;
        long j12;
        C5155q c5155q2;
        final InterfaceC5044e interfaceC5044e3;
        final C6928a c6928a3;
        final long j13;
        c5155q.m8509a0(398528577);
        if ((i9 & 6) == 0) {
            i12 = (c5155q.m8520g(str) ? 4 : 2) | i9;
        } else {
            i12 = i9;
        }
        if ((i9 & 48) == 0) {
            i12 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i12 |= c5155q.m8522h(z8) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i12 |= c5155q.m8522h(z9) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i12 |= c5155q.m8524i(interfaceC5040a) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            i12 |= c5155q.m8516e(i8) ? 131072 : 65536;
        }
        if ((1572864 & i9) == 0) {
            i12 |= c5155q.m8522h(z10) ? 1048576 : 524288;
        }
        if ((12582912 & i9) == 0) {
            i12 |= c5155q.m8520g(interfaceC7738q) ? 8388608 : 4194304;
        }
        int i15 = i11 & 256;
        if (i15 != 0) {
            i12 |= 100663296;
            j9 = j8;
        } else {
            j9 = j8;
            if ((100663296 & i9) == 0) {
                i12 |= c5155q.m8518f(j9) ? 67108864 : 33554432;
            }
        }
        int i16 = i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i16 != 0) {
            i12 |= 805306368;
        } else if ((i9 & 805306368) == 0) {
            i12 |= c5155q.m8524i(interfaceC5044e) ? 536870912 : 268435456;
        }
        int i17 = i11 & 1024;
        if (i17 != 0) {
            i14 = 54;
            i13 = i17;
        } else if ((i10 & 6) == 0) {
            i13 = i17;
            i14 = i10 | (c5155q.m8524i(c6928a) ? 4 : 2);
        } else {
            i13 = i17;
            i14 = i10;
        }
        if ((i12 & 306783379) == 306783378 && (i14 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC5044e3 = interfaceC5044e;
            c6928a3 = c6928a;
            j13 = j9;
            c5155q2 = c5155q;
        } else {
            long j14 = i15 != 0 ? C10548x.f44721i : j9;
            InterfaceC5044e interfaceC5044e4 = i16 != 0 ? null : interfaceC5044e;
            C6928a c6928a4 = i13 != 0 ? AbstractC4559e.f17677a : c6928a;
            C3679c c3679c2 = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            float f8 = c3679c2.m6847i() ? 52 : 46;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                interfaceC5044e2 = interfaceC5044e4;
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            } else {
                interfaceC5044e2 = interfaceC5044e4;
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            C1522f m3266b = AbstractC1523g.m3266b(f17555a);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                c5155q.m8506Y(733894674);
                m7593k = m7592j(c5155q);
                c5155q.m8536q(false);
                c3679c = c3679c2;
            } else if (z8) {
                c5155q.m8506Y(733895893);
                c3679c = c3679c2;
                m7593k = C10548x.m17061c(0.16f, ((C7503i) c5155q.m8530l(AbstractC7502h.f30947a)).f30956i);
                c5155q.m8536q(false);
            } else {
                c3679c = c3679c2;
                c5155q.m8506Y(733897073);
                m7593k = m7593k(c5155q);
                c5155q.m8536q(false);
            }
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue() && !c3679c.m6847i()) {
                c5155q.m8506Y(733908626);
                j10 = m7591i(c5155q);
                c5155q.m8536q(false);
            } else if (!C10548x.m17062d(j14, C10548x.f44721i)) {
                c5155q.m8506Y(733910571);
                c5155q.m8536q(false);
                j10 = j14;
            } else if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                c5155q.m8506Y(733911538);
                j10 = m7591i(c5155q);
                c5155q.m8536q(false);
            } else if (z8) {
                c5155q.m8506Y(733913029);
                j10 = AbstractC7504j.m13028f(c5155q);
                c5155q.m8536q(false);
            } else if (z9) {
                c5155q.m8506Y(733914086);
                j10 = AbstractC7504j.m13029g(c5155q);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(733915078);
                j10 = AbstractC7504j.m13023a(c5155q).f30949b;
                c5155q.m8536q(false);
            }
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                c5155q.m8506Y(733917044);
                j11 = j14;
                j12 = C10548x.m17061c(0.66f, m7591i(c5155q));
                z11 = false;
            } else {
                j11 = j14;
                z11 = false;
                c5155q.m8506Y(733918118);
                j12 = AbstractC7504j.m13023a(c5155q).f30949b;
            }
            c5155q.m8536q(z11);
            long j15 = j12;
            long j16 = j10;
            InterfaceC7738q m7594l = m7594l(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3682f.m6848a(AbstractC6075a.m10199j(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), 0.0f, 3, 1), ((Boolean) interfaceC5122Z.getValue()).booleanValue() && c3679c.m6847i(), m3266b, AbstractC3682f.f13376f, c5155q, 3072, 0), m3266b), m7593k, m3266b), z10);
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3010F(26, interfaceC5122Z);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m13358a = AbstractC7739r.m13358a(AbstractC6093a.m10258c(m7594l, (InterfaceC5042c) m8497O2), new C4536K(z8, z9, i8, interfaceC5040a));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i18 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m13358a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i18))) {
                AbstractC10303E.m16437A(i18, c5155q, i18, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q2 = c5155q;
            InterfaceC5044e interfaceC5044e5 = interfaceC5044e2;
            C6928a c6928a5 = c6928a4;
            AbstractC5157r.m8572a(AbstractC0203L.m505f(j16, AbstractC4425t0.f17068a), AbstractC6929b.m12224b(1487665159, new C4532G(f8, interfaceC5044e5, c6928a5, c6928a2, z8, str, j16, str2, j15, interfaceC5122Z), c5155q2), c5155q2, 56);
            c5155q2.m8536q(true);
            interfaceC5044e3 = interfaceC5044e5;
            c6928a3 = c6928a5;
            j13 = j11;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: T4.E
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i10);
                    C6928a c6928a6 = c6928a2;
                    int i19 = i11;
                    AbstractC4537L.m7585c(str, str2, z8, z9, interfaceC5040a, i8, z10, interfaceC7738q, j13, interfaceC5044e3, c6928a3, c6928a6, (C5155q) obj, m8587h0, m8587h02, i19);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: d */
    public static final void m7586d(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        AbstractC5444k.m9028h(str, "text");
        c5155q.m8509a0(-2103473147);
        if ((i8 & 6) == 0) {
            i10 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i10 = i8;
        }
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            InterfaceC7738q interfaceC7738q3 = i11 != 0 ? C7735n.f31624m : interfaceC7738q;
            String upperCase = str.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            AbstractC4237E3.m7395b(upperCase, AbstractC6075a.m10201l(interfaceC7738q3, 0.0f, 16, 0.0f, 8, 5), AbstractC7504j.m13023a(c5155q).f30949b, 0L, C4871t.f19471r, null, 0L, null, 0L, 0, false, 0, 0, null, C3617M.m6723a(((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o, 0L, 0L, null, null, AbstractC3488b.m6367H(1.8d), null, null, 0, 0L, null, 16777087), c5155q, 196608, 0, 65496);
            interfaceC7738q2 = interfaceC7738q3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4529D(str, interfaceC7738q2, i8, i9, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0080  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7587e(String str, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, String str2, String str3, boolean z9, boolean z10, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        int i11;
        String str4;
        int i12;
        String str5;
        int i13;
        int i14;
        boolean z11;
        int i15;
        int i16;
        boolean z12;
        Object m8497O;
        String str6;
        boolean z13;
        InterfaceC7738q interfaceC7738q3;
        String str7;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(interfaceC5042c, "onSelectedChange");
        c5155q.m8509a0(1162151667);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i17 = i10 | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128);
        int i18 = i9 & 8;
        if (i18 != 0) {
            i11 = i17 | 3072;
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i11 = i17 | (c5155q.m8520g(interfaceC7738q2) ? 2048 : 1024);
        }
        int i19 = i9 & 16;
        if (i19 != 0) {
            i11 |= 24576;
        } else if ((i8 & 24576) == 0) {
            str4 = str2;
            i11 |= c5155q.m8520g(str4) ? 16384 : 8192;
            i12 = i9 & 32;
            if (i12 == 0) {
                i13 = i11 | 196608;
                str5 = str3;
            } else {
                str5 = str3;
                i13 = i11 | (c5155q.m8520g(str5) ? 131072 : 65536);
            }
            i14 = i9 & 64;
            if (i14 == 0) {
                i15 = i13 | 1572864;
                z11 = z9;
            } else {
                z11 = z9;
                i15 = i13 | (c5155q.m8522h(z11) ? 1048576 : 524288);
            }
            i16 = i9 & 128;
            if (i16 == 0) {
                i15 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                i15 |= c5155q.m8522h(z10) ? 8388608 : 4194304;
            }
            if ((i15 & 4793491) == 4793490 || !c5155q.m8487E()) {
                if (i18 != 0) {
                    interfaceC7738q2 = C7735n.f31624m;
                }
                if (i19 != 0) {
                    str4 = null;
                }
                String str8 = i12 == 0 ? str5 : null;
                if (i14 != 0) {
                    z11 = true;
                }
                boolean z14 = i16 == 0 ? false : z10;
                c5155q.m8506Y(-1633490746);
                z12 = ((i15 & 112) == 32) | ((i15 & 896) != 256);
                m8497O = c5155q.m8497O();
                if (!z12 || m8497O == C5145l.f20694a) {
                    m8497O = new C4528C(interfaceC5042c, z8, 0);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                int i20 = i15 >> 9;
                boolean z15 = z14;
                String str9 = str4;
                boolean z16 = z11;
                InterfaceC7738q interfaceC7738q4 = interfaceC7738q2;
                m7585c(str, str9, z8, z16, (InterfaceC5040a) m8497O, 1, z15, interfaceC7738q4, 0L, null, AbstractC6929b.m12224b(-951154475, new C3018N(str8, 5), c5155q), AbstractC6929b.m12224b(-687457450, new C3020P(8, z8), c5155q), c5155q, (i15 & 14) | (i20 & 112) | ((i15 << 3) & 896) | (i20 & 7168) | (3670016 & (i15 >> 3)) | ((i15 << 12) & 29360128), 54, 768);
                str6 = str9;
                z13 = z15;
                interfaceC7738q3 = interfaceC7738q4;
                str7 = str8;
                z11 = z16;
            } else {
                c5155q.m8500S();
                z13 = z10;
                interfaceC7738q3 = interfaceC7738q2;
                str6 = str4;
                str7 = str5;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3866b3(str, z8, interfaceC5042c, interfaceC7738q3, str6, str7, z11, z13, i8, i9);
                return;
            }
            return;
        }
        str4 = str2;
        i12 = i9 & 32;
        if (i12 == 0) {
        }
        i14 = i9 & 64;
        if (i14 == 0) {
        }
        i16 = i9 & 128;
        if (i16 == 0) {
        }
        if ((i15 & 4793491) == 4793490) {
        }
        if (i18 != 0) {
        }
        if (i19 != 0) {
        }
        if (i12 == 0) {
        }
        if (i14 != 0) {
        }
        if (i16 == 0) {
        }
        c5155q.m8506Y(-1633490746);
        if ((i15 & 896) != 256) {
        }
        z12 = ((i15 & 112) == 32) | ((i15 & 896) != 256);
        m8497O = c5155q.m8497O();
        if (!z12) {
        }
        m8497O = new C4528C(interfaceC5042c, z8, 0);
        c5155q.m8525i0(m8497O);
        c5155q.m8536q(false);
        int i202 = i15 >> 9;
        boolean z152 = z14;
        String str92 = str4;
        boolean z162 = z11;
        InterfaceC7738q interfaceC7738q42 = interfaceC7738q2;
        m7585c(str, str92, z8, z162, (InterfaceC5040a) m8497O, 1, z152, interfaceC7738q42, 0L, null, AbstractC6929b.m12224b(-951154475, new C3018N(str8, 5), c5155q), AbstractC6929b.m12224b(-687457450, new C3020P(8, z8), c5155q), c5155q, (i15 & 14) | (i202 & 112) | ((i15 << 3) & 896) | (i202 & 7168) | (3670016 & (i15 >> 3)) | ((i15 << 12) & 29360128), 54, 768);
        str6 = str92;
        z13 = z152;
        interfaceC7738q3 = interfaceC7738q42;
        str7 = str8;
        z11 = z162;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e4  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7588f(final String str, final boolean z8, final InterfaceC5040a interfaceC5040a, C7735n c7735n, String str2, boolean z9, boolean z10, boolean z11, boolean z12, C11428g c11428g, C5155q c5155q, final int i8, final int i9) {
        int i10;
        final String str3;
        int i11;
        boolean z13;
        int i12;
        boolean z14;
        int i13;
        boolean z15;
        boolean z16;
        int i14;
        int i15;
        C11428g c11428g2;
        int i16;
        boolean z17;
        boolean z18;
        C7735n c7735n2;
        boolean z19;
        final boolean z20;
        final C7735n c7735n3;
        final boolean z21;
        final C11428g c11428g3;
        final boolean z22;
        final boolean z23;
        C5154p0 m8541v;
        int i17;
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(interfaceC5040a, "onSelect");
        c5155q.m8509a0(-729537919);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 256 : 128;
        }
        int i18 = i10 | 3072;
        int i19 = i9 & 16;
        if (i19 != 0) {
            i18 = i10 | 27648;
        } else if ((i8 & 24576) == 0) {
            str3 = str2;
            i18 |= c5155q.m8520g(str3) ? 16384 : 8192;
            i11 = i9 & 32;
            if (i11 == 0) {
                i18 |= 196608;
            } else if ((196608 & i8) == 0) {
                z13 = z9;
                i18 |= c5155q.m8522h(z13) ? 131072 : 65536;
                i12 = i9 & 64;
                if (i12 != 0) {
                    i18 |= 1572864;
                } else if ((1572864 & i8) == 0) {
                    z14 = z10;
                    i18 |= c5155q.m8522h(z14) ? 1048576 : 524288;
                    i13 = i9 & 128;
                    if (i13 == 0) {
                        i18 |= 12582912;
                    } else if ((12582912 & i8) == 0) {
                        z15 = z11;
                        i18 |= c5155q.m8522h(z15) ? 8388608 : 4194304;
                        if ((100663296 & i8) == 0) {
                            if ((i9 & 256) == 0) {
                                z16 = z12;
                                if (c5155q.m8522h(z16)) {
                                    i17 = 67108864;
                                    i18 |= i17;
                                }
                            } else {
                                z16 = z12;
                            }
                            i17 = 33554432;
                            i18 |= i17;
                        } else {
                            z16 = z12;
                        }
                        i14 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                        if (i14 != 0) {
                            i18 |= 805306368;
                        } else if ((i8 & 805306368) == 0) {
                            i15 = i14;
                            i18 |= c5155q.m8520g(c11428g) ? 536870912 : 268435456;
                            if ((i18 & 306783379) == 306783378 || !c5155q.m8487E()) {
                                c5155q.m8502U();
                                if ((i8 & 1) != 0 || c5155q.m8485C()) {
                                    C7735n c7735n4 = C7735n.f31624m;
                                    if (i19 != 0) {
                                        str3 = null;
                                    }
                                    boolean z24 = i11 == 0 ? true : z13;
                                    if (i12 != 0) {
                                        z14 = false;
                                    }
                                    if (i13 != 0) {
                                        z15 = false;
                                    }
                                    if ((i9 & 256) != 0) {
                                        i18 &= -234881025;
                                        z16 = z8;
                                    }
                                    if (i15 == 0) {
                                        i16 = i18;
                                        z17 = z24;
                                        z18 = z15;
                                        c11428g2 = null;
                                    } else {
                                        c11428g2 = c11428g;
                                        i16 = i18;
                                        z17 = z24;
                                        z18 = z15;
                                    }
                                    c7735n2 = c7735n4;
                                    z19 = z14;
                                } else {
                                    c5155q.m8500S();
                                    if ((i9 & 256) != 0) {
                                        i18 &= -234881025;
                                    }
                                    c7735n2 = c7735n;
                                    c11428g2 = c11428g;
                                    z17 = z13;
                                    z19 = z14;
                                    i16 = i18;
                                    z18 = z15;
                                }
                                c5155q.m8537r();
                                long m16895e = (z18 || z8) ? C10548x.f44721i : AbstractC10513V.m16895e(4289232260L);
                                c5155q.m8506Y(-1006238174);
                                C6928a m12224b = c11428g2 != null ? AbstractC6929b.m12224b(-1731268243, new C4533H(z18, z8, z17, c11428g2), c5155q) : null;
                                c5155q.m8536q(false);
                                int i20 = i16 >> 6;
                                boolean z25 = z19;
                                String str4 = str3;
                                C11428g c11428g4 = c11428g2;
                                long j8 = m16895e;
                                boolean z26 = z18;
                                boolean z27 = z16;
                                m7585c(str, str4, z8, z17, interfaceC5040a, 3, z27, c7735n2, j8, m12224b, null, AbstractC6929b.m12224b(-54254556, new C4534I(0, z19, z8), c5155q), c5155q, (i20 & 7168) | (i16 & 14) | ((i16 >> 9) & 112) | ((i16 << 3) & 896) | ((i16 << 6) & 57344) | (3670016 & i20) | ((i16 << 12) & 29360128), 48, 1024);
                                str3 = str4;
                                z20 = z27;
                                c7735n3 = c7735n2;
                                z21 = z26;
                                c11428g3 = c11428g4;
                                z22 = z25;
                                z23 = z17;
                            } else {
                                c5155q.m8500S();
                                c7735n3 = c7735n;
                                c11428g3 = c11428g;
                                z23 = z13;
                                z22 = z14;
                                z21 = z15;
                                z20 = z16;
                            }
                            m8541v = c5155q.m8541v();
                            if (m8541v == null) {
                                m8541v.f20721d = new InterfaceC5044e() { // from class: T4.F
                                    @Override // p186V6.InterfaceC5044e
                                    /* renamed from: i */
                                    public final Object mo3i(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                        C11428g c11428g5 = c11428g3;
                                        AbstractC4537L.m7588f(str, z8, interfaceC5040a, c7735n3, str3, z23, z22, z21, z20, c11428g5, (C5155q) obj, m8587h0, i9);
                                        return C0900B.f3255a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i15 = i14;
                        if ((i18 & 306783379) == 306783378) {
                        }
                        c5155q.m8502U();
                        if ((i8 & 1) != 0) {
                        }
                        C7735n c7735n42 = C7735n.f31624m;
                        if (i19 != 0) {
                        }
                        if (i11 == 0) {
                        }
                        if (i12 != 0) {
                        }
                        if (i13 != 0) {
                        }
                        if ((i9 & 256) != 0) {
                        }
                        if (i15 == 0) {
                        }
                        c7735n2 = c7735n42;
                        z19 = z14;
                        c5155q.m8537r();
                        if (z18) {
                        }
                        c5155q.m8506Y(-1006238174);
                        if (c11428g2 != null) {
                        }
                        c5155q.m8536q(false);
                        int i202 = i16 >> 6;
                        boolean z252 = z19;
                        String str42 = str3;
                        C11428g c11428g42 = c11428g2;
                        long j82 = m16895e;
                        boolean z262 = z18;
                        boolean z272 = z16;
                        m7585c(str, str42, z8, z17, interfaceC5040a, 3, z272, c7735n2, j82, m12224b, null, AbstractC6929b.m12224b(-54254556, new C4534I(0, z19, z8), c5155q), c5155q, (i202 & 7168) | (i16 & 14) | ((i16 >> 9) & 112) | ((i16 << 3) & 896) | ((i16 << 6) & 57344) | (3670016 & i202) | ((i16 << 12) & 29360128), 48, 1024);
                        str3 = str42;
                        z20 = z272;
                        c7735n3 = c7735n2;
                        z21 = z262;
                        c11428g3 = c11428g42;
                        z22 = z252;
                        z23 = z17;
                        m8541v = c5155q.m8541v();
                        if (m8541v == null) {
                        }
                    }
                    z15 = z11;
                    if ((100663296 & i8) == 0) {
                    }
                    i14 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    if (i14 != 0) {
                    }
                    i15 = i14;
                    if ((i18 & 306783379) == 306783378) {
                    }
                    c5155q.m8502U();
                    if ((i8 & 1) != 0) {
                    }
                    C7735n c7735n422 = C7735n.f31624m;
                    if (i19 != 0) {
                    }
                    if (i11 == 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (i13 != 0) {
                    }
                    if ((i9 & 256) != 0) {
                    }
                    if (i15 == 0) {
                    }
                    c7735n2 = c7735n422;
                    z19 = z14;
                    c5155q.m8537r();
                    if (z18) {
                    }
                    c5155q.m8506Y(-1006238174);
                    if (c11428g2 != null) {
                    }
                    c5155q.m8536q(false);
                    int i2022 = i16 >> 6;
                    boolean z2522 = z19;
                    String str422 = str3;
                    C11428g c11428g422 = c11428g2;
                    long j822 = m16895e;
                    boolean z2622 = z18;
                    boolean z2722 = z16;
                    m7585c(str, str422, z8, z17, interfaceC5040a, 3, z2722, c7735n2, j822, m12224b, null, AbstractC6929b.m12224b(-54254556, new C4534I(0, z19, z8), c5155q), c5155q, (i2022 & 7168) | (i16 & 14) | ((i16 >> 9) & 112) | ((i16 << 3) & 896) | ((i16 << 6) & 57344) | (3670016 & i2022) | ((i16 << 12) & 29360128), 48, 1024);
                    str3 = str422;
                    z20 = z2722;
                    c7735n3 = c7735n2;
                    z21 = z2622;
                    c11428g3 = c11428g422;
                    z22 = z2522;
                    z23 = z17;
                    m8541v = c5155q.m8541v();
                    if (m8541v == null) {
                    }
                }
                z14 = z10;
                i13 = i9 & 128;
                if (i13 == 0) {
                }
                z15 = z11;
                if ((100663296 & i8) == 0) {
                }
                i14 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                if (i14 != 0) {
                }
                i15 = i14;
                if ((i18 & 306783379) == 306783378) {
                }
                c5155q.m8502U();
                if ((i8 & 1) != 0) {
                }
                C7735n c7735n4222 = C7735n.f31624m;
                if (i19 != 0) {
                }
                if (i11 == 0) {
                }
                if (i12 != 0) {
                }
                if (i13 != 0) {
                }
                if ((i9 & 256) != 0) {
                }
                if (i15 == 0) {
                }
                c7735n2 = c7735n4222;
                z19 = z14;
                c5155q.m8537r();
                if (z18) {
                }
                c5155q.m8506Y(-1006238174);
                if (c11428g2 != null) {
                }
                c5155q.m8536q(false);
                int i20222 = i16 >> 6;
                boolean z25222 = z19;
                String str4222 = str3;
                C11428g c11428g4222 = c11428g2;
                long j8222 = m16895e;
                boolean z26222 = z18;
                boolean z27222 = z16;
                m7585c(str, str4222, z8, z17, interfaceC5040a, 3, z27222, c7735n2, j8222, m12224b, null, AbstractC6929b.m12224b(-54254556, new C4534I(0, z19, z8), c5155q), c5155q, (i20222 & 7168) | (i16 & 14) | ((i16 >> 9) & 112) | ((i16 << 3) & 896) | ((i16 << 6) & 57344) | (3670016 & i20222) | ((i16 << 12) & 29360128), 48, 1024);
                str3 = str4222;
                z20 = z27222;
                c7735n3 = c7735n2;
                z21 = z26222;
                c11428g3 = c11428g4222;
                z22 = z25222;
                z23 = z17;
                m8541v = c5155q.m8541v();
                if (m8541v == null) {
                }
            }
            z13 = z9;
            i12 = i9 & 64;
            if (i12 != 0) {
            }
            z14 = z10;
            i13 = i9 & 128;
            if (i13 == 0) {
            }
            z15 = z11;
            if ((100663296 & i8) == 0) {
            }
            i14 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
            if (i14 != 0) {
            }
            i15 = i14;
            if ((i18 & 306783379) == 306783378) {
            }
            c5155q.m8502U();
            if ((i8 & 1) != 0) {
            }
            C7735n c7735n42222 = C7735n.f31624m;
            if (i19 != 0) {
            }
            if (i11 == 0) {
            }
            if (i12 != 0) {
            }
            if (i13 != 0) {
            }
            if ((i9 & 256) != 0) {
            }
            if (i15 == 0) {
            }
            c7735n2 = c7735n42222;
            z19 = z14;
            c5155q.m8537r();
            if (z18) {
            }
            c5155q.m8506Y(-1006238174);
            if (c11428g2 != null) {
            }
            c5155q.m8536q(false);
            int i202222 = i16 >> 6;
            boolean z252222 = z19;
            String str42222 = str3;
            C11428g c11428g42222 = c11428g2;
            long j82222 = m16895e;
            boolean z262222 = z18;
            boolean z272222 = z16;
            m7585c(str, str42222, z8, z17, interfaceC5040a, 3, z272222, c7735n2, j82222, m12224b, null, AbstractC6929b.m12224b(-54254556, new C4534I(0, z19, z8), c5155q), c5155q, (i202222 & 7168) | (i16 & 14) | ((i16 >> 9) & 112) | ((i16 << 3) & 896) | ((i16 << 6) & 57344) | (3670016 & i202222) | ((i16 << 12) & 29360128), 48, 1024);
            str3 = str42222;
            z20 = z272222;
            c7735n3 = c7735n2;
            z21 = z262222;
            c11428g3 = c11428g42222;
            z22 = z252222;
            z23 = z17;
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
            }
        }
        str3 = str2;
        i11 = i9 & 32;
        if (i11 == 0) {
        }
        z13 = z9;
        i12 = i9 & 64;
        if (i12 != 0) {
        }
        z14 = z10;
        i13 = i9 & 128;
        if (i13 == 0) {
        }
        z15 = z11;
        if ((100663296 & i8) == 0) {
        }
        i14 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i14 != 0) {
        }
        i15 = i14;
        if ((i18 & 306783379) == 306783378) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        C7735n c7735n422222 = C7735n.f31624m;
        if (i19 != 0) {
        }
        if (i11 == 0) {
        }
        if (i12 != 0) {
        }
        if (i13 != 0) {
        }
        if ((i9 & 256) != 0) {
        }
        if (i15 == 0) {
        }
        c7735n2 = c7735n422222;
        z19 = z14;
        c5155q.m8537r();
        if (z18) {
        }
        c5155q.m8506Y(-1006238174);
        if (c11428g2 != null) {
        }
        c5155q.m8536q(false);
        int i2022222 = i16 >> 6;
        boolean z2522222 = z19;
        String str422222 = str3;
        C11428g c11428g422222 = c11428g2;
        long j822222 = m16895e;
        boolean z2622222 = z18;
        boolean z2722222 = z16;
        m7585c(str, str422222, z8, z17, interfaceC5040a, 3, z2722222, c7735n2, j822222, m12224b, null, AbstractC6929b.m12224b(-54254556, new C4534I(0, z19, z8), c5155q), c5155q, (i2022222 & 7168) | (i16 & 14) | ((i16 >> 9) & 112) | ((i16 << 3) & 896) | ((i16 << 6) & 57344) | (3670016 & i2022222) | ((i16 << 12) & 29360128), 48, 1024);
        str3 = str422222;
        z20 = z2722222;
        c7735n3 = c7735n2;
        z21 = z2622222;
        c11428g3 = c11428g422222;
        z22 = z2522222;
        z23 = z17;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x007d  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7589g(String str, String str2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C7735n c7735n, String str3, String str4, boolean z8, boolean z9, C5155q c5155q, int i8, int i9) {
        int i10;
        String str5;
        int i11;
        String str6;
        int i12;
        boolean z10;
        int i13;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int i17;
        String str7;
        boolean z12;
        String str8;
        boolean z13;
        C7735n c7735n2;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str2, "value");
        AbstractC5444k.m9028h(interfaceC5040a, "onDecrease");
        AbstractC5444k.m9028h(interfaceC5040a2, "onIncrease");
        c5155q2.m8509a0(442825766);
        if ((i8 & 48) == 0) {
            i10 = (c5155q2.m8520g(str2) ? 32 : 16) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q2.m8524i(interfaceC5040a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q2.m8524i(interfaceC5040a2) ? 2048 : 1024;
        }
        int i18 = i10 | 24576;
        int i19 = i9 & 32;
        if (i19 != 0) {
            i18 = 221184 | i10;
        } else if ((196608 & i8) == 0) {
            str5 = str3;
            i18 |= c5155q2.m8520g(str5) ? 131072 : 65536;
            i11 = i9 & 64;
            if (i11 == 0) {
                i18 |= 1572864;
            } else if ((1572864 & i8) == 0) {
                str6 = str4;
                i18 |= c5155q2.m8520g(str6) ? 1048576 : 524288;
                i12 = i9 & 128;
                if (i12 != 0) {
                    i13 = i18 | 12582912;
                    z10 = z8;
                } else {
                    z10 = z8;
                    i13 = i18 | (c5155q2.m8522h(z10) ? 8388608 : 4194304);
                }
                i14 = i9 & 256;
                if (i14 != 0) {
                    i15 = i13 | 100663296;
                    z11 = z9;
                } else {
                    z11 = z9;
                    i15 = i13 | (c5155q2.m8522h(z11) ? 67108864 : 33554432);
                }
                i16 = i15;
                if ((i16 & 38347923) == 38347922 || !c5155q2.m8487E()) {
                    C7735n c7735n3 = C7735n.f31624m;
                    if (i19 != 0) {
                        str5 = "−";
                    }
                    String str9 = i11 != 0 ? "+" : str6;
                    boolean z14 = i12 != 0 ? true : z10;
                    boolean z15 = i14 != 0 ? true : z11;
                    float f8 = 6;
                    InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC6079e.m10218i(AbstractC6079e.m10214e(c7735n3, 1.0f), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6847i() ? 52 : 46, 0.0f, 2), 16, f8, 8, f8);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
                    i17 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10200k);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i17))) {
                        AbstractC10303E.m16437A(i17, c5155q2, i17, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    C5115V0 c5115v0 = AbstractC4277M3.f16205a;
                    C3617M c3617m = ((C4272L3) c5155q2.m8530l(c5115v0)).f16150k;
                    C4871t c4871t = C4871t.f19469p;
                    long m13029g = AbstractC7504j.m13029g(c5155q2);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    AbstractC4237E3.m7395b(str, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), m13029g, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q2, 196614, 0, 65496);
                    int i20 = i16 >> 15;
                    int i21 = i16 >> 3;
                    String str10 = str5;
                    boolean z16 = z14;
                    AbstractC4582z.m7615n((i20 & 14) | (i21 & 112) | ((i16 >> 12) & 7168), 20, interfaceC5040a, c5155q, null, str10, z16, false);
                    AbstractC4237E3.m7395b(str2, AbstractC6075a.m10199j(c7735n3, 10, 0.0f, 2), AbstractC7504j.m13028f(c5155q), 0L, C4871t.f19471r, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16150k, c5155q, (i21 & 14) | 196656, 0, 65496);
                    String str11 = str9;
                    boolean z17 = z15;
                    AbstractC4582z.m7615n(((i16 >> 18) & 14) | ((i16 >> 6) & 112) | (i20 & 7168), 20, interfaceC5040a2, c5155q, null, str11, z17, false);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(true);
                    str7 = str11;
                    z12 = z17;
                    str8 = str10;
                    z13 = z16;
                    c7735n2 = c7735n3;
                } else {
                    c5155q2.m8500S();
                    str8 = str5;
                    str7 = str6;
                    z13 = z10;
                    z12 = z11;
                    c7735n2 = c7735n;
                }
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3012H(str, str2, interfaceC5040a, interfaceC5040a2, c7735n2, str8, str7, z13, z12, i8, i9);
                    return;
                }
                return;
            }
            str6 = str4;
            i12 = i9 & 128;
            if (i12 != 0) {
            }
            i14 = i9 & 256;
            if (i14 != 0) {
            }
            i16 = i15;
            if ((i16 & 38347923) == 38347922) {
            }
            C7735n c7735n32 = C7735n.f31624m;
            if (i19 != 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            if (i14 != 0) {
            }
            float f82 = 6;
            InterfaceC7738q m10200k2 = AbstractC6075a.m10200k(AbstractC6079e.m10218i(AbstractC6079e.m10214e(c7735n32, 1.0f), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6847i() ? 52 : 46, 0.0f, 2), 16, f82, 8, f82);
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            i17 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10200k2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
            C1386i c1386i2 = C1390k.f4896g;
            if (!c5155q2.f20739O) {
            }
            AbstractC10303E.m16437A(i17, c5155q2, i17, c1386i2);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
            C5115V0 c5115v02 = AbstractC4277M3.f16205a;
            C3617M c3617m2 = ((C4272L3) c5155q2.m8530l(c5115v02)).f16150k;
            C4871t c4871t2 = C4871t.f19469p;
            long m13029g2 = AbstractC7504j.m13029g(c5155q2);
            if (1.0f <= 0.0d) {
            }
        }
        str5 = str3;
        i11 = i9 & 64;
        if (i11 == 0) {
        }
        str6 = str4;
        i12 = i9 & 128;
        if (i12 != 0) {
        }
        i14 = i9 & 256;
        if (i14 != 0) {
        }
        i16 = i15;
        if ((i16 & 38347923) == 38347922) {
        }
        C7735n c7735n322 = C7735n.f31624m;
        if (i19 != 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        if (i14 != 0) {
        }
        float f822 = 6;
        InterfaceC7738q m10200k22 = AbstractC6075a.m10200k(AbstractC6079e.m10218i(AbstractC6079e.m10214e(c7735n322, 1.0f), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6847i() ? 52 : 46, 0.0f, 2), 16, f822, 8, f822);
        C0265x0 m589b22 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
        i17 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q2.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q2, m10200k22);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j22 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b22);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n22);
        C1386i c1386i22 = C1390k.f4896g;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i17, c5155q2, i17, c1386i22);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c22);
        C5115V0 c5115v022 = AbstractC4277M3.f16205a;
        C3617M c3617m22 = ((C4272L3) c5155q2.m8530l(c5115v022)).f16150k;
        C4871t c4871t22 = C4871t.f19469p;
        long m13029g22 = AbstractC7504j.m13029g(c5155q2);
        if (1.0f <= 0.0d) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0140  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7590h(List list, Object obj, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C7735n c7735n, boolean z8, C5155q c5155q, int i8, int i9) {
        boolean z9;
        int i10;
        int i11;
        C7735n c7735n2;
        boolean z10;
        float f8;
        long j8;
        long j9;
        long j10;
        C7735n c7735n3;
        boolean z11;
        C5154p0 m8541v;
        Object obj2 = obj;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(list, "options");
        AbstractC5444k.m9028h(interfaceC5042c, "onSelect");
        AbstractC5444k.m9028h(interfaceC5042c2, "tabLabel");
        c5155q2.m8509a0(-375839438);
        int i12 = (i8 & 6) == 0 ? (c5155q2.m8524i(list) ? 4 : 2) | i8 : i8;
        if ((i8 & 48) == 0) {
            i12 |= (i8 & 64) == 0 ? c5155q2.m8520g(obj2) : c5155q2.m8524i(obj2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i12 |= c5155q2.m8524i(interfaceC5042c) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i12 |= c5155q2.m8524i(interfaceC5042c2) ? 2048 : 1024;
        }
        int i13 = i12 | 24576;
        int i14 = i9 & 32;
        if (i14 != 0) {
            i13 = 221184 | i12;
        } else if ((196608 & i8) == 0) {
            z9 = z8;
            i13 |= c5155q2.m8522h(z9) ? 131072 : 65536;
            i10 = i13;
            if ((74899 & i10) == 74898 || !c5155q2.m8487E()) {
                C7735n c7735n4 = C7735n.f31624m;
                boolean z12 = i14 == 0 ? true : z9;
                C3679c c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
                float f9 = f17555a;
                C1522f m3266b = AbstractC1523g.m3266b(2 + f9);
                C1522f m3266b2 = AbstractC1523g.m3266b(f9);
                float f10 = 4;
                InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10214e(c7735n4, 1.0f), m3266b), m7593k(c5155q2), m3266b), f10);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f10), C7723b.f31608v, c5155q2, 6);
                i11 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10197h);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                c5155q2.m8506Y(-1256280949);
                for (Object obj3 : list) {
                    boolean m9023c = AbstractC5444k.m9023c(obj3, obj2);
                    c5155q2.m8506Y(1849434622);
                    Object m8497O = c5155q2.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8497O == c5112u) {
                        m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                        c5155q2.m8525i0(m8497O);
                    }
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
                    c5155q2.m8536q(false);
                    if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                        c5155q2.m8506Y(1713182948);
                        long m7592j = m7592j(c5155q2);
                        c5155q2.m8536q(false);
                        f8 = f10;
                        j9 = m7592j;
                    } else {
                        if (m9023c) {
                            c5155q2.m8506Y(1713184487);
                            f8 = f10;
                            j8 = C10548x.m17061c(0.16f, ((C7503i) c5155q2.m8530l(AbstractC7502h.f30947a)).f30956i);
                            c5155q2.m8536q(false);
                        } else {
                            f8 = f10;
                            c5155q2.m8506Y(1713186110);
                            c5155q2.m8536q(false);
                            j8 = C10548x.f44720h;
                        }
                        j9 = j8;
                    }
                    if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                        c5155q2.m8506Y(1713188740);
                        j10 = m7591i(c5155q2);
                        c5155q2.m8536q(false);
                    } else if (m9023c) {
                        c5155q2.m8506Y(1713190551);
                        j10 = AbstractC7504j.m13028f(c5155q2);
                        c5155q2.m8536q(false);
                    } else {
                        c5155q2.m8506Y(1713191768);
                        long j11 = AbstractC7504j.m13023a(c5155q2).f30949b;
                        c5155q2.m8536q(false);
                        j10 = j11;
                    }
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    InterfaceC7738q m7594l = m7594l(AbstractC6079e.m10216g(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), c3679c.m6847i() ? 44 : 38), z12 && m9023c);
                    c5155q2.m8506Y(5004770);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8497O2 == c5112u) {
                        m8497O2 = new C3010F(27, interfaceC5122Z);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    InterfaceC7738q m10258c = AbstractC6093a.m10258c(m7594l, (InterfaceC5042c) m8497O2);
                    if (((Boolean) interfaceC5122Z.getValue()).booleanValue() && c3679c.m6847i()) {
                        c7735n3 = c7735n4;
                        z11 = true;
                    } else {
                        c7735n3 = c7735n4;
                        z11 = false;
                    }
                    InterfaceC7738q m6848a = AbstractC3682f.m6848a(m10258c, z11, m3266b2, AbstractC3682f.f13376f, c5155q2, 3072, 0);
                    C1522f c1522f = m3266b2;
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(m6848a, c1522f), j9, c1522f);
                    c5155q2.m8506Y(-1633490746);
                    boolean m8524i = ((i10 & 896) == 256) | c5155q2.m8524i(obj3);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8524i || m8497O3 == c5112u) {
                        m8497O3 = new C1471x(interfaceC5042c, 13, obj3);
                        c5155q2.m8525i0(m8497O3);
                    }
                    c5155q2.m8536q(false);
                    InterfaceC7738q m13358a = AbstractC7739r.m13358a(m10176b, new C4536K(m9023c, true, 4, (InterfaceC5040a) m8497O3));
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i15 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m13358a);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j2);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                        AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
                    AbstractC4237E3.m7395b((String) interfaceC5042c2.mo350c(obj3), AbstractC6075a.m10199j(C6076b.f24403a.mo590a(c7735n3, C7723b.f31603q), f8, 0.0f, 2), j10, 0L, (m9023c || ((Boolean) interfaceC5122Z.getValue()).booleanValue()) ? C4871t.f19470q : C4871t.f19469p, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q, 0, 3120, 55256);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(true);
                    c7735n4 = c7735n3;
                    i10 = i10;
                    m3266b2 = c1522f;
                    f10 = f8;
                    obj2 = obj;
                }
                c5155q2.m8536q(false);
                c5155q2.m8536q(true);
                c7735n2 = c7735n4;
                z10 = z12;
            } else {
                c5155q2.m8500S();
                z10 = z9;
                c7735n2 = c7735n;
            }
            m8541v = c5155q2.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3943r0(list, obj, interfaceC5042c, interfaceC5042c2, c7735n2, z10, i8, i9);
                return;
            }
            return;
        }
        z9 = z8;
        i10 = i13;
        if ((74899 & i10) == 74898) {
        }
        C7735n c7735n42 = C7735n.f31624m;
        if (i14 == 0) {
        }
        C3679c c3679c2 = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
        float f92 = f17555a;
        C1522f m3266b3 = AbstractC1523g.m3266b(2 + f92);
        C1522f m3266b22 = AbstractC1523g.m3266b(f92);
        float f102 = 4;
        InterfaceC7738q m10197h2 = AbstractC6075a.m10197h(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10214e(c7735n42, 1.0f), m3266b3), m7593k(c5155q2), m3266b3), f102);
        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f102), C7723b.f31608v, c5155q2, 6);
        i11 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10197h2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j3 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n3);
        C1386i c1386i3 = C1390k.f4896g;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c3);
        c5155q2.m8506Y(-1256280949);
        while (r30.hasNext()) {
        }
        c5155q2.m8536q(false);
        c5155q2.m8536q(true);
        c7735n2 = c7735n42;
        z10 = z12;
        m8541v = c5155q2.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: i */
    public static final long m7591i(C5155q c5155q) {
        if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
            c5155q.m8506Y(1209994407);
            C4370i0 c4370i0 = ((C7503i) c5155q.m8530l(AbstractC7502h.f30947a)).f30948a;
            c5155q.m8536q(false);
            return c4370i0.f16784q;
        }
        c5155q.m8506Y(1210054795);
        long j8 = ((C7503i) c5155q.m8530l(AbstractC7502h.f30947a)).f30957j;
        c5155q.m8536q(false);
        return j8;
    }

    /* renamed from: j */
    public static final long m7592j(C5155q c5155q) {
        if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
            c5155q.m8506Y(-634907729);
            long m17061c = C10548x.m17061c(0.1f, ((C7503i) c5155q.m8530l(AbstractC7502h.f30947a)).f30948a.f16784q);
            c5155q.m8536q(false);
            return m17061c;
        }
        c5155q.m8506Y(-634828214);
        long j8 = ((C7503i) c5155q.m8530l(AbstractC7502h.f30947a)).f30956i;
        c5155q.m8536q(false);
        return j8;
    }

    /* renamed from: k */
    public static final long m7593k(C5155q c5155q) {
        return C10548x.m17061c(0.045f, ((C7503i) c5155q.m8530l(AbstractC7502h.f30947a)).f30948a.f16784q);
    }

    /* renamed from: l */
    public static final InterfaceC7738q m7594l(InterfaceC7738q interfaceC7738q, boolean z8) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        return AbstractC7739r.m13358a(interfaceC7738q, new C3014J(3, z8));
    }
}

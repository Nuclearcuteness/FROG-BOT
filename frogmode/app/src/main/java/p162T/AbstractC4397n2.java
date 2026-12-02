package p162T;

import java.util.WeakHashMap;
import p004A3.C0113E;
import p008B.AbstractC0200J0;
import p008B.C0194G0;
import p008B.C0198I0;
import p008B.C0218a;
import p008B.C0222c;
import p008B.InterfaceC0192F0;
import p044F0.AbstractC1022e0;
import p053G0.C1183h;
import p170U.C4596H;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: T.n2 */
/* loaded from: classes.dex */
public abstract class AbstractC4397n2 {

    /* renamed from: a */
    public static final float f16940a = 16;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d2  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7496a(InterfaceC7738q interfaceC7738q, C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C6928a c6928a4, int i8, long j8, long j9, C0218a c0218a, C6928a c6928a5, C5155q c5155q, int i9, int i10) {
        InterfaceC7738q interfaceC7738q2;
        int i11;
        C6928a c6928a6;
        int i12;
        C6928a c6928a7;
        InterfaceC7738q interfaceC7738q3;
        C6928a c6928a8;
        C6928a c6928a9;
        C0218a c0218a2;
        int i13;
        int i14;
        long j10;
        boolean m8520g;
        Object m8497O;
        boolean m8520g2;
        Object m8497O2;
        long j11;
        C6928a c6928a10;
        int i15;
        C6928a c6928a11;
        C6928a c6928a12;
        InterfaceC7738q interfaceC7738q4;
        C6928a c6928a13;
        C0218a c0218a3;
        C5154p0 m8541v;
        c5155q.m8509a0(-1219521777);
        int i16 = i10 & 1;
        if (i16 != 0) {
            i11 = i9 | 6;
            interfaceC7738q2 = interfaceC7738q;
        } else if ((i9 & 6) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i11 = i9 | (c5155q.m8520g(interfaceC7738q2) ? 4 : 2);
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i11 = i9;
        }
        int i17 = i10 & 2;
        if (i17 != 0) {
            i11 |= 48;
        } else if ((i9 & 48) == 0) {
            c6928a6 = c6928a;
            i11 |= c5155q.m8524i(c6928a6) ? 32 : 16;
            i12 = i11 | 224640;
            if ((i9 & 1572864) == 0) {
                i12 |= c5155q.m8518f(j8) ? 1048576 : 524288;
            }
            if ((i9 & 12582912) == 0) {
                i12 |= 4194304;
            }
            if ((i9 & 100663296) == 0) {
                i12 |= 33554432;
            }
            if ((i9 & 805306368) == 0) {
                i12 |= c5155q.m8524i(c6928a5) ? 536870912 : 268435456;
            }
            if ((306783379 & i12) == 306783378 || !c5155q.m8487E()) {
                c5155q.m8502U();
                if ((i9 & 1) != 0 || c5155q.m8485C()) {
                    if (i16 != 0) {
                        interfaceC7738q2 = C7735n.f31624m;
                    }
                    if (i17 != 0) {
                        c6928a6 = AbstractC4420s0.f17057a;
                    }
                    C6928a c6928a14 = AbstractC4420s0.f17058b;
                    C6928a c6928a15 = AbstractC4420s0.f17059c;
                    C6928a c6928a16 = AbstractC4420s0.f17060d;
                    long m7491b = AbstractC4380k0.m7491b(j8, c5155q);
                    WeakHashMap weakHashMap = C0194G0.f664w;
                    c6928a7 = c6928a14;
                    interfaceC7738q3 = interfaceC7738q2;
                    c6928a8 = c6928a15;
                    c6928a9 = c6928a16;
                    c0218a2 = C0222c.m557f(c5155q).f671g;
                    i13 = 2;
                    i14 = i12 & (-264241153);
                    j10 = m7491b;
                } else {
                    c5155q.m8500S();
                    c6928a7 = c6928a2;
                    c6928a8 = c6928a3;
                    c6928a9 = c6928a4;
                    i13 = i8;
                    c0218a2 = c0218a;
                    i14 = i12 & (-264241153);
                    interfaceC7738q3 = interfaceC7738q2;
                    j10 = j9;
                }
                C6928a c6928a17 = c6928a6;
                c5155q.m8537r();
                m8520g = c5155q.m8520g(c0218a2);
                m8497O = c5155q.m8497O();
                Object obj = C5145l.f20694a;
                if (!m8520g || m8497O == obj) {
                    m8497O = new C4596H(c0218a2);
                    c5155q.m8525i0(m8497O);
                }
                C4596H c4596h = (C4596H) m8497O;
                m8520g2 = c5155q.m8520g(c4596h) | c5155q.m8520g(c0218a2);
                m8497O2 = c5155q.m8497O();
                if (!m8520g2 || m8497O2 == obj) {
                    m8497O2 = new C0113E(c4596h, 10, c0218a2);
                    c5155q.m8525i0(m8497O2);
                }
                C1183h c1183h = AbstractC0200J0.f696a;
                InterfaceC7738q m13358a = AbstractC7739r.m13358a(interfaceC7738q3, new C0198I0(0, (InterfaceC5042c) m8497O2));
                int i18 = i13;
                C0218a c0218a4 = c0218a2;
                AbstractC4358f3.m7462a(m13358a, null, j8, j10, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1979205334, new C4377j2(i13, c6928a17, c6928a5, c6928a8, c6928a9, c4596h, c6928a7), c5155q), c5155q, ((i14 >> 12) & 896) | 12582912, 114);
                j11 = j10;
                c6928a10 = c6928a17;
                i15 = i18;
                c6928a11 = c6928a8;
                c6928a12 = c6928a9;
                interfaceC7738q4 = interfaceC7738q3;
                c6928a13 = c6928a7;
                c0218a3 = c0218a4;
            } else {
                c5155q.m8500S();
                c6928a13 = c6928a2;
                c6928a12 = c6928a4;
                i15 = i8;
                j11 = j9;
                c0218a3 = c0218a;
                interfaceC7738q4 = interfaceC7738q2;
                c6928a10 = c6928a6;
                c6928a11 = c6928a3;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C4382k2(interfaceC7738q4, c6928a10, c6928a13, c6928a11, c6928a12, i15, j8, j11, c0218a3, c6928a5, i9, i10);
                return;
            }
            return;
        }
        c6928a6 = c6928a;
        i12 = i11 | 224640;
        if ((i9 & 1572864) == 0) {
        }
        if ((i9 & 12582912) == 0) {
        }
        if ((i9 & 100663296) == 0) {
        }
        if ((i9 & 805306368) == 0) {
        }
        if ((306783379 & i12) == 306783378) {
        }
        c5155q.m8502U();
        if ((i9 & 1) != 0) {
        }
        if (i16 != 0) {
        }
        if (i17 != 0) {
        }
        C6928a c6928a142 = AbstractC4420s0.f17058b;
        C6928a c6928a152 = AbstractC4420s0.f17059c;
        C6928a c6928a162 = AbstractC4420s0.f17060d;
        long m7491b2 = AbstractC4380k0.m7491b(j8, c5155q);
        WeakHashMap weakHashMap2 = C0194G0.f664w;
        c6928a7 = c6928a142;
        interfaceC7738q3 = interfaceC7738q2;
        c6928a8 = c6928a152;
        c6928a9 = c6928a162;
        c0218a2 = C0222c.m557f(c5155q).f671g;
        i13 = 2;
        i14 = i12 & (-264241153);
        j10 = m7491b2;
        C6928a c6928a172 = c6928a6;
        c5155q.m8537r();
        m8520g = c5155q.m8520g(c0218a2);
        m8497O = c5155q.m8497O();
        Object obj2 = C5145l.f20694a;
        if (!m8520g) {
        }
        m8497O = new C4596H(c0218a2);
        c5155q.m8525i0(m8497O);
        C4596H c4596h2 = (C4596H) m8497O;
        m8520g2 = c5155q.m8520g(c4596h2) | c5155q.m8520g(c0218a2);
        m8497O2 = c5155q.m8497O();
        if (!m8520g2) {
        }
        m8497O2 = new C0113E(c4596h2, 10, c0218a2);
        c5155q.m8525i0(m8497O2);
        C1183h c1183h2 = AbstractC0200J0.f696a;
        InterfaceC7738q m13358a2 = AbstractC7739r.m13358a(interfaceC7738q3, new C0198I0(0, (InterfaceC5042c) m8497O2));
        int i182 = i13;
        C0218a c0218a42 = c0218a2;
        AbstractC4358f3.m7462a(m13358a2, null, j8, j10, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1979205334, new C4377j2(i13, c6928a172, c6928a5, c6928a8, c6928a9, c4596h2, c6928a7), c5155q), c5155q, ((i14 >> 12) & 896) | 12582912, 114);
        j11 = j10;
        c6928a10 = c6928a172;
        i15 = i182;
        c6928a11 = c6928a8;
        c6928a12 = c6928a9;
        interfaceC7738q4 = interfaceC7738q3;
        c6928a13 = c6928a7;
        c0218a3 = c0218a42;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: b */
    public static final void m7497b(int i8, C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C6928a c6928a4, InterfaceC0192F0 interfaceC0192F0, C6928a c6928a5, C5155q c5155q, int i9) {
        int i10;
        C6928a c6928a6;
        InterfaceC0192F0 interfaceC0192F02;
        C6928a c6928a7;
        c5155q.m8509a0(-975511942);
        if ((i9 & 6) == 0) {
            i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            c6928a6 = c6928a2;
            i10 |= c5155q.m8524i(c6928a6) ? 256 : 128;
        } else {
            c6928a6 = c6928a2;
        }
        if ((i9 & 3072) == 0) {
            i10 |= c5155q.m8524i(c6928a3) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i10 |= c5155q.m8524i(c6928a4) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            interfaceC0192F02 = interfaceC0192F0;
            i10 |= c5155q.m8520g(interfaceC0192F02) ? 131072 : 65536;
        } else {
            interfaceC0192F02 = interfaceC0192F0;
        }
        if ((1572864 & i9) == 0) {
            c6928a7 = c6928a5;
            i10 |= c5155q.m8524i(c6928a7) ? 1048576 : 524288;
        } else {
            c6928a7 = c6928a5;
        }
        if ((i10 & 599187) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean z8 = ((i10 & 896) == 256) | ((i10 & 112) == 32) | ((i10 & 7168) == 2048) | ((458752 & i10) == 131072) | ((57344 & i10) == 16384) | ((i10 & 14) == 4) | ((3670016 & i10) == 1048576);
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                C4377j2 c4377j2 = new C4377j2(c6928a, c6928a3, c6928a4, i8, interfaceC0192F02, c6928a7, c6928a6);
                c5155q.m8525i0(c4377j2);
                m8497O = c4377j2;
            }
            AbstractC1022e0.m2125c(null, (InterfaceC5044e) m8497O, c5155q, 0, 1);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4392m2(i8, c6928a, c6928a2, c6928a3, c6928a4, interfaceC0192F0, c6928a5, i9);
        }
    }
}

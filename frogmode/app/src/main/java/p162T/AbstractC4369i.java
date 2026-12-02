package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import p004A3.C0140n;
import p008B.AbstractC0203L;
import p008B.C0206N;
import p008B.C0253r0;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p278g1.C7388o;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.InterfaceC10521b0;

/* renamed from: T.i */
/* loaded from: classes3.dex */
public abstract class AbstractC4369i {

    /* renamed from: a */
    public static final float f16738a = 280;

    /* renamed from: b */
    public static final float f16739b = 560;

    /* renamed from: c */
    public static final float f16740c = 8;

    /* renamed from: d */
    public static final float f16741d = 12;

    /* renamed from: e */
    public static final C0253r0 f16742e;

    /* renamed from: f */
    public static final C0253r0 f16743f;

    /* renamed from: g */
    public static final C0253r0 f16744g;

    static {
        float f8 = 24;
        f16742e = new C0253r0(f8, f8, f8, f8);
        float f9 = 16;
        AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, f9, 7);
        f16743f = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, f9, 7);
        f16744g = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, f8, 7);
    }

    /* renamed from: a */
    public static final void m7482a(C6928a c6928a, C7735n c7735n, InterfaceC5044e interfaceC5044e, C6928a c6928a2, InterfaceC10521b0 interfaceC10521b0, long j8, float f8, long j9, long j10, long j11, long j12, C5155q c5155q, int i8) {
        C7735n c7735n2;
        c5155q.m8509a0(1522575799);
        int i9 = i8 | 48 | (c5155q.m8524i(null) ? 256 : 128) | (c5155q.m8524i(interfaceC5044e) ? 2048 : 1024) | (c5155q.m8524i(c6928a2) ? 16384 : 8192) | (c5155q.m8520g(interfaceC10521b0) ? 131072 : 65536) | (c5155q.m8518f(j8) ? 1048576 : 524288) | (c5155q.m8514d(f8) ? 8388608 : 4194304) | (c5155q.m8518f(j9) ? 67108864 : 33554432) | (c5155q.m8518f(j10) ? 536870912 : 268435456);
        int i10 = (c5155q.m8518f(j11) ? (char) 4 : (char) 2) | (c5155q.m8518f(j12) ? ' ' : (char) 16);
        if ((i9 & 306783379) == 306783378 && (i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            int i11 = i9 >> 12;
            AbstractC4358f3.m7462a(c7735n3, interfaceC10521b0, j8, 0L, f8, 0.0f, null, AbstractC6929b.m12224b(-2126308228, new C4339c(interfaceC5044e, c6928a2, j10, j11, j12, j9, c6928a), c5155q), c5155q, (i11 & 896) | (i11 & 112) | 12582918 | ((i9 >> 9) & 57344), 104);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4344d(c6928a, c7735n2, interfaceC5044e, c6928a2, interfaceC10521b0, j8, f8, j9, j10, j11, j12, i8);
        }
    }

    /* renamed from: b */
    public static final void m7483b(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(586821353);
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = new C4335b0(1);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O;
            C7735n c7735n = C7735n.f31624m;
            int i9 = c5155q.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, interfaceC0997J);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC0203L.m521v(6, c5155q, c6928a, true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0206N(c6928a, i8, 3);
        }
    }

    /* renamed from: c */
    public static final void m7484c(InterfaceC5040a interfaceC5040a, C6928a c6928a, C7735n c7735n, C6928a c6928a2, InterfaceC5044e interfaceC5044e, C6928a c6928a3, InterfaceC10521b0 interfaceC10521b0, long j8, long j9, long j10, long j11, float f8, C7388o c7388o, C5155q c5155q, int i8, int i9) {
        int i10;
        C6928a c6928a4;
        C6928a c6928a5;
        int i11;
        c5155q.m8509a0(-919826268);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            c6928a4 = c6928a;
            i10 |= c5155q.m8524i(c6928a4) ? 32 : 16;
        } else {
            c6928a4 = c6928a;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(c7735n) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            c6928a5 = c6928a2;
            i10 |= c5155q.m8524i(c6928a5) ? 2048 : 1024;
        } else {
            c6928a5 = c6928a2;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8524i(null) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i10 |= c5155q.m8524i(interfaceC5044e) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i10 |= c5155q.m8524i(c6928a3) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i10 |= c5155q.m8520g(interfaceC10521b0) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i10 |= c5155q.m8518f(j8) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i10 |= c5155q.m8518f(j9) ? 536870912 : 268435456;
        }
        if ((i9 & 6) == 0) {
            i11 = i9 | (c5155q.m8518f(j10) ? 4 : 2);
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8518f(j11) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q.m8514d(f8) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i11 |= c5155q.m8520g(c7388o) ? 2048 : 1024;
        }
        int i12 = i11;
        if ((i10 & 306783379) == 306783378 && (i12 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            m7485d(interfaceC5040a, c7735n, c7388o, AbstractC6929b.m12224b(-1852840226, new C4354f(interfaceC5044e, c6928a3, interfaceC10521b0, j8, f8, j9, j10, j11, c6928a5, c6928a4), c5155q), c5155q, (i10 & 14) | 3072 | ((i10 >> 3) & 112) | ((i12 >> 3) & 896));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4359g(interfaceC5040a, c6928a, c7735n, c6928a2, interfaceC5044e, c6928a3, interfaceC10521b0, j8, j9, j10, j11, f8, c7388o, i8, i9, 0);
        }
    }

    /* renamed from: d */
    public static final void m7485d(InterfaceC5040a interfaceC5040a, C7735n c7735n, C7388o c7388o, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-1922902937);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(c7735n) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(c7388o) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 2048 : 1024;
        }
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC6463r.m11186f(interfaceC5040a, c7388o, AbstractC6929b.m12224b(905289008, new C0140n(c7735n, 3, c6928a), c5155q), c5155q, (i9 & 14) | 384 | ((i9 >> 3) & 112), 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4364h(interfaceC5040a, c7735n, c7388o, c6928a, i8, 0);
        }
    }
}

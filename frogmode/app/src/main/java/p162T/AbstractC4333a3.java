package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.p231ui.layout.AbstractC6100a;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p137Q0.C3617M;
import p179V.AbstractC4842w;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.InterfaceC10521b0;

/* renamed from: T.a3 */
/* loaded from: classes3.dex */
public abstract class AbstractC4333a3 {

    /* renamed from: d */
    public static final float f16490d;

    /* renamed from: f */
    public static final float f16492f;

    /* renamed from: a */
    public static final float f16487a = 600;

    /* renamed from: b */
    public static final float f16488b = 30;

    /* renamed from: c */
    public static final float f16489c = 16;

    /* renamed from: e */
    public static final float f16491e = 6;

    static {
        float f8 = 8;
        f16490d = f8;
        f16492f = f8;
    }

    /* renamed from: a */
    public static final void m7453a(InterfaceC7738q interfaceC7738q, C6928a c6928a, C6928a c6928a2, InterfaceC10521b0 interfaceC10521b0, long j8, long j9, long j10, long j11, C6928a c6928a3, C5155q c5155q, int i8) {
        int i9;
        C6928a c6928a4;
        C6928a c6928a5;
        InterfaceC10521b0 m7516a;
        int i10;
        long m7493d;
        long m7493d2;
        InterfaceC10521b0 interfaceC10521b02;
        long j12;
        long j13;
        c5155q.m8509a0(-1235788955);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            c6928a4 = c6928a;
            i9 |= c5155q.m8524i(c6928a4) ? 32 : 16;
        } else {
            c6928a4 = c6928a;
        }
        if ((i8 & 384) == 0) {
            c6928a5 = c6928a2;
            i9 |= c5155q.m8524i(c6928a5) ? 256 : 128;
        } else {
            c6928a5 = c6928a2;
        }
        int i11 = i9 | 3072;
        if ((i8 & 24576) == 0) {
            i11 = i9 | 11264;
        }
        if ((196608 & i8) == 0) {
            i11 |= c5155q.m8518f(j8) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i11 |= c5155q.m8518f(j9) ? 1048576 : 524288;
        }
        if ((12582912 & i8) == 0) {
            i11 |= 4194304;
        }
        if ((100663296 & i8) == 0) {
            i11 |= 33554432;
        }
        if ((805306368 & i8) == 0) {
            i11 |= c5155q.m8524i(c6928a3) ? 536870912 : 268435456;
        }
        if ((306783379 & i11) == 306783378 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC10521b02 = interfaceC10521b0;
            j12 = j10;
            j13 = j11;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                m7516a = AbstractC4447x2.m7516a(AbstractC4842w.f19407b, c5155q);
                i10 = i11 & (-264298497);
                m7493d = AbstractC4380k0.m7493d(5, c5155q);
                m7493d2 = AbstractC4380k0.m7493d(AbstractC4842w.f19408c, c5155q);
            } else {
                c5155q.m8500S();
                m7493d = j10;
                m7493d2 = j11;
                i10 = i11 & (-264298497);
                m7516a = interfaceC10521b0;
            }
            c5155q.m8537r();
            float f8 = AbstractC4842w.f19406a;
            C6928a m12224b = AbstractC6929b.m12224b(-1829663446, new C4324Y2(c6928a4, c6928a3, c6928a5, m7493d, m7493d2), c5155q);
            int i12 = i10 >> 9;
            InterfaceC10521b0 interfaceC10521b03 = m7516a;
            AbstractC4358f3.m7462a(interfaceC7738q, interfaceC10521b03, j8, j9, 0.0f, f8, null, m12224b, c5155q, (i10 & 14) | 12779520 | (i12 & 896) | (i12 & 7168), 80);
            interfaceC10521b02 = interfaceC10521b03;
            j12 = m7493d;
            j13 = m7493d2;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4328Z2(interfaceC7738q, c6928a, c6928a2, interfaceC10521b02, j8, j9, j12, j13, c6928a3, i8);
        }
    }

    /* renamed from: b */
    public static final void m7454b(C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C3617M c3617m, long j8, long j9, C5155q c5155q, int i8) {
        int i9;
        C6928a c6928a4;
        C3617M c3617m2;
        int i10;
        C6928a c6928a5;
        long j10;
        boolean z8;
        int i11 = 2;
        c5155q.m8509a0(-903235475);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c6928a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(c6928a2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(c6928a3) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(c3617m) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8518f(j8) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8518f(j9) ? 131072 : 65536;
        }
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c6928a4 = c6928a2;
            c6928a5 = c6928a3;
            c3617m2 = c3617m;
            j10 = j9;
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n, f16489c, 0.0f, c6928a3 == null ? f16490d : 0, 0.0f, 10);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = new C4335b0(i11);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O;
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            int i13 = i9;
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6100a.m10274c(c7735n, "text"), 0.0f, f16491e, 1);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10199j);
            c5155q.m8513c0();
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
            c6928a.mo3i(c5155q, Integer.valueOf(i13 & 14));
            c5155q.m8536q(true);
            c5155q.m8506Y(-904778058);
            if (c6928a2 != null) {
                InterfaceC7738q m10274c = AbstractC6100a.m10274c(c7735n, "action");
                InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
                int i15 = c5155q.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10274c);
                c5155q.m8513c0();
                i10 = 8;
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
                c3617m2 = c3617m;
                c6928a4 = c6928a2;
                AbstractC5157r.m8574b(new C5150n0[]{AbstractC0203L.m505f(j8, AbstractC4425t0.f17068a), AbstractC4237E3.f15929a.mo8381a(c3617m2)}, c6928a4, c5155q, 8 | (i13 & 112));
                c5155q.m8536q(true);
            } else {
                c6928a4 = c6928a2;
                c3617m2 = c3617m;
                i10 = 8;
            }
            boolean z9 = false;
            c5155q.m8536q(false);
            c5155q.m8506Y(-904766579);
            if (c6928a3 != null) {
                InterfaceC7738q m10274c2 = AbstractC6100a.m10274c(c7735n, "dismissAction");
                InterfaceC0997J m587e3 = AbstractC0254s.m587e(c7730i, false);
                int i16 = c5155q.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10274c2);
                c5155q.m8513c0();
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
                j10 = j9;
                c6928a5 = c6928a3;
                AbstractC5157r.m8572a(AbstractC0203L.m505f(j10, AbstractC4425t0.f17068a), c6928a5, c5155q, i10 | ((i13 >> 3) & 112));
                z8 = true;
                c5155q.m8536q(true);
                z9 = false;
            } else {
                c6928a5 = c6928a3;
                j10 = j9;
                z8 = true;
            }
            c5155q.m8536q(z9);
            c5155q.m8536q(z8);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4436v1(c6928a, c6928a4, c6928a5, c3617m2, j8, j10, i8);
        }
    }
}

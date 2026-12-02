package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.WeakHashMap;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0241l0;
import p008B.InterfaceC0226e;
import p008B.InterfaceC0228f;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p137Q0.C3617M;
import p170U.AbstractC4633t;
import p179V.AbstractC4815A;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5173z;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p399u.AbstractC11168W;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11401v;
import p442z0.AbstractC12295c;

/* renamed from: T.v */
/* loaded from: classes.dex */
public abstract class AbstractC4434v {

    /* renamed from: a */
    public static final float f17122a;

    /* renamed from: b */
    public static final float f17123b;

    static {
        new C11401v(0.8f, 0.0f, 0.8f, 0.15f);
        float f8 = 4;
        f17122a = f8;
        f17123b = 16 - f8;
    }

    /* renamed from: a */
    public static final void m7512a(InterfaceC7738q interfaceC7738q, C6928a c6928a, C3617M c3617m, C6928a c6928a2, C6928a c6928a3, float f8, C0241l0 c0241l0, C4262J3 c4262j3, C5155q c5155q, int i8) {
        int i9;
        C6928a c6928a4;
        C3617M c3617m2;
        C6928a c6928a5;
        c5155q.m8509a0(-342194911);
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
            c3617m2 = c3617m;
            i9 |= c5155q.m8520g(c3617m2) ? 256 : 128;
        } else {
            c3617m2 = c3617m;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8522h(false) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            c6928a5 = c6928a2;
            i9 |= c5155q.m8524i(c6928a5) ? 16384 : 8192;
        } else {
            c6928a5 = c6928a2;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8524i(c6928a3) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i9 |= c5155q.m8514d(f8) ? 1048576 : 524288;
        }
        if ((12582912 & i8) == 0) {
            i9 |= c5155q.m8520g(c0241l0) ? 8388608 : 4194304;
        }
        if ((100663296 & i8) == 0) {
            i9 |= c5155q.m8520g(c4262j3) ? 67108864 : 33554432;
        }
        if ((805306368 & i8) == 0) {
            i9 |= c5155q.m8520g(null) ? 536870912 : 268435456;
        }
        if ((306783379 & i9) == 306783378 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            if (Float.isNaN(f8) || f8 == Float.POSITIVE_INFINITY) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            float mo627y = ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo627y(f8);
            if (mo627y < 0.0f) {
                mo627y = 0.0f;
            }
            int i10 = i9 & 1879048192;
            boolean m8514d = (i10 == 536870912) | c5155q.m8514d(mo627y);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8514d || m8497O == c5112u) {
                m8497O = new C4375j0(0, 12);
                c5155q.m8525i0(m8497O);
            }
            AbstractC5157r.m8591k((InterfaceC5040a) m8497O, c5155q);
            boolean z8 = i10 == 536870912;
            Object m8497O2 = c5155q.m8497O();
            if (z8 || m8497O2 == c5112u) {
                m8497O2 = AbstractC5157r.m8552G(new C4375j0(0, 13));
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5113U0 m18408a = AbstractC11168W.m18408a(AbstractC10513V.m16913w(c4262j3.f16053a, c4262j3.f16054b, AbstractC11323A.f48060c.mo926a(((Number) ((InterfaceC5113U0) m8497O2).getValue()).floatValue())), AbstractC11365d.m18586q(0.0f, 400.0f, 5, null), null, c5155q, 48, 12);
            C6928a m12224b = AbstractC6929b.m12224b(1370231018, new C4409q(c6928a3, 0), c5155q);
            c5155q.m8506Y(-1193605157);
            c5155q.m8536q(false);
            AbstractC4358f3.m7462a(interfaceC7738q.mo483j(c7735n), null, ((C10548x) m18408a.getValue()).f44723a, 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1943739546, new C4399o(c0241l0, f8, c4262j3, c6928a4, c3617m2, c6928a5, m12224b), c5155q), c5155q, 12582912, 122);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4404p(interfaceC7738q, c6928a, c3617m, c6928a2, c6928a3, f8, c0241l0, c4262j3, i8);
        }
    }

    /* renamed from: b */
    public static final void m7513b(C6928a c6928a, InterfaceC7738q interfaceC7738q, C6928a c6928a2, C6928a c6928a3, float f8, C0241l0 c0241l0, C4262J3 c4262j3, C5155q c5155q, int i8, int i9) {
        int i10;
        int i11;
        InterfaceC7738q interfaceC7738q2;
        float f9;
        C0241l0 c0241l02;
        C6928a c6928a4;
        float f10;
        InterfaceC7738q interfaceC7738q3;
        c5155q.m8509a0(226148675);
        int i12 = i9 & 2;
        if (i12 != 0) {
            i10 = i8 | 48;
        } else {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 32 : 16) | i8;
        }
        int i13 = i9 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(c6928a2) ? 256 : 128;
        }
        int i14 = i10 | 90112 | (c5155q.m8520g(c4262j3) ? 1048576 : 524288) | 12582912;
        if ((4793491 & i14) == 4793490 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q3 = interfaceC7738q;
            c6928a4 = c6928a2;
            f10 = f8;
            c0241l02 = c0241l0;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                if (i12 != 0) {
                    interfaceC7738q = C7735n.f31624m;
                }
                if (i13 != 0) {
                    c6928a2 = AbstractC4400o0.f16953a;
                }
                float f11 = AbstractC4267K3.f16092a;
                WeakHashMap weakHashMap = C0194G0.f664w;
                i11 = i14 & (-458753);
                interfaceC7738q2 = interfaceC7738q;
                f9 = f11;
                c0241l02 = new C0241l0(C0222c.m557f(c5155q).f671g, 16 | AbstractC12295c.f51960e);
            } else {
                c5155q.m8500S();
                c0241l02 = c0241l0;
                i11 = i14 & (-458753);
                interfaceC7738q2 = interfaceC7738q;
                f9 = f8;
            }
            c6928a4 = c6928a2;
            c5155q.m8537r();
            int i15 = ((i11 >> 3) & 14) | 3120;
            int i16 = i11 << 6;
            m7512a(interfaceC7738q2, c6928a, AbstractC4277M3.m7418a(AbstractC4815A.f19080c, c5155q), c6928a4, c6928a3, (C6450e.m11067b(f9, Float.NaN) || C6450e.m11067b(f9, Float.POSITIVE_INFINITY)) ? AbstractC4267K3.f16092a : f9, c0241l02, c4262j3, c5155q, i15 | (57344 & i16) | 196608 | (i16 & 234881024) | 805306368);
            f10 = f9;
            interfaceC7738q3 = interfaceC7738q2;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4414r(c6928a, interfaceC7738q3, c6928a4, c6928a3, f10, c0241l02, c4262j3, i8, i9);
        }
    }

    /* renamed from: c */
    public static final void m7514c(InterfaceC7738q interfaceC7738q, C4394n c4394n, long j8, long j9, long j10, C6928a c6928a, C3617M c3617m, InterfaceC0228f interfaceC0228f, InterfaceC0226e interfaceC0226e, C6928a c6928a2, C6928a c6928a3, C5155q c5155q, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        long j11;
        C6928a c6928a4 = c6928a3;
        c5155q.m8509a0(-742442296);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= (i8 & 64) == 0 ? c5155q.m8520g(c4394n) : c5155q.m8524i(c4394n) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8518f(j8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8518f(j9) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8518f(j10) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i10 |= c5155q.m8520g(c3617m) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i10 |= c5155q.m8514d(1.0f) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i10 |= c5155q.m8520g(interfaceC0228f) ? 67108864 : 33554432;
        }
        int i13 = i10;
        if ((i8 & 805306368) == 0) {
            i11 = i13 | (c5155q.m8520g(interfaceC0226e) ? 536870912 : 268435456);
        } else {
            i11 = i13;
        }
        if ((i9 & 6) == 0) {
            i12 = i9 | (c5155q.m8516e(0) ? 4 : 2);
        } else {
            i12 = i9;
        }
        if ((i9 & 48) == 0) {
            i12 |= c5155q.m8522h(false) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i12 |= c5155q.m8524i(c6928a2) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i12 |= c5155q.m8524i(c6928a4) ? 2048 : 1024;
        }
        int i14 = i12;
        if ((i11 & 306783379) == 306783378 && (i14 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            j11 = j10;
        } else {
            boolean z8 = ((i11 & 112) == 32 || ((i11 & 64) != 0 && c5155q.m8524i(c4394n))) | ((i11 & 1879048192) == 536870912) | ((i11 & 234881024) == 67108864) | ((i14 & 14) == 4);
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C4424t(c4394n, interfaceC0226e, interfaceC0228f);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O;
            int i15 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q, i15, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10274c = AbstractC6100a.m10274c(c7735n, "navigationIcon");
            float f8 = f17122a;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(m10274c, f8, 0.0f, 0.0f, 0.0f, 14);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i16 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q, i16, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C5173z c5173z = AbstractC4425t0.f17068a;
            AbstractC5157r.m8572a(AbstractC0203L.m505f(j8, c5173z), c6928a2, c5155q, ((i14 >> 3) & 112) | 8);
            c5155q.m8536q(true);
            InterfaceC7738q m10267b = AbstractC6096a.m10267b(AbstractC6075a.m10199j(AbstractC6100a.m10274c(c7735n, "title"), f8, 0.0f, 2).mo483j(c7735n), 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, null, false, 131067);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
            int i17 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10267b);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e2);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i17))) {
                AbstractC10303E.m16437A(i17, c5155q, i17, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
            int i18 = i11 >> 9;
            AbstractC4633t.m7683a(j9, c3617m, c6928a, c5155q, (i18 & 14) | ((i11 >> 15) & 112) | (i18 & 896));
            c5155q.m8536q(true);
            InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(AbstractC6100a.m10274c(c7735n, "actionIcons"), 0.0f, 0.0f, f8, 0.0f, 11);
            InterfaceC0997J m587e3 = AbstractC0254s.m587e(c7730i, false);
            int i19 = c5155q.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10201l2);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e3);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n4);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i19))) {
                AbstractC10303E.m16437A(i19, c5155q, i19, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c4);
            j11 = j10;
            c6928a4 = c6928a3;
            AbstractC5157r.m8572a(c5173z.mo8381a(new C10548x(j11)), c6928a4, c5155q, 8 | ((i14 >> 6) & 112));
            c5155q.m8536q(true);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4429u(interfaceC7738q, c4394n, j8, j9, j11, c6928a, c3617m, interfaceC0228f, interfaceC0226e, c6928a2, c6928a4, i8, i9);
        }
    }
}

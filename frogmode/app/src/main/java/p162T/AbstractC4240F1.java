package p162T;

import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.selection.AbstractC6086c;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.WeakHashMap;
import p000A.C0013n;
import p004A3.C0140n;
import p004A3.C0150x;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0241l0;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p112N.C3106C;
import p121O0.C3220h;
import p170U.C4593E;
import p179V.AbstractC4834o;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.InterfaceC10521b0;
import p407v.AbstractC11365d;
import p407v.AbstractC11371g;
import p442z0.AbstractC12295c;

/* renamed from: T.F1 */
/* loaded from: classes3.dex */
public abstract class AbstractC4240F1 {

    /* renamed from: a */
    public static final float f15934a;

    /* renamed from: b */
    public static final float f15935b = 8;

    /* renamed from: c */
    public static final float f15936c;

    /* renamed from: d */
    public static final float f15937d;

    /* renamed from: e */
    public static final float f15938e;

    /* renamed from: f */
    public static final float f15939f;

    /* renamed from: g */
    public static final float f15940g;

    /* renamed from: h */
    public static final float f15941h;

    static {
        float f8 = 4;
        f15934a = f8;
        float f9 = AbstractC4834o.f19325a;
        f15936c = AbstractC4834o.f19327c;
        float f10 = AbstractC4834o.f19329e;
        f15937d = f10;
        f15938e = f8;
        float f11 = AbstractC4834o.f19326b;
        float f12 = AbstractC4834o.f19328d;
        float f13 = 2;
        f15939f = (f11 - f12) / f13;
        f15940g = (AbstractC4834o.f19325a - f12) / f13;
        f15941h = (f10 - f12) / f13;
    }

    /* renamed from: a */
    public static final void m7399a(InterfaceC7738q interfaceC7738q, long j8, long j9, C6928a c6928a, C0241l0 c0241l0, C6928a c6928a2, C5155q c5155q, int i8) {
        InterfaceC7738q interfaceC7738q2;
        int i9;
        long j10;
        int i10;
        C0241l0 c0241l02;
        C0241l0 c0241l03;
        c5155q.m8509a0(118552648);
        if ((i8 & 6) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i9 = (c5155q.m8520g(interfaceC7738q2) ? 4 : 2) | i8;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8518f(j8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8524i(c6928a2) ? 131072 : 65536;
        }
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            j10 = j9;
            c0241l03 = c0241l0;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                long m7491b = AbstractC4380k0.m7491b(j8, c5155q);
                WeakHashMap weakHashMap = C0194G0.f664w;
                C0241l0 c0241l04 = new C0241l0(C0222c.m557f(c5155q).f671g, AbstractC12295c.f51961f | AbstractC12295c.f51956a);
                j10 = m7491b;
                i10 = i9 & (-58241);
                c0241l02 = c0241l04;
            } else {
                c5155q.m8500S();
                j10 = j9;
                i10 = i9 & (-58241);
                c0241l02 = c0241l0;
            }
            c5155q.m8537r();
            AbstractC4358f3.m7462a(interfaceC7738q2, null, j8, j10, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-2092683357, new C0150x(c0241l02, c6928a, c6928a2), c5155q), c5155q, (i10 & 14) | 12582912 | ((i10 << 3) & 896), 114);
            c0241l03 = c0241l02;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4436v1(interfaceC7738q, j8, j10, c6928a, c0241l03, c6928a2, i8);
        }
    }

    /* renamed from: b */
    public static final void m7400b(boolean z8, InterfaceC5040a interfaceC5040a, C6928a c6928a, InterfaceC7738q interfaceC7738q, boolean z9, C6928a c6928a2, boolean z10, C4431u1 c4431u1, C5155q c5155q, int i8) {
        boolean z11;
        C4431u1 c4431u12;
        InterfaceC10521b0 m7516a;
        C5155q c5155q2;
        boolean z12;
        c5155q.m8509a0(-1533971045);
        int i9 = i8 | (c5155q.m8522h(z8) ? 4 : 2) | (c5155q.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q.m8520g(interfaceC7738q) ? 2048 : 1024) | 24576 | (c5155q.m8522h(z10) ? 1048576 : 524288) | (c5155q.m8520g(c4431u1) ? 8388608 : 4194304) | 100663296;
        if ((38347923 & i9) == 38347922 && c5155q.m8487E()) {
            c5155q.m8500S();
            z12 = z9;
            c5155q2 = c5155q;
            c4431u12 = c4431u1;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                z11 = true;
            } else {
                c5155q.m8500S();
                z11 = z9;
            }
            c5155q.m8537r();
            c5155q.m8506Y(-782588008);
            Object obj = C5145l.f20694a;
            Object m8497O = c5155q.m8497O();
            if (m8497O == obj) {
                m8497O = AbstractC10303E.m16463q(c5155q);
            }
            C0013n c0013n = (C0013n) m8497O;
            c5155q.m8536q(false);
            C6928a m12224b = AbstractC6929b.m12224b(-1023357515, new C4451y1(c4431u1, z8, z11, c6928a2, z10, c6928a), c5155q);
            c5155q.m8506Y(-782561860);
            C6928a m12224b2 = c6928a2 == null ? null : AbstractC6929b.m12224b(-105269599, new C4456z1(c4431u1, z8, z11, c6928a2), c5155q);
            c5155q.m8536q(false);
            boolean z13 = z11;
            c4431u12 = c4431u1;
            InterfaceC7738q m10227r = AbstractC6079e.m10227r(AbstractC6079e.m10211b(AbstractC6086c.m10241a(interfaceC7738q, z8, c0013n, null, z13, new C3220h(4), interfaceC5040a), 0.0f, f15937d, 1), f15936c, 0.0f, 2);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, true);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10227r);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(z8 ? 1.0f : 0.0f, AbstractC11365d.m18587r(150, 0, null, 6), null, c5155q, 48, 28);
            InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
            long m16042I = AbstractC10102f.m16042I((interfaceC6447b.mo611N(r2) - interfaceC6447b.mo611N(AbstractC4834o.f19326b)) / 2, 0.0f);
            boolean m8520g = c5155q.m8520g(c0013n) | c5155q.m8518f(m16042I);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = new C4593E(c0013n, m16042I);
                c5155q.m8525i0(m8497O2);
            }
            C4593E c4593e = (C4593E) m8497O2;
            if (c6928a2 != null) {
                c5155q.m8506Y(585295320);
                m7516a = AbstractC4447x2.m7516a(5, c5155q);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(585379857);
                m7516a = AbstractC4447x2.m7516a(AbstractC4834o.f19333i, c5155q);
                c5155q.m8536q(false);
            }
            C6928a m12224b3 = AbstractC6929b.m12224b(211026382, new C0140n(m7516a, 4, c4593e), c5155q);
            C6928a m12224b4 = AbstractC6929b.m12224b(-1862011490, new C0150x(m18591b, c4431u12, m7516a, 7), c5155q);
            boolean m8520g2 = c5155q.m8520g(m18591b);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == obj) {
                m8497O3 = new C3106C(m18591b, 1);
                c5155q.m8525i0(m8497O3);
            }
            m7401c(m12224b3, m12224b4, m12224b, m12224b2, z10, (InterfaceC5040a) m8497O3, c5155q, (57344 & (i9 >> 6)) | 438);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            z12 = z13;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4446x1(z8, interfaceC5040a, c6928a, interfaceC7738q, z12, c6928a2, z10, c4431u12, i8);
        }
    }

    /* renamed from: c */
    public static final void m7401c(C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C6928a c6928a4, boolean z8, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        boolean z9;
        InterfaceC5040a interfaceC5040a2;
        boolean z10;
        C6928a c6928a5 = c6928a4;
        c5155q.m8509a0(1498399348);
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
            i9 |= c5155q.m8524i(c6928a5) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8522h(z8) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 131072 : 65536;
        }
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            z9 = z8;
            interfaceC5040a2 = interfaceC5040a;
        } else {
            int i10 = 458752 & i9;
            int i11 = 57344 & i9;
            boolean z11 = ((i9 & 7168) == 2048) | (i10 == 131072) | (i11 == 16384);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (z11 || m8497O == c5112u) {
                m8497O = new C4220B1(interfaceC5040a, c6928a5, z8);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O;
            C7735n c7735n = C7735n.f31624m;
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            int i13 = i9;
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            c6928a.mo3i(c5155q, Integer.valueOf(i13 & 14));
            c6928a2.mo3i(c5155q, Integer.valueOf((i13 >> 3) & 14));
            InterfaceC7738q m10274c = AbstractC6100a.m10274c(c7735n, "icon");
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10274c);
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
            c6928a3.mo3i(c5155q, Integer.valueOf((i13 >> 6) & 14));
            c5155q.m8536q(true);
            c5155q.m8506Y(2145400941);
            if (c6928a4 != null) {
                InterfaceC7738q m10274c2 = AbstractC6100a.m10274c(c7735n, "label");
                boolean z12 = (i11 == 16384) | (i10 == 131072);
                Object m8497O2 = c5155q.m8497O();
                if (z12 || m8497O2 == c5112u) {
                    z9 = z8;
                    interfaceC5040a2 = interfaceC5040a;
                    m8497O2 = new C4215A1(z9, interfaceC5040a2, 0);
                    c5155q.m8525i0(m8497O2);
                } else {
                    z9 = z8;
                    interfaceC5040a2 = interfaceC5040a;
                }
                InterfaceC7738q m10266a = AbstractC6096a.m10266a(m10274c2, (InterfaceC5042c) m8497O2);
                InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
                int i15 = c5155q.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10266a);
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
                c6928a5 = c6928a4;
                z10 = true;
                AbstractC0203L.m521v((i13 >> 9) & 14, c5155q, c6928a5, true);
            } else {
                c6928a5 = c6928a4;
                z9 = z8;
                interfaceC5040a2 = interfaceC5040a;
                z10 = true;
            }
            c5155q.m8536q(false);
            c5155q.m8536q(z10);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4225C1(c6928a, c6928a2, c6928a3, c6928a5, z9, interfaceC5040a2, i8);
        }
    }
}

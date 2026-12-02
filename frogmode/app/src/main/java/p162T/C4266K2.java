package p162T;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6071g;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import p000A.C0013n;
import p070I0.AbstractC1652w0;
import p174U3.AbstractC4759u;
import p179V.AbstractC4841v;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p244c1.AbstractC6452g;
import p244c1.EnumC6458m;
import p277g0.C7365r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10335e;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10535k;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;

/* renamed from: T.K2 */
/* loaded from: classes3.dex */
public final class C4266K2 {

    /* renamed from: a */
    public static final C4266K2 f16088a = new C4266K2();

    /* renamed from: b */
    public static final float f16089b;

    /* renamed from: c */
    public static final float f16090c;

    /* renamed from: d */
    public static final C10535k f16091d;

    static {
        float f8 = AbstractC4841v.f19405e;
        f16089b = f8;
        f16090c = f8;
        f16091d = AbstractC10513V.m16899i();
    }

    /* renamed from: c */
    public static C4231D2 m7407c(C5155q c5155q) {
        return m7409e((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a));
    }

    /* renamed from: d */
    public static void m7408d(InterfaceC10742d interfaceC10742d, long j8, long j9, long j10, float f8, float f9) {
        long m15017b = AbstractC8970b.m15017b(f8, f8);
        long m15017b2 = AbstractC8970b.m15017b(f9, f9);
        C10334d m16111N = AbstractC10108l.m16111N(AbstractC10102f.m16042I(C10333c.m16533f(j8), 0.0f), AbstractC10102f.m16043J(C10336f.m16555e(j9), C10336f.m16552b(j9)));
        C10335e c10335e = new C10335e(m16111N.f44135a, m16111N.f44136b, m16111N.f44137c, m16111N.f44138d, m15017b, m15017b2, m15017b2, m15017b);
        C10535k c10535k = f16091d;
        AbstractC10303E.m16450d(c10535k, c10335e);
        AbstractC10303E.m16456j(interfaceC10742d, c10535k, j10, null, 60);
        c10535k.f44698a.rewind();
    }

    /* renamed from: e */
    public static C4231D2 m7409e(C4370i0 c4370i0) {
        C4231D2 c4231d2 = c4370i0.f16766V;
        if (c4231d2 != null) {
            return c4231d2;
        }
        float f8 = AbstractC4841v.f19401a;
        C4231D2 c4231d22 = new C4231D2(AbstractC4380k0.m7492c(c4370i0, 26), AbstractC4380k0.m7492c(c4370i0, 26), AbstractC4380k0.m7492c(c4370i0, 32), AbstractC4380k0.m7492c(c4370i0, 32), AbstractC4380k0.m7492c(c4370i0, 26), AbstractC10513V.m16905o(C10548x.m17061c(0.38f, AbstractC4380k0.m7492c(c4370i0, 18)), c4370i0.f16783p), C10548x.m17061c(0.38f, AbstractC4380k0.m7492c(c4370i0, 18)), C10548x.m17061c(0.12f, AbstractC4380k0.m7492c(c4370i0, 18)), C10548x.m17061c(0.12f, AbstractC4380k0.m7492c(c4370i0, 18)), C10548x.m17061c(0.38f, AbstractC4380k0.m7492c(c4370i0, 18)));
        c4370i0.f16766V = c4231d22;
        return c4231d22;
    }

    /* renamed from: a */
    public final void m7410a(C0013n c0013n, InterfaceC7738q interfaceC7738q, C4231D2 c4231d2, boolean z8, long j8, C5155q c5155q, int i8) {
        InterfaceC7738q interfaceC7738q2;
        long j9;
        InterfaceC7738q interfaceC7738q3;
        long j10;
        c5155q.m8509a0(-290277409);
        int i9 = i8 | (c5155q.m8520g(c0013n) ? 4 : 2) | 48 | (c5155q.m8520g(c4231d2) ? 256 : 128) | (c5155q.m8522h(z8) ? 2048 : 1024) | 24576;
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q3 = interfaceC7738q;
            j10 = j8;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                interfaceC7738q2 = C7735n.f31624m;
                j9 = AbstractC4300S2.f16298c;
            } else {
                c5155q.m8500S();
                interfaceC7738q2 = interfaceC7738q;
                j9 = j8;
            }
            c5155q.m8537r();
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C7365r();
                c5155q.m8525i0(m8497O);
            }
            C7365r c7365r = (C7365r) m8497O;
            boolean z9 = (i9 & 14) == 4;
            Object m8497O2 = c5155q.m8497O();
            if (z9 || m8497O2 == c5112u) {
                m8497O2 = new C4241F2(c0013n, c7365r, null);
                c5155q.m8525i0(m8497O2);
            }
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, c0013n);
            long floatToRawIntBits = !c7365r.isEmpty() ? (Float.floatToRawIntBits(AbstractC6452g.m11071b(j9) / 2) << 32) | (Float.floatToRawIntBits(AbstractC6452g.m11070a(j9)) & 4294967295L) : j9;
            FillElement fillElement = AbstractC6079e.f24406a;
            InterfaceC7738q m10185a = AbstractC6071g.m10185a(AbstractC6079e.m10222m(interfaceC7738q2, AbstractC6452g.m11071b(floatToRawIntBits), AbstractC6452g.m11070a(floatToRawIntBits)), c0013n);
            long j11 = z8 ? c4231d2.f15872a : c4231d2.f15877f;
            float f8 = AbstractC4841v.f19401a;
            AbstractC4759u.m7893n(c5155q, AbstractC6065a.m10176b(m10185a, j11, AbstractC4447x2.m7516a(5, c5155q)));
            interfaceC7738q3 = interfaceC7738q2;
            j10 = j9;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4246G2(this, c0013n, interfaceC7738q3, c4231d2, z8, j10, i8);
        }
    }

    /* renamed from: b */
    public final void m7411b(C4312V2 c4312v2, C7735n c7735n, boolean z8, C4231D2 c4231d2, InterfaceC5044e interfaceC5044e, C4323Y1 c4323y1, float f8, float f9, C5155q c5155q, int i8) {
        int i9;
        float f10;
        InterfaceC5044e interfaceC5044e2;
        float f11;
        C4323Y1 c4323y12;
        int i10;
        C7735n c7735n2;
        C5112U c5112u;
        long j8;
        long j9;
        long j10;
        C5155q c5155q2;
        C7735n c7735n3;
        InterfaceC7738q interfaceC7738q;
        int i11;
        float f12;
        float f13;
        float f14;
        float f15;
        InterfaceC5044e interfaceC5044e3;
        C4323Y1 c4323y13;
        C7735n c7735n4;
        c5155q.m8509a0(49984771);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c4312v2) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        int i12 = i9 | 48;
        if ((i8 & 384) == 0) {
            i12 |= c5155q.m8522h(z8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i12 |= c5155q.m8520g(c4231d2) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i12 |= 8192;
        }
        int i13 = i12 | 14352384;
        if ((100663296 & i8) == 0) {
            i13 |= c5155q.m8520g(this) ? 67108864 : 33554432;
        }
        if ((38347923 & i13) == 38347922 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n4 = c7735n;
            interfaceC5044e3 = interfaceC5044e;
            c4323y13 = c4323y1;
            f14 = f8;
            f15 = f9;
            c5155q2 = c5155q;
        } else {
            c5155q.m8502U();
            int i14 = i8 & 1;
            C5112U c5112u2 = C5145l.f20694a;
            if (i14 == 0 || c5155q.m8485C()) {
                C7735n c7735n5 = C7735n.f31624m;
                boolean z9 = ((i13 & 896) == 256) | ((((i13 & 7168) ^ 3072) > 2048 && c5155q.m8520g(c4231d2)) || (i13 & 3072) == 2048);
                Object m8497O = c5155q.m8497O();
                if (z9 || m8497O == c5112u2) {
                    m8497O = new C4251H2(c4231d2, z8);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5044e interfaceC5044e4 = (InterfaceC5044e) m8497O;
                C4323Y1 c4323y14 = C4323Y1.f16432p;
                f10 = AbstractC4300S2.f16299d;
                interfaceC5044e2 = interfaceC5044e4;
                f11 = AbstractC4300S2.f16300e;
                c4323y12 = c4323y14;
                i10 = i13 & (-57345);
                c7735n2 = c7735n5;
            } else {
                c5155q.m8500S();
                interfaceC5044e2 = interfaceC5044e;
                c4323y12 = c4323y1;
                f10 = f8;
                f11 = f9;
                i10 = i13 & (-57345);
                c7735n2 = c7735n;
            }
            c5155q.m8537r();
            float f16 = f11;
            long m7385a = c4231d2.m7385a(z8, false);
            InterfaceC5044e interfaceC5044e5 = interfaceC5044e2;
            long m7385a2 = c4231d2.m7385a(z8, true);
            if (z8) {
                c5112u = c5112u2;
                j8 = c4231d2.f15876e;
            } else {
                c5112u = c5112u2;
                j8 = c4231d2.f15881j;
            }
            if (z8) {
                j9 = m7385a2;
                j10 = c4231d2.f15874c;
            } else {
                j9 = m7385a2;
                j10 = c4231d2.f15879h;
            }
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n2, 1.0f), AbstractC4300S2.f16296a);
            float f17 = c5155q.m8530l(AbstractC1652w0.f5732l) == EnumC6458m.f26000n ? 180.0f : 0.0f;
            if (f17 != 0.0f) {
                m10216g = AbstractC6096a.m10267b(m10216g, 0.0f, 0.0f, 0.0f, 0.0f, f17, null, false, 130815);
            }
            boolean m8524i = ((i10 & 3670016) == 1048576) | c5155q.m8524i(c4312v2) | c5155q.m8518f(m7385a) | c5155q.m8518f(j9) | c5155q.m8518f(j8) | c5155q.m8518f(j10) | ((29360128 & i10) == 8388608) | c5155q.m8520g(interfaceC5044e5) | ((458752 & i10) == 131072);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == c5112u) {
                c5155q2 = c5155q;
                c7735n3 = c7735n2;
                interfaceC7738q = m10216g;
                i11 = 0;
                long j11 = j10;
                f12 = f16;
                f13 = f10;
                C4256I2 c4256i2 = new C4256I2(c4312v2, m7385a, j9, j8, j11, f13, f12, interfaceC5044e5, c4323y12);
                c5155q2.m8525i0(c4256i2);
                m8497O2 = c4256i2;
            } else {
                f12 = f16;
                c5155q2 = c5155q;
                c7735n3 = c7735n2;
                f13 = f10;
                interfaceC7738q = m10216g;
                i11 = 0;
            }
            AbstractC8970b.m15016a(i11, (InterfaceC5042c) m8497O2, c5155q2, interfaceC7738q);
            f14 = f13;
            f15 = f12;
            interfaceC5044e3 = interfaceC5044e5;
            c4323y13 = c4323y12;
            c7735n4 = c7735n3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4261J2(this, c4312v2, c7735n4, z8, c4231d2, interfaceC5044e3, c4323y13, f14, f15, i8);
        }
    }
}

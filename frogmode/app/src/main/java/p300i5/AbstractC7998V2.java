package p300i5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.LayoutWeightElement;
import java.util.Arrays;
import java.util.List;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p091K4.C1995A1;
import p100L4.C2792A;
import p121O0.AbstractC3225m;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.C3846X0;
import p150R4.C3872d;
import p150R4.C3979y1;
import p159S4.C4055A;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p162T.C4272L3;
import p167T4.C4577u;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p228a5.C5975b0;
import p239b5.C6362M;
import p244c1.InterfaceC6447b;
import p251d.C6786J;
import p251d.InterfaceC6788L;
import p260e.AbstractC6921i;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.C6976W;
import p264e5.C7001k0;
import p266e7.AbstractC7049p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10519a0;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;
import p408v0.C11420J;
import p408v0.C11428g;
import p442z0.AbstractC12295c;

/* renamed from: i5.V2 */
/* loaded from: classes3.dex */
public abstract class AbstractC7998V2 {

    /* renamed from: a */
    public static final float f33537a = 12;

    /* renamed from: b */
    public static final float f33538b = 6;

    /* renamed from: c */
    public static final float f33539c = 28;

    /* renamed from: d */
    public static final float f33540d = 400;

    /* renamed from: e */
    public static final float f33541e = 4;

    /* renamed from: f */
    public static final float f33542f = 48;

    /* renamed from: g */
    public static final long f33543g = AbstractC10513V.m16895e(4294914127L);

    /* renamed from: a */
    public static final void m13679a(final float f8, final float f9, final boolean z8, final InterfaceC7738q interfaceC7738q, final List list, final float f10, C5155q c5155q, final int i8) {
        c5155q.m8509a0(1126333248);
        int i9 = i8 | (c5155q.m8514d(f8) ? 4 : 2) | (c5155q.m8514d(f9) ? 32 : 16) | (c5155q.m8522h(z8) ? 256 : 128) | (c5155q.m8520g(interfaceC7738q) ? 2048 : 1024) | (c5155q.m8524i(list) ? 16384 : 8192) | (c5155q.m8514d(f10) ? 131072 : 65536);
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            long j8 = C10548x.f44717e;
            final long m17061c = z8 ? j8 : C10548x.m17061c(0.38f, j8);
            final long m17061c2 = C10548x.m17061c(z8 ? 0.5f : 0.24f, j8);
            final long m17061c3 = C10548x.m17061c(z8 ? 0.3f : 0.16f, j8);
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), f10);
            c5155q.m8506Y(-1224400529);
            boolean m8518f = ((i9 & 112) == 32) | c5155q.m8518f(m17061c3) | c5155q.m8518f(m17061c2) | ((i9 & 14) == 4) | c5155q.m8518f(m17061c) | c5155q.m8524i(list);
            Object m8497O = c5155q.m8497O();
            if (m8518f || m8497O == C5145l.f20694a) {
                InterfaceC5042c interfaceC5042c = new InterfaceC5042c() { // from class: i5.O2
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj) {
                        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                        AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                        float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c()) / 2.0f;
                        AbstractC7998V2.m13680b(interfaceC10742d, m16552b, m17061c3, 1.0f);
                        float f11 = f9;
                        float f12 = f8;
                        AbstractC7998V2.m13680b(interfaceC10742d, m16552b, m17061c2, Math.max(f11, f12));
                        AbstractC7998V2.m13680b(interfaceC10742d, m16552b, m17061c, f12);
                        AbstractC8294z3.m13883a(interfaceC10742d, list, 0.0f, C10336f.m16555e(interfaceC10742d.mo2902c()), m16552b, C10336f.m16552b(interfaceC10742d.mo2902c()));
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(interfaceC5042c);
                m8497O = interfaceC5042c;
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O, c5155q, m10216g);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(f8, f9, z8, interfaceC7738q, list, f10, i8) { // from class: i5.P2

                /* renamed from: m */
                public final /* synthetic */ float f33169m;

                /* renamed from: n */
                public final /* synthetic */ float f33170n;

                /* renamed from: o */
                public final /* synthetic */ boolean f33171o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC7738q f33172p;

                /* renamed from: q */
                public final /* synthetic */ List f33173q;

                /* renamed from: r */
                public final /* synthetic */ float f33174r;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    List list2 = this.f33173q;
                    float f11 = this.f33174r;
                    AbstractC7998V2.m13679a(this.f33169m, this.f33170n, this.f33171o, this.f33172p, list2, f11, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m13680b(InterfaceC10742d interfaceC10742d, float f8, long j8, float f9) {
        if (f9 <= 0.0f) {
            return;
        }
        interfaceC10742d.mo2897Q(j8, AbstractC10102f.m16042I(0.0f, f8), AbstractC10102f.m16042I(AbstractC3487a.m6300D(f9, 0.0f, 1.0f) * C10336f.m16555e(interfaceC10742d.mo2902c()), f8), C10336f.m16552b(interfaceC10742d.mo2902c()), (r19 & 16) != 0 ? 0 : 1);
    }

    /* renamed from: c */
    public static final void m13681c(float f8, C7735n c7735n, C5155q c5155q, int i8) {
        int i9;
        C7735n c7735n2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-589610784);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q2.m8514d(f8) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if (((i9 | 48) & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = new C8103g2(7);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10214e, false, (InterfaceC5042c) m8497O);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(9), C7723b.f31609w, c5155q2, 54);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m5612a);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10216g(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f8), AbstractC1523g.m3265a());
            C2792A c2792a = AbstractC10513V.f44630a;
            long j8 = f33543g;
            AbstractC0254s.m583a(AbstractC6065a.m10176b(m16047N, j8, c2792a), c5155q2, 0);
            AbstractC4237E3.m7395b("LIVE", null, j8, AbstractC3488b.m6368I(12), C4871t.f19476w, null, AbstractC3488b.m6367H(1.8d), null, 0L, 0, false, 0, 0, null, null, c5155q, 12782982, 0, 130898);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7917M2(f8, c7735n2, i8, 1);
        }
    }

    /* renamed from: d */
    public static final void m13682d(String str, C11428g c11428g, InterfaceC5040a interfaceC5040a, C7735n c7735n, boolean z8, boolean z9, C5155q c5155q, int i8) {
        int i9;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        C7735n c7735n2;
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q.m8509a0(1115921577);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        int i11 = i9 | (c5155q.m8520g(c11428g) ? 32 : 16);
        if ((i8 & 384) == 0) {
            i11 |= c5155q.m8524i(interfaceC5040a) ? 256 : 128;
        }
        int i12 = i11 | 207872;
        if ((74899 & i12) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
            z12 = z8;
            z11 = z9;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                c7735n = C7735n.f31624m;
                z8 = ((C8144k3) c5155q.m8530l(AbstractC8154l3.f34756a)).f34702k;
                i10 = i12 & (-57345);
                z10 = true;
            } else {
                c5155q.m8500S();
                i10 = i12 & (-57345);
                z10 = z9;
            }
            C7735n c7735n3 = c7735n;
            boolean z13 = z8;
            c5155q.m8537r();
            m13683e(str, AbstractC10108l.m16140s0(c11428g, c5155q), interfaceC5040a, c7735n3, z13, z10, c5155q, (i10 & 14) | 64 | (i10 & 896) | 199680);
            z11 = z10;
            z12 = z13;
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7897K2(str, c11428g, interfaceC5040a, c7735n2, z12, z11, i8, 2);
        }
    }

    /* renamed from: e */
    public static final void m13683e(String str, C11420J c11420j, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, boolean z9, C5155q c5155q, int i8) {
        int i9;
        InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(c11420j, "painter");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q2.m8509a0(-1748705482);
        if ((i8 & 6) == 0) {
            i9 = (c5155q2.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8524i(c11420j) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5040a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i9 |= c5155q2.m8520g(interfaceC7738q2) ? 2048 : 1024;
        } else {
            interfaceC7738q2 = interfaceC7738q;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q2.m8522h(z8) ? 16384 : 8192;
        }
        if ((i8 & 196608) == 0) {
            i9 |= c5155q2.m8522h(z9) ? 131072 : 65536;
        }
        int i10 = i9;
        if ((74899 & i10) == 74898 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            c5155q2.m8502U();
            int i11 = i8 & 1;
            C7735n c7735n = C7735n.f31624m;
            if (i11 != 0 && !c5155q2.m8485C()) {
                c5155q2.m8500S();
            }
            c5155q2.m8537r();
            c5155q2.m8506Y(-1173736640);
            if (!z8) {
                int i12 = i10 << 3;
                m13688j(str, c11420j, z9, interfaceC5040a, interfaceC7738q2, c5155q2, (i10 & 126) | ((i10 >> 9) & 896) | (i12 & 7168) | (i12 & 57344));
                c5155q2.m8536q(false);
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C7897K2(str, c11420j, interfaceC5040a, interfaceC7738q, z8, z9, i8, 0);
                    return;
                }
                return;
            }
            c5155q2.m8536q(false);
            C1522f m3266b = AbstractC1523g.m3266b(20);
            float f8 = z9 ? 1.0f : 0.35f;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3692p.m6856a(interfaceC7738q, m6858c, m3266b, 0.0f, c5155q2, (i10 >> 9) & 14, 4), m3266b), m6858c.m6859a(C10548x.m17061c(0.42f, C10548x.f44714b)), m3266b), z9, null, null, interfaceC5040a, 6), z8 ? 12 : 10, 8);
            c5155q2.m8506Y(5004770);
            int i13 = i10 & 14;
            boolean z10 = i13 == 4;
            Object m8497O = c5155q2.m8497O();
            if (z10 || m8497O == C5145l.f20694a) {
                m8497O = new C1995A1(str, 20);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10198i, false, (InterfaceC5042c) m8497O);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(7), C7723b.f31609w, c5155q2, 54);
            int i14 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m5612a);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            long j8 = C10548x.f44717e;
            c5155q2 = c5155q2;
            AbstractC4239F0.m7397a(c11420j, null, AbstractC6079e.m10221l(c7735n, 18), m6858c.m6864f(C10548x.m17061c(f8, j8)), c5155q2, ((i10 >> 3) & 14) | 432, 0);
            c5155q2.m8506Y(-2025584090);
            if (z8) {
                AbstractC4237E3.m7395b(str, null, m6858c.m6864f(C10548x.m17061c(f8, j8)), 0L, C4871t.f19473t, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, i13 | 196608, 3504, 51162);
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C7897K2(str, c11420j, interfaceC5040a, interfaceC7738q, z8, z9, i8, 1);
        }
    }

    /* renamed from: f */
    public static final void m13684f(float f8, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        int i10;
        c5155q.m8509a0(-260807859);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else {
            i10 = (c5155q.m8514d(f8) ? 4 : 2) | i8;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i11 != 0) {
                f8 = 0;
            }
            int mo611N = ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo611N(f8);
            c5155q.m8506Y(5004770);
            boolean m8516e = c5155q.m8516e(mo611N);
            Object m8497O = c5155q.m8497O();
            if (m8516e || m8497O == C5145l.f20694a) {
                m8497O = new C4577u(mo611N, 1);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O;
            c5155q.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            int i12 = c5155q.f20740P;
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC0203L.m521v(6, c5155q, c6928a, true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7917M2(f8, c6928a, i8, i9);
        }
    }

    /* renamed from: g */
    public static final void m13685g(int i8, C5155q c5155q) {
        C5155q c5155q2;
        c5155q.m8509a0(1567439350);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            InterfaceC6788L m12216a = AbstractC6921i.m12216a(c5155q);
            C6786J mo3759a = m12216a != null ? m12216a.mo3759a() : null;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q));
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 6, 4);
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(mo3759a);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C7887J2(mo3759a, 0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, false, m6866h, AbstractC6929b.m12224b(-1199787949, new C3846X0(m6858c, 8), c5155q), c5155q, 196608, 20);
            c5155q2 = c5155q;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6976W(i8, 8);
        }
    }

    /* renamed from: h */
    public static final void m13686h(InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8) {
        InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2;
        AbstractC5444k.m9028h(interfaceC7738q, "modifier");
        c5155q.m8509a0(-455532242);
        int i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
            c5155q2 = c5155q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            c5155q2 = c5155q;
            AbstractC12295c.m19524a(interfaceC7738q2, null, false, AbstractC6929b.m12224b(-1873254012, new C7001k0(c6928a, 2), c5155q), c5155q2, (i9 & 14) | 3072, 6);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5975b0(interfaceC7738q2, c6928a, i8, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0061  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13687i(int i8, int i9, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, C11428g c11428g, boolean z8) {
        String str2;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        InterfaceC7738q interfaceC7738q2;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q.m8509a0(-1482154270);
        if ((i8 & 6) == 0) {
            str2 = str;
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            str2 = str;
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(c11428g) ? 32 : 16;
        }
        int i12 = i9 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            z9 = z8;
            i10 |= c5155q.m8522h(z9) ? 256 : 128;
            if ((i8 & 3072) == 0) {
                i10 |= c5155q.m8524i(interfaceC5040a) ? 2048 : 1024;
            }
            i11 = i9 & 16;
            if (i11 == 0) {
                i10 |= 24576;
            } else if ((i8 & 24576) == 0) {
                i10 |= c5155q.m8520g(interfaceC7738q) ? 16384 : 8192;
            }
            if ((i10 & 9363) == 9362 || !c5155q.m8487E()) {
                boolean z11 = i12 == 0 ? true : z9;
                InterfaceC7738q interfaceC7738q3 = i11 == 0 ? C7735n.f31624m : interfaceC7738q;
                m13688j(str2, AbstractC10108l.m16140s0(c11428g, c5155q), z11, interfaceC5040a, interfaceC7738q3, c5155q, (i10 & 57344) | (i10 & 14) | 64 | (i10 & 896) | (i10 & 7168));
                z10 = z11;
                interfaceC7738q2 = interfaceC7738q3;
            } else {
                c5155q.m8500S();
                interfaceC7738q2 = interfaceC7738q;
                z10 = z9;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C6362M(str, c11428g, z10, interfaceC5040a, interfaceC7738q2, i8, i9);
                return;
            }
            return;
        }
        z9 = z8;
        if ((i8 & 3072) == 0) {
        }
        i11 = i9 & 16;
        if (i11 == 0) {
        }
        if ((i10 & 9363) == 9362) {
        }
        if (i12 == 0) {
        }
        if (i11 == 0) {
        }
        m13688j(str2, AbstractC10108l.m16140s0(c11428g, c5155q), z11, interfaceC5040a, interfaceC7738q3, c5155q, (i10 & 57344) | (i10 & 14) | 64 | (i10 & 896) | (i10 & 7168));
        z10 = z11;
        interfaceC7738q2 = interfaceC7738q3;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: j */
    public static final void m13688j(String str, C11420J c11420j, boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        AbstractC5444k.m9028h(c11420j, "painter");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q.m8509a0(-442459921);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(c11420j) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8522h(z8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 16384 : 8192;
        }
        int i10 = i9;
        if ((i10 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean m6847i = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i();
            float f8 = m6847i ? 48 : 36;
            float f9 = m6847i ? 24 : 19;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q));
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(interfaceC7738q, 48);
            c5155q.m8506Y(5004770);
            boolean z9 = (i10 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            if (z9 || m8497O == C5145l.f20694a) {
                m8497O = new C1995A1(str, 21);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7468c(interfaceC5040a, AbstractC3692p.m6856a(AbstractC3225m.m5612a(m10221l, false, (InterfaceC5042c) m8497O), m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 0, 4), z8, m6866h, AbstractC6929b.m12224b(-1549452238, new C7962R2(f8, m6858c, m6847i, z8, f9, c11420j), c5155q), c5155q, ((i10 >> 9) & 14) | 196608 | (i10 & 896), 16);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4055A(str, c11420j, z8, interfaceC5040a, interfaceC7738q, i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019f  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13689k(final String str, final String str2, final boolean z8, final long j8, final long j9, long j10, final boolean z9, final boolean z10, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final InterfaceC5040a interfaceC5040a4, final InterfaceC5040a interfaceC5040a5, final InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, final InterfaceC5040a interfaceC5040a6, final List list, final InterfaceC5042c interfaceC5042c2, final boolean z11, final C8025Y2 c8025y2, final boolean z12, boolean z13, final C6928a c6928a, final C6928a c6928a2, final C6928a c6928a3, C5155q c5155q, final int i8, final int i9, final int i10, final int i11) {
        int i12;
        String str3;
        long j11;
        int i13;
        int i14;
        int i15;
        int i16;
        Object m8497O;
        final boolean z14;
        final long j12;
        final InterfaceC7738q interfaceC7738q2;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(interfaceC5040a, "onPrevious");
        AbstractC5444k.m9028h(interfaceC5040a2, "onRewind");
        AbstractC5444k.m9028h(interfaceC5040a3, "onPlayPause");
        AbstractC5444k.m9028h(interfaceC5040a4, "onForward");
        AbstractC5444k.m9028h(interfaceC5040a5, "onNext");
        AbstractC5444k.m9028h(interfaceC5042c, "onSeek");
        c5155q2.m8509a0(-1116260503);
        if ((i8 & 6) == 0) {
            i12 = (c5155q2.m8520g(str) ? 4 : 2) | i8;
        } else {
            i12 = i8;
        }
        if ((i8 & 48) == 0) {
            str3 = str2;
            i12 |= c5155q2.m8520g(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        if ((i8 & 384) == 0) {
            i12 |= c5155q2.m8522h(z8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i12 |= c5155q2.m8518f(j8) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i12 |= c5155q2.m8518f(j9) ? 16384 : 8192;
        }
        int i17 = i11 & 32;
        if (i17 != 0) {
            i12 |= 196608;
            j11 = j10;
        } else {
            j11 = j10;
            if ((i8 & 196608) == 0) {
                i12 |= c5155q2.m8518f(j11) ? 131072 : 65536;
            }
        }
        if ((i8 & 1572864) == 0) {
            i12 |= c5155q2.m8522h(z9) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i12 |= c5155q2.m8522h(z10) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i12 |= c5155q2.m8524i(interfaceC5040a) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i12 |= c5155q2.m8524i(interfaceC5040a2) ? 536870912 : 268435456;
        }
        if ((i9 & 6) == 0) {
            i13 = i9 | (c5155q2.m8524i(interfaceC5040a3) ? 4 : 2);
        } else {
            i13 = i9;
        }
        if ((i9 & 48) == 0) {
            i13 |= c5155q2.m8524i(interfaceC5040a4) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i13 |= c5155q2.m8524i(interfaceC5040a5) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i13 |= c5155q2.m8524i(interfaceC5042c) ? 2048 : 1024;
        }
        int i18 = i13;
        int i19 = i11 & 16384;
        if (i19 != 0) {
            i18 |= 24576;
            i14 = i19;
        } else {
            i14 = i19;
            if ((i9 & 24576) == 0) {
                i18 |= c5155q2.m8520g(interfaceC7738q) ? 16384 : 8192;
                if ((i9 & 196608) == 0) {
                    i18 |= c5155q2.m8524i(interfaceC5040a6) ? 131072 : 65536;
                }
                if ((i9 & 1572864) == 0) {
                    i18 |= c5155q2.m8524i(list) ? 1048576 : 524288;
                }
                if ((i9 & 12582912) == 0) {
                    i18 |= c5155q2.m8524i(interfaceC5042c2) ? 8388608 : 4194304;
                }
                if ((i9 & 100663296) == 0) {
                    i18 |= c5155q2.m8522h(z11) ? 67108864 : 33554432;
                }
                if ((i9 & 805306368) == 0) {
                    i18 |= c5155q2.m8520g(c8025y2) ? 536870912 : 268435456;
                }
                if ((i10 & 6) != 0) {
                    i15 = i10 | (c5155q2.m8522h(z12) ? 4 : 2);
                } else {
                    i15 = i10;
                }
                i16 = i11 & 2097152;
                if (i16 == 0) {
                    i15 |= 48;
                } else if ((i10 & 48) == 0) {
                    i15 |= c5155q2.m8522h(z13) ? 32 : 16;
                }
                if ((i10 & 384) == 0) {
                    i15 |= c5155q2.m8524i(c6928a) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    i15 |= c5155q2.m8524i(c6928a2) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    i15 |= c5155q2.m8524i(c6928a3) ? 16384 : 8192;
                }
                int i20 = i15;
                if ((i12 & 306783379) != 306783378 && (i18 & 306783379) == 306783378 && (i20 & 9363) == 9362 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                    interfaceC7738q2 = interfaceC7738q;
                    z14 = z13;
                    j12 = j11;
                } else {
                    long j13 = i17 == 0 ? 0L : j11;
                    InterfaceC7738q interfaceC7738q3 = i14 == 0 ? C7735n.f31624m : interfaceC7738q;
                    boolean z15 = i16 == 0 ? false : z13;
                    c5155q2.m8506Y(1849434622);
                    m8497O = c5155q2.m8497O();
                    if (m8497O == C5145l.f20694a) {
                        m8497O = AbstractC5157r.m8564S(null, C5112U.f20651r);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    boolean z16 = z15;
                    c5155q2 = c5155q;
                    m13686h(interfaceC7738q3.mo483j(AbstractC6079e.f24408c), AbstractC6929b.m12224b(-1700228980, new C7989U2(str, str3, z11, c8025y2, interfaceC5040a6, z16, z12, interfaceC5042c2, c6928a, z9, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, z10, interfaceC5040a5, z8, j8, j9, j13, interfaceC5042c, list, (InterfaceC5122Z) m8497O, c6928a2, c6928a3), c5155q2), c5155q2, 48);
                    z14 = z16;
                    j12 = j13;
                    interfaceC7738q2 = interfaceC7738q3;
                }
                m8541v = c5155q2.m8541v();
                if (m8541v == null) {
                    m8541v.f20721d = new InterfaceC5044e() { // from class: i5.N2
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                            int m8587h02 = AbstractC5157r.m8587h0(i9);
                            int m8587h03 = AbstractC5157r.m8587h0(i10);
                            C6928a c6928a4 = c6928a;
                            C6928a c6928a5 = c6928a2;
                            C6928a c6928a6 = c6928a3;
                            int i21 = i11;
                            AbstractC7998V2.m13689k(str, str2, z8, j8, j9, j12, z9, z10, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5042c, interfaceC7738q2, interfaceC5040a6, list, interfaceC5042c2, z11, c8025y2, z12, z14, c6928a4, c6928a5, c6928a6, (C5155q) obj, m8587h0, m8587h02, m8587h03, i21);
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
        }
        if ((i9 & 196608) == 0) {
        }
        if ((i9 & 1572864) == 0) {
        }
        if ((i9 & 12582912) == 0) {
        }
        if ((i9 & 100663296) == 0) {
        }
        if ((i9 & 805306368) == 0) {
        }
        if ((i10 & 6) != 0) {
        }
        i16 = i11 & 2097152;
        if (i16 == 0) {
        }
        if ((i10 & 384) == 0) {
        }
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        int i202 = i15;
        if ((i12 & 306783379) != 306783378) {
        }
        if (i17 == 0) {
        }
        if (i14 == 0) {
        }
        if (i16 == 0) {
        }
        c5155q2.m8506Y(1849434622);
        m8497O = c5155q2.m8497O();
        if (m8497O == C5145l.f20694a) {
        }
        c5155q2.m8536q(false);
        boolean z162 = z15;
        c5155q2 = c5155q;
        m13686h(interfaceC7738q3.mo483j(AbstractC6079e.f24408c), AbstractC6929b.m12224b(-1700228980, new C7989U2(str, str3, z11, c8025y2, interfaceC5040a6, z162, z12, interfaceC5042c2, c6928a, z9, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, z10, interfaceC5040a5, z8, j8, j9, j13, interfaceC5042c, list, (InterfaceC5122Z) m8497O, c6928a2, c6928a3), c5155q2), c5155q2, 48);
        z14 = z162;
        j12 = j13;
        interfaceC7738q2 = interfaceC7738q3;
        m8541v = c5155q2.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: l */
    public static final void m13690l(C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        C6076b c6076b = C6076b.f24403a;
        c5155q.m8509a0(-1585127923);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c6076b) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            m13686h(c6076b.m10202b(), AbstractC6929b.m12224b(-1600554960, new C7001k0(c6928a, 3), c5155q), c5155q, 48);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3872d(c6928a, i8, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13691m(final String str, C7735n c7735n, final long j8, float f8, C5155q c5155q, final int i8, final int i9) {
        float f9;
        int i10;
        final C7735n c7735n2;
        final float f10;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "text");
        c5155q2.m8509a0(-1726489539);
        int i11 = (c5155q2.m8520g(str) ? 4 : 2) | i8 | 48 | (c5155q2.m8518f(j8) ? 256 : 128);
        int i12 = i9 & 8;
        if (i12 != 0) {
            i11 |= 3072;
        } else if ((i8 & 3072) == 0) {
            f9 = f8;
            i11 |= c5155q2.m8514d(f9) ? 2048 : 1024;
            if ((i11 & 1171) == 1170 || !c5155q2.m8487E()) {
                C7735n c7735n3 = C7735n.f31624m;
                float f11 = i12 == 0 ? 1.0f : f9;
                float f12 = 10;
                long j9 = C10548x.f44717e;
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(c7735n3, AbstractC1523g.m3266b(f12)), C10548x.m17061c(0.46f, C10548x.f44714b), AbstractC10513V.f44630a), 1, C10548x.m17061c(0.18f, j9), AbstractC1523g.m3266b(f12)), 9, 3);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                i10 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                AbstractC4237E3.m7395b(str, null, C10548x.m17061c(f11, j9), j8, C4871t.f19473t, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, (i11 & 14) | 196608 | ((i11 << 3) & 7168), 0, 65490);
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
                c7735n2 = c7735n3;
                f10 = f11;
            } else {
                c5155q2.m8500S();
                c7735n2 = c7735n;
                f10 = f9;
            }
            m8541v = c5155q2.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new InterfaceC5044e() { // from class: i5.L2
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                        float f13 = f10;
                        AbstractC7998V2.m13691m(str, c7735n2, j8, f13, (C5155q) obj, m8587h0, i9);
                        return C0900B.f3255a;
                    }
                };
                return;
            }
            return;
        }
        f9 = f8;
        if ((i11 & 1171) == 1170) {
        }
        C7735n c7735n32 = C7735n.f31624m;
        if (i12 == 0) {
        }
        float f122 = 10;
        long j92 = C10548x.f44717e;
        InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(c7735n32, AbstractC1523g.m3266b(f122)), C10548x.m17061c(0.46f, C10548x.f44714b), AbstractC10513V.f44630a), 1, C10548x.m17061c(0.18f, j92), AbstractC1523g.m3266b(f122)), 9, 3);
        InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
        i10 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10198i2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e2);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
        C1386i c1386i2 = C1390k.f4896g;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i2);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
        AbstractC4237E3.m7395b(str, null, C10548x.m17061c(f11, j92), j8, C4871t.f19473t, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, (i11 & 14) | 196608 | ((i11 << 3) & 7168), 0, 65490);
        c5155q2 = c5155q;
        c5155q2.m8536q(true);
        c7735n2 = c7735n32;
        f10 = f11;
        m8541v = c5155q2.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: n */
    public static final void m13692n(String str, String str2, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C7735n c7735n;
        InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-639378523);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2) | (c5155q2.m8520g(str2) ? 32 : 16) | 384;
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            C10519a0 c10519a0 = new C10519a0(C10548x.m17061c(0.75f, C10548x.f44714b), AbstractC10102f.m16042I(0.0f, 2.0f), 7.0f);
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n2, 0.62f), 4, 2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(1), C7723b.f31611y, c5155q2, 6);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            c5155q2.m8506Y(-748460089);
            if (AbstractC7049p.m12354c1(str)) {
                c7735n = c7735n2;
            } else {
                c7735n = c7735n2;
                AbstractC7808B3.m13453a(str, 34, 220, AbstractC6075a.m10201l(c7735n2, 0.0f, 0.0f, 0.0f, 3, 7), AbstractC6929b.m12224b(-403227734, new C3979y1(c10519a0, 15, str), c5155q2), c5155q2, (i9 & 14) | 28080);
            }
            boolean z8 = false;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-748438262);
            if (!AbstractC7049p.m12354c1(str2)) {
                AbstractC4237E3.m7395b(str2, null, C10548x.m17061c(0.85f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, C3617M.m6723a(((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16151l, 0L, 0L, null, null, 0L, c10519a0, null, 0, 0L, null, 16769023), c5155q, ((i9 >> 3) & 14) | 384, 3120, 55290);
                c5155q2 = c5155q;
                z8 = false;
            }
            c5155q2.m8536q(z8);
            c5155q2.m8536q(true);
            interfaceC7738q2 = c7735n;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7877I2(str, str2, interfaceC7738q2, i8, 0);
        }
    }

    /* renamed from: o */
    public static final String m13693o(long j8) {
        if (j8 < 0) {
            j8 = 0;
        }
        long j9 = j8 / 1000;
        long j10 = j9 / 3600;
        long j11 = (j9 % 3600) / 60;
        long j12 = j9 % 60;
        return j10 > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j10), Long.valueOf(j11), Long.valueOf(j12)}, 3)) : String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j11), Long.valueOf(j12)}, 2));
    }
}

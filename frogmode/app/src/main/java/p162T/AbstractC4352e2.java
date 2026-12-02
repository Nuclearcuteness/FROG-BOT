package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.layout.AbstractC6100a;
import p016B7.C0385a;
import p042E7.C0943p;
import p070I0.AbstractC1652w0;
import p112N.C3122T;
import p121O0.AbstractC3225m;
import p129P.AbstractC3487a;
import p179V.AbstractC4838s;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p241b7.C6429a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p350o0.C10336f;
import p359p0.C10548x;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p407v.AbstractC11323A;
import p407v.AbstractC11330D0;
import p407v.AbstractC11365d;
import p407v.C11328C0;
import p407v.C11335G;
import p407v.C11341J;
import p407v.C11345L;
import p407v.C11346M;
import p407v.C11401v;
import p415w.C11692s;

/* renamed from: T.e2 */
/* loaded from: classes3.dex */
public abstract class AbstractC4352e2 {

    /* renamed from: a */
    public static final float f16607a;

    /* renamed from: b */
    public static final InterfaceC7738q f16608b;

    /* renamed from: c */
    public static final float f16609c = 240;

    /* renamed from: d */
    public static final float f16610d;

    /* renamed from: e */
    public static final float f16611e;

    /* renamed from: f */
    public static final C11401v f16612f;

    /* renamed from: g */
    public static final C11401v f16613g;

    /* renamed from: h */
    public static final C11401v f16614h;

    /* renamed from: i */
    public static final C11401v f16615i;

    /* renamed from: j */
    public static final C11401v f16616j;

    static {
        float f8 = 10;
        f16607a = f8;
        f16608b = AbstractC6075a.m10199j(AbstractC3225m.m5612a(AbstractC6100a.m10273b(C7735n.f31624m, C4323Y1.f16431o), true, C4317X.f16407v), 0.0f, f8, 1);
        float f9 = AbstractC4838s.f19391c;
        f16610d = f9;
        f16611e = AbstractC4838s.f19392d - (f9 * 2);
        f16612f = new C11401v(0.2f, 0.0f, 0.8f, 1.0f);
        f16613g = new C11401v(0.4f, 0.0f, 1.0f, 1.0f);
        f16614h = new C11401v(0.0f, 0.0f, 0.65f, 1.0f);
        f16615i = new C11401v(0.1f, 0.0f, 0.45f, 1.0f);
        f16616j = new C11401v(0.4f, 0.0f, 0.2f, 1.0f);
    }

    /* renamed from: a */
    public static final void m7456a(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, long j8, float f8, long j9, int i8, float f9, C5155q c5155q, int i9) {
        long m7493d;
        int i10;
        int i11;
        float f10;
        long j10;
        float f11;
        int i12;
        float f12;
        long j11;
        int i13;
        int i14 = 2;
        c5155q.m8509a0(-1798883595);
        int i15 = i9 | (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | (c5155q.m8520g(interfaceC7738q) ? 32 : 16) | (c5155q.m8518f(j8) ? 256 : 128) | 1777664;
        if ((599187 & i15) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
            j11 = j9;
            i13 = i8;
            f12 = f9;
        } else {
            c5155q.m8502U();
            if ((i9 & 1) == 0 || c5155q.m8485C()) {
                float f13 = AbstractC4299S1.f16289a;
                float f14 = AbstractC4838s.f19389a;
                m7493d = AbstractC4380k0.m7493d(32, c5155q);
                i10 = i15 & (-57345);
                i11 = AbstractC4299S1.f16291c;
                f10 = AbstractC4299S1.f16295g;
            } else {
                c5155q.m8500S();
                m7493d = j9;
                f10 = f9;
                i10 = i15 & (-57345);
                i11 = i8;
            }
            c5155q.m8537r();
            boolean z8 = (i10 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (z8 || m8497O == obj) {
                m8497O = new C4381k1(i14, interfaceC5040a);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O;
            int i16 = i10;
            int i17 = i11;
            C10746h c10746h = new C10746h(((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo627y(f8), 0.0f, i17, 0, 26);
            boolean m8520g = c5155q.m8520g(interfaceC5040a2);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = new C3122T(3, interfaceC5040a2);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(AbstractC3225m.m5612a(interfaceC7738q, true, (InterfaceC5042c) m8497O2), f16611e);
            boolean m8520g2 = c5155q.m8520g(interfaceC5040a2) | c5155q.m8518f(m7493d) | c5155q.m8524i(c10746h) | ((((i16 & 896) ^ 384) > 256 && c5155q.m8518f(j8)) || (i16 & 384) == 256);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == obj) {
                j10 = m7493d;
                f11 = f10;
                i12 = 0;
                Object c4303t1 = new C4303T1(interfaceC5040a2, i17, f11, f8, j10, c10746h, j8);
                c5155q.m8525i0(c4303t1);
                m8497O3 = c4303t1;
            } else {
                j10 = m7493d;
                f11 = f10;
                i12 = 0;
            }
            AbstractC8970b.m15016a(i12, (InterfaceC5042c) m8497O3, c5155q, m10221l);
            f12 = f11;
            j11 = j10;
            i13 = i17;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4307U1(interfaceC5040a, interfaceC7738q, j8, f8, j11, i13, f12, i9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x01fc, code lost:
    
        if (r43.m8518f(r13) == false) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a0  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7457b(float f8, int i8, int i9, int i10, long j8, long j9, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        int i11;
        long j10;
        float f9;
        int i12;
        long j11;
        long j12;
        int i13;
        int i14;
        InterfaceC7738q interfaceC7738q2;
        float f10;
        int i15;
        long j13;
        boolean z8;
        boolean z9;
        Object m8497O;
        long j14;
        InterfaceC7738q interfaceC7738q3;
        long j15;
        float f11;
        long j16;
        int i16;
        C5154p0 m8541v;
        int i17;
        c5155q.m8509a0(-115871647);
        int i18 = i10 & 1;
        if (i18 != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 6) == 0) {
            i11 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            if ((i10 & 2) == 0) {
                j10 = j8;
                if (c5155q.m8518f(j10)) {
                    i17 = 32;
                    i11 |= i17;
                }
            } else {
                j10 = j8;
            }
            i17 = 16;
            i11 |= i17;
        } else {
            j10 = j8;
        }
        int i19 = i10 & 4;
        if (i19 != 0) {
            i11 |= 384;
        } else if ((i9 & 384) == 0) {
            f9 = f8;
            i11 |= c5155q.m8514d(f9) ? 256 : 128;
            i12 = i11 | 25600;
            if ((i12 & 9363) == 9362 || !c5155q.m8487E()) {
                c5155q.m8502U();
                if ((i9 & 1) != 0 || c5155q.m8485C()) {
                    InterfaceC7738q interfaceC7738q4 = i18 == 0 ? C7735n.f31624m : interfaceC7738q;
                    if ((i10 & 2) != 0) {
                        float f12 = AbstractC4299S1.f16289a;
                        float f13 = AbstractC4838s.f19389a;
                        j10 = AbstractC4380k0.m7493d(26, c5155q);
                        i12 &= -113;
                    }
                    float f14 = i19 == 0 ? AbstractC4299S1.f16289a : f9;
                    float f15 = AbstractC4299S1.f16289a;
                    j11 = C10548x.f44720h;
                    j12 = j10;
                    i13 = AbstractC4299S1.f16292d;
                    i14 = i12 & (-7169);
                    interfaceC7738q2 = interfaceC7738q4;
                    f10 = f14;
                } else {
                    c5155q.m8500S();
                    if ((i10 & 2) != 0) {
                        i12 &= -113;
                    }
                    int i20 = i12 & (-7169);
                    i13 = i8;
                    interfaceC7738q2 = interfaceC7738q;
                    j12 = j10;
                    i14 = i20;
                    f10 = f9;
                    j11 = j9;
                }
                c5155q.m8537r();
                C10746h c10746h = new C10746h(((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo627y(f10), 0.0f, i13, 0, 26);
                int i21 = i13;
                C11341J m18585p = AbstractC11365d.m18585p(null, c5155q, 1);
                InterfaceC7738q interfaceC7738q5 = interfaceC7738q2;
                float f16 = f10;
                C11328C0 c11328c0 = AbstractC11330D0.f48071b;
                C0385a c0385a = AbstractC11323A.f48061d;
                long j17 = j11;
                i15 = i14;
                long j18 = j12;
                C11335G m18579j = AbstractC11365d.m18579j(m18585p, 0, 5, c11328c0, AbstractC11365d.m18584o(AbstractC11365d.m18587r(6660, 0, c0385a, 2), 0, 6), null, c5155q, 33208, 16);
                C11335G m18576g = AbstractC11365d.m18576g(m18585p, 0.0f, 286.0f, AbstractC11365d.m18584o(AbstractC11365d.m18587r(1332, 0, c0385a, 2), 0, 6), null, c5155q, 4536, 8);
                C0943p c0943p = new C0943p(4);
                c0943p.f3375n = 1332;
                C11345L m2031a = c0943p.m2031a(Float.valueOf(0.0f), 0);
                C11401v c11401v = f16616j;
                m2031a.f48131b = c11401v;
                c0943p.m2031a(Float.valueOf(290.0f), 666);
                C11335G m18576g2 = AbstractC11365d.m18576g(m18585p, 0.0f, 290.0f, AbstractC11365d.m18584o(new C11346M(c0943p), 0, 6), null, c5155q, 4536, 8);
                C0943p c0943p2 = new C0943p(4);
                c0943p2.f3375n = 1332;
                c0943p2.m2031a(Float.valueOf(0.0f), 666).f48131b = c11401v;
                c0943p2.m2031a(Float.valueOf(290.0f), c0943p2.f3375n);
                C11335G m18576g3 = AbstractC11365d.m18576g(m18585p, 0.0f, 290.0f, AbstractC11365d.m18584o(new C11346M(c0943p2), 0, 6), null, c5155q, 4536, 8);
                InterfaceC7738q m10221l = AbstractC6079e.m10221l(AbstractC3225m.m5612a(interfaceC7738q5, true, C11692s.f49508q), f16611e);
                boolean m8518f = ((i15 & 896) != 256) | c5155q.m8518f(j17) | c5155q.m8524i(c10746h) | c5155q.m8520g(m18579j) | c5155q.m8520g(m18576g2) | c5155q.m8520g(m18576g3) | c5155q.m8520g(m18576g);
                if (((i15 & 112) ^ 48) <= 32) {
                    j13 = j18;
                } else {
                    j13 = j18;
                }
                if ((i15 & 48) != 32) {
                    z8 = false;
                    z9 = m8518f | z8;
                    m8497O = c5155q.m8497O();
                    if (!z9 || m8497O == C5145l.f20694a) {
                        j14 = j13;
                        m8497O = new C4311V1(j17, c10746h, m18579j, m18576g2, m18576g3, m18576g, f16, j14);
                        c5155q.m8525i0(m8497O);
                    } else {
                        j14 = j13;
                    }
                    AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O, c5155q, m10221l);
                    interfaceC7738q3 = interfaceC7738q5;
                    j15 = j17;
                    f11 = f16;
                    j16 = j14;
                    i16 = i21;
                }
                z8 = true;
                z9 = m8518f | z8;
                m8497O = c5155q.m8497O();
                if (z9) {
                }
                j14 = j13;
                m8497O = new C4311V1(j17, c10746h, m18579j, m18576g2, m18576g3, m18576g, f16, j14);
                c5155q.m8525i0(m8497O);
                AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O, c5155q, m10221l);
                interfaceC7738q3 = interfaceC7738q5;
                j15 = j17;
                f11 = f16;
                j16 = j14;
                i16 = i21;
            } else {
                c5155q.m8500S();
                i16 = i8;
                interfaceC7738q3 = interfaceC7738q;
                j16 = j10;
                f11 = f9;
                j15 = j9;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C4315W1(f11, i16, i9, i10, j16, j15, interfaceC7738q3);
                return;
            }
            return;
        }
        f9 = f8;
        i12 = i11 | 25600;
        if ((i12 & 9363) == 9362) {
        }
        c5155q.m8502U();
        if ((i9 & 1) != 0) {
        }
        if (i18 == 0) {
        }
        if ((i10 & 2) != 0) {
        }
        if (i19 == 0) {
        }
        float f152 = AbstractC4299S1.f16289a;
        j11 = C10548x.f44720h;
        j12 = j10;
        i13 = AbstractC4299S1.f16292d;
        i14 = i12 & (-7169);
        interfaceC7738q2 = interfaceC7738q4;
        f10 = f14;
        c5155q.m8537r();
        C10746h c10746h2 = new C10746h(((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo627y(f10), 0.0f, i13, 0, 26);
        int i212 = i13;
        C11341J m18585p2 = AbstractC11365d.m18585p(null, c5155q, 1);
        InterfaceC7738q interfaceC7738q52 = interfaceC7738q2;
        float f162 = f10;
        C11328C0 c11328c02 = AbstractC11330D0.f48071b;
        C0385a c0385a2 = AbstractC11323A.f48061d;
        long j172 = j11;
        i15 = i14;
        long j182 = j12;
        C11335G m18579j2 = AbstractC11365d.m18579j(m18585p2, 0, 5, c11328c02, AbstractC11365d.m18584o(AbstractC11365d.m18587r(6660, 0, c0385a2, 2), 0, 6), null, c5155q, 33208, 16);
        C11335G m18576g4 = AbstractC11365d.m18576g(m18585p2, 0.0f, 286.0f, AbstractC11365d.m18584o(AbstractC11365d.m18587r(1332, 0, c0385a2, 2), 0, 6), null, c5155q, 4536, 8);
        C0943p c0943p3 = new C0943p(4);
        c0943p3.f3375n = 1332;
        C11345L m2031a2 = c0943p3.m2031a(Float.valueOf(0.0f), 0);
        C11401v c11401v2 = f16616j;
        m2031a2.f48131b = c11401v2;
        c0943p3.m2031a(Float.valueOf(290.0f), 666);
        C11335G m18576g22 = AbstractC11365d.m18576g(m18585p2, 0.0f, 290.0f, AbstractC11365d.m18584o(new C11346M(c0943p3), 0, 6), null, c5155q, 4536, 8);
        C0943p c0943p22 = new C0943p(4);
        c0943p22.f3375n = 1332;
        c0943p22.m2031a(Float.valueOf(0.0f), 666).f48131b = c11401v2;
        c0943p22.m2031a(Float.valueOf(290.0f), c0943p22.f3375n);
        C11335G m18576g32 = AbstractC11365d.m18576g(m18585p2, 0.0f, 290.0f, AbstractC11365d.m18584o(new C11346M(c0943p22), 0, 6), null, c5155q, 4536, 8);
        InterfaceC7738q m10221l2 = AbstractC6079e.m10221l(AbstractC3225m.m5612a(interfaceC7738q52, true, C11692s.f49508q), f16611e);
        boolean m8518f2 = ((i15 & 896) != 256) | c5155q.m8518f(j172) | c5155q.m8524i(c10746h2) | c5155q.m8520g(m18579j2) | c5155q.m8520g(m18576g22) | c5155q.m8520g(m18576g32) | c5155q.m8520g(m18576g4);
        if (((i15 & 112) ^ 48) <= 32) {
        }
        if ((i15 & 48) != 32) {
        }
        z8 = true;
        z9 = m8518f2 | z8;
        m8497O = c5155q.m8497O();
        if (z9) {
        }
        j14 = j13;
        m8497O = new C4311V1(j172, c10746h2, m18579j2, m18576g22, m18576g32, m18576g4, f162, j14);
        c5155q.m8525i0(m8497O);
        AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O, c5155q, m10221l2);
        interfaceC7738q3 = interfaceC7738q52;
        j15 = j172;
        f11 = f162;
        j16 = j14;
        i16 = i212;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: c */
    public static final void m7458c(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, long j8, long j9, int i8, float f8, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i9, int i10) {
        InterfaceC5042c interfaceC5042c2;
        int i11;
        int i12;
        float f9;
        InterfaceC7738q interfaceC7738q2;
        long j10;
        long j11;
        InterfaceC5042c interfaceC5042c3;
        int i13;
        float f10;
        long j12;
        long j13;
        InterfaceC5042c interfaceC5042c4;
        boolean z8 = true;
        int i14 = 4;
        c5155q.m8509a0(-339970038);
        long j14 = j8;
        long j15 = j9;
        int i15 = i9 | (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | (((i10 & 4) == 0 && c5155q.m8518f(j14)) ? 256 : 128) | (((i10 & 8) == 0 && c5155q.m8518f(j15)) ? 2048 : 1024) | 745472;
        if ((599187 & i15) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
            interfaceC5042c4 = interfaceC5042c;
            j13 = j14;
            j12 = j15;
            i13 = i8;
            f10 = f8;
        } else {
            c5155q.m8502U();
            int i16 = i9 & 1;
            Object obj = C5145l.f20694a;
            if (i16 == 0 || c5155q.m8485C()) {
                if ((i10 & 4) != 0) {
                    float f11 = AbstractC4299S1.f16289a;
                    float f12 = AbstractC4838s.f19389a;
                    j14 = AbstractC4380k0.m7493d(26, c5155q);
                    i15 &= -897;
                }
                if ((i10 & 8) != 0) {
                    float f13 = AbstractC4299S1.f16289a;
                    float f14 = AbstractC4838s.f19389a;
                    j15 = AbstractC4380k0.m7493d(32, c5155q);
                    i15 &= -7169;
                }
                int i17 = AbstractC4299S1.f16290b;
                float f15 = AbstractC4299S1.f16294f;
                boolean z9 = (((i15 & 896) ^ 384) > 256 && c5155q.m8518f(j14)) || (i15 & 384) == 256;
                Object m8497O = c5155q.m8497O();
                if (z9 || m8497O == obj) {
                    m8497O = new C4327Z1(i17, j14);
                    c5155q.m8525i0(m8497O);
                }
                interfaceC5042c2 = (InterfaceC5042c) m8497O;
                i11 = i15 & (-3670017);
                i12 = i17;
                f9 = f15;
            } else {
                c5155q.m8500S();
                if ((i10 & 4) != 0) {
                    i15 &= -897;
                }
                if ((i10 & 8) != 0) {
                    i15 &= -7169;
                }
                i11 = i15 & (-3670017);
                i12 = i8;
                f9 = f8;
                interfaceC5042c2 = interfaceC5042c;
            }
            c5155q.m8537r();
            boolean z10 = (i11 & 14) == 4;
            Object m8497O2 = c5155q.m8497O();
            if (z10 || m8497O2 == obj) {
                m8497O2 = new C4381k1(3, interfaceC5040a);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O2;
            interfaceC7738q2 = interfaceC7738q;
            InterfaceC7738q mo483j = interfaceC7738q2.mo483j(f16608b);
            boolean m8520g = c5155q.m8520g(interfaceC5040a2);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g || m8497O3 == obj) {
                m8497O3 = new C3122T(i14, interfaceC5040a2);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC7738q m10222m = AbstractC6079e.m10222m(AbstractC3225m.m5612a(mo483j, true, (InterfaceC5042c) m8497O3), f16609c, f16610d);
            boolean m8520g2 = c5155q.m8520g(interfaceC5040a2) | ((((i11 & 7168) ^ 3072) > 2048 && c5155q.m8518f(j15)) || (i11 & 3072) == 2048);
            if ((((i11 & 896) ^ 384) <= 256 || !c5155q.m8518f(j14)) && (i11 & 384) != 256) {
                z8 = false;
            }
            boolean m8520g3 = z8 | m8520g2 | c5155q.m8520g(interfaceC5042c2);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g3 || m8497O4 == obj) {
                j10 = j14;
                j11 = j15;
                interfaceC5042c3 = interfaceC5042c2;
                m8497O4 = new C4332a2(i12, f9, interfaceC5040a2, j11, j10, interfaceC5042c3);
                c5155q.m8525i0(m8497O4);
            } else {
                j10 = j14;
                j11 = j15;
                interfaceC5042c3 = interfaceC5042c2;
            }
            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O4, c5155q, m10222m);
            i13 = i12;
            f10 = f9;
            j12 = j11;
            j13 = j10;
            interfaceC5042c4 = interfaceC5042c3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4337b2(interfaceC5040a, interfaceC7738q2, j13, j12, i13, f10, interfaceC5042c4, i9, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7459d(float f8, int i8, int i9, int i10, long j8, long j9, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        long j10;
        int i11;
        long j11;
        int i12;
        int i13;
        long j12;
        int i14;
        long j13;
        int i15;
        float f9;
        long j14;
        InterfaceC7738q interfaceC7738q2;
        boolean m8520g;
        Object m8497O;
        long j15;
        long j16;
        int i16;
        float f10;
        long j17;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(567589233);
        if ((i10 & 2) == 0) {
            j10 = j8;
            if (c5155q2.m8518f(j10)) {
                i11 = 32;
                int i17 = i9 | i11;
                if ((i10 & 4) != 0) {
                    j11 = j9;
                    if (c5155q2.m8518f(j11)) {
                        i12 = 256;
                        i13 = i17 | i12 | 27648;
                        if ((i13 & 9363) == 9362 || !c5155q2.m8487E()) {
                            c5155q2.m8502U();
                            if ((i9 & 1) != 0 || c5155q2.m8485C()) {
                                if ((i10 & 2) != 0) {
                                    float f11 = AbstractC4299S1.f16289a;
                                    float f12 = AbstractC4838s.f19389a;
                                    j10 = AbstractC4380k0.m7493d(26, c5155q2);
                                    i13 &= -113;
                                }
                                if ((i10 & 4) != 0) {
                                    float f13 = AbstractC4299S1.f16289a;
                                    float f14 = AbstractC4838s.f19389a;
                                    j11 = AbstractC4380k0.m7493d(32, c5155q2);
                                    i13 &= -897;
                                }
                                j12 = j10;
                                i14 = i13;
                                j13 = j11;
                                i15 = AbstractC4299S1.f16290b;
                                f9 = AbstractC4299S1.f16294f;
                            } else {
                                c5155q2.m8500S();
                                if ((i10 & 2) != 0) {
                                    i13 &= -113;
                                }
                                if ((i10 & 4) != 0) {
                                    i13 &= -897;
                                }
                                f9 = f8;
                                i15 = i8;
                                j12 = j10;
                                i14 = i13;
                                j13 = j11;
                            }
                            c5155q2.m8537r();
                            C11341J m18585p = AbstractC11365d.m18585p(null, c5155q2, 1);
                            C0943p c0943p = new C0943p(4);
                            c0943p.f3375n = 1800;
                            c0943p.m2031a(Float.valueOf(0.0f), 0).f48131b = f16612f;
                            c0943p.m2031a(Float.valueOf(1.0f), 750);
                            j14 = j13;
                            long j18 = j12;
                            C11335G m18576g = AbstractC11365d.m18576g(m18585p, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p), 0, 6), null, c5155q2, 4536, 8);
                            C0943p c0943p2 = new C0943p(4);
                            c0943p2.f3375n = 1800;
                            c0943p2.m2031a(Float.valueOf(0.0f), 333).f48131b = f16613g;
                            c0943p2.m2031a(Float.valueOf(1.0f), 1183);
                            C11335G m18576g2 = AbstractC11365d.m18576g(m18585p, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p2), 0, 6), null, c5155q, 4536, 8);
                            C0943p c0943p3 = new C0943p(4);
                            c0943p3.f3375n = 1800;
                            c0943p3.m2031a(Float.valueOf(0.0f), 1000).f48131b = f16614h;
                            c0943p3.m2031a(Float.valueOf(1.0f), 1567);
                            C11335G m18576g3 = AbstractC11365d.m18576g(m18585p, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p3), 0, 6), null, c5155q, 4536, 8);
                            C0943p c0943p4 = new C0943p(4);
                            c0943p4.f3375n = 1800;
                            c0943p4.m2031a(Float.valueOf(0.0f), 1267).f48131b = f16615i;
                            c0943p4.m2031a(Float.valueOf(1.0f), 1800);
                            c5155q2 = c5155q;
                            C11335G m18576g4 = AbstractC11365d.m18576g(m18585p, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p4), 0, 6), null, c5155q2, 4536, 8);
                            interfaceC7738q2 = interfaceC7738q;
                            InterfaceC7738q m10222m = AbstractC6079e.m10222m(AbstractC3225m.m5612a(interfaceC7738q2.mo483j(f16608b), true, C11692s.f49508q), f16609c, f16610d);
                            m8520g = c5155q2.m8520g(m18576g) | ((((i14 & 896) ^ 384) <= 256 && c5155q2.m8518f(j14)) || (i14 & 384) == 256) | c5155q2.m8520g(m18576g2) | ((((i14 & 112) ^ 48) <= 32 && c5155q2.m8518f(j18)) || (i14 & 48) == 32) | c5155q2.m8520g(m18576g3) | c5155q2.m8520g(m18576g4);
                            m8497O = c5155q2.m8497O();
                            if (!m8520g || m8497O == C5145l.f20694a) {
                                C4342c2 c4342c2 = new C4342c2(i15, f9, m18576g, j14, m18576g2, j18, m18576g3, m18576g4);
                                j15 = j14;
                                c5155q2.m8525i0(c4342c2);
                                m8497O = c4342c2;
                            } else {
                                j15 = j14;
                            }
                            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O, c5155q2, m10222m);
                            j16 = j18;
                            i16 = i15;
                            f10 = f9;
                            j17 = j15;
                        } else {
                            c5155q2.m8500S();
                            f10 = f8;
                            i16 = i8;
                            interfaceC7738q2 = interfaceC7738q;
                            j16 = j10;
                            j17 = j11;
                        }
                        m8541v = c5155q2.m8541v();
                        if (m8541v != null) {
                            m8541v.f20721d = new C4347d2(f10, i16, i9, i10, j16, j17, interfaceC7738q2);
                            return;
                        }
                        return;
                    }
                } else {
                    j11 = j9;
                }
                i12 = 128;
                i13 = i17 | i12 | 27648;
                if ((i13 & 9363) == 9362) {
                }
                c5155q2.m8502U();
                if ((i9 & 1) != 0) {
                }
                if ((i10 & 2) != 0) {
                }
                if ((i10 & 4) != 0) {
                }
                j12 = j10;
                i14 = i13;
                j13 = j11;
                i15 = AbstractC4299S1.f16290b;
                f9 = AbstractC4299S1.f16294f;
                c5155q2.m8537r();
                C11341J m18585p2 = AbstractC11365d.m18585p(null, c5155q2, 1);
                C0943p c0943p5 = new C0943p(4);
                c0943p5.f3375n = 1800;
                c0943p5.m2031a(Float.valueOf(0.0f), 0).f48131b = f16612f;
                c0943p5.m2031a(Float.valueOf(1.0f), 750);
                j14 = j13;
                long j182 = j12;
                C11335G m18576g5 = AbstractC11365d.m18576g(m18585p2, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p5), 0, 6), null, c5155q2, 4536, 8);
                C0943p c0943p22 = new C0943p(4);
                c0943p22.f3375n = 1800;
                c0943p22.m2031a(Float.valueOf(0.0f), 333).f48131b = f16613g;
                c0943p22.m2031a(Float.valueOf(1.0f), 1183);
                C11335G m18576g22 = AbstractC11365d.m18576g(m18585p2, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p22), 0, 6), null, c5155q, 4536, 8);
                C0943p c0943p32 = new C0943p(4);
                c0943p32.f3375n = 1800;
                c0943p32.m2031a(Float.valueOf(0.0f), 1000).f48131b = f16614h;
                c0943p32.m2031a(Float.valueOf(1.0f), 1567);
                C11335G m18576g32 = AbstractC11365d.m18576g(m18585p2, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p32), 0, 6), null, c5155q, 4536, 8);
                C0943p c0943p42 = new C0943p(4);
                c0943p42.f3375n = 1800;
                c0943p42.m2031a(Float.valueOf(0.0f), 1267).f48131b = f16615i;
                c0943p42.m2031a(Float.valueOf(1.0f), 1800);
                c5155q2 = c5155q;
                C11335G m18576g42 = AbstractC11365d.m18576g(m18585p2, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p42), 0, 6), null, c5155q2, 4536, 8);
                interfaceC7738q2 = interfaceC7738q;
                InterfaceC7738q m10222m2 = AbstractC6079e.m10222m(AbstractC3225m.m5612a(interfaceC7738q2.mo483j(f16608b), true, C11692s.f49508q), f16609c, f16610d);
                m8520g = c5155q2.m8520g(m18576g5) | ((((i14 & 896) ^ 384) <= 256 && c5155q2.m8518f(j14)) || (i14 & 384) == 256) | c5155q2.m8520g(m18576g22) | ((((i14 & 112) ^ 48) <= 32 && c5155q2.m8518f(j182)) || (i14 & 48) == 32) | c5155q2.m8520g(m18576g32) | c5155q2.m8520g(m18576g42);
                m8497O = c5155q2.m8497O();
                if (m8520g) {
                }
                C4342c2 c4342c22 = new C4342c2(i15, f9, m18576g5, j14, m18576g22, j182, m18576g32, m18576g42);
                j15 = j14;
                c5155q2.m8525i0(c4342c22);
                m8497O = c4342c22;
                AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O, c5155q2, m10222m2);
                j16 = j182;
                i16 = i15;
                f10 = f9;
                j17 = j15;
                m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                }
            }
        } else {
            j10 = j8;
        }
        i11 = 16;
        int i172 = i9 | i11;
        if ((i10 & 4) != 0) {
        }
        i12 = 128;
        i13 = i172 | i12 | 27648;
        if ((i13 & 9363) == 9362) {
        }
        c5155q2.m8502U();
        if ((i9 & 1) != 0) {
        }
        if ((i10 & 2) != 0) {
        }
        if ((i10 & 4) != 0) {
        }
        j12 = j10;
        i14 = i13;
        j13 = j11;
        i15 = AbstractC4299S1.f16290b;
        f9 = AbstractC4299S1.f16294f;
        c5155q2.m8537r();
        C11341J m18585p22 = AbstractC11365d.m18585p(null, c5155q2, 1);
        C0943p c0943p52 = new C0943p(4);
        c0943p52.f3375n = 1800;
        c0943p52.m2031a(Float.valueOf(0.0f), 0).f48131b = f16612f;
        c0943p52.m2031a(Float.valueOf(1.0f), 750);
        j14 = j13;
        long j1822 = j12;
        C11335G m18576g52 = AbstractC11365d.m18576g(m18585p22, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p52), 0, 6), null, c5155q2, 4536, 8);
        C0943p c0943p222 = new C0943p(4);
        c0943p222.f3375n = 1800;
        c0943p222.m2031a(Float.valueOf(0.0f), 333).f48131b = f16613g;
        c0943p222.m2031a(Float.valueOf(1.0f), 1183);
        C11335G m18576g222 = AbstractC11365d.m18576g(m18585p22, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p222), 0, 6), null, c5155q, 4536, 8);
        C0943p c0943p322 = new C0943p(4);
        c0943p322.f3375n = 1800;
        c0943p322.m2031a(Float.valueOf(0.0f), 1000).f48131b = f16614h;
        c0943p322.m2031a(Float.valueOf(1.0f), 1567);
        C11335G m18576g322 = AbstractC11365d.m18576g(m18585p22, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p322), 0, 6), null, c5155q, 4536, 8);
        C0943p c0943p422 = new C0943p(4);
        c0943p422.f3375n = 1800;
        c0943p422.m2031a(Float.valueOf(0.0f), 1267).f48131b = f16615i;
        c0943p422.m2031a(Float.valueOf(1.0f), 1800);
        c5155q2 = c5155q;
        C11335G m18576g422 = AbstractC11365d.m18576g(m18585p22, 0.0f, 1.0f, AbstractC11365d.m18584o(new C11346M(c0943p422), 0, 6), null, c5155q2, 4536, 8);
        interfaceC7738q2 = interfaceC7738q;
        InterfaceC7738q m10222m22 = AbstractC6079e.m10222m(AbstractC3225m.m5612a(interfaceC7738q2.mo483j(f16608b), true, C11692s.f49508q), f16609c, f16610d);
        m8520g = c5155q2.m8520g(m18576g52) | ((((i14 & 896) ^ 384) <= 256 && c5155q2.m8518f(j14)) || (i14 & 384) == 256) | c5155q2.m8520g(m18576g222) | ((((i14 & 112) ^ 48) <= 32 && c5155q2.m8518f(j1822)) || (i14 & 48) == 32) | c5155q2.m8520g(m18576g322) | c5155q2.m8520g(m18576g422);
        m8497O = c5155q2.m8497O();
        if (m8520g) {
        }
        C4342c2 c4342c222 = new C4342c2(i15, f9, m18576g52, j14, m18576g222, j1822, m18576g322, m18576g422);
        j15 = j14;
        c5155q2.m8525i0(c4342c222);
        m8497O = c4342c222;
        AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O, c5155q2, m10222m22);
        j16 = j1822;
        i16 = i15;
        f10 = f9;
        j17 = j15;
        m8541v = c5155q2.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: e */
    public static final void m7460e(InterfaceC10742d interfaceC10742d, float f8, float f9, long j8, float f10, int i8) {
        float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c());
        float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c());
        float f11 = 2;
        float f12 = m16552b / f11;
        boolean z8 = interfaceC10742d.getLayoutDirection() == EnumC6458m.f25999m;
        float f13 = (z8 ? f8 : 1.0f - f9) * m16555e;
        float f14 = (z8 ? f9 : 1.0f - f8) * m16555e;
        if (i8 == 0 || m16552b > m16555e) {
            interfaceC10742d.mo2897Q(j8, AbstractC10102f.m16042I(f13, f12), AbstractC10102f.m16042I(f14, f12), f10, (r19 & 16) != 0 ? 0 : 0);
            return;
        }
        float f15 = f10 / f11;
        C6429a c6429a = new C6429a(f15, m16555e - f15);
        float floatValue = ((Number) AbstractC3487a.m6304H(Float.valueOf(f13), c6429a)).floatValue();
        float floatValue2 = ((Number) AbstractC3487a.m6304H(Float.valueOf(f14), c6429a)).floatValue();
        if (Math.abs(f9 - f8) > 0.0f) {
            interfaceC10742d.mo2897Q(j8, AbstractC10102f.m16042I(floatValue, f12), AbstractC10102f.m16042I(floatValue2, f12), f10, (r19 & 16) != 0 ? 0 : i8);
        }
    }

    /* renamed from: f */
    public static final void m7461f(InterfaceC10742d interfaceC10742d, float f8, float f9, long j8, C10746h c10746h) {
        float f10 = 2;
        float f11 = c10746h.f45706a / f10;
        float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c()) - (f10 * f11);
        interfaceC10742d.mo2895M(j8, f8, f9, AbstractC10102f.m16042I(f11, f11), AbstractC10102f.m16043J(m16555e, m16555e), c10746h);
    }
}

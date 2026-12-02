package p290h4;

import p009B0.C0307x;
import p044F0.AbstractC1007U;
import p044F0.AbstractC1016b0;
import p044F0.AbstractC1022e0;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1031j;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.C1353I;
import p062H0.InterfaceC1400p;
import p062H0.InterfaceC1418y;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7725d;
import p333m0.AbstractC10102f;
import p350o0.C10336f;
import p377r0.C10740b;
import p389s4.C10883e;

/* renamed from: h4.v */
/* loaded from: classes.dex */
public final class C7591v extends AbstractC7737p implements InterfaceC1400p, InterfaceC1418y {

    /* renamed from: A */
    public InterfaceC7725d f31335A;

    /* renamed from: B */
    public InterfaceC1031j f31336B;

    /* renamed from: C */
    public float f31337C;

    /* renamed from: z */
    public C7583n f31338z;

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        if (this.f31338z.mo13178i() == 9205357640488583168L) {
            return interfaceC0996I.mo2097O(i8);
        }
        int mo2097O = interfaceC0996I.mo2097O(C6446a.m11060g(m13192z0(AbstractC3489c.m6451c(0, 0, i8, 7))));
        return Math.max(AbstractC5779a.m9570M(C10336f.m16555e(m13191y0(AbstractC10102f.m16043J(mo2097O, i8)))), mo2097O);
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        C10740b c10740b = c1353i.f4678m;
        long m13191y0 = m13191y0(c10740b.f45701n.m11270B());
        InterfaceC7725d interfaceC7725d = this.f31335A;
        C10883e c10883e = AbstractC7569D.f31270b;
        long m6332g = AbstractC3487a.m6332g(AbstractC5779a.m9570M(C10336f.m16555e(m13191y0)), AbstractC5779a.m9570M(C10336f.m16552b(m13191y0)));
        long m11270B = c10740b.f45701n.m11270B();
        long mo13355a = interfaceC7725d.mo13355a(m6332g, AbstractC3487a.m6332g(AbstractC5779a.m9570M(C10336f.m16555e(m11270B)), AbstractC5779a.m9570M(C10336f.m16552b(m11270B))), c1353i.getLayoutDirection());
        int i8 = (int) (mo13355a & 4294967295L);
        float f8 = (int) (mo13355a >> 32);
        float f9 = i8;
        ((C0307x) c10740b.f45701n.f26214n).m724P(f8, f9);
        this.f31338z.m18416g(c1353i, m13191y0, this.f31337C, null);
        ((C0307x) c10740b.f45701n.f26214n).m724P(-f8, -f9);
        c1353i.m2900a();
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        if (this.f31338z.mo13178i() == 9205357640488583168L) {
            return interfaceC0996I.mo2101e(i8);
        }
        int mo2101e = interfaceC0996I.mo2101e(C6446a.m11061h(m13192z0(AbstractC3489c.m6451c(0, i8, 0, 13))));
        return Math.max(AbstractC5779a.m9570M(C10336f.m16552b(m13191y0(AbstractC10102f.m16043J(i8, mo2101e)))), mo2101e);
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        if (this.f31338z.mo13178i() == 9205357640488583168L) {
            return interfaceC0996I.mo2099W(i8);
        }
        int mo2099W = interfaceC0996I.mo2099W(C6446a.m11061h(m13192z0(AbstractC3489c.m6451c(0, i8, 0, 13))));
        return Math.max(AbstractC5779a.m9570M(C10336f.m16552b(m13191y0(AbstractC10102f.m16043J(i8, mo2099W)))), mo2099W);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(m13192z0(j8));
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C7587r(mo2100d, 1));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        if (this.f31338z.mo13178i() == 9205357640488583168L) {
            return interfaceC0996I.mo2098U(i8);
        }
        int mo2098U = interfaceC0996I.mo2098U(C6446a.m11060g(m13192z0(AbstractC3489c.m6451c(0, 0, i8, 7))));
        return Math.max(AbstractC5779a.m9570M(C10336f.m16555e(m13191y0(AbstractC10102f.m16043J(mo2098U, i8)))), mo2098U);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    /* renamed from: y0 */
    public final long m13191y0(long j8) {
        if (C10336f.m16556f(j8)) {
            return 0L;
        }
        long mo13178i = this.f31338z.mo13178i();
        if (mo13178i != 9205357640488583168L) {
            float m16555e = C10336f.m16555e(mo13178i);
            if (Float.isInfinite(m16555e) || Float.isNaN(m16555e)) {
                m16555e = C10336f.m16555e(j8);
            }
            float m16552b = C10336f.m16552b(mo13178i);
            if (Float.isInfinite(m16552b) || Float.isNaN(m16552b)) {
                m16552b = C10336f.m16552b(j8);
            }
            long m16043J = AbstractC10102f.m16043J(m16555e, m16552b);
            long mo2103a = this.f31336B.mo2103a(m16043J, j8);
            long j9 = AbstractC1016b0.f3652a;
            if (mo2103a == j9) {
                AbstractC5779a.m9577U("ScaleFactor is unspecified");
                throw null;
            }
            float intBitsToFloat = Float.intBitsToFloat((int) (mo2103a >> 32));
            if (!Float.isInfinite(intBitsToFloat) && !Float.isNaN(intBitsToFloat)) {
                if (mo2103a == j9) {
                    AbstractC5779a.m9577U("ScaleFactor is unspecified");
                    throw null;
                }
                float intBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & mo2103a));
                if (!Float.isInfinite(intBitsToFloat2) && !Float.isNaN(intBitsToFloat2)) {
                    return AbstractC1022e0.m2129g(m16043J, mo2103a);
                }
            }
        }
        return j8;
    }

    /* renamed from: z0 */
    public final long m13192z0(long j8) {
        float m11063j;
        int m11062i;
        float m6300D;
        boolean m11059f = C6446a.m11059f(j8);
        boolean m11058e = C6446a.m11058e(j8);
        if (!m11059f || !m11058e) {
            boolean z8 = C6446a.m11057d(j8) && C6446a.m11056c(j8);
            long mo13178i = this.f31338z.mo13178i();
            if (mo13178i != 9205357640488583168L) {
                if (z8 && (m11059f || m11058e)) {
                    m11063j = C6446a.m11061h(j8);
                    m11062i = C6446a.m11060g(j8);
                } else {
                    float m16555e = C10336f.m16555e(mo13178i);
                    float m16552b = C10336f.m16552b(mo13178i);
                    if (Float.isInfinite(m16555e) || Float.isNaN(m16555e)) {
                        m11063j = C6446a.m11063j(j8);
                    } else {
                        C10883e c10883e = AbstractC7569D.f31270b;
                        m11063j = AbstractC3487a.m6300D(m16555e, C6446a.m11063j(j8), C6446a.m11061h(j8));
                    }
                    if (!Float.isInfinite(m16552b) && !Float.isNaN(m16552b)) {
                        C10883e c10883e2 = AbstractC7569D.f31270b;
                        m6300D = AbstractC3487a.m6300D(m16552b, C6446a.m11062i(j8), C6446a.m11060g(j8));
                        long m13191y0 = m13191y0(AbstractC10102f.m16043J(m11063j, m6300D));
                        return C6446a.m11054a(j8, AbstractC3489c.m6433M(AbstractC5779a.m9570M(C10336f.m16555e(m13191y0)), j8), 0, AbstractC3489c.m6432L(AbstractC5779a.m9570M(C10336f.m16552b(m13191y0)), j8), 0, 10);
                    }
                    m11062i = C6446a.m11062i(j8);
                }
                m6300D = m11062i;
                long m13191y02 = m13191y0(AbstractC10102f.m16043J(m11063j, m6300D));
                return C6446a.m11054a(j8, AbstractC3489c.m6433M(AbstractC5779a.m9570M(C10336f.m16555e(m13191y02)), j8), 0, AbstractC3489c.m6432L(AbstractC5779a.m9570M(C10336f.m16552b(m13191y02)), j8), 0, 10);
            }
            if (z8) {
                return C6446a.m11054a(j8, C6446a.m11061h(j8), 0, C6446a.m11060g(j8), 0, 10);
            }
        }
        return j8;
    }
}

package p333m0;

import p008B.C0242m;
import p009B0.C0307x;
import p044F0.AbstractC1007U;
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
import p244c1.C6446a;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7725d;
import p350o0.C10336f;
import p359p0.AbstractC10549y;
import p377r0.C10740b;
import p400u0.AbstractC11205b;

/* renamed from: m0.k */
/* loaded from: classes.dex */
public final class C10107k extends AbstractC7737p implements InterfaceC1418y, InterfaceC1400p {

    /* renamed from: A */
    public boolean f43282A;

    /* renamed from: B */
    public InterfaceC7725d f43283B;

    /* renamed from: C */
    public InterfaceC1031j f43284C;

    /* renamed from: D */
    public float f43285D;

    /* renamed from: E */
    public AbstractC10549y f43286E;

    /* renamed from: z */
    public AbstractC11205b f43287z;

    /* renamed from: A0 */
    public static boolean m16100A0(long j8) {
        if (C10336f.m16551a(j8, 9205357640488583168L)) {
            return false;
        }
        float m16555e = C10336f.m16555e(j8);
        return (Float.isInfinite(m16555e) || Float.isNaN(m16555e)) ? false : true;
    }

    /* renamed from: z0 */
    public static boolean m16101z0(long j8) {
        if (C10336f.m16551a(j8, 9205357640488583168L)) {
            return false;
        }
        float m16552b = C10336f.m16552b(j8);
        return (Float.isInfinite(m16552b) || Float.isNaN(m16552b)) ? false : true;
    }

    /* renamed from: B0 */
    public final long m16102B0(long j8) {
        boolean z8 = false;
        boolean z9 = C6446a.m11057d(j8) && C6446a.m11056c(j8);
        if (C6446a.m11059f(j8) && C6446a.m11058e(j8)) {
            z8 = true;
        }
        if ((!m16103y0() && z9) || z8) {
            return C6446a.m11054a(j8, C6446a.m11061h(j8), 0, C6446a.m11060g(j8), 0, 10);
        }
        long mo13178i = this.f43287z.mo13178i();
        long m16043J = AbstractC10102f.m16043J(AbstractC3489c.m6433M(m16100A0(mo13178i) ? Math.round(C10336f.m16555e(mo13178i)) : C6446a.m11063j(j8), j8), AbstractC3489c.m6432L(m16101z0(mo13178i) ? Math.round(C10336f.m16552b(mo13178i)) : C6446a.m11062i(j8), j8));
        if (m16103y0()) {
            long m16043J2 = AbstractC10102f.m16043J(!m16100A0(this.f43287z.mo13178i()) ? C10336f.m16555e(m16043J) : C10336f.m16555e(this.f43287z.mo13178i()), !m16101z0(this.f43287z.mo13178i()) ? C10336f.m16552b(m16043J) : C10336f.m16552b(this.f43287z.mo13178i()));
            m16043J = (C10336f.m16555e(m16043J) == 0.0f || C10336f.m16552b(m16043J) == 0.0f) ? 0L : AbstractC1022e0.m2129g(m16043J2, this.f43284C.mo2103a(m16043J2, m16043J));
        }
        return C6446a.m11054a(j8, AbstractC3489c.m6433M(Math.round(C10336f.m16555e(m16043J)), j8), 0, AbstractC3489c.m6432L(Math.round(C10336f.m16552b(m16043J)), j8), 0, 10);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        if (!m16103y0()) {
            return interfaceC0996I.mo2097O(i8);
        }
        long m16102B0 = m16102B0(AbstractC3489c.m6451c(0, 0, i8, 7));
        return Math.max(C6446a.m11063j(m16102B0), interfaceC0996I.mo2097O(i8));
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        long mo13178i = this.f43287z.mo13178i();
        boolean m16100A0 = m16100A0(mo13178i);
        C10740b c10740b = c1353i.f4678m;
        long m16043J = AbstractC10102f.m16043J(m16100A0 ? C10336f.m16555e(mo13178i) : C10336f.m16555e(c10740b.f45701n.m11270B()), m16101z0(mo13178i) ? C10336f.m16552b(mo13178i) : C10336f.m16552b(c10740b.f45701n.m11270B()));
        long m2129g = (C10336f.m16555e(c10740b.f45701n.m11270B()) == 0.0f || C10336f.m16552b(c10740b.f45701n.m11270B()) == 0.0f) ? 0L : AbstractC1022e0.m2129g(m16043J, this.f43284C.mo2103a(m16043J, c10740b.f45701n.m11270B()));
        long mo13355a = this.f43283B.mo13355a(AbstractC3487a.m6332g(Math.round(C10336f.m16555e(m2129g)), Math.round(C10336f.m16552b(m2129g))), AbstractC3487a.m6332g(Math.round(C10336f.m16555e(c10740b.f45701n.m11270B())), Math.round(C10336f.m16552b(c10740b.f45701n.m11270B()))), c1353i.getLayoutDirection());
        float f8 = (int) (mo13355a >> 32);
        float f9 = (int) (mo13355a & 4294967295L);
        ((C0307x) c10740b.f45701n.f26214n).m724P(f8, f9);
        try {
            this.f43287z.m18416g(c1353i, m2129g, this.f43285D, this.f43286E);
            ((C0307x) c10740b.f45701n.f26214n).m724P(-f8, -f9);
            c1353i.m2900a();
        } catch (Throwable th) {
            ((C0307x) c10740b.f45701n.f26214n).m724P(-f8, -f9);
            throw th;
        }
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        if (!m16103y0()) {
            return interfaceC0996I.mo2101e(i8);
        }
        long m16102B0 = m16102B0(AbstractC3489c.m6451c(0, i8, 0, 13));
        return Math.max(C6446a.m11062i(m16102B0), interfaceC0996I.mo2101e(i8));
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        if (!m16103y0()) {
            return interfaceC0996I.mo2099W(i8);
        }
        long m16102B0 = m16102B0(AbstractC3489c.m6451c(0, i8, 0, 13));
        return Math.max(C6446a.m11062i(m16102B0), interfaceC0996I.mo2099W(i8));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(m16102B0(j8));
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0242m(mo2100d, 7));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        if (!m16103y0()) {
            return interfaceC0996I.mo2098U(i8);
        }
        long m16102B0 = m16102B0(AbstractC3489c.m6451c(0, 0, i8, 7));
        return Math.max(C6446a.m11063j(m16102B0), interfaceC0996I.mo2098U(i8));
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f43287z + ", sizeToIntrinsics=" + this.f43282A + ", alignment=" + this.f43283B + ", alpha=" + this.f43285D + ", colorFilter=" + this.f43286E + ')';
    }

    /* renamed from: y0 */
    public final boolean m16103y0() {
        return this.f43282A && this.f43287z.mo13178i() != 9205357640488583168L;
    }
}

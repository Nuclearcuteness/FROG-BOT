package p008B;

import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p244c1.AbstractC6453h;
import p244c1.C6446a;
import p244c1.C6457l;
import p295i0.AbstractC7737p;

/* renamed from: B.n */
/* loaded from: classes.dex */
public final class C0244n extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: z */
    public float f820z;

    /* renamed from: A0 */
    public final long m579A0(long j8, boolean z8) {
        int m11062i = C6446a.m11062i(j8);
        int round = Math.round(m11062i * this.f820z);
        if (round <= 0) {
            return 0L;
        }
        long m6332g = AbstractC3487a.m6332g(round, m11062i);
        if (!z8 || AbstractC3489c.m6454d0(j8, m6332g)) {
            return m6332g;
        }
        return 0L;
    }

    /* renamed from: B0 */
    public final long m580B0(long j8, boolean z8) {
        int m11063j = C6446a.m11063j(j8);
        int round = Math.round(m11063j / this.f820z);
        if (round <= 0) {
            return 0L;
        }
        long m6332g = AbstractC3487a.m6332g(m11063j, round);
        if (!z8 || AbstractC3489c.m6454d0(j8, m6332g)) {
            return m6332g;
        }
        return 0L;
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return i8 != Integer.MAX_VALUE ? Math.round(i8 * this.f820z) : interfaceC0996I.mo2097O(i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return i8 != Integer.MAX_VALUE ? Math.round(i8 / this.f820z) : interfaceC0996I.mo2101e(i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return i8 != Integer.MAX_VALUE ? Math.round(i8 / this.f820z) : interfaceC0996I.mo2099W(i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        long m582z0 = m582z0(j8, true);
        if (C6457l.m11147a(m582z0, 0L)) {
            m582z0 = m581y0(j8, true);
            if (C6457l.m11147a(m582z0, 0L)) {
                m582z0 = m580B0(j8, true);
                if (C6457l.m11147a(m582z0, 0L)) {
                    m582z0 = m579A0(j8, true);
                    if (C6457l.m11147a(m582z0, 0L)) {
                        m582z0 = m582z0(j8, false);
                        if (C6457l.m11147a(m582z0, 0L)) {
                            m582z0 = m581y0(j8, false);
                            if (C6457l.m11147a(m582z0, 0L)) {
                                m582z0 = m580B0(j8, false);
                                if (C6457l.m11147a(m582z0, 0L)) {
                                    m582z0 = m579A0(j8, false);
                                    if (C6457l.m11147a(m582z0, 0L)) {
                                        m582z0 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!C6457l.m11147a(m582z0, 0L)) {
            int i8 = (int) (m582z0 >> 32);
            int i9 = (int) (m582z0 & 4294967295L);
            if (i8 < 0 || i9 < 0) {
                AbstractC6453h.m11077F("width(" + i8 + ") and height(" + i9 + ") must be >= 0");
                throw null;
            }
            j8 = AbstractC3489c.m6434N(i8, i8, i9, i9);
        }
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0242m(mo2100d, 0));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return i8 != Integer.MAX_VALUE ? Math.round(i8 * this.f820z) : interfaceC0996I.mo2098U(i8);
    }

    /* renamed from: y0 */
    public final long m581y0(long j8, boolean z8) {
        int round;
        int m11060g = C6446a.m11060g(j8);
        if (m11060g == Integer.MAX_VALUE || (round = Math.round(m11060g * this.f820z)) <= 0) {
            return 0L;
        }
        long m6332g = AbstractC3487a.m6332g(round, m11060g);
        if (!z8 || AbstractC3489c.m6454d0(j8, m6332g)) {
            return m6332g;
        }
        return 0L;
    }

    /* renamed from: z0 */
    public final long m582z0(long j8, boolean z8) {
        int round;
        int m11061h = C6446a.m11061h(j8);
        if (m11061h == Integer.MAX_VALUE || (round = Math.round(m11061h / this.f820z)) <= 0) {
            return 0L;
        }
        long m6332g = AbstractC3487a.m6332g(m11061h, round);
        if (!z8 || AbstractC3489c.m6454d0(j8, m6332g)) {
            return m6332g;
        }
        return 0L;
    }
}

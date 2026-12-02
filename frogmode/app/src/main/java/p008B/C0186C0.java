package p008B;

import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p129P.AbstractC3489c;
import p188W.AbstractC5147m;
import p244c1.C6446a;
import p244c1.C6450e;
import p295i0.AbstractC7737p;

/* renamed from: B.C0 */
/* loaded from: classes.dex */
public final class C0186C0 extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: A */
    public float f653A;

    /* renamed from: z */
    public float f654z;

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        int mo2097O = interfaceC0996I.mo2097O(i8);
        int m8433d = !C6450e.m11067b(this.f654z, Float.NaN) ? AbstractC5147m.m8433d(this.f654z, abstractC1364U) : 0;
        return mo2097O < m8433d ? m8433d : mo2097O;
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        int mo2101e = interfaceC0996I.mo2101e(i8);
        int m8433d = !C6450e.m11067b(this.f653A, Float.NaN) ? AbstractC5147m.m8433d(this.f653A, abstractC1364U) : 0;
        return mo2101e < m8433d ? m8433d : mo2101e;
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        int mo2099W = interfaceC0996I.mo2099W(i8);
        int m8433d = !C6450e.m11067b(this.f653A, Float.NaN) ? AbstractC5147m.m8433d(this.f653A, abstractC1364U) : 0;
        return mo2099W < m8433d ? m8433d : mo2099W;
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        int m11063j;
        int i8 = 0;
        if (C6450e.m11067b(this.f654z, Float.NaN) || C6446a.m11063j(j8) != 0) {
            m11063j = C6446a.m11063j(j8);
        } else {
            m11063j = interfaceC0999L.mo611N(this.f654z);
            int m11061h = C6446a.m11061h(j8);
            if (m11063j > m11061h) {
                m11063j = m11061h;
            }
            if (m11063j < 0) {
                m11063j = 0;
            }
        }
        int m11061h2 = C6446a.m11061h(j8);
        if (C6450e.m11067b(this.f653A, Float.NaN) || C6446a.m11062i(j8) != 0) {
            i8 = C6446a.m11062i(j8);
        } else {
            int mo611N = interfaceC0999L.mo611N(this.f653A);
            int m11060g = C6446a.m11060g(j8);
            if (mo611N > m11060g) {
                mo611N = m11060g;
            }
            if (mo611N >= 0) {
                i8 = mo611N;
            }
        }
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6449b(m11063j, m11061h2, i8, C6446a.m11060g(j8)));
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0242m(mo2100d, 3));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        int mo2098U = interfaceC0996I.mo2098U(i8);
        int m8433d = !C6450e.m11067b(this.f654z, Float.NaN) ? AbstractC5147m.m8433d(this.f654z, abstractC1364U) : 0;
        return mo2098U < m8433d ? m8433d : mo2098U;
    }
}

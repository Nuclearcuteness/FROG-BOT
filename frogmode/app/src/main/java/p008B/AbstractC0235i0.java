package p008B;

import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p129P.AbstractC3489c;
import p295i0.AbstractC7737p;

/* renamed from: B.i0 */
/* loaded from: classes3.dex */
public abstract class AbstractC0235i0 extends AbstractC7737p implements InterfaceC1418y {
    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC0996I.mo2097O(i8);
    }

    /* renamed from: e */
    public int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC0996I.mo2101e(i8);
    }

    /* renamed from: f */
    public int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC0996I.mo2099W(i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        long mo568y0 = mo568y0(interfaceC0996I, j8);
        if (mo569z0()) {
            mo568y0 = AbstractC3489c.m6431K(j8, mo568y0);
        }
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(mo568y0);
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0233h0(mo2100d, 0));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC0996I.mo2098U(i8);
    }

    /* renamed from: y0 */
    public abstract long mo568y0(InterfaceC0996I interfaceC0996I, long j8);

    /* renamed from: z0 */
    public abstract boolean mo569z0();
}

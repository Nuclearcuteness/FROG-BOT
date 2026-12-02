package p008B;

import p044F0.InterfaceC0996I;
import p062H0.AbstractC1364U;
import p129P.AbstractC3489c;
import p244c1.AbstractC6453h;
import p244c1.C6446a;

/* renamed from: B.g0 */
/* loaded from: classes3.dex */
public final class C0231g0 extends AbstractC0235i0 {

    /* renamed from: A */
    public boolean f795A;

    /* renamed from: z */
    public int f796z;

    @Override // p008B.AbstractC0235i0, p062H0.InterfaceC1418y
    /* renamed from: e */
    public final int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return this.f796z == 1 ? interfaceC0996I.mo2099W(i8) : interfaceC0996I.mo2101e(i8);
    }

    @Override // p008B.AbstractC0235i0, p062H0.InterfaceC1418y
    /* renamed from: f */
    public final int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return this.f796z == 1 ? interfaceC0996I.mo2099W(i8) : interfaceC0996I.mo2101e(i8);
    }

    @Override // p008B.AbstractC0235i0
    /* renamed from: y0 */
    public final long mo568y0(InterfaceC0996I interfaceC0996I, long j8) {
        int mo2099W = this.f796z == 1 ? interfaceC0996I.mo2099W(C6446a.m11061h(j8)) : interfaceC0996I.mo2101e(C6446a.m11061h(j8));
        if (mo2099W < 0) {
            mo2099W = 0;
        }
        if (mo2099W >= 0) {
            return AbstractC3489c.m6434N(0, Integer.MAX_VALUE, mo2099W, mo2099W);
        }
        AbstractC6453h.m11077F("height(" + mo2099W + ") must be >= 0");
        throw null;
    }

    @Override // p008B.AbstractC0235i0
    /* renamed from: z0 */
    public final boolean mo569z0() {
        return this.f795A;
    }
}

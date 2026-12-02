package p008B;

import p044F0.InterfaceC0996I;
import p062H0.AbstractC1364U;
import p129P.AbstractC3489c;
import p244c1.AbstractC6453h;
import p244c1.C6446a;

/* renamed from: B.j0 */
/* loaded from: classes3.dex */
public final class C0237j0 extends AbstractC0235i0 {

    /* renamed from: A */
    public boolean f802A;

    /* renamed from: z */
    public int f803z;

    @Override // p008B.AbstractC0235i0, p062H0.InterfaceC1418y
    /* renamed from: a */
    public final int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return this.f803z == 1 ? interfaceC0996I.mo2097O(i8) : interfaceC0996I.mo2098U(i8);
    }

    @Override // p008B.AbstractC0235i0, p062H0.InterfaceC1418y
    /* renamed from: h */
    public final int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return this.f803z == 1 ? interfaceC0996I.mo2097O(i8) : interfaceC0996I.mo2098U(i8);
    }

    @Override // p008B.AbstractC0235i0
    /* renamed from: y0 */
    public final long mo568y0(InterfaceC0996I interfaceC0996I, long j8) {
        int mo2097O = this.f803z == 1 ? interfaceC0996I.mo2097O(C6446a.m11060g(j8)) : interfaceC0996I.mo2098U(C6446a.m11060g(j8));
        if (mo2097O < 0) {
            mo2097O = 0;
        }
        if (mo2097O >= 0) {
            return AbstractC3489c.m6434N(mo2097O, mo2097O, 0, Integer.MAX_VALUE);
        }
        AbstractC6453h.m11077F("width(" + mo2097O + ") must be >= 0");
        throw null;
    }

    @Override // p008B.AbstractC0235i0
    /* renamed from: z0 */
    public final boolean mo569z0() {
        return this.f802A;
    }
}

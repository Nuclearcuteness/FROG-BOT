package p044F0;

import p244c1.C6446a;

/* renamed from: F0.k */
/* loaded from: classes3.dex */
public final class C1033k implements InterfaceC0996I {

    /* renamed from: m */
    public final /* synthetic */ int f3686m;

    /* renamed from: n */
    public final InterfaceC0996I f3687n;

    /* renamed from: o */
    public final int f3688o;

    /* renamed from: p */
    public final int f3689p;

    public /* synthetic */ C1033k(InterfaceC0996I interfaceC0996I, int i8, int i9, int i10) {
        this.f3686m = i10;
        this.f3687n = interfaceC0996I;
        this.f3688o = i8;
        this.f3689p = i9;
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: O */
    public final int mo2097O(int i8) {
        switch (this.f3686m) {
        }
        return this.f3687n.mo2097O(i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: U */
    public final int mo2098U(int i8) {
        switch (this.f3686m) {
        }
        return this.f3687n.mo2098U(i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: W */
    public final int mo2099W(int i8) {
        switch (this.f3686m) {
        }
        return this.f3687n.mo2099W(i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: d */
    public final AbstractC1007U mo2100d(long j8) {
        switch (this.f3686m) {
            case 0:
                int i8 = this.f3689p;
                int i9 = this.f3688o;
                InterfaceC0996I interfaceC0996I = this.f3687n;
                if (i8 == 1) {
                    return new C1036m(i9 == 2 ? interfaceC0996I.mo2098U(C6446a.m11060g(j8)) : interfaceC0996I.mo2097O(C6446a.m11060g(j8)), C6446a.m11056c(j8) ? C6446a.m11060g(j8) : 32767, 0);
                }
                return new C1036m(C6446a.m11057d(j8) ? C6446a.m11061h(j8) : 32767, i9 == 2 ? interfaceC0996I.mo2101e(C6446a.m11061h(j8)) : interfaceC0996I.mo2099W(C6446a.m11061h(j8)), 0);
            case 1:
                int i10 = this.f3689p;
                int i11 = this.f3688o;
                InterfaceC0996I interfaceC0996I2 = this.f3687n;
                if (i10 == 1) {
                    return new C1036m(i11 == 2 ? interfaceC0996I2.mo2098U(C6446a.m11060g(j8)) : interfaceC0996I2.mo2097O(C6446a.m11060g(j8)), C6446a.m11056c(j8) ? C6446a.m11060g(j8) : 32767, 1);
                }
                return new C1036m(C6446a.m11057d(j8) ? C6446a.m11061h(j8) : 32767, i11 == 2 ? interfaceC0996I2.mo2101e(C6446a.m11061h(j8)) : interfaceC0996I2.mo2099W(C6446a.m11061h(j8)), 1);
            default:
                int i12 = this.f3689p;
                int i13 = this.f3688o;
                InterfaceC0996I interfaceC0996I3 = this.f3687n;
                if (i12 == 1) {
                    return new C1036m(i13 == 2 ? interfaceC0996I3.mo2098U(C6446a.m11060g(j8)) : interfaceC0996I3.mo2097O(C6446a.m11060g(j8)), C6446a.m11056c(j8) ? C6446a.m11060g(j8) : 32767, 2);
                }
                return new C1036m(C6446a.m11057d(j8) ? C6446a.m11061h(j8) : 32767, i13 == 2 ? interfaceC0996I3.mo2101e(C6446a.m11061h(j8)) : interfaceC0996I3.mo2099W(C6446a.m11061h(j8)), 2);
        }
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: e */
    public final int mo2101e(int i8) {
        switch (this.f3686m) {
        }
        return this.f3687n.mo2101e(i8);
    }

    @Override // p044F0.InterfaceC0996I
    /* renamed from: h */
    public final Object mo2102h() {
        switch (this.f3686m) {
        }
        return this.f3687n.mo2102h();
    }
}

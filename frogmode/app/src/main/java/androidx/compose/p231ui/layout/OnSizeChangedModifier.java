package androidx.compose.p231ui.layout;

import p044F0.C1003P;
import p062H0.AbstractC1368Y;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
final class OnSizeChangedModifier extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5042c f24546m;

    public OnSizeChangedModifier(InterfaceC5042c interfaceC5042c) {
        this.f24546m = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.f24546m == ((OnSizeChangedModifier) obj).f24546m;
        }
        return false;
    }

    public final int hashCode() {
        return this.f24546m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C1003P c1003p = new C1003P();
        c1003p.f3635z = this.f24546m;
        c1003p.f3634A = AbstractC3487a.m6332g(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return c1003p;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C1003P c1003p = (C1003P) abstractC7737p;
        c1003p.f3635z = this.f24546m;
        c1003p.f3634A = AbstractC3487a.m6332g(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}

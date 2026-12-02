package p062H0;

import p044F0.InterfaceC0998K;
import p195W6.AbstractC5444k;

/* renamed from: H0.q0 */
/* loaded from: classes.dex */
public final class C1403q0 implements InterfaceC1397n0 {

    /* renamed from: m */
    public final InterfaceC0998K f4910m;

    /* renamed from: n */
    public final AbstractC1364U f4911n;

    public C1403q0(InterfaceC0998K interfaceC0998K, AbstractC1364U abstractC1364U) {
        this.f4910m = interfaceC0998K;
        this.f4911n = abstractC1364U;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1403q0)) {
            return false;
        }
        C1403q0 c1403q0 = (C1403q0) obj;
        return AbstractC5444k.m9023c(this.f4910m, c1403q0.f4910m) && AbstractC5444k.m9023c(this.f4911n, c1403q0.f4911n);
    }

    public final int hashCode() {
        return this.f4911n.hashCode() + (this.f4910m.hashCode() * 31);
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.f4910m + ", placeable=" + this.f4911n + ')';
    }

    @Override // p062H0.InterfaceC1397n0
    /* renamed from: z */
    public final boolean mo2886z() {
        return this.f4911n.mo2944q0().mo2095u();
    }
}

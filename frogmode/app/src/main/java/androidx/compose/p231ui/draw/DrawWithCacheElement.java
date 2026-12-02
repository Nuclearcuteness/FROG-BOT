package androidx.compose.p231ui.draw;

import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p333m0.C10099c;
import p333m0.C10101e;

/* loaded from: classes3.dex */
final class DrawWithCacheElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5042c f24496m;

    public DrawWithCacheElement(InterfaceC5042c interfaceC5042c) {
        this.f24496m = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithCacheElement) && AbstractC5444k.m9023c(this.f24496m, ((DrawWithCacheElement) obj).f24496m);
    }

    public final int hashCode() {
        return this.f24496m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C10099c(new C10101e(), this.f24496m);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C10099c c10099c = (C10099c) abstractC7737p;
        c10099c.f43263B = this.f24496m;
        c10099c.m16031y0();
    }

    public final String toString() {
        return "DrawWithCacheElement(onBuildDrawCache=" + this.f24496m + ')';
    }
}

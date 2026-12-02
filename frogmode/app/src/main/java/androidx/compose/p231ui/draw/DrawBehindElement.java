package androidx.compose.p231ui.draw;

import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p333m0.C10103g;

/* loaded from: classes.dex */
final class DrawBehindElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5042c f24495m;

    public DrawBehindElement(InterfaceC5042c interfaceC5042c) {
        this.f24495m = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && AbstractC5444k.m9023c(this.f24495m, ((DrawBehindElement) obj).f24495m);
    }

    public final int hashCode() {
        return this.f24495m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C10103g c10103g = new C10103g();
        c10103g.f43278z = this.f24495m;
        return c10103g;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C10103g) abstractC7737p).f43278z = this.f24495m;
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f24495m + ')';
    }
}

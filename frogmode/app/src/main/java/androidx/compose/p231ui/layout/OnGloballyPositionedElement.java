package androidx.compose.p231ui.layout;

import p044F0.C1002O;
import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5042c;
import p295i0.AbstractC7737p;

/* loaded from: classes.dex */
final class OnGloballyPositionedElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5042c f24545m;

    public OnGloballyPositionedElement(InterfaceC5042c interfaceC5042c) {
        this.f24545m = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnGloballyPositionedElement) {
            return this.f24545m == ((OnGloballyPositionedElement) obj).f24545m;
        }
        return false;
    }

    public final int hashCode() {
        return this.f24545m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C1002O c1002o = new C1002O();
        c1002o.f3633z = this.f24545m;
        return c1002o;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C1002O) abstractC7737p).f3633z = this.f24545m;
    }
}

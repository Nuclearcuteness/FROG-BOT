package androidx.compose.p231ui.layout;

import p044F0.C1045v;
import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes.dex */
final class LayoutElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5045f f24543m;

    public LayoutElement(InterfaceC5045f interfaceC5045f) {
        this.f24543m = interfaceC5045f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && AbstractC5444k.m9023c(this.f24543m, ((LayoutElement) obj).f24543m);
    }

    public final int hashCode() {
        return this.f24543m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C1045v c1045v = new C1045v();
        c1045v.f3700z = this.f24543m;
        return c1045v;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C1045v) abstractC7737p).f3700z = this.f24543m;
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.f24543m + ')';
    }
}

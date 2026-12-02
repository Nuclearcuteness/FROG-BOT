package androidx.compose.p231ui.input.key;

import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p442z0.C12297e;

/* loaded from: classes.dex */
final class KeyInputElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5042c f24534m;

    /* renamed from: n */
    public final InterfaceC5042c f24535n;

    public KeyInputElement(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        this.f24534m = interfaceC5042c;
        this.f24535n = interfaceC5042c2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return AbstractC5444k.m9023c(this.f24534m, keyInputElement.f24534m) && AbstractC5444k.m9023c(this.f24535n, keyInputElement.f24535n);
    }

    public final int hashCode() {
        InterfaceC5042c interfaceC5042c = this.f24534m;
        int hashCode = (interfaceC5042c == null ? 0 : interfaceC5042c.hashCode()) * 31;
        InterfaceC5042c interfaceC5042c2 = this.f24535n;
        return hashCode + (interfaceC5042c2 != null ? interfaceC5042c2.hashCode() : 0);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C12297e c12297e = new C12297e();
        c12297e.f51965z = this.f24534m;
        c12297e.f51964A = this.f24535n;
        return c12297e;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C12297e c12297e = (C12297e) abstractC7737p;
        c12297e.f51965z = this.f24534m;
        c12297e.f51964A = this.f24535n;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f24534m + ", onPreKeyEvent=" + this.f24535n + ')';
    }
}

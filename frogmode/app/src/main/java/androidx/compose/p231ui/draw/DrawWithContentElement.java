package androidx.compose.p231ui.draw;

import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p333m0.C10105i;

/* loaded from: classes.dex */
final class DrawWithContentElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5042c f24497m;

    public DrawWithContentElement(InterfaceC5042c interfaceC5042c) {
        this.f24497m = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithContentElement) && AbstractC5444k.m9023c(this.f24497m, ((DrawWithContentElement) obj).f24497m);
    }

    public final int hashCode() {
        return this.f24497m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C10105i c10105i = new C10105i();
        c10105i.f43279z = this.f24497m;
        return c10105i;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C10105i) abstractC7737p).f43279z = this.f24497m;
    }

    public final String toString() {
        return "DrawWithContentElement(onDraw=" + this.f24497m + ')';
    }
}

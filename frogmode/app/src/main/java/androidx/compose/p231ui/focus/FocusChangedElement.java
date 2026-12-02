package androidx.compose.p231ui.focus;

import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p342n0.C10242a;

/* loaded from: classes.dex */
final class FocusChangedElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5042c f24508m;

    public FocusChangedElement(InterfaceC5042c interfaceC5042c) {
        this.f24508m = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusChangedElement) && AbstractC5444k.m9023c(this.f24508m, ((FocusChangedElement) obj).f24508m);
    }

    public final int hashCode() {
        return this.f24508m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C10242a c10242a = new C10242a();
        c10242a.f43687z = this.f24508m;
        return c10242a;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C10242a) abstractC7737p).f43687z = this.f24508m;
    }

    public final String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.f24508m + ')';
    }
}

package androidx.compose.foundation.layout;

import p008B.C0255s0;
import p008B.InterfaceC0251q0;
import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes.dex */
final class PaddingValuesElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC0251q0 f24390m;

    public PaddingValuesElement(InterfaceC0251q0 interfaceC0251q0) {
        this.f24390m = interfaceC0251q0;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f24390m, paddingValuesElement.f24390m);
    }

    public final int hashCode() {
        return this.f24390m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0255s0 c0255s0 = new C0255s0();
        c0255s0.f851z = this.f24390m;
        return c0255s0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C0255s0) abstractC7737p).f851z = this.f24390m;
    }
}

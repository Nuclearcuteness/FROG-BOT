package androidx.compose.p231ui.semantics;

import p062H0.AbstractC1368Y;
import p121O0.C3215c;
import p121O0.C3223k;
import p121O0.InterfaceC3224l;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
public final class ClearAndSetSemanticsElement extends AbstractC1368Y implements InterfaceC3224l {

    /* renamed from: m */
    public final InterfaceC5042c f24556m;

    public ClearAndSetSemanticsElement(InterfaceC5042c interfaceC5042c) {
        this.f24556m = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClearAndSetSemanticsElement) && AbstractC5444k.m9023c(this.f24556m, ((ClearAndSetSemanticsElement) obj).f24556m);
    }

    public final int hashCode() {
        return this.f24556m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C3215c(false, true, this.f24556m);
    }

    @Override // p121O0.InterfaceC3224l
    /* renamed from: n */
    public final C3223k mo5611n() {
        C3223k c3223k = new C3223k();
        c3223k.f11623n = false;
        c3223k.f11624o = true;
        this.f24556m.mo350c(c3223k);
        return c3223k;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C3215c) abstractC7737p).f11583B = this.f24556m;
    }

    public final String toString() {
        return "ClearAndSetSemanticsElement(properties=" + this.f24556m + ')';
    }
}

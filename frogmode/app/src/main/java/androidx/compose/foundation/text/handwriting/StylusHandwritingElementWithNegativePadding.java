package androidx.compose.foundation.text.handwriting;

import p062H0.AbstractC1368Y;
import p086K.C1971d;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
final class StylusHandwritingElementWithNegativePadding extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5040a f24458m;

    public StylusHandwritingElementWithNegativePadding(InterfaceC5040a interfaceC5040a) {
        this.f24458m = interfaceC5040a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StylusHandwritingElementWithNegativePadding) && AbstractC5444k.m9023c(this.f24458m, ((StylusHandwritingElementWithNegativePadding) obj).f24458m);
    }

    public final int hashCode() {
        return this.f24458m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C1971d(this.f24458m);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C1971d) abstractC7737p).f7118B = this.f24458m;
    }

    public final String toString() {
        return "StylusHandwritingElementWithNegativePadding(onHandwritingSlopExceeded=" + this.f24458m + ')';
    }
}

package androidx.compose.foundation.layout;

import p008B.C0190E0;
import p062H0.AbstractC1368Y;
import p295i0.AbstractC7737p;
import p295i0.C7729h;

/* loaded from: classes3.dex */
public final class VerticalAlignElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C7729h f24398m;

    public VerticalAlignElement(C7729h c7729h) {
        this.f24398m = c7729h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        VerticalAlignElement verticalAlignElement = obj instanceof VerticalAlignElement ? (VerticalAlignElement) obj : null;
        if (verticalAlignElement == null) {
            return false;
        }
        return this.f24398m.equals(verticalAlignElement.f24398m);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f24398m.f31616a);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0190E0 c0190e0 = new C0190E0();
        c0190e0.f659z = this.f24398m;
        return c0190e0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C0190E0) abstractC7737p).f659z = this.f24398m;
    }
}

package androidx.compose.foundation.layout;

import p008B.C0219a0;
import p062H0.AbstractC1368Y;
import p295i0.AbstractC7737p;
import p295i0.C7728g;

/* loaded from: classes3.dex */
public final class HorizontalAlignElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C7728g f24379m;

    public HorizontalAlignElement(C7728g c7728g) {
        this.f24379m = c7728g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return this.f24379m.equals(horizontalAlignElement.f24379m);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f24379m.f31615a);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0219a0 c0219a0 = new C0219a0();
        c0219a0.f766z = this.f24379m;
        return c0219a0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C0219a0) abstractC7737p).f766z = this.f24379m;
    }
}

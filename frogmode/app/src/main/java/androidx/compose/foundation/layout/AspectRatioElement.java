package androidx.compose.foundation.layout;

import p008B.C0244n;
import p062H0.AbstractC1368Y;
import p295i0.AbstractC7737p;
import p349o.AbstractC10303E;

/* loaded from: classes.dex */
final class AspectRatioElement extends AbstractC1368Y {

    /* renamed from: m */
    public final float f24374m;

    public AspectRatioElement(float f8) {
        this.f24374m = f8;
        if (f8 <= 0.0f) {
            throw new IllegalArgumentException(AbstractC10303E.m16469w("aspectRatio ", f8, " must be > 0").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AspectRatioElement aspectRatioElement = obj instanceof AspectRatioElement ? (AspectRatioElement) obj : null;
        if (aspectRatioElement == null || this.f24374m != aspectRatioElement.f24374m) {
            return false;
        }
        ((AspectRatioElement) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f24374m) * 31) + 1237;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0244n c0244n = new C0244n();
        c0244n.f820z = this.f24374m;
        return c0244n;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C0244n) abstractC7737p).f820z = this.f24374m;
    }
}

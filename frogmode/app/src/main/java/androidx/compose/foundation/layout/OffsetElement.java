package androidx.compose.foundation.layout;

import p008B.C0243m0;
import p062H0.AbstractC1368Y;
import p244c1.C6450e;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
final class OffsetElement extends AbstractC1368Y {

    /* renamed from: m */
    public final float f24382m;

    /* renamed from: n */
    public final float f24383n;

    public OffsetElement(float f8, float f9) {
        this.f24382m = f8;
        this.f24383n = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
        return offsetElement != null && C6450e.m11067b(this.f24382m, offsetElement.f24382m) && C6450e.m11067b(this.f24383n, offsetElement.f24383n);
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.f24383n) + (Float.floatToIntBits(this.f24382m) * 31)) * 31) + 1231;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0243m0 c0243m0 = new C0243m0();
        c0243m0.f819z = this.f24382m;
        c0243m0.f817A = this.f24383n;
        c0243m0.f818B = true;
        return c0243m0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0243m0 c0243m0 = (C0243m0) abstractC7737p;
        c0243m0.f819z = this.f24382m;
        c0243m0.f817A = this.f24383n;
        c0243m0.f818B = true;
    }

    public final String toString() {
        return "OffsetModifierElement(x=" + ((Object) C6450e.m11068c(this.f24382m)) + ", y=" + ((Object) C6450e.m11068c(this.f24383n)) + ", rtlAware=true)";
    }
}

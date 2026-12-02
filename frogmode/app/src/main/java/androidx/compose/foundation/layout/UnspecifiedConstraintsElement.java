package androidx.compose.foundation.layout;

import p008B.C0186C0;
import p062H0.AbstractC1368Y;
import p244c1.C6450e;
import p295i0.AbstractC7737p;

/* loaded from: classes.dex */
final class UnspecifiedConstraintsElement extends AbstractC1368Y {

    /* renamed from: m */
    public final float f24396m;

    /* renamed from: n */
    public final float f24397n;

    public UnspecifiedConstraintsElement(float f8, float f9) {
        this.f24396m = f8;
        this.f24397n = f9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return C6450e.m11067b(this.f24396m, unspecifiedConstraintsElement.f24396m) && C6450e.m11067b(this.f24397n, unspecifiedConstraintsElement.f24397n);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f24397n) + (Float.floatToIntBits(this.f24396m) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0186C0 c0186c0 = new C0186C0();
        c0186c0.f654z = this.f24396m;
        c0186c0.f653A = this.f24397n;
        return c0186c0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0186C0 c0186c0 = (C0186C0) abstractC7737p;
        c0186c0.f654z = this.f24396m;
        c0186c0.f653A = this.f24397n;
    }
}

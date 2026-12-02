package androidx.compose.foundation.layout;

import p008B.C0249p0;
import p062H0.AbstractC1368Y;
import p244c1.C6450e;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
final class PaddingElement extends AbstractC1368Y {

    /* renamed from: m */
    public final float f24386m;

    /* renamed from: n */
    public final float f24387n;

    /* renamed from: o */
    public final float f24388o;

    /* renamed from: p */
    public final float f24389p;

    public PaddingElement(float f8, float f9, float f10, float f11) {
        this.f24386m = f8;
        this.f24387n = f9;
        this.f24388o = f10;
        this.f24389p = f11;
        if ((f8 < 0.0f && !C6450e.m11067b(f8, Float.NaN)) || ((f9 < 0.0f && !C6450e.m11067b(f9, Float.NaN)) || ((f10 < 0.0f && !C6450e.m11067b(f10, Float.NaN)) || (f11 < 0.0f && !C6450e.m11067b(f11, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && C6450e.m11067b(this.f24386m, paddingElement.f24386m) && C6450e.m11067b(this.f24387n, paddingElement.f24387n) && C6450e.m11067b(this.f24388o, paddingElement.f24388o) && C6450e.m11067b(this.f24389p, paddingElement.f24389p);
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.f24389p) + AbstractC10980c.m17928j(this.f24388o, AbstractC10980c.m17928j(this.f24387n, Float.floatToIntBits(this.f24386m) * 31, 31), 31)) * 31) + 1231;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0249p0 c0249p0 = new C0249p0();
        c0249p0.f836z = this.f24386m;
        c0249p0.f832A = this.f24387n;
        c0249p0.f833B = this.f24388o;
        c0249p0.f834C = this.f24389p;
        c0249p0.f835D = true;
        return c0249p0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0249p0 c0249p0 = (C0249p0) abstractC7737p;
        c0249p0.f836z = this.f24386m;
        c0249p0.f832A = this.f24387n;
        c0249p0.f833B = this.f24388o;
        c0249p0.f834C = this.f24389p;
        c0249p0.f835D = true;
    }
}

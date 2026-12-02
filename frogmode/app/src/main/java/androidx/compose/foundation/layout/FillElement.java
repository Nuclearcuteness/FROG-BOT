package androidx.compose.foundation.layout;

import p008B.C0193G;
import p062H0.AbstractC1368Y;
import p295i0.AbstractC7737p;
import p407v.AbstractC11375i;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class FillElement extends AbstractC1368Y {

    /* renamed from: m */
    public final int f24377m;

    /* renamed from: n */
    public final float f24378n;

    public FillElement(int i8, float f8) {
        this.f24377m = i8;
        this.f24378n = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.f24377m == fillElement.f24377m && this.f24378n == fillElement.f24378n;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f24378n) + (AbstractC11375i.m18602c(this.f24377m) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0193G c0193g = new C0193G();
        c0193g.f663z = this.f24377m;
        c0193g.f662A = this.f24378n;
        return c0193g;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0193G c0193g = (C0193G) abstractC7737p;
        c0193g.f663z = this.f24377m;
        c0193g.f662A = this.f24378n;
    }
}

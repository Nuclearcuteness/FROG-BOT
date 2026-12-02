package androidx.compose.foundation.layout;

import p008B.C0239k0;
import p062H0.AbstractC1368Y;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
public final class LayoutWeightElement extends AbstractC1368Y {

    /* renamed from: m */
    public final float f24380m;

    /* renamed from: n */
    public final boolean f24381n;

    public LayoutWeightElement(float f8, boolean z8) {
        this.f24380m = f8;
        this.f24381n = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        return layoutWeightElement != null && this.f24380m == layoutWeightElement.f24380m && this.f24381n == layoutWeightElement.f24381n;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f24381n) + (Float.floatToIntBits(this.f24380m) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0239k0 c0239k0 = new C0239k0();
        c0239k0.f805z = this.f24380m;
        c0239k0.f804A = this.f24381n;
        return c0239k0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0239k0 c0239k0 = (C0239k0) abstractC7737p;
        c0239k0.f805z = this.f24380m;
        c0239k0.f804A = this.f24381n;
    }
}

package androidx.compose.animation;

import p062H0.AbstractC1368Y;
import p295i0.AbstractC7737p;
import p295i0.C7723b;
import p295i0.C7730i;
import p399u.C11173a0;
import p407v.C11368e0;

/* loaded from: classes3.dex */
final class SizeAnimationModifierElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C11368e0 f24297m;

    public SizeAnimationModifierElement(C11368e0 c11368e0) {
        this.f24297m = c11368e0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeAnimationModifierElement)) {
            return false;
        }
        if (!this.f24297m.equals(((SizeAnimationModifierElement) obj).f24297m)) {
            return false;
        }
        C7730i c7730i = C7723b.f31599m;
        return c7730i.equals(c7730i);
    }

    public final int hashCode() {
        return (Float.floatToIntBits(-1.0f) + (Float.floatToIntBits(-1.0f) * 31) + (this.f24297m.hashCode() * 31)) * 31;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C11173a0(this.f24297m);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C11173a0) abstractC7737p).f47533z = this.f24297m;
    }

    public final String toString() {
        return "SizeAnimationModifierElement(animationSpec=" + this.f24297m + ", alignment=" + C7723b.f31599m + ", finishedListener=null)";
    }
}

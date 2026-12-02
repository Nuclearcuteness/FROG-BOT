package androidx.compose.p231ui;

import p062H0.AbstractC1368Y;
import p295i0.AbstractC7737p;
import p295i0.C7743v;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
public final class ZIndexElement extends AbstractC1368Y {

    /* renamed from: m */
    public final float f24494m;

    public ZIndexElement(float f8) {
        this.f24494m = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZIndexElement) && Float.compare(this.f24494m, ((ZIndexElement) obj).f24494m) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f24494m);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C7743v c7743v = new C7743v();
        c7743v.f31646z = this.f24494m;
        return c7743v;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C7743v) abstractC7737p).f31646z = this.f24494m;
    }

    public final String toString() {
        return AbstractC10980c.m17933o(new StringBuilder("ZIndexElement(zIndex="), this.f24494m, ')');
    }
}

package androidx.compose.foundation.layout;

import p008B.C0182A0;
import p062H0.AbstractC1368Y;
import p244c1.C6450e;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
final class SizeElement extends AbstractC1368Y {

    /* renamed from: m */
    public final float f24391m;

    /* renamed from: n */
    public final float f24392n;

    /* renamed from: o */
    public final float f24393o;

    /* renamed from: p */
    public final float f24394p;

    /* renamed from: q */
    public final boolean f24395q;

    public SizeElement(float f8, float f9, float f10, float f11, boolean z8) {
        this.f24391m = f8;
        this.f24392n = f9;
        this.f24393o = f10;
        this.f24394p = f11;
        this.f24395q = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return C6450e.m11067b(this.f24391m, sizeElement.f24391m) && C6450e.m11067b(this.f24392n, sizeElement.f24392n) && C6450e.m11067b(this.f24393o, sizeElement.f24393o) && C6450e.m11067b(this.f24394p, sizeElement.f24394p) && this.f24395q == sizeElement.f24395q;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f24395q) + AbstractC10980c.m17928j(this.f24394p, AbstractC10980c.m17928j(this.f24393o, AbstractC10980c.m17928j(this.f24392n, Float.floatToIntBits(this.f24391m) * 31, 31), 31), 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0182A0 c0182a0 = new C0182A0();
        c0182a0.f647z = this.f24391m;
        c0182a0.f643A = this.f24392n;
        c0182a0.f644B = this.f24393o;
        c0182a0.f645C = this.f24394p;
        c0182a0.f646D = this.f24395q;
        return c0182a0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0182A0 c0182a0 = (C0182A0) abstractC7737p;
        c0182a0.f647z = this.f24391m;
        c0182a0.f643A = this.f24392n;
        c0182a0.f644B = this.f24393o;
        c0182a0.f645C = this.f24394p;
        c0182a0.f646D = this.f24395q;
    }

    public /* synthetic */ SizeElement(float f8, float f9, float f10, float f11, int i8) {
        this((i8 & 1) != 0 ? Float.NaN : f8, (i8 & 2) != 0 ? Float.NaN : f9, (i8 & 4) != 0 ? Float.NaN : f10, (i8 & 8) != 0 ? Float.NaN : f11, true);
    }
}

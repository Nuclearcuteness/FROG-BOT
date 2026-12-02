package p295i0;

import p129P.AbstractC3489c;
import p244c1.EnumC6458m;
import p395t2.AbstractC10980c;

/* renamed from: i0.i */
/* loaded from: classes.dex */
public final class C7730i implements InterfaceC7725d {

    /* renamed from: a */
    public final float f31617a;

    /* renamed from: b */
    public final float f31618b;

    public C7730i(float f8, float f9) {
        this.f31617a = f8;
        this.f31618b = f9;
    }

    @Override // p295i0.InterfaceC7725d
    /* renamed from: a */
    public final long mo13355a(long j8, long j9, EnumC6458m enumC6458m) {
        float f8 = (((int) (j9 >> 32)) - ((int) (j8 >> 32))) / 2.0f;
        float f9 = (((int) (j9 & 4294967295L)) - ((int) (j8 & 4294967295L))) / 2.0f;
        EnumC6458m enumC6458m2 = EnumC6458m.f25999m;
        float f10 = this.f31617a;
        if (enumC6458m != enumC6458m2) {
            f10 *= -1;
        }
        float f11 = 1;
        return AbstractC3489c.m6465j(Math.round((f10 + f11) * f8), Math.round((f11 + this.f31618b) * f9));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7730i)) {
            return false;
        }
        C7730i c7730i = (C7730i) obj;
        return Float.compare(this.f31617a, c7730i.f31617a) == 0 && Float.compare(this.f31618b, c7730i.f31618b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f31618b) + (Float.floatToIntBits(this.f31617a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.f31617a);
        sb.append(", verticalBias=");
        return AbstractC10980c.m17933o(sb, this.f31618b, ')');
    }
}

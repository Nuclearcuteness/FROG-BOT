package p295i0;

import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p244c1.EnumC6458m;

/* renamed from: i0.f */
/* loaded from: classes3.dex */
public final class C7727f implements InterfaceC7725d {

    /* renamed from: a */
    public final float f31614a;

    public C7727f(float f8) {
        this.f31614a = f8;
    }

    @Override // p295i0.InterfaceC7725d
    /* renamed from: a */
    public final long mo13355a(long j8, long j9, EnumC6458m enumC6458m) {
        long m6332g = AbstractC3487a.m6332g(((int) (j9 >> 32)) - ((int) (j8 >> 32)), ((int) (j9 & 4294967295L)) - ((int) (j8 & 4294967295L)));
        float f8 = 1;
        return AbstractC3489c.m6465j(Math.round((this.f31614a + f8) * (((int) (m6332g >> 32)) / 2.0f)), Math.round((f8 - 1.0f) * (((int) (m6332g & 4294967295L)) / 2.0f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7727f) {
            return Float.compare(this.f31614a, ((C7727f) obj).f31614a) == 0 && Float.compare(-1.0f, -1.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(-1.0f) + (Float.floatToIntBits(this.f31614a) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f31614a + ", verticalBias=-1.0)";
    }
}

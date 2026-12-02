package p295i0;

import p244c1.EnumC6458m;
import p395t2.AbstractC10980c;

/* renamed from: i0.g */
/* loaded from: classes.dex */
public final class C7728g implements InterfaceC7724c {

    /* renamed from: a */
    public final float f31615a;

    public C7728g(float f8) {
        this.f31615a = f8;
    }

    @Override // p295i0.InterfaceC7724c
    /* renamed from: a */
    public final int mo13354a(int i8, int i9, EnumC6458m enumC6458m) {
        float f8 = (i9 - i8) / 2.0f;
        EnumC6458m enumC6458m2 = EnumC6458m.f25999m;
        float f9 = this.f31615a;
        if (enumC6458m != enumC6458m2) {
            f9 *= -1;
        }
        return Math.round((1 + f9) * f8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7728g) && Float.compare(this.f31615a, ((C7728g) obj).f31615a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f31615a);
    }

    public final String toString() {
        return AbstractC10980c.m17933o(new StringBuilder("Horizontal(bias="), this.f31615a, ')');
    }
}

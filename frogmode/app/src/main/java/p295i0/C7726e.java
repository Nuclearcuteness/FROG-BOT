package p295i0;

import p244c1.EnumC6458m;
import p395t2.AbstractC10980c;

/* renamed from: i0.e */
/* loaded from: classes3.dex */
public final class C7726e implements InterfaceC7724c {

    /* renamed from: a */
    public final float f31613a;

    public C7726e(float f8) {
        this.f31613a = f8;
    }

    @Override // p295i0.InterfaceC7724c
    /* renamed from: a */
    public final int mo13354a(int i8, int i9, EnumC6458m enumC6458m) {
        return Math.round((1 + this.f31613a) * ((i9 - i8) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7726e) && Float.compare(this.f31613a, ((C7726e) obj).f31613a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f31613a);
    }

    public final String toString() {
        return AbstractC10980c.m17933o(new StringBuilder("Horizontal(bias="), this.f31613a, ')');
    }
}

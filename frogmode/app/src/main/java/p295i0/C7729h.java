package p295i0;

import p395t2.AbstractC10980c;

/* renamed from: i0.h */
/* loaded from: classes.dex */
public final class C7729h {

    /* renamed from: a */
    public final float f31616a;

    public C7729h(float f8) {
        this.f31616a = f8;
    }

    /* renamed from: a */
    public final int m13356a(int i8, int i9) {
        return Math.round((1 + this.f31616a) * ((i9 - i8) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7729h) && Float.compare(this.f31616a, ((C7729h) obj).f31616a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f31616a);
    }

    public final String toString() {
        return AbstractC10980c.m17933o(new StringBuilder("Vertical(bias="), this.f31616a, ')');
    }
}

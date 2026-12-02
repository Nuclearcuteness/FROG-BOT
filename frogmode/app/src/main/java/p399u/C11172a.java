package p399u;

import p395t2.AbstractC10980c;

/* renamed from: u.a */
/* loaded from: classes3.dex */
public final class C11172a {

    /* renamed from: a */
    public final float f47527a;

    /* renamed from: b */
    public final float f47528b;

    public C11172a(float f8, float f9) {
        this.f47527a = f8;
        this.f47528b = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11172a)) {
            return false;
        }
        C11172a c11172a = (C11172a) obj;
        return Float.compare(this.f47527a, c11172a.f47527a) == 0 && Float.compare(this.f47528b, c11172a.f47528b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f47528b) + (Float.floatToIntBits(this.f47527a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.f47527a);
        sb.append(", velocityCoefficient=");
        return AbstractC10980c.m17933o(sb, this.f47528b, ')');
    }
}

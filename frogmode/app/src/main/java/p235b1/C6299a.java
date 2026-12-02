package p235b1;

/* renamed from: b1.a */
/* loaded from: classes.dex */
public final class C6299a {

    /* renamed from: a */
    public final float f25474a;

    public final boolean equals(Object obj) {
        if (obj instanceof C6299a) {
            return Float.compare(this.f25474a, ((C6299a) obj).f25474a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f25474a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f25474a + ')';
    }
}

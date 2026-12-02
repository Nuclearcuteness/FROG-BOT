package p125O4;

/* renamed from: O4.I2 */
/* loaded from: classes3.dex */
public final class C3285I2 implements InterfaceC3297L2 {

    /* renamed from: a */
    public final int f11830a;

    /* renamed from: b */
    public final long f11831b;

    public C3285I2(int i8, long j8) {
        this.f11830a = i8;
        this.f11831b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3285I2)) {
            return false;
        }
        C3285I2 c3285i2 = (C3285I2) obj;
        return this.f11830a == c3285i2.f11830a && this.f11831b == c3285i2.f11831b;
    }

    public final int hashCode() {
        int i8 = this.f11830a * 31;
        long j8 = this.f11831b;
        return i8 + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "Counting(minutes=" + this.f11830a + ", deadlineElapsedMs=" + this.f11831b + ")";
    }
}

package p300i5;

/* renamed from: i5.q2 */
/* loaded from: classes3.dex */
public final class C8203q2 {

    /* renamed from: a */
    public final long f35116a;

    /* renamed from: b */
    public long f35117b;

    public C8203q2(long j8, long j9) {
        this.f35116a = j8;
        this.f35117b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8203q2)) {
            return false;
        }
        C8203q2 c8203q2 = (C8203q2) obj;
        return this.f35116a == c8203q2.f35116a && this.f35117b == c8203q2.f35117b;
    }

    public final int hashCode() {
        long j8 = this.f35116a;
        int i8 = ((int) (j8 ^ (j8 >>> 32))) * 31;
        long j9 = this.f35117b;
        return i8 + ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        return "Stall(start=" + this.f35116a + ", end=" + this.f35117b + ")";
    }
}

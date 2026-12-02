package p166T3;

/* renamed from: T3.H */
/* loaded from: classes3.dex */
public final class C4492H {

    /* renamed from: a */
    public final long f17387a;

    /* renamed from: b */
    public final long f17388b;

    public C4492H(long j8, long j9) {
        this.f17387a = j8;
        this.f17388b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4492H.class.equals(obj.getClass())) {
            C4492H c4492h = (C4492H) obj;
            if (c4492h.f17387a == this.f17387a && c4492h.f17388b == this.f17388b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f17387a;
        int i8 = ((int) (j8 ^ (j8 >>> 32))) * 31;
        long j9 = this.f17388b;
        return i8 + ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        return "PeriodicityInfo{repeatIntervalMillis=" + this.f17387a + ", flexIntervalMillis=" + this.f17388b + '}';
    }
}

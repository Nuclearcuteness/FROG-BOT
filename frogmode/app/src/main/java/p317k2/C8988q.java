package p317k2;

/* renamed from: k2.q */
/* loaded from: classes3.dex */
public final class C8988q {

    /* renamed from: a */
    public final long f37630a;

    /* renamed from: b */
    public final long f37631b;

    public C8988q(long j8, long j9) {
        this.f37630a = j8;
        this.f37631b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8988q.class == obj.getClass()) {
            C8988q c8988q = (C8988q) obj;
            if (this.f37630a == c8988q.f37630a && this.f37631b == c8988q.f37631b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f37630a) * 31) + ((int) this.f37631b);
    }
}

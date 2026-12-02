package p437y4;

/* renamed from: y4.O1 */
/* loaded from: classes3.dex */
public final class C12159O1 {

    /* renamed from: a */
    public final int f51288a;

    /* renamed from: b */
    public final long f51289b;

    /* renamed from: c */
    public final long f51290c;

    public C12159O1(int i8, long j8, long j9) {
        this.f51288a = i8;
        this.f51289b = j8;
        this.f51290c = j9;
    }

    /* renamed from: a */
    public final long m19375a() {
        return this.f51290c;
    }

    /* renamed from: b */
    public final long m19376b() {
        return this.f51289b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12159O1)) {
            return false;
        }
        C12159O1 c12159o1 = (C12159O1) obj;
        return this.f51288a == c12159o1.f51288a && this.f51289b == c12159o1.f51289b && this.f51290c == c12159o1.f51290c;
    }

    public final int hashCode() {
        int i8 = this.f51288a * 31;
        long j8 = this.f51289b;
        int i9 = (i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f51290c;
        return i9 + ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        return "ProviderFailureState(count=" + this.f51288a + ", windowStartedMs=" + this.f51289b + ", unavailableUntilMs=" + this.f51290c + ")";
    }
}

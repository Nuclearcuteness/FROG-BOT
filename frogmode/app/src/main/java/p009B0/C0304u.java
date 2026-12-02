package p009B0;

/* renamed from: B0.u */
/* loaded from: classes3.dex */
public final class C0304u {

    /* renamed from: a */
    public final long f972a;

    /* renamed from: a */
    public static final boolean m692a(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: b */
    public static String m693b(long j8) {
        return "PointerId(value=" + j8 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0304u) {
            return this.f972a == ((C0304u) obj).f972a;
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f972a;
        return (int) (j8 ^ (j8 >>> 32));
    }

    public final String toString() {
        return m693b(this.f972a);
    }
}

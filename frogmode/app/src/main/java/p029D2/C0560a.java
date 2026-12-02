package p029D2;

/* renamed from: D2.a */
/* loaded from: classes3.dex */
public final class C0560a {

    /* renamed from: a */
    public final long f1950a;

    /* renamed from: b */
    public final long f1951b;

    public C0560a(long j8, long j9) {
        this.f1950a = j8;
        this.f1951b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0560a)) {
            return false;
        }
        C0560a c0560a = (C0560a) obj;
        return this.f1950a == c0560a.f1950a && this.f1951b == c0560a.f1951b;
    }

    public final int hashCode() {
        return (((int) this.f1950a) * 31) + ((int) this.f1951b);
    }
}

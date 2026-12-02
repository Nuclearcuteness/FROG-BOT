package p054G1;

/* renamed from: G1.e */
/* loaded from: classes3.dex */
public final class C1189e {

    /* renamed from: a */
    public final long f4034a;

    /* renamed from: b */
    public final long f4035b;

    public C1189e(long j8, long j9) {
        if (j9 == 0) {
            this.f4034a = 0L;
            this.f4035b = 1L;
        } else {
            this.f4034a = j8;
            this.f4035b = j9;
        }
    }

    /* renamed from: a */
    public final double m2401a() {
        return this.f4034a / this.f4035b;
    }

    public final String toString() {
        return this.f4034a + "/" + this.f4035b;
    }
}

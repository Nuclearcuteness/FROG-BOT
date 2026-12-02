package p091K4;

/* renamed from: K4.l7 */
/* loaded from: classes3.dex */
public final class C2511l7 {

    /* renamed from: a */
    public int f9067a = 0;

    /* renamed from: b */
    public long f9068b = 0;

    /* renamed from: c */
    public boolean f9069c = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2511l7)) {
            return false;
        }
        C2511l7 c2511l7 = (C2511l7) obj;
        return this.f9067a == c2511l7.f9067a && this.f9068b == c2511l7.f9068b && this.f9069c == c2511l7.f9069c;
    }

    public final int hashCode() {
        int i8 = this.f9067a * 31;
        long j8 = this.f9068b;
        return ((i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + (this.f9069c ? 1231 : 1237);
    }

    public final String toString() {
        return "State(failures=" + this.f9067a + ", cooldownUntil=" + this.f9068b + ", banned=" + this.f9069c + ")";
    }
}

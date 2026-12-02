package p300i5;

/* renamed from: i5.T5 */
/* loaded from: classes3.dex */
public final class C7983T5 {

    /* renamed from: a */
    public final long f33403a;

    /* renamed from: b */
    public final boolean f33404b;

    public C7983T5(long j8, boolean z8) {
        this.f33403a = j8;
        this.f33404b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7983T5)) {
            return false;
        }
        C7983T5 c7983t5 = (C7983T5) obj;
        return this.f33403a == c7983t5.f33403a && this.f33404b == c7983t5.f33404b;
    }

    public final int hashCode() {
        long j8 = this.f33403a;
        return (((int) (j8 ^ (j8 >>> 32))) * 31) + (this.f33404b ? 1231 : 1237);
    }

    public final String toString() {
        return "SubtitleReprepareState(positionMs=" + this.f33403a + ", playWhenReady=" + this.f33404b + ")";
    }
}

package p074I4;

/* renamed from: I4.d */
/* loaded from: classes3.dex */
public final class C1766d {

    /* renamed from: a */
    public final int f6305a;

    /* renamed from: b */
    public final double f6306b;

    /* renamed from: c */
    public final int f6307c;

    public C1766d(double d8, int i8, int i9) {
        this.f6305a = i8;
        this.f6306b = d8;
        this.f6307c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1766d)) {
            return false;
        }
        C1766d c1766d = (C1766d) obj;
        return this.f6305a == c1766d.f6305a && Double.compare(this.f6306b, c1766d.f6306b) == 0 && this.f6307c == c1766d.f6307c;
    }

    public final int hashCode() {
        int i8 = this.f6305a * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f6306b);
        return ((i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + this.f6307c;
    }

    public final String toString() {
        return "Recommendation(anilistId=" + this.f6305a + ", score=" + this.f6306b + ", becauseId=" + this.f6307c + ")";
    }
}

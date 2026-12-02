package p074I4;

/* renamed from: I4.r */
/* loaded from: classes3.dex */
public final class C1780r {

    /* renamed from: a */
    public final int f6351a;

    /* renamed from: b */
    public final double f6352b;

    public C1780r(double d8, int i8) {
        this.f6351a = i8;
        this.f6352b = d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1780r)) {
            return false;
        }
        C1780r c1780r = (C1780r) obj;
        return this.f6351a == c1780r.f6351a && Double.compare(this.f6352b, c1780r.f6352b) == 0;
    }

    public final int hashCode() {
        int i8 = this.f6351a * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f6352b);
        return i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public final String toString() {
        return "TasteSignal(anilistId=" + this.f6351a + ", weight=" + this.f6352b + ")";
    }
}

package p091K4;

/* renamed from: K4.gb */
/* loaded from: classes3.dex */
public final class C2445gb {

    /* renamed from: a */
    public final double f8861a;

    /* renamed from: b */
    public final double f8862b;

    public C2445gb(double d8, double d9) {
        this.f8861a = d8;
        this.f8862b = d9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2445gb)) {
            return false;
        }
        C2445gb c2445gb = (C2445gb) obj;
        return Double.compare(this.f8861a, c2445gb.f8861a) == 0 && Double.compare(this.f8862b, c2445gb.f8862b) == 0;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f8861a);
        int i8 = ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31;
        long doubleToLongBits2 = Double.doubleToLongBits(this.f8862b);
        return i8 + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public final String toString() {
        return "RiftWindow(start=" + this.f8861a + ", end=" + this.f8862b + ")";
    }
}

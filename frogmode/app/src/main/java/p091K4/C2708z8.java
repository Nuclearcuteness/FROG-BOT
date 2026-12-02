package p091K4;

/* renamed from: K4.z8 */
/* loaded from: classes3.dex */
public final class C2708z8 {
    public static final C2694y8 Companion = new C2694y8();

    /* renamed from: a */
    public final int f9676a;

    /* renamed from: b */
    public final double f9677b;

    /* renamed from: c */
    public final double f9678c;

    public /* synthetic */ C2708z8(double d8, double d9, int i8, int i9) {
        this.f9676a = (i8 & 1) == 0 ? 0 : i9;
        if ((i8 & 2) == 0) {
            this.f9677b = 0.0d;
        } else {
            this.f9677b = d8;
        }
        if ((i8 & 4) == 0) {
            this.f9678c = 0.0d;
        } else {
            this.f9678c = d9;
        }
    }

    /* renamed from: a */
    public final double m4905a() {
        return this.f9678c;
    }

    /* renamed from: b */
    public final double m4906b() {
        return this.f9677b;
    }

    /* renamed from: c */
    public final int m4907c() {
        return this.f9676a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2708z8)) {
            return false;
        }
        C2708z8 c2708z8 = (C2708z8) obj;
        return this.f9676a == c2708z8.f9676a && Double.compare(this.f9677b, c2708z8.f9677b) == 0 && Double.compare(this.f9678c, c2708z8.f9678c) == 0;
    }

    public final int hashCode() {
        int i8 = this.f9676a * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f9677b);
        int i9 = (i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31;
        long doubleToLongBits2 = Double.doubleToLongBits(this.f9678c);
        return i9 + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public final String toString() {
        return "MalAnimeStatistics(numItems=" + this.f9676a + ", numDaysWatched=" + this.f9677b + ", meanScore=" + this.f9678c + ")";
    }
}

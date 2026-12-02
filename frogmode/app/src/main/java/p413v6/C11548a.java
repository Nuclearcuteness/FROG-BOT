package p413v6;

import p395t2.AbstractC10980c;

/* renamed from: v6.a */
/* loaded from: classes.dex */
public final class C11548a {

    /* renamed from: a */
    public final double f49147a;

    /* renamed from: b */
    public final double f49148b;

    /* renamed from: c */
    public final double f49149c;

    /* renamed from: d */
    public final double f49150d;

    public C11548a(double d8, double d9, double d10, double d11) {
        this.f49147a = d8;
        this.f49148b = d9;
        this.f49149c = d10;
        this.f49150d = d11;
    }

    /* renamed from: a */
    public final double m18823a(double d8) {
        double d9 = this.f49147a;
        if (d8 <= -1.0d) {
            return d9;
        }
        double d10 = this.f49148b;
        if (d8 < 0.0d) {
            double d11 = (d8 - (-1)) / 1;
            return (d11 * d10) + ((1.0d - d11) * d9);
        }
        double d12 = this.f49149c;
        if (d8 < 0.5d) {
            double d13 = (d8 - 0) / 0.5d;
            return (d13 * d12) + ((1.0d - d13) * d10);
        }
        double d14 = this.f49150d;
        if (d8 >= 1.0d) {
            return d14;
        }
        double d15 = (d8 - 0.5d) / 0.5d;
        return (d15 * d14) + ((1.0d - d15) * d12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11548a)) {
            return false;
        }
        C11548a c11548a = (C11548a) obj;
        return Double.compare(this.f49147a, c11548a.f49147a) == 0 && Double.compare(this.f49148b, c11548a.f49148b) == 0 && Double.compare(this.f49149c, c11548a.f49149c) == 0 && Double.compare(this.f49150d, c11548a.f49150d) == 0;
    }

    public final int hashCode() {
        return AbstractC10980c.m17927i(this.f49150d) + ((AbstractC10980c.m17927i(this.f49149c) + ((AbstractC10980c.m17927i(this.f49148b) + (AbstractC10980c.m17927i(this.f49147a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ContrastCurve(low=" + this.f49147a + ", normal=" + this.f49148b + ", medium=" + this.f49149c + ", high=" + this.f49150d + ")";
    }
}

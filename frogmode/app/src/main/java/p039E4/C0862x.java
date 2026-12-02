package p039E4;

import p195W6.AbstractC5444k;

/* renamed from: E4.x */
/* loaded from: classes3.dex */
public final class C0862x {

    /* renamed from: a */
    public final double f3056a;

    /* renamed from: b */
    public final String f3057b;

    public /* synthetic */ C0862x(double d8) {
        this(d8, null);
    }

    /* renamed from: a */
    public final double m1931a() {
        return this.f3056a;
    }

    /* renamed from: b */
    public final String m1932b() {
        return this.f3057b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0862x)) {
            return false;
        }
        C0862x c0862x = (C0862x) obj;
        return Double.compare(this.f3056a, c0862x.f3056a) == 0 && AbstractC5444k.m9023c(this.f3057b, c0862x.f3057b);
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f3056a);
        int i8 = ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31;
        String str = this.f3057b;
        return i8 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "EpisodeStop(number=" + this.f3056a + ", title=" + this.f3057b + ")";
    }

    public C0862x(double d8, String str) {
        this.f3056a = d8;
        this.f3057b = str;
    }
}

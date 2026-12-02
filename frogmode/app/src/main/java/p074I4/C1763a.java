package p074I4;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: I4.a */
/* loaded from: classes3.dex */
public final class C1763a {

    /* renamed from: a */
    public final int f6291a;

    /* renamed from: b */
    public final String f6292b;

    /* renamed from: c */
    public final double f6293c;

    /* renamed from: d */
    public final long f6294d;

    public C1763a(int i8, String str, double d8, long j8) {
        AbstractC5444k.m9028h(str, "status");
        this.f6291a = i8;
        this.f6292b = str;
        this.f6293c = d8;
        this.f6294d = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1763a)) {
            return false;
        }
        C1763a c1763a = (C1763a) obj;
        return this.f6291a == c1763a.f6291a && AbstractC5444k.m9023c(this.f6292b, c1763a.f6292b) && Double.compare(this.f6293c, c1763a.f6293c) == 0 && this.f6294d == c1763a.f6294d;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f6291a * 31, 31, this.f6292b);
        long doubleToLongBits = Double.doubleToLongBits(this.f6293c);
        long j8 = this.f6294d;
        return ((m503d + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListRating(anilistId=");
        sb.append(this.f6291a);
        sb.append(", status=");
        sb.append(this.f6292b);
        sb.append(", score=");
        sb.append(this.f6293c);
        sb.append(", updatedAtMs=");
        return AbstractC4069E1.m7230p(this.f6294d, ")", sb);
    }
}

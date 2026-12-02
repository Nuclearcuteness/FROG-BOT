package p074I4;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: I4.x */
/* loaded from: classes3.dex */
public final class C1786x {
    public static final C1785w Companion = new C1785w();

    /* renamed from: a */
    public final int f6355a;

    /* renamed from: b */
    public final String f6356b;

    /* renamed from: c */
    public final double f6357c;

    /* renamed from: d */
    public final long f6358d;

    public /* synthetic */ C1786x(int i8, int i9, String str, double d8, long j8) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C1784v.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6355a = i9;
        this.f6356b = str;
        if ((i8 & 4) == 0) {
            this.f6357c = 0.0d;
        } else {
            this.f6357c = d8;
        }
        if ((i8 & 8) == 0) {
            this.f6358d = 0L;
        } else {
            this.f6358d = j8;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1786x)) {
            return false;
        }
        C1786x c1786x = (C1786x) obj;
        return this.f6355a == c1786x.f6355a && AbstractC5444k.m9023c(this.f6356b, c1786x.f6356b) && Double.compare(this.f6357c, c1786x.f6357c) == 0 && this.f6358d == c1786x.f6358d;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f6355a * 31, 31, this.f6356b);
        long doubleToLongBits = Double.doubleToLongBits(this.f6357c);
        long j8 = this.f6358d;
        return ((m503d + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoredRating(id=");
        sb.append(this.f6355a);
        sb.append(", status=");
        sb.append(this.f6356b);
        sb.append(", score=");
        sb.append(this.f6357c);
        sb.append(", updatedAtSec=");
        return AbstractC4069E1.m7230p(this.f6358d, ")", sb);
    }

    public C1786x(int i8, String str, double d8, long j8) {
        AbstractC5444k.m9028h(str, "status");
        this.f6355a = i8;
        this.f6356b = str;
        this.f6357c = d8;
        this.f6358d = j8;
    }
}

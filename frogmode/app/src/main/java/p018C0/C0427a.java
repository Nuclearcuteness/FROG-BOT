package p018C0;

import p395t2.AbstractC10980c;

/* renamed from: C0.a */
/* loaded from: classes3.dex */
public final class C0427a {

    /* renamed from: a */
    public long f1520a;

    /* renamed from: b */
    public float f1521b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0427a)) {
            return false;
        }
        C0427a c0427a = (C0427a) obj;
        return this.f1520a == c0427a.f1520a && Float.compare(this.f1521b, c0427a.f1521b) == 0;
    }

    public final int hashCode() {
        long j8 = this.f1520a;
        return Float.floatToIntBits(this.f1521b) + (((int) (j8 ^ (j8 >>> 32))) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.f1520a);
        sb.append(", dataPoint=");
        return AbstractC10980c.m17933o(sb, this.f1521b, ')');
    }
}

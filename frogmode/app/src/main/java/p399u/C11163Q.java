package p399u;

import p395t2.AbstractC10980c;

/* renamed from: u.Q */
/* loaded from: classes3.dex */
public final class C11163Q {

    /* renamed from: a */
    public final float f47506a;

    /* renamed from: b */
    public final float f47507b;

    /* renamed from: c */
    public final long f47508c;

    public C11163Q(float f8, float f9, long j8) {
        this.f47506a = f8;
        this.f47507b = f9;
        this.f47508c = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11163Q)) {
            return false;
        }
        C11163Q c11163q = (C11163Q) obj;
        return Float.compare(this.f47506a, c11163q.f47506a) == 0 && Float.compare(this.f47507b, c11163q.f47507b) == 0 && this.f47508c == c11163q.f47508c;
    }

    public final int hashCode() {
        int m17928j = AbstractC10980c.m17928j(this.f47507b, Float.floatToIntBits(this.f47506a) * 31, 31);
        long j8 = this.f47508c;
        return m17928j + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f47506a + ", distance=" + this.f47507b + ", duration=" + this.f47508c + ')';
    }
}

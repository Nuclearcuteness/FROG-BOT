package p125O4;

import p195W6.AbstractC5444k;

/* renamed from: O4.S2 */
/* loaded from: classes3.dex */
public final class C3324S2 {

    /* renamed from: a */
    public final long f11959a;

    /* renamed from: b */
    public final String f11960b;

    public C3324S2(long j8, String str) {
        AbstractC5444k.m9028h(str, "text");
        this.f11959a = j8;
        this.f11960b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3324S2)) {
            return false;
        }
        C3324S2 c3324s2 = (C3324S2) obj;
        return this.f11959a == c3324s2.f11959a && AbstractC5444k.m9023c(this.f11960b, c3324s2.f11960b);
    }

    public final int hashCode() {
        long j8 = this.f11959a;
        return this.f11960b.hashCode() + (((int) (j8 ^ (j8 >>> 32))) * 31);
    }

    public final String toString() {
        return "SubtitleCueTime(startMs=" + this.f11959a + ", text=" + this.f11960b + ")";
    }
}

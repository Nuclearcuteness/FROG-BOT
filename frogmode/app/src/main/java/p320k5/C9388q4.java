package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.q4 */
/* loaded from: classes3.dex */
public final class C9388q4 {

    /* renamed from: a */
    public final long f39621a;

    /* renamed from: b */
    public final String f39622b;

    public C9388q4(long j8, String str) {
        AbstractC5444k.m9028h(str, "text");
        this.f39621a = j8;
        this.f39622b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9388q4)) {
            return false;
        }
        C9388q4 c9388q4 = (C9388q4) obj;
        return this.f39621a == c9388q4.f39621a && AbstractC5444k.m9023c(this.f39622b, c9388q4.f39622b);
    }

    public final int hashCode() {
        long j8 = this.f39621a;
        return this.f39622b.hashCode() + (((int) (j8 ^ (j8 >>> 32))) * 31);
    }

    public final String toString() {
        return "LyricLine(startMs=" + this.f39621a + ", text=" + this.f39622b + ")";
    }
}

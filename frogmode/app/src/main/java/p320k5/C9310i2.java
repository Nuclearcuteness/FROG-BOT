package p320k5;

import java.util.Map;
import p195W6.AbstractC5444k;

/* renamed from: k5.i2 */
/* loaded from: classes3.dex */
public final class C9310i2 {

    /* renamed from: a */
    public final long f39232a;

    /* renamed from: b */
    public final Map f39233b;

    public C9310i2(long j8, Map map) {
        this.f39232a = j8;
        this.f39233b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9310i2)) {
            return false;
        }
        C9310i2 c9310i2 = (C9310i2) obj;
        return this.f39232a == c9310i2.f39232a && AbstractC5444k.m9023c(this.f39233b, c9310i2.f39233b);
    }

    public final int hashCode() {
        long j8 = this.f39232a;
        return this.f39233b.hashCode() + (((int) (j8 ^ (j8 >>> 32))) * 31);
    }

    public final String toString() {
        return "Cached(time=" + this.f39232a + ", pages=" + this.f39233b + ")";
    }
}

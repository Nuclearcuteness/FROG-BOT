package p320k5;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: k5.c6 */
/* loaded from: classes3.dex */
public final class C9254c6 {

    /* renamed from: a */
    public final long f39009a;

    /* renamed from: b */
    public final List f39010b;

    public C9254c6(long j8, List list) {
        AbstractC5444k.m9028h(list, "rows");
        this.f39009a = j8;
        this.f39010b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9254c6)) {
            return false;
        }
        C9254c6 c9254c6 = (C9254c6) obj;
        return this.f39009a == c9254c6.f39009a && AbstractC5444k.m9023c(this.f39010b, c9254c6.f39010b);
    }

    public final int hashCode() {
        long j8 = this.f39009a;
        return this.f39010b.hashCode() + (((int) (j8 ^ (j8 >>> 32))) * 31);
    }

    public final String toString() {
        return "Discography(loadedAt=" + this.f39009a + ", rows=" + this.f39010b + ")";
    }
}

package p320k5;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: k5.X4 */
/* loaded from: classes3.dex */
public final class C9205X4 {

    /* renamed from: a */
    public final long f38799a;

    /* renamed from: b */
    public final List f38800b;

    public C9205X4(long j8, List list) {
        AbstractC5444k.m9028h(list, "entries");
        this.f38799a = j8;
        this.f38800b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9205X4)) {
            return false;
        }
        C9205X4 c9205x4 = (C9205X4) obj;
        return this.f38799a == c9205x4.f38799a && AbstractC5444k.m9023c(this.f38800b, c9205x4.f38800b);
    }

    public final int hashCode() {
        long j8 = this.f38799a;
        return this.f38800b.hashCode() + (((int) (j8 ^ (j8 >>> 32))) * 31);
    }

    public final String toString() {
        return "CachedSeason(fetchedAt=" + this.f38799a + ", entries=" + this.f38800b + ")";
    }
}

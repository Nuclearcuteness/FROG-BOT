package p320k5;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: k5.l3 */
/* loaded from: classes3.dex */
public final class C9341l3 {

    /* renamed from: a */
    public final List f39346a;

    /* renamed from: b */
    public final long f39347b;

    public C9341l3(long j8, List list) {
        AbstractC5444k.m9028h(list, "fixtures");
        this.f39346a = list;
        this.f39347b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9341l3)) {
            return false;
        }
        C9341l3 c9341l3 = (C9341l3) obj;
        return AbstractC5444k.m9023c(this.f39346a, c9341l3.f39346a) && this.f39347b == c9341l3.f39347b;
    }

    public final int hashCode() {
        int hashCode = this.f39346a.hashCode() * 31;
        long j8 = this.f39347b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "Snapshot(fixtures=" + this.f39346a + ", checkedAt=" + this.f39347b + ")";
    }
}

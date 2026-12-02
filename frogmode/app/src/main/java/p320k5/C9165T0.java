package p320k5;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p050F6.C1157z;
import p195W6.AbstractC5444k;

/* renamed from: k5.T0 */
/* loaded from: classes3.dex */
public final class C9165T0 {

    /* renamed from: a */
    public int f38545a;

    /* renamed from: b */
    public boolean f38546b;

    /* renamed from: c */
    public Integer f38547c;

    /* renamed from: d */
    public boolean f38548d;

    /* renamed from: e */
    public final Set f38549e;

    /* renamed from: f */
    public List f38550f;

    public C9165T0() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C1157z c1157z = C1157z.f3959m;
        this.f38545a = 1;
        this.f38546b = true;
        this.f38547c = null;
        this.f38548d = false;
        this.f38549e = linkedHashSet;
        this.f38550f = c1157z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9165T0)) {
            return false;
        }
        C9165T0 c9165t0 = (C9165T0) obj;
        return this.f38545a == c9165t0.f38545a && this.f38546b == c9165t0.f38546b && AbstractC5444k.m9023c(this.f38547c, c9165t0.f38547c) && this.f38548d == c9165t0.f38548d && AbstractC5444k.m9023c(this.f38549e, c9165t0.f38549e) && AbstractC5444k.m9023c(this.f38550f, c9165t0.f38550f);
    }

    public final int hashCode() {
        int i8 = ((this.f38545a * 31) + (this.f38546b ? 1231 : 1237)) * 31;
        Integer num = this.f38547c;
        return this.f38550f.hashCode() + ((this.f38549e.hashCode() + ((((i8 + (num == null ? 0 : num.hashCode())) * 31) + (this.f38548d ? 1231 : 1237)) * 31)) * 31);
    }

    public final String toString() {
        return "Cursor(next=" + this.f38545a + ", more=" + this.f38546b + ", total=" + this.f38547c + ", lowerBound=" + this.f38548d + ", seen=" + this.f38549e + ", previousIds=" + this.f38550f + ")";
    }
}

package p193W4;

import java.util.ArrayList;

/* renamed from: W4.b0 */
/* loaded from: classes3.dex */
public final class C5329b0 {

    /* renamed from: a */
    public final long f21584a;

    /* renamed from: b */
    public final ArrayList f21585b;

    public C5329b0(long j8, ArrayList arrayList) {
        this.f21584a = j8;
        this.f21585b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5329b0)) {
            return false;
        }
        C5329b0 c5329b0 = (C5329b0) obj;
        return this.f21584a == c5329b0.f21584a && this.f21585b.equals(c5329b0.f21585b);
    }

    public final int hashCode() {
        long j8 = this.f21584a;
        return this.f21585b.hashCode() + (((int) (j8 ^ (j8 >>> 32))) * 31);
    }

    public final String toString() {
        return "CatalogEntry(savedAtMs=" + this.f21584a + ", titles=" + this.f21585b + ")";
    }
}

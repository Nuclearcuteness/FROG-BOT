package p091K4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: K4.u2 */
/* loaded from: classes3.dex */
public final class C2632u2 {

    /* renamed from: a */
    public final List f9448a;

    /* renamed from: b */
    public final long f9449b;

    public C2632u2(long j8, List list) {
        this.f9448a = list;
        this.f9449b = j8;
    }

    /* renamed from: a */
    public final long m4879a() {
        return this.f9449b;
    }

    /* renamed from: b */
    public final List m4880b() {
        return this.f9448a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2632u2)) {
            return false;
        }
        C2632u2 c2632u2 = (C2632u2) obj;
        return AbstractC5444k.m9023c(this.f9448a, c2632u2.f9448a) && this.f9449b == c2632u2.f9449b;
    }

    public final int hashCode() {
        int hashCode = this.f9448a.hashCode() * 31;
        long j8 = this.f9449b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "MegaPlayRouteSet(routes=" + this.f9448a + ", expiresAtMs=" + this.f9449b + ")";
    }
}

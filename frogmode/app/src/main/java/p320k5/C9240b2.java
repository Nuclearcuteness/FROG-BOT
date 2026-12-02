package p320k5;

import java.util.Set;
import p195W6.AbstractC5444k;

/* renamed from: k5.b2 */
/* loaded from: classes3.dex */
public final class C9240b2 {

    /* renamed from: a */
    public final Set f38955a;

    /* renamed from: b */
    public final long f38956b;

    public C9240b2(Set set, long j8) {
        this.f38955a = set;
        this.f38956b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9240b2)) {
            return false;
        }
        C9240b2 c9240b2 = (C9240b2) obj;
        return AbstractC5444k.m9023c(this.f38955a, c9240b2.f38955a) && this.f38956b == c9240b2.f38956b;
    }

    public final int hashCode() {
        int hashCode = this.f38955a.hashCode() * 31;
        long j8 = this.f38956b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "Membership(ids=" + this.f38955a + ", expiresAt=" + this.f38956b + ")";
    }
}

package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.t3 */
/* loaded from: classes3.dex */
public final class C9414t3 {

    /* renamed from: a */
    public final C9423u3 f39757a;

    /* renamed from: b */
    public final long f39758b;

    public C9414t3(C9423u3 c9423u3, long j8) {
        this.f39757a = c9423u3;
        this.f39758b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9414t3)) {
            return false;
        }
        C9414t3 c9414t3 = (C9414t3) obj;
        return AbstractC5444k.m9023c(this.f39757a, c9414t3.f39757a) && this.f39758b == c9414t3.f39758b;
    }

    public final int hashCode() {
        int hashCode = this.f39757a.hashCode() * 31;
        long j8 = this.f39758b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "CachedCandidate(value=" + this.f39757a + ", storedAt=" + this.f39758b + ")";
    }
}

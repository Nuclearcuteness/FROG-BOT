package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.x5 */
/* loaded from: classes3.dex */
public final class C9452x5 {

    /* renamed from: a */
    public final Throwable f39920a;

    /* renamed from: b */
    public final long f39921b;

    public C9452x5(Throwable th, long j8) {
        this.f39920a = th;
        this.f39921b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9452x5)) {
            return false;
        }
        C9452x5 c9452x5 = (C9452x5) obj;
        return AbstractC5444k.m9023c(this.f39920a, c9452x5.f39920a) && this.f39921b == c9452x5.f39921b;
    }

    public final int hashCode() {
        int hashCode = this.f39920a.hashCode() * 31;
        long j8 = this.f39921b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "Outage(cause=" + this.f39920a + ", retryAt=" + this.f39921b + ")";
    }
}

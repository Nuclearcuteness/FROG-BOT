package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.L4 */
/* loaded from: classes3.dex */
public final class C9098L4 {

    /* renamed from: a */
    public final C9144Q5 f38181a;

    /* renamed from: b */
    public final long f38182b;

    public C9098L4(C9144Q5 c9144q5, long j8) {
        this.f38181a = c9144q5;
        this.f38182b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9098L4)) {
            return false;
        }
        C9098L4 c9098l4 = (C9098L4) obj;
        return AbstractC5444k.m9023c(this.f38181a, c9098l4.f38181a) && this.f38182b == c9098l4.f38182b;
    }

    public final int hashCode() {
        int hashCode = this.f38181a.hashCode() * 31;
        long j8 = this.f38182b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "Verified(playback=" + this.f38181a + ", checkedAt=" + this.f38182b + ")";
    }
}

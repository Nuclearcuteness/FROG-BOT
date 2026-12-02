package p125O4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: O4.E2 */
/* loaded from: classes3.dex */
public final class C3269E2 {

    /* renamed from: a */
    public final String f11795a;

    public C3269E2(String str) {
        this.f11795a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3269E2) && AbstractC5444k.m9023c(this.f11795a, ((C3269E2) obj).f11795a);
    }

    public final int hashCode() {
        String str = this.f11795a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("RateLimited(retryAfter="), this.f11795a, ")");
    }
}

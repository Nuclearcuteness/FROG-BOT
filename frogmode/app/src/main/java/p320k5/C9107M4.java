package p320k5;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: k5.M4 */
/* loaded from: classes3.dex */
public final class C9107M4 {

    /* renamed from: a */
    public final C9080J4 f38227a;

    /* renamed from: b */
    public final C9261d3 f38228b;

    /* renamed from: c */
    public final long f38229c;

    public C9107M4(C9080J4 c9080j4, C9261d3 c9261d3, long j8) {
        this.f38227a = c9080j4;
        this.f38228b = c9261d3;
        this.f38229c = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9107M4)) {
            return false;
        }
        C9107M4 c9107m4 = (C9107M4) obj;
        return AbstractC5444k.m9023c(this.f38227a, c9107m4.f38227a) && AbstractC5444k.m9023c(this.f38228b, c9107m4.f38228b) && this.f38229c == c9107m4.f38229c;
    }

    public final int hashCode() {
        int hashCode = (this.f38228b.hashCode() + (this.f38227a.hashCode() * 31)) * 31;
        long j8 = this.f38229c;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Warmup(query=");
        sb.append(this.f38227a);
        sb.append(", scan=");
        sb.append(this.f38228b);
        sb.append(", startedAt=");
        return AbstractC4069E1.m7230p(this.f38229c, ")", sb);
    }
}

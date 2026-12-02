package p091K4;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: K4.h0 */
/* loaded from: classes3.dex */
public final class C2448h0 {

    /* renamed from: a */
    public final String f8876a;

    /* renamed from: b */
    public final long f8877b;

    public C2448h0(long j8, String str) {
        this.f8876a = str;
        this.f8877b = j8;
    }

    /* renamed from: a */
    public final String m4661a() {
        return this.f8876a;
    }

    /* renamed from: b */
    public final long m4662b() {
        return this.f8877b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2448h0)) {
            return false;
        }
        C2448h0 c2448h0 = (C2448h0) obj;
        return AbstractC5444k.m9023c(this.f8876a, c2448h0.f8876a) && this.f8877b == c2448h0.f8877b;
    }

    public final int hashCode() {
        int hashCode = this.f8876a.hashCode() * 31;
        long j8 = this.f8877b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session(cookie=");
        sb.append(this.f8876a);
        sb.append(", expiresAtMs=");
        return AbstractC4069E1.m7230p(this.f8877b, ")", sb);
    }
}

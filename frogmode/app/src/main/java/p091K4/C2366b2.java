package p091K4;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: K4.b2 */
/* loaded from: classes3.dex */
public final class C2366b2 {

    /* renamed from: a */
    public final String f8507a;

    /* renamed from: b */
    public final long f8508b;

    public C2366b2(long j8, String str) {
        this.f8507a = str;
        this.f8508b = j8;
    }

    /* renamed from: a */
    public final long m4496a() {
        return this.f8508b;
    }

    /* renamed from: b */
    public final String m4497b() {
        return this.f8507a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2366b2)) {
            return false;
        }
        C2366b2 c2366b2 = (C2366b2) obj;
        return AbstractC5444k.m9023c(this.f8507a, c2366b2.f8507a) && this.f8508b == c2366b2.f8508b;
    }

    public final int hashCode() {
        int hashCode = this.f8507a.hashCode() * 31;
        long j8 = this.f8508b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Token(value=");
        sb.append(this.f8507a);
        sb.append(", expiresAtMs=");
        return AbstractC4069E1.m7230p(this.f8508b, ")", sb);
    }
}

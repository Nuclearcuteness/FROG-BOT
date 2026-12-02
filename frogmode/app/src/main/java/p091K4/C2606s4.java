package p091K4;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: K4.s4 */
/* loaded from: classes3.dex */
public final class C2606s4 {

    /* renamed from: a */
    public final String f9363a;

    /* renamed from: b */
    public final long f9364b;

    public C2606s4(long j8, String str) {
        this.f9363a = str;
        this.f9364b = j8;
    }

    /* renamed from: a */
    public final String m4852a() {
        return this.f9363a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2606s4)) {
            return false;
        }
        C2606s4 c2606s4 = (C2606s4) obj;
        return AbstractC5444k.m9023c(this.f9363a, c2606s4.f9363a) && this.f9364b == c2606s4.f9364b;
    }

    public final int hashCode() {
        int hashCode = this.f9363a.hashCode() * 31;
        long j8 = this.f9364b;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BabaStreamToken(value=");
        sb.append(this.f9363a);
        sb.append(", expiresAtMs=");
        return AbstractC4069E1.m7230p(this.f9364b, ")", sb);
    }
}

package p091K4;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: K4.P4 */
/* loaded from: classes3.dex */
public final class C2208P4 {

    /* renamed from: a */
    public final String f8032a;

    /* renamed from: b */
    public final String f8033b;

    /* renamed from: c */
    public final long f8034c;

    public C2208P4(long j8, String str, String str2) {
        AbstractC5444k.m9028h(str, "cookie");
        this.f8032a = str;
        this.f8033b = str2;
        this.f8034c = j8;
    }

    /* renamed from: a */
    public final String m4356a() {
        return this.f8032a;
    }

    /* renamed from: b */
    public final long m4357b() {
        return this.f8034c;
    }

    /* renamed from: c */
    public final String m4358c() {
        return this.f8033b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2208P4)) {
            return false;
        }
        C2208P4 c2208p4 = (C2208P4) obj;
        return AbstractC5444k.m9023c(this.f8032a, c2208p4.f8032a) && AbstractC5444k.m9023c(this.f8033b, c2208p4.f8033b) && this.f8034c == c2208p4.f8034c;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f8032a.hashCode() * 31, 31, this.f8033b);
        long j8 = this.f8034c;
        return m503d + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CloudflareClearance(cookie=");
        sb.append(this.f8032a);
        sb.append(", userAgent=");
        sb.append(this.f8033b);
        sb.append(", earnedAtMs=");
        return AbstractC4069E1.m7230p(this.f8034c, ")", sb);
    }
}

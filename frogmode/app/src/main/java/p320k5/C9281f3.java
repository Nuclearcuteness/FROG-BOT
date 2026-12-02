package p320k5;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: k5.f3 */
/* loaded from: classes3.dex */
public final class C9281f3 {

    /* renamed from: a */
    public final int f39124a;

    /* renamed from: b */
    public final String f39125b;

    /* renamed from: c */
    public final long f39126c;

    public C9281f3(String str, long j8, int i8) {
        this.f39124a = i8;
        this.f39125b = str;
        this.f39126c = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9281f3)) {
            return false;
        }
        C9281f3 c9281f3 = (C9281f3) obj;
        return this.f39124a == c9281f3.f39124a && AbstractC5444k.m9023c(this.f39125b, c9281f3.f39125b) && this.f39126c == c9281f3.f39126c;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f39124a * 31, 31, this.f39125b);
        long j8 = this.f39126c;
        return m503d + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Position(entry=");
        sb.append(this.f39124a);
        sb.append(", title=");
        sb.append(this.f39125b);
        sb.append(", ms=");
        return AbstractC4069E1.m7230p(this.f39126c, ")", sb);
    }
}

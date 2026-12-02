package p091K4;

import p008B.AbstractC0203L;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: K4.z5 */
/* loaded from: classes3.dex */
public final class C2705z5 {

    /* renamed from: a */
    public final String f9670a;

    /* renamed from: b */
    public final String f9671b;

    /* renamed from: c */
    public final long f9672c;

    public C2705z5(long j8, String str, String str2) {
        AbstractC5444k.m9028h(str, "signature");
        AbstractC5444k.m9028h(str2, "time");
        this.f9670a = str;
        this.f9671b = str2;
        this.f9672c = j8;
    }

    /* renamed from: a */
    public final long m4902a() {
        return this.f9672c;
    }

    /* renamed from: b */
    public final String m4903b() {
        return this.f9670a;
    }

    /* renamed from: c */
    public final String m4904c() {
        return this.f9671b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2705z5)) {
            return false;
        }
        C2705z5 c2705z5 = (C2705z5) obj;
        return AbstractC5444k.m9023c(this.f9670a, c2705z5.f9670a) && AbstractC5444k.m9023c(this.f9671b, c2705z5.f9671b) && this.f9672c == c2705z5.f9672c;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f9670a.hashCode() * 31, 31, this.f9671b);
        long j8 = this.f9672c;
        return m503d + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HanimeCredentials(signature=");
        sb.append(this.f9670a);
        sb.append(", time=");
        sb.append(this.f9671b);
        sb.append(", readAtMs=");
        return AbstractC4069E1.m7230p(this.f9672c, ")", sb);
    }
}

package p300i5;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;

/* renamed from: i5.y3 */
/* loaded from: classes3.dex */
public final class C8284y3 {

    /* renamed from: a */
    public final String f35740a;

    /* renamed from: b */
    public final long f35741b;

    /* renamed from: c */
    public final long f35742c;

    public C8284y3(long j8, long j9, String str) {
        this.f35740a = str;
        this.f35741b = j8;
        this.f35742c = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8284y3)) {
            return false;
        }
        C8284y3 c8284y3 = (C8284y3) obj;
        return AbstractC5444k.m9023c(this.f35740a, c8284y3.f35740a) && this.f35741b == c8284y3.f35741b && this.f35742c == c8284y3.f35742c;
    }

    public final int hashCode() {
        int hashCode = this.f35740a.hashCode() * 31;
        long j8 = this.f35741b;
        int i8 = (hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f35742c;
        return i8 + ((int) (j9 ^ (j9 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerSeekMarker(label=");
        sb.append(this.f35740a);
        sb.append(", startMs=");
        sb.append(this.f35741b);
        sb.append(", endMs=");
        return AbstractC4069E1.m7230p(this.f35742c, ")", sb);
    }
}

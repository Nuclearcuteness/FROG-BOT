package p125O4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: O4.d3 */
/* loaded from: classes3.dex */
public final class C3372d3 {

    /* renamed from: a */
    public final long f12169a;

    /* renamed from: b */
    public final long f12170b;

    /* renamed from: c */
    public final String f12171c;

    /* renamed from: d */
    public final String f12172d;

    /* renamed from: e */
    public final boolean f12173e;

    public C3372d3(long j8, long j9, String str, String str2, boolean z8) {
        AbstractC5444k.m9028h(str, "settings");
        AbstractC5444k.m9028h(str2, "text");
        this.f12169a = j8;
        this.f12170b = j9;
        this.f12171c = str;
        this.f12172d = str2;
        this.f12173e = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3372d3)) {
            return false;
        }
        C3372d3 c3372d3 = (C3372d3) obj;
        return this.f12169a == c3372d3.f12169a && this.f12170b == c3372d3.f12170b && AbstractC5444k.m9023c(this.f12171c, c3372d3.f12171c) && AbstractC5444k.m9023c(this.f12172d, c3372d3.f12172d) && this.f12173e == c3372d3.f12173e;
    }

    public final int hashCode() {
        long j8 = this.f12169a;
        long j9 = this.f12170b;
        return AbstractC0203L.m503d(AbstractC0203L.m503d(((((int) (j8 ^ (j8 >>> 32))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31, 31, this.f12171c), 31, this.f12172d) + (this.f12173e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextCue(startMs=");
        sb.append(this.f12169a);
        sb.append(", endMs=");
        sb.append(this.f12170b);
        sb.append(", settings=");
        sb.append(this.f12171c);
        sb.append(", text=");
        sb.append(this.f12172d);
        sb.append(", isSubRip=");
        return AbstractC7166j.m12520n(")", sb, this.f12173e);
    }
}

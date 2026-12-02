package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.B1 */
/* loaded from: classes3.dex */
public final class C2009B1 {

    /* renamed from: a */
    public final int f7254a;

    /* renamed from: b */
    public final String f7255b;

    /* renamed from: c */
    public final int f7256c;

    public C2009B1(int i8, int i9, String str) {
        AbstractC5444k.m9028h(str, "url");
        this.f7254a = i8;
        this.f7255b = str;
        this.f7256c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2009B1)) {
            return false;
        }
        C2009B1 c2009b1 = (C2009B1) obj;
        return this.f7254a == c2009b1.f7254a && AbstractC5444k.m9023c(this.f7255b, c2009b1.f7255b) && this.f7256c == c2009b1.f7256c;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(this.f7254a * 31, 31, this.f7255b) + this.f7256c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Episode(number=");
        sb.append(this.f7254a);
        sb.append(", url=");
        sb.append(this.f7255b);
        sb.append(", mediaType=");
        return AbstractC0203L.m514o(sb, this.f7256c, ")");
    }
}

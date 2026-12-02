package p320k5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: k5.x3 */
/* loaded from: classes3.dex */
public final class C9450x3 {

    /* renamed from: a */
    public final String f39915a;

    /* renamed from: b */
    public final String f39916b;

    /* renamed from: c */
    public final int f39917c;

    public C9450x3(String str, int i8, String str2) {
        AbstractC5444k.m9028h(str, "url");
        this.f39915a = str;
        this.f39916b = str2;
        this.f39917c = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9450x3)) {
            return false;
        }
        C9450x3 c9450x3 = (C9450x3) obj;
        return AbstractC5444k.m9023c(this.f39915a, c9450x3.f39915a) && AbstractC5444k.m9023c(this.f39916b, c9450x3.f39916b) && this.f39917c == c9450x3.f39917c;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(this.f39915a.hashCode() * 31, 31, this.f39916b) + this.f39917c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FramePage(url=");
        sb.append(this.f39915a);
        sb.append(", referer=");
        sb.append(this.f39916b);
        sb.append(", depth=");
        return AbstractC0203L.m514o(sb, this.f39917c, ")");
    }
}

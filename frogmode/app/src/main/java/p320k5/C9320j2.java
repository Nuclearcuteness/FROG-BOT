package p320k5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: k5.j2 */
/* loaded from: classes3.dex */
public final class C9320j2 {

    /* renamed from: a */
    public final String f39267a;

    /* renamed from: b */
    public final String f39268b;

    /* renamed from: c */
    public final int f39269c;

    public C9320j2(String str, int i8, String str2) {
        AbstractC5444k.m9028h(str, "term");
        AbstractC5444k.m9028h(str2, "scope");
        this.f39267a = str;
        this.f39268b = str2;
        this.f39269c = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9320j2)) {
            return false;
        }
        C9320j2 c9320j2 = (C9320j2) obj;
        return AbstractC5444k.m9023c(this.f39267a, c9320j2.f39267a) && AbstractC5444k.m9023c(this.f39268b, c9320j2.f39268b) && this.f39269c == c9320j2.f39269c;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(this.f39267a.hashCode() * 31, 31, this.f39268b) + this.f39269c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Query(term=");
        sb.append(this.f39267a);
        sb.append(", scope=");
        sb.append(this.f39268b);
        sb.append(", page=");
        return AbstractC0203L.m514o(sb, this.f39269c, ")");
    }
}

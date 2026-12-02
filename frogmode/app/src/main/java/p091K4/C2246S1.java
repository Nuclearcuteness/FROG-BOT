package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.S1 */
/* loaded from: classes3.dex */
public final class C2246S1 {

    /* renamed from: a */
    public final String f8147a;

    /* renamed from: b */
    public final String f8148b;

    public C2246S1(String str, String str2) {
        AbstractC5444k.m9028h(str, "base");
        AbstractC5444k.m9028h(str2, "slug");
        this.f8147a = str;
        this.f8148b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2246S1)) {
            return false;
        }
        C2246S1 c2246s1 = (C2246S1) obj;
        return AbstractC5444k.m9023c(this.f8147a, c2246s1.f8147a) && AbstractC5444k.m9023c(this.f8148b, c2246s1.f8148b);
    }

    public final int hashCode() {
        return this.f8148b.hashCode() + (this.f8147a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Match(base=");
        sb.append(this.f8147a);
        sb.append(", slug=");
        return AbstractC5147m.m8448s(sb, this.f8148b, ")");
    }
}

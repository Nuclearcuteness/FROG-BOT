package p264e5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: e5.b */
/* loaded from: classes.dex */
public final class C6982b {

    /* renamed from: a */
    public final String f28045a;

    /* renamed from: b */
    public final String f28046b;

    public C6982b(String str, String str2) {
        this.f28045a = str;
        this.f28046b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6982b)) {
            return false;
        }
        C6982b c6982b = (C6982b) obj;
        return AbstractC5444k.m9023c(this.f28045a, c6982b.f28045a) && AbstractC5444k.m9023c(this.f28046b, c6982b.f28046b);
    }

    public final int hashCode() {
        return this.f28046b.hashCode() + (this.f28045a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CatalogChoice(value=");
        sb.append(this.f28045a);
        sb.append(", label=");
        return AbstractC5147m.m8448s(sb, this.f28046b, ")");
    }
}

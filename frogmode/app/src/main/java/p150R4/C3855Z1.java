package p150R4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: R4.Z1 */
/* loaded from: classes3.dex */
public final class C3855Z1 {

    /* renamed from: a */
    public final String f14023a;

    /* renamed from: b */
    public final String f14024b;

    public C3855Z1(String str, String str2) {
        AbstractC5444k.m9028h(str2, "label");
        this.f14023a = str;
        this.f14024b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3855Z1)) {
            return false;
        }
        C3855Z1 c3855z1 = (C3855Z1) obj;
        return AbstractC5444k.m9023c(this.f14023a, c3855z1.f14023a) && AbstractC5444k.m9023c(this.f14024b, c3855z1.f14024b);
    }

    public final int hashCode() {
        String str = this.f14023a;
        return this.f14024b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageFilterOption(value=");
        sb.append(this.f14023a);
        sb.append(", label=");
        return AbstractC5147m.m8448s(sb, this.f14024b, ")");
    }
}

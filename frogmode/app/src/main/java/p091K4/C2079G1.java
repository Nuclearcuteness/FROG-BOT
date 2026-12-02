package p091K4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: K4.G1 */
/* loaded from: classes3.dex */
public final class C2079G1 {

    /* renamed from: a */
    public final String f7563a;

    /* renamed from: b */
    public final List f7564b;

    public C2079G1(String str, List list) {
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(list, "episodes");
        this.f7563a = str;
        this.f7564b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2079G1)) {
            return false;
        }
        C2079G1 c2079g1 = (C2079G1) obj;
        return AbstractC5444k.m9023c(this.f7563a, c2079g1.f7563a) && AbstractC5444k.m9023c(this.f7564b, c2079g1.f7564b);
    }

    public final int hashCode() {
        return this.f7564b.hashCode() + (this.f7563a.hashCode() * 31);
    }

    public final String toString() {
        return "Catalog(label=" + this.f7563a + ", episodes=" + this.f7564b + ")";
    }
}

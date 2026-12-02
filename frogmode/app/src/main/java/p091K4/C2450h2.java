package p091K4;

import java.util.Map;
import p195W6.AbstractC5444k;

/* renamed from: K4.h2 */
/* loaded from: classes3.dex */
public final class C2450h2 {

    /* renamed from: a */
    public final String f8878a;

    /* renamed from: b */
    public final Map f8879b;

    public C2450h2(String str, Map map) {
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(map, "episodes");
        this.f8878a = str;
        this.f8879b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2450h2)) {
            return false;
        }
        C2450h2 c2450h2 = (C2450h2) obj;
        return AbstractC5444k.m9023c(this.f8878a, c2450h2.f8878a) && AbstractC5444k.m9023c(this.f8879b, c2450h2.f8879b);
    }

    public final int hashCode() {
        return this.f8879b.hashCode() + (this.f8878a.hashCode() * 31);
    }

    public final String toString() {
        return "Catalog(label=" + this.f8878a + ", episodes=" + this.f8879b + ")";
    }
}

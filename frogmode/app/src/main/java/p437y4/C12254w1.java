package p437y4;

import java.util.LinkedHashSet;
import java.util.Set;
import p195W6.AbstractC5444k;

/* renamed from: y4.w1 */
/* loaded from: classes3.dex */
public final class C12254w1 {

    /* renamed from: a */
    public final C12123C1 f51774a;

    /* renamed from: b */
    public final LinkedHashSet f51775b;

    public C12254w1(C12123C1 c12123c1, LinkedHashSet linkedHashSet) {
        AbstractC5444k.m9028h(linkedHashSet, "unavailableSources");
        this.f51774a = c12123c1;
        this.f51775b = linkedHashSet;
    }

    /* renamed from: a */
    public final C12123C1 m19471a() {
        return this.f51774a;
    }

    /* renamed from: b */
    public final Set m19472b() {
        return this.f51775b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12254w1)) {
            return false;
        }
        C12254w1 c12254w1 = (C12254w1) obj;
        return AbstractC5444k.m9023c(this.f51774a, c12254w1.f51774a) && AbstractC5444k.m9023c(this.f51775b, c12254w1.f51775b);
    }

    public final int hashCode() {
        C12123C1 c12123c1 = this.f51774a;
        return this.f51775b.hashCode() + ((c12123c1 == null ? 0 : c12123c1.hashCode()) * 31);
    }

    public final String toString() {
        return "ProviderCandidateResolution(resolved=" + this.f51774a + ", unavailableSources=" + this.f51775b + ")";
    }
}

package p437y4;

import java.util.LinkedHashSet;
import java.util.Set;
import p195W6.AbstractC5444k;

/* renamed from: y4.G */
/* loaded from: classes3.dex */
public final class C12133G {

    /* renamed from: a */
    public final C12130F f51187a;

    /* renamed from: b */
    public final Set f51188b;

    public C12133G(C12130F c12130f, Set set) {
        AbstractC5444k.m9028h(set, "unavailableSources");
        this.f51187a = c12130f;
        this.f51188b = set;
    }

    /* renamed from: a */
    public static C12133G m19366a(C12133G c12133g, LinkedHashSet linkedHashSet) {
        AbstractC5444k.m9028h(linkedHashSet, "unavailableSources");
        return new C12133G(c12133g.f51187a, linkedHashSet);
    }

    /* renamed from: b */
    public final C12130F m19367b() {
        return this.f51187a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12133G)) {
            return false;
        }
        C12133G c12133g = (C12133G) obj;
        return AbstractC5444k.m9023c(this.f51187a, c12133g.f51187a) && AbstractC5444k.m9023c(this.f51188b, c12133g.f51188b);
    }

    public final int hashCode() {
        C12130F c12130f = this.f51187a;
        return this.f51188b.hashCode() + ((c12130f == null ? 0 : c12130f.hashCode()) * 31);
    }

    public final String toString() {
        return "SourceResolution(resolved=" + this.f51187a + ", unavailableSources=" + this.f51188b + ")";
    }
}

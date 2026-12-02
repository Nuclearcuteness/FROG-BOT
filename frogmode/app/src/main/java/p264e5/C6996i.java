package p264e5;

import com.anilili.data.model.DiscoverFilters;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: e5.i */
/* loaded from: classes3.dex */
public final class C6996i {
    public static final C6994h Companion = new C6994h();

    /* renamed from: a */
    public final String f28178a;

    /* renamed from: b */
    public final String f28179b;

    /* renamed from: c */
    public final DiscoverFilters f28180c;

    public /* synthetic */ C6996i(int i8, String str, String str2, DiscoverFilters discoverFilters) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C6992g.INSTANCE.getDescriptor());
            throw null;
        }
        this.f28178a = str;
        this.f28179b = str2;
        this.f28180c = discoverFilters;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6996i)) {
            return false;
        }
        C6996i c6996i = (C6996i) obj;
        return AbstractC5444k.m9023c(this.f28178a, c6996i.f28178a) && AbstractC5444k.m9023c(this.f28179b, c6996i.f28179b) && AbstractC5444k.m9023c(this.f28180c, c6996i.f28180c);
    }

    public final int hashCode() {
        return this.f28180c.hashCode() + AbstractC0203L.m503d(this.f28178a.hashCode() * 31, 31, this.f28179b);
    }

    public final String toString() {
        return "DiscoveryCartridge(id=" + this.f28178a + ", name=" + this.f28179b + ", filters=" + this.f28180c + ")";
    }

    public C6996i(String str, String str2, DiscoverFilters discoverFilters) {
        AbstractC5444k.m9028h(discoverFilters, "filters");
        this.f28178a = str;
        this.f28179b = str2;
        this.f28180c = discoverFilters;
    }
}

package p264e5;

import com.anilili.data.model.DiscoverFilters;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: e5.n */
/* loaded from: classes3.dex */
public final class C7006n {

    /* renamed from: a */
    public final String f28215a;

    /* renamed from: b */
    public final String f28216b;

    /* renamed from: c */
    public final DiscoverFilters f28217c;

    public C7006n(String str, String str2, DiscoverFilters discoverFilters) {
        this.f28215a = str;
        this.f28216b = str2;
        this.f28217c = discoverFilters;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7006n)) {
            return false;
        }
        C7006n c7006n = (C7006n) obj;
        return AbstractC5444k.m9023c(this.f28215a, c7006n.f28215a) && AbstractC5444k.m9023c(this.f28216b, c7006n.f28216b) && AbstractC5444k.m9023c(this.f28217c, c7006n.f28217c);
    }

    public final int hashCode() {
        return this.f28217c.hashCode() + AbstractC0203L.m503d(this.f28215a.hashCode() * 31, 31, this.f28216b);
    }

    public final String toString() {
        return "DiscoveryRun(name=" + this.f28215a + ", caption=" + this.f28216b + ", filters=" + this.f28217c + ")";
    }
}

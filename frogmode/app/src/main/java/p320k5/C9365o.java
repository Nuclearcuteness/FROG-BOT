package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.o */
/* loaded from: classes3.dex */
public final class C9365o {

    /* renamed from: a */
    public final String f39503a;

    /* renamed from: b */
    public final String f39504b = "";

    /* renamed from: c */
    public final String f39505c;

    public C9365o(String str, String str2) {
        this.f39503a = str;
        this.f39505c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9365o)) {
            return false;
        }
        C9365o c9365o = (C9365o) obj;
        return AbstractC5444k.m9023c(this.f39503a, c9365o.f39503a) && AbstractC5444k.m9023c(this.f39504b, c9365o.f39504b) && AbstractC5444k.m9023c(this.f39505c, c9365o.f39505c);
    }

    public final int hashCode() {
        return this.f39505c.hashCode() + AbstractC0203L.m503d(this.f39503a.hashCode() * 31, 31, this.f39504b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoverySpec(label=");
        sb.append(this.f39503a);
        sb.append(", query=");
        sb.append(this.f39504b);
        sb.append(", path=");
        return AbstractC5147m.m8448s(sb, this.f39505c, ")");
    }
}

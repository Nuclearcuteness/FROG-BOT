package p150R4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: R4.G */
/* loaded from: classes3.dex */
public final class C3778G {

    /* renamed from: a */
    public final String f13674a;

    /* renamed from: b */
    public final String f13675b;

    public C3778G(String str, String str2) {
        this.f13674a = str;
        this.f13675b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3778G)) {
            return false;
        }
        C3778G c3778g = (C3778G) obj;
        return AbstractC5444k.m9023c(this.f13674a, c3778g.f13674a) && AbstractC5444k.m9023c(this.f13675b, c3778g.f13675b);
    }

    public final int hashCode() {
        return this.f13675b.hashCode() + (this.f13674a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimeListStatusOption(status=");
        sb.append(this.f13674a);
        sb.append(", label=");
        return AbstractC5147m.m8448s(sb, this.f13675b, ")");
    }
}

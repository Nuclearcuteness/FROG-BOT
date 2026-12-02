package p057G4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: G4.n */
/* loaded from: classes3.dex */
public final class C1285n {

    /* renamed from: a */
    public final String f4404a;

    /* renamed from: b */
    public final String f4405b;

    /* renamed from: c */
    public final int f4406c;

    public C1285n(String str, int i8, String str2) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "host");
        this.f4404a = str;
        this.f4405b = str2;
        this.f4406c = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1285n)) {
            return false;
        }
        C1285n c1285n = (C1285n) obj;
        return AbstractC5444k.m9023c(this.f4404a, c1285n.f4404a) && AbstractC5444k.m9023c(this.f4405b, c1285n.f4405b) && this.f4406c == c1285n.f4406c;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(this.f4404a.hashCode() * 31, 31, this.f4405b) + this.f4406c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveredTv(name=");
        sb.append(this.f4404a);
        sb.append(", host=");
        sb.append(this.f4405b);
        sb.append(", port=");
        return AbstractC0203L.m514o(sb, this.f4406c, ")");
    }
}

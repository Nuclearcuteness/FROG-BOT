package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.j0 */
/* loaded from: classes3.dex */
public final class C2476j0 {

    /* renamed from: a */
    public final String f8954a;

    /* renamed from: b */
    public final int f8955b;

    /* renamed from: c */
    public final String f8956c;

    public C2476j0(String str, int i8, String str2) {
        AbstractC5444k.m9028h(str2, "title");
        this.f8954a = str;
        this.f8955b = i8;
        this.f8956c = str2;
    }

    /* renamed from: a */
    public final int m4693a() {
        return this.f8955b;
    }

    /* renamed from: b */
    public final String m4694b() {
        return this.f8954a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2476j0)) {
            return false;
        }
        C2476j0 c2476j0 = (C2476j0) obj;
        return AbstractC5444k.m9023c(this.f8954a, c2476j0.f8954a) && this.f8955b == c2476j0.f8955b && AbstractC5444k.m9023c(this.f8956c, c2476j0.f8956c);
    }

    public final int hashCode() {
        return this.f8956c.hashCode() + (((this.f8954a.hashCode() * 31) + this.f8955b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(slug=");
        sb.append(this.f8954a);
        sb.append(", siteId=");
        sb.append(this.f8955b);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f8956c, ")");
    }
}

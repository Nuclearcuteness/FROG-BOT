package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;

/* renamed from: K4.f2 */
/* loaded from: classes3.dex */
public final class C2422f2 {

    /* renamed from: a */
    public final String f8774a;

    /* renamed from: b */
    public final String f8775b;

    /* renamed from: c */
    public final String f8776c;

    public C2422f2(String str, String str2, String str3) {
        this.f8774a = str;
        this.f8775b = str2;
        this.f8776c = str3;
    }

    /* renamed from: a */
    public final String m4612a() {
        return this.f8775b;
    }

    /* renamed from: b */
    public final String m4613b() {
        return this.f8774a;
    }

    /* renamed from: c */
    public final boolean m4614c() {
        return AbstractC7056w.m12384B0(this.f8776c, "Comic", true);
    }

    /* renamed from: d */
    public final boolean m4615d() {
        return AbstractC7056w.m12384B0(this.f8776c, "Movie", true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2422f2)) {
            return false;
        }
        C2422f2 c2422f2 = (C2422f2) obj;
        return AbstractC5444k.m9023c(this.f8774a, c2422f2.f8774a) && AbstractC5444k.m9023c(this.f8775b, c2422f2.f8775b) && AbstractC5444k.m9023c(this.f8776c, c2422f2.f8776c);
    }

    public final int hashCode() {
        return this.f8776c.hashCode() + AbstractC0203L.m503d(this.f8774a.hashCode() * 31, 31, this.f8775b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(url=");
        sb.append(this.f8774a);
        sb.append(", title=");
        sb.append(this.f8775b);
        sb.append(", type=");
        return AbstractC5147m.m8448s(sb, this.f8776c, ")");
    }
}

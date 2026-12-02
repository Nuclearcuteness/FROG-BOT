package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.K1 */
/* loaded from: classes3.dex */
public final class C2135K1 {

    /* renamed from: a */
    public final String f7727a;

    /* renamed from: b */
    public final String f7728b;

    public C2135K1(String str, String str2) {
        AbstractC5444k.m9028h(str2, "title");
        this.f7727a = str;
        this.f7728b = str2;
    }

    /* renamed from: a */
    public final String m4280a() {
        return this.f7727a;
    }

    /* renamed from: b */
    public final String m4281b() {
        return this.f7728b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2135K1)) {
            return false;
        }
        C2135K1 c2135k1 = (C2135K1) obj;
        return AbstractC5444k.m9023c(this.f7727a, c2135k1.f7727a) && AbstractC5444k.m9023c(this.f7728b, c2135k1.f7728b);
    }

    public final int hashCode() {
        return this.f7728b.hashCode() + (this.f7727a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(path=");
        sb.append(this.f7727a);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f7728b, ")");
    }
}

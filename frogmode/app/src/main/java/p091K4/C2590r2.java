package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.r2 */
/* loaded from: classes3.dex */
public final class C2590r2 {

    /* renamed from: a */
    public final String f9321a;

    /* renamed from: b */
    public final String f9322b;

    public C2590r2(String str, String str2) {
        AbstractC5444k.m9028h(str, "slug");
        AbstractC5444k.m9028h(str2, "title");
        this.f9321a = str;
        this.f9322b = str2;
    }

    /* renamed from: a */
    public final String m4829a() {
        return this.f9321a;
    }

    /* renamed from: b */
    public final String m4830b() {
        return this.f9322b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2590r2)) {
            return false;
        }
        C2590r2 c2590r2 = (C2590r2) obj;
        return AbstractC5444k.m9023c(this.f9321a, c2590r2.f9321a) && AbstractC5444k.m9023c(this.f9322b, c2590r2.f9322b);
    }

    public final int hashCode() {
        return this.f9322b.hashCode() + (this.f9321a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(slug=");
        sb.append(this.f9321a);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f9322b, ")");
    }
}

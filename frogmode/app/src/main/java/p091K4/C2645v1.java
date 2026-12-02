package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.v1 */
/* loaded from: classes3.dex */
public final class C2645v1 {

    /* renamed from: a */
    public final String f9488a;

    /* renamed from: b */
    public final String f9489b;

    public C2645v1(String str, String str2) {
        this.f9488a = str;
        this.f9489b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2645v1)) {
            return false;
        }
        C2645v1 c2645v1 = (C2645v1) obj;
        return AbstractC5444k.m9023c(this.f9488a, c2645v1.f9488a) && AbstractC5444k.m9023c(this.f9489b, c2645v1.f9489b);
    }

    public final int hashCode() {
        return this.f9489b.hashCode() + (this.f9488a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hit(slug=");
        sb.append(this.f9488a);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f9489b, ")");
    }
}

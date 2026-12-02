package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.u1 */
/* loaded from: classes3.dex */
public final class C2631u1 {

    /* renamed from: a */
    public final String f9446a;

    /* renamed from: b */
    public final String f9447b;

    public C2631u1(String str, String str2) {
        this.f9446a = str;
        this.f9447b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2631u1)) {
            return false;
        }
        C2631u1 c2631u1 = (C2631u1) obj;
        return AbstractC5444k.m9023c(this.f9446a, c2631u1.f9446a) && AbstractC5444k.m9023c(this.f9447b, c2631u1.f9447b);
    }

    public final int hashCode() {
        return this.f9447b.hashCode() + (this.f9446a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Embed(server=");
        sb.append(this.f9446a);
        sb.append(", url=");
        return AbstractC5147m.m8448s(sb, this.f9447b, ")");
    }
}

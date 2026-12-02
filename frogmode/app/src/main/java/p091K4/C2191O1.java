package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.O1 */
/* loaded from: classes3.dex */
public final class C2191O1 {

    /* renamed from: a */
    public final String f7982a;

    /* renamed from: b */
    public final String f7983b;

    public C2191O1(String str, String str2) {
        AbstractC5444k.m9028h(str2, "title");
        this.f7982a = str;
        this.f7983b = str2;
    }

    /* renamed from: a */
    public final String m4338a() {
        return this.f7982a;
    }

    /* renamed from: b */
    public final String m4339b() {
        return this.f7983b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2191O1)) {
            return false;
        }
        C2191O1 c2191o1 = (C2191O1) obj;
        return AbstractC5444k.m9023c(this.f7982a, c2191o1.f7982a) && AbstractC5444k.m9023c(this.f7983b, c2191o1.f7983b);
    }

    public final int hashCode() {
        return this.f7983b.hashCode() + (this.f7982a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Card(slug=");
        sb.append(this.f7982a);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f7983b, ")");
    }
}

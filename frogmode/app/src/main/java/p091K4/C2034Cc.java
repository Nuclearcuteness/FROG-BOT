package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.Cc */
/* loaded from: classes3.dex */
public final class C2034Cc {

    /* renamed from: a */
    public final String f7371a;

    /* renamed from: b */
    public final String f7372b;

    public C2034Cc(String str, String str2) {
        this.f7371a = str;
        this.f7372b = str2;
    }

    /* renamed from: a */
    public final String m4204a() {
        return this.f7372b;
    }

    /* renamed from: b */
    public final String m4205b() {
        return this.f7371a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2034Cc)) {
            return false;
        }
        C2034Cc c2034Cc = (C2034Cc) obj;
        return AbstractC5444k.m9023c(this.f7371a, c2034Cc.f7371a) && AbstractC5444k.m9023c(this.f7372b, c2034Cc.f7372b);
    }

    public final int hashCode() {
        return this.f7372b.hashCode() + (this.f7371a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(url=");
        sb.append(this.f7371a);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f7372b, ")");
    }
}

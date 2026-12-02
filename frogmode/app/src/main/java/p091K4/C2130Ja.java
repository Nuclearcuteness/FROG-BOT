package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.Ja */
/* loaded from: classes3.dex */
public final class C2130Ja {

    /* renamed from: a */
    public final String f7713a;

    /* renamed from: b */
    public final String f7714b;

    public C2130Ja(String str, String str2) {
        this.f7713a = str;
        this.f7714b = str2;
    }

    /* renamed from: a */
    public final String m4263a() {
        return this.f7714b;
    }

    /* renamed from: b */
    public final String m4264b() {
        return this.f7713a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2130Ja)) {
            return false;
        }
        C2130Ja c2130Ja = (C2130Ja) obj;
        return AbstractC5444k.m9023c(this.f7713a, c2130Ja.f7713a) && AbstractC5444k.m9023c(this.f7714b, c2130Ja.f7714b);
    }

    public final int hashCode() {
        return this.f7714b.hashCode() + (this.f7713a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(url=");
        sb.append(this.f7713a);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f7714b, ")");
    }
}

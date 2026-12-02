package p437y4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: y4.a */
/* loaded from: classes3.dex */
public final class C12186a {

    /* renamed from: a */
    public final String f51427a;

    /* renamed from: b */
    public final String f51428b;

    /* renamed from: c */
    public final String f51429c;

    public C12186a(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "thumbnail");
        this.f51427a = str;
        this.f51428b = str2;
        this.f51429c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12186a)) {
            return false;
        }
        C12186a c12186a = (C12186a) obj;
        return AbstractC5444k.m9023c(this.f51427a, c12186a.f51427a) && AbstractC5444k.m9023c(this.f51428b, c12186a.f51428b) && AbstractC5444k.m9023c(this.f51429c, c12186a.f51429c);
    }

    public final int hashCode() {
        return this.f51429c.hashCode() + AbstractC0203L.m503d(this.f51427a.hashCode() * 31, 31, this.f51428b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimeBackdropChoice(url=");
        sb.append(this.f51427a);
        sb.append(", thumbnail=");
        sb.append(this.f51428b);
        sb.append(", source=");
        return AbstractC5147m.m8448s(sb, this.f51429c, ")");
    }
}

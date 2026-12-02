package p193W4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: W4.p2 */
/* loaded from: classes3.dex */
public final class C5387p2 {

    /* renamed from: a */
    public final String f21901a;

    /* renamed from: b */
    public final String f21902b;

    /* renamed from: c */
    public final String f21903c;

    public C5387p2(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str2, "url");
        this.f21901a = str;
        this.f21902b = str2;
        this.f21903c = str3;
    }

    /* renamed from: a */
    public final String m8872a() {
        return AbstractC7049p.m12340O0(this.f21902b, "/vizmanga/", false) ? "VIZ Manga" : "Shonen Jump";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5387p2)) {
            return false;
        }
        C5387p2 c5387p2 = (C5387p2) obj;
        return AbstractC5444k.m9023c(this.f21901a, c5387p2.f21901a) && AbstractC5444k.m9023c(this.f21902b, c5387p2.f21902b) && AbstractC5444k.m9023c(this.f21903c, c5387p2.f21903c);
    }

    public final int hashCode() {
        return this.f21903c.hashCode() + AbstractC0203L.m503d(this.f21901a.hashCode() * 31, 31, this.f21902b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PublisherSeries(title=");
        sb.append(this.f21901a);
        sb.append(", url=");
        sb.append(this.f21902b);
        sb.append(", cover=");
        return AbstractC5147m.m8448s(sb, this.f21903c, ")");
    }
}

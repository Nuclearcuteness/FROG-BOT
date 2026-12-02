package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.g */
/* loaded from: classes3.dex */
public final class C9287g {

    /* renamed from: a */
    public final String f39152a;

    /* renamed from: b */
    public final String f39153b;

    /* renamed from: c */
    public final String f39154c;

    public C9287g(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str3, "title");
        this.f39152a = str;
        this.f39153b = str2;
        this.f39154c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9287g)) {
            return false;
        }
        C9287g c9287g = (C9287g) obj;
        return AbstractC5444k.m9023c(this.f39152a, c9287g.f39152a) && AbstractC5444k.m9023c(this.f39153b, c9287g.f39153b) && AbstractC5444k.m9023c(this.f39154c, c9287g.f39154c);
    }

    public final int hashCode() {
        return this.f39154c.hashCode() + AbstractC0203L.m503d(this.f39152a.hashCode() * 31, 31, this.f39153b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FoxCard(id=");
        sb.append(this.f39152a);
        sb.append(", image=");
        sb.append(this.f39153b);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f39154c, ")");
    }
}

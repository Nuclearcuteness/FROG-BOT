package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.k6 */
/* loaded from: classes3.dex */
public final class C9334k6 {

    /* renamed from: a */
    public final String f39318a;

    /* renamed from: b */
    public final String f39319b;

    /* renamed from: c */
    public final String f39320c;

    /* renamed from: d */
    public final String f39321d;

    /* renamed from: e */
    public final String f39322e;

    public /* synthetic */ C9334k6(int i8, String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, (i8 & 8) != 0 ? "" : str4, (i8 & 16) != 0 ? "" : str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9334k6)) {
            return false;
        }
        C9334k6 c9334k6 = (C9334k6) obj;
        return AbstractC5444k.m9023c(this.f39318a, c9334k6.f39318a) && AbstractC5444k.m9023c(this.f39319b, c9334k6.f39319b) && AbstractC5444k.m9023c(this.f39320c, c9334k6.f39320c) && AbstractC5444k.m9023c(this.f39321d, c9334k6.f39321d) && AbstractC5444k.m9023c(this.f39322e, c9334k6.f39322e);
    }

    public final int hashCode() {
        return this.f39322e.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f39318a.hashCode() * 31, 31, this.f39319b), 31, this.f39320c), 31, this.f39321d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Link(route=");
        sb.append(this.f39318a);
        sb.append(", key=");
        sb.append(this.f39319b);
        sb.append(", value=");
        sb.append(this.f39320c);
        sb.append(", params=");
        sb.append(this.f39321d);
        sb.append(", group=");
        return AbstractC5147m.m8448s(sb, this.f39322e, ")");
    }

    public C9334k6(String str, String str2, String str3, String str4, String str5) {
        AbstractC5444k.m9028h(str, "route");
        AbstractC5444k.m9028h(str3, "value");
        AbstractC5444k.m9028h(str4, "params");
        AbstractC5444k.m9028h(str5, "group");
        this.f39318a = str;
        this.f39319b = str2;
        this.f39320c = str3;
        this.f39321d = str4;
        this.f39322e = str5;
    }
}

package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.T2 */
/* loaded from: classes3.dex */
public final class C9167T2 {

    /* renamed from: a */
    public final String f38554a;

    /* renamed from: b */
    public final EnumC9176U2 f38555b;

    /* renamed from: c */
    public final String f38556c;

    /* renamed from: d */
    public final String f38557d;

    /* renamed from: e */
    public final String f38558e;

    public C9167T2(String str, EnumC9176U2 enumC9176U2, String str2, String str3, String str4) {
        AbstractC5444k.m9028h(enumC9176U2, "type");
        AbstractC5444k.m9028h(str3, "label");
        this.f38554a = str;
        this.f38555b = enumC9176U2;
        this.f38556c = str2;
        this.f38557d = str3;
        this.f38558e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9167T2)) {
            return false;
        }
        C9167T2 c9167t2 = (C9167T2) obj;
        return AbstractC5444k.m9023c(this.f38554a, c9167t2.f38554a) && this.f38555b == c9167t2.f38555b && AbstractC5444k.m9023c(this.f38556c, c9167t2.f38556c) && AbstractC5444k.m9023c(this.f38557d, c9167t2.f38557d) && AbstractC5444k.m9023c(this.f38558e, c9167t2.f38558e);
    }

    public final int hashCode() {
        return this.f38558e.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d((this.f38555b.hashCode() + (this.f38554a.hashCode() * 31)) * 31, 31, this.f38556c), 31, this.f38557d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryServer(id=");
        sb.append(this.f38554a);
        sb.append(", type=");
        sb.append(this.f38555b);
        sb.append(", base=");
        sb.append(this.f38556c);
        sb.append(", label=");
        sb.append(this.f38557d);
        sb.append(", user=");
        return AbstractC5147m.m8448s(sb, this.f38558e, ")");
    }
}

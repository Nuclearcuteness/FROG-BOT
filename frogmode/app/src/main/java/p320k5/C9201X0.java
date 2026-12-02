package p320k5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: k5.X0 */
/* loaded from: classes3.dex */
public final class C9201X0 {

    /* renamed from: a */
    public final EnumC9062H4 f38781a;

    /* renamed from: b */
    public final String f38782b;

    /* renamed from: c */
    public final String f38783c;

    /* renamed from: d */
    public final int f38784d;

    public C9201X0(int i8, String str, String str2, EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(str2, "scope");
        this.f38781a = enumC9062H4;
        this.f38782b = str;
        this.f38783c = str2;
        this.f38784d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9201X0)) {
            return false;
        }
        C9201X0 c9201x0 = (C9201X0) obj;
        return this.f38781a == c9201x0.f38781a && AbstractC5444k.m9023c(this.f38782b, c9201x0.f38782b) && AbstractC5444k.m9023c(this.f38783c, c9201x0.f38783c) && this.f38784d == c9201x0.f38784d;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38781a.hashCode() * 31, 31, this.f38782b), 31, this.f38783c) + this.f38784d;
    }

    public final String toString() {
        return "PageKey(mode=" + this.f38781a + ", query=" + this.f38782b + ", scope=" + this.f38783c + ", page=" + this.f38784d + ")";
    }
}

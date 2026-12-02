package p320k5;

import java.util.List;
import p005A4.AbstractC0165m;
import p041E6.C0911j;
import p195W6.AbstractC5444k;

/* renamed from: k5.J4 */
/* loaded from: classes3.dex */
public final class C9080J4 {

    /* renamed from: a */
    public final int f38082a;

    /* renamed from: b */
    public final int f38083b;

    /* renamed from: c */
    public final List f38084c;

    public C9080J4(int i8, int i9, List list) {
        AbstractC5444k.m9028h(list, "sources");
        this.f38082a = i8;
        this.f38083b = i9;
        this.f38084c = list;
    }

    /* renamed from: a */
    public final C9245b7 m15219a(EnumC9062H4 enumC9062H4) {
        String str;
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        if (enumC9062H4 == EnumC9062H4.f37940u) {
            C9443w5 c9443w5 = C9443w5.f39873a;
            C0911j m15665g = C9443w5.m15665g(this.f38083b);
            str = ((Number) m15665g.f3268m).intValue() + ":" + ((Number) m15665g.f3269n).intValue();
        } else {
            str = "movie";
        }
        C9443w5 c9443w52 = C9443w5.f39873a;
        return new C9245b7(enumC9062H4, String.valueOf(this.f38082a % 10000000), str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9080J4)) {
            return false;
        }
        C9080J4 c9080j4 = (C9080J4) obj;
        return this.f38082a == c9080j4.f38082a && this.f38083b == c9080j4.f38083b && AbstractC5444k.m9023c(this.f38084c, c9080j4.f38084c);
    }

    public final int hashCode() {
        return this.f38084c.hashCode() + (((this.f38082a * 31) + this.f38083b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Query(itemId=");
        sb.append(this.f38082a);
        sb.append(", entry=");
        sb.append(this.f38083b);
        sb.append(", sources=");
        return AbstractC0165m.m379B(sb, this.f38084c, ")");
    }
}

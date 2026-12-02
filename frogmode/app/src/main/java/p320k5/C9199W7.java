package p320k5;

import java.util.List;
import p005A4.AbstractC0165m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: k5.W7 */
/* loaded from: classes3.dex */
public final class C9199W7 {

    /* renamed from: a */
    public final List f38775a;

    /* renamed from: b */
    public final List f38776b;

    /* renamed from: c */
    public final List f38777c;

    /* renamed from: d */
    public final List f38778d;

    /* renamed from: e */
    public final List f38779e;

    public C9199W7(List list, List list2, List list3, List list4, List list5) {
        AbstractC5444k.m9028h(list, "featured");
        AbstractC5444k.m9028h(list2, "recent");
        AbstractC5444k.m9028h(list3, "trending");
        AbstractC5444k.m9028h(list4, "top");
        AbstractC5444k.m9028h(list5, "all");
        this.f38775a = list;
        this.f38776b = list2;
        this.f38777c = list3;
        this.f38778d = list4;
        this.f38779e = list5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9199W7)) {
            return false;
        }
        C9199W7 c9199w7 = (C9199W7) obj;
        return AbstractC5444k.m9023c(this.f38775a, c9199w7.f38775a) && AbstractC5444k.m9023c(this.f38776b, c9199w7.f38776b) && AbstractC5444k.m9023c(this.f38777c, c9199w7.f38777c) && AbstractC5444k.m9023c(this.f38778d, c9199w7.f38778d) && AbstractC5444k.m9023c(this.f38779e, c9199w7.f38779e);
    }

    public final int hashCode() {
        return this.f38779e.hashCode() + AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(this.f38775a.hashCode() * 31, 31, this.f38776b), 31, this.f38777c), 31, this.f38778d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeRails(featured=");
        sb.append(this.f38775a);
        sb.append(", recent=");
        sb.append(this.f38776b);
        sb.append(", trending=");
        sb.append(this.f38777c);
        sb.append(", top=");
        sb.append(this.f38778d);
        sb.append(", all=");
        return AbstractC0165m.m379B(sb, this.f38779e, ")");
    }
}

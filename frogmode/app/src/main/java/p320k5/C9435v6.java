package p320k5;

import java.util.List;
import p005A4.AbstractC0165m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: k5.v6 */
/* loaded from: classes3.dex */
public final class C9435v6 {

    /* renamed from: a */
    public final List f39837a;

    /* renamed from: b */
    public final List f39838b;

    /* renamed from: c */
    public final List f39839c;

    public C9435v6(List list, List list2, List list3) {
        AbstractC5444k.m9028h(list, "saved");
        AbstractC5444k.m9028h(list2, "chapters");
        this.f39837a = list;
        this.f39838b = list2;
        this.f39839c = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9435v6)) {
            return false;
        }
        C9435v6 c9435v6 = (C9435v6) obj;
        return AbstractC5444k.m9023c(this.f39837a, c9435v6.f39837a) && AbstractC5444k.m9023c(this.f39838b, c9435v6.f39838b) && AbstractC5444k.m9023c(this.f39839c, c9435v6.f39839c);
    }

    public final int hashCode() {
        return this.f39839c.hashCode() + AbstractC10303E.m16462p(this.f39837a.hashCode() * 31, 31, this.f39838b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfflineLibrary(saved=");
        sb.append(this.f39837a);
        sb.append(", chapters=");
        sb.append(this.f39838b);
        sb.append(", transfers=");
        return AbstractC0165m.m379B(sb, this.f39839c, ")");
    }
}

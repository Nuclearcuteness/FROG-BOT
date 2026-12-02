package p065H3;

import java.util.ArrayList;
import java.util.List;
import p005A4.AbstractC0165m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p349o.AbstractC10303E;

/* renamed from: H3.d */
/* loaded from: classes3.dex */
public final class C1437d {

    /* renamed from: a */
    public final String f5032a;

    /* renamed from: b */
    public final boolean f5033b;

    /* renamed from: c */
    public final List f5034c;

    /* renamed from: d */
    public final List f5035d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    public C1437d(String str, boolean z8, List list, List list2) {
        AbstractC5444k.m9028h(list, "columns");
        AbstractC5444k.m9028h(list2, "orders");
        this.f5032a = str;
        this.f5033b = z8;
        this.f5034c = list;
        this.f5035d = list2;
        List list3 = list2;
        if (list3.isEmpty()) {
            int size = list.size();
            list3 = new ArrayList(size);
            for (int i8 = 0; i8 < size; i8++) {
                list3.add("ASC");
            }
        }
        this.f5035d = (List) list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1437d) {
            C1437d c1437d = (C1437d) obj;
            if (this.f5033b == c1437d.f5033b && AbstractC5444k.m9023c(this.f5034c, c1437d.f5034c) && AbstractC5444k.m9023c(this.f5035d, c1437d.f5035d)) {
                String str = this.f5032a;
                boolean m12391I0 = AbstractC7056w.m12391I0(str, "index_", false);
                String str2 = c1437d.f5032a;
                return m12391I0 ? AbstractC7056w.m12391I0(str2, "index_", false) : str.equals(str2);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f5032a;
        return this.f5035d.hashCode() + AbstractC10303E.m16462p((((AbstractC7056w.m12391I0(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f5033b ? 1 : 0)) * 31, 31, this.f5034c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Index{name='");
        sb.append(this.f5032a);
        sb.append("', unique=");
        sb.append(this.f5033b);
        sb.append(", columns=");
        sb.append(this.f5034c);
        sb.append(", orders=");
        return AbstractC0165m.m379B(sb, this.f5035d, "'}");
    }
}

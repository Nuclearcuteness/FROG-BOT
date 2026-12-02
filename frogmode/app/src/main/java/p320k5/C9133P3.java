package p320k5;

import java.util.List;
import p005A4.AbstractC0165m;
import p059G6.C1329g;
import p195W6.AbstractC5444k;
import p317k2.C8991t;

/* renamed from: k5.P3 */
/* loaded from: classes3.dex */
public final class C9133P3 {

    /* renamed from: a */
    public final List f38374a;

    /* renamed from: b */
    public final C1329g f38375b;

    /* renamed from: c */
    public final C8991t f38376c;

    /* renamed from: d */
    public final List f38377d;

    public C9133P3(List list, C1329g c1329g, C8991t c8991t, List list2) {
        AbstractC5444k.m9028h(list2, "definitions");
        this.f38374a = list;
        this.f38375b = c1329g;
        this.f38376c = c8991t;
        this.f38377d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9133P3)) {
            return false;
        }
        C9133P3 c9133p3 = (C9133P3) obj;
        return this.f38374a.equals(c9133p3.f38374a) && this.f38375b.equals(c9133p3.f38375b) && this.f38376c.equals(c9133p3.f38376c) && AbstractC5444k.m9023c(this.f38377d, c9133p3.f38377d);
    }

    public final int hashCode() {
        return this.f38377d.hashCode() + ((this.f38376c.hashCode() + ((this.f38375b.hashCode() + (this.f38374a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Catalogue(rows=");
        sb.append(this.f38374a);
        sb.append(", byId=");
        sb.append(this.f38375b);
        sb.append(", stations=");
        sb.append(this.f38376c);
        sb.append(", definitions=");
        return AbstractC0165m.m379B(sb, this.f38377d, ")");
    }
}

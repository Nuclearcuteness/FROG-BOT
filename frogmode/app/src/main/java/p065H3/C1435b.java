package p065H3;

import java.util.List;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: H3.b */
/* loaded from: classes3.dex */
public final class C1435b {

    /* renamed from: a */
    public final String f5023a;

    /* renamed from: b */
    public final String f5024b;

    /* renamed from: c */
    public final String f5025c;

    /* renamed from: d */
    public final List f5026d;

    /* renamed from: e */
    public final List f5027e;

    public C1435b(String str, String str2, String str3, List list, List list2) {
        AbstractC5444k.m9028h(list, "columnNames");
        AbstractC5444k.m9028h(list2, "referenceColumnNames");
        this.f5023a = str;
        this.f5024b = str2;
        this.f5025c = str3;
        this.f5026d = list;
        this.f5027e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1435b)) {
            return false;
        }
        C1435b c1435b = (C1435b) obj;
        if (AbstractC5444k.m9023c(this.f5023a, c1435b.f5023a) && AbstractC5444k.m9023c(this.f5024b, c1435b.f5024b) && AbstractC5444k.m9023c(this.f5025c, c1435b.f5025c) && AbstractC5444k.m9023c(this.f5026d, c1435b.f5026d)) {
            return AbstractC5444k.m9023c(this.f5027e, c1435b.f5027e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5027e.hashCode() + AbstractC10303E.m16462p(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f5023a.hashCode() * 31, 31, this.f5024b), 31, this.f5025c), 31, this.f5026d);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.f5023a + "', onDelete='" + this.f5024b + " +', onUpdate='" + this.f5025c + "', columnNames=" + this.f5026d + ", referenceColumnNames=" + this.f5027e + '}';
    }
}

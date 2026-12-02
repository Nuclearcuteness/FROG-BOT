package p193W4;

import java.util.List;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: W4.c0 */
/* loaded from: classes3.dex */
public final class C5333c0 {

    /* renamed from: a */
    public final int f21597a;

    /* renamed from: b */
    public final String f21598b;

    /* renamed from: c */
    public final List f21599c;

    /* renamed from: d */
    public final List f21600d;

    /* renamed from: e */
    public final Integer f21601e;

    /* renamed from: f */
    public final String f21602f;

    /* renamed from: g */
    public final Integer f21603g;

    /* renamed from: h */
    public final Integer f21604h;

    /* renamed from: i */
    public final String f21605i;

    public C5333c0(int i8, String str, List list, List list2, Integer num, String str2, Integer num2, Integer num3, String str3) {
        AbstractC5444k.m9028h(str, "search");
        AbstractC5444k.m9028h(str2, "sort");
        this.f21597a = i8;
        this.f21598b = str;
        this.f21599c = list;
        this.f21600d = list2;
        this.f21601e = num;
        this.f21602f = str2;
        this.f21603g = num2;
        this.f21604h = num3;
        this.f21605i = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5333c0)) {
            return false;
        }
        C5333c0 c5333c0 = (C5333c0) obj;
        return this.f21597a == c5333c0.f21597a && AbstractC5444k.m9023c(this.f21598b, c5333c0.f21598b) && AbstractC5444k.m9023c(this.f21599c, c5333c0.f21599c) && AbstractC5444k.m9023c(this.f21600d, c5333c0.f21600d) && AbstractC5444k.m9023c(this.f21601e, c5333c0.f21601e) && AbstractC5444k.m9023c(this.f21602f, c5333c0.f21602f) && AbstractC5444k.m9023c(this.f21603g, c5333c0.f21603g) && AbstractC5444k.m9023c(this.f21604h, c5333c0.f21604h) && AbstractC5444k.m9023c(this.f21605i, c5333c0.f21605i);
    }

    public final int hashCode() {
        int m16462p = AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC0203L.m503d(this.f21597a * 31, 31, this.f21598b), 31, this.f21599c), 31, this.f21600d);
        Integer num = this.f21601e;
        int m503d = AbstractC0203L.m503d((m16462p + (num == null ? 0 : num.hashCode())) * 31, 31, this.f21602f);
        Integer num2 = this.f21603g;
        int hashCode = (m503d + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f21604h;
        int hashCode2 = (hashCode + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.f21605i;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CatalogKey(page=");
        sb.append(this.f21597a);
        sb.append(", search=");
        sb.append(this.f21598b);
        sb.append(", genres=");
        sb.append(this.f21599c);
        sb.append(", excludedGenres=");
        sb.append(this.f21600d);
        sb.append(", minimumScore=");
        sb.append(this.f21601e);
        sb.append(", sort=");
        sb.append(this.f21602f);
        sb.append(", yearFrom=");
        sb.append(this.f21603g);
        sb.append(", yearTo=");
        sb.append(this.f21604h);
        sb.append(", status=");
        return AbstractC5147m.m8448s(sb, this.f21605i, ")");
    }
}

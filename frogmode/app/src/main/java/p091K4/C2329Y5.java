package p091K4;

import java.util.List;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: K4.Y5 */
/* loaded from: classes3.dex */
public final class C2329Y5 {

    /* renamed from: a */
    public final String f8406a;

    /* renamed from: b */
    public final List f8407b;

    /* renamed from: c */
    public final double f8408c;

    public C2329Y5(String str, List list, double d8) {
        AbstractC5444k.m9028h(str, "seriesSlug");
        this.f8406a = str;
        this.f8407b = list;
        this.f8408c = d8;
    }

    /* renamed from: a */
    public final List m4472a() {
        return this.f8407b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2329Y5)) {
            return false;
        }
        C2329Y5 c2329y5 = (C2329Y5) obj;
        return AbstractC5444k.m9023c(this.f8406a, c2329y5.f8406a) && AbstractC5444k.m9023c(this.f8407b, c2329y5.f8407b) && Double.compare(this.f8408c, c2329y5.f8408c) == 0;
    }

    public final int hashCode() {
        int m16462p = AbstractC10303E.m16462p(this.f8406a.hashCode() * 31, 31, this.f8407b);
        long doubleToLongBits = Double.doubleToLongBits(this.f8408c);
        return m16462p + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public final String toString() {
        return "HanimeSeriesMatch(seriesSlug=" + this.f8406a + ", episodes=" + this.f8407b + ", score=" + this.f8408c + ")";
    }
}

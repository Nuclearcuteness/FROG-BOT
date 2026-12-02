package p228a5;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: a5.a */
/* loaded from: classes3.dex */
public final class C5971a {

    /* renamed from: a */
    public final int f23674a;

    /* renamed from: b */
    public final int f23675b;

    /* renamed from: c */
    public final long f23676c;

    /* renamed from: d */
    public final Double f23677d;

    /* renamed from: e */
    public final LinkedHashMap f23678e;

    /* renamed from: f */
    public final ArrayList f23679f;

    /* renamed from: g */
    public final List f23680g;

    /* renamed from: h */
    public final ArrayList f23681h;

    /* renamed from: i */
    public final ArrayList f23682i;

    /* renamed from: j */
    public final Object f23683j;

    /* renamed from: k */
    public final Object f23684k;

    /* renamed from: l */
    public final Integer f23685l;

    /* renamed from: m */
    public final int f23686m;

    public C5971a(int i8, int i9, long j8, Double d8, LinkedHashMap linkedHashMap, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, List list2, List list3, Integer num, int i10) {
        this.f23674a = i8;
        this.f23675b = i9;
        this.f23676c = j8;
        this.f23677d = d8;
        this.f23678e = linkedHashMap;
        this.f23679f = arrayList;
        this.f23680g = list;
        this.f23681h = arrayList2;
        this.f23682i = arrayList3;
        this.f23683j = list2;
        this.f23684k = list3;
        this.f23685l = num;
        this.f23686m = i10;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: a */
    public final List m9854a() {
        return this.f23683j;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: b */
    public final List m9855b() {
        return this.f23684k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5971a)) {
            return false;
        }
        C5971a c5971a = (C5971a) obj;
        return this.f23674a == c5971a.f23674a && this.f23675b == c5971a.f23675b && this.f23676c == c5971a.f23676c && AbstractC5444k.m9023c(this.f23677d, c5971a.f23677d) && this.f23678e.equals(c5971a.f23678e) && this.f23679f.equals(c5971a.f23679f) && this.f23680g.equals(c5971a.f23680g) && this.f23681h.equals(c5971a.f23681h) && this.f23682i.equals(c5971a.f23682i) && this.f23683j.equals(c5971a.f23683j) && this.f23684k.equals(c5971a.f23684k) && AbstractC5444k.m9023c(this.f23685l, c5971a.f23685l) && this.f23686m == c5971a.f23686m;
    }

    public final int hashCode() {
        int i8 = ((this.f23674a * 31) + this.f23675b) * 31;
        long j8 = this.f23676c;
        int i9 = (i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        Double d8 = this.f23677d;
        int hashCode = (this.f23684k.hashCode() + ((this.f23683j.hashCode() + ((this.f23682i.hashCode() + ((this.f23681h.hashCode() + AbstractC10303E.m16462p((this.f23679f.hashCode() + ((this.f23678e.hashCode() + ((i9 + (d8 == null ? 0 : d8.hashCode())) * 31)) * 31)) * 31, 31, this.f23680g)) * 31)) * 31)) * 31)) * 31;
        Integer num = this.f23685l;
        return ((hashCode + (num != null ? num.hashCode() : 0)) * 31) + this.f23686m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccountInsights(titles=");
        sb.append(this.f23674a);
        sb.append(", episodes=");
        sb.append(this.f23675b);
        sb.append(", minutesWatched=");
        sb.append(this.f23676c);
        sb.append(", meanScore=");
        sb.append(this.f23677d);
        sb.append(", statusCounts=");
        sb.append(this.f23678e);
        sb.append(", topGenres=");
        sb.append(this.f23679f);
        sb.append(", recent=");
        sb.append(this.f23680g);
        sb.append(", formats=");
        sb.append(this.f23681h);
        sb.append(", studios=");
        sb.append(this.f23682i);
        sb.append(", releaseYears=");
        sb.append(this.f23683j);
        sb.append(", scoreSpread=");
        sb.append(this.f23684k);
        sb.append(", completionRate=");
        sb.append(this.f23685l);
        sb.append(", episodesToGo=");
        return AbstractC0203L.m514o(sb, this.f23686m, ")");
    }
}

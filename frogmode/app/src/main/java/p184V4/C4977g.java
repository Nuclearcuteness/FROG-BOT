package p184V4;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p005A4.C0158f;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1120B;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;

/* renamed from: V4.g */
/* loaded from: classes3.dex */
public final class C4977g {

    /* renamed from: c */
    public static final List f20051c;

    /* renamed from: d */
    public static final List f20052d;

    /* renamed from: a */
    public final List f20053a;

    /* renamed from: b */
    public final Set f20054b;

    static {
        EnumC5007q enumC5007q = EnumC5007q.f20256q;
        EnumC5007q enumC5007q2 = EnumC5007q.f20257r;
        EnumC5007q enumC5007q3 = EnumC5007q.f20258s;
        EnumC5007q enumC5007q4 = EnumC5007q.f20259t;
        EnumC5007q enumC5007q5 = EnumC5007q.f20260u;
        EnumC5007q enumC5007q6 = EnumC5007q.f20261v;
        EnumC5007q enumC5007q7 = EnumC5007q.f20262w;
        EnumC5007q enumC5007q8 = EnumC5007q.f20263x;
        EnumC5007q enumC5007q9 = EnumC5007q.f20264y;
        f20051c = AbstractC1148q.m2345h0(enumC5007q, enumC5007q2, enumC5007q3, enumC5007q4, enumC5007q5, enumC5007q6, enumC5007q7, enumC5007q8, enumC5007q9);
        f20052d = AbstractC1148q.m2345h0(enumC5007q, enumC5007q2, enumC5007q3, enumC5007q5, enumC5007q4, enumC5007q6, enumC5007q8, enumC5007q7, enumC5007q9);
    }

    public /* synthetic */ C4977g(List list) {
        this(list, C1120B.f3914m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Set] */
    /* renamed from: a */
    public static C4977g m8212a(C4977g c4977g, ArrayList arrayList, LinkedHashSet linkedHashSet, int i8) {
        ArrayList arrayList2 = arrayList;
        if ((i8 & 1) != 0) {
            arrayList2 = c4977g.f20053a;
        }
        LinkedHashSet linkedHashSet2 = linkedHashSet;
        if ((i8 & 2) != 0) {
            linkedHashSet2 = c4977g.f20054b;
        }
        c4977g.getClass();
        AbstractC5444k.m9028h(arrayList2, "order");
        AbstractC5444k.m9028h(linkedHashSet2, "hidden");
        return new C4977g(arrayList2, linkedHashSet2);
    }

    /* renamed from: b */
    public final String m8213b() {
        return AbstractC1147p.m2306R0(this.f20053a, ",", null, null, 0, null, new C0158f(25, this), 30);
    }

    /* renamed from: c */
    public final ArrayList m8214c() {
        List list = this.f20053a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!this.f20054b.contains((EnumC5007q) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public final C4977g m8215d(EnumC5007q enumC5007q, int i8) {
        int m6301E;
        AbstractC5444k.m9028h(enumC5007q, "row");
        List list = this.f20053a;
        int indexOf = list.indexOf(enumC5007q);
        if (indexOf < 0 || (m6301E = AbstractC3487a.m6301E(i8, 0, AbstractC1148q.m2344g0(list))) == indexOf) {
            return this;
        }
        ArrayList m2334t1 = AbstractC1147p.m2334t1(list);
        m2334t1.remove(indexOf);
        m2334t1.add(m6301E, enumC5007q);
        return m8212a(this, m2334t1, null, 2);
    }

    /* renamed from: e */
    public final C4977g m8216e(EnumC5007q enumC5007q, EnumC5007q enumC5007q2, boolean z8) {
        AbstractC5444k.m9028h(enumC5007q, "row");
        if (enumC5007q != enumC5007q2) {
            List list = this.f20053a;
            if (list.contains(enumC5007q) && list.contains(enumC5007q2)) {
                ArrayList m2334t1 = AbstractC1147p.m2334t1(list);
                m2334t1.remove(enumC5007q);
                m2334t1.add(m2334t1.indexOf(enumC5007q2) + (z8 ? 1 : 0), enumC5007q);
                return m8212a(this, m2334t1, null, 2);
            }
        }
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4977g)) {
            return false;
        }
        C4977g c4977g = (C4977g) obj;
        return AbstractC5444k.m9023c(this.f20053a, c4977g.f20053a) && AbstractC5444k.m9023c(this.f20054b, c4977g.f20054b);
    }

    public final int hashCode() {
        return this.f20054b.hashCode() + (this.f20053a.hashCode() * 31);
    }

    public final String toString() {
        return "HomeLayout(order=" + this.f20053a + ", hidden=" + this.f20054b + ")";
    }

    public C4977g(List list, Set set) {
        AbstractC5444k.m9028h(list, "order");
        this.f20053a = list;
        this.f20054b = set;
    }
}

package p184V4;

import java.util.ArrayList;
import java.util.List;
import p041E6.C0907f;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: V4.f */
/* loaded from: classes.dex */
public final class C4974f {

    /* renamed from: a */
    public final List f20030a;

    /* renamed from: b */
    public final List f20031b;

    /* renamed from: c */
    public final List f20032c;

    /* renamed from: d */
    public final List f20033d;

    /* renamed from: e */
    public final List f20034e;

    /* renamed from: f */
    public final List f20035f;

    public C4974f(List list, List list2, List list3, List list4, List list5, List list6) {
        AbstractC5444k.m9028h(list, "spotlight");
        AbstractC5444k.m9028h(list2, "newest");
        AbstractC5444k.m9028h(list3, "popular");
        AbstractC5444k.m9028h(list4, "movies");
        AbstractC5444k.m9028h(list5, "topRated");
        AbstractC5444k.m9028h(list6, "upcoming");
        this.f20030a = list;
        this.f20031b = list2;
        this.f20032c = list3;
        this.f20033d = list4;
        this.f20034e = list5;
        this.f20035f = list6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* renamed from: a */
    public static C4974f m8209a(C4974f c4974f, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, int i8) {
        ArrayList arrayList7 = arrayList;
        if ((i8 & 1) != 0) {
            arrayList7 = c4974f.f20030a;
        }
        ArrayList arrayList8 = arrayList7;
        ArrayList arrayList9 = arrayList2;
        if ((i8 & 2) != 0) {
            arrayList9 = c4974f.f20031b;
        }
        ArrayList arrayList10 = arrayList9;
        ArrayList arrayList11 = arrayList3;
        if ((i8 & 4) != 0) {
            arrayList11 = c4974f.f20032c;
        }
        ArrayList arrayList12 = arrayList11;
        ArrayList arrayList13 = arrayList4;
        if ((i8 & 8) != 0) {
            arrayList13 = c4974f.f20033d;
        }
        ArrayList arrayList14 = arrayList13;
        ArrayList arrayList15 = arrayList5;
        if ((i8 & 16) != 0) {
            arrayList15 = c4974f.f20034e;
        }
        ArrayList arrayList16 = arrayList15;
        ArrayList arrayList17 = arrayList6;
        if ((i8 & 32) != 0) {
            arrayList17 = c4974f.f20035f;
        }
        ArrayList arrayList18 = arrayList17;
        c4974f.getClass();
        AbstractC5444k.m9028h(arrayList8, "spotlight");
        AbstractC5444k.m9028h(arrayList10, "newest");
        AbstractC5444k.m9028h(arrayList12, "popular");
        AbstractC5444k.m9028h(arrayList14, "movies");
        AbstractC5444k.m9028h(arrayList16, "topRated");
        AbstractC5444k.m9028h(arrayList18, "upcoming");
        return new C4974f(arrayList8, arrayList10, arrayList12, arrayList14, arrayList16, arrayList18);
    }

    /* renamed from: b */
    public final List m8210b(EnumC4915F0 enumC4915F0) {
        AbstractC5444k.m9028h(enumC4915F0, "section");
        int ordinal = enumC4915F0.ordinal();
        if (ordinal == 0) {
            return this.f20031b;
        }
        if (ordinal == 1) {
            return this.f20032c;
        }
        if (ordinal == 2) {
            return this.f20030a;
        }
        if (ordinal == 3) {
            return this.f20034e;
        }
        if (ordinal == 4) {
            return this.f20033d;
        }
        if (ordinal == 5) {
            return this.f20035f;
        }
        throw new C0907f();
    }

    /* renamed from: c */
    public final C4974f m8211c(EnumC4915F0 enumC4915F0, ArrayList arrayList) {
        AbstractC5444k.m9028h(enumC4915F0, "section");
        int ordinal = enumC4915F0.ordinal();
        if (ordinal == 0) {
            return m8209a(this, null, arrayList, null, null, null, null, 61);
        }
        if (ordinal == 1) {
            return m8209a(this, null, null, arrayList, null, null, null, 59);
        }
        if (ordinal == 2) {
            return m8209a(this, arrayList, null, null, null, null, null, 62);
        }
        if (ordinal == 3) {
            return m8209a(this, null, null, null, null, arrayList, null, 47);
        }
        if (ordinal == 4) {
            return m8209a(this, null, null, null, arrayList, null, null, 55);
        }
        if (ordinal == 5) {
            return m8209a(this, null, null, null, null, null, arrayList, 31);
        }
        throw new C0907f();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4974f)) {
            return false;
        }
        C4974f c4974f = (C4974f) obj;
        return AbstractC5444k.m9023c(this.f20030a, c4974f.f20030a) && AbstractC5444k.m9023c(this.f20031b, c4974f.f20031b) && AbstractC5444k.m9023c(this.f20032c, c4974f.f20032c) && AbstractC5444k.m9023c(this.f20033d, c4974f.f20033d) && AbstractC5444k.m9023c(this.f20034e, c4974f.f20034e) && AbstractC5444k.m9023c(this.f20035f, c4974f.f20035f);
    }

    public final int hashCode() {
        return this.f20035f.hashCode() + AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(this.f20030a.hashCode() * 31, 31, this.f20031b), 31, this.f20032c), 31, this.f20033d), 31, this.f20034e);
    }

    public final String toString() {
        return "HomeData(spotlight=" + this.f20030a + ", newest=" + this.f20031b + ", popular=" + this.f20032c + ", movies=" + this.f20033d + ", topRated=" + this.f20034e + ", upcoming=" + this.f20035f + ")";
    }
}

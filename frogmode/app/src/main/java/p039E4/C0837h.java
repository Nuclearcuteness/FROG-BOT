package p039E4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p005A4.C0159g;
import p041E6.C0911j;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: E4.h */
/* loaded from: classes3.dex */
public final class C0837h {
    public static final C0835g Companion = new C0835g();

    /* renamed from: e */
    public static final InterfaceC0908g[] f2995e;

    /* renamed from: a */
    public final List f2996a;

    /* renamed from: b */
    public final List f2997b;

    /* renamed from: c */
    public final Map f2998c;

    /* renamed from: d */
    public final Map f2999d;

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        f2995e = new InterfaceC0908g[]{AbstractC12295c.m19506A(enumC0909h, new C0159g(12)), AbstractC12295c.m19506A(enumC0909h, new C0159g(13)), AbstractC12295c.m19506A(enumC0909h, new C0159g(14)), AbstractC12295c.m19506A(enumC0909h, new C0159g(15))};
    }

    public /* synthetic */ C0837h(int i8, List list, List list2, Map map, Map map2) {
        int i9 = i8 & 1;
        C1157z c1157z = C1157z.f3959m;
        if (i9 == 0) {
            this.f2996a = c1157z;
        } else {
            this.f2996a = list;
        }
        if ((i8 & 2) == 0) {
            this.f2997b = c1157z;
        } else {
            this.f2997b = list2;
        }
        int i10 = i8 & 4;
        C1119A c1119a = C1119A.f3913m;
        if (i10 == 0) {
            this.f2998c = c1119a;
        } else {
            this.f2998c = map;
        }
        if ((i8 & 8) == 0) {
            this.f2999d = c1119a;
        } else {
            this.f2999d = map2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* renamed from: b */
    public static C0837h m1891b(C0837h c0837h, ArrayList arrayList, Map map, Map map2, int i8) {
        ArrayList arrayList2 = arrayList;
        if ((i8 & 1) != 0) {
            arrayList2 = c0837h.f2996a;
        }
        List list = c0837h.f2997b;
        if ((i8 & 4) != 0) {
            map = c0837h.f2998c;
        }
        if ((i8 & 8) != 0) {
            map2 = c0837h.f2999d;
        }
        c0837h.getClass();
        AbstractC5444k.m9028h(arrayList2, "creates");
        AbstractC5444k.m9028h(list, "deletes");
        AbstractC5444k.m9028h(map, "adds");
        AbstractC5444k.m9028h(map2, "removes");
        return new C0837h(arrayList2, list, map, map2);
    }

    /* renamed from: g */
    public static final LinkedHashMap m1892g(Map map, Map map2, Map map3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                int intValue = ((Number) obj).intValue();
                List list2 = (List) map2.get(str);
                List list3 = C1157z.f3959m;
                if (list2 == null) {
                    list2 = list3;
                }
                if (list2.contains(Integer.valueOf(intValue))) {
                    List list4 = (List) map3.get(str);
                    if (list4 != null) {
                        list3 = list4;
                    }
                    if (list3.contains(Integer.valueOf(intValue))) {
                    }
                }
                arrayList.add(obj);
            }
            linkedHashMap.put(key, arrayList);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!((List) entry2.getValue()).isEmpty()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return linkedHashMap2;
    }

    /* renamed from: h */
    public static final ArrayList m1893h(List list, List list2, List list3) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            if (!AbstractC0855q.m1920a(list2, str) || AbstractC0855q.m1920a(list3, str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final C0837h m1894a(int i8, String str) {
        AbstractC5444k.m9028h(str, "name");
        String m1921b = AbstractC0855q.m1921b(str);
        Map map = this.f2998c;
        List list = (List) map.get(m1921b);
        List list2 = C1157z.f3959m;
        if (list == null) {
            list = list2;
        }
        Map m2230i0 = AbstractC1125G.m2230i0(map, new C0911j(m1921b, AbstractC1147p.m2318d1(AbstractC1147p.m2315a1(list, Integer.valueOf(i8)), Integer.valueOf(i8))));
        Map map2 = this.f2999d;
        List list3 = (List) map2.get(m1921b);
        if (list3 != null) {
            list2 = list3;
        }
        Map m2230i02 = AbstractC1125G.m2230i0(map2, new C0911j(m1921b, AbstractC1147p.m2315a1(list2, Integer.valueOf(i8))));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : m2230i02.entrySet()) {
            if (!((List) entry.getValue()).isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return m1891b(this, null, m2230i0, linkedHashMap, 3);
    }

    /* renamed from: c */
    public final C0837h m1895c(String str) {
        AbstractC5444k.m9028h(str, "name");
        List list = this.f2996a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC0855q.m1921b((String) obj).equals(AbstractC0855q.m1921b(str))) {
                arrayList.add(obj);
            }
        }
        return m1891b(this, AbstractC1147p.m2318d1(arrayList, str), null, null, 14);
    }

    /* renamed from: d */
    public final C0837h m1896d(String str) {
        AbstractC5444k.m9028h(str, "name");
        String m1921b = AbstractC0855q.m1921b(str);
        List list = this.f2996a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC0855q.m1921b((String) obj).equals(m1921b)) {
                arrayList.add(obj);
            }
        }
        List list2 = this.f2997b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (!AbstractC0855q.m1921b((String) obj2).equals(m1921b)) {
                arrayList2.add(obj2);
            }
        }
        return new C0837h(arrayList, AbstractC1147p.m2318d1(arrayList2, str), AbstractC1125G.m2227f0(m1921b, this.f2998c), AbstractC1125G.m2227f0(m1921b, this.f2999d));
    }

    /* renamed from: e */
    public final boolean m1897e() {
        if (!this.f2996a.isEmpty() || !this.f2997b.isEmpty()) {
            return false;
        }
        Collection values = this.f2998c.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            Iterator it = values.iterator();
            while (it.hasNext()) {
                if (!((List) it.next()).isEmpty()) {
                    return false;
                }
            }
        }
        Collection values2 = this.f2999d.values();
        if ((values2 instanceof Collection) && values2.isEmpty()) {
            return true;
        }
        Iterator it2 = values2.iterator();
        while (it2.hasNext()) {
            if (!((List) it2.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0837h)) {
            return false;
        }
        C0837h c0837h = (C0837h) obj;
        return AbstractC5444k.m9023c(this.f2996a, c0837h.f2996a) && AbstractC5444k.m9023c(this.f2997b, c0837h.f2997b) && AbstractC5444k.m9023c(this.f2998c, c0837h.f2998c) && AbstractC5444k.m9023c(this.f2999d, c0837h.f2999d);
    }

    /* renamed from: f */
    public final C0837h m1898f(C0837h c0837h, C0837h c0837h2) {
        AbstractC5444k.m9028h(c0837h, "pushed");
        AbstractC5444k.m9028h(c0837h2, "kept");
        return new C0837h(m1893h(this.f2996a, c0837h.f2996a, c0837h2.f2996a), m1893h(this.f2997b, c0837h.f2997b, c0837h2.f2997b), m1892g(this.f2998c, c0837h.f2998c, c0837h2.f2998c), m1892g(this.f2999d, c0837h.f2999d, c0837h2.f2999d));
    }

    public final int hashCode() {
        return this.f2999d.hashCode() + ((this.f2998c.hashCode() + AbstractC10303E.m16462p(this.f2996a.hashCode() * 31, 31, this.f2997b)) * 31);
    }

    /* renamed from: i */
    public final C0837h m1899i(int i8, String str) {
        AbstractC5444k.m9028h(str, "name");
        String m1921b = AbstractC0855q.m1921b(str);
        Map map = this.f2999d;
        List list = (List) map.get(m1921b);
        List list2 = C1157z.f3959m;
        if (list == null) {
            list = list2;
        }
        Map m2230i0 = AbstractC1125G.m2230i0(map, new C0911j(m1921b, AbstractC1147p.m2318d1(AbstractC1147p.m2315a1(list, Integer.valueOf(i8)), Integer.valueOf(i8))));
        Map map2 = this.f2998c;
        List list3 = (List) map2.get(m1921b);
        if (list3 != null) {
            list2 = list3;
        }
        Map m2230i02 = AbstractC1125G.m2230i0(map2, new C0911j(m1921b, AbstractC1147p.m2315a1(list2, Integer.valueOf(i8))));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : m2230i02.entrySet()) {
            if (!((List) entry.getValue()).isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return m1891b(this, null, linkedHashMap, m2230i0, 3);
    }

    public final String toString() {
        return "CustomListOps(creates=" + this.f2996a + ", deletes=" + this.f2997b + ", adds=" + this.f2998c + ", removes=" + this.f2999d + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [F6.A, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v0, types: [F6.z, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C0837h(ArrayList arrayList, LinkedHashMap linkedHashMap, int i8) {
        this(arrayList, r1, r5 != 0 ? r0 : linkedHashMap, r0);
        int i9 = i8 & 1;
        ?? r12 = C1157z.f3959m;
        arrayList = i9 != 0 ? r12 : arrayList;
        int i10 = i8 & 4;
        ?? r02 = C1119A.f3913m;
    }

    public C0837h(List list, List list2, Map map, Map map2) {
        AbstractC5444k.m9028h(list, "creates");
        AbstractC5444k.m9028h(list2, "deletes");
        AbstractC5444k.m9028h(map, "adds");
        AbstractC5444k.m9028h(map2, "removes");
        this.f2996a = list;
        this.f2997b = list2;
        this.f2998c = map;
        this.f2999d = map2;
    }
}

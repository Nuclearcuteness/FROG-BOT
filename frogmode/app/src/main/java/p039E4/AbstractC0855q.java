package p039E4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p395t2.AbstractC10980c;

/* renamed from: E4.q */
/* loaded from: classes3.dex */
public abstract class AbstractC0855q {

    /* renamed from: a */
    public static final C7047n f3051a = new C7047n("\\s+");

    /* renamed from: a */
    public static final boolean m1920a(Collection collection, String str) {
        AbstractC5444k.m9028h(collection, "<this>");
        AbstractC5444k.m9028h(str, "name");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return false;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (m1921b((String) it.next()).equals(m1921b(str))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final String m1921b(String str) {
        String lowerCase = AbstractC10980c.m17932n(str, "name", str).toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0149, code lost:
    
        if (r5 == null) goto L52;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m1922c(List list, ArrayList arrayList, LinkedHashMap linkedHashMap, C0837h c0837h) {
        Object obj;
        List list2;
        Object obj2;
        ArrayList arrayList2;
        long longValue;
        C0837h c0837h2 = c0837h;
        C0841j c0841j = C0841j.f3003u;
        long currentTimeMillis = System.currentTimeMillis();
        AbstractC5444k.m9028h(list, "local");
        AbstractC5444k.m9028h(c0837h2, "ops");
        ArrayList m1925f = m1925f(arrayList, c0837h2);
        List list3 = list;
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C0827c) it.next()).f2971a);
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj3 = arrayList3.get(i8);
            i8++;
            if (m1920a(m1925f, (String) obj3)) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size2 = m1925f.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj4 = m1925f.get(i9);
            i9++;
            String str = (String) obj4;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    if (m1921b(((C0827c) it2.next()).f2971a).equals(m1921b(str))) {
                        break;
                    }
                }
            }
            arrayList5.add(obj4);
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList4, arrayList5);
        ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(m2317c1, 10));
        int size3 = m2317c1.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj5 = m2317c1.get(i10);
            i10++;
            String str2 = (String) obj5;
            String m1921b = m1921b(str2);
            Iterator it3 = list3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                if (m1921b(((C0827c) obj).f2971a).equals(m1921b)) {
                    break;
                }
            }
            C0827c c0827c = (C0827c) obj;
            List list4 = c0827c != null ? c0827c.f2972b : null;
            List list5 = C1157z.f3959m;
            if (list4 == null) {
                list4 = list5;
            }
            List list6 = list4;
            int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list6, 10));
            List list7 = list3;
            if (m2224c0 < 16) {
                m2224c0 = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
            for (Object obj6 : list6) {
                linkedHashMap2.put(Integer.valueOf(((C0854p0) obj6).f3045a), obj6);
                currentTimeMillis = currentTimeMillis;
            }
            long j8 = currentTimeMillis;
            if (!m1920a(c0837h2.f2997b, str2)) {
                list2 = (List) linkedHashMap.get(m1921b);
            }
            list2 = list5;
            List list8 = (List) c0837h2.f2999d.get(m1921b);
            if (list8 == null) {
                list8 = list5;
            }
            Set m2337w1 = AbstractC1147p.m2337w1(list8);
            List list9 = (List) c0837h2.f2998c.get(m1921b);
            if (list9 == null) {
                list9 = list5;
            }
            C1326d m7859A = AbstractC4759u.m7859A();
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                C0854p0 c0854p0 = (C0854p0) it4.next();
                Iterator it5 = it4;
                if (m2337w1.contains(Integer.valueOf(c0854p0.f3045a))) {
                    arrayList2 = m2317c1;
                } else {
                    C0854p0 c0854p02 = (C0854p0) linkedHashMap2.get(Integer.valueOf(c0854p0.f3045a));
                    if (c0854p02 != null) {
                        arrayList2 = m2317c1;
                        longValue = c0854p02.f3050f;
                    } else {
                        arrayList2 = m2317c1;
                        long j9 = c0854p0.f3050f;
                        Long valueOf = Long.valueOf(j9);
                        if (j9 <= 0) {
                            valueOf = null;
                        }
                        longValue = valueOf != null ? valueOf.longValue() : j8;
                    }
                    m7859A.add(C0854p0.m1919a(c0854p0, longValue));
                }
                it4 = it5;
                m2317c1 = arrayList2;
            }
            ArrayList arrayList7 = m2317c1;
            Iterator it6 = list9.iterator();
            while (it6.hasNext()) {
                C0854p0 c0854p03 = (C0854p0) linkedHashMap2.get(Integer.valueOf(((Number) it6.next()).intValue()));
                if (c0854p03 != null) {
                    m7859A.add(c0854p03);
                }
            }
            List list10 = c0827c != null ? c0827c.f2972b : null;
            if (list10 != null) {
                list5 = list10;
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj7 : list5) {
                C0854p0 c0854p04 = (C0854p0) obj7;
                if (((Boolean) c0841j.mo350c(Integer.valueOf(c0854p04.f3045a))).booleanValue() && !m2337w1.contains(Integer.valueOf(c0854p04.f3045a))) {
                    arrayList8.add(obj7);
                }
            }
            int size4 = arrayList8.size();
            int i11 = 0;
            while (i11 < size4) {
                Object obj8 = arrayList8.get(i11);
                i11++;
                m7859A.add((C0854p0) obj8);
            }
            C1326d m7898t = AbstractC4759u.m7898t(m7859A);
            HashSet hashSet = new HashSet();
            ArrayList arrayList9 = new ArrayList();
            ListIterator listIterator = m7898t.listIterator(0);
            while (true) {
                C1325c c1325c = (C1325c) listIterator;
                if (!c1325c.hasNext()) {
                    break;
                }
                Object next = c1325c.next();
                if (hashSet.add(Integer.valueOf(((C0854p0) next).f3045a))) {
                    arrayList9.add(next);
                }
            }
            List m2324j1 = AbstractC1147p.m2324j1(arrayList9, new C0839i(2));
            int size5 = arrayList.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size5) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i12);
                i12++;
                if (m1921b((String) obj2).equals(m1921b)) {
                    break;
                }
            }
            String str3 = (String) obj2;
            if (str3 == null) {
                String str4 = c0827c != null ? c0827c.f2971a : null;
                if (str4 != null) {
                    str2 = str4;
                }
            } else {
                str2 = str3;
            }
            arrayList6.add(new C0827c(str2, m2324j1, c0827c != null ? c0827c.f2973c : j8));
            c0837h2 = c0837h;
            list3 = list7;
            currentTimeMillis = j8;
            m2317c1 = arrayList7;
        }
        return arrayList6;
    }

    /* renamed from: d */
    public static final String m1923d(String str) {
        AbstractC5444k.m9028h(str, "raw");
        String obj = AbstractC7049p.m12333E1(AbstractC7049p.m12332D1(40, f3051a.m12327g(AbstractC7049p.m12333E1(AbstractC7056w.m12389G0(str, ',', ' ')).toString(), " "))).toString();
        if (obj.length() > 0) {
            return obj;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x033a A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList m1924e(LinkedHashMap linkedHashMap, C0837h c0837h, List list, InterfaceC5042c interfaceC5042c) {
        Object c0829d;
        int i8;
        Object obj;
        Object obj2;
        Iterator it;
        Set set;
        C0837h c0837h2 = c0837h;
        AbstractC5444k.m9028h(c0837h2, "ops");
        AbstractC5444k.m9028h(list, "canonicalNames");
        List list2 = c0837h2.f2997b;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(m1921b((String) it2.next()));
        }
        Set m2337w1 = AbstractC1147p.m2337w1(arrayList);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Map map = c0837h2.f2998c;
        Iterator it3 = map.values().iterator();
        while (it3.hasNext()) {
            linkedHashSet.addAll((Collection) it3.next());
        }
        Map map2 = c0837h2.f2999d;
        Iterator it4 = map2.values().iterator();
        while (it4.hasNext()) {
            linkedHashSet.addAll((Collection) it4.next());
        }
        if (!m2337w1.isEmpty()) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int intValue = ((Number) entry.getKey()).intValue();
                List list3 = ((C0830d0) entry.getValue()).f2979b;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it5 = list3.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        if (m2337w1.contains(m1921b((String) it5.next()))) {
                            linkedHashSet.add(Integer.valueOf(intValue));
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : linkedHashSet) {
            if (!((Boolean) interfaceC5042c.mo350c(obj3)).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj4 = arrayList2.get(i9);
            i9++;
            int intValue2 = ((Number) obj4).intValue();
            C0830d0 c0830d0 = (C0830d0) linkedHashMap.get(Integer.valueOf(intValue2));
            List list4 = c0830d0 != null ? c0830d0.f2979b : null;
            if (list4 == null) {
                list4 = C1157z.f3959m;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : map2.entrySet()) {
                if (((List) entry2.getValue()).contains(Integer.valueOf(intValue2))) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            Set keySet = linkedHashMap2.keySet();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry3 : map.entrySet()) {
                Map map3 = map;
                if (((List) entry3.getValue()).contains(Integer.valueOf(intValue2))) {
                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                }
                map = map3;
            }
            Map map4 = map;
            Set keySet2 = linkedHashMap3.keySet();
            List list5 = list4;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : list5) {
                String str = (String) obj5;
                Set set2 = keySet2;
                if (!m2337w1.contains(m1921b(str)) && !keySet.contains(m1921b(str))) {
                    arrayList4.add(obj5);
                }
                keySet2 = set2;
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it6 = keySet2.iterator();
            while (it6.hasNext()) {
                Object next = it6.next();
                String str2 = (String) next;
                if (arrayList4.isEmpty()) {
                    it = it6;
                    set = m2337w1;
                } else {
                    it = it6;
                    int size2 = arrayList4.size();
                    set = m2337w1;
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj6 = arrayList4.get(i10);
                        i10++;
                        int i11 = size2;
                        if (m1921b((String) obj6).equals(str2)) {
                            break;
                        }
                        size2 = i11;
                    }
                }
                arrayList5.add(next);
                it6 = it;
                m2337w1 = set;
            }
            Set set3 = m2337w1;
            ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
            int size3 = arrayList5.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj7 = arrayList5.get(i12);
                i12++;
                String str3 = (String) obj7;
                Iterator it7 = list.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        i8 = size3;
                        obj = null;
                        break;
                    }
                    obj = it7.next();
                    i8 = size3;
                    if (m1921b((String) obj).equals(str3)) {
                        break;
                    }
                    size3 = i8;
                }
                String str4 = (String) obj;
                if (str4 == null) {
                    Iterator it8 = c0837h2.f2996a.iterator();
                    while (true) {
                        if (!it8.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it8.next();
                        if (m1921b((String) obj2).equals(str3)) {
                            break;
                        }
                    }
                    String str5 = (String) obj2;
                    if (str5 != null) {
                        str3 = str5;
                    }
                } else {
                    str3 = str4;
                }
                arrayList6.add(str3);
                c0837h2 = c0837h;
                size3 = i8;
            }
            ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList4, arrayList6);
            ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(m2317c1, 10));
            int size4 = m2317c1.size();
            int i13 = 0;
            while (i13 < size4) {
                Object obj8 = m2317c1.get(i13);
                i13++;
                arrayList7.add(m1921b((String) obj8));
            }
            Set m2337w12 = AbstractC1147p.m2337w1(arrayList7);
            ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(list5, 10));
            Iterator it9 = list5.iterator();
            while (it9.hasNext()) {
                arrayList8.add(m1921b((String) it9.next()));
            }
            if (!m2337w12.equals(AbstractC1147p.m2337w1(arrayList8))) {
                if (c0830d0 != null) {
                    c0829d = (c0830d0.f2980c && m2317c1.isEmpty()) ? new C0829d(intValue2, c0830d0.f2978a) : new C0831e(intValue2, m2317c1, c0830d0);
                } else if (!m2317c1.isEmpty()) {
                    c0829d = new C0831e(intValue2, m2317c1, null);
                }
                if (c0829d == null) {
                    arrayList3.add(c0829d);
                }
                c0837h2 = c0837h;
                map = map4;
                m2337w1 = set3;
            }
            c0829d = null;
            if (c0829d == null) {
            }
            c0837h2 = c0837h;
            map = map4;
            m2337w1 = set3;
        }
        return arrayList3;
    }

    /* renamed from: f */
    public static final ArrayList m1925f(List list, C0837h c0837h) {
        AbstractC5444k.m9028h(list, "remoteNames");
        AbstractC5444k.m9028h(c0837h, "ops");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!m1920a(c0837h.f2997b, (String) obj)) {
                arrayList.add(obj);
            }
        }
        List list2 = c0837h.f2996a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (!m1920a(arrayList, (String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        return AbstractC1147p.m2317c1(arrayList, arrayList2);
    }
}

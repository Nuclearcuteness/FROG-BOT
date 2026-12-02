package p050F6;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import p041E6.C0911j;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;

/* renamed from: F6.G */
/* loaded from: classes.dex */
public abstract class AbstractC1125G extends AbstractC5779a {
    /* renamed from: a0 */
    public static Object m2222a0(Object obj, Map map) {
        AbstractC5444k.m9028h(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    /* renamed from: b0 */
    public static LinkedHashMap m2223b0(C0911j... c0911jArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0(c0911jArr.length));
        m2231j0(linkedHashMap, c0911jArr);
        return linkedHashMap;
    }

    /* renamed from: c0 */
    public static int m2224c0(int i8) {
        if (i8 < 0) {
            return i8;
        }
        if (i8 < 3) {
            return i8 + 1;
        }
        if (i8 < 1073741824) {
            return (int) ((i8 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: d0 */
    public static Map m2225d0(C0911j c0911j) {
        AbstractC5444k.m9028h(c0911j, "pair");
        Map singletonMap = Collections.singletonMap(c0911j.f3268m, c0911j.f3269n);
        AbstractC5444k.m9027g(singletonMap, "singletonMap(...)");
        return singletonMap;
    }

    /* renamed from: e0 */
    public static Map m2226e0(C0911j... c0911jArr) {
        if (c0911jArr.length <= 0) {
            return C1119A.f3913m;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0(c0911jArr.length));
        m2231j0(linkedHashMap, c0911jArr);
        return linkedHashMap;
    }

    /* renamed from: f0 */
    public static Map m2227f0(Object obj, Map map) {
        AbstractC5444k.m9028h(map, "<this>");
        LinkedHashMap m2235n0 = m2235n0(map);
        m2235n0.remove(obj);
        return m2228g0(m2235n0);
    }

    /* renamed from: g0 */
    public static final Map m2228g0(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        return size != 0 ? size != 1 ? linkedHashMap : m2236o0(linkedHashMap) : C1119A.f3913m;
    }

    /* renamed from: h0 */
    public static LinkedHashMap m2229h0(Map map, Map map2) {
        AbstractC5444k.m9028h(map, "<this>");
        AbstractC5444k.m9028h(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* renamed from: i0 */
    public static Map m2230i0(Map map, C0911j c0911j) {
        AbstractC5444k.m9028h(map, "<this>");
        if (map.isEmpty()) {
            return m2225d0(c0911j);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(c0911j.f3268m, c0911j.f3269n);
        return linkedHashMap;
    }

    /* renamed from: j0 */
    public static final void m2231j0(AbstractMap abstractMap, C0911j[] c0911jArr) {
        for (C0911j c0911j : c0911jArr) {
            abstractMap.put(c0911j.f3268m, c0911j.f3269n);
        }
    }

    /* renamed from: k0 */
    public static Map m2232k0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            m2234m0(iterable, linkedHashMap);
            return m2228g0(linkedHashMap);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C1119A.f3913m;
        }
        if (size == 1) {
            return m2225d0((C0911j) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0(collection.size()));
        m2234m0(iterable, linkedHashMap2);
        return linkedHashMap2;
    }

    /* renamed from: l0 */
    public static Map m2233l0(Map map) {
        AbstractC5444k.m9028h(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? m2235n0(map) : m2236o0(map) : C1119A.f3913m;
    }

    /* renamed from: m0 */
    public static final void m2234m0(Iterable iterable, LinkedHashMap linkedHashMap) {
        AbstractC5444k.m9028h(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C0911j c0911j = (C0911j) it.next();
            linkedHashMap.put(c0911j.f3268m, c0911j.f3269n);
        }
    }

    /* renamed from: n0 */
    public static LinkedHashMap m2235n0(Map map) {
        AbstractC5444k.m9028h(map, "<this>");
        return new LinkedHashMap(map);
    }

    /* renamed from: o0 */
    public static final Map m2236o0(Map map) {
        AbstractC5444k.m9028h(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        AbstractC5444k.m9027g(singletonMap, "with(...)");
        return singletonMap;
    }
}

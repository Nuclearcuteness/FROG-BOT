package p039E4;

import com.anilili.data.model.Media;
import com.anilili.data.model.WatchedFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0907f;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p322k7.C9528m0;

/* renamed from: E4.m0 */
/* loaded from: classes3.dex */
public final class C0848m0 {

    /* renamed from: a */
    public static final Set f3025a = AbstractC1130L.m2244W("CURRENT", "REPEATING", "COMPLETED", "PAUSED", "DROPPED");

    /* renamed from: a */
    public static Set m1901a(WatchedFilter watchedFilter, Map map, List list, Set set) {
        AbstractC5444k.m9028h(watchedFilter, "filter");
        AbstractC5444k.m9028h(map, "statuses");
        AbstractC5444k.m9028h(list, "history");
        int i8 = AbstractC0846l0.f3023a[watchedFilter.ordinal()];
        if (i8 == 1) {
            return C1120B.f3914m;
        }
        if (i8 == 2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (AbstractC5444k.m9023c((String) entry.getValue(), "COMPLETED")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return AbstractC1130L.m2242U(linkedHashMap.keySet(), set);
        }
        if (i8 != 3) {
            throw new C0907f();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : map.entrySet()) {
            if (f3025a.contains((String) entry2.getValue())) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        Set keySet = linkedHashMap2.keySet();
        List list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C0799B) it.next()).f2861a));
        }
        return AbstractC1130L.m2242U(AbstractC1130L.m2242U(keySet, arrayList), set);
    }

    /* renamed from: b */
    public static Set m1902b(WatchedFilter watchedFilter) {
        Map map = (Map) ((C9528m0) C0812O.f2926n.f40064m).getValue();
        List list = (List) ((C9528m0) C0812O.f2922j.f40064m).getValue();
        C0814Q c0814q = C0814Q.f2940a;
        return m1901a(watchedFilter, map, list, C0814Q.m1870d());
    }

    /* renamed from: c */
    public static boolean m1903c(Media media, WatchedFilter watchedFilter) {
        Object obj;
        Integer episodes;
        Map map = (Map) ((C9528m0) C0812O.f2926n.f40064m).getValue();
        List list = (List) ((C9528m0) C0812O.f2922j.f40064m).getValue();
        C0814Q c0814q = C0814Q.f2940a;
        LinkedHashSet m1870d = C0814Q.m1870d();
        AbstractC5444k.m9028h(media, "media");
        AbstractC5444k.m9028h(watchedFilter, "filter");
        AbstractC5444k.m9028h(map, "statuses");
        AbstractC5444k.m9028h(list, "history");
        if (watchedFilter == WatchedFilter.OFF) {
            return false;
        }
        if (!m1901a(watchedFilter, map, list, m1870d).contains(Integer.valueOf(media.getId()))) {
            if (watchedFilter != WatchedFilter.COMPLETED) {
                return false;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((C0799B) obj).f2861a == media.getId()) {
                    break;
                }
            }
            C0799B c0799b = (C0799B) obj;
            if (c0799b == null || !AbstractC5444k.m9023c(media.getStatus(), "FINISHED") || (episodes = media.getEpisodes()) == null) {
                return false;
            }
            Integer num = episodes.intValue() > 0 ? episodes : null;
            if (num == null) {
                return false;
            }
            Iterable c6434f = new C6434f(1, num.intValue(), 1);
            if (!(c6434f instanceof Collection) || !((Collection) c6434f).isEmpty()) {
                C6433e it2 = c6434f.iterator();
                while (it2.f25940o) {
                    if (!c0799b.f2871k.contains(Double.valueOf(it2.mo2221a()))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}

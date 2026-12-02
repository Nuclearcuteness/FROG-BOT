package p091K4;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p423w7.C11862s;
import p442z0.AbstractC12295c;

/* renamed from: K4.X6 */
/* loaded from: classes3.dex */
public abstract class AbstractC2317X6 {

    /* renamed from: a */
    public static final C7047n f8381a = new C7047n("\\s*[(\\[][^()\\[\\]]{1,24}[)\\]]\\s*");

    /* renamed from: b */
    public static final C7047n f8382b;

    /* renamed from: c */
    public static final C7047n f8383c;

    /* renamed from: d */
    public static final C7047n f8384d;

    /* renamed from: e */
    public static final C7047n f8385e;

    /* renamed from: f */
    public static final C7047n f8386f;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f8382b = new C7047n("\\s+[-–—|]\\s+.*\\b(?:hindi|dub|fan\\s*edit)\\b.*$", enumC7048o);
        f8383c = new C7047n("[\\s:-]*\\b(?:part|cour)\\s*\\d+\\s*$", enumC7048o);
        f8384d = new C7047n("season\\d*|specials?|\\d+");
        f8385e = new C7047n("\\s+");
        f8386f = new C7047n("(\\d+)\\s*$");
    }

    /* renamed from: a */
    public static String m4455a(String str) {
        AbstractC5444k.m9028h(str, "title");
        return AbstractC7049p.m12333E1(f8385e.m12327g(f8381a.m12327g(f8382b.m12327g(str, ""), " "), " ")).toString();
    }

    /* renamed from: b */
    public static boolean m4456b(String str) {
        AbstractC5444k.m9028h(str, "title");
        return !AbstractC5444k.m9023c(m4455a(str), AbstractC7049p.m12333E1(f8385e.m12327g(str, " ")).toString());
    }

    /* renamed from: c */
    public static InterfaceC2455h7 m4457c(C2182N6 c2182n6, Integer num) {
        if (num == null || c2182n6.f7952f == num.intValue()) {
            return new C2441g7(c2182n6, false);
        }
        return c2182n6.f7952f < num.intValue() ? new C2441g7(c2182n6, true) : C2413e7.f8744a;
    }

    /* renamed from: d */
    public static String m4458d(String str) {
        C7047n c7047n = AbstractC2017B9.f7277a;
        return AbstractC2017B9.m4170j(m4464j(str));
    }

    /* renamed from: e */
    public static C2014B6 m4459e(Map map, int i8, Collection collection) {
        AbstractC5444k.m9028h(map, "episodes");
        if (map.isEmpty()) {
            return new C2014B6(0, map);
        }
        int max = Math.max(2, i8 / 10) + i8;
        List m7871M = AbstractC4759u.m7871M(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (((Number) obj).intValue() > 0) {
                arrayList.add(obj);
            }
        }
        List m2295G0 = AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(m7871M, arrayList));
        Iterator it = m2295G0.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            int m19535l = AbstractC12295c.m19535l(Integer.valueOf(m4460f(max, ((Number) next).intValue(), map)), Integer.valueOf(m4460f(max, ((Number) next2).intValue(), map)));
            if (m19535l == 0) {
                m19535l = AbstractC12295c.m19535l(Integer.valueOf(m2295G0.indexOf(Integer.valueOf(((Number) next2).intValue()))), Integer.valueOf(m2295G0.indexOf(Integer.valueOf(((Number) next).intValue()))));
            }
            if (m19535l < 0) {
                next = next2;
            }
        }
        int intValue = ((Number) next).intValue();
        if (m4460f(max, intValue, map) * 2 >= map.size()) {
            return new C2014B6(intValue, m4465k(intValue, max, map));
        }
        Set keySet = map.keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : keySet) {
            if (((Number) obj2).intValue() > max) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() * 2 <= map.size()) {
            return new C2014B6(0, map);
        }
        int intValue2 = ((Number) AbstractC1147p.m2314Z0(arrayList2)).intValue() - 1;
        return new C2014B6(intValue2, m4465k(intValue2, max, map));
    }

    /* renamed from: f */
    public static final int m4460f(int i8, int i9, Map map) {
        Set keySet = map.keySet();
        int i10 = 0;
        if ((keySet instanceof Collection) && keySet.isEmpty()) {
            return 0;
        }
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            int i11 = i9 + 1;
            if (intValue <= i9 + i8 && i11 <= intValue && (i10 = i10 + 1) < 0) {
                AbstractC1148q.m2352o0();
                throw null;
            }
        }
        return i10;
    }

    /* renamed from: g */
    public static LinkedHashMap m4461g(String str, C11862s c11862s) {
        AbstractC5444k.m9028h(c11862s, "json");
        AbstractC5444k.m9028h(str, "body");
        List list = ((C2594r6) c11862s.m19038b(str, C2594r6.Companion.serializer())).f9337a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C2552o6 c2552o6 = (C2552o6) obj;
            if (!AbstractC7049p.m12354c1(c2552o6.f9203a) && c2552o6.f9205c > 0) {
                arrayList.add(obj);
            }
        }
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            C2552o6 c2552o62 = (C2552o6) obj2;
            linkedHashMap.put(Integer.valueOf(c2552o62.f9205c), c2552o62.f9203a);
        }
        return linkedHashMap;
    }

    /* renamed from: h */
    public static ArrayList m4462h(String str, C11862s c11862s) {
        AbstractC5444k.m9028h(c11862s, "json");
        AbstractC5444k.m9028h(str, "body");
        List list = ((C2098H6) c11862s.m19038b(str, C2098H6.Companion.serializer())).f7613a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC7049p.m12354c1(((C2140K6) obj).f7753a)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public static ArrayList m4463i(String str, C11862s c11862s) {
        List list = ((C2304W6) c11862s.m19038b(str, C2304W6.Companion.serializer())).f8354a;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2056E6) it.next()).f7473a);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* renamed from: j */
    public static String m4464j(String str) {
        AbstractC5444k.m9028h(str, "query");
        String normalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        StringBuilder m8451v = AbstractC5147m.m8451v(normalize, "normalize(...)");
        for (int i8 = 0; i8 < normalize.length(); i8++) {
            char charAt = normalize.charAt(i8);
            if (Character.getType(charAt) != 6) {
                m8451v.append(charAt);
            }
        }
        return m8451v.toString();
    }

    /* renamed from: k */
    public static LinkedHashMap m4465k(int i8, int i9, Map map) {
        Set entrySet = map.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entrySet) {
            int i10 = i8 + 1;
            int i11 = i8 + i9;
            int intValue = ((Number) ((Map.Entry) obj).getKey()).intValue();
            if (i10 <= intValue && intValue <= i11) {
                arrayList.add(obj);
            }
        }
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj2 = arrayList.get(i12);
            i12++;
            Map.Entry entry = (Map.Entry) obj2;
            linkedHashMap.put(Integer.valueOf(((Number) entry.getKey()).intValue() - i8), entry.getValue());
        }
        return linkedHashMap;
    }

    /* renamed from: l */
    public static boolean m4466l(Integer num, Integer num2) {
        return (num == null || num2 == null || Math.abs(num.intValue() - num2.intValue()) > 1) ? false : true;
    }
}

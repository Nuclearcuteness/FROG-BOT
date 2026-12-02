package p074I4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p012B3.C0331a;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1157z;
import p059G6.C1332j;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p241b7.C6434f;

/* renamed from: I4.q */
/* loaded from: classes3.dex */
public final class C1779q {

    /* renamed from: a */
    public static final Set f6350a = AbstractC1130L.m2244W("COMPLETED", "REPEATING");

    /* renamed from: a */
    public static double m3856a(long j8, long j9) {
        if (j8 <= 0) {
            return 1.0d;
        }
        double pow = Math.pow(0.5d, (j9 - j8 >= 0 ? r5 : 0L) / 3.1536E10d);
        if (pow < 0.35d) {
            return 0.35d;
        }
        return pow;
    }

    /* renamed from: b */
    public static List m3857b(C1764b c1764b, List list, C1332j c1332j, boolean z8, int i8) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList;
        AbstractC5444k.m9028h(c1332j, "exclude");
        if (list.isEmpty()) {
            return C1157z.f3959m;
        }
        HashSet hashSet = new HashSet();
        Iterator<E> it = c1332j.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            iArr = c1764b.f6296b;
            iArr2 = c1764b.f6295a;
            if (!hasNext) {
                break;
            }
            int intValue = ((Number) it.next()).intValue();
            int binarySearch = Arrays.binarySearch(iArr2, 0, iArr2.length, intValue);
            if (binarySearch >= 0) {
                intValue = iArr[binarySearch];
            }
            hashSet.add(Integer.valueOf(intValue));
        }
        List list2 = list;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            int i12 = ((C1780r) it2.next()).f6351a;
            int binarySearch2 = Arrays.binarySearch(iArr2, 0, iArr2.length, i12);
            if (binarySearch2 >= 0) {
                i12 = iArr[binarySearch2];
            }
            hashSet.add(Integer.valueOf(i12));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list2) {
            int i13 = ((C1780r) obj).f6351a;
            int binarySearch3 = Arrays.binarySearch(iArr2, 0, iArr2.length, i13);
            if (binarySearch3 >= 0) {
                i13 = iArr[binarySearch3];
            }
            Integer valueOf = Integer.valueOf(i13);
            Object obj2 = linkedHashMap.get(valueOf);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(valueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int intValue2 = ((Number) entry.getKey()).intValue();
            List list3 = (List) entry.getValue();
            Iterator it3 = list3.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it3.next();
            if (it3.hasNext()) {
                double abs = Math.abs(((C1780r) next).f6352b);
                while (true) {
                    Object next2 = it3.next();
                    Iterator it4 = it3;
                    double abs2 = Math.abs(((C1780r) next2).f6352b);
                    if (Double.compare(abs, abs2) < 0) {
                        abs = abs2;
                        next = next2;
                    }
                    if (!it4.hasNext()) {
                        break;
                    }
                    it3 = it4;
                }
            }
            C1780r c1780r = (C1780r) next;
            double d8 = c1780r.f6352b;
            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
            Iterator it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList3.add(Integer.valueOf(((C1780r) it5.next()).f6351a));
            }
            arrayList2.add(new C1778p(intValue2, d8, arrayList3, c1780r.f6351a));
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        int size = arrayList2.size();
        int i14 = 0;
        while (i14 < size) {
            Object obj3 = arrayList2.get(i14);
            int i15 = i14 + 1;
            C1778p c1778p = (C1778p) obj3;
            hashMap4.clear();
            ArrayList arrayList4 = c1778p.f6348c;
            int size2 = arrayList4.size();
            int i16 = 0;
            while (i16 < size2) {
                Object obj4 = arrayList4.get(i16);
                int i17 = i16 + 1;
                ArrayList arrayList5 = arrayList2;
                C6434f m3844b = c1764b.m3844b(((Number) obj4).intValue());
                if (m3844b == null) {
                    iArr3 = iArr;
                    i9 = size;
                } else {
                    iArr3 = iArr;
                    int i18 = m3844b.f25935m;
                    int i19 = m3844b.f25936n;
                    i9 = size;
                    if (i18 <= i19) {
                        while (true) {
                            int i20 = c1764b.f6299e[i18];
                            i10 = i15;
                            int i21 = c1764b.f6300f[i18] & 255;
                            i11 = i17;
                            arrayList = arrayList4;
                            int binarySearch4 = Arrays.binarySearch(iArr2, 0, iArr2.length, i20);
                            int i22 = binarySearch4 >= 0 ? iArr3[binarySearch4] : i20;
                            if (!hashSet.contains(Integer.valueOf(i22)) && !c1764b.m3843a(i20, 2) && (!z8 || (!c1764b.m3843a(i20, 1) && !c1764b.m3843a(i22, 1)))) {
                                double d9 = i21 / 100.0d;
                                Double d10 = (Double) hashMap4.get(Integer.valueOf(i22));
                                if (d9 > (d10 != null ? d10.doubleValue() : 0.0d)) {
                                    hashMap4.put(Integer.valueOf(i22), Double.valueOf(d9));
                                }
                            }
                            if (i18 != i19) {
                                i18++;
                                i15 = i10;
                                i17 = i11;
                                arrayList4 = arrayList;
                            }
                        }
                        iArr = iArr3;
                        arrayList2 = arrayList5;
                        size = i9;
                        i15 = i10;
                        i16 = i11;
                        arrayList4 = arrayList;
                    }
                }
                i10 = i15;
                i11 = i17;
                arrayList = arrayList4;
                iArr = iArr3;
                arrayList2 = arrayList5;
                size = i9;
                i15 = i10;
                i16 = i11;
                arrayList4 = arrayList;
            }
            ArrayList arrayList6 = arrayList2;
            int[] iArr4 = iArr;
            int i23 = size;
            int i24 = i15;
            for (Map.Entry entry2 : hashMap4.entrySet()) {
                int intValue3 = ((Number) entry2.getKey()).intValue();
                double doubleValue = c1778p.f6347b * ((Number) entry2.getValue()).doubleValue();
                Integer valueOf2 = Integer.valueOf(intValue3);
                Double d11 = (Double) hashMap.get(Integer.valueOf(intValue3));
                hashMap.put(valueOf2, Double.valueOf((d11 != null ? d11.doubleValue() : 0.0d) + doubleValue));
                Double d12 = (Double) hashMap2.get(Integer.valueOf(intValue3));
                if (doubleValue > (d12 != null ? d12.doubleValue() : 0.0d)) {
                    hashMap2.put(Integer.valueOf(intValue3), Double.valueOf(doubleValue));
                    hashMap3.put(Integer.valueOf(intValue3), Integer.valueOf(c1778p.f6349d));
                }
            }
            iArr = iArr4;
            arrayList2 = arrayList6;
            size = i23;
            i14 = i24;
        }
        Set entrySet = hashMap.entrySet();
        AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
        ArrayList arrayList7 = new ArrayList();
        for (Object obj5 : entrySet) {
            Map.Entry entry3 = (Map.Entry) obj5;
            if (((Number) entry3.getValue()).doubleValue() > 0.0d && hashMap3.containsKey(entry3.getKey())) {
                arrayList7.add(obj5);
            }
        }
        List<Map.Entry> m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList7, new C0331a(6)), i8 * 4);
        ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
        for (Map.Entry entry4 : m2326l1) {
            Object key = entry4.getKey();
            AbstractC5444k.m9027g(key, "<get-key>(...)");
            int intValue4 = ((Number) key).intValue();
            Object value = entry4.getValue();
            AbstractC5444k.m9027g(value, "<get-value>(...)");
            arrayList8.add(new C1766d(((Number) value).doubleValue(), intValue4, ((Number) AbstractC1125G.m2222a0(entry4.getKey(), hashMap3)).intValue()));
        }
        ArrayList m2334t1 = AbstractC1147p.m2334t1(arrayList8);
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList9 = new ArrayList(i8);
        while (arrayList9.size() < i8 && !m2334t1.isEmpty()) {
            int size3 = m2334t1.size();
            double d13 = Double.NEGATIVE_INFINITY;
            int i25 = 0;
            int i26 = 0;
            int i27 = 0;
            while (i27 < size3) {
                Object obj6 = m2334t1.get(i27);
                i27++;
                int i28 = i26 + 1;
                if (i26 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                C1766d c1766d = (C1766d) obj6;
                int i29 = size3;
                double d14 = d13;
                double pow = Math.pow(0.8d, ((Integer) hashMap5.get(Integer.valueOf(c1766d.f6307c))) != null ? r10.intValue() : 0) * c1766d.f6306b;
                if (pow > d14) {
                    d13 = pow;
                    i25 = i26;
                } else {
                    d13 = d14;
                }
                size3 = i29;
                i26 = i28;
            }
            C1766d c1766d2 = (C1766d) m2334t1.remove(i25);
            Integer valueOf3 = Integer.valueOf(c1766d2.f6307c);
            Integer num = (Integer) hashMap5.get(Integer.valueOf(c1766d2.f6307c));
            hashMap5.put(valueOf3, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            arrayList9.add(c1766d2);
        }
        return arrayList9;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: c */
    public static ArrayList m3858c(Collection collection, ArrayList arrayList, Map map, long j8, int i8) {
        double d8;
        double d9;
        double d10;
        double d11;
        double sqrt;
        Double d12;
        double d13;
        Map map2 = (i8 & 4) != 0 ? C1119A.f3913m : map;
        long currentTimeMillis = (i8 & 8) != 0 ? System.currentTimeMillis() : j8;
        AbstractC5444k.m9028h(collection, "list");
        AbstractC5444k.m9028h(map2, "feedback");
        Collection<C1763a> collection2 = collection;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList2.add(Double.valueOf(((C1763a) it.next()).f6293c));
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i9 = 0;
        while (true) {
            d8 = 0.0d;
            if (i9 >= size) {
                break;
            }
            Object obj = arrayList2.get(i9);
            i9++;
            if (((Number) obj).doubleValue() > 0.0d) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            d9 = 0.0d;
        } else {
            int size2 = arrayList3.size();
            double d14 = 0.0d;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList3.get(i11);
                i11++;
                d14 += ((Number) obj2).doubleValue();
                i10++;
                if (i10 < 0) {
                    AbstractC1148q.m2352o0();
                    throw null;
                }
            }
            d9 = i10 == 0 ? Double.NaN : d14 / i10;
        }
        if (arrayList3.size() < 2) {
            d10 = 0.0d;
            d11 = 1.0d;
            sqrt = 1.0d;
        } else {
            int size3 = arrayList3.size();
            double d15 = 0.0d;
            int i12 = 0;
            while (i12 < size3) {
                Object obj3 = arrayList3.get(i12);
                i12++;
                d15 += Math.pow(((Number) obj3).doubleValue() - d9, 2);
                d8 = d8;
            }
            d10 = d8;
            d11 = 1.0d;
            sqrt = Math.sqrt(d15 / arrayList3.size());
            if (sqrt < 1.0d) {
                sqrt = 1.0d;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1763a c1763a : collection2) {
            double d16 = c1763a.f6293c;
            double m6299C = d16 > d10 ? AbstractC3487a.m6299C((d16 - d9) / sqrt, -2.0d, 2.0d) : d10;
            String upperCase = c1763a.f6292b.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            switch (upperCase.hashCode()) {
                case -1941992146:
                    if (upperCase.equals("PAUSED")) {
                        d12 = Double.valueOf(0.25d);
                        break;
                    }
                    d12 = null;
                    break;
                case -1651248224:
                    if (upperCase.equals("DROPPED")) {
                        d12 = Double.valueOf(d16 >= 7.0d ? d10 : -0.8d);
                        break;
                    }
                    d12 = null;
                    break;
                case -1642965155:
                    if (upperCase.equals("PLANNING")) {
                        d12 = Double.valueOf(0.25d);
                        break;
                    }
                    d12 = null;
                    break;
                case 1383663147:
                    if (upperCase.equals("COMPLETED")) {
                        d12 = Double.valueOf(d16 <= d10 ? d11 : d16 < 5.0d ? -0.6d : AbstractC3487a.m6299C((m6299C * 0.45d) + d11, 0.2d, 2.0d));
                        break;
                    }
                    d12 = null;
                    break;
                case 1844922713:
                    if (upperCase.equals("CURRENT")) {
                        if (d16 <= d10 || d16 >= 5.0d) {
                            if (m6299C < d10) {
                                m6299C = d10;
                            }
                            d13 = (m6299C * 0.2d) + 0.8d;
                        } else {
                            d13 = -0.3d;
                        }
                        d12 = Double.valueOf(d13);
                        break;
                    }
                    d12 = null;
                    break;
                case 2131284039:
                    if (upperCase.equals("REPEATING")) {
                        d12 = Double.valueOf(1.6d);
                        break;
                    }
                    d12 = null;
                    break;
                default:
                    d12 = null;
                    break;
            }
            if (d12 != null) {
                linkedHashMap.put(Integer.valueOf(c1763a.f6291a), Double.valueOf(m3856a(c1763a.f6294d, currentTimeMillis) * d12.doubleValue()));
            }
        }
        int size4 = arrayList.size();
        int i13 = 0;
        while (i13 < size4) {
            Object obj4 = arrayList.get(i13);
            i13++;
            C1765c c1765c = (C1765c) obj4;
            if (!linkedHashMap.containsKey(Integer.valueOf(c1765c.f6302a))) {
                int i14 = c1765c.f6303b;
                linkedHashMap.put(Integer.valueOf(c1765c.f6302a), Double.valueOf(m3856a(c1765c.f6304c, currentTimeMillis) * (i14 >= 3 ? 0.9d : i14 >= 1 ? 0.45d : 0.15d)));
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            double doubleValue = ((Number) entry.getValue()).doubleValue();
            if (!linkedHashMap.containsKey(Integer.valueOf(intValue))) {
                linkedHashMap.put(Integer.valueOf(intValue), Double.valueOf(doubleValue));
            }
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList4.add(new C1780r(((Number) entry2.getValue()).doubleValue(), ((Number) entry2.getKey()).intValue()));
        }
        ArrayList arrayList5 = new ArrayList();
        int size5 = arrayList4.size();
        int i15 = 0;
        while (i15 < size5) {
            Object obj5 = arrayList4.get(i15);
            i15++;
            if (((C1780r) obj5).f6352b != d10) {
                arrayList5.add(obj5);
            }
        }
        return arrayList5;
    }
}

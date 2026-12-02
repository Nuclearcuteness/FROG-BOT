package p320k5;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1127I;
import p050F6.C1157z;
import p059G6.C1326d;
import p091K4.C2574q0;
import p091K4.C2612sa;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;

/* renamed from: k5.y4 */
/* loaded from: classes3.dex */
public abstract class AbstractC9460y4 {

    /* renamed from: a */
    public static final C7047n f39939a = new C7047n("(?i)(?:\\bchapter|\\bchapitre|\\bchap|\\bch|\\bcapitolo|第)\\.?[\\s:_-]*(\\d+(?:\\.\\d+)?)");

    /* renamed from: b */
    public static final C7047n f39940b = new C7047n("(?i)(?:chapter|chap|ch)[/_=-]*(\\d+(?:[.-]\\d+)?)");

    /* renamed from: c */
    public static final C7047n f39941c = new C7047n("^\\s*#?(\\d+(?:\\.\\d+)?)(?:\\b|\\s)");

    /* renamed from: d */
    public static final C7047n f39942d = new C7047n("(?i)\\bvol(?:ume)?\\.?\\s*(\\d+)");

    /* renamed from: e */
    public static final C7047n f39943e = new C7047n("(?i)\\b(?:chapters?|chap|ch)\\.?\\s*(\\d+)\\s*[-–—]\\s*(\\d+)\\b");

    /* renamed from: a */
    public static final BigDecimal m15694a(C5411w c5411w) {
        String m12389G0;
        String str;
        AbstractC5444k.m9028h(c5411w, "chapter");
        C7047n c7047n = f39939a;
        String str2 = c5411w.f22017a;
        C7045l m12323b = c7047n.m12323b(str2, 0);
        if (m12323b == null || (m12389G0 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
            C7045l m12323b2 = f39941c.m12323b(str2, 0);
            if (m12323b2 != null) {
                m12389G0 = (String) ((C1127I) m12323b2.m12317a()).get(1);
            } else {
                String str3 = c5411w.f22018b;
                C7045l m12323b3 = f39940b.m12323b(AbstractC7049p.m12376y1('?', str3, str3), 0);
                m12389G0 = (m12323b3 == null || (str = (String) ((C1127I) m12323b3.m12317a()).get(1)) == null) ? null : AbstractC7056w.m12389G0(str, '-', '.');
            }
        }
        if (m12389G0 != null) {
            try {
                if (AbstractC7055v.m12380v0(m12389G0)) {
                    return new BigDecimal(m12389G0);
                }
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final Integer m15695b(C5411w c5411w) {
        String str;
        AbstractC5444k.m9028h(c5411w, "chapter");
        C7045l m12323b = f39942d.m12323b(c5411w.f22017a, 0);
        if (m12323b == null || (str = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
            return null;
        }
        return AbstractC7056w.m12394L0(str);
    }

    /* renamed from: c */
    public static final C9451x4 m15696c(int i8, List list) {
        AbstractC5444k.m9028h(list, "order");
        int indexOf = list.indexOf(Integer.valueOf(i8));
        return indexOf < 0 ? new C9451x4(null, null) : new C9451x4((Integer) AbstractC1147p.m2302N0(indexOf - 1, list), (Integer) AbstractC1147p.m2302N0(indexOf + 1, list));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x022d A[LOOP:9: B:119:0x0227->B:121:0x022d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d7  */
    /* JADX WARN: Type inference failed for: r5v13, types: [F6.I] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.AbstractList, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractList m15697d(List list) {
        int i8;
        C7047n c7047n;
        boolean z8;
        Iterator it;
        List list2;
        Iterator it2;
        Integer m12394L0;
        AbstractC5444k.m9028h(list, "chapters");
        List list3 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList.add(m15694a((C5411w) it3.next()));
        }
        List list4 = list;
        C6434f m2343f0 = AbstractC1148q.m2343f0(list4);
        ArrayList arrayList2 = new ArrayList();
        C6433e it4 = m2343f0.iterator();
        while (true) {
            boolean z9 = it4.f25940o;
            i8 = 0;
            c7047n = f39943e;
            if (!z9) {
                break;
            }
            Object next = it4.next();
            if (c7047n.m12323b(((C5411w) list.get(((Number) next).intValue())).f22017a, 0) == null) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList2.get(i9);
            i9++;
            BigDecimal bigDecimal = (BigDecimal) arrayList.get(((Number) obj).intValue());
            BigDecimal bigDecimal2 = bigDecimal != null ? bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros() : null;
            if (bigDecimal2 != null) {
                arrayList3.add(bigDecimal2);
            }
        }
        Set m2337w1 = AbstractC1147p.m2337w1(arrayList3);
        C6434f m2343f02 = AbstractC1148q.m2343f0(list4);
        ArrayList arrayList4 = new ArrayList();
        C6433e it5 = m2343f02.iterator();
        while (it5.f25940o) {
            Object next2 = it5.next();
            C7045l m12323b = c7047n.m12323b(((C5411w) list.get(((Number) next2).intValue())).f22017a, 0);
            if (m12323b != null && (m12394L0 = AbstractC7056w.m12394L0((String) ((C1127I) m12323b.m12317a()).get(1))) != null) {
                int intValue = m12394L0.intValue();
                Integer m12394L02 = AbstractC7056w.m12394L0((String) ((C1127I) m12323b.m12317a()).get(2));
                if (m12394L02 != null) {
                    int intValue2 = m12394L02.intValue();
                    if (intValue >= 0 && intValue2 >= intValue && intValue2 - intValue <= 100) {
                        Iterable c6434f = new C6434f(intValue, intValue2, 1);
                        if (!(c6434f instanceof Collection) || !((Collection) c6434f).isEmpty()) {
                            C6433e it6 = c6434f.iterator();
                            while (it6.f25940o) {
                                BigDecimal valueOf = BigDecimal.valueOf(it6.mo2221a());
                                if (!m2337w1.contains(valueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : valueOf.stripTrailingZeros())) {
                                    break;
                                }
                            }
                        }
                        arrayList4.add(next2);
                    }
                }
            }
        }
        Set m2337w12 = AbstractC1147p.m2337w1(arrayList4);
        C6434f m2343f03 = AbstractC1148q.m2343f0(list4);
        ?? arrayList5 = new ArrayList();
        C6433e it7 = m2343f03.iterator();
        while (it7.f25940o) {
            Object next3 = it7.next();
            if (!m2337w12.contains(Integer.valueOf(((Number) next3).intValue()))) {
                arrayList5.add(next3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList5.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList5.get(i10);
            i10++;
            if (arrayList.get(((Number) obj2).intValue()) != null) {
                arrayList6.add(obj2);
            }
        }
        if (arrayList6.size() < 2) {
            return arrayList5;
        }
        ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
        Iterator it8 = list3.iterator();
        while (it8.hasNext()) {
            arrayList7.add(m15695b((C5411w) it8.next()));
        }
        if (!arrayList6.isEmpty()) {
            int size3 = arrayList6.size();
            int i11 = 0;
            while (i11 < size3) {
                Object obj3 = arrayList6.get(i11);
                i11++;
                if (arrayList7.get(((Number) obj3).intValue()) == null) {
                    break;
                }
            }
        }
        ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(arrayList6, 10));
        int size4 = arrayList6.size();
        int i12 = 0;
        while (i12 < size4) {
            Object obj4 = arrayList6.get(i12);
            i12++;
            arrayList8.add((Integer) arrayList7.get(((Number) obj4).intValue()));
        }
        if (AbstractC1147p.m2295G0(arrayList8).size() > 1) {
            z8 = true;
            C2574q0 c2574q0 = new C2574q0(new C2612sa(arrayList7, z8), 6, arrayList);
            for (C0911j c0911j : AbstractC1147p.m2340z1(arrayList6)) {
                i8 += AbstractC3487a.m6301E(c2574q0.compare(Integer.valueOf(((Number) c0911j.f3269n).intValue()), Integer.valueOf(((Number) c0911j.f3268m).intValue())), -1, 1);
            }
            if (i8 == 0 ? i8 <= 0 : c2574q0.compare(AbstractC1147p.m2307S0(arrayList6), AbstractC1147p.m2299K0(arrayList6)) < 0) {
                arrayList5 = AbstractC1147p.m2291C0(arrayList5);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            it = ((Iterable) arrayList5).iterator();
            Integer num = null;
            while (it.hasNext()) {
                int intValue3 = ((Number) it.next()).intValue();
                if (arrayList.get(intValue3) != null) {
                    num = Integer.valueOf(intValue3);
                } else {
                    Object obj5 = linkedHashMap.get(num);
                    if (obj5 == null) {
                        obj5 = new ArrayList();
                        linkedHashMap.put(num, obj5);
                    }
                    ((List) obj5).add(Integer.valueOf(intValue3));
                }
            }
            C1326d m7859A = AbstractC4759u.m7859A();
            list2 = (List) linkedHashMap.get(null);
            C1157z c1157z = C1157z.f3959m;
            if (list2 == null) {
                list2 = c1157z;
            }
            m7859A.addAll(list2);
            List m2324j1 = AbstractC1147p.m2324j1(arrayList6, c2574q0);
            ArrayList arrayList9 = new ArrayList();
            it2 = m2324j1.iterator();
            while (it2.hasNext()) {
                int intValue4 = ((Number) it2.next()).intValue();
                List m7871M = AbstractC4759u.m7871M(Integer.valueOf(intValue4));
                List list5 = (List) linkedHashMap.get(Integer.valueOf(intValue4));
                if (list5 == null) {
                    list5 = c1157z;
                }
                AbstractC1154w.m2361v0(arrayList9, AbstractC1147p.m2317c1(m7871M, list5));
            }
            m7859A.addAll(arrayList9);
            return AbstractC4759u.m7898t(m7859A);
        }
        z8 = false;
        C2574q0 c2574q02 = new C2574q0(new C2612sa(arrayList7, z8), 6, arrayList);
        while (r3.hasNext()) {
        }
        if (i8 == 0) {
            arrayList5 = AbstractC1147p.m2291C0(arrayList5);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            it = ((Iterable) arrayList5).iterator();
            Integer num2 = null;
            while (it.hasNext()) {
            }
            C1326d m7859A2 = AbstractC4759u.m7859A();
            list2 = (List) linkedHashMap2.get(null);
            C1157z c1157z2 = C1157z.f3959m;
            if (list2 == null) {
            }
            m7859A2.addAll(list2);
            List m2324j12 = AbstractC1147p.m2324j1(arrayList6, c2574q02);
            ArrayList arrayList92 = new ArrayList();
            it2 = m2324j12.iterator();
            while (it2.hasNext()) {
            }
            m7859A2.addAll(arrayList92);
            return AbstractC4759u.m7898t(m7859A2);
        }
        arrayList5 = AbstractC1147p.m2291C0(arrayList5);
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        it = ((Iterable) arrayList5).iterator();
        Integer num22 = null;
        while (it.hasNext()) {
        }
        C1326d m7859A22 = AbstractC4759u.m7859A();
        list2 = (List) linkedHashMap22.get(null);
        C1157z c1157z22 = C1157z.f3959m;
        if (list2 == null) {
        }
        m7859A22.addAll(list2);
        List m2324j122 = AbstractC1147p.m2324j1(arrayList6, c2574q02);
        ArrayList arrayList922 = new ArrayList();
        it2 = m2324j122.iterator();
        while (it2.hasNext()) {
        }
        m7859A22.addAll(arrayList922);
        return AbstractC4759u.m7898t(m7859A22);
    }
}

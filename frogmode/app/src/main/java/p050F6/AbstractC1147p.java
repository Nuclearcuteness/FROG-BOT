package p050F6;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import p008B.AbstractC0203L;
import p015B6.C0374l;
import p039E4.C0800C;
import p041E6.C0911j;
import p129P.AbstractC3489c;
import p174U3.AbstractC4759u;
import p184V4.C5000n1;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p221Z6.AbstractC5851d;
import p442z0.AbstractC12295c;

/* renamed from: F6.p */
/* loaded from: classes.dex */
public abstract class AbstractC1147p extends AbstractC1154w {
    /* renamed from: C0 */
    public static C1127I m2291C0(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        return new C1127I(list);
    }

    /* renamed from: D0 */
    public static C1155x m2292D0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        return new C1155x(0, iterable);
    }

    /* renamed from: E0 */
    public static ArrayList m2293E0(Iterable iterable, int i8) {
        AbstractC5444k.m9028h(iterable, "<this>");
        AbstractC4759u.m7900v(i8, i8);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator m7884b0 = AbstractC4759u.m7884b0(iterable.iterator(), i8, i8);
            while (m7884b0.hasNext()) {
                arrayList.add((List) m7884b0.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i8) + (size % i8 == 0 ? 0 : 1));
        int i9 = 0;
        while (i9 >= 0 && i9 < size) {
            int i10 = size - i9;
            if (i8 <= i10) {
                i10 = i8;
            }
            ArrayList arrayList3 = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList3.add(list.get(i11 + i9));
            }
            arrayList2.add(arrayList3);
            i9 += i8;
        }
        return arrayList2;
    }

    /* renamed from: F0 */
    public static boolean m2294F0(Iterable iterable, Object obj) {
        AbstractC5444k.m9028h(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(obj) : m2303O0(iterable, obj) >= 0;
    }

    /* renamed from: G0 */
    public static List m2295G0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        return m2332r1(m2336v1(iterable));
    }

    /* renamed from: H0 */
    public static List m2296H0(Iterable iterable, int i8) {
        ArrayList arrayList;
        Object obj;
        AbstractC5444k.m9028h(iterable, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Requested element count ", i8, " is less than zero.").toString());
        }
        if (i8 == 0) {
            return m2332r1(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i8;
            if (size <= 0) {
                return C1157z.f3959m;
            }
            if (size == 1) {
                if (iterable instanceof List) {
                    obj = m2307S0((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection is empty.");
                    }
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                    obj = next;
                }
                return AbstractC4759u.m7871M(obj);
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i8 < size2) {
                        arrayList.add(list.get(i8));
                        i8++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i8);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i9 = 0;
        for (Object obj2 : iterable) {
            if (i9 >= i8) {
                arrayList.add(obj2);
            } else {
                i9++;
            }
        }
        return AbstractC1148q.m2349l0(arrayList);
    }

    /* renamed from: I0 */
    public static ArrayList m2297I0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: J0 */
    public static Object m2298J0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        if (iterable instanceof List) {
            return m2299K0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* renamed from: K0 */
    public static Object m2299K0(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* renamed from: L0 */
    public static Object m2300L0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* renamed from: M0 */
    public static Object m2301M0(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: N0 */
    public static Object m2302N0(int i8, List list) {
        AbstractC5444k.m9028h(list, "<this>");
        if (i8 < 0 || i8 >= list.size()) {
            return null;
        }
        return list.get(i8);
    }

    /* renamed from: O0 */
    public static int m2303O0(Iterable iterable, Object obj) {
        AbstractC5444k.m9028h(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i8 = 0;
        for (Object obj2 : iterable) {
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            if (AbstractC5444k.m9023c(obj, obj2)) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* renamed from: P0 */
    public static final void m2304P0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(iterable, "<this>");
        sb.append(charSequence2);
        int i9 = 0;
        for (Object obj : iterable) {
            i9++;
            if (i9 > 1) {
                sb.append(charSequence);
            }
            if (i8 >= 0 && i9 > i8) {
                break;
            } else {
                AbstractC3489c.m6481s(sb, obj, interfaceC5042c);
            }
        }
        if (i8 >= 0 && i9 > i8) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    /* renamed from: Q0 */
    public static /* synthetic */ void m2305Q0(List list, StringBuilder sb, C5000n1 c5000n1, int i8) {
        if ((i8 & 64) != 0) {
            c5000n1 = null;
        }
        m2304P0(list, sb, "\n", "", "", -1, "...", c5000n1);
    }

    /* renamed from: R0 */
    public static String m2306R0(Iterable iterable, CharSequence charSequence, String str, String str2, int i8, String str3, InterfaceC5042c interfaceC5042c, int i9) {
        if ((i9 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence2 = charSequence;
        String str4 = (i9 & 2) != 0 ? "" : str;
        String str5 = (i9 & 4) != 0 ? "" : str2;
        int i10 = (i9 & 8) != 0 ? -1 : i8;
        if ((i9 & 16) != 0) {
            str3 = "...";
        }
        String str6 = str3;
        if ((i9 & 32) != 0) {
            interfaceC5042c = null;
        }
        AbstractC5444k.m9028h(iterable, "<this>");
        AbstractC5444k.m9028h(charSequence2, "separator");
        AbstractC5444k.m9028h(str4, "prefix");
        StringBuilder sb = new StringBuilder();
        m2304P0(iterable, sb, charSequence2, str4, str5, i10, str6, interfaceC5042c);
        return sb.toString();
    }

    /* renamed from: S0 */
    public static Object m2307S0(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(AbstractC1148q.m2344g0(list));
    }

    /* renamed from: T0 */
    public static Object m2308T0(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* renamed from: U0 */
    public static Comparable m2309U0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* renamed from: V0 */
    public static Double m2310V0(Set set) {
        AbstractC5444k.m9028h(set, "<this>");
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double doubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            doubleValue = Math.max(doubleValue, ((Number) it.next()).doubleValue());
        }
        return Double.valueOf(doubleValue);
    }

    /* renamed from: W0 */
    public static Comparable m2311W0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* renamed from: X0 */
    public static Object m2312X0(Iterable iterable, Comparator comparator) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    /* renamed from: Y0 */
    public static Comparable m2313Y0(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* renamed from: Z0 */
    public static Comparable m2314Z0(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* renamed from: a1 */
    public static ArrayList m2315a1(Iterable iterable, Object obj) {
        AbstractC5444k.m9028h(iterable, "<this>");
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
        boolean z8 = false;
        for (Object obj2 : iterable) {
            boolean z9 = true;
            if (!z8 && AbstractC5444k.m9023c(obj2, obj)) {
                z8 = true;
                z9 = false;
            }
            if (z9) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* renamed from: b1 */
    public static List m2316b1(Iterable iterable, Iterable iterable2) {
        AbstractC5444k.m9028h(iterable, "<this>");
        Collection m2362w0 = AbstractC1154w.m2362w0(iterable2);
        if (m2362w0.isEmpty()) {
            return m2332r1(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!m2362w0.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: c1 */
    public static ArrayList m2317c1(Collection collection, Iterable iterable) {
        AbstractC5444k.m9028h(collection, "<this>");
        AbstractC5444k.m9028h(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            AbstractC1154w.m2361v0(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* renamed from: d1 */
    public static ArrayList m2318d1(Collection collection, Object obj) {
        AbstractC5444k.m9028h(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* renamed from: e1 */
    public static Object m2319e1(Collection collection, AbstractC5851d abstractC5851d) {
        AbstractC5444k.m9028h(collection, "<this>");
        AbstractC5444k.m9028h(abstractC5851d, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Collection collection2 = collection;
        int mo9635c = abstractC5851d.mo9635c(collection.size());
        boolean z8 = collection2 instanceof List;
        if (z8) {
            return ((List) collection2).get(mo9635c);
        }
        C0800C c0800c = new C0800C(mo9635c, 1);
        if (z8) {
            List list = (List) collection2;
            if (mo9635c >= 0 && mo9635c < list.size()) {
                return list.get(mo9635c);
            }
            c0800c.mo350c(Integer.valueOf(mo9635c));
            throw null;
        }
        if (mo9635c < 0) {
            c0800c.mo350c(Integer.valueOf(mo9635c));
            throw null;
        }
        int i8 = 0;
        for (Object obj : collection2) {
            int i9 = i8 + 1;
            if (mo9635c == i8) {
                return obj;
            }
            i8 = i9;
        }
        c0800c.mo350c(Integer.valueOf(mo9635c));
        throw null;
    }

    /* renamed from: f1 */
    public static List m2320f1(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m2332r1(iterable);
        }
        List m2335u1 = m2335u1(iterable);
        Collections.reverse(m2335u1);
        return m2335u1;
    }

    /* renamed from: g1 */
    public static Object m2321g1(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    /* renamed from: h1 */
    public static Object m2322h1(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* renamed from: i1 */
    public static List m2323i1(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List m2335u1 = m2335u1(iterable);
            AbstractC1153v.m2356s0(m2335u1);
            return m2335u1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m2332r1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        AbstractC5444k.m9028h(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return AbstractC1145n.m2259S(array);
    }

    /* renamed from: j1 */
    public static List m2324j1(Iterable iterable, Comparator comparator) {
        AbstractC5444k.m9028h(iterable, "<this>");
        AbstractC5444k.m9028h(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List m2335u1 = m2335u1(iterable);
            AbstractC1153v.m2357t0(comparator, m2335u1);
            return m2335u1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m2332r1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        AbstractC5444k.m9028h(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return AbstractC1145n.m2259S(array);
    }

    /* renamed from: k1 */
    public static int m2325k1(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        Iterator it = iterable.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            i8 += ((Number) it.next()).intValue();
        }
        return i8;
    }

    /* renamed from: l1 */
    public static List m2326l1(Iterable iterable, int i8) {
        AbstractC5444k.m9028h(iterable, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Requested element count ", i8, " is less than zero.").toString());
        }
        if (i8 == 0) {
            return C1157z.f3959m;
        }
        if (iterable instanceof Collection) {
            if (i8 >= ((Collection) iterable).size()) {
                return m2332r1(iterable);
            }
            if (i8 == 1) {
                return AbstractC4759u.m7871M(m2298J0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i8);
        Iterator it = iterable.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i9++;
            if (i9 == i8) {
                break;
            }
        }
        return AbstractC1148q.m2349l0(arrayList);
    }

    /* renamed from: m1 */
    public static List m2327m1(int i8, List list) {
        AbstractC5444k.m9028h(list, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Requested element count ", i8, " is less than zero.").toString());
        }
        if (i8 == 0) {
            return C1157z.f3959m;
        }
        int size = list.size();
        if (i8 >= size) {
            return m2332r1(list);
        }
        if (i8 == 1) {
            return AbstractC4759u.m7871M(m2307S0(list));
        }
        ArrayList arrayList = new ArrayList(i8);
        if (list instanceof RandomAccess) {
            for (int i9 = size - i8; i9 < size; i9++) {
                arrayList.add(list.get(i9));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i8);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* renamed from: n1 */
    public static byte[] m2328n1(Collection collection) {
        byte[] bArr = new byte[collection.size()];
        Iterator it = collection.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            bArr[i8] = ((Number) it.next()).byteValue();
            i8++;
        }
        return bArr;
    }

    /* renamed from: o1 */
    public static final void m2329o1(Iterable iterable, AbstractCollection abstractCollection) {
        AbstractC5444k.m9028h(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* renamed from: p1 */
    public static HashSet m2330p1(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        HashSet hashSet = new HashSet(AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(iterable, 12)));
        m2329o1(iterable, hashSet);
        return hashSet;
    }

    /* renamed from: q1 */
    public static int[] m2331q1(Collection collection) {
        AbstractC5444k.m9028h(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            iArr[i8] = ((Number) it.next()).intValue();
            i8++;
        }
        return iArr;
    }

    /* renamed from: r1 */
    public static List m2332r1(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return AbstractC1148q.m2349l0(m2335u1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C1157z.f3959m;
        }
        if (size != 1) {
            return m2334t1(collection);
        }
        return AbstractC4759u.m7871M(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* renamed from: s1 */
    public static long[] m2333s1(Collection collection) {
        AbstractC5444k.m9028h(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator it = collection.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            jArr[i8] = ((Number) it.next()).longValue();
            i8++;
        }
        return jArr;
    }

    /* renamed from: t1 */
    public static ArrayList m2334t1(Collection collection) {
        AbstractC5444k.m9028h(collection, "<this>");
        return new ArrayList(collection);
    }

    /* renamed from: u1 */
    public static final List m2335u1(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m2334t1((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        m2329o1(iterable, arrayList);
        return arrayList;
    }

    /* renamed from: v1 */
    public static Set m2336v1(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m2329o1(iterable, linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: w1 */
    public static Set m2337w1(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        boolean z8 = iterable instanceof Collection;
        C1120B c1120b = C1120B.f3914m;
        if (z8) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return AbstractC12295c.m19518M(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1125G.m2224c0(collection.size()));
                m2329o1(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            m2329o1(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : AbstractC12295c.m19518M(linkedHashSet2.iterator().next());
            }
        }
        return c1120b;
    }

    /* renamed from: x1 */
    public static C1123E m2338x1(Iterable iterable) {
        AbstractC5444k.m9028h(iterable, "<this>");
        return new C1123E(new C0374l(1, iterable));
    }

    /* renamed from: y1 */
    public static ArrayList m2339y1(Iterable iterable, Iterable iterable2) {
        AbstractC5444k.m9028h(iterable, "<this>");
        AbstractC5444k.m9028h(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC1149r.m2354q0(iterable, 10), AbstractC1149r.m2354q0(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new C0911j(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* renamed from: z1 */
    public static List m2340z1(Iterable iterable) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            arrayList.add(new C0911j(next, next2));
            next = next2;
        }
        return arrayList;
    }
}

package p301i6;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;
import p129P.AbstractC3487a;
import p159S4.AbstractC4069E1;
import p188W.AbstractC5147m;
import p241b7.AbstractC6437i;
import p292h6.C7620f;
import p292h6.InterfaceC7618d;
import p292h6.InterfaceC7619e;
import p349o.AbstractC10303E;

/* renamed from: i6.u */
/* loaded from: classes3.dex */
public abstract class AbstractC8367u {

    /* renamed from: m */
    public final /* synthetic */ int f36012m = 2;

    /* renamed from: A */
    public static int m13969A(Object obj) {
        return m13997z(obj == null ? 0 : obj.hashCode());
    }

    /* renamed from: B */
    public static int m13970B(int i8, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i8] & 255 : obj instanceof short[] ? ((short[]) obj)[i8] & 65535 : ((int[]) obj)[i8];
    }

    /* renamed from: C */
    public static void m13971C(int i8, Object obj, int i9) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i8] = (byte) i9;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i8] = (short) i9;
        } else {
            ((int[]) obj)[i8] = i9;
        }
    }

    /* renamed from: D */
    public static Object[] m13972D(List list) {
        List list2;
        List list3 = list;
        if (list3 instanceof Collection) {
            list2 = list3;
        } else {
            Iterator it = list3.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            list2 = arrayList;
        }
        return list2.toArray();
    }

    /* renamed from: E */
    public static String m13973E(AbstractC8321U abstractC8321U) {
        int size = abstractC8321U.size();
        m13979g(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z8 = true;
        for (Map.Entry entry : abstractC8321U.entrySet()) {
            if (!z8) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z8 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: F */
    public static AbstractList m13974F(InterfaceC7618d interfaceC7618d, List list) {
        return AbstractC5147m.m8426E(list) ? new C8336e0(interfaceC7618d, list) : new C8338f0(interfaceC7618d, list);
    }

    /* renamed from: a */
    public static int m13975a(int i8) {
        if (i8 < 3) {
            m13979g(i8, "expectedSize");
            return i8 + 1;
        }
        if (i8 < 1073741824) {
            return (int) Math.ceil(i8 / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: d */
    public static void m13976d(int i8, Object obj) {
        if (obj == null) {
            throw new NullPointerException(AbstractC10303E.m16467u(i8, "at index "));
        }
    }

    /* renamed from: e */
    public static void m13977e(Object... objArr) {
        int length = objArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            m13976d(i8, objArr[i8]);
        }
    }

    /* renamed from: f */
    public static void m13978f(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    /* renamed from: g */
    public static void m13979g(int i8, String str) {
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC4069E1.m7231q(str, i8, " cannot be negative but was: "));
        }
    }

    /* renamed from: h */
    public static Object[] m13980h(int i8, int i9, Object[] objArr, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i8, i9, objArr2.getClass());
    }

    /* renamed from: i */
    public static Object m13981i(int i8) {
        if (i8 < 2 || i8 > 1073741824 || Integer.highestOneBit(i8) != i8) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "must be power of 2 between 2^1 and 2^30: "));
        }
        return i8 <= 256 ? new byte[i8] : i8 <= 65536 ? new short[i8] : new int[i8];
    }

    /* renamed from: k */
    public static boolean m13982k(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* renamed from: l */
    public static boolean m13983l(List list, Object obj) {
        list.getClass();
        if (obj == list) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if ((list instanceof RandomAccess) && (list2 instanceof RandomAccess)) {
            for (int i8 = 0; i8 < size; i8++) {
                if (!AbstractC6437i.m11012B(list.get(i8), list2.get(i8))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = list.iterator();
        Iterator it2 = list2.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !AbstractC6437i.m11012B(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* renamed from: m */
    public static boolean m13984m(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() == set2.size()) {
                return set.containsAll(set2);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: n */
    public static C8372w0 m13985n(Set set, InterfaceC7619e interfaceC7619e) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof C8372w0)) {
                set.getClass();
                return new C8372w0(set, interfaceC7619e);
            }
            C8372w0 c8372w0 = (C8372w0) set;
            InterfaceC7619e interfaceC7619e2 = c8372w0.f36025n;
            interfaceC7619e2.getClass();
            return new C8372w0(c8372w0.f36024m, new C7620f(Arrays.asList(interfaceC7619e2, interfaceC7619e)));
        }
        Set set2 = (SortedSet) set;
        if (!(set2 instanceof C8372w0)) {
            set2.getClass();
            return new C8374x0(set2, interfaceC7619e);
        }
        C8372w0 c8372w02 = (C8372w0) set2;
        InterfaceC7619e interfaceC7619e3 = c8372w02.f36025n;
        interfaceC7619e3.getClass();
        return new C8374x0((SortedSet) c8372w02.f36024m, new C7620f(Arrays.asList(interfaceC7619e3, interfaceC7619e)));
    }

    /* renamed from: o */
    public static Object m13986o(AbstractCollection abstractCollection, Object obj) {
        Iterator it = abstractCollection.iterator();
        return it.hasNext() ? it.next() : obj;
    }

    /* renamed from: p */
    public static Object m13987p(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* renamed from: q */
    public static int m13988q(Set set) {
        Iterator it = set.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i8 = ~(~(i8 + (next != null ? next.hashCode() : 0)));
        }
        return i8;
    }

    /* renamed from: r */
    public static int m13989r(AbstractC8318Q abstractC8318Q, Object obj) {
        int size = abstractC8318Q.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (obj.equals(abstractC8318Q.get(i8))) {
                return i8;
            }
        }
        return -1;
    }

    /* renamed from: s */
    public static C8370v0 m13990s(AbstractC8323W abstractC8323W, AbstractC8323W abstractC8323W2) {
        AbstractC3487a.m6352s(abstractC8323W, "set1");
        AbstractC3487a.m6352s(abstractC8323W2, "set2");
        return new C8370v0(abstractC8323W, abstractC8323W2);
    }

    /* renamed from: t */
    public static int m13991t(AbstractC8318Q abstractC8318Q, Object obj) {
        for (int size = abstractC8318Q.size() - 1; size >= 0; size--) {
            if (obj.equals(abstractC8318Q.get(size))) {
                return size;
            }
        }
        return -1;
    }

    /* renamed from: u */
    public static int m13992u(int i8, int i9, int i10) {
        return (i8 & (~i10)) | (i9 & i10);
    }

    /* renamed from: v */
    public static Object[] m13993v(int i8, Object[] objArr) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, 0);
        }
        return Arrays.copyOf(objArr, i8);
    }

    /* renamed from: w */
    public static ArrayList m13994w(Object... objArr) {
        int length = objArr.length;
        m13979g(length, "arraySize");
        ArrayList arrayList = new ArrayList(AbstractC6437i.m11021K(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        r9 = r6 & r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r5 != (-1)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        m13971C(r1, r12, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        r13[r5] = m13992u(r13[r5], r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        return r2;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m13995x(Object obj, Object obj2, int i8, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int m13969A = m13969A(obj);
        int i9 = m13969A & i8;
        int m13970B = m13970B(i9, obj3);
        if (m13970B != 0) {
            int i10 = ~i8;
            int i11 = m13969A & i10;
            int i12 = -1;
            while (true) {
                int i13 = m13970B - 1;
                int i14 = iArr[i13];
                if ((i14 & i10) != i11 || !AbstractC6437i.m11012B(obj, objArr[i13]) || (objArr2 != null && !AbstractC6437i.m11012B(obj2, objArr2[i13]))) {
                    int i15 = i14 & i8;
                    if (i15 == 0) {
                        break;
                    }
                    i12 = i13;
                    m13970B = i15;
                }
            }
        }
        return -1;
    }

    /* renamed from: y */
    public static void m13996y(List list, InterfaceC7619e interfaceC7619e, int i8, int i9) {
        for (int size = list.size() - 1; size > i9; size--) {
            if (interfaceC7619e.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i10 = i9 - 1; i10 >= i8; i10--) {
            list.remove(i10);
        }
    }

    /* renamed from: z */
    public static int m13997z(int i8) {
        return (int) (Integer.rotateLeft((int) (i8 * (-862048943)), 15) * 461845907);
    }

    /* renamed from: j */
    public abstract Object mo9762j();

    public String toString() {
        switch (this.f36012m) {
            case 2:
                return mo9762j().toString();
            default:
                return super.toString();
        }
    }
}

package p301i6;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.function.UnaryOperator;
import p129P.AbstractC3487a;
import p304j$.util.List;

/* renamed from: i6.Q */
/* loaded from: classes.dex */
public abstract class AbstractC8318Q extends AbstractC8313L implements List, RandomAccess, p304j$.util.List {

    /* renamed from: n */
    public static final C8316O f35904n = new C8316O(C8354n0.f35980q, 0);

    /* renamed from: n */
    public static C8354n0 m13920n(int i8, Object[] objArr) {
        return i8 == 0 ? C8354n0.f35980q : new C8354n0(i8, objArr);
    }

    /* renamed from: o */
    public static AbstractC8318Q m13921o(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return m13922p((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return C8354n0.f35980q;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return m13924t(next);
        }
        C8315N c8315n = new C8315N();
        c8315n.m13907d(next);
        c8315n.m13917h(it);
        return c8315n.m13918i();
    }

    /* renamed from: p */
    public static AbstractC8318Q m13922p(Collection collection) {
        if (!(collection instanceof AbstractC8313L)) {
            Object[] array = collection.toArray();
            AbstractC8367u.m13977e(array);
            return m13920n(array.length, array);
        }
        AbstractC8318Q mo13910a = ((AbstractC8313L) collection).mo13910a();
        if (!mo13910a.mo13915l()) {
            return mo13910a;
        }
        Object[] array2 = mo13910a.toArray(AbstractC8313L.f35897m);
        return m13920n(array2.length, array2);
    }

    /* renamed from: q */
    public static C8354n0 m13923q(Object[] objArr) {
        if (objArr.length == 0) {
            return C8354n0.f35980q;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        AbstractC8367u.m13977e(objArr2);
        return m13920n(objArr2.length, objArr2);
    }

    /* renamed from: t */
    public static C8354n0 m13924t(Object obj) {
        Object[] objArr = {obj};
        AbstractC8367u.m13977e(objArr);
        return m13920n(1, objArr);
    }

    /* renamed from: u */
    public static C8354n0 m13925u(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        AbstractC8367u.m13977e(objArr);
        return m13920n(2, objArr);
    }

    /* renamed from: v */
    public static C8354n0 m13926v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5};
        AbstractC8367u.m13977e(objArr);
        return m13920n(5, objArr);
    }

    /* renamed from: w */
    public static C8354n0 m13927w(Comparator comparator, List list) {
        comparator.getClass();
        Object[] m13972D = AbstractC8367u.m13972D(list);
        AbstractC8367u.m13977e(m13972D);
        Arrays.sort(m13972D, comparator);
        return m13920n(m13972D.length, m13972D);
    }

    @Override // java.util.List
    public final void add(int i8, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i8, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: b */
    public int mo13911b(int i8, Object[] objArr) {
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            objArr[i8 + i9] = get(i9);
        }
        return i8 + size;
    }

    @Override // p301i6.AbstractC8313L, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        return AbstractC8367u.m13983l(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i8 = 1;
        for (int i9 = 0; i9 < size; i9++) {
            i8 = ~(~(get(i9).hashCode() + (i8 * 31)));
        }
        return i8;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return AbstractC8367u.m13989r(this, obj);
    }

    @Override // p301i6.AbstractC8313L, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return AbstractC8367u.m13991t(this, obj);
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: m */
    public final AbstractC8303B0 iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, p304j$.util.List
    public final /* synthetic */ void replaceAll(UnaryOperator unaryOperator) {
        List.CC.$default$replaceAll(this, unaryOperator);
    }

    @Override // java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final C8316O listIterator(int i8) {
        AbstractC3487a.m6353t(i8, size());
        return isEmpty() ? f35904n : new C8316O(this, i8);
    }

    @Override // java.util.List
    public final Object set(int i8, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, p304j$.util.List
    public final /* synthetic */ void sort(Comparator comparator) {
        List.CC.$default$sort(this, comparator);
    }

    @Override // java.util.List
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public AbstractC8318Q subList(int i8, int i9) {
        AbstractC3487a.m6355v(i8, i9, size());
        int i10 = i9 - i8;
        return i10 == size() ? this : i10 == 0 ? C8354n0.f35980q : new C8317P(this, i8, i10);
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: a */
    public final AbstractC8318Q mo13910a() {
        return this;
    }
}

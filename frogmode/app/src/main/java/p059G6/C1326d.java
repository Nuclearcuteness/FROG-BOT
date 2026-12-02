package p059G6;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p008B.AbstractC0203L;
import p050F6.AbstractC1140i;
import p050F6.AbstractC1145n;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;

/* renamed from: G6.d */
/* loaded from: classes.dex */
public final class C1326d extends AbstractC1140i implements RandomAccess, Serializable {

    /* renamed from: p */
    public static final C1326d f4573p;

    /* renamed from: m */
    public Object[] f4574m;

    /* renamed from: n */
    public int f4575n;

    /* renamed from: o */
    public boolean f4576o;

    static {
        C1326d c1326d = new C1326d(0);
        c1326d.f4576o = true;
        f4573p = c1326d;
    }

    public C1326d(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f4574m = new Object[i8];
    }

    @Override // p050F6.AbstractC1140i
    /* renamed from: a */
    public final int mo2246a() {
        return this.f4575n;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m2797m();
        int i8 = this.f4575n;
        ((AbstractList) this).modCount++;
        m2798n(i8, 1);
        this.f4574m[i8] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        m2797m();
        int size = collection.size();
        m2795k(this.f4575n, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m2797m();
        m2800p(0, this.f4575n);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            if (AbstractC4759u.m7896q(this.f4574m, 0, this.f4575n, (List) obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i8) {
        int i9 = this.f4575n;
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        return this.f4574m[i8];
    }

    @Override // p050F6.AbstractC1140i
    /* renamed from: h */
    public final Object mo2247h(int i8) {
        m2797m();
        int i9 = this.f4575n;
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        return m2799o(i8);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f4574m;
        int i8 = this.f4575n;
        int i9 = 1;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            i9 = (i9 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i8 = 0; i8 < this.f4575n; i8++) {
            if (AbstractC5444k.m9023c(this.f4574m[i8], obj)) {
                return i8;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f4575n == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: k */
    public final void m2795k(int i8, Collection collection, int i9) {
        ((AbstractList) this).modCount++;
        m2798n(i8, i9);
        Iterator it = collection.iterator();
        for (int i10 = 0; i10 < i9; i10++) {
            this.f4574m[i8 + i10] = it.next();
        }
    }

    /* renamed from: l */
    public final void m2796l(int i8, Object obj) {
        ((AbstractList) this).modCount++;
        m2798n(i8, 1);
        this.f4574m[i8] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i8 = this.f4575n - 1; i8 >= 0; i8--) {
            if (AbstractC5444k.m9023c(this.f4574m[i8], obj)) {
                return i8;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    /* renamed from: m */
    public final void m2797m() {
        if (this.f4576o) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: n */
    public final void m2798n(int i8, int i9) {
        int i10 = this.f4575n + i9;
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f4574m;
        if (i10 > objArr.length) {
            int length = objArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 < 0) {
                i11 = i10;
            }
            if (i11 - 2147483639 > 0) {
                i11 = i10 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] copyOf = Arrays.copyOf(objArr, i11);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f4574m = copyOf;
        }
        Object[] objArr2 = this.f4574m;
        AbstractC1145n.m2266Z(i8 + i9, i8, this.f4575n, objArr2, objArr2);
        this.f4575n += i9;
    }

    /* renamed from: o */
    public final Object m2799o(int i8) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f4574m;
        Object obj = objArr[i8];
        AbstractC1145n.m2266Z(i8, i8 + 1, this.f4575n, objArr, objArr);
        Object[] objArr2 = this.f4574m;
        int i9 = this.f4575n - 1;
        AbstractC5444k.m9028h(objArr2, "<this>");
        objArr2[i9] = null;
        this.f4575n--;
        return obj;
    }

    /* renamed from: p */
    public final void m2800p(int i8, int i9) {
        if (i9 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f4574m;
        AbstractC1145n.m2266Z(i8, i8 + i9, this.f4575n, objArr, objArr);
        Object[] objArr2 = this.f4574m;
        int i10 = this.f4575n;
        AbstractC4759u.m7876T(objArr2, i10 - i9, i10);
        this.f4575n -= i9;
    }

    /* renamed from: q */
    public final int m2801q(int i8, int i9, Collection collection, boolean z8) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int i12 = i8 + i10;
            if (collection.contains(this.f4574m[i12]) == z8) {
                Object[] objArr = this.f4574m;
                i10++;
                objArr[i11 + i8] = objArr[i12];
                i11++;
            } else {
                i10++;
            }
        }
        int i13 = i9 - i11;
        Object[] objArr2 = this.f4574m;
        AbstractC1145n.m2266Z(i8 + i11, i9 + i8, this.f4575n, objArr2, objArr2);
        Object[] objArr3 = this.f4574m;
        int i14 = this.f4575n;
        AbstractC4759u.m7876T(objArr3, i14 - i13, i14);
        if (i13 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f4575n -= i13;
        return i13;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m2797m();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            mo2247h(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        m2797m();
        return m2801q(0, this.f4575n, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        m2797m();
        return m2801q(0, this.f4575n, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i8, Object obj) {
        m2797m();
        int i9 = this.f4575n;
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        Object[] objArr = this.f4574m;
        Object obj2 = objArr[i8];
        objArr[i8] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i8, int i9) {
        AbstractC5779a.m9594l(i8, i9, this.f4575n);
        return new C1324b(this.f4574m, i8, i9 - i8, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "array");
        int length = objArr.length;
        int i8 = this.f4575n;
        if (length < i8) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f4574m, 0, i8, objArr.getClass());
            AbstractC5444k.m9027g(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        AbstractC1145n.m2266Z(0, 0, i8, this.f4574m, objArr);
        int i9 = this.f4575n;
        if (i9 < objArr.length) {
            objArr[i9] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC4759u.m7897r(this.f4574m, 0, this.f4575n, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i8) {
        int i9 = this.f4575n;
        if (i8 < 0 || i8 > i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        return new C1325c(this, i8);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i8, Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        m2797m();
        int i9 = this.f4575n;
        if (i8 >= 0 && i8 <= i9) {
            int size = collection.size();
            m2795k(i8, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i8, Object obj) {
        m2797m();
        int i9 = this.f4575n;
        if (i8 >= 0 && i8 <= i9) {
            ((AbstractList) this).modCount++;
            m2798n(i8, 1);
            this.f4574m[i8] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return AbstractC1145n.m2272f0(this.f4574m, 0, this.f4575n);
    }
}

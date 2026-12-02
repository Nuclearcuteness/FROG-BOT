package p059G6;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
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

/* renamed from: G6.b */
/* loaded from: classes3.dex */
public final class C1324b extends AbstractC1140i implements RandomAccess, Serializable {

    /* renamed from: m */
    public Object[] f4563m;

    /* renamed from: n */
    public final int f4564n;

    /* renamed from: o */
    public int f4565o;

    /* renamed from: p */
    public final C1324b f4566p;

    /* renamed from: q */
    public final C1326d f4567q;

    public C1324b(Object[] objArr, int i8, int i9, C1324b c1324b, C1326d c1326d) {
        int i10;
        AbstractC5444k.m9028h(objArr, "backing");
        AbstractC5444k.m9028h(c1326d, "root");
        this.f4563m = objArr;
        this.f4564n = i8;
        this.f4565o = i9;
        this.f4566p = c1324b;
        this.f4567q = c1326d;
        i10 = ((AbstractList) c1326d).modCount;
        ((AbstractList) this).modCount = i10;
    }

    @Override // p050F6.AbstractC1140i
    /* renamed from: a */
    public final int mo2246a() {
        m2787m();
        return this.f4565o;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m2788n();
        m2787m();
        m2786l(this.f4564n + this.f4565o, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        m2788n();
        m2787m();
        int size = collection.size();
        m2785k(this.f4564n + this.f4565o, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m2788n();
        m2787m();
        m2790p(this.f4564n, this.f4565o);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        m2787m();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return AbstractC4759u.m7896q(this.f4563m, this.f4564n, this.f4565o, (List) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i8) {
        m2787m();
        int i9 = this.f4565o;
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        return this.f4563m[this.f4564n + i8];
    }

    @Override // p050F6.AbstractC1140i
    /* renamed from: h */
    public final Object mo2247h(int i8) {
        m2788n();
        m2787m();
        int i9 = this.f4565o;
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        return m2789o(this.f4564n + i8);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        m2787m();
        Object[] objArr = this.f4563m;
        int i8 = this.f4565o;
        int i9 = 1;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[this.f4564n + i10];
            i9 = (i9 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        m2787m();
        for (int i8 = 0; i8 < this.f4565o; i8++) {
            if (AbstractC5444k.m9023c(this.f4563m[this.f4564n + i8], obj)) {
                return i8;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        m2787m();
        return this.f4565o == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: k */
    public final void m2785k(int i8, Collection collection, int i9) {
        ((AbstractList) this).modCount++;
        C1326d c1326d = this.f4567q;
        C1324b c1324b = this.f4566p;
        if (c1324b != null) {
            c1324b.m2785k(i8, collection, i9);
        } else {
            C1326d c1326d2 = C1326d.f4573p;
            c1326d.m2795k(i8, collection, i9);
        }
        this.f4563m = c1326d.f4574m;
        this.f4565o += i9;
    }

    /* renamed from: l */
    public final void m2786l(int i8, Object obj) {
        ((AbstractList) this).modCount++;
        C1326d c1326d = this.f4567q;
        C1324b c1324b = this.f4566p;
        if (c1324b != null) {
            c1324b.m2786l(i8, obj);
        } else {
            C1326d c1326d2 = C1326d.f4573p;
            c1326d.m2796l(i8, obj);
        }
        this.f4563m = c1326d.f4574m;
        this.f4565o++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        m2787m();
        for (int i8 = this.f4565o - 1; i8 >= 0; i8--) {
            if (AbstractC5444k.m9023c(this.f4563m[this.f4564n + i8], obj)) {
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
    public final void m2787m() {
        int i8;
        i8 = ((AbstractList) this.f4567q).modCount;
        if (i8 != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: n */
    public final void m2788n() {
        if (this.f4567q.f4576o) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: o */
    public final Object m2789o(int i8) {
        Object m2799o;
        ((AbstractList) this).modCount++;
        C1324b c1324b = this.f4566p;
        if (c1324b != null) {
            m2799o = c1324b.m2789o(i8);
        } else {
            C1326d c1326d = C1326d.f4573p;
            m2799o = this.f4567q.m2799o(i8);
        }
        this.f4565o--;
        return m2799o;
    }

    /* renamed from: p */
    public final void m2790p(int i8, int i9) {
        if (i9 > 0) {
            ((AbstractList) this).modCount++;
        }
        C1324b c1324b = this.f4566p;
        if (c1324b != null) {
            c1324b.m2790p(i8, i9);
        } else {
            C1326d c1326d = C1326d.f4573p;
            this.f4567q.m2800p(i8, i9);
        }
        this.f4565o -= i9;
    }

    /* renamed from: q */
    public final int m2791q(int i8, int i9, Collection collection, boolean z8) {
        int m2801q;
        C1324b c1324b = this.f4566p;
        if (c1324b != null) {
            m2801q = c1324b.m2791q(i8, i9, collection, z8);
        } else {
            C1326d c1326d = C1326d.f4573p;
            m2801q = this.f4567q.m2801q(i8, i9, collection, z8);
        }
        if (m2801q > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f4565o -= m2801q;
        return m2801q;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m2788n();
        m2787m();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            mo2247h(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        m2788n();
        m2787m();
        return m2791q(this.f4564n, this.f4565o, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        m2788n();
        m2787m();
        return m2791q(this.f4564n, this.f4565o, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i8, Object obj) {
        m2788n();
        m2787m();
        int i9 = this.f4565o;
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        Object[] objArr = this.f4563m;
        int i10 = this.f4564n;
        Object obj2 = objArr[i10 + i8];
        objArr[i10 + i8] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i8, int i9) {
        AbstractC5779a.m9594l(i8, i9, this.f4565o);
        return new C1324b(this.f4563m, this.f4564n + i8, i9 - i8, this, this.f4567q);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "array");
        m2787m();
        int length = objArr.length;
        int i8 = this.f4565o;
        int i9 = this.f4564n;
        if (length < i8) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f4563m, i9, i8 + i9, objArr.getClass());
            AbstractC5444k.m9027g(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        AbstractC1145n.m2266Z(0, i9, i8 + i9, this.f4563m, objArr);
        int i10 = this.f4565o;
        if (i10 < objArr.length) {
            objArr[i10] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m2787m();
        return AbstractC4759u.m7897r(this.f4563m, this.f4564n, this.f4565o, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i8) {
        m2787m();
        int i9 = this.f4565o;
        if (i8 < 0 || i8 > i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        return new C1323a(this, i8);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i8, Object obj) {
        m2788n();
        m2787m();
        int i9 = this.f4565o;
        if (i8 >= 0 && i8 <= i9) {
            m2786l(this.f4564n + i8, obj);
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i8, Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        m2788n();
        m2787m();
        int i9 = this.f4565o;
        if (i8 >= 0 && i8 <= i9) {
            int size = collection.size();
            m2785k(this.f4564n + i8, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        m2787m();
        Object[] objArr = this.f4563m;
        int i8 = this.f4565o;
        int i9 = this.f4564n;
        return AbstractC1145n.m2272f0(objArr, i9, i8 + i9);
    }
}

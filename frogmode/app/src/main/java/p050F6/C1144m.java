package p050F6;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p349o.AbstractC10303E;

/* renamed from: F6.m */
/* loaded from: classes.dex */
public final class C1144m extends AbstractC1140i {

    /* renamed from: p */
    public static final Object[] f3948p = new Object[0];

    /* renamed from: m */
    public int f3949m;

    /* renamed from: n */
    public Object[] f3950n;

    /* renamed from: o */
    public int f3951o;

    public C1144m() {
        this.f3950n = f3948p;
    }

    @Override // p050F6.AbstractC1140i
    /* renamed from: a */
    public final int mo2246a() {
        return this.f3951o;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i8, Object obj) {
        int i9 = this.f3951o;
        if (i8 < 0 || i8 > i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        if (i8 == i9) {
            addLast(obj);
            return;
        }
        if (i8 == 0) {
            addFirst(obj);
            return;
        }
        m2257s();
        m2250k(this.f3951o + 1);
        int m2256q = m2256q(this.f3949m + i8);
        int i10 = this.f3951o;
        if (i8 < ((i10 + 1) >> 1)) {
            int m2278l0 = m2256q == 0 ? AbstractC1145n.m2278l0(this.f3950n) : m2256q - 1;
            int i11 = this.f3949m;
            int m2278l02 = i11 == 0 ? AbstractC1145n.m2278l0(this.f3950n) : i11 - 1;
            int i12 = this.f3949m;
            if (m2278l0 >= i12) {
                Object[] objArr = this.f3950n;
                objArr[m2278l02] = objArr[i12];
                AbstractC1145n.m2266Z(i12, i12 + 1, m2278l0 + 1, objArr, objArr);
            } else {
                Object[] objArr2 = this.f3950n;
                AbstractC1145n.m2266Z(i12 - 1, i12, objArr2.length, objArr2, objArr2);
                Object[] objArr3 = this.f3950n;
                objArr3[objArr3.length - 1] = objArr3[0];
                AbstractC1145n.m2266Z(0, 1, m2278l0 + 1, objArr3, objArr3);
            }
            this.f3950n[m2278l0] = obj;
            this.f3949m = m2278l02;
        } else {
            int m2256q2 = m2256q(i10 + this.f3949m);
            if (m2256q < m2256q2) {
                Object[] objArr4 = this.f3950n;
                AbstractC1145n.m2266Z(m2256q + 1, m2256q, m2256q2, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f3950n;
                AbstractC1145n.m2266Z(1, 0, m2256q2, objArr5, objArr5);
                Object[] objArr6 = this.f3950n;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC1145n.m2266Z(m2256q + 1, m2256q, objArr6.length - 1, objArr6, objArr6);
            }
            this.f3950n[m2256q] = obj;
        }
        this.f3951o++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i8, Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        int i9 = this.f3951o;
        if (i8 < 0 || i8 > i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i8 == this.f3951o) {
            return addAll(collection);
        }
        m2257s();
        m2250k(collection.size() + this.f3951o);
        int m2256q = m2256q(this.f3951o + this.f3949m);
        int m2256q2 = m2256q(this.f3949m + i8);
        int size = collection.size();
        if (i8 >= ((this.f3951o + 1) >> 1)) {
            int i10 = m2256q2 + size;
            if (m2256q2 < m2256q) {
                int i11 = size + m2256q;
                Object[] objArr = this.f3950n;
                if (i11 <= objArr.length) {
                    AbstractC1145n.m2266Z(i10, m2256q2, m2256q, objArr, objArr);
                } else if (i10 >= objArr.length) {
                    AbstractC1145n.m2266Z(i10 - objArr.length, m2256q2, m2256q, objArr, objArr);
                } else {
                    int length = m2256q - (i11 - objArr.length);
                    AbstractC1145n.m2266Z(0, length, m2256q, objArr, objArr);
                    Object[] objArr2 = this.f3950n;
                    AbstractC1145n.m2266Z(i10, m2256q2, length, objArr2, objArr2);
                }
            } else {
                Object[] objArr3 = this.f3950n;
                AbstractC1145n.m2266Z(size, 0, m2256q, objArr3, objArr3);
                Object[] objArr4 = this.f3950n;
                if (i10 >= objArr4.length) {
                    AbstractC1145n.m2266Z(i10 - objArr4.length, m2256q2, objArr4.length, objArr4, objArr4);
                } else {
                    AbstractC1145n.m2266Z(0, objArr4.length - size, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f3950n;
                    AbstractC1145n.m2266Z(i10, m2256q2, objArr5.length - size, objArr5, objArr5);
                }
            }
            m2249j(m2256q2, collection);
            return true;
        }
        int i12 = this.f3949m;
        int i13 = i12 - size;
        if (m2256q2 < i12) {
            Object[] objArr6 = this.f3950n;
            AbstractC1145n.m2266Z(i13, i12, objArr6.length, objArr6, objArr6);
            if (size >= m2256q2) {
                Object[] objArr7 = this.f3950n;
                AbstractC1145n.m2266Z(objArr7.length - size, 0, m2256q2, objArr7, objArr7);
            } else {
                Object[] objArr8 = this.f3950n;
                AbstractC1145n.m2266Z(objArr8.length - size, 0, size, objArr8, objArr8);
                Object[] objArr9 = this.f3950n;
                AbstractC1145n.m2266Z(0, size, m2256q2, objArr9, objArr9);
            }
        } else if (i13 >= 0) {
            Object[] objArr10 = this.f3950n;
            AbstractC1145n.m2266Z(i13, i12, m2256q2, objArr10, objArr10);
        } else {
            Object[] objArr11 = this.f3950n;
            i13 += objArr11.length;
            int i14 = m2256q2 - i12;
            int length2 = objArr11.length - i13;
            if (length2 >= i14) {
                AbstractC1145n.m2266Z(i13, i12, m2256q2, objArr11, objArr11);
            } else {
                AbstractC1145n.m2266Z(i13, i12, i12 + length2, objArr11, objArr11);
                Object[] objArr12 = this.f3950n;
                AbstractC1145n.m2266Z(0, this.f3949m + length2, m2256q2, objArr12, objArr12);
            }
        }
        this.f3949m = i13;
        m2249j(m2254o(m2256q2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        m2257s();
        m2250k(this.f3951o + 1);
        int i8 = this.f3949m;
        int m2278l0 = i8 == 0 ? AbstractC1145n.m2278l0(this.f3950n) : i8 - 1;
        this.f3949m = m2278l0;
        this.f3950n[m2278l0] = obj;
        this.f3951o++;
    }

    public final void addLast(Object obj) {
        m2257s();
        m2250k(mo2246a() + 1);
        this.f3950n[m2256q(mo2246a() + this.f3949m)] = obj;
        this.f3951o = mo2246a() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m2257s();
            m2255p(this.f3949m, m2256q(mo2246a() + this.f3949m));
        }
        this.f3949m = 0;
        this.f3951o = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f3950n[this.f3949m];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i8) {
        int mo2246a = mo2246a();
        if (i8 < 0 || i8 >= mo2246a) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, mo2246a, "index: ", ", size: "));
        }
        return this.f3950n[m2256q(this.f3949m + i8)];
    }

    @Override // p050F6.AbstractC1140i
    /* renamed from: h */
    public final Object mo2247h(int i8) {
        int i9 = this.f3951o;
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        if (i8 == AbstractC1148q.m2344g0(this)) {
            return removeLast();
        }
        if (i8 == 0) {
            return removeFirst();
        }
        m2257s();
        int m2256q = m2256q(this.f3949m + i8);
        Object[] objArr = this.f3950n;
        Object obj = objArr[m2256q];
        if (i8 < (this.f3951o >> 1)) {
            int i10 = this.f3949m;
            if (m2256q >= i10) {
                AbstractC1145n.m2266Z(i10 + 1, i10, m2256q, objArr, objArr);
            } else {
                AbstractC1145n.m2266Z(1, 0, m2256q, objArr, objArr);
                Object[] objArr2 = this.f3950n;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i11 = this.f3949m;
                AbstractC1145n.m2266Z(i11 + 1, i11, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f3950n;
            int i12 = this.f3949m;
            objArr3[i12] = null;
            this.f3949m = m2252m(i12);
        } else {
            int m2256q2 = m2256q(AbstractC1148q.m2344g0(this) + this.f3949m);
            if (m2256q <= m2256q2) {
                Object[] objArr4 = this.f3950n;
                AbstractC1145n.m2266Z(m2256q, m2256q + 1, m2256q2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f3950n;
                AbstractC1145n.m2266Z(m2256q, m2256q + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f3950n;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC1145n.m2266Z(0, 1, m2256q2 + 1, objArr6, objArr6);
            }
            this.f3950n[m2256q2] = null;
        }
        this.f3951o--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i8;
        int m2256q = m2256q(mo2246a() + this.f3949m);
        int i9 = this.f3949m;
        if (i9 < m2256q) {
            while (i9 < m2256q) {
                if (AbstractC5444k.m9023c(obj, this.f3950n[i9])) {
                    i8 = this.f3949m;
                } else {
                    i9++;
                }
            }
            return -1;
        }
        if (i9 < m2256q) {
            return -1;
        }
        int length = this.f3950n.length;
        while (true) {
            if (i9 >= length) {
                for (int i10 = 0; i10 < m2256q; i10++) {
                    if (AbstractC5444k.m9023c(obj, this.f3950n[i10])) {
                        i9 = i10 + this.f3950n.length;
                        i8 = this.f3949m;
                    }
                }
                return -1;
            }
            if (AbstractC5444k.m9023c(obj, this.f3950n[i9])) {
                i8 = this.f3949m;
                break;
            }
            i9++;
        }
        return i9 - i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo2246a() == 0;
    }

    /* renamed from: j */
    public final void m2249j(int i8, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f3950n.length;
        while (i8 < length && it.hasNext()) {
            this.f3950n[i8] = it.next();
            i8++;
        }
        int i9 = this.f3949m;
        for (int i10 = 0; i10 < i9 && it.hasNext(); i10++) {
            this.f3950n[i10] = it.next();
        }
        this.f3951o = collection.size() + this.f3951o;
    }

    /* renamed from: k */
    public final void m2250k(int i8) {
        if (i8 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f3950n;
        if (i8 <= objArr.length) {
            return;
        }
        if (objArr == f3948p) {
            if (i8 < 10) {
                i8 = 10;
            }
            this.f3950n = new Object[i8];
            return;
        }
        int length = objArr.length;
        int i9 = length + (length >> 1);
        if (i9 - i8 < 0) {
            i9 = i8;
        }
        if (i9 - 2147483639 > 0) {
            i9 = i8 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i9];
        AbstractC1145n.m2266Z(0, this.f3949m, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f3950n;
        int length2 = objArr3.length;
        int i10 = this.f3949m;
        AbstractC1145n.m2266Z(length2 - i10, 0, i10, objArr3, objArr2);
        this.f3949m = 0;
        this.f3950n = objArr2;
    }

    /* renamed from: l */
    public final Object m2251l() {
        if (isEmpty()) {
            return null;
        }
        return this.f3950n[this.f3949m];
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f3950n[m2256q(AbstractC1148q.m2344g0(this) + this.f3949m)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int m2278l0;
        int i8;
        int m2256q = m2256q(mo2246a() + this.f3949m);
        int i9 = this.f3949m;
        if (i9 < m2256q) {
            m2278l0 = m2256q - 1;
            if (i9 <= m2278l0) {
                while (!AbstractC5444k.m9023c(obj, this.f3950n[m2278l0])) {
                    if (m2278l0 != i9) {
                        m2278l0--;
                    }
                }
                i8 = this.f3949m;
                return m2278l0 - i8;
            }
            return -1;
        }
        if (i9 > m2256q) {
            int i10 = m2256q - 1;
            while (true) {
                if (-1 >= i10) {
                    m2278l0 = AbstractC1145n.m2278l0(this.f3950n);
                    int i11 = this.f3949m;
                    if (i11 <= m2278l0) {
                        while (!AbstractC5444k.m9023c(obj, this.f3950n[m2278l0])) {
                            if (m2278l0 != i11) {
                                m2278l0--;
                            }
                        }
                        i8 = this.f3949m;
                    }
                } else {
                    if (AbstractC5444k.m9023c(obj, this.f3950n[i10])) {
                        m2278l0 = i10 + this.f3950n.length;
                        i8 = this.f3949m;
                        break;
                    }
                    i10--;
                }
            }
        }
        return -1;
    }

    /* renamed from: m */
    public final int m2252m(int i8) {
        if (i8 == AbstractC1145n.m2278l0(this.f3950n)) {
            return 0;
        }
        return i8 + 1;
    }

    /* renamed from: n */
    public final Object m2253n() {
        if (isEmpty()) {
            return null;
        }
        return this.f3950n[m2256q(AbstractC1148q.m2344g0(this) + this.f3949m)];
    }

    /* renamed from: o */
    public final int m2254o(int i8) {
        return i8 < 0 ? i8 + this.f3950n.length : i8;
    }

    /* renamed from: p */
    public final void m2255p(int i8, int i9) {
        if (i8 < i9) {
            AbstractC1145n.m2273g0(this.f3950n, null, i8, i9);
            return;
        }
        Object[] objArr = this.f3950n;
        Arrays.fill(objArr, i8, objArr.length, (Object) null);
        AbstractC1145n.m2273g0(this.f3950n, null, 0, i9);
    }

    /* renamed from: q */
    public final int m2256q(int i8) {
        Object[] objArr = this.f3950n;
        return i8 >= objArr.length ? i8 - objArr.length : i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        mo2247h(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int m2256q;
        AbstractC5444k.m9028h(collection, "elements");
        boolean z8 = false;
        z8 = false;
        z8 = false;
        if (!isEmpty() && this.f3950n.length != 0) {
            int m2256q2 = m2256q(this.f3951o + this.f3949m);
            int i8 = this.f3949m;
            if (i8 < m2256q2) {
                m2256q = i8;
                while (i8 < m2256q2) {
                    Object obj = this.f3950n[i8];
                    if (collection.contains(obj)) {
                        z8 = true;
                    } else {
                        this.f3950n[m2256q] = obj;
                        m2256q++;
                    }
                    i8++;
                }
                AbstractC1145n.m2273g0(this.f3950n, null, m2256q, m2256q2);
            } else {
                int length = this.f3950n.length;
                int i9 = i8;
                boolean z9 = false;
                while (i8 < length) {
                    Object[] objArr = this.f3950n;
                    Object obj2 = objArr[i8];
                    objArr[i8] = null;
                    if (collection.contains(obj2)) {
                        z9 = true;
                    } else {
                        this.f3950n[i9] = obj2;
                        i9++;
                    }
                    i8++;
                }
                m2256q = m2256q(i9);
                for (int i10 = 0; i10 < m2256q2; i10++) {
                    Object[] objArr2 = this.f3950n;
                    Object obj3 = objArr2[i10];
                    objArr2[i10] = null;
                    if (collection.contains(obj3)) {
                        z9 = true;
                    } else {
                        this.f3950n[m2256q] = obj3;
                        m2256q = m2252m(m2256q);
                    }
                }
                z8 = z9;
            }
            if (z8) {
                m2257s();
                this.f3951o = m2254o(m2256q - this.f3949m);
            }
        }
        return z8;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m2257s();
        Object[] objArr = this.f3950n;
        int i8 = this.f3949m;
        Object obj = objArr[i8];
        objArr[i8] = null;
        this.f3949m = m2252m(i8);
        this.f3951o = mo2246a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m2257s();
        int m2256q = m2256q(AbstractC1148q.m2344g0(this) + this.f3949m);
        Object[] objArr = this.f3950n;
        Object obj = objArr[m2256q];
        objArr[m2256q] = null;
        this.f3951o = mo2246a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i8, int i9) {
        AbstractC5779a.m9594l(i8, i9, this.f3951o);
        int i10 = i9 - i8;
        if (i10 == 0) {
            return;
        }
        if (i10 == this.f3951o) {
            clear();
            return;
        }
        if (i10 == 1) {
            mo2247h(i8);
            return;
        }
        m2257s();
        if (i8 < this.f3951o - i9) {
            int m2256q = m2256q((i8 - 1) + this.f3949m);
            int m2256q2 = m2256q((i9 - 1) + this.f3949m);
            while (i8 > 0) {
                int i11 = m2256q + 1;
                int min = Math.min(i8, Math.min(i11, m2256q2 + 1));
                Object[] objArr = this.f3950n;
                int i12 = m2256q2 - min;
                int i13 = m2256q - min;
                AbstractC1145n.m2266Z(i12 + 1, i13 + 1, i11, objArr, objArr);
                m2256q = m2254o(i13);
                m2256q2 = m2254o(i12);
                i8 -= min;
            }
            int m2256q3 = m2256q(this.f3949m + i10);
            m2255p(this.f3949m, m2256q3);
            this.f3949m = m2256q3;
        } else {
            int m2256q4 = m2256q(this.f3949m + i9);
            int m2256q5 = m2256q(this.f3949m + i8);
            int i14 = this.f3951o;
            while (true) {
                i14 -= i9;
                if (i14 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f3950n;
                i9 = Math.min(i14, Math.min(objArr2.length - m2256q4, objArr2.length - m2256q5));
                Object[] objArr3 = this.f3950n;
                int i15 = m2256q4 + i9;
                AbstractC1145n.m2266Z(m2256q5, m2256q4, i15, objArr3, objArr3);
                m2256q4 = m2256q(i15);
                m2256q5 = m2256q(m2256q5 + i9);
            }
            int m2256q6 = m2256q(this.f3951o + this.f3949m);
            m2255p(m2254o(m2256q6 - i10), m2256q6);
        }
        this.f3951o -= i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int m2256q;
        AbstractC5444k.m9028h(collection, "elements");
        boolean z8 = false;
        z8 = false;
        z8 = false;
        if (!isEmpty() && this.f3950n.length != 0) {
            int m2256q2 = m2256q(this.f3951o + this.f3949m);
            int i8 = this.f3949m;
            if (i8 < m2256q2) {
                m2256q = i8;
                while (i8 < m2256q2) {
                    Object obj = this.f3950n[i8];
                    if (collection.contains(obj)) {
                        this.f3950n[m2256q] = obj;
                        m2256q++;
                    } else {
                        z8 = true;
                    }
                    i8++;
                }
                AbstractC1145n.m2273g0(this.f3950n, null, m2256q, m2256q2);
            } else {
                int length = this.f3950n.length;
                int i9 = i8;
                boolean z9 = false;
                while (i8 < length) {
                    Object[] objArr = this.f3950n;
                    Object obj2 = objArr[i8];
                    objArr[i8] = null;
                    if (collection.contains(obj2)) {
                        this.f3950n[i9] = obj2;
                        i9++;
                    } else {
                        z9 = true;
                    }
                    i8++;
                }
                m2256q = m2256q(i9);
                for (int i10 = 0; i10 < m2256q2; i10++) {
                    Object[] objArr2 = this.f3950n;
                    Object obj3 = objArr2[i10];
                    objArr2[i10] = null;
                    if (collection.contains(obj3)) {
                        this.f3950n[m2256q] = obj3;
                        m2256q = m2252m(m2256q);
                    } else {
                        z9 = true;
                    }
                }
                z8 = z9;
            }
            if (z8) {
                m2257s();
                this.f3951o = m2254o(m2256q - this.f3949m);
            }
        }
        return z8;
    }

    /* renamed from: s */
    public final void m2257s() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i8, Object obj) {
        int mo2246a = mo2246a();
        if (i8 < 0 || i8 >= mo2246a) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, mo2246a, "index: ", ", size: "));
        }
        int m2256q = m2256q(this.f3949m + i8);
        Object[] objArr = this.f3950n;
        Object obj2 = objArr[m2256q];
        objArr[m2256q] = obj;
        return obj2;
    }

    /* renamed from: t */
    public final Object m2258t() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo2246a()]);
    }

    public C1144m(int i8) {
        Object[] objArr;
        if (i8 == 0) {
            objArr = f3948p;
        } else if (i8 > 0) {
            objArr = new Object[i8];
        } else {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Illegal Capacity: "));
        }
        this.f3950n = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "array");
        int length = objArr.length;
        int i8 = this.f3951o;
        if (length < i8) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i8);
            AbstractC5444k.m9026f(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) newInstance;
        }
        int m2256q = m2256q(this.f3951o + this.f3949m);
        int i9 = this.f3949m;
        if (i9 < m2256q) {
            AbstractC1145n.m2269c0(i9, m2256q, 2, this.f3950n, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f3950n;
            AbstractC1145n.m2266Z(0, this.f3949m, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f3950n;
            AbstractC1145n.m2266Z(objArr3.length - this.f3949m, 0, m2256q, objArr3, objArr);
        }
        int i10 = this.f3951o;
        if (i10 < objArr.length) {
            objArr[i10] = null;
        }
        return objArr;
    }

    public C1144m(Collection collection) {
        Object[] array = collection.toArray(new Object[0]);
        this.f3950n = array;
        this.f3951o = array.length;
        if (array.length == 0) {
            this.f3950n = f3948p;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        m2257s();
        m2250k(collection.size() + mo2246a());
        m2249j(m2256q(mo2246a() + this.f3949m), collection);
        return true;
    }
}

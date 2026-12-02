package p206Y;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p129P.AbstractC3487a;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5670c;

/* renamed from: Y.a */
/* loaded from: classes.dex */
public final class C5704a implements List, InterfaceC5670c {

    /* renamed from: m */
    public final C5707d f22624m;

    public C5704a(C5707d c5707d) {
        this.f22624m = c5707d;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f22624m.m9502b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        C5707d c5707d = this.f22624m;
        return c5707d.m9505e(c5707d.f22632o, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f22624m.m9507g();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f22624m.m9508h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        C5707d c5707d = this.f22624m;
        c5707d.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!c5707d.m9508h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        AbstractC3487a.m6342l(i8, this);
        return this.f22624m.f22630m[i8];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f22624m.m9510j(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f22624m.m9511k();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C5706c(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        C5707d c5707d = this.f22624m;
        int i8 = c5707d.f22632o;
        if (i8 <= 0) {
            return -1;
        }
        int i9 = i8 - 1;
        Object[] objArr = c5707d.f22630m;
        while (!AbstractC5444k.m9023c(obj, objArr[i9])) {
            i9--;
            if (i9 < 0) {
                return -1;
            }
        }
        return i9;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C5706c(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f22624m.m9513m(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        C5707d c5707d = this.f22624m;
        c5707d.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i8 = c5707d.f22632o;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c5707d.m9513m(it.next());
        }
        return i8 != c5707d.f22632o;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C5707d c5707d = this.f22624m;
        int i8 = c5707d.f22632o;
        for (int i9 = i8 - 1; -1 < i9; i9--) {
            if (!collection.contains(c5707d.f22630m[i9])) {
                c5707d.m9514n(i9);
            }
        }
        return i8 != c5707d.f22632o;
    }

    @Override // java.util.List
    public final Object set(int i8, Object obj) {
        AbstractC3487a.m6342l(i8, this);
        Object[] objArr = this.f22624m.f22630m;
        Object obj2 = objArr[i8];
        objArr[i8] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f22624m.f22632o;
    }

    @Override // java.util.List
    public final List subList(int i8, int i9) {
        AbstractC3487a.m6344m(i8, i9, this);
        return new C5705b(i8, i9, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC5443j.m9019a(this);
    }

    @Override // java.util.List
    public final void add(int i8, Object obj) {
        this.f22624m.m9501a(i8, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i8) {
        return new C5706c(i8, this);
    }

    @Override // java.util.List
    public final Object remove(int i8) {
        AbstractC3487a.m6342l(i8, this);
        return this.f22624m.m9514n(i8);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC5443j.m9020b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i8, Collection collection) {
        return this.f22624m.m9505e(i8, collection);
    }
}

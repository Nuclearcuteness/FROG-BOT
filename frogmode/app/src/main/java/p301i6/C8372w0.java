package p301i6;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import p129P.AbstractC3487a;
import p292h6.InterfaceC7619e;

/* renamed from: i6.w0 */
/* loaded from: classes3.dex */
public class C8372w0 extends AbstractCollection implements Set {

    /* renamed from: m */
    public final Set f36024m;

    /* renamed from: n */
    public final InterfaceC7619e f36025n;

    public C8372w0(Set set, InterfaceC7619e interfaceC7619e) {
        this.f36024m = set;
        this.f36025n = interfaceC7619e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        if (this.f36025n.apply(obj)) {
            return this.f36024m.add(obj);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f36025n.apply(it.next())) {
                throw new IllegalArgumentException();
            }
        }
        return this.f36024m.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Set set = this.f36024m;
        boolean z8 = set instanceof RandomAccess;
        InterfaceC7619e interfaceC7619e = this.f36025n;
        if (!z8 || !(set instanceof List)) {
            Iterator it = set.iterator();
            interfaceC7619e.getClass();
            while (it.hasNext()) {
                if (interfaceC7619e.apply(it.next())) {
                    it.remove();
                }
            }
            return;
        }
        List list = (List) set;
        interfaceC7619e.getClass();
        int i8 = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            Object obj = list.get(i9);
            if (!interfaceC7619e.apply(obj)) {
                if (i9 > i8) {
                    try {
                        list.set(i8, obj);
                    } catch (IllegalArgumentException unused) {
                        AbstractC8367u.m13996y(list, interfaceC7619e, i8, i9);
                        return;
                    } catch (UnsupportedOperationException unused2) {
                        AbstractC8367u.m13996y(list, interfaceC7619e, i8, i9);
                        return;
                    }
                }
                i8++;
            }
        }
        list.subList(i8, list.size()).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean z8;
        Set set = this.f36024m;
        set.getClass();
        try {
            z8 = set.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            z8 = false;
        }
        if (z8) {
            return this.f36025n.apply(obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return AbstractC8367u.m13984m(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AbstractC8367u.m13988q(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        Iterator it = this.f36024m.iterator();
        InterfaceC7619e interfaceC7619e = this.f36025n;
        AbstractC3487a.m6352s(interfaceC7619e, "predicate");
        int i8 = 0;
        while (true) {
            if (!it.hasNext()) {
                i8 = -1;
                break;
            }
            if (interfaceC7619e.apply(it.next())) {
                break;
            }
            i8++;
        }
        return true ^ (i8 != -1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Iterator it = this.f36024m.iterator();
        it.getClass();
        InterfaceC7619e interfaceC7619e = this.f36025n;
        interfaceC7619e.getClass();
        return new C8325Y(it, interfaceC7619e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        return contains(obj) && this.f36024m.remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = this.f36024m.iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f36025n.apply(next) && collection.contains(next)) {
                it.remove();
                z8 = true;
            }
        }
        return z8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        Iterator it = this.f36024m.iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f36025n.apply(next) && !collection.contains(next)) {
                it.remove();
                z8 = true;
            }
        }
        return z8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f36024m.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            if (this.f36025n.apply(it.next())) {
                i8++;
            }
        }
        return i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            C8325Y c8325y = (C8325Y) it;
            if (!c8325y.hasNext()) {
                return arrayList.toArray();
            }
            arrayList.add(c8325y.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            C8325Y c8325y = (C8325Y) it;
            if (c8325y.hasNext()) {
                arrayList.add(c8325y.next());
            } else {
                return arrayList.toArray(objArr);
            }
        }
    }
}

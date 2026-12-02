package p050F6;

import java.util.Collection;
import java.util.Iterator;
import p005A4.C0158f;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: F6.a */
/* loaded from: classes.dex */
public abstract class AbstractC1132a implements Collection, InterfaceC5668a {
    /* renamed from: a */
    public abstract int mo2237a();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (AbstractC5444k.m9023c(it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return mo2237a() == 0;
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return mo2237a();
    }

    @Override // java.util.Collection, java.util.List
    public Object[] toArray() {
        return AbstractC5443j.m9019a(this);
    }

    public final String toString() {
        return AbstractC1147p.m2306R0(this, ", ", "[", "]", 0, null, new C0158f(4, this), 24);
    }

    @Override // java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "array");
        return AbstractC5443j.m9020b(this, objArr);
    }
}

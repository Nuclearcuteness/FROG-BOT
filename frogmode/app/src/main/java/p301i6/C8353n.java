package p301i6;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: i6.n */
/* loaded from: classes3.dex */
public class C8353n extends AbstractCollection implements List {

    /* renamed from: m */
    public final Object f35974m;

    /* renamed from: n */
    public Collection f35975n;

    /* renamed from: o */
    public final C8353n f35976o;

    /* renamed from: p */
    public final Collection f35977p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC8329b f35978q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC8329b f35979r;

    public C8353n(AbstractC8329b abstractC8329b, Object obj, List list, C8353n c8353n) {
        this.f35979r = abstractC8329b;
        this.f35978q = abstractC8329b;
        this.f35974m = obj;
        this.f35975n = list;
        this.f35976o = c8353n;
        this.f35977p = c8353n == null ? null : c8353n.f35975n;
    }

    /* renamed from: a */
    public final void m13962a() {
        C8353n c8353n = this.f35976o;
        if (c8353n != null) {
            c8353n.m13962a();
        } else {
            this.f35978q.f35929p.put(this.f35974m, this.f35975n);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m13963b();
        boolean isEmpty = this.f35975n.isEmpty();
        boolean add = this.f35975n.add(obj);
        if (add) {
            this.f35978q.f35930q++;
            if (isEmpty) {
                m13962a();
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f35975n.addAll(collection);
        if (addAll) {
            this.f35978q.f35930q += this.f35975n.size() - size;
            if (size == 0) {
                m13962a();
            }
        }
        return addAll;
    }

    /* renamed from: b */
    public final void m13963b() {
        Collection collection;
        C8353n c8353n = this.f35976o;
        if (c8353n != null) {
            c8353n.m13963b();
            if (c8353n.f35975n != this.f35977p) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f35975n.isEmpty() || (collection = (Collection) this.f35978q.f35929p.get(this.f35974m)) == null) {
                return;
            }
            this.f35975n = collection;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f35975n.clear();
        this.f35978q.f35930q -= size;
        m13964h();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        m13963b();
        return this.f35975n.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        m13963b();
        return this.f35975n.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        m13963b();
        return this.f35975n.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i8) {
        m13963b();
        return ((List) this.f35975n).get(i8);
    }

    /* renamed from: h */
    public final void m13964h() {
        C8353n c8353n = this.f35976o;
        if (c8353n != null) {
            c8353n.m13964h();
        } else if (this.f35975n.isEmpty()) {
            this.f35978q.f35929p.remove(this.f35974m);
        }
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        m13963b();
        return this.f35975n.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m13963b();
        return ((List) this.f35975n).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        m13963b();
        return new C8335e(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m13963b();
        return ((List) this.f35975n).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        m13963b();
        return new C8351m(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m13963b();
        boolean remove = this.f35975n.remove(obj);
        if (remove) {
            AbstractC8329b abstractC8329b = this.f35978q;
            abstractC8329b.f35930q--;
            m13964h();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f35975n.removeAll(collection);
        if (removeAll) {
            this.f35978q.f35930q += this.f35975n.size() - size;
            m13964h();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.f35975n.retainAll(collection);
        if (retainAll) {
            this.f35978q.f35930q += this.f35975n.size() - size;
            m13964h();
        }
        return retainAll;
    }

    @Override // java.util.List
    public final Object set(int i8, Object obj) {
        m13963b();
        return ((List) this.f35975n).set(i8, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        m13963b();
        return this.f35975n.size();
    }

    @Override // java.util.List
    public final List subList(int i8, int i9) {
        m13963b();
        List subList = ((List) this.f35975n).subList(i8, i9);
        C8353n c8353n = this.f35976o;
        if (c8353n == null) {
            c8353n = this;
        }
        AbstractC8329b abstractC8329b = this.f35979r;
        abstractC8329b.getClass();
        boolean z8 = subList instanceof RandomAccess;
        Object obj = this.f35974m;
        return z8 ? new C8345j(abstractC8329b, obj, subList, c8353n) : new C8353n(abstractC8329b, obj, subList, c8353n);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m13963b();
        return this.f35975n.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i8) {
        m13963b();
        return new C8351m(this, i8);
    }

    @Override // java.util.List
    public final Object remove(int i8) {
        m13963b();
        Object remove = ((List) this.f35975n).remove(i8);
        AbstractC8329b abstractC8329b = this.f35979r;
        abstractC8329b.f35930q--;
        m13964h();
        return remove;
    }

    @Override // java.util.List
    public final void add(int i8, Object obj) {
        m13963b();
        boolean isEmpty = this.f35975n.isEmpty();
        ((List) this.f35975n).add(i8, obj);
        this.f35979r.f35930q++;
        if (isEmpty) {
            m13962a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i8, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f35975n).addAll(i8, collection);
        if (addAll) {
            this.f35979r.f35930q += this.f35975n.size() - size;
            if (size == 0) {
                m13962a();
            }
        }
        return addAll;
    }
}

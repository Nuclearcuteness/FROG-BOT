package p206Y;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p129P.AbstractC3487a;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5670c;

/* renamed from: Y.b */
/* loaded from: classes3.dex */
public final class C5705b implements List, InterfaceC5670c {

    /* renamed from: m */
    public final Object f22625m;

    /* renamed from: n */
    public final int f22626n;

    /* renamed from: o */
    public int f22627o;

    public C5705b(int i8, int i9, List list) {
        this.f22625m = list;
        this.f22626n = i8;
        this.f22627o = i9;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i8 = this.f22627o;
        this.f22627o = i8 + 1;
        this.f22625m.add(i8, obj);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final boolean addAll(int i8, Collection collection) {
        this.f22625m.addAll(i8 + this.f22626n, collection);
        this.f22627o = collection.size() + this.f22627o;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i8 = this.f22627o - 1;
        int i9 = this.f22626n;
        if (i9 <= i8) {
            while (true) {
                this.f22625m.remove(i8);
                if (i8 == i9) {
                    break;
                } else {
                    i8--;
                }
            }
        }
        this.f22627o = i9;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i8 = this.f22627o;
        for (int i9 = this.f22626n; i9 < i8; i9++) {
            if (AbstractC5444k.m9023c(this.f22625m.get(i9), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object get(int i8) {
        AbstractC3487a.m6342l(i8, this);
        return this.f22625m.get(i8 + this.f22626n);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i8 = this.f22627o;
        int i9 = this.f22626n;
        for (int i10 = i9; i10 < i8; i10++) {
            if (AbstractC5444k.m9023c(this.f22625m.get(i10), obj)) {
                return i10 - i9;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f22627o == this.f22626n;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C5706c(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i8 = this.f22627o - 1;
        int i9 = this.f22626n;
        if (i9 > i8) {
            return -1;
        }
        while (!AbstractC5444k.m9023c(this.f22625m.get(i8), obj)) {
            if (i8 == i9) {
                return -1;
            }
            i8--;
        }
        return i8 - i9;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C5706c(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i8 = this.f22627o;
        for (int i9 = this.f22626n; i9 < i8; i9++) {
            ?? r22 = this.f22625m;
            if (AbstractC5444k.m9023c(r22.get(i9), obj)) {
                r22.remove(i9);
                this.f22627o--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i8 = this.f22627o;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i8 != this.f22627o;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i8 = this.f22627o;
        int i9 = i8 - 1;
        int i10 = this.f22626n;
        if (i10 <= i9) {
            while (true) {
                ?? r3 = this.f22625m;
                if (!collection.contains(r3.get(i9))) {
                    r3.remove(i9);
                    this.f22627o--;
                }
                if (i9 == i10) {
                    break;
                }
                i9--;
            }
        }
        return i8 != this.f22627o;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object set(int i8, Object obj) {
        AbstractC3487a.m6342l(i8, this);
        return this.f22625m.set(i8 + this.f22626n, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f22627o - this.f22626n;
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

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final void add(int i8, Object obj) {
        this.f22625m.add(i8 + this.f22626n, obj);
        this.f22627o++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i8) {
        return new C5706c(i8, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC5443j.m9020b(this, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.f22625m.addAll(this.f22627o, collection);
        this.f22627o = collection.size() + this.f22627o;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object remove(int i8) {
        AbstractC3487a.m6342l(i8, this);
        this.f22627o--;
        return this.f22625m.remove(i8 + this.f22626n);
    }
}

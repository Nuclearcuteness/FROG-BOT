package p277g0;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p050F6.AbstractC1124F;
import p129P.AbstractC3487a;
import p188W.AbstractC5157r;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p204X6.InterfaceC5670c;
import p223a0.AbstractC5855c;
import p223a0.C5858f;

/* renamed from: g0.E */
/* loaded from: classes3.dex */
public final class C7345E implements List, InterfaceC5670c {

    /* renamed from: m */
    public final C7365r f30130m;

    /* renamed from: n */
    public final int f30131n;

    /* renamed from: o */
    public int f30132o;

    /* renamed from: p */
    public int f30133p;

    public C7345E(C7365r c7365r, int i8, int i9) {
        this.f30130m = c7365r;
        this.f30131n = i8;
        this.f30132o = c7365r.m12738l();
        this.f30133p = i9 - i8;
    }

    /* renamed from: a */
    public final void m12674a() {
        if (this.f30130m.m12738l() != this.f30132o) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        m12674a();
        int i8 = this.f30131n + this.f30133p;
        C7365r c7365r = this.f30130m;
        c7365r.add(i8, obj);
        this.f30133p++;
        this.f30132o = c7365r.m12738l();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f30133p, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i8;
        AbstractC5855c abstractC5855c;
        AbstractC7354g m12721k;
        boolean z8;
        if (this.f30133p > 0) {
            m12674a();
            C7365r c7365r = this.f30130m;
            int i9 = this.f30131n;
            int i10 = this.f30133p + i9;
            do {
                Object obj = AbstractC7366s.f30201a;
                synchronized (obj) {
                    C7364q c7364q = c7365r.f30200m;
                    AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    C7364q c7364q2 = (C7364q) AbstractC7361n.m12719i(c7364q);
                    i8 = c7364q2.f30198d;
                    abstractC5855c = c7364q2.f30197c;
                }
                AbstractC5444k.m9025e(abstractC5855c);
                C5858f mo9691l = abstractC5855c.mo9691l();
                mo9691l.subList(i9, i10).clear();
                AbstractC5855c m9718j = mo9691l.m9718j();
                if (AbstractC5444k.m9023c(m9718j, abstractC5855c)) {
                    break;
                }
                C7364q c7364q3 = c7365r.f30200m;
                AbstractC5444k.m9026f(c7364q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (AbstractC7361n.f30185b) {
                    m12721k = AbstractC7361n.m12721k();
                    C7364q c7364q4 = (C7364q) AbstractC7361n.m12734x(c7364q3, c7365r, m12721k);
                    synchronized (obj) {
                        int i11 = c7364q4.f30198d;
                        if (i11 == i8) {
                            c7364q4.f30197c = m9718j;
                            c7364q4.f30198d = i11 + 1;
                            z8 = true;
                            c7364q4.f30199e++;
                        } else {
                            z8 = false;
                        }
                    }
                }
                AbstractC7361n.m12725o(m12721k, c7365r);
            } while (!z8);
            this.f30133p = 0;
            this.f30132o = this.f30130m.m12738l();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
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

    @Override // java.util.List
    public final Object get(int i8) {
        m12674a();
        AbstractC7366s.m12740a(i8, this.f30133p);
        return this.f30130m.get(this.f30131n + i8);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m12674a();
        int i8 = this.f30133p;
        int i9 = this.f30131n;
        Iterator it = AbstractC3487a.m6345m0(i9, i8 + i9).iterator();
        while (it.hasNext()) {
            int mo2221a = ((AbstractC1124F) it).mo2221a();
            if (AbstractC5444k.m9023c(obj, this.f30130m.get(mo2221a))) {
                return mo2221a - i9;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f30133p == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m12674a();
        int i8 = this.f30133p;
        int i9 = this.f30131n;
        for (int i10 = (i8 + i9) - 1; i10 >= i9; i10--) {
            if (AbstractC5444k.m9023c(obj, this.f30130m.get(i10))) {
                return i10 - i9;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        boolean z8;
        Iterator it = collection.iterator();
        while (true) {
            while (it.hasNext()) {
                z8 = remove(it.next()) || z8;
            }
            return z8;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i8;
        AbstractC5855c abstractC5855c;
        AbstractC7354g m12721k;
        boolean z8;
        m12674a();
        C7365r c7365r = this.f30130m;
        int i9 = this.f30131n;
        int i10 = this.f30133p + i9;
        int size = c7365r.size();
        do {
            Object obj = AbstractC7366s.f30201a;
            synchronized (obj) {
                C7364q c7364q = c7365r.f30200m;
                AbstractC5444k.m9026f(c7364q, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                C7364q c7364q2 = (C7364q) AbstractC7361n.m12719i(c7364q);
                i8 = c7364q2.f30198d;
                abstractC5855c = c7364q2.f30197c;
            }
            AbstractC5444k.m9025e(abstractC5855c);
            C5858f mo9691l = abstractC5855c.mo9691l();
            mo9691l.subList(i9, i10).retainAll(collection);
            AbstractC5855c m9718j = mo9691l.m9718j();
            if (AbstractC5444k.m9023c(m9718j, abstractC5855c)) {
                break;
            }
            C7364q c7364q3 = c7365r.f30200m;
            AbstractC5444k.m9026f(c7364q3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7364q c7364q4 = (C7364q) AbstractC7361n.m12734x(c7364q3, c7365r, m12721k);
                synchronized (obj) {
                    int i11 = c7364q4.f30198d;
                    if (i11 == i8) {
                        c7364q4.f30197c = m9718j;
                        c7364q4.f30198d = i11 + 1;
                        c7364q4.f30199e++;
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, c7365r);
        } while (!z8);
        int size2 = size - c7365r.size();
        if (size2 > 0) {
            this.f30132o = this.f30130m.m12738l();
            this.f30133p -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i8, Object obj) {
        AbstractC7366s.m12740a(i8, this.f30133p);
        m12674a();
        int i9 = i8 + this.f30131n;
        C7365r c7365r = this.f30130m;
        Object obj2 = c7365r.set(i9, obj);
        this.f30132o = c7365r.m12738l();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f30133p;
    }

    @Override // java.util.List
    public final List subList(int i8, int i9) {
        if (!(i8 >= 0 && i8 <= i9 && i9 <= this.f30133p)) {
            AbstractC5157r.m8583f0("fromIndex or toIndex are out of bounds");
            throw null;
        }
        m12674a();
        int i10 = this.f30131n;
        return new C7345E(this.f30130m, i8 + i10, i9 + i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC5443j.m9019a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i8) {
        m12674a();
        C5455v c5455v = new C5455v();
        c5455v.f22111m = i8 - 1;
        return new C7344D(c5455v, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC5443j.m9020b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i8, Collection collection) {
        m12674a();
        int i9 = i8 + this.f30131n;
        C7365r c7365r = this.f30130m;
        boolean addAll = c7365r.addAll(i9, collection);
        if (addAll) {
            this.f30133p = collection.size() + this.f30133p;
            this.f30132o = c7365r.m12738l();
        }
        return addAll;
    }

    @Override // java.util.List
    public final Object remove(int i8) {
        m12674a();
        int i9 = this.f30131n + i8;
        C7365r c7365r = this.f30130m;
        Object remove = c7365r.remove(i9);
        this.f30133p--;
        this.f30132o = c7365r.m12738l();
        return remove;
    }

    @Override // java.util.List
    public final void add(int i8, Object obj) {
        m12674a();
        int i9 = this.f30131n + i8;
        C7365r c7365r = this.f30130m;
        c7365r.add(i9, obj);
        this.f30133p++;
        this.f30132o = c7365r.m12738l();
    }
}

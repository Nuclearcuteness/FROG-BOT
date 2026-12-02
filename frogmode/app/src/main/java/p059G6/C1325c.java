package p059G6;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p204X6.InterfaceC5668a;
import p277g0.AbstractC7366s;
import p277g0.C7365r;

/* renamed from: G6.c */
/* loaded from: classes.dex */
public final class C1325c implements ListIterator, InterfaceC5668a {

    /* renamed from: n */
    public int f4569n;

    /* renamed from: p */
    public int f4571p;

    /* renamed from: q */
    public final Object f4572q;

    /* renamed from: m */
    public final /* synthetic */ int f4568m = 0;

    /* renamed from: o */
    public int f4570o = -1;

    public C1325c(C1326d c1326d, int i8) {
        int i9;
        this.f4572q = c1326d;
        this.f4569n = i8;
        i9 = ((AbstractList) c1326d).modCount;
        this.f4571p = i9;
    }

    /* renamed from: a */
    public void m2792a() {
        int i8;
        i8 = ((AbstractList) ((C1326d) this.f4572q)).modCount;
        if (i8 != this.f4571p) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i8;
        switch (this.f4568m) {
            case 0:
                m2792a();
                int i9 = this.f4569n;
                this.f4569n = i9 + 1;
                C1326d c1326d = (C1326d) this.f4572q;
                c1326d.add(i9, obj);
                this.f4570o = -1;
                i8 = ((AbstractList) c1326d).modCount;
                this.f4571p = i8;
                break;
            default:
                m2793c();
                int i10 = this.f4569n + 1;
                C7365r c7365r = (C7365r) this.f4572q;
                c7365r.add(i10, obj);
                this.f4570o = -1;
                this.f4569n++;
                this.f4571p = c7365r.m12738l();
                break;
        }
    }

    /* renamed from: c */
    public void m2793c() {
        if (((C7365r) this.f4572q).m12738l() != this.f4571p) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4568m) {
            case 0:
                return this.f4569n < ((C1326d) this.f4572q).f4575n;
            default:
                return this.f4569n < ((C7365r) this.f4572q).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f4568m) {
            case 0:
                if (this.f4569n > 0) {
                }
                break;
            default:
                if (this.f4569n >= 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f4568m) {
            case 0:
                m2792a();
                int i8 = this.f4569n;
                C1326d c1326d = (C1326d) this.f4572q;
                if (i8 >= c1326d.f4575n) {
                    throw new NoSuchElementException();
                }
                this.f4569n = i8 + 1;
                this.f4570o = i8;
                return c1326d.f4574m[i8];
            default:
                m2793c();
                int i9 = this.f4569n + 1;
                this.f4570o = i9;
                C7365r c7365r = (C7365r) this.f4572q;
                AbstractC7366s.m12740a(i9, c7365r.size());
                Object obj = c7365r.get(i9);
                this.f4569n = i9;
                return obj;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f4568m) {
            case 0:
                return this.f4569n;
            default:
                return this.f4569n + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f4568m) {
            case 0:
                m2792a();
                int i8 = this.f4569n;
                if (i8 <= 0) {
                    throw new NoSuchElementException();
                }
                int i9 = i8 - 1;
                this.f4569n = i9;
                this.f4570o = i9;
                return ((C1326d) this.f4572q).f4574m[i9];
            default:
                m2793c();
                int i10 = this.f4569n;
                C7365r c7365r = (C7365r) this.f4572q;
                AbstractC7366s.m12740a(i10, c7365r.size());
                int i11 = this.f4569n;
                this.f4570o = i11;
                this.f4569n--;
                return c7365r.get(i11);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f4568m) {
            case 0:
                return this.f4569n - 1;
            default:
                return this.f4569n;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i8;
        switch (this.f4568m) {
            case 0:
                m2792a();
                int i9 = this.f4570o;
                if (i9 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                C1326d c1326d = (C1326d) this.f4572q;
                c1326d.mo2247h(i9);
                this.f4569n = this.f4570o;
                this.f4570o = -1;
                i8 = ((AbstractList) c1326d).modCount;
                this.f4571p = i8;
                return;
            default:
                m2793c();
                int i10 = this.f4569n;
                C7365r c7365r = (C7365r) this.f4572q;
                c7365r.remove(i10);
                this.f4569n--;
                this.f4570o = -1;
                this.f4571p = c7365r.m12738l();
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f4568m) {
            case 0:
                m2792a();
                int i8 = this.f4570o;
                if (i8 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((C1326d) this.f4572q).set(i8, obj);
                return;
            default:
                m2793c();
                int i9 = this.f4570o;
                if (i9 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                }
                C7365r c7365r = (C7365r) this.f4572q;
                c7365r.set(i9, obj);
                this.f4571p = c7365r.m12738l();
                return;
        }
    }

    public C1325c(C7365r c7365r, int i8) {
        this.f4572q = c7365r;
        this.f4569n = i8 - 1;
        this.f4571p = c7365r.m12738l();
    }
}

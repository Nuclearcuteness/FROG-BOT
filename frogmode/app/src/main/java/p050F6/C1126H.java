package p050F6;

import java.util.List;
import java.util.ListIterator;
import p204X6.InterfaceC5668a;
import p241b7.C6434f;
import p349o.AbstractC10303E;

/* renamed from: F6.H */
/* loaded from: classes.dex */
public final class C1126H implements ListIterator, InterfaceC5668a {

    /* renamed from: m */
    public final ListIterator f3918m;

    /* renamed from: n */
    public final /* synthetic */ C1127I f3919n;

    public C1126H(C1127I c1127i, int i8) {
        this.f3919n = c1127i;
        if (i8 >= 0 && i8 <= c1127i.mo2237a()) {
            this.f3918m = ((List) c1127i.f3921n).listIterator(c1127i.mo2237a() - i8);
        } else {
            StringBuilder m16470x = AbstractC10303E.m16470x("Position index ", i8, " must be in range [");
            m16470x.append(new C6434f(0, c1127i.mo2237a(), 1));
            m16470x.append("].");
            throw new IndexOutOfBoundsException(m16470x.toString());
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3918m.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3918m.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f3918m.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return AbstractC1148q.m2344g0(this.f3919n) - this.f3918m.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f3918m.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return AbstractC1148q.m2344g0(this.f3919n) - this.f3918m.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package p301i6;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p129P.AbstractC3487a;

/* renamed from: i6.a */
/* loaded from: classes.dex */
public abstract class AbstractC8327a extends AbstractC8303B0 implements ListIterator {

    /* renamed from: m */
    public final int f35923m;

    /* renamed from: n */
    public int f35924n;

    public AbstractC8327a(int i8, int i9) {
        AbstractC3487a.m6353t(i9, i8);
        this.f35923m = i8;
        this.f35924n = i9;
    }

    /* renamed from: a */
    public abstract Object mo13898a(int i8);

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f35924n < this.f35923m;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f35924n > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f35924n;
        this.f35924n = i8 + 1;
        return mo13898a(i8);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f35924n;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f35924n - 1;
        this.f35924n = i8;
        return mo13898a(i8);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f35924n - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}

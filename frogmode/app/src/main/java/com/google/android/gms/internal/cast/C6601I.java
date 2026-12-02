package com.google.android.gms.internal.cast;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.cast.I */
/* loaded from: classes3.dex */
public final class C6601I extends AbstractC6668Z implements ListIterator {

    /* renamed from: m */
    public final int f26819m;

    /* renamed from: n */
    public int f26820n;

    /* renamed from: o */
    public final AbstractC6609K f26821o;

    public C6601I(AbstractC6609K abstractC6609K, int i8) {
        int size = abstractC6609K.size();
        AbstractC6577C.m11710W(i8, size);
        this.f26819m = size;
        this.f26820n = i8;
        this.f26821o = abstractC6609K;
    }

    /* renamed from: a */
    public final Object m11819a(int i8) {
        return this.f26821o.get(i8);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f26820n < this.f26819m;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f26820n > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f26820n;
        this.f26820n = i8 + 1;
        return m11819a(i8);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f26820n;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f26820n - 1;
        this.f26820n = i8;
        return m11819a(i8);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f26820n - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}

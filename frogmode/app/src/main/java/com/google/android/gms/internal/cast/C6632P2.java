package com.google.android.gms.internal.cast;

import java.util.ListIterator;

/* renamed from: com.google.android.gms.internal.cast.P2 */
/* loaded from: classes3.dex */
public final class C6632P2 implements ListIterator {

    /* renamed from: m */
    public final ListIterator f26872m;

    public C6632P2(C6639R2 c6639r2, int i8) {
        this.f26872m = c6639r2.f26878m.listIterator(i8);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f26872m.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f26872m.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f26872m.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f26872m.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.f26872m.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f26872m.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}

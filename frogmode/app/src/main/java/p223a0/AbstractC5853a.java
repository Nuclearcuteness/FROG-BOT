package p223a0;

import java.util.ListIterator;
import p204X6.InterfaceC5668a;

/* renamed from: a0.a */
/* loaded from: classes.dex */
public abstract class AbstractC5853a implements ListIterator, InterfaceC5668a {

    /* renamed from: m */
    public int f23077m;

    /* renamed from: n */
    public int f23078n;

    public AbstractC5853a(int i8, int i9) {
        this.f23077m = i8;
        this.f23078n = i9;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f23077m < this.f23078n;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f23077m > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f23077m;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f23077m - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

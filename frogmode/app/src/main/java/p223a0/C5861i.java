package p223a0;

import java.util.NoSuchElementException;

/* renamed from: a0.i */
/* loaded from: classes3.dex */
public final class C5861i extends AbstractC5853a {

    /* renamed from: o */
    public final Object f23100o;

    public C5861i(int i8, Object obj) {
        super(i8, 1);
        this.f23100o = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f23077m++;
        return this.f23100o;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f23077m--;
        return this.f23100o;
    }
}

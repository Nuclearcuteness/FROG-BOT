package p223a0;

import java.util.NoSuchElementException;

/* renamed from: a0.d */
/* loaded from: classes.dex */
public final class C5856d extends AbstractC5853a {

    /* renamed from: o */
    public final Object[] f23081o;

    public C5856d(Object[] objArr, int i8, int i9) {
        super(i8, i9);
        this.f23081o = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f23077m;
        this.f23077m = i8 + 1;
        return this.f23081o[i8];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f23077m - 1;
        this.f23077m = i8;
        return this.f23081o[i8];
    }
}

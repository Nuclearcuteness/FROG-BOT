package p223a0;

import java.util.NoSuchElementException;

/* renamed from: a0.g */
/* loaded from: classes3.dex */
public final class C5859g extends AbstractC5853a {

    /* renamed from: o */
    public final Object[] f23094o;

    /* renamed from: p */
    public final C5863k f23095p;

    public C5859g(int i8, int i9, int i10, Object[] objArr, Object[] objArr2) {
        super(i8, i9);
        this.f23094o = objArr2;
        int i11 = (i9 - 1) & (-32);
        this.f23095p = new C5863k(objArr, i8 > i11 ? i11 : i8, i11, i10);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        C5863k c5863k = this.f23095p;
        if (c5863k.hasNext()) {
            this.f23077m++;
            return c5863k.next();
        }
        int i8 = this.f23077m;
        this.f23077m = i8 + 1;
        return this.f23094o[i8 - c5863k.f23078n];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f23077m;
        C5863k c5863k = this.f23095p;
        int i9 = c5863k.f23078n;
        if (i8 <= i9) {
            this.f23077m = i8 - 1;
            return c5863k.previous();
        }
        int i10 = i8 - 1;
        this.f23077m = i10;
        return this.f23094o[i10 - i9];
    }
}

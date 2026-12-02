package p050F6;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p204X6.InterfaceC5668a;

/* renamed from: F6.b */
/* loaded from: classes.dex */
public abstract class AbstractC1133b implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public int f3937m;

    /* renamed from: n */
    public Object f3938n;

    /* renamed from: a */
    public abstract void mo2238a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i8 = this.f3937m;
        if (i8 == 0) {
            this.f3937m = 3;
            mo2238a();
            return this.f3937m == 1;
        }
        if (i8 == 1) {
            return true;
        }
        if (i8 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i8 = this.f3937m;
        if (i8 == 1) {
            this.f3937m = 0;
            return this.f3938n;
        }
        if (i8 != 2) {
            this.f3937m = 3;
            mo2238a();
            if (this.f3937m == 1) {
                this.f3937m = 0;
                return this.f3938n;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

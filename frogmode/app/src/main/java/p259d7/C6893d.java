package p259d7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p204X6.InterfaceC5668a;

/* renamed from: d7.d */
/* loaded from: classes3.dex */
public final class C6893d implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ int f27683m = 0;

    /* renamed from: n */
    public int f27684n;

    /* renamed from: o */
    public final Iterator f27685o;

    public C6893d(C6894e c6894e, byte b8) {
        this.f27684n = c6894e.f27688c;
        this.f27685o = c6894e.f27687b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f27683m) {
            case 0:
                break;
            default:
                return this.f27684n > 0 && this.f27685o.hasNext();
        }
        while (true) {
            int i8 = this.f27684n;
            it = this.f27685o;
            if (i8 > 0 && it.hasNext()) {
                it.next();
                this.f27684n--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f27683m) {
            case 0:
                break;
            default:
                int i8 = this.f27684n;
                if (i8 == 0) {
                    throw new NoSuchElementException();
                }
                this.f27684n = i8 - 1;
                return this.f27685o.next();
        }
        while (true) {
            int i9 = this.f27684n;
            it = this.f27685o;
            if (i9 > 0 && it.hasNext()) {
                it.next();
                this.f27684n--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f27683m) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C6893d(C6894e c6894e) {
        this.f27685o = c6894e.f27687b.iterator();
        this.f27684n = c6894e.f27688c;
    }
}

package p241b7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p204X6.InterfaceC5668a;

/* renamed from: b7.h */
/* loaded from: classes3.dex */
public final class C6436h implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final long f25946m;

    /* renamed from: n */
    public final long f25947n;

    /* renamed from: o */
    public boolean f25948o;

    /* renamed from: p */
    public long f25949p;

    public C6436h(long j8, long j9, long j10) {
        this.f25946m = j10;
        this.f25947n = j9;
        boolean z8 = false;
        if (j10 <= 0 ? j8 >= j9 : j8 <= j9) {
            z8 = true;
        }
        this.f25948o = z8;
        this.f25949p = z8 ? j8 : j9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f25948o;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j8 = this.f25949p;
        if (j8 != this.f25947n) {
            this.f25949p = this.f25946m + j8;
        } else {
            if (!this.f25948o) {
                throw new NoSuchElementException();
            }
            this.f25948o = false;
        }
        return Long.valueOf(j8);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

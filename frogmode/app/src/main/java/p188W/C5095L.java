package p188W;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import p176U5.AbstractC4802a;
import p204X6.InterfaceC5668a;

/* renamed from: W.L */
/* loaded from: classes3.dex */
public final class C5095L implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ int f20591m = 0;

    /* renamed from: n */
    public final C5080D0 f20592n;

    /* renamed from: o */
    public final int f20593o;

    /* renamed from: p */
    public int f20594p;

    /* renamed from: q */
    public int f20595q;

    public C5095L(C5080D0 c5080d0, int i8, int i9) {
        this.f20592n = c5080d0;
        this.f20593o = i9;
        this.f20594p = i8;
        this.f20595q = c5080d0.f20541s;
        if (c5080d0.f20540r) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f20591m) {
            case 0:
                return this.f20594p < this.f20593o;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f20591m) {
            case 0:
                C5080D0 c5080d0 = this.f20592n;
                int i8 = c5080d0.f20541s;
                int i9 = this.f20595q;
                if (i8 != i9) {
                    throw new ConcurrentModificationException();
                }
                int i10 = this.f20594p;
                this.f20594p = AbstractC5157r.m8594n(c5080d0.f20535m, i10) + i10;
                return new C5082E0(c5080d0, i10, i9);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f20591m) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C5095L(C5080D0 c5080d0, int i8, AbstractC5097M abstractC5097M, AbstractC4802a abstractC4802a) {
        this.f20592n = c5080d0;
        this.f20593o = i8;
        this.f20594p = c5080d0.f20541s;
    }
}

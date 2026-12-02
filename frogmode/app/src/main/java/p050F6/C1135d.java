package p050F6;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p008B.AbstractC0203L;

/* renamed from: F6.d */
/* loaded from: classes3.dex */
public final class C1135d extends C1134c implements ListIterator {

    /* renamed from: p */
    public final /* synthetic */ AbstractC1137f f3942p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1135d(AbstractC1137f abstractC1137f, int i8) {
        super(0, abstractC1137f);
        this.f3942p = abstractC1137f;
        int mo2237a = abstractC1137f.mo2237a();
        if (i8 < 0 || i8 > mo2237a) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, mo2237a, "index: ", ", size: "));
        }
        this.f3940n = i8;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3940n > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3940n;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f3940n - 1;
        this.f3940n = i8;
        return this.f3942p.get(i8);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3940n - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

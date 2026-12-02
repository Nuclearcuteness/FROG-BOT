package p259d7;

import java.util.Iterator;
import p204X6.InterfaceC5668a;

/* renamed from: d7.u */
/* loaded from: classes.dex */
public final class C6910u implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final Iterator f27719m;

    /* renamed from: n */
    public final /* synthetic */ C6911v f27720n;

    public C6910u(C6911v c6911v) {
        this.f27720n = c6911v;
        this.f27719m = c6911v.f27721a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27719m.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f27720n.f27722b.mo350c(this.f27719m.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package p234b0;

import java.util.Iterator;
import p204X6.InterfaceC5668a;

/* renamed from: b0.p */
/* loaded from: classes.dex */
public abstract class AbstractC6295p implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public Object[] f25469m = C6294o.f25464e.f25468d;

    /* renamed from: n */
    public int f25470n;

    /* renamed from: o */
    public int f25471o;

    /* renamed from: a */
    public final void m10870a(Object[] objArr, int i8, int i9) {
        this.f25469m = objArr;
        this.f25470n = i8;
        this.f25471o = i9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f25471o < this.f25470n;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

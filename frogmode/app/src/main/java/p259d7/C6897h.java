package p259d7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p204X6.InterfaceC5668a;

/* renamed from: d7.h */
/* loaded from: classes.dex */
public final class C6897h implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final Iterator f27690m;

    /* renamed from: n */
    public int f27691n = -1;

    /* renamed from: o */
    public Object f27692o;

    /* renamed from: p */
    public final /* synthetic */ C6898i f27693p;

    public C6897h(C6898i c6898i) {
        this.f27693p = c6898i;
        this.f27690m = c6898i.f27694a.iterator();
    }

    /* renamed from: a */
    public final void m12191a() {
        Object next;
        C6898i c6898i;
        do {
            Iterator it = this.f27690m;
            if (!it.hasNext()) {
                this.f27691n = 0;
                return;
            } else {
                next = it.next();
                c6898i = this.f27693p;
            }
        } while (((Boolean) c6898i.f27696c.mo350c(next)).booleanValue() != c6898i.f27695b);
        this.f27692o = next;
        this.f27691n = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f27691n == -1) {
            m12191a();
        }
        return this.f27691n == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f27691n == -1) {
            m12191a();
        }
        if (this.f27691n == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f27692o;
        this.f27692o = null;
        this.f27691n = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

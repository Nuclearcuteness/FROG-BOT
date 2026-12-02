package p301i6;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: i6.a0 */
/* loaded from: classes3.dex */
public final class C8328a0 implements Iterator {

    /* renamed from: m */
    public Iterator f35925m;

    /* renamed from: n */
    public Iterator f35926n;

    /* renamed from: o */
    public Iterator f35927o;

    /* renamed from: p */
    public ArrayDeque f35928p;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        while (true) {
            Iterator it2 = this.f35926n;
            it2.getClass();
            if (it2.hasNext()) {
                return true;
            }
            while (true) {
                Iterator it3 = this.f35927o;
                if (it3 != null && it3.hasNext()) {
                    it = this.f35927o;
                    break;
                }
                ArrayDeque arrayDeque = this.f35928p;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    break;
                }
                this.f35927o = (Iterator) this.f35928p.removeFirst();
            }
            it = null;
            this.f35927o = it;
            if (it == null) {
                return false;
            }
            Iterator it4 = (Iterator) it.next();
            this.f35926n = it4;
            if (it4 instanceof C8328a0) {
                C8328a0 c8328a0 = (C8328a0) it4;
                this.f35926n = c8328a0.f35926n;
                if (this.f35928p == null) {
                    this.f35928p = new ArrayDeque();
                }
                this.f35928p.addFirst(this.f35927o);
                if (c8328a0.f35928p != null) {
                    while (!c8328a0.f35928p.isEmpty()) {
                        this.f35928p.addFirst((Iterator) c8328a0.f35928p.removeLast());
                    }
                }
                this.f35927o = c8328a0.f35927o;
            }
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Iterator it = this.f35926n;
        this.f35925m = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Iterator it = this.f35925m;
        if (it == null) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        it.remove();
        this.f35925m = null;
    }
}

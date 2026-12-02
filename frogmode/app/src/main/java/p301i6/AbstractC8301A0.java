package p301i6;

import java.util.Iterator;

/* renamed from: i6.A0 */
/* loaded from: classes3.dex */
public abstract class AbstractC8301A0 implements Iterator {

    /* renamed from: m */
    public final Iterator f35885m;

    public AbstractC8301A0(Iterator it) {
        it.getClass();
        this.f35885m = it;
    }

    /* renamed from: a */
    public abstract Object mo13895a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f35885m.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo13895a(this.f35885m.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f35885m.remove();
    }
}

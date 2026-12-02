package p301i6;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import p292h6.InterfaceC7619e;

/* renamed from: i6.x0 */
/* loaded from: classes3.dex */
public final class C8374x0 extends C8372w0 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f36024m).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f36024m.iterator();
        it.getClass();
        InterfaceC7619e interfaceC7619e = this.f36025n;
        interfaceC7619e.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (interfaceC7619e.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new C8374x0(((SortedSet) this.f36024m).headSet(obj), this.f36025n);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.f36024m;
        while (true) {
            Object last = sortedSet.last();
            if (this.f36025n.apply(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new C8374x0(((SortedSet) this.f36024m).subSet(obj, obj2), this.f36025n);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new C8374x0(((SortedSet) this.f36024m).tailSet(obj), this.f36025n);
    }
}

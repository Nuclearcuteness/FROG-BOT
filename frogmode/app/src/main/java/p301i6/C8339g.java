package p301i6;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: i6.g */
/* loaded from: classes3.dex */
public class C8339g extends AbstractC8376y0 {

    /* renamed from: m */
    public final Map f35955m;

    /* renamed from: n */
    public final /* synthetic */ AbstractC8329b f35956n;

    public C8339g(AbstractC8329b abstractC8329b, Map map) {
        this.f35956n = abstractC8329b;
        map.getClass();
        this.f35955m = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Iterator it = iterator();
        while (true) {
            C8335e c8335e = (C8335e) it;
            if (!c8335e.hasNext()) {
                return;
            }
            c8335e.next();
            c8335e.remove();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f35955m.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f35955m.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f35955m.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f35955m.keySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f35955m.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C8335e(this, this.f35955m.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i8;
        Collection collection = (Collection) this.f35955m.remove(obj);
        if (collection != null) {
            i8 = collection.size();
            collection.clear();
            this.f35956n.f35930q -= i8;
        } else {
            i8 = 0;
        }
        return i8 > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f35955m.size();
    }
}

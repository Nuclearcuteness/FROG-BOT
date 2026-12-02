package p301i6;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import p241b7.AbstractC6437i;

/* renamed from: i6.p */
/* loaded from: classes3.dex */
public final class C8357p extends AbstractCollection {

    /* renamed from: m */
    public final /* synthetic */ int f35984m;

    /* renamed from: n */
    public final Object f35985n;

    public /* synthetic */ C8357p(int i8, Serializable serializable) {
        this.f35984m = i8;
        this.f35985n = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f35984m) {
            case 0:
                ((AbstractC8329b) this.f35985n).m13945c();
                break;
            case 1:
                ((C8375y) this.f35985n).clear();
                break;
            default:
                ((C8337f) this.f35985n).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f35984m) {
            case 0:
                return ((AbstractC8329b) this.f35985n).mo13929b(obj);
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((C8337f) this.f35985n).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f35984m) {
            case 2:
                return ((C8337f) this.f35985n).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f35984m) {
            case 0:
                return new C8331c((AbstractC8329b) this.f35985n);
            case 1:
                C8375y c8375y = (C8375y) this.f35985n;
                Map m14001d = c8375y.m14001d();
                return m14001d != null ? m14001d.values().iterator() : new C8369v(c8375y, 2);
            default:
                return new C8340g0(((C8337f) this.f35985n).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f35984m) {
            case 2:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    C8337f c8337f = (C8337f) this.f35985n;
                    for (Map.Entry entry : c8337f.entrySet()) {
                        if (AbstractC6437i.m11012B(obj, entry.getValue())) {
                            c8337f.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f35984m) {
            case 2:
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    C8337f c8337f = (C8337f) this.f35985n;
                    for (Map.Entry entry : c8337f.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c8337f.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f35984m) {
            case 2:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    C8337f c8337f = (C8337f) this.f35985n;
                    for (Map.Entry entry : c8337f.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c8337f.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f35984m) {
            case 0:
                return ((AbstractC8329b) this.f35985n).f35930q;
            case 1:
                return ((C8375y) this.f35985n).size();
            default:
                return ((C8337f) this.f35985n).f35951o.size();
        }
    }

    public C8357p(C8337f c8337f) {
        this.f35984m = 2;
        this.f35985n = c8337f;
    }
}

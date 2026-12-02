package p059G6;

import java.util.Collection;
import java.util.Iterator;
import p050F6.AbstractC1139h;
import p195W6.AbstractC5444k;

/* renamed from: G6.i */
/* loaded from: classes.dex */
public final class C1331i extends AbstractC1139h {

    /* renamed from: m */
    public final C1329g f4596m;

    public C1331i(C1329g c1329g) {
        this.f4596m = c1329g;
    }

    @Override // p050F6.AbstractC1139h
    /* renamed from: a */
    public final int mo2245a() {
        return this.f4596m.f4590u;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f4596m.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f4596m.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f4596m.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        C1329g c1329g = this.f4596m;
        c1329g.getClass();
        return new C1327e(c1329g, 2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        C1329g c1329g = this.f4596m;
        c1329g.m2805d();
        int m2811j = c1329g.m2811j(obj);
        if (m2811j < 0) {
            return false;
        }
        c1329g.m2814m(m2811j);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        this.f4596m.m2805d();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        this.f4596m.m2805d();
        return super.retainAll(collection);
    }
}

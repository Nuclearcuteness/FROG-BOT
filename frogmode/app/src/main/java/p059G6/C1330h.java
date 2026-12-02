package p059G6;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p050F6.AbstractC1141j;
import p195W6.AbstractC5444k;

/* renamed from: G6.h */
/* loaded from: classes.dex */
public final class C1330h extends AbstractC1141j {

    /* renamed from: m */
    public final C1329g f4595m;

    public C1330h(C1329g c1329g) {
        this.f4595m = c1329g;
    }

    @Override // p050F6.AbstractC1141j
    /* renamed from: a */
    public final int mo2248a() {
        return this.f4595m.f4590u;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        AbstractC5444k.m9028h((Map.Entry) obj, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f4595m.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        AbstractC5444k.m9028h(entry, "element");
        return this.f4595m.m2808g(entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        return this.f4595m.m2807f(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f4595m.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        C1329g c1329g = this.f4595m;
        c1329g.getClass();
        return new C1327e(c1329g, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        AbstractC5444k.m9028h(entry, "element");
        C1329g c1329g = this.f4595m;
        c1329g.getClass();
        c1329g.m2805d();
        int m2810i = c1329g.m2810i(entry.getKey());
        if (m2810i >= 0) {
            Object[] objArr = c1329g.f4583n;
            AbstractC5444k.m9025e(objArr);
            if (AbstractC5444k.m9023c(objArr[m2810i], entry.getValue())) {
                c1329g.m2814m(m2810i);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        this.f4595m.m2805d();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        this.f4595m.m2805d();
        return super.retainAll(collection);
    }
}

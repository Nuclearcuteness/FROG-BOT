package p059G6;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import p050F6.AbstractC1141j;
import p195W6.AbstractC5444k;

/* renamed from: G6.j */
/* loaded from: classes.dex */
public final class C1332j extends AbstractC1141j implements Serializable {

    /* renamed from: n */
    public static final C1332j f4597n;

    /* renamed from: m */
    public final C1329g f4598m;

    static {
        C1329g c1329g = C1329g.f4581z;
        f4597n = new C1332j(C1329g.f4581z);
    }

    public C1332j(C1329g c1329g) {
        AbstractC5444k.m9028h(c1329g, "backing");
        this.f4598m = c1329g;
    }

    @Override // p050F6.AbstractC1141j
    /* renamed from: a */
    public final int mo2248a() {
        return this.f4598m.f4590u;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f4598m.m2803a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        this.f4598m.m2805d();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f4598m.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f4598m.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f4598m.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        C1329g c1329g = this.f4598m;
        c1329g.getClass();
        return new C1327e(c1329g, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C1329g c1329g = this.f4598m;
        c1329g.m2805d();
        int m2810i = c1329g.m2810i(obj);
        if (m2810i < 0) {
            return false;
        }
        c1329g.m2814m(m2810i);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        this.f4598m.m2805d();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        this.f4598m.m2805d();
        return super.retainAll(collection);
    }

    public C1332j() {
        this(new C1329g());
    }
}

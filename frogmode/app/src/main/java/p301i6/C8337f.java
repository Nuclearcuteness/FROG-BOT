package p301i6;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: i6.f */
/* loaded from: classes3.dex */
public class C8337f extends AbstractMap {

    /* renamed from: m */
    public transient C8333d f35949m;

    /* renamed from: n */
    public transient C8357p f35950n;

    /* renamed from: o */
    public final transient Map f35951o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC8329b f35952p;

    public C8337f(AbstractC8329b abstractC8329b, Map map) {
        this.f35952p = abstractC8329b;
        this.f35951o = map;
    }

    /* renamed from: a */
    public final C8314M m13951a(Map.Entry entry) {
        Object key = entry.getKey();
        Collection collection = (Collection) entry.getValue();
        AbstractC8329b abstractC8329b = this.f35952p;
        abstractC8329b.getClass();
        List list = (List) collection;
        return new C8314M(key, list instanceof RandomAccess ? new C8345j(abstractC8329b, key, list, null) : new C8353n(abstractC8329b, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        AbstractC8329b abstractC8329b = this.f35952p;
        if (this.f35951o == abstractC8329b.f35929p) {
            abstractC8329b.m13945c();
            return;
        }
        C8335e c8335e = new C8335e(this);
        while (c8335e.hasNext()) {
            c8335e.next();
            c8335e.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f35951o;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C8333d c8333d = this.f35949m;
        if (c8333d != null) {
            return c8333d;
        }
        C8333d c8333d2 = new C8333d(this);
        this.f35949m = c8333d2;
        return c8333d2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f35951o.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f35951o;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        AbstractC8329b abstractC8329b = this.f35952p;
        abstractC8329b.getClass();
        List list = (List) collection;
        return list instanceof RandomAccess ? new C8345j(abstractC8329b, obj, list, null) : new C8353n(abstractC8329b, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f35951o.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        AbstractC8329b abstractC8329b = this.f35952p;
        Set set = abstractC8329b.f35990m;
        if (set != null) {
            return set;
        }
        Set mo13948f = abstractC8329b.mo13948f();
        abstractC8329b.f35990m = mo13948f;
        return mo13948f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f35951o.remove(obj);
        if (collection == null) {
            return null;
        }
        AbstractC8329b abstractC8329b = this.f35952p;
        Collection mo13947e = abstractC8329b.mo13947e();
        mo13947e.addAll(collection);
        abstractC8329b.f35930q -= collection.size();
        collection.clear();
        return mo13947e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f35951o.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f35951o.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C8357p c8357p = this.f35950n;
        if (c8357p != null) {
            return c8357p;
        }
        C8357p c8357p2 = new C8357p(this);
        this.f35950n = c8357p2;
        return c8357p2;
    }
}

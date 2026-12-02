package p301i6;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: i6.b */
/* loaded from: classes3.dex */
public abstract class AbstractC8329b extends AbstractC8359q implements Serializable {

    /* renamed from: p */
    public final transient Map f35929p;

    /* renamed from: q */
    public transient int f35930q;

    public AbstractC8329b(Map map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.f35929p = map;
    }

    @Override // p301i6.AbstractC8359q
    /* renamed from: a */
    public final Map mo13896a() {
        Map map = this.f35992o;
        if (map != null) {
            return map;
        }
        Map mo13946d = mo13946d();
        this.f35992o = mo13946d;
        return mo13946d;
    }

    /* renamed from: c */
    public final void m13945c() {
        Map map = this.f35929p;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f35930q = 0;
    }

    /* renamed from: d */
    public Map mo13946d() {
        return new C8337f(this, this.f35929p);
    }

    /* renamed from: e */
    public abstract Collection mo13947e();

    /* renamed from: f */
    public Set mo13948f() {
        return new C8339g(this, this.f35929p);
    }

    /* renamed from: g */
    public final boolean m13949g(Object obj, Object obj2) {
        Map map = this.f35929p;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f35930q++;
            return true;
        }
        Collection mo13947e = mo13947e();
        if (!mo13947e.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f35930q++;
        map.put(obj, mo13947e);
        return true;
    }
}

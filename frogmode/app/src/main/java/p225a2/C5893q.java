package p225a2;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p301i6.AbstractC8367u;
import p301i6.C8372w0;

/* renamed from: a2.q */
/* loaded from: classes3.dex */
public final class C5893q extends AbstractC8367u implements Map {

    /* renamed from: n */
    public final Map f23204n;

    public C5893q(Map map) {
        this.f23204n = map;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f23204n.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.f23204n.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Iterator it = ((C8372w0) entrySet()).iterator();
        it.getClass();
        if (obj == null) {
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(((Map.Entry) it.next()).getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return AbstractC8367u.m13985n(this.f23204n.entrySet(), new C5892p(0));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && AbstractC8367u.m13982k(obj, this);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.f23204n.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC8367u.m13988q(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.f23204n;
        return map.isEmpty() || (map.size() == 1 && map.containsKey(null));
    }

    @Override // p301i6.AbstractC8367u
    /* renamed from: j */
    public final Object mo9762j() {
        return this.f23204n;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return AbstractC8367u.m13985n(this.f23204n.keySet(), new C5892p(1));
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f23204n.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f23204n.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f23204n.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.f23204n;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f23204n.values();
    }
}

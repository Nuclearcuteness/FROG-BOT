package p050F6;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p005A4.C0158f;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p234b0.C6282c;
import p234b0.C6289j;
import p234b0.C6291l;
import p234b0.C6293n;

/* renamed from: F6.g */
/* loaded from: classes.dex */
public abstract class AbstractC1138g implements Map, InterfaceC5668a {
    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set entrySet = entrySet();
        if (entrySet.isEmpty()) {
            return false;
        }
        Iterator it = entrySet.iterator();
        while (it.hasNext()) {
            if (AbstractC5444k.m9023c(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new C6289j((C6282c) this);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (((C6282c) this).f25444n != map.size()) {
            return false;
        }
        Set<Map.Entry> entrySet = map.entrySet();
        if ((entrySet instanceof Collection) && entrySet.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : entrySet) {
            if (entry != null) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = get(key);
                if (AbstractC5444k.m9023c(value, obj2) && (obj2 != null || containsKey(key))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((C6282c) this).f25444n == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new C6291l((C6282c) this);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return ((C6282c) this).f25444n;
    }

    public final String toString() {
        return AbstractC1147p.m2306R0(entrySet(), ", ", "{", "}", 0, null, new C0158f(5, this), 24);
    }

    @Override // java.util.Map
    public final Collection values() {
        return new C6293n((C6282c) this);
    }
}

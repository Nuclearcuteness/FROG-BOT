package p304j$.util;

import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Map;
import p304j$.util.concurrent.C8555s;
import p304j$.util.concurrent.InterfaceC8556t;

/* renamed from: j$.util.f */
/* loaded from: classes2.dex */
public final class C8564f implements Map, Serializable, Map {
    private static final long serialVersionUID = 1978198479659022715L;

    /* renamed from: a */
    public final Map f36529a;

    /* renamed from: b */
    public final C8564f f36530b = this;

    /* renamed from: c */
    public transient Set f36531c;

    /* renamed from: d */
    public transient Set f36532d;

    /* renamed from: e */
    public transient Collection f36533e;

    public C8564f(Map map) {
        this.f36529a = (Map) Objects.requireNonNull(map);
    }

    @Override // java.util.Map
    public final int size() {
        int size;
        synchronized (this.f36530b) {
            size = this.f36529a.size();
        }
        return size;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        boolean isEmpty;
        synchronized (this.f36530b) {
            isEmpty = this.f36529a.isEmpty();
        }
        return isEmpty;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        boolean containsKey;
        synchronized (this.f36530b) {
            containsKey = this.f36529a.containsKey(obj);
        }
        return containsKey;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        boolean containsValue;
        synchronized (this.f36530b) {
            containsValue = this.f36529a.containsValue(obj);
        }
        return containsValue;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        synchronized (this.f36530b) {
            obj2 = this.f36529a.get(obj);
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        Object put;
        synchronized (this.f36530b) {
            put = this.f36529a.put(obj, obj2);
        }
        return put;
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        Object remove;
        synchronized (this.f36530b) {
            remove = this.f36529a.remove(obj);
        }
        return remove;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        synchronized (this.f36530b) {
            this.f36529a.putAll(map);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        synchronized (this.f36530b) {
            this.f36529a.clear();
        }
    }

    /* renamed from: a */
    public static Set m14455a(Set set, C8564f c8564f) {
        Constructor constructor = DesugarCollections.f36394e;
        if (constructor == null) {
            return Collections.synchronizedSet(set);
        }
        try {
            try {
                return (Set) constructor.newInstance(set, c8564f);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
                e = e3;
                throw new Error("Unable to instantiate a synchronized list.", e);
            }
        } catch (IllegalAccessException e8) {
            e = e8;
            throw new Error("Unable to instantiate a synchronized list.", e);
        } catch (InvocationTargetException e9) {
            e = e9;
            throw new Error("Unable to instantiate a synchronized list.", e);
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        Set set;
        synchronized (this.f36530b) {
            try {
                if (this.f36531c == null) {
                    this.f36531c = m14455a(this.f36529a.keySet(), this.f36530b);
                }
                set = this.f36531c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        Set set;
        synchronized (this.f36530b) {
            try {
                if (this.f36532d == null) {
                    this.f36532d = m14455a(this.f36529a.entrySet(), this.f36530b);
                }
                set = this.f36532d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // java.util.Map
    public final Collection values() {
        Collection collection;
        Collection collection2;
        synchronized (this.f36530b) {
            try {
                if (this.f36533e == null) {
                    Collection values = this.f36529a.values();
                    C8564f c8564f = this.f36530b;
                    Constructor constructor = DesugarCollections.f36393d;
                    if (constructor == null) {
                        collection2 = Collections.synchronizedCollection(values);
                    } else {
                        try {
                            collection2 = (Collection) constructor.newInstance(values, c8564f);
                        } catch (IllegalAccessException e3) {
                            e = e3;
                            throw new Error("Unable to instantiate a synchronized list.", e);
                        } catch (InstantiationException e8) {
                            e = e8;
                            throw new Error("Unable to instantiate a synchronized list.", e);
                        } catch (InvocationTargetException e9) {
                            e = e9;
                            throw new Error("Unable to instantiate a synchronized list.", e);
                        }
                    }
                    this.f36533e = collection2;
                }
                collection = this.f36533e;
            } finally {
            }
        }
        return collection;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        boolean equals;
        if (this == obj) {
            return true;
        }
        synchronized (this.f36530b) {
            equals = this.f36529a.equals(obj);
        }
        return equals;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int hashCode;
        synchronized (this.f36530b) {
            hashCode = this.f36529a.hashCode();
        }
        return hashCode;
    }

    public final String toString() {
        String obj;
        synchronized (this.f36530b) {
            obj = this.f36529a.toString();
        }
        return obj;
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final Object getOrDefault(Object obj, Object obj2) {
        synchronized (this.f36530b) {
            Map map = this.f36529a;
            if (map instanceof Map) {
                obj2 = ((Map) map).getOrDefault(obj, obj2);
            } else if (map instanceof ConcurrentMap) {
                Object obj3 = ((ConcurrentMap) map).get(obj);
                if (obj3 != null) {
                    obj2 = obj3;
                }
            } else {
                obj2 = Map.CC.$default$getOrDefault(map, obj, obj2);
            }
        }
        return obj2;
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final void forEach(BiConsumer biConsumer) {
        synchronized (this.f36530b) {
            Map.EL.forEach(this.f36529a, biConsumer);
        }
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final void replaceAll(BiFunction biFunction) {
        synchronized (this.f36530b) {
            java.util.Map map = this.f36529a;
            if (map instanceof Map) {
                ((Map) map).replaceAll(biFunction);
            } else if (map instanceof ConcurrentMap) {
                ConcurrentMap concurrentMap = (ConcurrentMap) map;
                Objects.requireNonNull(biFunction);
                C8555s c8555s = new C8555s(0, concurrentMap, biFunction);
                if (concurrentMap instanceof InterfaceC8556t) {
                    ((InterfaceC8556t) concurrentMap).forEach(c8555s);
                } else {
                    AbstractC8385a.m14048i(concurrentMap, c8555s);
                }
            } else {
                Map.CC.$default$replaceAll(map, biFunction);
            }
        }
    }

    @Override // java.util.Map, p304j$.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        Object putIfAbsent;
        synchronized (this.f36530b) {
            putIfAbsent = Map.EL.putIfAbsent(this.f36529a, obj, obj2);
        }
        return putIfAbsent;
    }

    @Override // java.util.Map, p304j$.util.Map
    public final boolean remove(Object obj, Object obj2) {
        boolean remove;
        synchronized (this.f36530b) {
            java.util.Map map = this.f36529a;
            remove = map instanceof Map ? ((Map) map).remove(obj, obj2) : Map.CC.$default$remove(map, obj, obj2);
        }
        return remove;
    }

    @Override // java.util.Map, p304j$.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        boolean replace;
        synchronized (this.f36530b) {
            java.util.Map map = this.f36529a;
            replace = map instanceof Map ? ((Map) map).replace(obj, obj2, obj3) : Map.CC.$default$replace(map, obj, obj2, obj3);
        }
        return replace;
    }

    @Override // java.util.Map, p304j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        Object replace;
        synchronized (this.f36530b) {
            java.util.Map map = this.f36529a;
            replace = map instanceof Map ? ((Map) map).replace(obj, obj2) : Map.CC.$default$replace(map, obj, obj2);
        }
        return replace;
    }

    @Override // java.util.Map, p304j$.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        Object computeIfAbsent;
        synchronized (this.f36530b) {
            computeIfAbsent = Map.EL.computeIfAbsent(this.f36529a, obj, function);
        }
        return computeIfAbsent;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0032, code lost:
    
        r5 = r3;
     */
    @Override // java.util.Map, p304j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        Object $default$computeIfPresent;
        synchronized (this.f36530b) {
            java.util.Map map = this.f36529a;
            if (map instanceof Map) {
                $default$computeIfPresent = ((Map) map).computeIfPresent(obj, biFunction);
            } else if (map instanceof ConcurrentMap) {
                ConcurrentMap concurrentMap = (ConcurrentMap) map;
                Objects.requireNonNull(biFunction);
                while (true) {
                    Object obj2 = concurrentMap.get(obj);
                    if (obj2 == null) {
                        $default$computeIfPresent = null;
                        break;
                    }
                    Object apply = biFunction.apply(obj, obj2);
                    if (apply == null) {
                        if (concurrentMap.remove(obj, obj2)) {
                            break;
                        }
                    } else if (concurrentMap.replace(obj, obj2, apply)) {
                        break;
                    }
                }
            } else {
                $default$computeIfPresent = Map.CC.$default$computeIfPresent(map, obj, biFunction);
            }
        }
        return $default$computeIfPresent;
    }

    @Override // java.util.Map, p304j$.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        Object compute;
        synchronized (this.f36530b) {
            java.util.Map map = this.f36529a;
            compute = map instanceof Map ? ((Map) map).compute(obj, biFunction) : map instanceof ConcurrentMap ? AbstractC8385a.m14047h((ConcurrentMap) map, obj, biFunction) : Map.CC.$default$compute(map, obj, biFunction);
        }
        return compute;
    }

    @Override // java.util.Map, p304j$.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        Object merge;
        synchronized (this.f36530b) {
            merge = Map.EL.merge(this.f36529a, obj, obj2, biFunction);
        }
        return merge;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        synchronized (this.f36530b) {
            objectOutputStream.defaultWriteObject();
        }
    }
}

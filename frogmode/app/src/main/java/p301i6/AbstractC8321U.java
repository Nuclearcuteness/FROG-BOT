package p301i6;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import p003A2.C0047P;
import p304j$.util.Map;

/* renamed from: i6.U */
/* loaded from: classes.dex */
public abstract class AbstractC8321U implements Map, Serializable, p304j$.util.Map {

    /* renamed from: m */
    public transient AbstractC8323W f35909m;

    /* renamed from: n */
    public transient AbstractC8323W f35910n;

    /* renamed from: o */
    public transient AbstractC8313L f35911o;

    /* renamed from: a */
    public static AbstractC8321U m13932a(Map map) {
        if ((map instanceof AbstractC8321U) && !(map instanceof SortedMap)) {
            AbstractC8321U abstractC8321U = (AbstractC8321U) map;
            if (!abstractC8321U.mo13936g()) {
                return abstractC8321U;
            }
        }
        Set entrySet = map.entrySet();
        C0047P c0047p = new C0047P(entrySet instanceof Collection ? entrySet.size() : 4, 11);
        c0047p.mo97D(entrySet);
        return c0047p.mo105b();
    }

    /* renamed from: c */
    public abstract AbstractC8323W mo13933c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    /* renamed from: d */
    public abstract AbstractC8323W mo13934d();

    /* renamed from: e */
    public abstract AbstractC8313L mo13901e();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC8367u.m13982k(obj, this);
    }

    @Override // java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public AbstractC8323W entrySet() {
        AbstractC8323W abstractC8323W = this.f35909m;
        if (abstractC8323W != null) {
            return abstractC8323W;
        }
        AbstractC8323W mo13933c = mo13933c();
        this.f35909m = mo13933c;
        return mo13933c;
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    /* renamed from: g */
    public abstract boolean mo13936g();

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC8323W keySet() {
        AbstractC8323W abstractC8323W = this.f35910n;
        if (abstractC8323W != null) {
            return abstractC8323W;
        }
        AbstractC8323W mo13934d = mo13934d();
        this.f35910n = mo13934d;
        return mo13934d;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC8367u.m13988q(entrySet());
    }

    @Override // java.util.Map
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC8313L values() {
        AbstractC8313L abstractC8313L = this.f35911o;
        if (abstractC8313L != null) {
            return abstractC8313L;
        }
        AbstractC8313L mo13901e = mo13901e();
        this.f35911o = mo13901e;
        return mo13901e;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ boolean remove(Object obj, Object obj2) {
        return Map.CC.$default$remove(this, obj, obj2);
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object replace(Object obj, Object obj2) {
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.CC.$default$replaceAll(this, biFunction);
    }

    public final String toString() {
        return AbstractC8367u.m13973E(this);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }
}

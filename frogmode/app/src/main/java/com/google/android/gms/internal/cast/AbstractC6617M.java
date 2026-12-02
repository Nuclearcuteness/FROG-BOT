package com.google.android.gms.internal.cast;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import p244c1.AbstractC6463r;
import p304j$.util.Map;
import p349o.AbstractC10303E;

/* renamed from: com.google.android.gms.internal.cast.M */
/* loaded from: classes.dex */
public abstract class AbstractC6617M implements Map, Serializable, p304j$.util.Map {

    /* renamed from: m */
    public transient C6640S f26855m;

    /* renamed from: n */
    public transient C6648U f26856n;

    /* renamed from: o */
    public transient C6652V f26857o;

    /* renamed from: a */
    public abstract C6652V mo11862a();

    /* renamed from: c */
    public abstract C6640S mo11863c();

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
        C6652V c6652v = this.f26857o;
        if (c6652v == null) {
            c6652v = mo11862a();
            this.f26857o = c6652v;
        }
        return c6652v.contains(obj);
    }

    /* renamed from: d */
    public abstract C6648U mo11864d();

    @Override // java.util.Map
    public final Set entrySet() {
        C6640S c6640s = this.f26855m;
        if (c6640s != null) {
            return c6640s;
        }
        C6640S mo11863c = mo11863c();
        this.f26855m = mo11863c;
        return mo11863c;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof java.util.Map) {
            return entrySet().equals(((java.util.Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        C6640S c6640s = this.f26855m;
        if (c6640s == null) {
            c6640s = mo11863c();
            this.f26855m = c6640s;
        }
        return AbstractC6463r.m11180N(c6640s);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((C6656W) this).size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        C6648U c6648u = this.f26856n;
        if (c6648u != null) {
            return c6648u;
        }
        C6648U mo11864d = mo11864d();
        this.f26856n = mo11864d;
        return mo11864d;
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
        int size = ((C6656W) this).size();
        if (size < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(size, "size cannot be negative but was: "));
        }
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        Iterator it = ((C6640S) entrySet()).iterator();
        boolean z8 = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!z8) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z8 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C6652V c6652v = this.f26857o;
        if (c6652v != null) {
            return c6652v;
        }
        C6652V mo11862a = mo11862a();
        this.f26857o = mo11862a;
        return mo11862a;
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

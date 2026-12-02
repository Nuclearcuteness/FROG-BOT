package p423w7;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import p050F6.AbstractC1147p;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p304j$.util.Map;
import p420w4.C11826u;

/* renamed from: w7.z */
/* loaded from: classes.dex */
public final class C11869z extends AbstractC11857n implements Map<String, AbstractC11857n>, InterfaceC5668a, p304j$.util.Map {
    public static final C11868y Companion = new C11868y();

    /* renamed from: m */
    public final Map f50184m;

    public C11869z(Map map) {
        AbstractC5444k.m9028h(map, "content");
        this.f50184m = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* bridge */ /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* bridge */ /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* bridge */ /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "key");
        return this.f50184m.containsKey(str);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof AbstractC11857n)) {
            return false;
        }
        AbstractC11857n abstractC11857n = (AbstractC11857n) obj;
        AbstractC5444k.m9028h(abstractC11857n, "value");
        return this.f50184m.containsValue(abstractC11857n);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, AbstractC11857n>> entrySet() {
        return this.f50184m.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC5444k.m9023c(this.f50184m, obj);
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.Map
    public final AbstractC11857n get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "key");
        return (AbstractC11857n) this.f50184m.get(str);
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return Map.CC.$default$getOrDefault(this, obj, obj2);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f50184m.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f50184m.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.f50184m.keySet();
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* bridge */ /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC11857n put(String str, AbstractC11857n abstractC11857n) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map<? extends String, ? extends AbstractC11857n> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* bridge */ /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final AbstractC11857n remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* bridge */ /* synthetic */ Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f50184m.size();
    }

    public final String toString() {
        return AbstractC1147p.m2306R0(this.f50184m.entrySet(), ",", "{", "}", 0, null, new C11826u(7), 24);
    }

    @Override // java.util.Map
    public final Collection<AbstractC11857n> values() {
        return this.f50184m.values();
    }

    @Override // java.util.Map, p304j$.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

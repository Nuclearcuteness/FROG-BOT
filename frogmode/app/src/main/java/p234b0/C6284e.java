package p234b0;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5672e;
import p214Z.InterfaceC5782c;
import p252d0.C6817a;
import p252d0.C6818b;
import p304j$.util.Map;

/* renamed from: b0.e */
/* loaded from: classes.dex */
public class C6284e extends AbstractMap implements InterfaceC5782c, Map, java.util.Map, InterfaceC5672e {

    /* renamed from: m */
    public C6282c f25448m;

    /* renamed from: n */
    public C6818b f25449n = new C6818b();

    /* renamed from: o */
    public C6294o f25450o;

    /* renamed from: p */
    public Object f25451p;

    /* renamed from: q */
    public int f25452q;

    /* renamed from: r */
    public int f25453r;

    public C6284e(C6282c c6282c) {
        this.f25448m = c6282c;
        this.f25450o = c6282c.f25443m;
        c6282c.getClass();
        this.f25453r = c6282c.f25444n;
    }

    @Override // p214Z.InterfaceC5782c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C6282c mo9607b() {
        C6294o c6294o = this.f25450o;
        C6282c c6282c = this.f25448m;
        if (c6294o != c6282c.f25443m) {
            this.f25449n = new C6818b();
            c6282c = new C6282c(this.f25450o, this.f25453r);
        }
        this.f25448m = c6282c;
        return c6282c;
    }

    /* renamed from: c */
    public final void m10844c(int i8) {
        this.f25453r = i8;
        this.f25452q++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f25450o = C6294o.f25464e;
        m10844c(0);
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

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f25450o.m10850d(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C6286g(0, this);
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f25450o.m10853g(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return Map.CC.$default$getOrDefault(this, obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new C6286g(1, this);
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f25451p = null;
        this.f25450o = this.f25450o.m10857l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f25451p;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(java.util.Map map) {
        C6282c c6282c = null;
        C6282c c6282c2 = map instanceof C6282c ? (C6282c) map : null;
        if (c6282c2 == null) {
            C6284e c6284e = map instanceof C6284e ? (C6284e) map : null;
            if (c6284e != null) {
                c6282c = c6284e.mo9607b();
            }
        } else {
            c6282c = c6282c2;
        }
        if (c6282c == null) {
            super.putAll(map);
            return;
        }
        C6817a c6817a = new C6817a();
        c6817a.f27294a = 0;
        int i8 = this.f25453r;
        C6294o c6294o = this.f25450o;
        C6294o c6294o2 = c6282c.f25443m;
        AbstractC5444k.m9026f(c6294o2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f25450o = c6294o.m10858m(c6294o2, 0, c6817a, this);
        int i9 = (c6282c.f25444n + i8) - c6817a.f27294a;
        if (i8 != i9) {
            m10844c(i9);
        }
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.Map, p304j$.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i8 = this.f25453r;
        C6294o m10860o = this.f25450o.m10860o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (m10860o == null) {
            m10860o = C6294o.f25464e;
        }
        this.f25450o = m10860o;
        return i8 != this.f25453r;
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object replace(Object obj, Object obj2) {
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f25453r;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new C6288i(this);
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f25451p = null;
        C6294o m10859n = this.f25450o.m10859n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (m10859n == null) {
            m10859n = C6294o.f25464e;
        }
        this.f25450o = m10859n;
        return this.f25451p;
    }
}

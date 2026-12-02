package p384s;

import androidx.datastore.preferences.protobuf.C6139f0;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import p195W6.AbstractC5444k;
import p304j$.util.Map;

/* renamed from: s.e */
/* loaded from: classes.dex */
public final class C10825e extends C10817H implements Map, p304j$.util.Map {

    /* renamed from: p */
    public C6139f0 f46044p;

    /* renamed from: q */
    public C10822b f46045q;

    /* renamed from: r */
    public C10824d f46046r;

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
    public final Set entrySet() {
        C6139f0 c6139f0 = this.f46044p;
        if (c6139f0 != null) {
            return c6139f0;
        }
        C6139f0 c6139f02 = new C6139f0(1, this);
        this.f46044p = c6139f02;
        return c6139f02;
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    /* renamed from: j */
    public final boolean m17386j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public final boolean m17387k(Collection collection) {
        int i8 = this.f46025o;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i8 != this.f46025o;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C10822b c10822b = this.f46045q;
        if (c10822b != null) {
            return c10822b;
        }
        C10822b c10822b2 = new C10822b(this);
        this.f46045q = c10822b2;
        return c10822b2;
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        int size = map.size() + this.f46025o;
        int i8 = this.f46025o;
        int[] iArr = this.f46023m;
        if (iArr.length < size) {
            int[] copyOf = Arrays.copyOf(iArr, size);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f46023m = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f46024n, size * 2);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f46024n = copyOf2;
        }
        if (this.f46025o != i8) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.Map
    public final Collection values() {
        C10824d c10824d = this.f46046r;
        if (c10824d != null) {
            return c10824d;
        }
        C10824d c10824d2 = new C10824d(this);
        this.f46046r = c10824d2;
        return c10824d2;
    }
}

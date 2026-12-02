package p261e0;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import p188W.AbstractC5148m0;
import p188W.InterfaceC5119X0;
import p188W.InterfaceC5142j0;
import p214Z.InterfaceC5782c;
import p234b0.C6282c;
import p234b0.C6284e;
import p234b0.C6294o;
import p304j$.util.Map;

/* renamed from: e0.e */
/* loaded from: classes.dex */
public final class C6932e extends C6282c implements InterfaceC5142j0, Map {

    /* renamed from: p */
    public static final C6932e f27770p = new C6932e(C6294o.f25464e, 0);

    @Override // p234b0.C6282c
    /* renamed from: a */
    public final C6284e builder() {
        C6931d c6931d = new C6931d(this);
        c6931d.f27769s = this;
        return c6931d;
    }

    @Override // p234b0.C6282c, p214Z.InterfaceC5783d
    public final InterfaceC5782c builder() {
        C6931d c6931d = new C6931d(this);
        c6931d.f27769s = this;
        return c6931d;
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

    @Override // p234b0.C6282c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC5148m0) {
            return super.containsKey((AbstractC5148m0) obj);
        }
        return false;
    }

    @Override // p050F6.AbstractC1138g, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC5119X0) {
            return super.containsValue((InterfaceC5119X0) obj);
        }
        return false;
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // p234b0.C6282c, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC5148m0) {
            return (InterfaceC5119X0) super.get((AbstractC5148m0) obj);
        }
        return null;
    }

    @Override // java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC5148m0) ? obj2 : (InterfaceC5119X0) Map.CC.$default$getOrDefault(this, (AbstractC5148m0) obj, (InterfaceC5119X0) obj2);
    }

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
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

    @Override // java.util.Map, p304j$.util.Map
    public final /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }
}

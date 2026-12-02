package p261e0;

import p188W.AbstractC5148m0;
import p188W.InterfaceC5119X0;
import p234b0.C6284e;
import p234b0.C6294o;
import p252d0.C6818b;
import p304j$.util.Map;

/* renamed from: e0.d */
/* loaded from: classes.dex */
public final class C6931d extends C6284e {

    /* renamed from: s */
    public C6932e f27769s;

    @Override // p234b0.C6284e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC5148m0) {
            return super.containsKey((AbstractC5148m0) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC5119X0) {
            return super.containsValue((InterfaceC5119X0) obj);
        }
        return false;
    }

    @Override // p234b0.C6284e, p214Z.InterfaceC5782c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final C6932e mo9607b() {
        C6294o c6294o = this.f25450o;
        C6932e c6932e = this.f27769s;
        if (c6294o != c6932e.f25443m) {
            this.f25449n = new C6818b();
            c6932e = new C6932e(this.f25450o, this.f25453r);
        }
        this.f27769s = c6932e;
        return c6932e;
    }

    @Override // p234b0.C6284e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC5148m0) {
            return (InterfaceC5119X0) super.get((AbstractC5148m0) obj);
        }
        return null;
    }

    @Override // p234b0.C6284e, java.util.Map, p304j$.util.Map, java.util.HashMap
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC5148m0) ? obj2 : (InterfaceC5119X0) Map.CC.$default$getOrDefault(this, (AbstractC5148m0) obj, (InterfaceC5119X0) obj2);
    }

    @Override // p234b0.C6284e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC5148m0) {
            return (InterfaceC5119X0) super.remove((AbstractC5148m0) obj);
        }
        return null;
    }
}

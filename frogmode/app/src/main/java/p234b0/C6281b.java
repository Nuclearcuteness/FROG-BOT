package p234b0;

import java.util.NoSuchElementException;
import p050F6.C1150s;
import p204X6.InterfaceC5671d;

/* renamed from: b0.b */
/* loaded from: classes3.dex */
public final class C6281b extends C6280a implements InterfaceC5671d {

    /* renamed from: o */
    public final C1150s f25440o;

    /* renamed from: p */
    public Object f25441p;

    public C6281b(C1150s c1150s, Object obj, Object obj2) {
        super(obj, obj2);
        this.f25440o = c1150s;
        this.f25441p = obj2;
    }

    @Override // p234b0.C6280a, java.util.Map.Entry
    public final Object getValue() {
        return this.f25441p;
    }

    @Override // p234b0.C6280a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f25441p;
        this.f25441p = obj;
        C6285f c6285f = (C6285f) this.f25440o.f3955n;
        C6284e c6284e = c6285f.f25454p;
        Object obj3 = this.f25438m;
        if (!c6284e.containsKey(obj3)) {
            return obj2;
        }
        boolean z8 = c6285f.f25447o;
        if (!z8) {
            c6284e.put(obj3, obj);
        } else {
            if (!z8) {
                throw new NoSuchElementException();
            }
            AbstractC6295p abstractC6295p = c6285f.f25445m[c6285f.f25446n];
            Object obj4 = abstractC6295p.f25469m[abstractC6295p.f25471o];
            c6284e.put(obj3, obj);
            c6285f.m10845d(obj4 != null ? obj4.hashCode() : 0, c6284e.f25450o, obj4, 0);
        }
        c6285f.f25457s = c6284e.f25452q;
        return obj2;
    }
}

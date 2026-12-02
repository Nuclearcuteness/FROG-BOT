package p301i6;

import java.util.Map;
import p241b7.AbstractC6437i;

/* renamed from: i6.x */
/* loaded from: classes3.dex */
public final class C8373x extends AbstractC8355o {

    /* renamed from: m */
    public final Object f36026m;

    /* renamed from: n */
    public int f36027n;

    /* renamed from: o */
    public final /* synthetic */ C8375y f36028o;

    public C8373x(C8375y c8375y, int i8) {
        this.f36028o = c8375y;
        Object obj = C8375y.f36029v;
        this.f36026m = c8375y.m14008k()[i8];
        this.f36027n = i8;
    }

    /* renamed from: a */
    public final void m13998a() {
        int i8 = this.f36027n;
        Object obj = this.f36026m;
        C8375y c8375y = this.f36028o;
        if (i8 != -1 && i8 < c8375y.size()) {
            if (AbstractC6437i.m11012B(obj, c8375y.m14008k()[this.f36027n])) {
                return;
            }
        }
        Object obj2 = C8375y.f36029v;
        this.f36027n = c8375y.m14003f(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f36026m;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C8375y c8375y = this.f36028o;
        Map m14001d = c8375y.m14001d();
        if (m14001d != null) {
            return m14001d.get(this.f36026m);
        }
        m13998a();
        int i8 = this.f36027n;
        if (i8 == -1) {
            return null;
        }
        return c8375y.m14009l()[i8];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C8375y c8375y = this.f36028o;
        Map m14001d = c8375y.m14001d();
        Object obj2 = this.f36026m;
        if (m14001d != null) {
            return m14001d.put(obj2, obj);
        }
        m13998a();
        int i8 = this.f36027n;
        if (i8 == -1) {
            c8375y.put(obj2, obj);
            return null;
        }
        Object obj3 = c8375y.m14009l()[i8];
        c8375y.m14009l()[this.f36027n] = obj;
        return obj3;
    }
}

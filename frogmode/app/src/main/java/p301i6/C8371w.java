package p301i6;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import p241b7.AbstractC6437i;
import p304j$.util.Objects;

/* renamed from: i6.w */
/* loaded from: classes3.dex */
public final class C8371w extends AbstractSet {

    /* renamed from: m */
    public final /* synthetic */ int f36022m;

    /* renamed from: n */
    public final /* synthetic */ C8375y f36023n;

    public /* synthetic */ C8371w(C8375y c8375y, int i8) {
        this.f36022m = i8;
        this.f36023n = c8375y;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f36022m) {
            case 0:
                this.f36023n.clear();
                break;
            default:
                this.f36023n.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f36022m) {
            case 0:
                C8375y c8375y = this.f36023n;
                Map m14001d = c8375y.m14001d();
                if (m14001d != null) {
                    return m14001d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int m14003f = c8375y.m14003f(entry.getKey());
                    if (m14003f != -1 && AbstractC6437i.m11012B(c8375y.m14009l()[m14003f], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f36023n.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f36022m) {
            case 0:
                C8375y c8375y = this.f36023n;
                Map m14001d = c8375y.m14001d();
                return m14001d != null ? m14001d.entrySet().iterator() : new C8369v(c8375y, 1);
            default:
                C8375y c8375y2 = this.f36023n;
                Map m14001d2 = c8375y2.m14001d();
                return m14001d2 != null ? m14001d2.keySet().iterator() : new C8369v(c8375y2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f36022m) {
            case 0:
                C8375y c8375y = this.f36023n;
                Map m14001d = c8375y.m14001d();
                if (m14001d != null) {
                    return m14001d.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c8375y.m14005h()) {
                        int m14002e = c8375y.m14002e();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c8375y.f36030m;
                        Objects.requireNonNull(obj2);
                        int m13995x = AbstractC8367u.m13995x(key, value, m14002e, obj2, c8375y.m14007j(), c8375y.m14008k(), c8375y.m14009l());
                        if (m13995x != -1) {
                            c8375y.m14004g(m13995x, m14002e);
                            c8375y.f36035r--;
                            c8375y.f36034q += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C8375y c8375y2 = this.f36023n;
                Map m14001d2 = c8375y2.m14001d();
                return m14001d2 != null ? m14001d2.keySet().remove(obj) : c8375y2.m14006i(obj) != C8375y.f36029v;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f36022m) {
        }
        return this.f36023n.size();
    }
}

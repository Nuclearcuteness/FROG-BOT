package p059G6;

import java.util.ConcurrentModificationException;
import java.util.Map;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5671d;

/* renamed from: G6.f */
/* loaded from: classes.dex */
public final class C1328f implements Map.Entry, InterfaceC5671d {

    /* renamed from: m */
    public final C1329g f4578m;

    /* renamed from: n */
    public final int f4579n;

    /* renamed from: o */
    public final int f4580o;

    public C1328f(C1329g c1329g, int i8) {
        AbstractC5444k.m9028h(c1329g, "map");
        this.f4578m = c1329g;
        this.f4579n = i8;
        this.f4580o = c1329g.f4589t;
    }

    /* renamed from: a */
    public final void m2802a() {
        if (this.f4578m.f4589t != this.f4580o) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return AbstractC5444k.m9023c(entry.getKey(), getKey()) && AbstractC5444k.m9023c(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        m2802a();
        return this.f4578m.f4582m[this.f4579n];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        m2802a();
        Object[] objArr = this.f4578m.f4583n;
        AbstractC5444k.m9025e(objArr);
        return objArr[this.f4579n];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        m2802a();
        C1329g c1329g = this.f4578m;
        c1329g.m2805d();
        Object[] objArr = c1329g.f4583n;
        if (objArr == null) {
            int length = c1329g.f4582m.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            c1329g.f4583n = objArr;
        }
        int i8 = this.f4579n;
        Object obj2 = objArr[i8];
        objArr[i8] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}

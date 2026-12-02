package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.d0 */
/* loaded from: classes3.dex */
public final class C6135d0 implements Map.Entry, Comparable {

    /* renamed from: m */
    public final Comparable f24680m;

    /* renamed from: n */
    public Object f24681n;

    /* renamed from: o */
    public final /* synthetic */ C6133c0 f24682o;

    public C6135d0(C6133c0 c6133c0, Map.Entry entry) {
        this(c6133c0, (Comparable) entry.getKey(), entry.getValue());
    }

    /* renamed from: a */
    public final Comparable m10417a() {
        return this.f24680m;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f24680m.compareTo(((C6135d0) obj).f24680m);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f24680m;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f24681n;
                    Object value = entry.getValue();
                    if (obj2 == null ? value == null : obj2.equals(value)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f24680m;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f24681n;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f24680m;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f24681n;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f24682o.m10411c();
        Object obj2 = this.f24681n;
        this.f24681n = obj;
        return obj2;
    }

    public final String toString() {
        return this.f24680m + "=" + this.f24681n;
    }

    public C6135d0(C6133c0 c6133c0, Comparable comparable, Object obj) {
        this.f24682o = c6133c0;
        this.f24680m = comparable;
        this.f24681n = obj;
    }
}

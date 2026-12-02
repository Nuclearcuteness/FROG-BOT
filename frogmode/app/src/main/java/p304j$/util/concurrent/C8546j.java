package p304j$.util.concurrent;

import java.util.Map;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.concurrent.j */
/* loaded from: classes2.dex */
public final class C8546j implements Map.Entry {

    /* renamed from: a */
    public final Object f36483a;

    /* renamed from: b */
    public Object f36484b;

    /* renamed from: c */
    public final ConcurrentHashMap f36485c;

    public C8546j(Object obj, Object obj2, ConcurrentHashMap concurrentHashMap) {
        this.f36483a = obj;
        this.f36484b = obj2;
        this.f36485c = concurrentHashMap;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f36483a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f36484b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f36483a.hashCode() ^ this.f36484b.hashCode();
    }

    public final String toString() {
        return AbstractC8385a.m14037W(this.f36483a, this.f36484b);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        Object obj2 = this.f36483a;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f36484b;
        return value == obj3 || value.equals(obj3);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        obj.getClass();
        Object obj2 = this.f36484b;
        this.f36484b = obj;
        this.f36485c.put(this.f36483a, obj);
        return obj2;
    }
}

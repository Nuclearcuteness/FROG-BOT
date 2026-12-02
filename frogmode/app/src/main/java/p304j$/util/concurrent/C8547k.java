package p304j$.util.concurrent;

import java.util.Map;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.concurrent.k */
/* loaded from: classes2.dex */
public class C8547k implements Map.Entry {

    /* renamed from: a */
    public final int f36486a;

    /* renamed from: b */
    public final Object f36487b;

    /* renamed from: c */
    public volatile Object f36488c;

    /* renamed from: d */
    public volatile C8547k f36489d;

    public C8547k(int i8, Object obj, Object obj2) {
        this.f36486a = i8;
        this.f36487b = obj;
        this.f36488c = obj2;
    }

    public C8547k(int i8, Object obj, Object obj2, C8547k c8547k) {
        this(i8, obj, obj2);
        this.f36489d = c8547k;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f36487b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f36488c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f36487b.hashCode() ^ this.f36488c.hashCode();
    }

    public final String toString() {
        return AbstractC8385a.m14037W(this.f36487b, this.f36488c);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        Object obj2 = this.f36487b;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f36488c;
        return value == obj3 || value.equals(obj3);
    }

    /* renamed from: a */
    public C8547k mo14436a(Object obj, int i8) {
        Object obj2;
        C8547k c8547k = this;
        do {
            if (c8547k.f36486a == i8 && ((obj2 = c8547k.f36487b) == obj || (obj2 != null && obj.equals(obj2)))) {
                return c8547k;
            }
            c8547k = c8547k.f36489d;
        } while (c8547k != null);
        return null;
    }
}

package p234b0;

import java.util.Map;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: b0.a */
/* loaded from: classes.dex */
public class C6280a implements Map.Entry, InterfaceC5668a {

    /* renamed from: m */
    public final Object f25438m;

    /* renamed from: n */
    public final Object f25439n;

    public C6280a(Object obj, Object obj2) {
        this.f25438m = obj;
        this.f25439n = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && AbstractC5444k.m9023c(entry.getKey(), this.f25438m) && AbstractC5444k.m9023c(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f25438m;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f25439n;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f25438m;
        int hashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f25438m);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}

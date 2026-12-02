package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.datastore.preferences.protobuf.L */
/* loaded from: classes.dex */
public final class C6114L extends LinkedHashMap {

    /* renamed from: n */
    public static final C6114L f24633n;

    /* renamed from: m */
    public boolean f24634m = true;

    static {
        C6114L c6114l = new C6114L();
        f24633n = c6114l;
        c6114l.f24634m = false;
    }

    /* renamed from: a */
    public final void m10324a() {
        if (!this.f24634m) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: c */
    public final C6114L m10325c() {
        if (isEmpty()) {
            return new C6114L();
        }
        C6114L c6114l = new C6114L(this);
        c6114l.f24634m = true;
        return c6114l;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m10324a();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x005d A[RETURN] */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z8;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this != map) {
                if (size() == map.size()) {
                    for (Map.Entry entry : entrySet()) {
                        if (map.containsKey(entry.getKey())) {
                            Object value = entry.getValue();
                            Object obj2 = map.get(entry.getKey());
                            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                            }
                        }
                    }
                }
                z8 = false;
                if (!z8) {
                    return true;
                }
            }
            z8 = true;
            if (!z8) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i8 = 0;
        for (Map.Entry entry : entrySet()) {
            Object key = entry.getKey();
            if (key instanceof byte[]) {
                byte[] bArr = (byte[]) key;
                Charset charset = AbstractC6103A.f24613a;
                hashCode = bArr.length;
                for (byte b8 : bArr) {
                    hashCode = (hashCode * 31) + b8;
                }
                if (hashCode == 0) {
                    hashCode = 1;
                }
            } else {
                hashCode = key.hashCode();
            }
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr2 = (byte[]) value;
                Charset charset2 = AbstractC6103A.f24613a;
                hashCode2 = bArr2.length;
                for (byte b9 : bArr2) {
                    hashCode2 = (hashCode2 * 31) + b9;
                }
                if (hashCode2 == 0) {
                    hashCode2 = 1;
                }
            } else {
                hashCode2 = value.hashCode();
            }
            i8 += hashCode ^ hashCode2;
        }
        return i8;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m10324a();
        Charset charset = AbstractC6103A.f24613a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m10324a();
        for (Object obj : map.keySet()) {
            Charset charset = AbstractC6103A.f24613a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m10324a();
        return super.remove(obj);
    }
}

package p236b2;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p095L.C2770w;

/* renamed from: b2.r */
/* loaded from: classes3.dex */
public final class C6332r {

    /* renamed from: c */
    public static final C6332r f25574c = new C6332r(Collections.EMPTY_MAP);

    /* renamed from: a */
    public int f25575a;

    /* renamed from: b */
    public final Map f25576b;

    public C6332r(Map map) {
        this.f25576b = Collections.unmodifiableMap(map);
    }

    /* renamed from: c */
    public static boolean m10910c(Map map, Map map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!Arrays.equals((byte[]) entry.getValue(), (byte[]) map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public final C6332r m10911a(C2770w c2770w) {
        byte[] bArr;
        Map map = this.f25576b;
        HashMap hashMap = new HashMap(map);
        List unmodifiableList = Collections.unmodifiableList(new ArrayList((ArrayList) c2770w.f9799o));
        for (int i8 = 0; i8 < unmodifiableList.size(); i8++) {
            hashMap.remove(unmodifiableList.get(i8));
        }
        HashMap hashMap2 = new HashMap((HashMap) c2770w.f9798n);
        for (Map.Entry entry : hashMap2.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr2 = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr2, bArr2.length));
            }
        }
        for (Map.Entry entry2 : Collections.unmodifiableMap(hashMap2).entrySet()) {
            String str = (String) entry2.getKey();
            Object value2 = entry2.getValue();
            if (value2 instanceof Long) {
                bArr = ByteBuffer.allocate(8).putLong(((Long) value2).longValue()).array();
            } else if (value2 instanceof String) {
                bArr = ((String) value2).getBytes(StandardCharsets.UTF_8);
            } else {
                if (!(value2 instanceof byte[])) {
                    throw new IllegalArgumentException();
                }
                bArr = (byte[]) value2;
            }
            hashMap.put(str, bArr);
        }
        return m10910c(map, hashMap) ? this : new C6332r(hashMap);
    }

    /* renamed from: b */
    public final Set m10912b() {
        return this.f25576b.entrySet();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6332r.class != obj.getClass()) {
            return false;
        }
        return m10910c(this.f25576b, ((C6332r) obj).f25576b);
    }

    public final int hashCode() {
        if (this.f25575a == 0) {
            int i8 = 0;
            for (Map.Entry entry : this.f25576b.entrySet()) {
                i8 += Arrays.hashCode((byte[]) entry.getValue()) ^ ((String) entry.getKey()).hashCode();
            }
            this.f25575a = i8;
        }
        return this.f25575a;
    }
}

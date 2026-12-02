package p304j$.time.format;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.format.B */
/* loaded from: classes2.dex */
public final class C8429B {

    /* renamed from: a */
    public final Map f36165a;

    /* renamed from: b */
    public final HashMap f36166b;

    public C8429B(Map map) {
        this.f36165a = map;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                String str = (String) entry2.getValue();
                String str2 = (String) entry2.getValue();
                Long l8 = (Long) entry2.getKey();
                ConcurrentHashMap concurrentHashMap = C8430C.f36167a;
                hashMap2.put(str, new AbstractMap.SimpleImmutableEntry(str2, l8));
            }
            ArrayList arrayList2 = new ArrayList(hashMap2.values());
            Collections.sort(arrayList2, C8430C.f36168b);
            hashMap.put((TextStyle) entry.getKey(), arrayList2);
            arrayList.addAll(arrayList2);
            hashMap.put(null, arrayList);
        }
        Collections.sort(arrayList, C8430C.f36168b);
        this.f36166b = hashMap;
    }

    /* renamed from: a */
    public final String m14270a(long j8, TextStyle textStyle) {
        Map map = (Map) this.f36165a.get(textStyle);
        if (map != null) {
            return (String) map.get(Long.valueOf(j8));
        }
        return null;
    }
}

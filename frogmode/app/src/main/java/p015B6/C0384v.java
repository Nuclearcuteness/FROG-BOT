package p015B6;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: B6.v */
/* loaded from: classes3.dex */
public final class C0384v {

    /* renamed from: a */
    public final int f1308a;

    /* renamed from: b */
    public final LinkedHashMap f1309b = new LinkedHashMap();

    public C0384v(int i8) {
        this.f1308a = i8;
    }

    /* renamed from: a */
    public final void m925a(Object obj, Object obj2) {
        Object obj3;
        LinkedHashMap linkedHashMap = this.f1309b;
        linkedHashMap.put(obj, new C0363a(obj2));
        while (linkedHashMap.size() > this.f1308a) {
            Iterator it = linkedHashMap.entrySet().iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    long j8 = ((C0363a) ((Map.Entry) next).getValue()).f1245b;
                    do {
                        Object next2 = it.next();
                        long j9 = ((C0363a) ((Map.Entry) next2).getValue()).f1245b;
                        if (j8 > j9) {
                            next = next2;
                            j8 = j9;
                        }
                    } while (it.hasNext());
                }
                obj3 = next;
            } else {
                obj3 = null;
            }
            Map.Entry entry = (Map.Entry) obj3;
            if (entry != null) {
                linkedHashMap.remove(entry.getKey());
            }
        }
    }
}

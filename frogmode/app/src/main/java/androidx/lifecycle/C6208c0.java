package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: androidx.lifecycle.c0 */
/* loaded from: classes.dex */
public final class C6208c0 {

    /* renamed from: a */
    public final LinkedHashMap f24860a = new LinkedHashMap();

    /* renamed from: a */
    public final void m10594a() {
        LinkedHashMap linkedHashMap = this.f24860a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((AbstractC6201Y) it.next()).m10590b();
        }
        linkedHashMap.clear();
    }
}

package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b */
/* loaded from: classes3.dex */
public final class C6205b {

    /* renamed from: a */
    public final HashMap f24856a = new HashMap();

    /* renamed from: b */
    public final HashMap f24857b;

    public C6205b(HashMap hashMap) {
        this.f24857b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EnumC6222o enumC6222o = (EnumC6222o) entry.getValue();
            List list = (List) this.f24856a.get(enumC6222o);
            if (list == null) {
                list = new ArrayList();
                this.f24856a.put(enumC6222o, list);
            }
            list.add((C6207c) entry.getKey());
        }
    }

    /* renamed from: a */
    public static void m10593a(List list, InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o, InterfaceC6229v interfaceC6229v) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C6207c c6207c = (C6207c) list.get(size);
                c6207c.getClass();
                try {
                    int i8 = c6207c.f24858a;
                    Method method = c6207c.f24859b;
                    if (i8 == 0) {
                        method.invoke(interfaceC6229v, null);
                    } else if (i8 == 1) {
                        method.invoke(interfaceC6229v, interfaceC6230w);
                    } else if (i8 == 2) {
                        method.invoke(interfaceC6229v, interfaceC6230w, enumC6222o);
                    }
                } catch (IllegalAccessException e3) {
                    throw new RuntimeException(e3);
                } catch (InvocationTargetException e8) {
                    throw new RuntimeException("Failed to call observer method", e8.getCause());
                }
            }
        }
    }
}

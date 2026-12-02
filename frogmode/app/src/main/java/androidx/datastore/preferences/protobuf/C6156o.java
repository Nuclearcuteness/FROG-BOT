package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.o */
/* loaded from: classes.dex */
public final class C6156o {

    /* renamed from: a */
    public static volatile C6156o f24727a;

    /* renamed from: b */
    public static final C6156o f24728b;

    static {
        C6156o c6156o = new C6156o();
        Map map = Collections.EMPTY_MAP;
        f24728b = c6156o;
    }

    /* renamed from: a */
    public static C6156o m10526a() {
        C6156o c6156o;
        C6125X c6125x = C6125X.f24658c;
        C6156o c6156o2 = f24727a;
        if (c6156o2 != null) {
            return c6156o2;
        }
        synchronized (C6156o.class) {
            try {
                c6156o = f24727a;
                if (c6156o == null) {
                    Class cls = AbstractC6154n.f24725a;
                    C6156o c6156o3 = null;
                    if (cls != null) {
                        try {
                            c6156o3 = (C6156o) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    c6156o = c6156o3 != null ? c6156o3 : f24728b;
                    f24727a = c6156o;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6156o;
    }
}

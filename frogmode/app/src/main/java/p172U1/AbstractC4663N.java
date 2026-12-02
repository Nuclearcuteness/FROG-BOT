package p172U1;

import java.util.HashSet;

/* renamed from: U1.N */
/* loaded from: classes.dex */
public abstract class AbstractC4663N {

    /* renamed from: a */
    public static final HashSet f18126a = new HashSet();

    /* renamed from: b */
    public static String f18127b = "media3.common";

    /* renamed from: a */
    public static synchronized void m7716a(String str) {
        synchronized (AbstractC4663N.class) {
            if (f18126a.add(str)) {
                f18127b += ", " + str;
            }
        }
    }

    /* renamed from: b */
    public static synchronized String m7717b() {
        String str;
        synchronized (AbstractC4663N.class) {
            str = f18127b;
        }
        return str;
    }
}

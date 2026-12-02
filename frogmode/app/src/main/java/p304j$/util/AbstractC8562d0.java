package p304j$.util;

import java.security.AccessController;

/* renamed from: j$.util.d0 */
/* loaded from: classes2.dex */
public abstract class AbstractC8562d0 {

    /* renamed from: a */
    public static final boolean f36528a = ((Boolean) AccessController.doPrivileged(new C8536c0(0))).booleanValue();

    /* renamed from: a */
    public static void m14453a(Class cls, String str) {
        throw new UnsupportedOperationException(cls + " tripwire tripped but logging not supported: " + str);
    }
}

package p070I0;

import java.lang.reflect.Method;
import p093K6.InterfaceC2722i;
import p180V0.InterfaceC4858g;

/* renamed from: I0.H0 */
/* loaded from: classes.dex */
public final class C1546H0 implements InterfaceC2722i, InterfaceC4858g {

    /* renamed from: m */
    public static final /* synthetic */ C1546H0 f5432m = new C1546H0();

    /* renamed from: n */
    public static final C1641s1 f5433n = new C1641s1();

    /* renamed from: a */
    public static final boolean m3285a() {
        Class cls = C1660z.f5753L0;
        try {
            if (C1660z.f5753L0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                C1660z.f5753L0 = cls2;
                C1660z.f5754M0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = C1660z.f5754M0;
            Object invoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = invoke instanceof Boolean ? (Boolean) invoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
        } catch (Exception unused) {
        }
        return false;
    }
}

package p127O6;

import java.lang.reflect.Method;
import p195W6.AbstractC5444k;

/* renamed from: O6.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3475a {

    /* renamed from: a */
    public static final Method f12589a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        AbstractC5444k.m9025e(methods);
        int length = methods.length;
        int i8 = 0;
        while (true) {
            method = null;
            if (i8 >= length) {
                break;
            }
            Method method2 = methods[i8];
            if (AbstractC5444k.m9023c(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                AbstractC5444k.m9027g(parameterTypes, "getParameterTypes(...)");
                if (AbstractC5444k.m9023c(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i8++;
        }
        f12589a = method;
        int length2 = methods.length;
        for (int i9 = 0; i9 < length2 && !AbstractC5444k.m9023c(methods[i9].getName(), "getSuppressed"); i9++) {
        }
    }
}

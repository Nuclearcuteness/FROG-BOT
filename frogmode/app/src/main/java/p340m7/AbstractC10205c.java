package p340m7;

import java.lang.reflect.Method;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: m7.c */
/* loaded from: classes.dex */
public abstract class AbstractC10205c {

    /* renamed from: a */
    public static final Method f43577a;

    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        } catch (Throwable unused) {
            method = null;
        }
        f43577a = method;
    }
}

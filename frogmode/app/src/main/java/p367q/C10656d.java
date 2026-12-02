package p367q;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p201X3.AbstractC5653f;
import p333m0.AbstractC10108l;

/* renamed from: q.d */
/* loaded from: classes.dex */
public final class C10656d extends AbstractC10108l {

    /* renamed from: a */
    public final Object f45404a = new Object();

    /* renamed from: b */
    public final ExecutorService f45405b = Executors.newFixedThreadPool(4, new ThreadFactoryC10655c());

    /* renamed from: c */
    public volatile Handler f45406c;

    /* renamed from: y0 */
    public static Handler m17149y0(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC5653f.m9447b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}

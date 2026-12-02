package p028D1;

import android.os.Handler;
import android.os.Looper;

/* renamed from: D1.c */
/* loaded from: classes.dex */
public abstract class AbstractC0531c {
    /* renamed from: a */
    public static Handler m1329a(Looper looper) {
        Handler createAsync;
        createAsync = Handler.createAsync(looper);
        return createAsync;
    }
}

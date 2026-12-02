package p307j1;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;

/* renamed from: j1.t */
/* loaded from: classes3.dex */
public final class C8908t {

    /* renamed from: d */
    public static String f37252d;

    /* renamed from: g */
    public static ServiceConnectionC8907s f37255g;

    /* renamed from: a */
    public final Context f37256a;

    /* renamed from: b */
    public final NotificationManager f37257b;

    /* renamed from: c */
    public static final Object f37251c = new Object();

    /* renamed from: e */
    public static HashSet f37253e = new HashSet();

    /* renamed from: f */
    public static final Object f37254f = new Object();

    public C8908t(Context context) {
        this.f37256a = context;
        this.f37257b = (NotificationManager) context.getSystemService("notification");
    }

    /* renamed from: b */
    public static C8908t m14854b(Context context) {
        return new C8908t(context);
    }

    /* renamed from: a */
    public final boolean m14855a() {
        Method method;
        Integer num;
        if (Build.VERSION.SDK_INT >= 24) {
            return AbstractC8900l.m14808a(this.f37257b);
        }
        Context context = this.f37256a;
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i8 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.getClass();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
        }
        return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i8), packageName)).intValue() == 0;
    }

    /* renamed from: c */
    public final void m14856c(String str, int i8, Notification notification) {
        Bundle bundle = notification.extras;
        NotificationManager notificationManager = this.f37257b;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(str, i8, notification);
            return;
        }
        C8904p c8904p = new C8904p(this.f37256a.getPackageName(), i8, str, notification);
        synchronized (f37254f) {
            try {
                if (f37255g == null) {
                    f37255g = new ServiceConnectionC8907s(this.f37256a.getApplicationContext());
                }
                f37255g.f37248n.obtainMessage(0, c8904p).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
        notificationManager.cancel(str, i8);
    }
}

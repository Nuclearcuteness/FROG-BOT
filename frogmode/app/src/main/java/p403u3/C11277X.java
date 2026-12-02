package p403u3;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.util.Log;

/* renamed from: u3.X */
/* loaded from: classes3.dex */
public final class C11277X {

    /* renamed from: b */
    public static final boolean f47935b = Log.isLoggable("MediaSessionManager", 3);

    /* renamed from: c */
    public static final Object f47936c = new Object();

    /* renamed from: d */
    public static volatile C11277X f47937d;

    /* renamed from: a */
    public C11273T f47938a;

    /* renamed from: a */
    public static C11277X m18523a(Context context) {
        C11277X c11277x;
        synchronized (f47936c) {
            try {
                if (f47937d == null) {
                    Context applicationContext = context.getApplicationContext();
                    C11277X c11277x2 = new C11277X();
                    C11273T c11273t = new C11273T();
                    c11273t.f47929a = applicationContext;
                    c11273t.f47930b = applicationContext.getContentResolver();
                    c11277x2.f47938a = c11273t;
                    f47937d = c11277x2;
                }
                c11277x = f47937d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c11277x;
    }

    /* renamed from: b */
    public final boolean m18524b(C11274U c11274u) {
        C11276W c11276w = c11274u.f47931a;
        C11273T c11273t = this.f47938a;
        c11273t.getClass();
        int i8 = c11276w.f47933b;
        String str = c11276w.f47932a;
        Context context = c11273t.f47929a;
        int i9 = c11276w.f47934c;
        if (context.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", i8, i9) == 0) {
            return true;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(str, 0) != null) {
                if (c11273t.m18522a(c11276w, "android.permission.STATUS_BAR_SERVICE") || c11273t.m18522a(c11276w, "android.permission.MEDIA_CONTENT_CONTROL") || i9 == 1000) {
                    return true;
                }
                String string = Settings.Secure.getString(c11273t.f47930b, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                        if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            if (C11273T.f47928c) {
                Log.d("MediaSessionManager", "Package " + str + " doesn't exist");
            }
        }
        return false;
    }
}

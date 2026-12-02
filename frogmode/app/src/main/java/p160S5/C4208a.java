package p160S5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import p134P5.ServiceConnectionC3534B;
import p176U5.C4804c;

/* renamed from: S5.a */
/* loaded from: classes3.dex */
public final class C4208a {

    /* renamed from: a */
    public static final Object f15786a = new Object();

    /* renamed from: b */
    public static volatile C4208a f15787b;

    /* renamed from: a */
    public final void m7370a(Context context, ServiceConnectionC3534B serviceConnectionC3534B) {
        try {
            context.unbindService(serviceConnectionC3534B);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    /* renamed from: b */
    public final boolean m7371b(Context context, String str, Intent intent, ServiceConnectionC3534B serviceConnectionC3534B, Executor executor) {
        boolean bindService;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C4804c.m7959a(context).f19059m.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (executor == null) {
            executor = null;
        }
        if (Build.VERSION.SDK_INT < 29 || executor == null) {
            return context.bindService(intent, serviceConnectionC3534B, 4225);
        }
        bindService = context.bindService(intent, 4225, executor, serviceConnectionC3534B);
        return bindService;
    }
}

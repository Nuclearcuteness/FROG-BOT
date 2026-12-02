package p238b4;

import android.app.AppOpsManager;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.Context;
import android.graphics.Insets;
import android.util.Log;
import androidx.work.impl.foreground.SystemForegroundService;
import com.anilili.playback.LocalStreamProxyService;
import p166T3.C4521v;

/* renamed from: b4.b */
/* loaded from: classes3.dex */
public abstract class AbstractC6347b {
    /* renamed from: a */
    public static String m10949a(Context context) {
        return context.getOpPackageName();
    }

    /* renamed from: b */
    public static AppOpsManager m10950b(Context context) {
        return (AppOpsManager) context.getSystemService(AppOpsManager.class);
    }

    /* renamed from: c */
    public static Insets m10951c(int i8, int i9, int i10, int i11) {
        return Insets.of(i8, i9, i10, i11);
    }

    /* renamed from: d */
    public static void m10952d(Notification.Builder builder, boolean z8) {
        builder.setAllowSystemGeneratedContextualActions(z8);
    }

    /* renamed from: e */
    public static void m10953e(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    /* renamed from: f */
    public static void m10954f(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    /* renamed from: g */
    public static void m10955g(SystemForegroundService systemForegroundService, int i8, Notification notification, int i9) {
        systemForegroundService.startForeground(i8, notification, i9);
    }

    /* renamed from: h */
    public static void m10956h(LocalStreamProxyService localStreamProxyService, Notification notification, int i8) {
        if (i8 == 0 || i8 == -1) {
            localStreamProxyService.startForeground(7301, notification, i8);
        } else {
            localStreamProxyService.startForeground(7301, notification, i8 & 255);
        }
    }

    /* renamed from: i */
    public static void m10957i(SystemForegroundService systemForegroundService, int i8, Notification notification, int i9) {
        try {
            systemForegroundService.startForeground(i8, notification, i9);
        } catch (ForegroundServiceStartNotAllowedException e3) {
            C4521v m7575e = C4521v.m7575e();
            String str = SystemForegroundService.f25429q;
            if (m7575e.f17478a <= 5) {
                Log.w(str, "Unable to start foreground service", e3);
            }
        } catch (SecurityException e8) {
            C4521v m7575e2 = C4521v.m7575e();
            String str2 = SystemForegroundService.f25429q;
            if (m7575e2.f17478a <= 5) {
                Log.w(str2, "Unable to start foreground service", e8);
            }
        }
    }

    /* renamed from: j */
    public static void m10958j(LocalStreamProxyService localStreamProxyService, Notification notification, int i8) {
        if (i8 == 0 || i8 == -1) {
            localStreamProxyService.startForeground(7301, notification, i8);
        } else {
            localStreamProxyService.startForeground(7301, notification, i8 & 1073745919);
        }
    }
}

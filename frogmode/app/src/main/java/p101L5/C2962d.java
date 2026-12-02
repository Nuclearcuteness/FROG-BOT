package p101L5;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.anilili.MainActivity;
import com.google.android.gms.common.api.GoogleApiActivity;
import p008B.AbstractC0203L;
import p055G2.AbstractC1225j;
import p071I1.C1676N;
import p071I1.C1688a;
import p071I1.C1713x;
import p118N5.InterfaceC3187g;
import p134P5.AbstractC3549l;
import p134P5.AbstractC3556s;
import p134P5.DialogInterfaceOnClickListenerC3550m;
import p222a.AbstractC5852a;
import p300i5.AbstractC7972S3;
import p307j1.C8898j;
import p307j1.C8899k;
import p349o.AbstractC10303E;

/* renamed from: L5.d */
/* loaded from: classes3.dex */
public final class C2962d extends C2963e {

    /* renamed from: c */
    public static final Object f10701c = new Object();

    /* renamed from: d */
    public static final C2962d f10702d = new C2962d();

    /* renamed from: e */
    public static AlertDialog m5235e(Activity activity, int i8, DialogInterfaceOnClickListenerC3550m dialogInterfaceOnClickListenerC3550m, DialogInterface.OnCancelListener onCancelListener) {
        if (i8 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(AbstractC3549l.m6530b(activity, i8));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        String string = i8 != 1 ? i8 != 2 ? i8 != 3 ? resources.getString(R.string.ok) : resources.getString(com.frogmode.skeleton.R.string.common_google_play_services_enable_button) : resources.getString(com.frogmode.skeleton.R.string.common_google_play_services_update_button) : resources.getString(com.frogmode.skeleton.R.string.common_google_play_services_install_button);
        if (string != null) {
            builder.setPositiveButton(string, dialogInterfaceOnClickListenerC3550m);
        }
        String m6531c = AbstractC3549l.m6531c(activity, i8);
        if (m6531c != null) {
            builder.setTitle(m6531c);
        }
        Log.w("GoogleApiAvailability", AbstractC10303E.m16467u(i8, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    /* renamed from: f */
    public static void m5236f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof MainActivity) {
                C1713x c1713x = (C1713x) ((MainActivity) activity).f26528G.f990n;
                C2968j c2968j = new C2968j();
                AbstractC3556s.m6545f(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                c2968j.f10710v0 = alertDialog;
                if (onCancelListener != null) {
                    c2968j.f10711w0 = onCancelListener;
                }
                c2968j.f6024s0 = false;
                c2968j.f6025t0 = true;
                C1676N c1676n = c1713x.f6095q;
                c1676n.getClass();
                C1688a c1688a = new C1688a(c1676n);
                c1688a.f5968o = true;
                c1688a.m3710f(0, c2968j, str);
                c1688a.m3709e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC2960b dialogFragmentC2960b = new DialogFragmentC2960b();
        AbstractC3556s.m6545f(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragmentC2960b.f10695m = alertDialog;
        if (onCancelListener != null) {
            dialogFragmentC2960b.f10696n = onCancelListener;
        }
        dialogFragmentC2960b.show(fragmentManager, str);
    }

    /* renamed from: d */
    public final void m5237d(GoogleApiActivity googleApiActivity, int i8, GoogleApiActivity googleApiActivity2) {
        AlertDialog m5235e = m5235e(googleApiActivity, i8, new DialogInterfaceOnClickListenerC3550m(super.m5241a(i8, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (m5235e == null) {
            return;
        }
        m5236f(googleApiActivity, m5235e, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* renamed from: g */
    public final void m5238g(Context context, int i8, PendingIntent pendingIntent) {
        int i9;
        NotificationChannel notificationChannel;
        CharSequence name;
        Log.w("GoogleApiAvailability", AbstractC0203L.m513n("GMS core API Availability. ConnectionResult=", i8, ", tag=null"), new IllegalArgumentException());
        if (i8 == 18) {
            new HandlerC2969k(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i8 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String m6533e = i8 == 6 ? AbstractC3549l.m6533e(context, "common_google_play_services_resolution_required_title") : AbstractC3549l.m6531c(context, i8);
        if (m6533e == null) {
            m6533e = context.getResources().getString(com.frogmode.skeleton.R.string.common_google_play_services_notification_ticker);
        }
        String m6532d = (i8 == 6 || i8 == 19) ? AbstractC3549l.m6532d(context, "common_google_play_services_resolution_required_text", AbstractC3549l.m6529a(context)) : AbstractC3549l.m6530b(context, i8);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        AbstractC3556s.m6544e(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C8899k c8899k = new C8899k(context, null);
        c8899k.f37228s = true;
        c8899k.m14797i(16, true);
        c8899k.f37214e = C8899k.m14789c(m6533e);
        C8898j c8898j = new C8898j(false);
        c8898j.f37207d = C8899k.m14789c(m6532d);
        c8899k.m14807s(c8898j);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC5852a.f23073k == null) {
            AbstractC5852a.f23073k = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (AbstractC5852a.f23073k.booleanValue()) {
            c8899k.f37235z.icon = context.getApplicationInfo().icon;
            c8899k.f37219j = 2;
            if (AbstractC5852a.m9646I(context)) {
                c8899k.m14790a(com.frogmode.skeleton.R.drawable.common_full_open_on_phone, resources.getString(com.frogmode.skeleton.R.string.common_open_on_phone), pendingIntent);
            } else {
                c8899k.f37216g = pendingIntent;
            }
        } else {
            c8899k.f37235z.icon = R.drawable.stat_sys_warning;
            c8899k.f37235z.tickerText = C8899k.m14789c(resources.getString(com.frogmode.skeleton.R.string.common_google_play_services_notification_ticker));
            c8899k.f37235z.when = System.currentTimeMillis();
            c8899k.f37216g = pendingIntent;
            c8899k.m14795g(m6532d);
        }
        if (AbstractC7972S3.m13611z()) {
            if (!AbstractC7972S3.m13611z()) {
                throw new IllegalStateException();
            }
            synchronized (f10701c) {
            }
            notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(com.frogmode.skeleton.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(AbstractC1225j.m2555z(string));
            } else {
                name = notificationChannel.getName();
                if (!string.contentEquals(name)) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            c8899k.f37232w = "com.google.android.gms.availability";
        }
        Notification m14791b = c8899k.m14791b();
        if (i8 == 1 || i8 == 2 || i8 == 3) {
            AbstractC2966h.f10705a.set(false);
            i9 = 10436;
        } else {
            i9 = 39789;
        }
        notificationManager.notify(i9, m14791b);
    }

    /* renamed from: h */
    public final void m5239h(Activity activity, InterfaceC3187g interfaceC3187g, int i8, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog m5235e = m5235e(activity, i8, new DialogInterfaceOnClickListenerC3550m(super.m5241a(i8, activity, "d"), interfaceC3187g, 1), onCancelListener);
        if (m5235e == null) {
            return;
        }
        m5236f(activity, m5235e, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}

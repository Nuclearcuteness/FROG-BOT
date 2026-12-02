package com.anilili.playback;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.anilili.MainActivity;
import com.frogmode.skeleton.R;
import p055G2.AbstractC1225j;
import p070I0.AbstractC1573U;
import p109M4.C3057n0;
import p125O4.C3323S1;
import p195W6.AbstractC5444k;
import p238b4.AbstractC6347b;
import p244c1.AbstractC6463r;
import p307j1.C8899k;

/* loaded from: classes3.dex */
public final class LocalStreamProxyService extends Service {

    /* renamed from: m */
    public static final /* synthetic */ int f26555m = 0;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        C3323S1.f11947a.m5896h();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i8, int i9) {
        Object systemService;
        NotificationChannel notificationChannel;
        if (AbstractC5444k.m9023c(intent != null ? intent.getAction() : null, "com.anilili.playback.STOP_LOCAL_STREAM_PROXY")) {
            C3057n0.f11008a.m5415e("LocalStreamProxy stopped from notification");
            C3323S1.f11947a.m5896h();
            AbstractC6463r.m11173G(this);
            stopSelf(i9);
            return 2;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            systemService = getSystemService(NotificationManager.class);
            NotificationManager notificationManager = (NotificationManager) systemService;
            notificationChannel = notificationManager.getNotificationChannel("external_playback");
            if (notificationChannel == null) {
                AbstractC1573U.m3464l();
                NotificationChannel m2529D = AbstractC1225j.m2529D(getString(R.string.external_playback_notification_channel_name));
                m2529D.setDescription(getString(R.string.external_playback_notification_channel_description));
                m2529D.setShowBadge(false);
                notificationManager.createNotificationChannel(m2529D);
            }
        }
        C8899k c8899k = new C8899k(this, "external_playback");
        c8899k.f37235z.icon = R.drawable.ic_notification;
        c8899k.f37214e = C8899k.m14789c(getString(R.string.external_playback_notification_title));
        c8899k.f37215f = C8899k.m14789c(getString(R.string.external_playback_notification_description));
        Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
        intent2.setFlags(603979776);
        c8899k.f37216g = PendingIntent.getActivity(this, 7302, intent2, 201326592);
        c8899k.m14790a(0, getString(R.string.external_playback_notification_stop), PendingIntent.getService(this, 7303, new Intent(this, (Class<?>) LocalStreamProxyService.class).setAction("com.anilili.playback.STOP_LOCAL_STREAM_PROXY"), 201326592));
        c8899k.f37229t = "transport";
        c8899k.m14797i(2, true);
        c8899k.m14797i(8, true);
        Notification m14791b = c8899k.m14791b();
        AbstractC5444k.m9027g(m14791b, "build(...)");
        int i11 = i10 >= 29 ? 2 : 0;
        if (i10 >= 34) {
            AbstractC6347b.m10958j(this, m14791b, i11);
            return 2;
        }
        if (i10 >= 29) {
            AbstractC6347b.m10956h(this, m14791b, i11);
            return 2;
        }
        startForeground(7301, m14791b);
        return 2;
    }
}

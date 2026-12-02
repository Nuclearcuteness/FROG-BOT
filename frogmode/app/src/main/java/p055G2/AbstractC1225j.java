package p055G2;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;
import android.view.autofill.AutofillId;

/* renamed from: G2.j */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1225j {
    /* renamed from: B */
    public static /* synthetic */ NotificationChannel m2527B(String str) {
        return new NotificationChannel("episode_exports", str, 2);
    }

    /* renamed from: D */
    public static /* synthetic */ NotificationChannel m2529D(String str) {
        return new NotificationChannel("external_playback", str, 2);
    }

    /* renamed from: c */
    public static /* synthetic */ NotificationChannel m2532c() {
        return new NotificationChannel("playback_handover", "Playback handover", 1);
    }

    /* renamed from: e */
    public static /* synthetic */ NotificationChannel m2534e(String str) {
        return new NotificationChannel("cast_media_notification", str, 2);
    }

    /* renamed from: g */
    public static /* synthetic */ AudioFocusRequest.Builder m2536g(int i8) {
        return new AudioFocusRequest.Builder(i8);
    }

    /* renamed from: i */
    public static /* bridge */ /* synthetic */ AutofillId m2538i(Object obj) {
        return (AutofillId) obj;
    }

    /* renamed from: z */
    public static /* synthetic */ NotificationChannel m2555z(String str) {
        return new NotificationChannel("com.google.android.gms.availability", str, 4);
    }
}

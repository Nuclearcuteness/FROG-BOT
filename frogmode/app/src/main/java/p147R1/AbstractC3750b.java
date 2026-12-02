package p147R1;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;

/* renamed from: R1.b */
/* loaded from: classes3.dex */
public abstract class AbstractC3750b {
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static Notification.MediaStyle m6973a(Notification.MediaStyle mediaStyle, CharSequence charSequence, int i8, PendingIntent pendingIntent, Boolean bool) {
        if (bool.booleanValue()) {
            mediaStyle.setRemotePlaybackInfo(charSequence, i8, pendingIntent);
        }
        return mediaStyle;
    }
}

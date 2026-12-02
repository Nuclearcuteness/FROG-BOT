package p147R1;

import android.app.Notification;
import android.media.session.MediaSession;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* renamed from: R1.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3749a {
    /* renamed from: a */
    public static Notification.MediaStyle m6968a() {
        return new Notification.MediaStyle();
    }

    /* renamed from: b */
    public static Notification.MediaStyle m6969b(Notification.MediaStyle mediaStyle, int[] iArr, MediaSessionCompat$Token mediaSessionCompat$Token) {
        if (iArr != null) {
            m6972e(mediaStyle, iArr);
        }
        if (mediaSessionCompat$Token != null) {
            m6970c(mediaStyle, (MediaSession.Token) mediaSessionCompat$Token.f24057n);
        }
        return mediaStyle;
    }

    /* renamed from: c */
    public static void m6970c(Notification.MediaStyle mediaStyle, MediaSession.Token token) {
        mediaStyle.setMediaSession(token);
    }

    /* renamed from: d */
    public static void m6971d(Notification.Builder builder, Notification.MediaStyle mediaStyle) {
        builder.setStyle(mediaStyle);
    }

    /* renamed from: e */
    public static void m6972e(Notification.MediaStyle mediaStyle, int... iArr) {
        mediaStyle.setShowActionsInCompactView(iArr);
    }
}

package android.support.v4.media.session;

import android.media.MediaDescription;
import android.media.session.MediaSession;

/* renamed from: android.support.v4.media.session.x */
/* loaded from: classes3.dex */
public abstract class AbstractC6060x {
    /* renamed from: a */
    public static MediaSession.QueueItem m10062a(MediaDescription mediaDescription, long j8) {
        return new MediaSession.QueueItem(mediaDescription, j8);
    }

    /* renamed from: b */
    public static MediaDescription m10063b(MediaSession.QueueItem queueItem) {
        return queueItem.getDescription();
    }

    /* renamed from: c */
    public static long m10064c(MediaSession.QueueItem queueItem) {
        return queueItem.getQueueId();
    }
}

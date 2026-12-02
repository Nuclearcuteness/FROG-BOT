package android.support.v4.media;

import android.media.MediaDescription;
import android.net.Uri;

/* renamed from: android.support.v4.media.b */
/* loaded from: classes3.dex */
public abstract class AbstractC6029b {
    /* renamed from: a */
    public static Uri m9907a(MediaDescription mediaDescription) {
        Uri mediaUri;
        mediaUri = mediaDescription.getMediaUri();
        return mediaUri;
    }

    /* renamed from: b */
    public static void m9908b(MediaDescription.Builder builder, Uri uri) {
        builder.setMediaUri(uri);
    }
}

package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;

/* renamed from: android.support.v4.media.session.B */
/* loaded from: classes3.dex */
public abstract class AbstractC6033B {
    /* renamed from: a */
    public static Bundle m9949a(PlaybackState playbackState) {
        return playbackState.getExtras();
    }

    /* renamed from: b */
    public static void m9950b(PlaybackState.Builder builder, Bundle bundle) {
        builder.setExtras(bundle);
    }
}

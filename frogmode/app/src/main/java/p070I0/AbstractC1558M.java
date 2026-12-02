package p070I0;

import android.media.AudioDeviceInfo;
import android.media.MediaDrmResetException;
import android.media.PlaybackParams;
import android.view.ViewStructure;

/* renamed from: I0.M */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1558M {
    /* renamed from: e */
    public static /* bridge */ /* synthetic */ AudioDeviceInfo m3337e(Object obj) {
        return (AudioDeviceInfo) obj;
    }

    /* renamed from: f */
    public static /* synthetic */ PlaybackParams m3338f() {
        return new PlaybackParams();
    }

    /* renamed from: k */
    public static /* bridge */ /* synthetic */ ViewStructure m3343k(Object obj) {
        return (ViewStructure) obj;
    }

    /* renamed from: z */
    public static /* bridge */ /* synthetic */ boolean m3358z(Throwable th) {
        return th instanceof MediaDrmResetException;
    }
}

package p315k0;

import android.app.ForegroundServiceStartNotAllowedException;
import android.content.ClipData;
import android.media.MediaDrm;
import android.view.ContentInfo;

/* renamed from: k0.a */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC8965a {
    /* renamed from: A */
    public static /* bridge */ /* synthetic */ boolean m14961A(IllegalStateException illegalStateException) {
        return illegalStateException instanceof ForegroundServiceStartNotAllowedException;
    }

    /* renamed from: i */
    public static /* bridge */ /* synthetic */ MediaDrm.PlaybackComponent m14971i(Object obj) {
        return (MediaDrm.PlaybackComponent) obj;
    }

    /* renamed from: k */
    public static /* synthetic */ ContentInfo.Builder m14973k(ClipData clipData, int i8) {
        return new ContentInfo.Builder(clipData, i8);
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ ContentInfo m14975m(Object obj) {
        return (ContentInfo) obj;
    }
}

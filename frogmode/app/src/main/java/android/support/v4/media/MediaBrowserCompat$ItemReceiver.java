package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.C6062z;
import p242c.C6442d;

/* loaded from: classes3.dex */
class MediaBrowserCompat$ItemReceiver extends C6442d {
    @Override // p242c.C6442d
    /* renamed from: a */
    public final void mo9888a(int i8, Bundle bundle) {
        if (bundle != null) {
            bundle = C6062z.m10069e0(bundle);
        }
        if (i8 != 0) {
            throw null;
        }
        if (bundle == null) {
            throw null;
        }
        if (!bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}

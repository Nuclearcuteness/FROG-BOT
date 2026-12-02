package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.C6062z;
import java.util.ArrayList;
import p242c.C6442d;

/* loaded from: classes3.dex */
class MediaBrowserCompat$SearchResultReceiver extends C6442d {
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
        if (!bundle.containsKey("search_results")) {
            throw null;
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
        parcelableArray.getClass();
        ArrayList arrayList = new ArrayList(parcelableArray.length);
        for (Parcelable parcelable : parcelableArray) {
            arrayList.add((MediaBrowserCompat$MediaItem) parcelable);
        }
        throw null;
    }
}

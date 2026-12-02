package p403u3;

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p134P5.C3563z;
import p159S4.AbstractC4069E1;
import p384s.C10825e;

/* renamed from: u3.I */
/* loaded from: classes3.dex */
public final class C11263I implements Parcelable {
    public static final Parcelable.Creator<C11263I> CREATOR;

    /* renamed from: o */
    public static final C10825e f47898o;

    /* renamed from: p */
    public static final String[] f47899p;

    /* renamed from: m */
    public final Bundle f47900m;

    /* renamed from: n */
    public MediaMetadata f47901n;

    static {
        C10825e c10825e = new C10825e(0);
        f47898o = c10825e;
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.TITLE", 1, "android.media.metadata.ARTIST");
        AbstractC4069E1.m7233s(0, c10825e, "android.media.metadata.DURATION", 1, "android.media.metadata.ALBUM");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.AUTHOR", 1, "android.media.metadata.WRITER");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.COMPOSER", 1, "android.media.metadata.COMPILATION");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.DATE", 0, "android.media.metadata.YEAR");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.GENRE", 0, "android.media.metadata.TRACK_NUMBER");
        AbstractC4069E1.m7233s(0, c10825e, "android.media.metadata.NUM_TRACKS", 0, "android.media.metadata.DISC_NUMBER");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.ALBUM_ARTIST", 2, "android.media.metadata.ART");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.ART_URI", 2, "android.media.metadata.ALBUM_ART");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.ALBUM_ART_URI", 3, "android.media.metadata.USER_RATING");
        AbstractC4069E1.m7233s(3, c10825e, "android.media.metadata.RATING", 1, "android.media.metadata.DISPLAY_TITLE");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.DISPLAY_SUBTITLE", 1, "android.media.metadata.DISPLAY_DESCRIPTION");
        AbstractC4069E1.m7233s(2, c10825e, "android.media.metadata.DISPLAY_ICON", 1, "android.media.metadata.DISPLAY_ICON_URI");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.MEDIA_ID", 0, "android.media.metadata.BT_FOLDER_TYPE");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.MEDIA_URI", 0, "android.media.metadata.ADVERTISEMENT");
        c10825e.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f47899p = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION"};
        CREATOR = new C3563z(20);
    }

    public C11263I(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.f47900m = bundle2;
        C11272S.m18495F(bundle2);
    }

    /* renamed from: a */
    public final long m18480a(String str) {
        return this.f47900m.getLong(str, 0L);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeBundle(this.f47900m);
    }

    public C11263I(Parcel parcel) {
        Bundle readBundle = parcel.readBundle(C11272S.class.getClassLoader());
        readBundle.getClass();
        this.f47900m = readBundle;
    }
}

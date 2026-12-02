package android.support.v4.media;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import p134P5.C3563z;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new C3563z(4);

    /* renamed from: m */
    public final int f24023m;

    /* renamed from: n */
    public final MediaDescriptionCompat f24024n;

    public MediaBrowserCompat$MediaItem(MediaDescriptionCompat mediaDescriptionCompat, int i8) {
        if (TextUtils.isEmpty(mediaDescriptionCompat.f24025m)) {
            throw new IllegalArgumentException("description must have a non-empty media id");
        }
        this.f24023m = i8;
        this.f24024n = mediaDescriptionCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f24023m + ", mDescription=" + this.f24024n + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f24023m);
        this.f24024n.writeToParcel(parcel, i8);
    }

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f24023m = parcel.readInt();
        this.f24024n = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }
}

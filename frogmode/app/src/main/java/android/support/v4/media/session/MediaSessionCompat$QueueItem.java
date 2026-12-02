package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import p159S4.AbstractC4069E1;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new C6061y(1);

    /* renamed from: m */
    public final MediaDescriptionCompat f24053m;

    /* renamed from: n */
    public final long f24054n;

    public MediaSessionCompat$QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j8) {
        if (mediaDescriptionCompat == null) {
            throw new IllegalArgumentException("Description cannot be null");
        }
        if (j8 == -1) {
            throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
        }
        this.f24053m = mediaDescriptionCompat;
        this.f24054n = j8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
        sb.append(this.f24053m);
        sb.append(", Id=");
        return AbstractC4069E1.m7230p(this.f24054n, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        this.f24053m.writeToParcel(parcel, i8);
        parcel.writeLong(this.f24054n);
    }

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.f24053m = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.f24054n = parcel.readLong();
    }
}

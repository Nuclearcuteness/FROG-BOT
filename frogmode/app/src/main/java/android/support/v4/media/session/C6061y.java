package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;

/* renamed from: android.support.v4.media.session.y */
/* loaded from: classes3.dex */
public final class C6061y implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f24117a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f24117a) {
            case 0:
                MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper = new MediaSessionCompat$ResultReceiverWrapper();
                mediaSessionCompat$ResultReceiverWrapper.f24055m = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return mediaSessionCompat$ResultReceiverWrapper;
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 3:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.f24060m = parcel.readInt();
                parcelableVolumeInfo.f24062o = parcel.readInt();
                parcelableVolumeInfo.f24063p = parcel.readInt();
                parcelableVolumeInfo.f24064q = parcel.readInt();
                parcelableVolumeInfo.f24061n = parcel.readInt();
                return parcelableVolumeInfo;
            default:
                return new PlaybackStateCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i8) {
        switch (this.f24117a) {
            case 0:
                return new MediaSessionCompat$ResultReceiverWrapper[i8];
            case 1:
                return new MediaSessionCompat$QueueItem[i8];
            case 2:
                return new MediaSessionCompat$Token[i8];
            case 3:
                return new ParcelableVolumeInfo[i8];
            default:
                return new PlaybackStateCompat[i8];
        }
    }
}

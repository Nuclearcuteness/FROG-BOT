package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import androidx.mediarouter.app.C6266p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.chromium.net.UrlRequest;
import p058G5.AbstractC1302e;

/* renamed from: android.support.v4.media.session.g */
/* loaded from: classes3.dex */
public final class BinderC6043g extends Binder implements InterfaceC6038b {

    /* renamed from: e */
    public final WeakReference f24089e;

    public BinderC6043g(C6266p c6266p) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.f24089e = new WeakReference(c6266p);
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: B0 */
    public final void mo9961B0(ArrayList arrayList) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: F */
    public final void mo9956F() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: H1 */
    public final void mo9957H1(PlaybackStateCompat playbackStateCompat) {
        C6266p c6266p = (C6266p) this.f24089e.get();
        if (c6266p != null) {
            c6266p.m10667e(2, playbackStateCompat, null);
        }
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: I */
    public final void mo9958I(MediaMetadataCompat mediaMetadataCompat) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: M1 */
    public final void mo9959M1(ParcelableVolumeInfo parcelableVolumeInfo) {
        throw new AssertionError();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 >= 1 && i8 <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
        }
        if (i8 == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        WeakReference weakReference = this.f24089e;
        switch (i8) {
            case 1:
                String readString = parcel.readString();
                Bundle bundle = (Bundle) AbstractC1302e.m2725f(parcel, Bundle.CREATOR);
                C6266p c6266p = (C6266p) weakReference.get();
                if (c6266p != null) {
                    c6266p.m10667e(1, readString, bundle);
                }
                return true;
            case 2:
                mo9956F();
                return true;
            case 3:
                mo9957H1((PlaybackStateCompat) AbstractC1302e.m2725f(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                mo9958I((MediaMetadataCompat) AbstractC1302e.m2725f(parcel, MediaMetadataCompat.CREATOR));
                return true;
            case 5:
                mo9961B0(parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR));
                return true;
            case 6:
                mo9962x((CharSequence) AbstractC1302e.m2725f(parcel, TextUtils.CHAR_SEQUENCE_CREATOR));
                return true;
            case 7:
                mo9960t0((Bundle) AbstractC1302e.m2725f(parcel, Bundle.CREATOR));
                return true;
            case 8:
                mo9959M1((ParcelableVolumeInfo) AbstractC1302e.m2725f(parcel, ParcelableVolumeInfo.CREATOR));
                return true;
            case 9:
                int readInt = parcel.readInt();
                C6266p c6266p2 = (C6266p) weakReference.get();
                if (c6266p2 != null) {
                    c6266p2.m10667e(9, Integer.valueOf(readInt), null);
                    return true;
                }
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z8 = parcel.readInt() != 0;
                C6266p c6266p3 = (C6266p) weakReference.get();
                if (c6266p3 != null) {
                    c6266p3.m10667e(11, Boolean.valueOf(z8), null);
                    return true;
                }
                return true;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int readInt2 = parcel.readInt();
                C6266p c6266p4 = (C6266p) weakReference.get();
                if (c6266p4 != null) {
                    c6266p4.m10667e(12, Integer.valueOf(readInt2), null);
                    return true;
                }
                return true;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C6266p c6266p5 = (C6266p) weakReference.get();
                if (c6266p5 != null) {
                    c6266p5.m10667e(13, null, null);
                    return true;
                }
                return true;
            default:
                return super.onTransact(i8, parcel, parcel2, i9);
        }
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: t0 */
    public final void mo9960t0(Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: x */
    public final void mo9962x(CharSequence charSequence) {
        throw new AssertionError();
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import p058G5.AbstractC1302e;

/* renamed from: android.support.v4.media.session.a */
/* loaded from: classes3.dex */
public final class C6037a implements InterfaceC6038b {

    /* renamed from: e */
    public IBinder f24082e;

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: F */
    public final void mo9956F() {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            this.f24082e.transact(2, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: H1 */
    public final void mo9957H1(PlaybackStateCompat playbackStateCompat) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            AbstractC1302e.m2727g(obtain, playbackStateCompat);
            this.f24082e.transact(3, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: I */
    public final void mo9958I(MediaMetadataCompat mediaMetadataCompat) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            AbstractC1302e.m2727g(obtain, mediaMetadataCompat);
            this.f24082e.transact(4, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: M1 */
    public final void mo9959M1(ParcelableVolumeInfo parcelableVolumeInfo) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            AbstractC1302e.m2727g(obtain, parcelableVolumeInfo);
            this.f24082e.transact(8, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f24082e;
    }

    @Override // android.support.v4.media.session.InterfaceC6038b
    /* renamed from: t0 */
    public final void mo9960t0(Bundle bundle) {
        throw null;
    }
}

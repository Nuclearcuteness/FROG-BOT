package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.UrlRequest;
import p085J7.AbstractC1957d;
import p138Q1.C3646a;
import p442z0.AbstractC12295c;

/* renamed from: android.support.v4.media.session.t */
/* loaded from: classes3.dex */
public final class BinderC6056t extends Binder implements InterfaceC6040d {

    /* renamed from: f */
    public static final /* synthetic */ int f24106f = 0;

    /* renamed from: e */
    public final AtomicReference f24107e;

    public BinderC6056t(C6057u c6057u) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.f24107e = new AtomicReference(c6057u);
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: A */
    public final void mo9970A(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: C */
    public final void mo9963C(InterfaceC6038b interfaceC6038b) {
        C6057u c6057u = (C6057u) this.f24107e.get();
        if (c6057u == null) {
            return;
        }
        c6057u.f24112e.register(interfaceC6038b, new C3646a(Binder.getCallingPid(), Binder.getCallingUid(), "android.media.session.MediaController"));
        synchronized (c6057u.f24111d) {
        }
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: D */
    public final void mo9972D(RatingCompat ratingCompat, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: E0 */
    public final void mo9973E0(int i8, int i9) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: G */
    public final void mo9974G(MediaDescriptionCompat mediaDescriptionCompat, int i8) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: G0 */
    public final void mo9975G0() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: J */
    public final String mo9976J() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: J0 */
    public final CharSequence mo9977J0() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: L */
    public final void mo9978L(boolean z8) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: M */
    public final void mo9979M(RatingCompat ratingCompat) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: N1 */
    public final boolean mo9980N1(KeyEvent keyEvent) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: O0 */
    public final MediaMetadataCompat mo9964O0() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: P */
    public final void mo9981P(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: P0 */
    public final void mo9982P0(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: R0 */
    public final Bundle mo9983R0() {
        ((C6057u) this.f24107e.get()).getClass();
        return null;
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: S0 */
    public final void mo9965S0(InterfaceC6038b interfaceC6038b) {
        C6057u c6057u = (C6057u) this.f24107e.get();
        if (c6057u == null) {
            return;
        }
        c6057u.f24112e.unregister(interfaceC6038b);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (c6057u.f24111d) {
        }
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: V */
    public final void mo9984V(MediaDescriptionCompat mediaDescriptionCompat) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: X */
    public final boolean mo9985X() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: Y */
    public final void mo9986Y(MediaDescriptionCompat mediaDescriptionCompat) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: a1 */
    public final void mo9987a1(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: b */
    public final PlaybackStateCompat mo9966b() {
        C6057u c6057u = (C6057u) this.f24107e.get();
        if (c6057u == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = c6057u.f24113f;
        MediaMetadataCompat mediaMetadataCompat = c6057u.f24114g;
        if (playbackStateCompat == null) {
            return playbackStateCompat;
        }
        long j8 = -1;
        long j9 = playbackStateCompat.f24066n;
        if (j9 == -1) {
            return playbackStateCompat;
        }
        int i8 = playbackStateCompat.f24065m;
        if (i8 != 3 && i8 != 4 && i8 != 5) {
            return playbackStateCompat;
        }
        if (playbackStateCompat.f24072t <= 0) {
            return playbackStateCompat;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = ((long) (playbackStateCompat.f24068p * (elapsedRealtime - r9))) + j9;
        if (mediaMetadataCompat != null) {
            Bundle bundle = mediaMetadataCompat.f24038m;
            if (bundle.containsKey("android.media.metadata.DURATION")) {
                j8 = bundle.getLong("android.media.metadata.DURATION", 0L);
            }
        }
        long j11 = (j8 < 0 || j10 <= j8) ? j10 < 0 ? 0L : j10 : j8;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = playbackStateCompat.f24073u;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        return new PlaybackStateCompat(playbackStateCompat.f24065m, j11, playbackStateCompat.f24067o, playbackStateCompat.f24068p, playbackStateCompat.f24069q, playbackStateCompat.f24070r, playbackStateCompat.f24071s, elapsedRealtime, arrayList, playbackStateCompat.f24074v, playbackStateCompat.f24075w);
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: c */
    public final void mo9988c() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: c0 */
    public final PendingIntent mo9967c0() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: d */
    public final int mo9989d() {
        return ((C6057u) this.f24107e.get()) != null ? 0 : -1;
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: e */
    public final void mo9990e(float f8) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: e1 */
    public final void mo9991e1(long j8) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: f0 */
    public final void mo9992f0(int i8) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: f1 */
    public final void mo9993f1(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: g0 */
    public final void mo9994g0() {
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: h */
    public final void mo9968h() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: h1 */
    public final void mo9995h1(int i8, int i9) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: i */
    public final void mo9996i(int i8) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: i0 */
    public final void mo9997i0(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: i1 */
    public final ParcelableVolumeInfo mo9998i1() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: j */
    public final void mo9969j() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: l */
    public final void mo9999l(long j8) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: n */
    public final int mo10000n() {
        return ((C6057u) this.f24107e.get()) != null ? 0 : -1;
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: n1 */
    public final void mo10001n1() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    public final void next() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: o */
    public final void mo10002o() {
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 >= 1 && i8 <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        }
        if (i8 == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        InterfaceC6038b interfaceC6038b = null;
        InterfaceC6038b interfaceC6038b2 = null;
        switch (i8) {
            case 1:
                mo10008z0(parcel.readString(), (Bundle) AbstractC1957d.m4068c(parcel, Bundle.CREATOR), (MediaSessionCompat$ResultReceiverWrapper) AbstractC1957d.m4068c(parcel, MediaSessionCompat$ResultReceiverWrapper.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                boolean mo9980N1 = mo9980N1((KeyEvent) AbstractC1957d.m4068c(parcel, KeyEvent.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(mo9980N1 ? 1 : 0);
                return true;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC6038b)) {
                        C6037a c6037a = new C6037a();
                        c6037a.f24082e = readStrongBinder;
                        interfaceC6038b = c6037a;
                    } else {
                        interfaceC6038b = (InterfaceC6038b) queryLocalInterface;
                    }
                }
                mo9963C(interfaceC6038b);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof InterfaceC6038b)) {
                        C6037a c6037a2 = new C6037a();
                        c6037a2.f24082e = readStrongBinder2;
                        interfaceC6038b2 = c6037a2;
                    } else {
                        interfaceC6038b2 = (InterfaceC6038b) queryLocalInterface2;
                    }
                }
                mo9965S0(interfaceC6038b2);
                parcel2.writeNoException();
                return true;
            case 5:
                boolean mo9985X = mo9985X();
                parcel2.writeNoException();
                parcel2.writeInt(mo9985X ? 1 : 0);
                return true;
            case 6:
                String mo10006s = mo10006s();
                parcel2.writeNoException();
                parcel2.writeString(mo10006s);
                return true;
            case 7:
                String mo9976J = mo9976J();
                parcel2.writeNoException();
                parcel2.writeString(mo9976J);
                return true;
            case 8:
                PendingIntent mo9967c0 = mo9967c0();
                parcel2.writeNoException();
                AbstractC1957d.m4062W(parcel2, mo9967c0);
                return true;
            case 9:
                long mo10003p = mo10003p();
                parcel2.writeNoException();
                parcel2.writeLong(mo10003p);
                return true;
            case 10:
                ParcelableVolumeInfo mo9998i1 = mo9998i1();
                parcel2.writeNoException();
                AbstractC1957d.m4062W(parcel2, mo9998i1);
                return true;
            case 11:
                int readInt = parcel.readInt();
                int readInt2 = parcel.readInt();
                parcel.readString();
                mo9973E0(readInt, readInt2);
                parcel2.writeNoException();
                return true;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int readInt3 = parcel.readInt();
                int readInt4 = parcel.readInt();
                parcel.readString();
                mo9995h1(readInt3, readInt4);
                parcel2.writeNoException();
                return true;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                mo9968h();
                parcel2.writeNoException();
                return true;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                mo9987a1(parcel.readString(), (Bundle) AbstractC1957d.m4068c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case AbstractC12295c.f51960e /* 15 */:
                mo9993f1(parcel.readString(), (Bundle) AbstractC1957d.m4068c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 16:
                mo10005q1((Uri) AbstractC1957d.m4068c(parcel, Uri.CREATOR), (Bundle) AbstractC1957d.m4068c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 17:
                mo9991e1(parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 18:
                mo9969j();
                parcel2.writeNoException();
                return true;
            case 19:
                stop();
                parcel2.writeNoException();
                return true;
            case 20:
                next();
                parcel2.writeNoException();
                return true;
            case 21:
                previous();
                parcel2.writeNoException();
                return true;
            case 22:
                mo10001n1();
                parcel2.writeNoException();
                return true;
            case 23:
                mo9975G0();
                parcel2.writeNoException();
                return true;
            case 24:
                mo9999l(parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 25:
                mo9979M((RatingCompat) AbstractC1957d.m4068c(parcel, RatingCompat.CREATOR));
                parcel2.writeNoException();
                return true;
            case 26:
                mo9970A(parcel.readString(), (Bundle) AbstractC1957d.m4068c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 27:
                MediaMetadataCompat mo9964O0 = mo9964O0();
                parcel2.writeNoException();
                AbstractC1957d.m4062W(parcel2, mo9964O0);
                return true;
            case 28:
                PlaybackStateCompat mo9966b = mo9966b();
                parcel2.writeNoException();
                AbstractC1957d.m4062W(parcel2, mo9966b);
                return true;
            case 29:
                parcel2.writeNoException();
                parcel2.writeInt(-1);
                return true;
            case 30:
                CharSequence mo9977J0 = mo9977J0();
                parcel2.writeNoException();
                if (mo9977J0 == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                TextUtils.writeToParcel(mo9977J0, parcel2, 1);
                return true;
            case 31:
                Bundle mo10004q = mo10004q();
                parcel2.writeNoException();
                AbstractC1957d.m4062W(parcel2, mo10004q);
                return true;
            case 32:
                mo9994g0();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                mo9988c();
                parcel2.writeNoException();
                return true;
            case 34:
                mo9982P0(parcel.readString(), (Bundle) AbstractC1957d.m4068c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 35:
                mo9997i0(parcel.readString(), (Bundle) AbstractC1957d.m4068c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 36:
                mo9981P((Uri) AbstractC1957d.m4068c(parcel, Uri.CREATOR), (Bundle) AbstractC1957d.m4068c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 37:
                int mo9989d = mo9989d();
                parcel2.writeNoException();
                parcel2.writeInt(mo9989d);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                mo9996i(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                mo9986Y((MediaDescriptionCompat) AbstractC1957d.m4068c(parcel, MediaDescriptionCompat.CREATOR));
                parcel2.writeNoException();
                return true;
            case 42:
                mo9974G((MediaDescriptionCompat) AbstractC1957d.m4068c(parcel, MediaDescriptionCompat.CREATOR), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 43:
                mo9984V((MediaDescriptionCompat) AbstractC1957d.m4068c(parcel, MediaDescriptionCompat.CREATOR));
                parcel2.writeNoException();
                return true;
            case 44:
                mo9992f0(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 45:
                mo10002o();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                mo9978L(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 47:
                int mo10000n = mo10000n();
                parcel2.writeNoException();
                parcel2.writeInt(mo10000n);
                return true;
            case AbstractC12295c.f51961f /* 48 */:
                mo10007w1(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 49:
                mo9990e(parcel.readFloat());
                parcel2.writeNoException();
                return true;
            case 50:
                Bundle mo9983R0 = mo9983R0();
                parcel2.writeNoException();
                AbstractC1957d.m4062W(parcel2, mo9983R0);
                return true;
            case 51:
                mo9972D((RatingCompat) AbstractC1957d.m4068c(parcel, RatingCompat.CREATOR), (Bundle) AbstractC1957d.m4068c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i8, parcel, parcel2, i9);
        }
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: p */
    public final long mo10003p() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    public final void previous() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: q */
    public final Bundle mo10004q() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: q1 */
    public final void mo10005q1(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: s */
    public final String mo10006s() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    public final void stop() {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: w1 */
    public final void mo10007w1(int i8) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: z0 */
    public final void mo10008z0(String str, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper) {
        throw new AssertionError();
    }

    @Override // android.support.v4.media.session.InterfaceC6040d
    /* renamed from: C0 */
    public final void mo9971C0() {
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

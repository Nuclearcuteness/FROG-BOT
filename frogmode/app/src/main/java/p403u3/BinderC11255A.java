package p403u3;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.lang.ref.WeakReference;
import org.chromium.net.UrlRequest;
import p396t3.C11057a0;

/* renamed from: u3.A */
/* loaded from: classes3.dex */
public final class BinderC11255A extends Binder implements InterfaceC11287f {

    /* renamed from: f */
    public static final /* synthetic */ int f47877f = 0;

    /* renamed from: e */
    public final WeakReference f47878e;

    public BinderC11255A(C11057a0 c11057a0) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.f47878e = new WeakReference(c11057a0);
    }

    @Override // p403u3.InterfaceC11287f
    /* renamed from: I1 */
    public final void mo18472I1(String str, Bundle bundle) {
        C11057a0 c11057a0 = (C11057a0) this.f47878e.get();
        if (c11057a0 != null) {
            c11057a0.m18183i(1, str, bundle);
        }
    }

    @Override // p403u3.InterfaceC11287f
    /* renamed from: L0 */
    public final void mo18473L0(C11281a0 c11281a0) {
        C11057a0 c11057a0 = (C11057a0) this.f47878e.get();
        if (c11057a0 != null) {
            c11057a0.m18183i(2, c11281a0, null);
        }
    }

    @Override // p403u3.InterfaceC11287f
    /* renamed from: k */
    public final void mo18474k(int i8) {
        C11057a0 c11057a0 = (C11057a0) this.f47878e.get();
        if (c11057a0 != null) {
            c11057a0.m18183i(9, Integer.valueOf(i8), null);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 == 1598968902) {
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        switch (i8) {
            case 1:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo18472I1(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 2:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                throw new AssertionError();
            case 3:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo18473L0(parcel.readInt() != 0 ? C11281a0.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 4:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (parcel.readInt() != 0) {
                    C11263I.CREATOR.createFromParcel(parcel);
                }
                throw new AssertionError();
            case 5:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                parcel.createTypedArrayList(C11269O.CREATOR);
                throw new AssertionError();
            case 6:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            case 7:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            case 8:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (parcel.readInt() != 0) {
                    C11278Y.CREATOR.createFromParcel(parcel);
                }
                throw new AssertionError();
            case 9:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo18474k(parcel.readInt());
                return true;
            case 10:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                parcel.readInt();
                return true;
            case 11:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                boolean z8 = parcel.readInt() != 0;
                C11057a0 c11057a0 = (C11057a0) this.f47878e.get();
                if (c11057a0 != null) {
                    c11057a0.m18183i(11, Boolean.valueOf(z8), null);
                }
                return true;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo18475s0(parcel.readInt());
                return true;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                C11057a0 c11057a02 = (C11057a0) this.f47878e.get();
                if (c11057a02 != null) {
                    c11057a02.m18183i(13, null, null);
                }
                return true;
            default:
                return super.onTransact(i8, parcel, parcel2, i9);
        }
    }

    @Override // p403u3.InterfaceC11287f
    /* renamed from: s0 */
    public final void mo18475s0(int i8) {
        C11057a0 c11057a0 = (C11057a0) this.f47878e.get();
        if (c11057a0 != null) {
            c11057a0.m18183i(12, Integer.valueOf(i8), null);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

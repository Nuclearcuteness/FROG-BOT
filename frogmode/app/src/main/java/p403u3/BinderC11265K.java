package p403u3;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import org.chromium.net.UrlRequest;
import p442z0.AbstractC12295c;

/* renamed from: u3.K */
/* loaded from: classes3.dex */
public final class BinderC11265K extends Binder implements InterfaceC11289h {

    /* renamed from: f */
    public static final /* synthetic */ int f47902f = 0;

    /* renamed from: e */
    public final WeakReference f47903e;

    public BinderC11265K(C11266L c11266l) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.f47903e = new WeakReference(c11266l);
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: S */
    public final void mo18481S(InterfaceC11287f interfaceC11287f) {
        C11266L c11266l = (C11266L) this.f47903e.get();
        if (c11266l == null || interfaceC11287f == null) {
            return;
        }
        c11266l.f47909f.unregister(interfaceC11287f);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (c11266l.f47907d) {
        }
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: b */
    public final C11281a0 mo18482b() {
        int i8;
        C11266L c11266l = (C11266L) this.f47903e.get();
        if (c11266l == null) {
            return null;
        }
        C11281a0 c11281a0 = c11266l.f47910g;
        C11263I c11263i = c11266l.f47912i;
        if (c11281a0 != null) {
            long j8 = -1;
            long j9 = c11281a0.f47952n;
            if (j9 != -1 && ((i8 = c11281a0.f47951m) == 3 || i8 == 4 || i8 == 5)) {
                if (c11281a0.f47958t > 0) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j10 = ((long) (c11281a0.f47954p * (elapsedRealtime - r9))) + j9;
                    if (c11263i != null && c11263i.f47900m.containsKey("android.media.metadata.DURATION")) {
                        j8 = c11263i.m18480a("android.media.metadata.DURATION");
                    }
                    long j11 = (j8 < 0 || j10 <= j8) ? j10 < 0 ? 0L : j10 : j8;
                    ArrayList arrayList = new ArrayList();
                    AbstractCollection abstractCollection = c11281a0.f47959u;
                    if (abstractCollection != null) {
                        arrayList.addAll(abstractCollection);
                    }
                    return new C11281a0(c11281a0.f47951m, j11, c11281a0.f47953o, c11281a0.f47954p, c11281a0.f47955q, c11281a0.f47956r, c11281a0.f47957s, elapsedRealtime, arrayList, c11281a0.f47960v, c11281a0.f47961w);
                }
            }
        }
        return c11281a0;
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: d */
    public final int mo18483d() {
        C11266L c11266l = (C11266L) this.f47903e.get();
        if (c11266l != null) {
            return c11266l.f47913j;
        }
        return -1;
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: n */
    public final int mo18484n() {
        C11266L c11266l = (C11266L) this.f47903e.get();
        if (c11266l != null) {
            return c11266l.f47914k;
        }
        return -1;
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: o */
    public final boolean mo18485o() {
        return false;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        Bundle bundle;
        if (i8 == 1598968902) {
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        WeakReference weakReference = this.f47903e;
        InterfaceC11287f interfaceC11287f = null;
        r5 = null;
        Bundle bundle2 = null;
        InterfaceC11287f interfaceC11287f2 = null;
        switch (i8) {
            case 1:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readString();
                if (parcel.readInt() != 0) {
                }
                if (parcel.readInt() != 0) {
                    C11270P.CREATOR.createFromParcel(parcel);
                }
                throw new AssertionError();
            case 2:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            case 3:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC11287f)) {
                        C11286e c11286e = new C11286e();
                        c11286e.f47967e = readStrongBinder;
                        interfaceC11287f = c11286e;
                    } else {
                        interfaceC11287f = (InterfaceC11287f) queryLocalInterface;
                    }
                }
                mo18486p1(interfaceC11287f);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 4:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof InterfaceC11287f)) {
                        C11286e c11286e2 = new C11286e();
                        c11286e2.f47967e = readStrongBinder2;
                        interfaceC11287f2 = c11286e2;
                    } else {
                        interfaceC11287f2 = (InterfaceC11287f) queryLocalInterface2;
                    }
                }
                mo18481S(interfaceC11287f2);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 5:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 6:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 7:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 8:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 9:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 10:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 11:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                throw new AssertionError();
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                throw new AssertionError();
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readString();
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            case AbstractC12295c.f51960e /* 15 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readString();
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            case 16:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                if (parcel.readInt() != 0) {
                }
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            case 17:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readLong();
                throw new AssertionError();
            case 18:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 19:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 20:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 21:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 22:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 23:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 24:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readLong();
                throw new AssertionError();
            case 25:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                if (parcel.readInt() != 0) {
                    C11283b0.CREATOR.createFromParcel(parcel);
                }
                throw new AssertionError();
            case 26:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readString();
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            case 27:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 28:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                C11281a0 mo18482b = mo18482b();
                parcel2.getClass();
                parcel2.writeNoException();
                if (mo18482b == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                mo18482b.writeToParcel(parcel2, 1);
                return true;
            case 29:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeTypedList(null);
                return true;
            case 30:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 31:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 32:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                throw new AssertionError();
            case 34:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readString();
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            case 35:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readString();
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            case 36:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                if (parcel.readInt() != 0) {
                }
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            case 37:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int mo18483d = mo18483d();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(mo18483d);
                return true;
            case 38:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readInt();
                throw new AssertionError();
            case 40:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readInt();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 41:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                if (parcel.readInt() != 0) {
                    C11262H.CREATOR.createFromParcel(parcel);
                }
                throw new AssertionError();
            case 42:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                if (parcel.readInt() != 0) {
                    C11262H.CREATOR.createFromParcel(parcel);
                }
                parcel.readInt();
                throw new AssertionError();
            case 43:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                if (parcel.readInt() != 0) {
                    C11262H.CREATOR.createFromParcel(parcel);
                }
                throw new AssertionError();
            case 44:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readInt();
                throw new AssertionError();
            case 45:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                mo18485o();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readInt();
                throw new AssertionError();
            case 47:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int mo18484n = mo18484n();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(mo18484n);
                return true;
            case AbstractC12295c.f51961f /* 48 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readInt();
                throw new AssertionError();
            case 49:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readFloat();
                throw new AssertionError();
            case 50:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                C11266L c11266l = (C11266L) weakReference.get();
                if (c11266l != null && (bundle = c11266l.f47908e) != null) {
                    bundle2 = new Bundle(bundle);
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (bundle2 == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundle2.writeToParcel(parcel2, 1);
                return true;
            case 51:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                if (parcel.readInt() != 0) {
                    C11283b0.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() != 0) {
                }
                throw new AssertionError();
            default:
                return super.onTransact(i8, parcel, parcel2, i9);
        }
    }

    @Override // p403u3.InterfaceC11289h
    /* renamed from: p1 */
    public final void mo18486p1(InterfaceC11287f interfaceC11287f) {
        C11266L c11266l = (C11266L) this.f47903e.get();
        if (c11266l == null || interfaceC11287f == null) {
            return;
        }
        c11266l.f47909f.register(interfaceC11287f, new C11274U(Binder.getCallingPid(), Binder.getCallingUid(), "android.media.session.MediaController"));
        synchronized (c11266l.f47907d) {
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

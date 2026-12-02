package p396t3;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import p003A2.C0070g0;
import p003A2.C0087p;
import p095L.RunnableC2755h;
import p159S4.AbstractC4069E1;
import p172U1.C4676a0;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p270f2.C7107T;
import p270f2.RunnableC7125f0;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p320k5.C9091K6;

/* renamed from: t3.g0 */
/* loaded from: classes3.dex */
public final class BinderC11075g0 extends Binder implements InterfaceC11089l {

    /* renamed from: e */
    public final WeakReference f47079e;

    public BinderC11075g0(C11046V c11046v) {
        attachInterface(this, "androidx.media3.session.IMediaController");
        this.f47079e = new WeakReference(c11046v);
    }

    /* renamed from: W */
    public static InterfaceC11089l m18204W(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC11089l)) {
            return (InterfaceC11089l) queryLocalInterface;
        }
        C11086k c11086k = new C11086k();
        c11086k.f47148e = iBinder;
        return c11086k;
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: B */
    public final void mo18205B(int i8, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            m18212P1(i8, C11110s.m18366a(bundle));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for LibraryResult", e3);
        }
    }

    /* renamed from: D0 */
    public final int m18206D0() {
        C11130y1 c11130y1;
        C11046V c11046v = (C11046V) this.f47079e.get();
        if (c11046v == null || (c11130y1 = c11046v.f46957m) == null) {
            return -1;
        }
        return c11130y1.f47383a.mo17987f();
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: D1 */
    public final void mo18207D1(int i8, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            AbstractC5622e.m9364k("MediaControllerStub", "Ignoring custom command with null args.");
            return;
        }
        try {
            m18215k0(new C7107T(i8, C11112s1.m18367a(bundle), bundle2));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for SessionCommand", e3);
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: G1 */
    public final void mo18208G1(int i8, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            int m18206D0 = m18206D0();
            if (m18206D0 == -1) {
                return;
            }
            try {
                m18215k0(new C0087p(C11094m1.m18299r(m18206D0, bundle), 20, new C11088k1(bundle2.getBoolean(C11088k1.f47155d, false), bundle2.getBoolean(C11088k1.f47156e, false))));
            } catch (RuntimeException e3) {
                AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for BundlingExclusions", e3);
            }
        } catch (RuntimeException e8) {
            AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for PlayerInfo", e8);
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: J1 */
    public final void mo18209J1(int i8, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            m18212P1(i8, C11124w1.m18392a(bundle));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for SessionResult", e3);
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: K0 */
    public final void mo18210K0(int i8, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            m18215k0(new C0070g0(27, C11083j.m18284a(bundle)));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaControllerStub", "Malformed Bundle for ConnectionResult. Disconnected from the session.", e3);
            mo18213a();
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: L1 */
    public final void mo18211L1(int i8, List list) {
        int i9 = 0;
        if (list == null) {
            return;
        }
        try {
            int m18206D0 = m18206D0();
            if (m18206D0 == -1) {
                return;
            }
            C8316O c8316o = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i10 = 0;
            int i11 = 0;
            while (i10 < list.size()) {
                Bundle bundle = (Bundle) list.get(i10);
                bundle.getClass();
                C11059b m18188d = C11059b.m18188d(m18206D0, bundle);
                int i12 = i11 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i11] = m18188d;
                i10++;
                i11 = i12;
            }
            m18215k0(new C11063c0(i8, AbstractC8318Q.m13920n(i11, objArr), i9));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e3);
        }
    }

    /* renamed from: P1 */
    public final void m18212P1(int i8, Object obj) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C11046V c11046v = (C11046V) this.f47079e.get();
            if (c11046v == null) {
                return;
            }
            c11046v.f46946b.m7298B(i8, obj);
            c11046v.f46945a.m18388Z0(new RunnableC2755h(c11046v, i8, 6));
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: a */
    public final void mo18213a() {
        m18215k0(new C9091K6(14));
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: f */
    public final void mo18214f(int i8, PendingIntent pendingIntent) {
        m18215k0(new C11069e0(i8, pendingIntent));
    }

    /* renamed from: k0 */
    public final void m18215k0(InterfaceC11072f0 interfaceC11072f0) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C11046V c11046v = (C11046V) this.f47079e.get();
            if (c11046v == null) {
                return;
            }
            AbstractC5617G.m9285b0(c11046v.f46945a.f47355q, new RunnableC7125f0(c11046v, 23, interfaceC11072f0));
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: m */
    public final void mo18216m(int i8) {
        m18215k0(new C9091K6(13));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        int readInt;
        String str;
        if (i8 >= 1 && i8 <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaController");
        }
        if (i8 == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaController");
            return true;
        }
        if (i8 == 4001) {
            parcel.readInt();
            String readString = parcel.readString();
            readInt = parcel.readInt();
            Bundle bundle = (Bundle) AbstractC11085j1.m18286a(parcel, Bundle.CREATOR);
            if (TextUtils.isEmpty(readString)) {
                AbstractC5622e.m9364k("MediaControllerStub", "onChildrenChanged(): Ignoring empty parentId");
            } else if (readInt < 0) {
                str = "onChildrenChanged(): Ignoring negative itemCount: ";
            } else {
                if (bundle != null) {
                    try {
                        C11078h0.m18223a(bundle);
                    } catch (RuntimeException e3) {
                        AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e3);
                    }
                }
                m18215k0(new C9091K6(15));
            }
            return true;
        }
        if (i8 != 4002) {
            switch (i8) {
                case 3001:
                    mo18210K0(parcel.readInt(), (Bundle) AbstractC11085j1.m18286a(parcel, Bundle.CREATOR));
                    return true;
                case 3002:
                    mo18209J1(parcel.readInt(), (Bundle) AbstractC11085j1.m18286a(parcel, Bundle.CREATOR));
                    return true;
                case 3003:
                    mo18205B(parcel.readInt(), (Bundle) AbstractC11085j1.m18286a(parcel, Bundle.CREATOR));
                    return true;
                case 3004:
                    mo18218u(parcel.readInt(), parcel.createTypedArrayList(Bundle.CREATOR));
                    return true;
                case 3005:
                    int readInt2 = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    mo18207D1(readInt2, (Bundle) AbstractC11085j1.m18286a(parcel, creator), (Bundle) AbstractC11085j1.m18286a(parcel, creator));
                    return true;
                case 3006:
                    parcel.readInt();
                    mo18213a();
                    return true;
                case 3007:
                    mo18219w0((Bundle) AbstractC11085j1.m18286a(parcel, Bundle.CREATOR), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3008:
                    mo18220y1(parcel.readInt(), (Bundle) AbstractC11085j1.m18286a(parcel, Bundle.CREATOR));
                    return true;
                case 3009:
                    mo18217t1(parcel.readInt(), (Bundle) AbstractC11085j1.m18286a(parcel, Bundle.CREATOR));
                    return true;
                case 3010:
                    parcel.readInt();
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    Bundle bundle2 = (Bundle) AbstractC11085j1.m18286a(parcel, creator2);
                    Bundle bundle3 = (Bundle) AbstractC11085j1.m18286a(parcel, creator2);
                    if (bundle2 != null && bundle3 != null) {
                        try {
                            try {
                                m18215k0(new C0087p(C11115t1.m18370a(bundle2), 21, C4676a0.m7754b(bundle3)));
                                break;
                            } catch (RuntimeException e8) {
                                AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for Commands", e8);
                                break;
                            }
                        } catch (RuntimeException e9) {
                            AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for SessionCommands", e9);
                            break;
                        }
                    }
                    break;
                case 3011:
                    mo18216m(parcel.readInt());
                    return true;
                case 3012:
                    parcel.readInt();
                    Bundle bundle4 = (Bundle) AbstractC11085j1.m18286a(parcel, Bundle.CREATOR);
                    if (bundle4 == null) {
                        AbstractC5622e.m9364k("MediaControllerStub", "Ignoring null Bundle for extras");
                        return true;
                    }
                    m18215k0(new C0070g0(26, bundle4));
                    return true;
                case 3013:
                    int readInt3 = parcel.readInt();
                    Parcelable.Creator creator3 = Bundle.CREATOR;
                    mo18208G1(readInt3, (Bundle) AbstractC11085j1.m18286a(parcel, creator3), (Bundle) AbstractC11085j1.m18286a(parcel, creator3));
                    return true;
                case 3014:
                    mo18214f(parcel.readInt(), (PendingIntent) AbstractC11085j1.m18286a(parcel, PendingIntent.CREATOR));
                    return true;
                case 3015:
                    try {
                        m18215k0(new C9091K6(parcel.readInt(), C11118u1.m18371a((Bundle) AbstractC11085j1.m18286a(parcel, Bundle.CREATOR))));
                        break;
                    } catch (RuntimeException e10) {
                        AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for SessionError", e10);
                        break;
                    }
                case 3016:
                    mo18211L1(parcel.readInt(), parcel.createTypedArrayList(Bundle.CREATOR));
                    return true;
                default:
                    return super.onTransact(i8, parcel, parcel2, i9);
            }
        } else {
            parcel.readInt();
            String readString2 = parcel.readString();
            readInt = parcel.readInt();
            Bundle bundle5 = (Bundle) AbstractC11085j1.m18286a(parcel, Bundle.CREATOR);
            if (TextUtils.isEmpty(readString2)) {
                AbstractC5622e.m9364k("MediaControllerStub", "onSearchResultChanged(): Ignoring empty query");
            } else if (readInt < 0) {
                str = "onSearchResultChanged(): Ignoring negative itemCount: ";
            } else {
                if (bundle5 != null) {
                    try {
                        C11078h0.m18223a(bundle5);
                    } catch (RuntimeException e11) {
                        AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e11);
                    }
                }
                m18215k0(new C9091K6(15));
            }
        }
        return true;
        AbstractC4069E1.m7235u(str, readInt, "MediaControllerStub");
        return true;
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: t1 */
    public final void mo18217t1(int i8, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            m18215k0(new C11066d0(C4676a0.m7754b(bundle)));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for Commands", e3);
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: u */
    public final void mo18218u(int i8, List list) {
        int i9 = 1;
        if (list == null) {
            return;
        }
        try {
            int m18206D0 = m18206D0();
            if (m18206D0 == -1) {
                return;
            }
            C8316O c8316o = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i10 = 0;
            int i11 = 0;
            while (i10 < list.size()) {
                Bundle bundle = (Bundle) list.get(i10);
                bundle.getClass();
                C11059b m18188d = C11059b.m18188d(m18206D0, bundle);
                int i12 = i11 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i11] = m18188d;
                i10++;
                i11 = i12;
            }
            m18215k0(new C11063c0(i8, AbstractC8318Q.m13920n(i11, objArr), i9));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e3);
        }
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: w0 */
    public final void mo18219w0(Bundle bundle, int i8, boolean z8) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(C11088k1.f47155d, z8);
        bundle2.putBoolean(C11088k1.f47156e, true);
        mo18208G1(i8, bundle, bundle2);
    }

    @Override // p396t3.InterfaceC11089l
    /* renamed from: y1 */
    public final void mo18220y1(int i8, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            m18215k0(new C0070g0(25, C11121v1.m18382b(bundle)));
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MediaControllerStub", "Ignoring malformed Bundle for SessionPositionInfo", e3);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

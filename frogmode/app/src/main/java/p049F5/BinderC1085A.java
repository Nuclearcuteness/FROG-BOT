package p049F5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.C6062z;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.internal.cast.AbstractC6753u;
import com.google.android.gms.internal.cast.C6693f;
import java.util.HashSet;
import java.util.Iterator;
import p026D.C0478A;
import p040E5.C0867C;
import p040E5.C0872H;
import p040E5.C0881i;
import p058G5.C1305h;
import p067H5.AsyncTaskC1475b;
import p067H5.C1483j;
import p083J5.C1930b;
import p118N5.C3192l;
import p134P5.AbstractC3556s;
import p185V5.BinderC5038b;
import p185V5.InterfaceC5037a;
import p229a6.AbstractBinderC6024a;
import p283g6.InterfaceC7513a;
import p403u3.C11272S;

/* renamed from: F5.A */
/* loaded from: classes3.dex */
public final class BinderC1085A extends AbstractBinderC6024a {

    /* renamed from: f */
    public final /* synthetic */ int f3840f = 2;

    /* renamed from: g */
    public final /* synthetic */ Object f3841g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1085A(C1096d c1096d) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", 1);
        this.f3841g = c1096d;
    }

    @Override // p229a6.AbstractBinderC6024a
    /* renamed from: P1 */
    public final boolean mo2177P1(int i8, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        int i9 = 5;
        int i10 = 4;
        Object obj = this.f3841g;
        final int i11 = 1;
        final int i12 = 0;
        switch (this.f3840f) {
            case 0:
                AbstractC1099g abstractC1099g = (AbstractC1099g) obj;
                switch (i8) {
                    case 1:
                        BinderC5038b binderC5038b = new BinderC5038b(abstractC1099g);
                        parcel2.writeNoException();
                        AbstractC6753u.m12047d(parcel2, binderC5038b);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) AbstractC6753u.m12044a(parcel, Bundle.CREATOR);
                        AbstractC6753u.m12045b(parcel);
                        ((C1096d) abstractC1099g).m2211g(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) AbstractC6753u.m12044a(parcel, Bundle.CREATOR);
                        AbstractC6753u.m12045b(parcel);
                        ((C1096d) abstractC1099g).m2211g(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i13 = AbstractC6753u.f27176a;
                        int i14 = parcel.readInt() != 0 ? 1 : 0;
                        AbstractC6753u.m12045b(parcel);
                        C1096d c1096d = (C1096d) abstractC1099g;
                        InterfaceC1110r interfaceC1110r = c1096d.f3891e;
                        if (interfaceC1110r != null) {
                            try {
                                C1108p c1108p = (C1108p) interfaceC1110r;
                                Parcel m9630k0 = c1108p.m9630k0();
                                m9630k0.writeInt(i14);
                                m9630k0.writeInt(0);
                                c1108p.m9627P1(m9630k0, 6);
                            } catch (RemoteException e3) {
                                C1096d.f3888m.m3976a(e3, "Unable to call %s on %s.", "disconnectFromDevice", InterfaceC1110r.class.getSimpleName());
                            }
                            c1096d.m2212a(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        C1096d c1096d2 = (C1096d) abstractC1099g;
                        c1096d2.getClass();
                        AbstractC3556s.m6541b();
                        C1305h c1305h = c1096d2.f3896j;
                        long m2759f = c1305h == null ? 0L : c1305h.m2759f() - c1096d2.f3896j.m2754a();
                        parcel2.writeNoException();
                        parcel2.writeLong(m2759f);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) AbstractC6753u.m12044a(parcel, Bundle.CREATOR);
                        AbstractC6753u.m12045b(parcel);
                        C1096d c1096d3 = (C1096d) abstractC1099g;
                        c1096d3.getClass();
                        c1096d3.f3897k = CastDevice.m11601b(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) AbstractC6753u.m12044a(parcel, Bundle.CREATOR);
                        AbstractC6753u.m12045b(parcel);
                        C1096d c1096d4 = (C1096d) abstractC1099g;
                        c1096d4.getClass();
                        c1096d4.f3897k = CastDevice.m11601b(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) AbstractC6753u.m12044a(parcel, Bundle.CREATOR);
                        AbstractC6753u.m12045b(parcel);
                        C1096d c1096d5 = (C1096d) abstractC1099g;
                        c1096d5.getClass();
                        CastDevice m11601b = CastDevice.m11601b(bundle5);
                        if (m11601b != null && !m11601b.equals(c1096d5.f3897k)) {
                            String str = m11601b.f26627p;
                            boolean z8 = !TextUtils.isEmpty(str) && ((castDevice2 = c1096d5.f3897k) == null || !TextUtils.equals(castDevice2.f26627p, str));
                            c1096d5.f3897k = m11601b;
                            C1096d.f3888m.m3977b("update to device (%s) with name %s", m11601b, true != z8 ? "unchanged" : "changed");
                            if (z8 && (castDevice = c1096d5.f3897k) != null) {
                                C1483j c1483j = c1096d5.f3894h;
                                if (c1483j != null) {
                                    C1930b c1930b = C1483j.f5183v;
                                    Log.i(c1930b.f6967a, c1930b.m3979d("update Cast device to %s", castDevice));
                                    c1483j.f5198o = castDevice;
                                    c1483j.m3173b();
                                }
                                Iterator it = new HashSet(c1096d5.f3890d).iterator();
                                while (it.hasNext()) {
                                    ((C1092H) it.next()).getClass();
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                }
            case 1:
                C6693f c6693f = (C6693f) obj;
                if (i8 == 1) {
                    String readString = parcel.readString();
                    AbstractC6753u.m12045b(parcel);
                    c6693f.getClass();
                    InterfaceC5037a m2214c = new C1096d(c6693f.f27011a, c6693f.f27012b, readString, c6693f.f27014d, c6693f.f27015e, new C1483j(c6693f.f27011a, c6693f.f27014d, c6693f.f27015e)).m2214c();
                    parcel2.writeNoException();
                    AbstractC6753u.m12047d(parcel2, m2214c);
                    break;
                } else if (i8 == 2) {
                    boolean z9 = c6693f.f27014d.f3878q;
                    parcel2.writeNoException();
                    int i15 = AbstractC6753u.f27176a;
                    parcel2.writeInt(z9 ? 1 : 0);
                    break;
                } else if (i8 == 3) {
                    String str2 = c6693f.f27012b;
                    parcel2.writeNoException();
                    parcel2.writeString(str2);
                    break;
                } else if (i8 == 4) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                }
                break;
            case 2:
                C1096d c1096d6 = (C1096d) obj;
                if (i8 == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    AbstractC6753u.m12045b(parcel);
                    C0872H c0872h = c1096d6.f3895i;
                    if (c0872h != null && c0872h.m1960j()) {
                        C0872H c0872h2 = c1096d6.f3895i;
                        C3192l m5577b = C3192l.m5577b();
                        m5577b.f11531d = new C0867C(c0872h2, readString2, readString3, i12);
                        m5577b.f11530c = 8407;
                        c0872h2.m5472c(1, m5577b.m5578a()).m1209a(new InterfaceC7513a(this) { // from class: F5.G

                            /* renamed from: n */
                            public final /* synthetic */ BinderC1085A f3851n;

                            {
                                this.f3851n = this;
                            }

                            @Override // p283g6.InterfaceC7513a
                            /* renamed from: c */
                            public final void mo2192c(C0478A c0478a) {
                                switch (i11) {
                                    case 0:
                                        C1096d.m2209f((C1096d) this.f3851n.f3841g, "launchApplication", c0478a);
                                        break;
                                    default:
                                        C1096d.m2209f((C1096d) this.f3851n.f3841g, "joinApplication", c0478a);
                                        break;
                                }
                            }
                        });
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i8 == 2) {
                    String readString4 = parcel.readString();
                    C0881i c0881i = (C0881i) AbstractC6753u.m12044a(parcel, C0881i.CREATOR);
                    AbstractC6753u.m12045b(parcel);
                    C0872H c0872h3 = c1096d6.f3895i;
                    if (c0872h3 != null && c0872h3.m1960j()) {
                        C0872H c0872h4 = c1096d6.f3895i;
                        C3192l m5577b2 = C3192l.m5577b();
                        m5577b2.f11531d = new C6062z(c0872h4, readString4, c0881i, i9);
                        m5577b2.f11530c = 8406;
                        c0872h4.m5472c(1, m5577b2.m5578a()).m1209a(new InterfaceC7513a(this) { // from class: F5.G

                            /* renamed from: n */
                            public final /* synthetic */ BinderC1085A f3851n;

                            {
                                this.f3851n = this;
                            }

                            @Override // p283g6.InterfaceC7513a
                            /* renamed from: c */
                            public final void mo2192c(C0478A c0478a) {
                                switch (i12) {
                                    case 0:
                                        C1096d.m2209f((C1096d) this.f3851n.f3841g, "launchApplication", c0478a);
                                        break;
                                    default:
                                        C1096d.m2209f((C1096d) this.f3851n.f3841g, "joinApplication", c0478a);
                                        break;
                                }
                            }
                        });
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i8 == 3) {
                    String readString5 = parcel.readString();
                    AbstractC6753u.m12045b(parcel);
                    C0872H c0872h5 = c1096d6.f3895i;
                    if (c0872h5 != null && c0872h5.m1960j()) {
                        C0872H c0872h6 = c1096d6.f3895i;
                        C3192l m5577b3 = C3192l.m5577b();
                        m5577b3.f11531d = new C11272S(c0872h6, i10, readString5);
                        m5577b3.f11530c = 8409;
                        c0872h6.m5472c(1, m5577b3.m5578a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i8 == 4) {
                    int readInt = parcel.readInt();
                    AbstractC6753u.m12045b(parcel);
                    C1096d.m2208e(c1096d6, readInt);
                    parcel2.writeNoException();
                    break;
                } else if (i8 == 5) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                }
                break;
            default:
                if (i8 == 1) {
                    long readLong = parcel.readLong();
                    long readLong2 = parcel.readLong();
                    AbstractC6753u.m12045b(parcel);
                    ((AsyncTaskC1475b) obj).publishProgress(Long.valueOf(readLong), Long.valueOf(readLong2));
                    parcel2.writeNoException();
                    break;
                } else if (i8 == 2) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1085A(AbstractC1099g abstractC1099g) {
        super("com.google.android.gms.cast.framework.ISessionProxy", 1);
        this.f3841g = abstractC1099g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1085A(AsyncTaskC1475b asyncTaskC1475b) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", 1);
        this.f3841g = asyncTaskC1475b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1085A(C6693f c6693f) {
        super("com.google.android.gms.cast.framework.ISessionProvider", 1);
        this.f3841g = c6693f;
    }
}

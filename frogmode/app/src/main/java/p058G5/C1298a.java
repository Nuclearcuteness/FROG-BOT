package p058G5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import p023C5.C0463a;
import p083J5.C1930b;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;
import p185V5.BinderC5038b;
import p185V5.InterfaceC5037a;

/* renamed from: G5.a */
/* loaded from: classes3.dex */
public final class C1298a extends AbstractC3703a {

    /* renamed from: m */
    public final String f4435m;

    /* renamed from: n */
    public final String f4436n;

    /* renamed from: o */
    public final C1313p f4437o;

    /* renamed from: p */
    public final C1303f f4438p;

    /* renamed from: q */
    public final boolean f4439q;

    /* renamed from: r */
    public final boolean f4440r;

    /* renamed from: s */
    public static final C1930b f4434s = new C1930b("CastMediaOptions", null);
    public static final Parcelable.Creator<C1298a> CREATOR = new C0463a(7);

    public C1298a(String str, String str2, IBinder iBinder, C1303f c1303f, boolean z8, boolean z9) {
        C1313p c1313p;
        this.f4435m = str;
        this.f4436n = str2;
        if (iBinder == null) {
            c1313p = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            c1313p = queryLocalInterface instanceof C1313p ? (C1313p) queryLocalInterface : new C1313p(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", 2);
        }
        this.f4437o = c1313p;
        this.f4438p = c1303f;
        this.f4439q = z8;
        this.f4440r = z9;
    }

    /* renamed from: b */
    public final void m2677b() {
        C1313p c1313p = this.f4437o;
        if (c1313p != null) {
            try {
                Parcel m9626D0 = c1313p.m9626D0(c1313p.m9630k0(), 2);
                InterfaceC5037a m8218Q1 = BinderC5038b.m8218Q1(m9626D0.readStrongBinder());
                m9626D0.recycle();
                if (BinderC5038b.m8219R1(m8218Q1) == null) {
                } else {
                    throw new ClassCastException();
                }
            } catch (RemoteException e3) {
                f4434s.m3976a(e3, "Unable to call %s on %s.", "getWrappedClientObject", C1313p.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, this.f4435m);
        AbstractC1957d.m4058S(parcel, 3, this.f4436n);
        C1313p c1313p = this.f4437o;
        AbstractC1957d.m4054O(parcel, 4, c1313p == null ? null : c1313p.f23054f);
        AbstractC1957d.m4057R(parcel, 5, this.f4438p, i8);
        AbstractC1957d.m4065Z(parcel, 6, 4);
        parcel.writeInt(this.f4439q ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 7, 4);
        parcel.writeInt(this.f4440r ? 1 : 0);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

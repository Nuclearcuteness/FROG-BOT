package p242c;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import p134P5.C3563z;

/* renamed from: c.d */
/* loaded from: classes3.dex */
public class C6442d implements Parcelable {
    public static final Parcelable.Creator<C6442d> CREATOR = new C3563z(8);

    /* renamed from: m */
    public InterfaceC6440b f25968m;

    /* renamed from: b */
    public final void m11053b(int i8, Bundle bundle) {
        InterfaceC6440b interfaceC6440b = this.f25968m;
        if (interfaceC6440b != null) {
            try {
                interfaceC6440b.mo11052K1(i8, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        synchronized (this) {
            try {
                if (this.f25968m == null) {
                    this.f25968m = new BinderC6441c(this);
                }
                parcel.writeStrongBinder(this.f25968m.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void mo9888a(int i8, Bundle bundle) {
    }
}

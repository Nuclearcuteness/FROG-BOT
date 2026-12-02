package p220Z5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: Z5.a */
/* loaded from: classes3.dex */
public abstract class AbstractC5843a implements IInterface {

    /* renamed from: e */
    public final /* synthetic */ int f23053e;

    /* renamed from: f */
    public final IBinder f23054f;

    /* renamed from: g */
    public final String f23055g;

    public /* synthetic */ AbstractC5843a(IBinder iBinder, String str, int i8) {
        this.f23053e = i8;
        this.f23054f = iBinder;
        this.f23055g = str;
    }

    /* renamed from: D0 */
    public Parcel m9626D0(Parcel parcel, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f23054f.transact(i8, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e3) {
                obtain.recycle();
                throw e3;
            }
        } finally {
            parcel.recycle();
        }
    }

    /* renamed from: P1 */
    public void m9627P1(Parcel parcel, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f23054f.transact(i8, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: Q1 */
    public void m9628Q1(Parcel parcel, int i8) {
        try {
            this.f23054f.transact(i8, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    /* renamed from: W */
    public Parcel m9629W(Parcel parcel, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f23054f.transact(i8, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e3) {
                obtain.recycle();
                throw e3;
            }
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f23053e) {
        }
        return this.f23054f;
    }

    /* renamed from: k0 */
    public Parcel m9630k0() {
        switch (this.f23053e) {
            case 1:
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(this.f23055g);
                return obtain;
            default:
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(this.f23055g);
                return obtain2;
        }
    }
}

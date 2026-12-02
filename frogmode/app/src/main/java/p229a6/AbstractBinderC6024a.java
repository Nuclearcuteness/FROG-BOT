package p229a6;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p118N5.BinderC3178A;
import p220Z5.AbstractC5844b;
import p274f6.C7324e;
import p339m6.RunnableC10201z;

/* renamed from: a6.a */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC6024a extends Binder implements IInterface {

    /* renamed from: e */
    public final /* synthetic */ int f24021e;

    /* renamed from: P1 */
    public boolean mo2177P1(int i8, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i8 = this.f24021e;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        switch (this.f24021e) {
            case 0:
                if (i8 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i8, parcel, parcel2, i9)) {
                    return true;
                }
                return mo2177P1(i8, parcel, parcel2);
            case 1:
                if (i8 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i8, parcel, parcel2, i9)) {
                    return true;
                }
                return mo2177P1(i8, parcel, parcel2);
            default:
                if (i8 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i8, parcel, parcel2, i9)) {
                    return true;
                }
                switch (i8) {
                    case 3:
                        AbstractC5844b.m9632b(parcel);
                        break;
                    case 4:
                        AbstractC5844b.m9632b(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        AbstractC5844b.m9632b(parcel);
                        break;
                    case 7:
                        AbstractC5844b.m9632b(parcel);
                        break;
                    case 8:
                        C7324e c7324e = (C7324e) AbstractC5844b.m9631a(parcel, C7324e.CREATOR);
                        AbstractC5844b.m9632b(parcel);
                        BinderC3178A binderC3178A = (BinderC3178A) this;
                        binderC3178A.f11487g.post(new RunnableC10201z((Object) binderC3178A, false, (Object) c7324e, 6));
                        break;
                    case 9:
                        AbstractC5844b.m9632b(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public AbstractBinderC6024a(String str, int i8) {
        this.f24021e = i8;
        switch (i8) {
            case 1:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }
}

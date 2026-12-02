package p047F3;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;
import p195W6.AbstractC5444k;

/* renamed from: F3.m */
/* loaded from: classes3.dex */
public final class BinderC1074m extends Binder implements InterfaceC1070i {

    /* renamed from: e */
    public final /* synthetic */ MultiInstanceInvalidationService f3800e;

    public BinderC1074m(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f3800e = multiInstanceInvalidationService;
        attachInterface(this, InterfaceC1070i.f3781b);
    }

    /* renamed from: W */
    public final void m2154W(int i8, String[] strArr) {
        AbstractC5444k.m9028h(strArr, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f3800e;
        synchronized (multiInstanceInvalidationService.f25383o) {
            String str = (String) multiInstanceInvalidationService.f25382n.get(Integer.valueOf(i8));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int beginBroadcast = multiInstanceInvalidationService.f25383o.beginBroadcast();
            for (int i9 = 0; i9 < beginBroadcast; i9++) {
                try {
                    Object broadcastCookie = multiInstanceInvalidationService.f25383o.getBroadcastCookie(i9);
                    AbstractC5444k.m9026f(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                    Integer num = (Integer) broadcastCookie;
                    int intValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.f25382n.get(num);
                    if (i8 != intValue && str.equals(str2)) {
                        try {
                            ((InterfaceC1069h) multiInstanceInvalidationService.f25383o.getBroadcastItem(i9)).mo2147h0(strArr);
                        } catch (RemoteException e3) {
                            Log.w("ROOM", "Error invoking a remote callback", e3);
                        }
                    }
                } finally {
                    multiInstanceInvalidationService.f25383o.finishBroadcast();
                }
            }
        }
    }

    /* renamed from: k0 */
    public final int m2155k0(InterfaceC1069h interfaceC1069h, String str) {
        AbstractC5444k.m9028h(interfaceC1069h, "callback");
        int i8 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f3800e;
        synchronized (multiInstanceInvalidationService.f25383o) {
            try {
                int i9 = multiInstanceInvalidationService.f25381m + 1;
                multiInstanceInvalidationService.f25381m = i9;
                if (multiInstanceInvalidationService.f25383o.register(interfaceC1069h, Integer.valueOf(i9))) {
                    multiInstanceInvalidationService.f25382n.put(Integer.valueOf(i9), str);
                    i8 = i9;
                } else {
                    multiInstanceInvalidationService.f25381m--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i8;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        String str = InterfaceC1070i.f3781b;
        if (i8 >= 1 && i8 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i8 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        InterfaceC1069h interfaceC1069h = null;
        InterfaceC1069h interfaceC1069h2 = null;
        if (i8 == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(InterfaceC1069h.f3780a);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC1069h)) {
                    C1068g c1068g = new C1068g();
                    c1068g.f3779e = readStrongBinder;
                    interfaceC1069h = c1068g;
                } else {
                    interfaceC1069h = (InterfaceC1069h) queryLocalInterface;
                }
            }
            int m2155k0 = m2155k0(interfaceC1069h, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(m2155k0);
            return true;
        }
        if (i8 != 2) {
            if (i8 != 3) {
                return super.onTransact(i8, parcel, parcel2, i9);
            }
            m2154W(parcel.readInt(), parcel.createStringArray());
            return true;
        }
        IBinder readStrongBinder2 = parcel.readStrongBinder();
        if (readStrongBinder2 != null) {
            IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface(InterfaceC1069h.f3780a);
            if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof InterfaceC1069h)) {
                C1068g c1068g2 = new C1068g();
                c1068g2.f3779e = readStrongBinder2;
                interfaceC1069h2 = c1068g2;
            } else {
                interfaceC1069h2 = (InterfaceC1069h) queryLocalInterface2;
            }
        }
        int readInt = parcel.readInt();
        AbstractC5444k.m9028h(interfaceC1069h2, "callback");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f3800e;
        synchronized (multiInstanceInvalidationService.f25383o) {
            multiInstanceInvalidationService.f25383o.unregister(interfaceC1069h2);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

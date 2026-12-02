package p203X5;

import android.os.IBinder;
import android.os.IInterface;
import p240b6.AbstractBinderC6427a;

/* renamed from: X5.b */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC5666b extends AbstractBinderC6427a implements InterfaceC5667c {
    public static InterfaceC5667c asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        return queryLocalInterface instanceof InterfaceC5667c ? (InterfaceC5667c) queryLocalInterface : new C5665a(iBinder);
    }
}

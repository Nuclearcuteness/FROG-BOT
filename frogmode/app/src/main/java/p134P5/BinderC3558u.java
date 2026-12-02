package p134P5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC6568a;
import p229a6.AbstractBinderC6024a;
import p229a6.AbstractC6025b;

/* renamed from: P5.u */
/* loaded from: classes3.dex */
public final class BinderC3558u extends AbstractBinderC6024a {

    /* renamed from: f */
    public AbstractC6568a f12916f;

    /* renamed from: g */
    public final int f12917g;

    public BinderC3558u(AbstractC6568a abstractC6568a, int i8) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 0);
        this.f12916f = abstractC6568a;
        this.f12917g = i8;
    }

    @Override // p229a6.AbstractBinderC6024a
    /* renamed from: P1 */
    public final boolean mo2177P1(int i8, Parcel parcel, Parcel parcel2) {
        if (i8 == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) AbstractC6025b.m9885a(parcel, Bundle.CREATOR);
            AbstractC6025b.m9886b(parcel);
            AbstractC3556s.m6545f(this.f12916f, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f12916f.mo4027j(readInt, readStrongBinder, bundle, this.f12917g);
            this.f12916f = null;
        } else if (i8 == 2) {
            parcel.readInt();
            AbstractC6025b.m9886b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i8 != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            C3562y c3562y = (C3562y) AbstractC6025b.m9885a(parcel, C3562y.CREATOR);
            AbstractC6025b.m9886b(parcel);
            AbstractC6568a abstractC6568a = this.f12916f;
            AbstractC3556s.m6545f(abstractC6568a, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            AbstractC3556s.m6544e(c3562y);
            abstractC6568a.f26721H = c3562y;
            if (abstractC6568a.mo4030k()) {
                C3541d c3541d = c3562y.f12926p;
                C3545h m6528b = C3545h.m6528b();
                C3546i c3546i = c3541d == null ? null : c3541d.f12849m;
                synchronized (m6528b) {
                    if (c3546i == null) {
                        c3546i = C3545h.f12881c;
                    } else {
                        C3546i c3546i2 = (C3546i) m6528b.f12882a;
                        if (c3546i2 != null) {
                            if (c3546i2.f12883m < c3546i.f12883m) {
                            }
                        }
                    }
                    m6528b.f12882a = c3546i;
                }
            }
            Bundle bundle2 = c3562y.f12923m;
            AbstractC3556s.m6545f(this.f12916f, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f12916f.mo4027j(readInt2, readStrongBinder2, bundle2, this.f12917g);
            this.f12916f = null;
        }
        parcel2.writeNoException();
        return true;
    }
}

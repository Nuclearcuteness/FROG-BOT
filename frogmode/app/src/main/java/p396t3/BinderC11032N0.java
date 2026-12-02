package p396t3;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p199X1.AbstractC5622e;
import p403u3.C11274U;
import p403u3.C11277X;

/* renamed from: t3.N0 */
/* loaded from: classes3.dex */
public final class BinderC11032N0 extends Binder implements InterfaceC11101p {

    /* renamed from: e */
    public final WeakReference f46899e;

    /* renamed from: f */
    public final Handler f46900f;

    /* renamed from: g */
    public final Set f46901g;

    public BinderC11032N0(AbstractServiceC11034O0 abstractServiceC11034O0) {
        attachInterface(this, "androidx.media3.session.IMediaSessionService");
        this.f46899e = new WeakReference(abstractServiceC11034O0);
        this.f46900f = new Handler(abstractServiceC11034O0.getApplicationContext().getMainLooper());
        this.f46901g = Collections.synchronizedSet(new HashSet());
    }

    /* renamed from: W */
    public static InterfaceC11101p m18030W(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSessionService");
        if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC11101p)) {
            return (InterfaceC11101p) queryLocalInterface;
        }
        C11098o c11098o = new C11098o();
        c11098o.f47253e = iBinder;
        return c11098o;
    }

    @Override // p396t3.InterfaceC11101p
    /* renamed from: Z */
    public final void mo18031Z(InterfaceC11089l interfaceC11089l, Bundle bundle) {
        if (interfaceC11089l == null || bundle == null) {
            AbstractC11085j1.m18292g(interfaceC11089l);
            return;
        }
        try {
            C11077h m18221a = C11077h.m18221a(bundle);
            AbstractServiceC11034O0 abstractServiceC11034O0 = (AbstractServiceC11034O0) this.f46899e.get();
            if (abstractServiceC11034O0 == null) {
                AbstractC11085j1.m18292g(interfaceC11089l);
                return;
            }
            int callingPid = Binder.getCallingPid();
            int callingUid = Binder.getCallingUid();
            long clearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = m18221a.f47089d;
            }
            C11274U c11274u = new C11274U(callingPid, callingUid, m18221a.f47088c);
            boolean m18524b = C11277X.m18523a(abstractServiceC11034O0.getApplicationContext()).m18524b(c11274u);
            this.f46901g.add(interfaceC11089l);
            try {
                this.f46900f.post(new RunnableC11081i0(1, this, interfaceC11089l, c11274u, m18221a, m18524b));
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e3) {
            AbstractC5622e.m9365l("MSessionService", "Ignoring malformed Bundle for ConnectionRequest", e3);
            AbstractC11085j1.m18292g(interfaceC11089l);
        }
    }

    /* renamed from: k0 */
    public final void m18032k0() {
        this.f46899e.clear();
        this.f46900f.removeCallbacksAndMessages(null);
        Set set = this.f46901g;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            AbstractC11085j1.m18292g((InterfaceC11089l) it.next());
        }
        set.clear();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 >= 1 && i8 <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSessionService");
        }
        if (i8 == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSessionService");
            return true;
        }
        if (i8 != 3001) {
            return super.onTransact(i8, parcel, parcel2, i9);
        }
        mo18031Z(BinderC11075g0.m18204W(parcel.readStrongBinder()), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}

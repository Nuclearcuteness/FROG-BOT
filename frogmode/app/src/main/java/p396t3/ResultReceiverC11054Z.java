package p396t3;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
import p140Q3.AbstractC3656a;
import p339m6.C10173M;
import p403u3.BinderC11265K;
import p403u3.C11256B;
import p403u3.C11271Q;
import p403u3.C11288g;
import p403u3.InterfaceC11289h;

/* renamed from: t3.Z */
/* loaded from: classes3.dex */
public final class ResultReceiverC11054Z extends ResultReceiver {

    /* renamed from: m */
    public final /* synthetic */ int f46983m = 0;

    /* renamed from: n */
    public final Object f46984n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultReceiverC11054Z(Handler handler, C10173M c10173m) {
        super(handler);
        this.f46984n = c10173m;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i8, Bundle bundle) {
        InterfaceC11289h interfaceC11289h;
        switch (this.f46983m) {
            case 0:
                if (bundle == null) {
                    bundle = Bundle.EMPTY;
                }
                ((C10173M) this.f46984n).m16290n(new C11124w1(i8, bundle));
                return;
            default:
                C11256B c11256b = (C11256B) ((WeakReference) this.f46984n).get();
                if (c11256b == null || bundle == null) {
                    return;
                }
                synchronized (c11256b.f47880b) {
                    C11271Q c11271q = c11256b.f47883e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = BinderC11265K.f47902f;
                    if (binder == null) {
                        interfaceC11289h = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC11289h)) {
                            C11288g c11288g = new C11288g();
                            c11288g.f47968e = binder;
                            interfaceC11289h = c11288g;
                        } else {
                            interfaceC11289h = (InterfaceC11289h) queryLocalInterface;
                        }
                    }
                    c11271q.m18493b(interfaceC11289h);
                    c11256b.f47883e.m18494c(AbstractC3656a.m6781F(bundle));
                    c11256b.m18476a();
                }
                return;
        }
    }

    public ResultReceiverC11054Z(C11256B c11256b) {
        super(null);
        this.f46984n = new WeakReference(c11256b);
    }
}

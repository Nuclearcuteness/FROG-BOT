package p134P5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.AbstractC6568a;

/* renamed from: P5.v */
/* loaded from: classes3.dex */
public final class ServiceConnectionC3559v implements ServiceConnection {

    /* renamed from: m */
    public final int f12918m;

    /* renamed from: n */
    public final /* synthetic */ AbstractC6568a f12919n;

    public ServiceConnectionC3559v(AbstractC6568a abstractC6568a, int i8) {
        this.f12919n = abstractC6568a;
        this.f12918m = i8;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC6568a abstractC6568a = this.f12919n;
        if (iBinder == null) {
            AbstractC6568a.m11619l(abstractC6568a);
            return;
        }
        synchronized (abstractC6568a.f26731t) {
            try {
                AbstractC6568a abstractC6568a2 = this.f12919n;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC6568a2.f26732u = (queryLocalInterface == null || !(queryLocalInterface instanceof C3555r)) ? new C3555r(iBinder) : (C3555r) queryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC6568a abstractC6568a3 = this.f12919n;
        int i8 = this.f12918m;
        abstractC6568a3.getClass();
        C3561x c3561x = new C3561x(abstractC6568a3, 0);
        HandlerC3557t handlerC3557t = abstractC6568a3.f26729r;
        handlerC3557t.sendMessage(handlerC3557t.obtainMessage(7, i8, -1, c3561x));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC6568a abstractC6568a;
        synchronized (this.f12919n.f26731t) {
            abstractC6568a = this.f12919n;
            abstractC6568a.f26732u = null;
        }
        int i8 = this.f12918m;
        HandlerC3557t handlerC3557t = abstractC6568a.f26729r;
        handlerC3557t.sendMessage(handlerC3557t.obtainMessage(6, i8, 1));
    }
}

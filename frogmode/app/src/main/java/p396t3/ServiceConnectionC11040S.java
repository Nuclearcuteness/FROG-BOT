package p396t3;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import p199X1.AbstractC5622e;
import p304j$.util.Objects;
import p335m2.RunnableC10124e;

/* renamed from: t3.S */
/* loaded from: classes3.dex */
public final class ServiceConnectionC11040S implements ServiceConnection {

    /* renamed from: m */
    public final Bundle f46923m;

    /* renamed from: n */
    public final /* synthetic */ C11046V f46924n;

    public ServiceConnectionC11040S(C11046V c11046v, Bundle bundle) {
        this.f46924n = c11046v;
        this.f46923m = bundle;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        C11122w c11122w = this.f46924n.f46945a;
        Objects.requireNonNull(c11122w);
        c11122w.m18388Z0(new RunnableC10124e(7, c11122w));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        RunnableC10124e runnableC10124e;
        C11046V c11046v = this.f46924n;
        try {
            try {
                boolean equals = c11046v.f46949e.f47383a.mo17991s().equals(componentName.getPackageName());
                C11122w c11122w = c11046v.f46945a;
                if (equals) {
                    InterfaceC11101p m18030W = BinderC11032N0.m18030W(iBinder);
                    if (m18030W != null) {
                        String packageName = c11046v.f46948d.getPackageName();
                        int myPid = Process.myPid();
                        Bundle bundle = this.f46923m;
                        c11122w.getClass();
                        m18030W.mo18031Z(c11046v.f46947c, new C11077h(packageName, myPid, bundle).m18222b());
                        return;
                    }
                    AbstractC5622e.m9357d("MCImplBase", "Service interface is missing.");
                    Objects.requireNonNull(c11122w);
                    runnableC10124e = new RunnableC10124e(7, c11122w);
                } else {
                    AbstractC5622e.m9357d("MCImplBase", "Expected connection to " + c11046v.f46949e.f47383a.mo17991s() + " but is connected to " + componentName);
                    Objects.requireNonNull(c11122w);
                    runnableC10124e = new RunnableC10124e(7, c11122w);
                }
                c11122w.m18388Z0(runnableC10124e);
            } catch (RemoteException unused) {
                AbstractC5622e.m9364k("MCImplBase", "Service " + componentName + " has died prematurely");
                C11122w c11122w2 = c11046v.f46945a;
                Objects.requireNonNull(c11122w2);
                c11122w2.m18388Z0(new RunnableC10124e(7, c11122w2));
            }
        } catch (Throwable th) {
            C11122w c11122w3 = c11046v.f46945a;
            Objects.requireNonNull(c11122w3);
            c11122w3.m18388Z0(new RunnableC10124e(7, c11122w3));
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C11122w c11122w = this.f46924n.f46945a;
        Objects.requireNonNull(c11122w);
        c11122w.m18388Z0(new RunnableC10124e(7, c11122w));
    }
}

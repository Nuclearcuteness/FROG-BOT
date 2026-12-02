package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
import p140Q3.AbstractC3656a;

/* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver */
/* loaded from: classes3.dex */
class ResultReceiverC6036x50fd9e4a extends ResultReceiver {

    /* renamed from: m */
    public WeakReference f24052m;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i8, Bundle bundle) {
        InterfaceC6040d interfaceC6040d;
        C6044h c6044h = (C6044h) this.f24052m.get();
        if (c6044h == null || bundle == null) {
            return;
        }
        synchronized (c6044h.f24091b) {
            MediaSessionCompat$Token mediaSessionCompat$Token = c6044h.f24094e;
            IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
            int i9 = BinderC6056t.f24106f;
            if (binder == null) {
                interfaceC6040d = null;
            } else {
                IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC6040d)) {
                    C6039c c6039c = new C6039c();
                    c6039c.f24083e = binder;
                    interfaceC6040d = c6039c;
                } else {
                    interfaceC6040d = (InterfaceC6040d) queryLocalInterface;
                }
            }
            mediaSessionCompat$Token.m9953b(interfaceC6040d);
            c6044h.f24094e.m9954c(AbstractC3656a.m6781F(bundle));
            c6044h.m10010a();
        }
    }
}

package p436y3;

import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* renamed from: y3.c */
/* loaded from: classes3.dex */
public final class C12091c extends AbstractC12102n {

    /* renamed from: a */
    public final String f51014a;

    /* renamed from: b */
    public final C12090b f51015b;

    public C12091c(String str, C12090b c12090b) {
        this.f51014a = str;
        this.f51015b = c12090b;
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: f */
    public final void mo19267f(int i8) {
        C12090b c12090b;
        MediaRouter2.RoutingController routingController;
        boolean isReleased;
        Messenger messenger;
        String str = this.f51014a;
        if (str == null || (c12090b = this.f51015b) == null || (routingController = c12090b.f51004g) == null) {
            return;
        }
        isReleased = routingController.isReleased();
        if (isReleased || (messenger = c12090b.f51005h) == null) {
            return;
        }
        int andIncrement = c12090b.f51009l.getAndIncrement();
        Message obtain = Message.obtain();
        obtain.what = 7;
        obtain.arg1 = andIncrement;
        Bundle bundle = new Bundle();
        bundle.putInt("volume", i8);
        bundle.putString("routeId", str);
        obtain.setData(bundle);
        obtain.replyTo = c12090b.f51006i;
        try {
            messenger.send(obtain);
        } catch (DeadObjectException unused) {
        } catch (RemoteException e3) {
            Log.e("MR2Provider", "Could not send control request to service.", e3);
        }
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: i */
    public final void mo19270i(int i8) {
        C12090b c12090b;
        MediaRouter2.RoutingController routingController;
        boolean isReleased;
        Messenger messenger;
        String str = this.f51014a;
        if (str == null || (c12090b = this.f51015b) == null || (routingController = c12090b.f51004g) == null) {
            return;
        }
        isReleased = routingController.isReleased();
        if (isReleased || (messenger = c12090b.f51005h) == null) {
            return;
        }
        int andIncrement = c12090b.f51009l.getAndIncrement();
        Message obtain = Message.obtain();
        obtain.what = 8;
        obtain.arg1 = andIncrement;
        Bundle bundle = new Bundle();
        bundle.putInt("volume", i8);
        bundle.putString("routeId", str);
        obtain.setData(bundle);
        obtain.replyTo = c12090b.f51006i;
        try {
            messenger.send(obtain);
        } catch (DeadObjectException unused) {
        } catch (RemoteException e3) {
            Log.e("MR2Provider", "Could not send control request to service.", e3);
        }
    }
}

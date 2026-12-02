package p403u3;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import java.lang.ref.WeakReference;
import p270f2.RunnableC7125f0;
import p317k2.C8991t;
import p335m2.C10127h;
import p396t3.C11060b0;
import p396t3.C11122w;
import p396t3.HandlerC11129y0;
import p396t3.RunnableC11052Y;

/* renamed from: u3.i */
/* loaded from: classes3.dex */
public final class C11290i extends MediaBrowser.ConnectionCallback {

    /* renamed from: a */
    public final /* synthetic */ C10127h f47969a;

    public C11290i(C10127h c10127h) {
        this.f47969a = c10127h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [u3.h] */
    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnected() {
        C11288g c11288g;
        int i8 = 1;
        C10127h c10127h = this.f47969a;
        C11291j c11291j = (C11291j) c10127h.f43375o;
        if (c11291j != null) {
            MediaBrowser mediaBrowser = c11291j.f47971b;
            try {
                Bundle extras = mediaBrowser.getExtras();
                if (extras != null) {
                    extras.getInt("extra_service_version", 0);
                    IBinder binder = extras.getBinder("extra_messenger");
                    if (binder != null) {
                        C8991t c8991t = new C8991t(binder, c11291j.f47972c);
                        c11291j.f47975f = c8991t;
                        HandlerC11129y0 handlerC11129y0 = c11291j.f47973d;
                        Messenger messenger = new Messenger(handlerC11129y0);
                        c11291j.f47976g = messenger;
                        handlerC11129y0.getClass();
                        handlerC11129y0.f47380c = new WeakReference(messenger);
                        try {
                            Context context = c11291j.f47970a;
                            Bundle bundle = new Bundle();
                            bundle.putString("data_package_name", context.getPackageName());
                            bundle.putInt("data_calling_pid", Process.myPid());
                            bundle.putBundle("data_root_hints", (Bundle) c8991t.f37639o);
                            Message obtain = Message.obtain();
                            obtain.what = 6;
                            obtain.arg1 = 1;
                            obtain.setData(bundle);
                            obtain.replyTo = messenger;
                            ((Messenger) c8991t.f37638n).send(obtain);
                        } catch (RemoteException unused) {
                            Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                        }
                    }
                    IBinder binder2 = extras.getBinder("extra_session_binder");
                    int i9 = BinderC11265K.f47902f;
                    if (binder2 == null) {
                        c11288g = null;
                    } else {
                        IInterface queryLocalInterface = binder2.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC11289h)) {
                            C11288g c11288g2 = new C11288g();
                            c11288g2.f47968e = binder2;
                            c11288g = c11288g2;
                        } else {
                            c11288g = (InterfaceC11289h) queryLocalInterface;
                        }
                    }
                    if (c11288g != null) {
                        c11291j.f47977h = new C11271Q(mediaBrowser.getSessionToken(), c11288g);
                    }
                }
            } catch (IllegalStateException e3) {
                Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e3);
            }
        }
        C11060b0 c11060b0 = (C11060b0) c10127h.f43376p;
        C11295n c11295n = c11060b0.f47039j;
        if (c11295n != null) {
            C11291j c11291j2 = c11295n.f47981a;
            if (c11291j2.f47977h == null) {
                c11291j2.f47977h = new C11271Q(c11291j2.f47971b.getSessionToken(), null);
            }
            RunnableC7125f0 runnableC7125f0 = new RunnableC7125f0(c11060b0, 21, c11291j2.f47977h);
            C11122w c11122w = c11060b0.f47031b;
            c11122w.m18388Z0(runnableC7125f0);
            c11122w.f47355q.postDelayed(new RunnableC11052Y(c11060b0, i8), 500L);
        }
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionFailed() {
        C10127h c10127h = this.f47969a;
        C11291j c11291j = (C11291j) c10127h.f43375o;
        if (c11291j != null) {
            c11291j.getClass();
        }
        ((C11060b0) c10127h.f43376p).f47031b.m18387X0();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionSuspended() {
        C10127h c10127h = this.f47969a;
        C11291j c11291j = (C11291j) c10127h.f43375o;
        if (c11291j != null) {
            c11291j.f47975f = null;
            c11291j.f47976g = null;
            c11291j.f47977h = null;
            HandlerC11129y0 handlerC11129y0 = c11291j.f47973d;
            handlerC11129y0.getClass();
            handlerC11129y0.f47380c = new WeakReference(null);
        }
        ((C11060b0) c10127h.f43376p).f47031b.m18387X0();
    }
}

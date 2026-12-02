package p134P5;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import p160S5.C4208a;
import p220Z5.HandlerC5847e;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: P5.D */
/* loaded from: classes3.dex */
public final class C3536D {

    /* renamed from: g */
    public static final Object f12833g = new Object();

    /* renamed from: h */
    public static C3536D f12834h;

    /* renamed from: i */
    public static HandlerThread f12835i;

    /* renamed from: a */
    public final HashMap f12836a = new HashMap();

    /* renamed from: b */
    public final Context f12837b;

    /* renamed from: c */
    public volatile HandlerC5847e f12838c;

    /* renamed from: d */
    public final C4208a f12839d;

    /* renamed from: e */
    public final long f12840e;

    /* renamed from: f */
    public final long f12841f;

    public C3536D(Context context, Looper looper) {
        C3535C c3535c = new C3535C(this);
        this.f12837b = context.getApplicationContext();
        HandlerC5847e handlerC5847e = new HandlerC5847e(looper, c3535c);
        Looper.getMainLooper();
        this.f12838c = handlerC5847e;
        if (C4208a.f15787b == null) {
            synchronized (C4208a.f15786a) {
                try {
                    if (C4208a.f15787b == null) {
                        C4208a c4208a = new C4208a();
                        new ConcurrentHashMap();
                        C4208a.f15787b = c4208a;
                    }
                } finally {
                }
            }
        }
        C4208a c4208a2 = C4208a.f15787b;
        AbstractC3556s.m6544e(c4208a2);
        this.f12839d = c4208a2;
        this.f12840e = 5000L;
        this.f12841f = 300000L;
    }

    /* renamed from: a */
    public static HandlerThread m6513a() {
        synchronized (f12833g) {
            try {
                HandlerThread handlerThread = f12835i;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f12835i = handlerThread2;
                handlerThread2.start();
                return f12835i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m6514b(String str, ServiceConnection serviceConnection, boolean z8) {
        C3533A c3533a = new C3533A(str, z8);
        AbstractC3556s.m6545f(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f12836a) {
            try {
                ServiceConnectionC3534B serviceConnectionC3534B = (ServiceConnectionC3534B) this.f12836a.get(c3533a);
                if (serviceConnectionC3534B == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(c3533a.toString()));
                }
                if (!serviceConnectionC3534B.f12825m.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(c3533a.toString()));
                }
                serviceConnectionC3534B.f12825m.remove(serviceConnection);
                if (serviceConnectionC3534B.f12825m.isEmpty()) {
                    this.f12838c.sendMessageDelayed(this.f12838c.obtainMessage(0, c3533a), this.f12840e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final boolean m6515c(C3533A c3533a, ServiceConnectionC3559v serviceConnectionC3559v, String str) {
        boolean z8;
        synchronized (this.f12836a) {
            try {
                ServiceConnectionC3534B serviceConnectionC3534B = (ServiceConnectionC3534B) this.f12836a.get(c3533a);
                if (serviceConnectionC3534B == null) {
                    serviceConnectionC3534B = new ServiceConnectionC3534B(this, c3533a);
                    serviceConnectionC3534B.f12825m.put(serviceConnectionC3559v, serviceConnectionC3559v);
                    serviceConnectionC3534B.m6512a(str, null);
                    this.f12836a.put(c3533a, serviceConnectionC3534B);
                } else {
                    this.f12838c.removeMessages(0, c3533a);
                    if (serviceConnectionC3534B.f12825m.containsKey(serviceConnectionC3559v)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(c3533a.toString()));
                    }
                    serviceConnectionC3534B.f12825m.put(serviceConnectionC3559v, serviceConnectionC3559v);
                    int i8 = serviceConnectionC3534B.f12826n;
                    if (i8 == 1) {
                        serviceConnectionC3559v.onServiceConnected(serviceConnectionC3534B.f12830r, serviceConnectionC3534B.f12828p);
                    } else if (i8 == 2) {
                        serviceConnectionC3534B.m6512a(str, null);
                    }
                }
                z8 = serviceConnectionC3534B.f12827o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }
}

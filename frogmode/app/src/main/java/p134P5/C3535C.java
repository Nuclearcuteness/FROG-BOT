package p134P5;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* renamed from: P5.C */
/* loaded from: classes3.dex */
public final class C3535C implements Handler.Callback {

    /* renamed from: m */
    public final /* synthetic */ C3536D f12832m;

    public /* synthetic */ C3535C(C3536D c3536d) {
        this.f12832m = c3536d;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i8 = message.what;
        if (i8 == 0) {
            synchronized (this.f12832m.f12836a) {
                try {
                    C3533A c3533a = (C3533A) message.obj;
                    ServiceConnectionC3534B serviceConnectionC3534B = (ServiceConnectionC3534B) this.f12832m.f12836a.get(c3533a);
                    if (serviceConnectionC3534B != null && serviceConnectionC3534B.f12825m.isEmpty()) {
                        if (serviceConnectionC3534B.f12827o) {
                            serviceConnectionC3534B.f12831s.f12838c.removeMessages(1, serviceConnectionC3534B.f12829q);
                            C3536D c3536d = serviceConnectionC3534B.f12831s;
                            c3536d.f12839d.m7370a(c3536d.f12837b, serviceConnectionC3534B);
                            serviceConnectionC3534B.f12827o = false;
                            serviceConnectionC3534B.f12826n = 2;
                        }
                        this.f12832m.f12836a.remove(c3533a);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i8 != 1) {
            return false;
        }
        synchronized (this.f12832m.f12836a) {
            try {
                C3533A c3533a2 = (C3533A) message.obj;
                ServiceConnectionC3534B serviceConnectionC3534B2 = (ServiceConnectionC3534B) this.f12832m.f12836a.get(c3533a2);
                if (serviceConnectionC3534B2 != null && serviceConnectionC3534B2.f12826n == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(c3533a2)), new Exception());
                    ComponentName componentName = serviceConnectionC3534B2.f12830r;
                    if (componentName == null) {
                        c3533a2.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = c3533a2.f12823b;
                        AbstractC3556s.m6544e(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    serviceConnectionC3534B2.onServiceDisconnected(componentName);
                }
            } finally {
            }
        }
        return true;
    }
}

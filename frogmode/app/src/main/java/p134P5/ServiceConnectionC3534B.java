package p134P5;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p160S5.C4208a;

/* renamed from: P5.B */
/* loaded from: classes3.dex */
public final class ServiceConnectionC3534B implements ServiceConnection {

    /* renamed from: m */
    public final HashMap f12825m = new HashMap();

    /* renamed from: n */
    public int f12826n = 2;

    /* renamed from: o */
    public boolean f12827o;

    /* renamed from: p */
    public IBinder f12828p;

    /* renamed from: q */
    public final C3533A f12829q;

    /* renamed from: r */
    public ComponentName f12830r;

    /* renamed from: s */
    public final /* synthetic */ C3536D f12831s;

    public ServiceConnectionC3534B(C3536D c3536d, C3533A c3533a) {
        this.f12831s = c3536d;
        this.f12829q = c3533a;
    }

    /* renamed from: a */
    public final void m6512a(String str, Executor executor) {
        StrictMode.VmPolicy.Builder permitUnsafeIntentLaunch;
        this.f12826n = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            permitUnsafeIntentLaunch = new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch();
            StrictMode.setVmPolicy(permitUnsafeIntentLaunch.build());
        }
        try {
            C3536D c3536d = this.f12831s;
            C4208a c4208a = c3536d.f12839d;
            Context context = c3536d.f12837b;
            try {
                boolean m7371b = c4208a.m7371b(context, str, this.f12829q.m6511a(context), this, executor);
                this.f12827o = m7371b;
                if (m7371b) {
                    this.f12831s.f12838c.sendMessageDelayed(this.f12831s.f12838c.obtainMessage(1, this.f12829q), this.f12831s.f12841f);
                } else {
                    this.f12826n = 2;
                    try {
                        C3536D c3536d2 = this.f12831s;
                        c3536d2.f12839d.m7370a(c3536d2.f12837b, this);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                StrictMode.setVmPolicy(vmPolicy);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                StrictMode.setVmPolicy(vmPolicy);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f12831s.f12836a) {
            try {
                this.f12831s.f12838c.removeMessages(1, this.f12829q);
                this.f12828p = iBinder;
                this.f12830r = componentName;
                Iterator it = this.f12825m.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f12826n = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f12831s.f12836a) {
            try {
                this.f12831s.f12838c.removeMessages(1, this.f12829q);
                this.f12828p = null;
                this.f12830r = componentName;
                Iterator it = this.f12825m.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f12826n = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

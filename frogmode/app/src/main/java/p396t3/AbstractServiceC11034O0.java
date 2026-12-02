package p396t3;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.util.ArrayList;
import p026D.C0482E;
import p112N.C3113J;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p246c3.C6483m;
import p270f2.RunnableC7125f0;
import p335m2.RunnableC10124e;
import p384s.C10825e;

/* renamed from: t3.O0 */
/* loaded from: classes.dex */
public abstract class AbstractServiceC11034O0 extends Service {

    /* renamed from: o */
    public BinderC11032N0 f46907o;

    /* renamed from: p */
    public C11096n0 f46908p;

    /* renamed from: q */
    public C0482E f46909q;

    /* renamed from: m */
    public final Object f46905m = new Object();

    /* renamed from: n */
    public final Handler f46906n = new Handler(Looper.getMainLooper());

    /* renamed from: r */
    public final C10825e f46910r = new C10825e(0);

    /* renamed from: a */
    public final void m18033a(C11120v0 c11120v0) {
        C11120v0 c11120v02;
        boolean z8 = true;
        AbstractC3489c.m6488y("session is already released", !c11120v0.m18378f());
        synchronized (this.f46905m) {
            c11120v02 = (C11120v0) this.f46910r.get(c11120v0.m18374a());
            if (c11120v02 != null && c11120v02 != c11120v0) {
                z8 = false;
            }
            AbstractC3489c.m6488y("Session ID should be unique", z8);
            this.f46910r.put(c11120v0.m18374a(), c11120v0);
        }
        if (c11120v02 == null) {
            AbstractC5617G.m9285b0(this.f46906n, new RunnableC11030M0(this, c11120v0, 0));
        }
    }

    /* renamed from: b */
    public final C11096n0 m18034b(C6483m c6483m) {
        if (this.f46908p == null) {
            if (c6483m == null) {
                AbstractC3489c.m6428H(getBaseContext(), "Accessing service context before onCreate()");
                c6483m = new C3113J(getApplicationContext()).m5486a();
            }
            if (this.f46909q == null) {
                this.f46909q = new C0482E(this);
            }
            this.f46908p = new C11096n0(this, c6483m, this.f46909q);
        }
        return this.f46908p;
    }

    /* renamed from: c */
    public final ArrayList m18035c() {
        ArrayList arrayList;
        synchronized (this.f46905m) {
            arrayList = new ArrayList(this.f46910r.values());
        }
        return arrayList;
    }

    /* renamed from: d */
    public final boolean m18036d(C11120v0 c11120v0) {
        boolean containsKey;
        synchronized (this.f46905m) {
            containsKey = this.f46910r.containsKey(c11120v0.m18374a());
        }
        return containsKey;
    }

    /* renamed from: e */
    public abstract C11120v0 mo11589e(C11114t0 c11114t0);

    /* renamed from: f */
    public final boolean m18037f(C11120v0 c11120v0, boolean z8) {
        try {
            m18034b(null).m18325g(c11120v0, m18034b(null).m18323e(z8));
            return true;
        } catch (IllegalStateException e3) {
            if (Build.VERSION.SDK_INT < 31 || !AbstractC11085j1.m18294i(e3)) {
                throw e3;
            }
            AbstractC5622e.m9358e("MSessionService", "Failed to start foreground", e3);
            this.f46906n.post(new RunnableC10124e(8, this));
            return false;
        }
    }

    /* renamed from: g */
    public final void m18038g(C11120v0 c11120v0) {
        synchronized (this.f46905m) {
            AbstractC3489c.m6488y("session not found", this.f46910r.containsKey(c11120v0.m18374a()));
            this.f46910r.remove(c11120v0.m18374a());
        }
        AbstractC5617G.m9285b0(this.f46906n, new RunnableC11030M0(this, c11120v0, 1));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        String action;
        C11120v0 mo11589e;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        if (action.equals("androidx.media3.session.MediaSessionService")) {
            BinderC11032N0 binderC11032N0 = this.f46907o;
            AbstractC3489c.m6427G(binderC11032N0);
            return binderC11032N0;
        }
        if (!action.equals("android.media.browse.MediaBrowserService") || (mo11589e = mo11589e(C11114t0.m18369a())) == null) {
            return null;
        }
        m18033a(mo11589e);
        return mo11589e.m18376c();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f46907o = new BinderC11032N0(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        BinderC11032N0 binderC11032N0 = this.f46907o;
        if (binderC11032N0 != null) {
            binderC11032N0.m18032k0();
            this.f46907o = null;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        String m1221x;
        if (intent != null) {
            if (this.f46909q == null) {
                this.f46909q = new C0482E(this);
            }
            C0482E c0482e = this.f46909q;
            Uri data = intent.getData();
            C11120v0 m18373e = data != null ? C11120v0.m18373e(data) : null;
            c0482e.getClass();
            if (C0482E.m1219E(intent)) {
                if (m18373e == null) {
                    m18373e = mo11589e(C11114t0.m18369a());
                    if (m18373e != null) {
                        m18033a(m18373e);
                    }
                }
                C11008B0 m18375b = m18373e.m18375b();
                m18375b.m17997e().post(new RunnableC7125f0(m18375b, 28, intent));
                return 1;
            }
            if (m18373e != null && C0482E.m1218D(intent) && (m1221x = C0482E.m1221x(intent)) != null) {
                m18034b(null).m18322d(m18373e, m1221x, C0482E.m1222y(intent));
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        if (m18034b(null).m18321c()) {
            ArrayList m18035c = m18035c();
            for (int i8 = 0; i8 < m18035c.size(); i8++) {
                if (((C11120v0) m18035c.get(i8)).m18377d().mo5673N()) {
                    return;
                }
            }
        }
        m18034b(null).m18319a();
        ArrayList m18035c2 = m18035c();
        for (int i9 = 0; i9 < m18035c2.size(); i9++) {
            ((C11120v0) m18035c2.get(i9)).m18377d().mo5728p(false);
        }
        stopSelf();
    }
}

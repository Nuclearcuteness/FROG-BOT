package p396t3;

import android.app.Notification;
import android.content.Intent;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import org.chromium.net.C10375b;
import p026D.C0482E;
import p055G2.ExecutorC1233r;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p246c3.C6483m;
import p279g2.C7472y;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p307j1.AbstractC8901m;
import p307j1.C8908t;
import p403u3.C11266L;

/* renamed from: t3.n0 */
/* loaded from: classes3.dex */
public final class C11096n0 implements Handler.Callback {

    /* renamed from: A */
    public final int f47231A;

    /* renamed from: m */
    public final AbstractServiceC11034O0 f47232m;

    /* renamed from: n */
    public final C0482E f47233n;

    /* renamed from: o */
    public final C8908t f47234o;

    /* renamed from: p */
    public final Handler f47235p;

    /* renamed from: q */
    public final ExecutorC1233r f47236q;

    /* renamed from: r */
    public final Intent f47237r;

    /* renamed from: s */
    public final HashMap f47238s;

    /* renamed from: t */
    public C6483m f47239t;

    /* renamed from: u */
    public int f47240u;

    /* renamed from: v */
    public C10375b f47241v;

    /* renamed from: w */
    public boolean f47242w;

    /* renamed from: x */
    public boolean f47243x;

    /* renamed from: y */
    public boolean f47244y;

    /* renamed from: z */
    public final long f47245z;

    public C11096n0(AbstractServiceC11034O0 abstractServiceC11034O0, C6483m c6483m, C0482E c0482e) {
        this.f47232m = abstractServiceC11034O0;
        this.f47239t = c6483m;
        this.f47233n = c0482e;
        this.f47234o = new C8908t(abstractServiceC11034O0);
        Looper mainLooper = Looper.getMainLooper();
        String str = AbstractC5617G.f22445a;
        this.f47235p = new Handler(mainLooper, this);
        this.f47236q = new ExecutorC1233r(3, this);
        this.f47237r = new Intent(abstractServiceC11034O0, abstractServiceC11034O0.getClass());
        this.f47238s = new HashMap();
        this.f47242w = false;
        this.f47244y = true;
        this.f47245z = 600000L;
        this.f47231A = 3;
    }

    /* renamed from: a */
    public final void m18319a() {
        this.f47244y = false;
        Handler handler = this.f47235p;
        if (handler.hasMessages(1)) {
            handler.removeMessages(1);
            AbstractServiceC11034O0 abstractServiceC11034O0 = this.f47232m;
            ArrayList m18035c = abstractServiceC11034O0.m18035c();
            for (int i8 = 0; i8 < m18035c.size(); i8++) {
                abstractServiceC11034O0.m18037f((C11120v0) m18035c.get(i8), false);
            }
        }
    }

    /* renamed from: b */
    public final C11122w m18320b(C11120v0 c11120v0) {
        C11090l0 c11090l0 = (C11090l0) this.f47238s.get(c11120v0);
        if (c11090l0 == null) {
            return null;
        }
        C11125x c11125x = c11090l0.f47159a;
        if (!c11125x.isDone()) {
            return null;
        }
        try {
            return (C11122w) AbstractC6577C.m11691D(c11125x);
        } catch (ExecutionException e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* renamed from: c */
    public final boolean m18321c() {
        return this.f47242w;
    }

    /* renamed from: d */
    public final void m18322d(C11120v0 c11120v0, String str, Bundle bundle) {
        C11122w m18320b = m18320b(c11120v0);
        if (m18320b == null) {
            return;
        }
        AbstractC5617G.m9285b0(new Handler(c11120v0.m18377d().mo5684S0()), new RunnableC11084j0(this, c11120v0, str, bundle, m18320b));
    }

    /* renamed from: e */
    public final boolean m18323e(boolean z8) {
        boolean z9;
        ArrayList m18035c = this.f47232m.m18035c();
        for (int i8 = 0; i8 < m18035c.size(); i8++) {
            C11122w m18320b = m18320b((C11120v0) m18035c.get(i8));
            if (m18320b != null && ((m18320b.mo5653D() || z8) && (m18320b.mo5700b() == 3 || m18320b.mo5700b() == 2))) {
                z9 = true;
                break;
            }
        }
        z9 = false;
        boolean z10 = this.f47244y;
        long j8 = this.f47245z;
        boolean z11 = z10 && j8 > 0;
        boolean z12 = this.f47243x;
        Handler handler = this.f47235p;
        if (z12 && !z9 && z11) {
            handler.sendEmptyMessageDelayed(1, j8);
        } else if (z9) {
            handler.removeMessages(1);
        }
        this.f47243x = z9;
        return z9 || handler.hasMessages(1);
    }

    /* renamed from: f */
    public final boolean m18324f(C11120v0 c11120v0) {
        C11122w m18320b = m18320b(c11120v0);
        if (m18320b != null && !m18320b.mo5733r0().m7797p()) {
            C11090l0 c11090l0 = (C11090l0) this.f47238s.get(c11120v0);
            c11090l0.getClass();
            if (m18320b.mo5700b() != 1) {
                c11090l0.f47160b = false;
                c11090l0.f47161c = true;
                return true;
            }
            int i8 = this.f47231A;
            if (i8 == 1) {
                return !c11090l0.f47160b;
            }
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException();
                }
                if (!c11090l0.f47160b && c11090l0.f47161c) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public final void m18325g(C11120v0 c11120v0, boolean z8) {
        AbstractC8318Q abstractC8318Q;
        AbstractServiceC11034O0 abstractServiceC11034O0 = this.f47232m;
        if (!abstractServiceC11034O0.m18036d(c11120v0) || !m18324f(c11120v0)) {
            if (Build.VERSION.SDK_INT >= 24) {
                abstractServiceC11034O0.stopForeground(1);
            } else {
                abstractServiceC11034O0.stopForeground(true);
            }
            this.f47242w = false;
            if (this.f47241v != null) {
                this.f47234o.f37257b.cancel(null, 1001);
                this.f47240u++;
                this.f47241v = null;
                return;
            }
            return;
        }
        int i8 = this.f47240u + 1;
        this.f47240u = i8;
        C11122w m18320b = m18320b(c11120v0);
        m18320b.getClass();
        m18320b.m18390a1();
        InterfaceC11119v interfaceC11119v = m18320b.f47353o;
        if (interfaceC11119v.mo18156v()) {
            abstractC8318Q = interfaceC11119v.mo18084Q0();
        } else {
            C8316O c8316o = AbstractC8318Q.f35904n;
            abstractC8318Q = C8354n0.f35980q;
        }
        AbstractC5617G.m9285b0(new Handler(c11120v0.m18377d().mo5684S0()), new RunnableC11081i0(0, this, c11120v0, abstractC8318Q, new C7472y(this, i8, c11120v0, 3), z8));
    }

    /* renamed from: h */
    public final void m18326h(C11120v0 c11120v0, C10375b c10375b, boolean z8) {
        MediaSession.Token token = ((C11266L) c11120v0.f47328a.f46795h.f46877l.f47926n).f47906c.f47922n;
        Notification notification = (Notification) c10375b.f44270n;
        notification.extras.putParcelable("android.mediaSession", token);
        this.f47241v = c10375b;
        AbstractServiceC11034O0 abstractServiceC11034O0 = this.f47232m;
        if (!z8) {
            this.f47234o.m14856c(null, 1001, notification);
            if (Build.VERSION.SDK_INT >= 24) {
                abstractServiceC11034O0.stopForeground(2);
            } else {
                abstractServiceC11034O0.stopForeground(false);
            }
            this.f47242w = false;
            return;
        }
        Intent intent = this.f47237r;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            AbstractC8901m.m14833q(abstractServiceC11034O0, intent);
        } else {
            abstractServiceC11034O0.startService(intent);
        }
        String str = AbstractC5617G.f22445a;
        if (i8 >= 29) {
            AbstractC5622e.m9362i(abstractServiceC11034O0, 1001, notification, 2, "mediaPlayback");
        } else {
            abstractServiceC11034O0.startForeground(1001, notification);
        }
        this.f47242w = true;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        AbstractServiceC11034O0 abstractServiceC11034O0 = this.f47232m;
        ArrayList m18035c = abstractServiceC11034O0.m18035c();
        for (int i8 = 0; i8 < m18035c.size(); i8++) {
            abstractServiceC11034O0.m18037f((C11120v0) m18035c.get(i8), false);
        }
        return true;
    }
}

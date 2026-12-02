package android.support.v4.media.session;

import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import p138Q1.C3646a;
import p403u3.C11262H;
import p403u3.C11266L;
import p403u3.C11274U;
import p403u3.C11281a0;
import p403u3.C11283b0;

/* renamed from: android.support.v4.media.session.s */
/* loaded from: classes3.dex */
public abstract class AbstractC6055s {

    /* renamed from: a */
    public final /* synthetic */ int f24100a;

    /* renamed from: b */
    public final Object f24101b;

    /* renamed from: c */
    public boolean f24102c;

    /* renamed from: d */
    public WeakReference f24103d;

    /* renamed from: e */
    public final MediaSession.Callback f24104e;

    /* renamed from: f */
    public Handler f24105f;

    public AbstractC6055s(int i8) {
        this.f24100a = i8;
        switch (i8) {
            case 1:
                this.f24101b = new Object();
                this.f24104e = new C6054r(1, this);
                this.f24103d = new WeakReference(null);
                break;
            default:
                this.f24101b = new Object();
                this.f24104e = new C6054r(0, this);
                this.f24103d = new WeakReference(null);
                break;
        }
    }

    /* renamed from: j */
    private boolean m10026j(Intent intent) {
        C6057u c6057u;
        HandlerC6053q handlerC6053q;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT < 27) {
            synchronized (this.f24101b) {
                c6057u = (C6057u) this.f24103d.get();
                handlerC6053q = (HandlerC6053q) this.f24105f;
            }
            if (c6057u != null && handlerC6053q != null && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
                C3646a mo10058c = c6057u.mo10058c();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    m10040a(c6057u, handlerC6053q);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    m10040a(c6057u, handlerC6053q);
                    return true;
                }
                if (!this.f24102c) {
                    this.f24102c = true;
                    handlerC6053q.sendMessageDelayed(handlerC6053q.obtainMessage(1, mo10058c), ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                handlerC6053q.removeMessages(1);
                this.f24102c = false;
                PlaybackStateCompat m10059d = c6057u.m10059d();
                if (((m10059d == null ? 0L : m10059d.f24069q) & 32) != 0) {
                    mo3165H();
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: H */
    public void mo3165H() {
        int i8 = this.f24100a;
    }

    /* renamed from: K */
    public void mo3166K() {
        int i8 = this.f24100a;
    }

    /* renamed from: P */
    public void m10038P(C6057u c6057u, Handler handler) {
        synchronized (this.f24101b) {
            try {
                this.f24103d = new WeakReference(c6057u);
                HandlerC6053q handlerC6053q = (HandlerC6053q) this.f24105f;
                HandlerC6053q handlerC6053q2 = null;
                if (handlerC6053q != null) {
                    handlerC6053q.removeCallbacksAndMessages(null);
                }
                if (c6057u != null && handler != null) {
                    handlerC6053q2 = new HandlerC6053q(this, handler.getLooper(), 0);
                }
                this.f24105f = handlerC6053q2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: Q */
    public void m10039Q(C11266L c11266l, Handler handler) {
        synchronized (this.f24101b) {
            try {
                this.f24103d = new WeakReference(c11266l);
                HandlerC6053q handlerC6053q = (HandlerC6053q) this.f24105f;
                if (handlerC6053q != null) {
                    handlerC6053q.removeCallbacksAndMessages(null);
                }
                this.f24105f = new HandlerC6053q(this, handler.getLooper(), 9);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m10040a(C6057u c6057u, Handler handler) {
        if (this.f24102c) {
            this.f24102c = false;
            handler.removeMessages(1);
            PlaybackStateCompat m10059d = c6057u.m10059d();
            long j8 = m10059d == null ? 0L : m10059d.f24069q;
            boolean z8 = m10059d != null && m10059d.f24065m == 3;
            boolean z9 = (516 & j8) != 0;
            boolean z10 = (j8 & 514) != 0;
            if (z8 && z10) {
                mo3169k();
            } else {
                if (z8 || !z9) {
                    return;
                }
                mo3170n();
            }
        }
    }

    /* renamed from: b */
    public void m10041b(C11266L c11266l, Handler handler) {
        if (this.f24102c) {
            this.f24102c = false;
            handler.removeMessages(1);
            C11281a0 c11281a0 = c11266l.f47910g;
            long j8 = c11281a0 == null ? 0L : c11281a0.f47955q;
            boolean z8 = c11281a0 != null && c11281a0.f47951m == 3;
            boolean z9 = (516 & j8) != 0;
            boolean z10 = (j8 & 514) != 0;
            if (z8 && z10) {
                mo3169k();
            } else {
                if (z8 || !z9) {
                    return;
                }
                mo3170n();
            }
        }
    }

    /* renamed from: i */
    public boolean mo3168i(Intent intent) {
        C11266L c11266l;
        HandlerC6053q handlerC6053q;
        KeyEvent keyEvent;
        switch (this.f24100a) {
            case 0:
                return m10026j(intent);
            default:
                if (Build.VERSION.SDK_INT >= 27) {
                    return false;
                }
                synchronized (this.f24101b) {
                    c11266l = (C11266L) this.f24103d.get();
                    handlerC6053q = (HandlerC6053q) this.f24105f;
                }
                if (c11266l == null || handlerC6053q == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                    return false;
                }
                C11274U mo18489c = c11266l.mo18489c();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    m10041b(c11266l, handlerC6053q);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    m10041b(c11266l, handlerC6053q);
                } else if (this.f24102c) {
                    handlerC6053q.removeMessages(1);
                    this.f24102c = false;
                    C11281a0 c11281a0 = c11266l.f47910g;
                    if (((c11281a0 == null ? 0L : c11281a0.f47955q) & 32) != 0) {
                        mo3165H();
                    }
                } else {
                    this.f24102c = true;
                    handlerC6053q.sendMessageDelayed(handlerC6053q.obtainMessage(1, mo18489c), ViewConfiguration.getDoubleTapTimeout());
                }
                return true;
        }
    }

    /* renamed from: k */
    public void mo3169k() {
        int i8 = this.f24100a;
    }

    /* renamed from: n */
    public void mo3170n() {
        int i8 = this.f24100a;
    }

    /* renamed from: z */
    public void mo3171z(long j8) {
        int i8 = this.f24100a;
    }

    /* renamed from: I */
    private void m10022I() {
    }

    /* renamed from: J */
    private void m10023J() {
    }

    /* renamed from: L */
    private void m10024L() {
    }

    /* renamed from: M */
    private void m10025M() {
    }

    /* renamed from: l */
    private void m10027l() {
    }

    /* renamed from: m */
    private void m10028m() {
    }

    /* renamed from: o */
    private void m10029o() {
    }

    /* renamed from: p */
    private void m10030p() {
    }

    /* renamed from: O */
    public void mo10037O() {
    }

    /* renamed from: h */
    public void mo10046h() {
    }

    /* renamed from: t */
    public void mo10050t() {
    }

    /* renamed from: y */
    public void mo10055y() {
    }

    /* renamed from: A */
    private void m10020A(long j8) {
    }

    /* renamed from: B */
    private void m10021B(long j8) {
    }

    /* renamed from: C */
    public void mo10031C(float f8) {
    }

    /* renamed from: D */
    public void mo10032D(C11283b0 c11283b0) {
    }

    /* renamed from: E */
    public void mo10033E(C11283b0 c11283b0) {
    }

    /* renamed from: F */
    public void mo10034F(int i8) {
    }

    /* renamed from: G */
    public void mo10035G(int i8) {
    }

    /* renamed from: N */
    public void mo10036N(long j8) {
    }

    /* renamed from: c */
    public void mo10042c(C11262H c11262h) {
    }

    /* renamed from: f */
    public void mo3167f(String str) {
    }

    /* renamed from: x */
    public void mo10054x(C11262H c11262h) {
    }

    /* renamed from: d */
    public void mo10043d(C11262H c11262h, int i8) {
    }

    /* renamed from: g */
    public void mo10045g(String str, Bundle bundle) {
    }

    /* renamed from: q */
    public void mo10047q(String str, Bundle bundle) {
    }

    /* renamed from: r */
    public void mo10048r(String str, Bundle bundle) {
    }

    /* renamed from: s */
    public void mo10049s(Uri uri, Bundle bundle) {
    }

    /* renamed from: u */
    public void mo10051u(String str, Bundle bundle) {
    }

    /* renamed from: v */
    public void mo10052v(String str, Bundle bundle) {
    }

    /* renamed from: w */
    public void mo10053w(Uri uri, Bundle bundle) {
    }

    /* renamed from: e */
    public void mo10044e(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }
}

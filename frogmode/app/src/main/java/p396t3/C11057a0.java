package p396t3;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.C6041e;
import android.support.v4.media.session.HandlerC6042f;
import java.util.List;
import p038E3.C0753N;
import p129P.AbstractC3489c;
import p199X1.C5633p;
import p403u3.BinderC11255A;
import p403u3.C11258D;
import p403u3.C11263I;
import p403u3.C11281a0;

/* renamed from: t3.a0 */
/* loaded from: classes3.dex */
public final class C11057a0 implements IBinder.DeathRecipient {

    /* renamed from: a */
    public final C6041e f47001a = new C6041e(this);

    /* renamed from: b */
    public HandlerC6042f f47002b;

    /* renamed from: c */
    public BinderC11255A f47003c;

    /* renamed from: d */
    public final Handler f47004d;

    /* renamed from: e */
    public final /* synthetic */ C11060b0 f47005e;

    public C11057a0(C11060b0 c11060b0, Looper looper) {
        this.f47005e = c11060b0;
        this.f47004d = new Handler(looper, new C5633p(3, this));
    }

    /* renamed from: a */
    public final void m18175a(C11258D c11258d) {
        C11060b0 c11060b0 = this.f47005e;
        C0753N c0753n = c11060b0.f47043n;
        int i8 = c0753n.f2630c;
        c11060b0.f47043n = new C0753N(c11258d, (C11281a0) c0753n.f2632e, (C11263I) c0753n.f2633f, c0753n.f2628a, (CharSequence) c0753n.f2634g, c0753n.f2629b, i8, (Bundle) c0753n.f2635h);
        m18185k();
    }

    /* renamed from: b */
    public final void m18176b(boolean z8) {
        C11122w c11122w = this.f47005e.f47031b;
        c11122w.getClass();
        AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
        new Bundle().putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z8);
        c11122w.f47354p.mo16766M(new C11112s1("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY));
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        m18183i(8, null, null);
    }

    /* renamed from: c */
    public final void m18177c(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        C11060b0 c11060b0 = this.f47005e;
        C0753N c0753n = c11060b0.f47043n;
        int i8 = c0753n.f2629b;
        c11060b0.f47043n = new C0753N((C11258D) c0753n.f2631d, (C11281a0) c0753n.f2632e, (C11263I) c0753n.f2633f, c0753n.f2628a, (CharSequence) c0753n.f2634g, i8, c0753n.f2630c, bundle2);
        c11060b0.f47044o = true;
        m18185k();
    }

    /* renamed from: d */
    public final void m18178d(C11263I c11263i) {
        C11060b0 c11060b0 = this.f47005e;
        C0753N c0753n = c11060b0.f47043n;
        int i8 = c0753n.f2630c;
        c11060b0.f47043n = new C0753N((C11258D) c0753n.f2631d, (C11281a0) c0753n.f2632e, c11263i, c0753n.f2628a, (CharSequence) c0753n.f2634g, c0753n.f2629b, i8, (Bundle) c0753n.f2635h);
        m18185k();
    }

    /* renamed from: e */
    public final void m18179e(C11281a0 c11281a0) {
        C11060b0 c11060b0 = this.f47005e;
        C0753N c0753n = c11060b0.f47043n;
        C11281a0 m18194W0 = C11060b0.m18194W0(c11281a0);
        int i8 = c0753n.f2630c;
        c11060b0.f47043n = new C0753N((C11258D) c0753n.f2631d, m18194W0, (C11263I) c0753n.f2633f, c0753n.f2628a, (CharSequence) c0753n.f2634g, c0753n.f2629b, i8, (Bundle) c0753n.f2635h);
        m18185k();
    }

    /* renamed from: f */
    public final void m18180f(List list) {
        C11060b0 c11060b0 = this.f47005e;
        C0753N c0753n = c11060b0.f47043n;
        List m18193V0 = C11060b0.m18193V0(list);
        int i8 = c0753n.f2630c;
        c11060b0.f47043n = new C0753N((C11258D) c0753n.f2631d, (C11281a0) c0753n.f2632e, (C11263I) c0753n.f2633f, m18193V0, (CharSequence) c0753n.f2634g, c0753n.f2629b, i8, (Bundle) c0753n.f2635h);
        m18185k();
    }

    /* renamed from: g */
    public final void m18181g(CharSequence charSequence) {
        C11060b0 c11060b0 = this.f47005e;
        C0753N c0753n = c11060b0.f47043n;
        int i8 = c0753n.f2630c;
        c11060b0.f47043n = new C0753N((C11258D) c0753n.f2631d, (C11281a0) c0753n.f2632e, (C11263I) c0753n.f2633f, c0753n.f2628a, charSequence, c0753n.f2629b, i8, (Bundle) c0753n.f2635h);
        m18185k();
    }

    /* renamed from: h */
    public final void m18182h(String str, Bundle bundle) {
        if (str == null) {
            return;
        }
        C11122w c11122w = this.f47005e.f47031b;
        c11122w.getClass();
        AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
        c11122w.f47354p.mo16766M(new C11112s1(str, Bundle.EMPTY));
    }

    /* renamed from: i */
    public final void m18183i(int i8, Object obj, Bundle bundle) {
        HandlerC6042f handlerC6042f = this.f47002b;
        if (handlerC6042f != null) {
            Message obtainMessage = handlerC6042f.obtainMessage(i8, obj);
            if (bundle != null) {
                obtainMessage.setData(bundle);
            }
            obtainMessage.sendToTarget();
        }
    }

    /* renamed from: j */
    public final void m18184j(Handler handler) {
        if (handler != null) {
            HandlerC6042f handlerC6042f = new HandlerC6042f(this, handler.getLooper(), 2);
            this.f47002b = handlerC6042f;
            handlerC6042f.f24087b = true;
        } else {
            HandlerC6042f handlerC6042f2 = this.f47002b;
            if (handlerC6042f2 != null) {
                handlerC6042f2.f24087b = false;
                handlerC6042f2.removeCallbacksAndMessages(null);
                this.f47002b = null;
            }
        }
    }

    /* renamed from: k */
    public final void m18185k() {
        Handler handler = this.f47004d;
        if (handler.hasMessages(1)) {
            return;
        }
        handler.sendEmptyMessageDelayed(1, this.f47005e.f47037h);
    }
}

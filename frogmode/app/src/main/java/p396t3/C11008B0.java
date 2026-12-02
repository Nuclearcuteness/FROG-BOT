package p396t3;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import org.chromium.net.C10375b;
import p003A2.C0064d0;
import p029D2.C0575p;
import p055G2.ExecutorC1233r;
import p055G2.RunnableC1237v;
import p125O4.C3436q2;
import p129P.AbstractC3489c;
import p159S4.C4115U0;
import p172U1.AbstractC4663N;
import p172U1.C4665P;
import p172U1.C4676a0;
import p172U1.C4681d;
import p172U1.C4695k;
import p172U1.C4707q;
import p172U1.C4722x0;
import p172U1.InterfaceC4684e0;
import p190W1.C5215c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5640w;
import p199X1.InterfaceC5621d;
import p270f2.RunnableC7125f0;
import p279g2.RunnableC7474z;
import p288h2.C7541b;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p320k5.C9013C0;
import p339m6.C10161A;
import p339m6.C10173M;
import p339m6.InterfaceFutureC10167G;
import p339m6.RunnableC10201z;
import p403u3.C11256B;
import p403u3.C11266L;
import p403u3.C11272S;

/* renamed from: t3.B0 */
/* loaded from: classes3.dex */
public class C11008B0 {

    /* renamed from: E */
    public static final C11124w1 f46783E = new C11124w1(1);

    /* renamed from: A */
    public boolean f46784A;

    /* renamed from: B */
    public final C8354n0 f46785B;

    /* renamed from: C */
    public AbstractC8318Q f46786C;

    /* renamed from: D */
    public final Bundle f46787D;

    /* renamed from: a */
    public final Object f46788a = new Object();

    /* renamed from: b */
    public final Uri f46789b;

    /* renamed from: c */
    public final HandlerC11132z0 f46790c;

    /* renamed from: d */
    public final HandlerC11129y0 f46791d;

    /* renamed from: e */
    public final InterfaceC11105q0 f46792e;

    /* renamed from: f */
    public final AbstractServiceC11034O0 f46793f;

    /* renamed from: g */
    public final BinderC11082i1 f46794g;

    /* renamed from: h */
    public final C11028L0 f46795h;

    /* renamed from: i */
    public final String f46796i;

    /* renamed from: j */
    public final C11130y1 f46797j;

    /* renamed from: k */
    public final C11120v0 f46798k;

    /* renamed from: l */
    public final Handler f46799l;

    /* renamed from: m */
    public final InterfaceC5621d f46800m;

    /* renamed from: n */
    public final RunnableC11123w0 f46801n;

    /* renamed from: o */
    public final Handler f46802o;

    /* renamed from: p */
    public final boolean f46803p;

    /* renamed from: q */
    public final boolean f46804q;

    /* renamed from: r */
    public final C8354n0 f46805r;

    /* renamed from: s */
    public C11094m1 f46806s;

    /* renamed from: t */
    public C11100o1 f46807t;

    /* renamed from: u */
    public PendingIntent f46808u;

    /* renamed from: v */
    public C3436q2 f46809v;

    /* renamed from: w */
    public C10375b f46810w;

    /* renamed from: x */
    public ServiceC11036P0 f46811x;

    /* renamed from: y */
    public boolean f46812y;

    /* renamed from: z */
    public final long f46813z;

    public C11008B0(C11120v0 c11120v0, AbstractServiceC11034O0 abstractServiceC11034O0, String str, InterfaceC4684e0 interfaceC4684e0, PendingIntent pendingIntent, C8354n0 c8354n0, C8354n0 c8354n02, C8354n0 c8354n03, InterfaceC11105q0 interfaceC11105q0, Bundle bundle, Bundle bundle2, InterfaceC5621d interfaceC5621d, boolean z8, boolean z9) {
        AbstractC5622e.m9360g("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.1] [" + AbstractC5617G.f22445a + "]");
        this.f46798k = c11120v0;
        this.f46793f = abstractServiceC11034O0;
        this.f46796i = str;
        this.f46808u = pendingIntent;
        this.f46785B = c8354n0;
        this.f46786C = c8354n02;
        this.f46805r = c8354n03;
        this.f46792e = interfaceC11105q0;
        this.f46787D = bundle2;
        this.f46800m = interfaceC5621d;
        this.f46803p = z8;
        this.f46804q = z9;
        BinderC11082i1 binderC11082i1 = new BinderC11082i1(this);
        this.f46794g = binderC11082i1;
        this.f46802o = new Handler(Looper.getMainLooper());
        Looper mo5684S0 = interfaceC4684e0.mo5684S0();
        Handler handler = new Handler(mo5684S0);
        this.f46799l = handler;
        this.f46806s = C11094m1.f47167F;
        this.f46790c = new HandlerC11132z0(this, mo5684S0);
        this.f46791d = new HandlerC11129y0(this, mo5684S0);
        Uri build = new Uri.Builder().scheme(C11008B0.class.getName()).appendPath(str).appendPath(String.valueOf(SystemClock.elapsedRealtime())).build();
        this.f46789b = build;
        C11028L0 c11028l0 = new C11028L0(this, build, handler, bundle, z8, c8354n0, c8354n02, C11108r0.f47277e, C11108r0.f47278f, bundle2);
        this.f46795h = c11028l0;
        this.f46797j = new C11130y1(Process.myUid(), 1008001300, 5, abstractServiceC11034O0.getPackageName(), binderC11082i1, bundle, ((C11266L) c11028l0.f46877l.f47926n).f47906c.f47922n);
        C11100o1 c11100o1 = new C11100o1(2, interfaceC4684e0);
        this.f46807t = c11100o1;
        AbstractC5617G.m9285b0(handler, new RunnableC7125f0(this, 26, c11100o1));
        this.f46813z = 3000L;
        this.f46801n = new RunnableC11123w0(this, 2);
        AbstractC5617G.m9285b0(handler, new RunnableC11123w0(this, 3));
    }

    /* renamed from: a */
    public static void m17992a(C11008B0 c11008b0) {
        synchronized (c11008b0.f46788a) {
            try {
                if (c11008b0.f46812y) {
                    return;
                }
                final C11121v1 m18332a1 = c11008b0.f46807t.m18332a1();
                if (!c11008b0.f46790c.hasMessages(1) && AbstractC11085j1.m18290e(m18332a1, c11008b0.f46806s.f47207c)) {
                    C0064d0 c0064d0 = c11008b0.f46794g.f47109f;
                    AbstractC8318Q m218n = c0064d0.m218n();
                    for (int i8 = 0; i8 < m218n.size(); i8++) {
                        final C11114t0 c11114t0 = (C11114t0) m218n.get(i8);
                        c0064d0.m221q(c11114t0);
                        final boolean m229y = c0064d0.m229y(c11114t0, 16);
                        final boolean m229y2 = c0064d0.m229y(c11114t0, 17);
                        c11008b0.m17995c(c11114t0, new InterfaceC11005A0() { // from class: t3.x0
                            @Override // p396t3.InterfaceC11005A0
                            /* renamed from: e */
                            public final void mo255e(InterfaceC11111s0 interfaceC11111s0, int i9) {
                                interfaceC11111s0.mo15115j(i9, C11121v1.this, m229y, m229y2, c11114t0.f47310c);
                            }
                        });
                    }
                    try {
                        c11008b0.f46795h.f46875j.mo15115j(0, m18332a1, true, true, 0);
                    } catch (RemoteException e3) {
                        AbstractC5622e.m9358e("MediaSessionImpl", "Exception in using media1 API", e3);
                    }
                }
                c11008b0.m18013v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: l */
    public static boolean m17993l(C11114t0 c11114t0) {
        return c11114t0 != null && Objects.equals(c11114t0.f47308a.f47931a.f47932a, "com.android.systemui");
    }

    /* renamed from: b */
    public final boolean m17994b(KeyEvent keyEvent, boolean z8, boolean z9) {
        RunnableC11065d runnableC11065d;
        C11114t0 m17998f = this.f46798k.f47328a.m17998f();
        m17998f.getClass();
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z8) {
            keyCode = 87;
        }
        if (keyCode == 126) {
            runnableC11065d = new RunnableC11065d(this, m17998f, 7);
        } else if (keyCode != 127) {
            if (keyCode != 272) {
                if (keyCode != 273) {
                    switch (keyCode) {
                        case 85:
                            if (!this.f46807t.mo5653D()) {
                                runnableC11065d = new RunnableC11065d(this, m17998f, 6);
                                break;
                            } else {
                                runnableC11065d = new RunnableC11065d(this, m17998f, 5);
                                break;
                            }
                        case 86:
                            runnableC11065d = new RunnableC11065d(this, m17998f, 4);
                            break;
                        case 87:
                            break;
                        case 88:
                            break;
                        case 89:
                            runnableC11065d = new RunnableC11065d(this, m17998f, 3);
                            break;
                        case 90:
                            runnableC11065d = new RunnableC11065d(this, m17998f, 2);
                            break;
                        default:
                            return false;
                    }
                }
                runnableC11065d = new RunnableC11065d(this, m17998f, 1);
            }
            runnableC11065d = new RunnableC11065d(this, m17998f, 9);
        } else {
            runnableC11065d = new RunnableC11065d(this, m17998f, 8);
        }
        AbstractC5617G.m9285b0(this.f46799l, new RunnableC7474z(this, m17998f, runnableC11065d, z9, 3));
        return true;
    }

    /* renamed from: c */
    public final void m17995c(C11114t0 c11114t0, InterfaceC11005A0 interfaceC11005A0) {
        int i8;
        BinderC11082i1 binderC11082i1 = this.f46794g;
        try {
            C4115U0 m223s = binderC11082i1.f47109f.m223s(c11114t0);
            if (m223s != null) {
                i8 = m223s.m7318u();
            } else if (!m18001i(c11114t0)) {
                return;
            } else {
                i8 = 0;
            }
            InterfaceC11111s0 interfaceC11111s0 = c11114t0.f47312e;
            if (interfaceC11111s0 != null) {
                interfaceC11005A0.mo255e(interfaceC11111s0, i8);
            }
        } catch (DeadObjectException unused) {
            binderC11082i1.f47109f.m201F(c11114t0);
        } catch (RemoteException e3) {
            AbstractC5622e.m9365l("MediaSessionImpl", "Exception in " + c11114t0, e3);
        }
    }

    /* renamed from: d */
    public final void m17996d(InterfaceC11005A0 interfaceC11005A0) {
        AbstractC8318Q m218n = this.f46794g.f47109f.m218n();
        for (int i8 = 0; i8 < m218n.size(); i8++) {
            m17995c((C11114t0) m218n.get(i8), interfaceC11005A0);
        }
        try {
            interfaceC11005A0.mo255e(this.f46795h.f46875j, 0);
        } catch (RemoteException e3) {
            AbstractC5622e.m9358e("MediaSessionImpl", "Exception in using media1 API", e3);
        }
    }

    /* renamed from: e */
    public final Handler m17997e() {
        return this.f46799l;
    }

    /* renamed from: f */
    public final C11114t0 m17998f() {
        AbstractC8318Q m218n = this.f46794g.f47109f.m218n();
        for (int i8 = 0; i8 < m218n.size(); i8++) {
            C11114t0 c11114t0 = (C11114t0) m218n.get(i8);
            if (m18002j(c11114t0)) {
                return c11114t0;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final void m17999g(C4676a0 c4676a0) {
        this.f46790c.m18396a(false, false);
        m17996d(new C11066d0(c4676a0));
        try {
            C9013C0 c9013c0 = this.f46795h.f46875j;
            C4695k c4695k = this.f46806s.f47221q;
            c9013c0.m15119p();
        } catch (RemoteException e3) {
            AbstractC5622e.m9358e("MediaSessionImpl", "Exception in using media1 API", e3);
        }
    }

    /* renamed from: h */
    public final void m18000h(C11114t0 c11114t0, boolean z8) {
        if (m18008q()) {
            boolean z9 = this.f46807t.mo5680Q0(16) && this.f46807t.mo5676O0() != null;
            boolean z10 = this.f46807t.mo5680Q0(31) || this.f46807t.mo5680Q0(20);
            C11114t0 m18012u = m18012u(c11114t0);
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            AbstractC3489c.m6426F(!false);
            sparseBooleanArray.append(1, true);
            AbstractC3489c.m6426F(!false);
            C4676a0 c4676a0 = new C4676a0(new C4707q(sparseBooleanArray));
            if (!z9 && z10) {
                C10161A mo16773t = this.f46792e.mo16773t(this.f46798k, m18012u);
                mo16773t.mo11832c(new RunnableC10201z(mo16773t, 0, new C0575p(this, m18012u, z8, c4676a0)), new ExecutorC1233r(4, this));
            } else {
                if (!z9) {
                    AbstractC5622e.m9364k("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                }
                AbstractC5617G.m9267L(this.f46807t);
                if (z8) {
                    m18009r(m18012u, c4676a0);
                }
            }
        }
    }

    /* renamed from: i */
    public final boolean m18001i(C11114t0 c11114t0) {
        return this.f46794g.f47109f.m228x(c11114t0) || this.f46795h.f46872g.m228x(c11114t0);
    }

    /* renamed from: j */
    public final boolean m18002j(C11114t0 c11114t0) {
        return Objects.equals(c11114t0.f47308a.f47931a.f47932a, this.f46793f.getPackageName()) && c11114t0.f47309b != 0 && new Bundle(c11114t0.f47313f).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    /* renamed from: k */
    public final boolean m18003k() {
        boolean z8;
        synchronized (this.f46788a) {
            z8 = this.f46812y;
        }
        return z8;
    }

    /* renamed from: m */
    public final InterfaceFutureC10167G m18004m(C11114t0 c11114t0, C8354n0 c8354n0) {
        return this.f46792e.mo16769j(this.f46798k, m18012u(c11114t0), c8354n0);
    }

    /* renamed from: n */
    public final C11108r0 m18005n(C11114t0 c11114t0) {
        int i8 = 1;
        boolean z8 = this.f46784A;
        C11028L0 c11028l0 = this.f46795h;
        if (z8 && m17993l(c11114t0)) {
            c11028l0.getClass();
            C11115t1 c11115t1 = C11108r0.f47277e;
            C11115t1 c11115t12 = c11028l0.f46888w;
            c11115t12.getClass();
            C4676a0 c4676a0 = c11028l0.f46889x;
            c4676a0.getClass();
            AbstractC8318Q abstractC8318Q = c11028l0.f46886u;
            AbstractC8318Q m13922p = abstractC8318Q == null ? null : AbstractC8318Q.m13922p(abstractC8318Q);
            AbstractC8318Q abstractC8318Q2 = c11028l0.f46887v;
            return new C11108r0(c11115t12, c4676a0, m13922p, abstractC8318Q2 != null ? AbstractC8318Q.m13922p(abstractC8318Q2) : null);
        }
        InterfaceC11105q0 interfaceC11105q0 = this.f46792e;
        C11120v0 c11120v0 = this.f46798k;
        C11108r0 mo16770p = interfaceC11105q0.mo16770p(c11120v0, c11114t0);
        if (m18002j(c11114t0)) {
            this.f46784A = true;
            AbstractC8318Q abstractC8318Q3 = mo16770p.f47282d;
            if (abstractC8318Q3 == null) {
                abstractC8318Q3 = c11120v0.f47328a.f46786C;
            }
            if (abstractC8318Q3.isEmpty()) {
                AbstractC8318Q abstractC8318Q4 = mo16770p.f47281c;
                if (abstractC8318Q4 == null) {
                    abstractC8318Q4 = c11120v0.f47328a.f46785B;
                }
                c11028l0.f46886u = abstractC8318Q4;
            } else {
                c11028l0.m18026Z(abstractC8318Q3);
            }
            boolean m7755a = c11028l0.f46889x.m7755a(17);
            C4676a0 c4676a02 = mo16770p.f47280b;
            boolean z9 = m7755a != c4676a02.m7755a(17);
            c11028l0.f46888w = mo16770p.f47279a;
            c11028l0.f46889x = c4676a02;
            if (!c11028l0.f46887v.isEmpty()) {
                Bundle bundle = c11028l0.f46885t;
                boolean z10 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
                boolean z11 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
                c11028l0.m18028b0();
                if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) != z10 || bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) != z11) {
                    ((C11266L) c11028l0.f46877l.f47926n).f47904a.setExtras(bundle);
                }
            }
            C11008B0 c11008b0 = c11028l0.f46873h;
            if (z9) {
                AbstractC5617G.m9285b0(c11008b0.f46799l, new RunnableC11016F0(c11028l0, c11008b0.f46807t, i8));
                return mo16770p;
            }
            c11028l0.m18029c0(c11008b0.f46807t);
        }
        return mo16770p;
    }

    /* renamed from: o */
    public final InterfaceFutureC10167G m18006o(C11114t0 c11114t0, C11112s1 c11112s1, Bundle bundle) {
        return this.f46792e.mo16768h(this.f46798k, m18012u(c11114t0), c11112s1, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m18007p(C11114t0 c11114t0, Intent intent) {
        boolean z8;
        Bundle extras = intent.getExtras();
        RunnableC1237v runnableC1237v = null;
        KeyEvent keyEvent = (extras == null || !extras.containsKey("android.intent.extra.KEY_EVENT")) ? null : (KeyEvent) extras.getParcelable("android.intent.extra.KEY_EVENT");
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON")) {
            AbstractServiceC11034O0 abstractServiceC11034O0 = this.f46793f;
            if ((component == null || Objects.equals(component.getPackageName(), abstractServiceC11034O0.getPackageName())) && keyEvent != null && keyEvent.getAction() == 0) {
                m18016y();
                if (this.f46792e.mo16771q(this.f46798k, c11114t0, intent)) {
                    return true;
                }
                int keyCode = keyEvent.getKeyCode();
                boolean hasSystemFeature = abstractServiceC11034O0.getPackageManager().hasSystemFeature("android.software.leanback");
                int i8 = c11114t0.f47309b;
                HandlerC11129y0 handlerC11129y0 = this.f46791d;
                if (keyCode != 79 && keyCode != 85) {
                    RunnableC1237v runnableC1237v2 = (RunnableC1237v) handlerC11129y0.f47379b;
                    if (runnableC1237v2 != null) {
                        handlerC11129y0.removeCallbacks(runnableC1237v2);
                        RunnableC1237v runnableC1237v3 = (RunnableC1237v) handlerC11129y0.f47379b;
                        handlerC11129y0.f47379b = null;
                        runnableC1237v = runnableC1237v3;
                    }
                    if (runnableC1237v != null) {
                        AbstractC5617G.m9285b0(handlerC11129y0, runnableC1237v);
                    }
                } else if (!hasSystemFeature && i8 == 0 && keyEvent.getRepeatCount() == 0) {
                    RunnableC1237v runnableC1237v4 = (RunnableC1237v) handlerC11129y0.f47379b;
                    if (runnableC1237v4 == null) {
                        RunnableC1237v runnableC1237v5 = new RunnableC1237v(handlerC11129y0, c11114t0, keyEvent, 15);
                        handlerC11129y0.f47379b = runnableC1237v5;
                        handlerC11129y0.postDelayed(runnableC1237v5, ViewConfiguration.getDoubleTapTimeout());
                        return true;
                    }
                    if (runnableC1237v4 != null) {
                        handlerC11129y0.removeCallbacks(runnableC1237v4);
                        handlerC11129y0.f47379b = null;
                    }
                    z8 = true;
                    if (!this.f46784A) {
                        return m17994b(keyEvent, z8, intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false));
                    }
                    C11028L0 c11028l0 = this.f46795h;
                    if ((keyCode == 85 || keyCode == 79) && z8) {
                        c11028l0.mo3165H();
                        return true;
                    }
                    if (i8 != 0) {
                        ((C11256B) ((C7541b) c11028l0.f46877l.f47927o).f31039m).f47879a.dispatchMediaButtonEvent(keyEvent);
                        return true;
                    }
                } else {
                    RunnableC1237v runnableC1237v6 = (RunnableC1237v) handlerC11129y0.f47379b;
                    if (runnableC1237v6 != null) {
                        handlerC11129y0.removeCallbacks(runnableC1237v6);
                        RunnableC1237v runnableC1237v7 = (RunnableC1237v) handlerC11129y0.f47379b;
                        handlerC11129y0.f47379b = null;
                        runnableC1237v = runnableC1237v7;
                    }
                    if (runnableC1237v != null) {
                        AbstractC5617G.m9285b0(handlerC11129y0, runnableC1237v);
                    }
                }
                z8 = false;
                if (!this.f46784A) {
                }
            }
        }
        return false;
    }

    /* renamed from: q */
    public final boolean m18008q() {
        int i8;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            C10173M c10173m = new C10173M();
            this.f46802o.post(new RunnableC7125f0(this, 25, c10173m));
            try {
                return ((Boolean) c10173m.get()).booleanValue();
            } catch (InterruptedException | ExecutionException e3) {
                throw new IllegalStateException(e3);
            }
        }
        C10375b c10375b = this.f46810w;
        if (c10375b != null && (i8 = Build.VERSION.SDK_INT) >= 31 && i8 < 33) {
            AbstractServiceC11034O0 abstractServiceC11034O0 = (AbstractServiceC11034O0) c10375b.f44270n;
            if (!abstractServiceC11034O0.m18034b(null).f47242w) {
                return abstractServiceC11034O0.m18037f(this.f46798k, true);
            }
        }
        return true;
    }

    /* renamed from: r */
    public final void m18009r(C11114t0 c11114t0, C4676a0 c4676a0) {
        m18012u(c11114t0);
        this.f46792e.getClass();
    }

    /* renamed from: s */
    public final InterfaceFutureC10167G m18010s(C11114t0 c11114t0, C8354n0 c8354n0, int i8, long j8) {
        return this.f46792e.mo16772r(this.f46798k, m18012u(c11114t0), c8354n0, i8, j8);
    }

    /* renamed from: t */
    public final void m18011t() {
        AbstractC5622e.m9360g("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.1] [" + AbstractC5617G.f22445a + "] [" + AbstractC4663N.m7717b() + "]");
        synchronized (this.f46788a) {
            try {
                if (this.f46812y) {
                    return;
                }
                this.f46812y = true;
                HandlerC11129y0 handlerC11129y0 = this.f46791d;
                RunnableC1237v runnableC1237v = (RunnableC1237v) handlerC11129y0.f47379b;
                if (runnableC1237v != null) {
                    handlerC11129y0.removeCallbacks(runnableC1237v);
                    handlerC11129y0.f47379b = null;
                }
                this.f46799l.removeCallbacksAndMessages(null);
                try {
                    AbstractC5617G.m9285b0(this.f46799l, new RunnableC11123w0(this, 0));
                } catch (Exception e3) {
                    AbstractC5622e.m9365l("MediaSessionImpl", "Exception thrown while closing", e3);
                }
                C11028L0 c11028l0 = this.f46795h;
                int i8 = Build.VERSION.SDK_INT;
                C11008B0 c11008b0 = c11028l0.f46873h;
                C11272S c11272s = c11028l0.f46877l;
                int i9 = 0;
                if (i8 < 31) {
                    ComponentName componentName = c11028l0.f46879n;
                    if (componentName == null) {
                        ((C11266L) c11272s.f47926n).f47904a.setMediaButtonReceiver(null);
                    } else {
                        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", c11008b0.f46789b);
                        intent.setComponent(componentName);
                        ((C11266L) c11272s.f47926n).f47904a.setMediaButtonReceiver(PendingIntent.getBroadcast(c11008b0.f46793f, 0, intent, C11028L0.f46871y));
                    }
                }
                C5640w c5640w = c11028l0.f46878m;
                if (c5640w != null) {
                    c11008b0.f46793f.unregisterReceiver(c5640w);
                }
                C11266L c11266l = (C11266L) c11272s.f47926n;
                c11266l.f47909f.kill();
                MediaSession mediaSession = c11266l.f47904a;
                if (i8 == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception e8) {
                        Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e8);
                    }
                }
                mediaSession.setCallback(null);
                c11266l.f47905b.f47903e.clear();
                mediaSession.release();
                BinderC11082i1 binderC11082i1 = this.f46794g;
                C0064d0 c0064d0 = binderC11082i1.f47109f;
                AbstractC8318Q m218n = c0064d0.m218n();
                int size = m218n.size();
                while (i9 < size) {
                    Object obj = m218n.get(i9);
                    i9++;
                    C11114t0 c11114t0 = (C11114t0) obj;
                    c0064d0.m201F(c11114t0);
                    InterfaceC11111s0 interfaceC11111s0 = c11114t0.f47312e;
                    if (interfaceC11111s0 != null) {
                        interfaceC11111s0.mo15107a();
                    }
                }
                Set set = binderC11082i1.f47110g;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    InterfaceC11111s0 interfaceC11111s02 = ((C11114t0) it.next()).f47312e;
                    if (interfaceC11111s02 != null) {
                        interfaceC11111s02.mo15107a();
                    }
                }
                set.clear();
                binderC11082i1.f47108e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: u */
    public final C11114t0 m18012u(C11114t0 c11114t0) {
        if (!this.f46784A || !m17993l(c11114t0)) {
            return c11114t0;
        }
        C11114t0 m17998f = m17998f();
        m17998f.getClass();
        return m17998f;
    }

    /* renamed from: v */
    public final void m18013v() {
        Handler handler = this.f46799l;
        RunnableC11123w0 runnableC11123w0 = this.f46801n;
        handler.removeCallbacks(runnableC11123w0);
        if (this.f46804q) {
            long j8 = this.f46813z;
            if (j8 > 0) {
                if (this.f46807t.mo5673N() || this.f46807t.mo5708f()) {
                    handler.postDelayed(runnableC11123w0, j8);
                }
            }
        }
    }

    /* renamed from: w */
    public final void m18014w(C11100o1 c11100o1, C11100o1 c11100o12) {
        C11028L0 c11028l0 = this.f46795h;
        this.f46807t = c11100o12;
        if (c11100o1 != null) {
            C3436q2 c3436q2 = this.f46809v;
            AbstractC3489c.m6427G(c3436q2);
            c11100o1.mo5738u(c3436q2);
        }
        C3436q2 c3436q22 = new C3436q2(this, c11100o12);
        c11100o12.mo5656E0(c3436q22);
        this.f46809v = c3436q22;
        try {
            c11028l0.f46875j.m15122s(0, c11100o1, c11100o12);
        } catch (RemoteException e3) {
            AbstractC5622e.m9358e("MediaSessionImpl", "Exception in using media1 API", e3);
        }
        if (c11100o1 == null) {
            ((C11266L) c11028l0.f46877l.f47926n).f47904a.setActive(true);
        }
        this.f46806s = new C11094m1(c11100o12.mo5724n(), 0, c11100o12.m18332a1(), c11100o12.m18331Z0(), c11100o12.m18331Z0(), 0, c11100o12.mo5718k(), c11100o12.mo5704d(), c11100o12.mo5745x0(), c11100o12.mo5685T(), c11100o12.m18334c1(), 0, c11100o12.mo5680Q0(18) ? c11100o12.mo5671M() : C4665P.f18163K, c11100o12.mo5680Q0(22) ? c11100o12.mo5689V() : 1.0f, c11100o12.mo5680Q0(21) ? c11100o12.mo5693X() : C4681d.f18301h, c11100o12.mo5680Q0(28) ? c11100o12.mo5681R() : C5215c.f21020d, c11100o12.mo5703c0(), c11100o12.mo5680Q0(23) ? c11100o12.mo5726o() : 0, c11100o12.m18336e1(), c11100o12.mo5653D(), 1, c11100o12.mo5723m0(), c11100o12.mo5700b(), c11100o12.mo5673N(), c11100o12.mo5708f(), c11100o12.m18335d1(), c11100o12.mo5672M0(), c11100o12.mo5736t(), c11100o12.mo5669L(), c11100o12.mo5680Q0(30) ? c11100o12.mo5663I() : C4722x0.f18706b, c11100o12.mo5747y0());
        m17999g(c11100o12.mo6092B());
    }

    /* renamed from: x */
    public final void m18015x(PendingIntent pendingIntent) {
        this.f46808u = pendingIntent;
        BinderC11082i1 binderC11082i1 = this.f46794g;
        AbstractC8318Q m218n = binderC11082i1.f47109f.m218n();
        for (int i8 = 0; i8 < m218n.size(); i8++) {
            C11114t0 c11114t0 = (C11114t0) m218n.get(i8);
            if (c11114t0.f47309b >= 3 && binderC11082i1.f47109f.m228x(c11114t0)) {
                m17995c(c11114t0, new C11069e0(pendingIntent));
                if (m18002j(c11114t0)) {
                    try {
                        this.f46795h.f46875j.mo15111f(0, pendingIntent);
                    } catch (RemoteException e3) {
                        AbstractC5622e.m9358e("MediaSessionImpl", "Exception in using media1 API", e3);
                    }
                }
            }
        }
    }

    /* renamed from: y */
    public final void m18016y() {
        if (Looper.myLooper() != this.f46799l.getLooper()) {
            throw new IllegalStateException("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
        }
    }
}

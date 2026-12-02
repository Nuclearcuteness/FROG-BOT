package p055G2;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import androidx.media3.p232ui.SubtitleView;
import com.anilili.playback.PlaybackService;
import com.frogmode.skeleton.ListeningService;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.chromium.net.UrlRequest;
import p003A2.RunnableC0045N;
import p009B0.C0307x;
import p029D2.C0585z;
import p037E2.C0724f;
import p037E2.C0725g;
import p037E2.C0739u;
import p038E3.C0767b;
import p064H2.C1432l;
import p071I1.AbstractC1675M;
import p071I1.AbstractComponentCallbacksC1710u;
import p071I1.C1701l;
import p091K4.C2481j5;
import p109M4.C3057n0;
import p125O4.AbstractC3258C;
import p125O4.AbstractC3265D2;
import p125O4.C3260C1;
import p125O4.C3323S1;
import p125O4.C3449t2;
import p164T1.C4481k;
import p172U1.InterfaceC4647C0;
import p174U3.AbstractC4759u;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p189W0.C5180F;
import p189W0.EnumC5178D;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5614D;
import p199X1.C5639v;
import p199X1.RunnableC5620c;
import p206Y.C5707d;
import p247c4.C6491A;
import p251d.DialogC6804n;
import p251d.ViewTreeObserverOnDrawListenerC6799i;
import p269f1.C7079f;
import p270f2.C7090B;
import p270f2.C7092D;
import p270f2.C7111X;
import p270f2.C7113Z;
import p270f2.C7127g0;
import p270f2.C7156z;
import p279g2.C7402D;
import p279g2.C7426b;
import p279g2.C7445k0;
import p279g2.C7446l;
import p279g2.C7449m0;
import p279g2.SurfaceHolderCallbackC7397A;
import p288h2.C7540a;
import p288h2.C7547h;
import p297i2.C7746B;
import p297i2.C7776z;
import p300i5.AbstractC8276x5;
import p307j1.AbstractC8893e;
import p307j1.C8892d;
import p322k7.C9528m0;
import p339m6.RunnableC10201z;
import p442z0.AbstractC12295c;

/* renamed from: G2.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1218c implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f4179m;

    /* renamed from: n */
    public final /* synthetic */ Object f4180n;

    public /* synthetic */ RunnableC1218c(int i8, Object obj) {
        this.f4179m = i8;
        this.f4180n = obj;
    }

    /* renamed from: a */
    private final void m2522a() {
        C7449m0 c7449m0 = (C7449m0) this.f4180n;
        synchronized (c7449m0.f30677o) {
            C7445k0 c7445k0 = c7449m0.f30680r;
            if (c7445k0 != null) {
                c7445k0.f30664c.m9241a(4).m9239b();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v19, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v31, types: [E6.g, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        Throwable th;
        ScheduledFuture<?> scheduledFuture;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        String m11774B;
        TelephonyManager telephonyManager;
        Object obj;
        int i8 = 16;
        int i9 = 26;
        int i10 = 0;
        switch (this.f4179m) {
            case 0:
                ((C1220e) this.f4180n).f4189s.mo1079s();
                return;
            case 1:
                ((C1196C) this.f4180n).f4100s--;
                return;
            case 2:
                C1432l c1432l = (C1432l) this.f4180n;
                Surface surface = c1432l.f5006t;
                if (surface != null) {
                    Iterator it = c1432l.f4999m.iterator();
                    while (it.hasNext()) {
                        ((SurfaceHolderCallbackC7397A) it.next()).f30314m.m12813z1(null);
                    }
                }
                SurfaceTexture surfaceTexture = c1432l.f5005s;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                c1432l.f5005s = null;
                c1432l.f5006t = null;
                return;
            case 3:
                C1701l c1701l = (C1701l) this.f4180n;
                AbstractC5444k.m9028h(c1701l, "this$0");
                AbstractC5444k.m9028h(null, "$operation");
                c1701l.m3719a(null);
                return;
            case 4:
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = (AbstractComponentCallbacksC1710u) this.f4180n;
                abstractComponentCallbacksC1710u.f6068a0.f5948r.m645f(abstractComponentCallbacksC1710u.f6077p);
                abstractComponentCallbacksC1710u.f6077p = null;
                return;
            case 5:
                Iterator it2 = ((AbstractC1675M) this.f4180n).f5884n.iterator();
                if (it2.hasNext()) {
                    it2.next().getClass();
                    throw new ClassCastException();
                }
                return;
            case 6:
                if (!AbstractC5444k.m9023c(C2481j5.f8978i, (String) this.f4180n) || (webView = C2481j5.f8977h) == null) {
                    return;
                }
                webView.loadUrl("about:blank");
                return;
            case 7:
                Socket socket = (Socket) this.f4180n;
                try {
                    try {
                        socket.setSoTimeout(30000);
                        C3449t2 c3449t2 = new C3449t2(new BufferedOutputStream(socket.getOutputStream()));
                        scheduledFuture = C3323S1.f11956j.scheduleWithFixedDelay(new RunnableC0045N(c3449t2, 11, socket), 60000L, 60000L, TimeUnit.MILLISECONDS);
                        try {
                            C3323S1 c3323s1 = C3323S1.f11947a;
                            C3323S1.m5893g(socket, c3449t2);
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(false);
                            }
                            socket.close();
                        } catch (IOException unused) {
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(false);
                            }
                            socket.close();
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(false);
                            }
                            try {
                                socket.close();
                                throw th;
                            } catch (Throwable th3) {
                                AbstractC4759u.m7903z(th3);
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        AbstractC4759u.m7903z(th4);
                        return;
                    }
                } catch (IOException unused2) {
                    scheduledFuture = null;
                } catch (Throwable th5) {
                    th = th5;
                    scheduledFuture = null;
                }
                return;
            case 8:
                PlaybackService playbackService = (PlaybackService) this.f4180n;
                playbackService.f26579J = false;
                C3260C1 c3260c1 = playbackService.f26584u;
                if (c3260c1 == null) {
                    return;
                }
                C4481k m5766b = c3260c1.m5766b();
                if (AbstractC3265D2.m5799b0(m5766b.mo5700b(), PlaybackService.f26566W == m5766b, m5766b.mo5653D())) {
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    String m5767c = c3260c1.m5767c();
                    if (m5767c == null) {
                        m5767c = "none";
                    }
                    c3057n0.m5415e("PlaybackService cast load gave up afterMs=15000 receiver=" + m5767c + " positionMs=" + playbackService.f26573D + "; returning playback to this device");
                    AbstractC3258C.m5764a("The TV didn't start this episode. Playing it here instead.");
                    c3260c1.m5765a();
                    return;
                }
                return;
            case 9:
                C5180F c5180f = (C5180F) this.f4180n;
                c5180f.f20892n = null;
                C5707d c5707d = c5180f.f20891m;
                int i11 = c5707d.f22632o;
                if (i11 > 0) {
                    Object[] objArr = c5707d.f22630m;
                    int i12 = 0;
                    bool = null;
                    bool2 = null;
                    do {
                        EnumC5178D enumC5178D = (EnumC5178D) objArr[i12];
                        int ordinal = enumC5178D.ordinal();
                        if (ordinal == 0) {
                            bool3 = Boolean.TRUE;
                        } else if (ordinal != 1) {
                            if ((ordinal == 2 || ordinal == 3) && !AbstractC5444k.m9023c(bool, Boolean.FALSE)) {
                                bool2 = Boolean.valueOf(enumC5178D == EnumC5178D.f20874o);
                            }
                            i12++;
                        } else {
                            bool3 = Boolean.FALSE;
                        }
                        bool = bool3;
                        bool2 = bool;
                        i12++;
                    } while (i12 < i11);
                } else {
                    bool = null;
                    bool2 = null;
                }
                c5707d.m9507g();
                boolean m9023c = AbstractC5444k.m9023c(bool, Boolean.TRUE);
                C6491A c6491a = c5180f.f20880b;
                if (m9023c) {
                    ((InputMethodManager) c6491a.f26215o.getValue()).restartInput((View) c6491a.f26214n);
                }
                if (bool2 != null) {
                    if (bool2.booleanValue()) {
                        ((C0307x) ((C0307x) c6491a.f26216p).f990n).mo723O();
                    } else {
                        ((C0307x) ((C0307x) c6491a.f26216p).f990n).mo712C();
                    }
                }
                if (AbstractC5444k.m9023c(bool, Boolean.FALSE)) {
                    ((InputMethodManager) c6491a.f26215o.getValue()).restartInput((View) c6491a.f26214n);
                    return;
                }
                return;
            case 10:
                C5639v c5639v = (C5639v) this.f4180n;
                C0724f c0724f = (C0724f) c5639v.f22521a.get();
                if (c0724f != null) {
                    int m9390b = c5639v.f22523c.m9390b();
                    C0725g c0725g = c0724f.f2525a;
                    synchronized (c0725g) {
                        int i13 = c0725g.f2546n;
                        if (i13 == 0 || c0725g.f2537e) {
                            if (i13 != m9390b || c0725g.f2547o == null) {
                                c0725g.f2546n = m9390b;
                                if (m9390b != 1 && m9390b != 0 && m9390b != 8) {
                                    if (c0725g.f2547o == null) {
                                        Context context = c0725g.f2533a;
                                        String str = AbstractC5617G.f22445a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                m11774B = AbstractC6581D.m11774B(networkCountryIso);
                                                c0725g.f2547o = m11774B;
                                            }
                                        }
                                        m11774B = AbstractC6581D.m11774B(Locale.getDefault().getCountry());
                                        c0725g.f2547o = m11774B;
                                    }
                                    c0725g.f2544l = c0725g.m1587e(m9390b);
                                    c0725g.f2536d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    c0725g.m1588f(c0725g.f2539g > 0 ? (int) (elapsedRealtime - c0725g.f2540h) : 0, c0725g.f2541i, c0725g.f2544l);
                                    c0725g.f2540h = elapsedRealtime;
                                    c0725g.f2541i = 0L;
                                    c0725g.f2543k = 0L;
                                    c0725g.f2542j = 0L;
                                    C0739u c0739u = c0725g.f2538f;
                                    c0739u.f2583a.clear();
                                    c0739u.f2585c = -1;
                                    c0739u.f2586d = 0;
                                    c0739u.f2587e = 0;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 11:
                ViewTreeObserverOnDrawListenerC6799i viewTreeObserverOnDrawListenerC6799i = (ViewTreeObserverOnDrawListenerC6799i) this.f4180n;
                AbstractC5444k.m9028h(viewTreeObserverOnDrawListenerC6799i, "this$0");
                Runnable runnable = viewTreeObserverOnDrawListenerC6799i.f27246n;
                if (runnable != null) {
                    runnable.run();
                    viewTreeObserverOnDrawListenerC6799i.f27246n = null;
                    return;
                }
                return;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                DialogC6804n.m12132c((DialogC6804n) this.f4180n);
                return;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((C7079f) this.f4180n).mo15a();
                return;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((C7079f) this.f4180n).mo15a();
                return;
            case AbstractC12295c.f51960e /* 15 */:
                C7156z c7156z = (C7156z) this.f4180n;
                c7156z.getClass();
                c7156z.f28803h.mo1242l();
                return;
            case 16:
                ((InterfaceC4647C0) this.f4180n).mo1252v();
                return;
            case 17:
                C7092D c7092d = (C7092D) this.f4180n;
                c7092d.getClass();
                c7092d.f28707m.m12480f(new C7090B(c7092d, i10), true);
                return;
            case 18:
                C7113Z c7113z = (C7113Z) this.f4180n;
                c7113z.getClass();
                try {
                    c7113z.f28598c.mo5055m(AbstractC5619b.m9347t());
                    return;
                } catch (Exception e3) {
                    AbstractC5622e.m9358e("MultiInputVG", "Error releasing GlObjectsProvider", e3);
                    return;
                }
            case 19:
                C7113Z c7113z2 = ((C7111X) this.f4180n).f28593n;
                c7113z2.f28600e.mo2435c(c7113z2.f28615t);
                return;
            case 20:
                C0767b c0767b = (C0767b) this.f4180n;
                ((C7127g0) c0767b.f2694o).f28675d.mo2435c(c0767b.f2693n);
                return;
            case 21:
                ((InterfaceC5040a) this.f4180n).mo15a();
                return;
            case 22:
                C7426b c7426b = (C7426b) this.f4180n;
                if (c7426b.f30548c.f2048m) {
                    c7426b.f30546a.f30314m.m12785C1(3, false);
                    return;
                }
                return;
            case 23:
                C7402D c7402d = (C7402D) this.f4180n;
                c7402d.getClass();
                String str2 = AbstractC5617G.f22445a;
                Integer valueOf = Integer.valueOf(AbstractC4881d.m8115u(c7402d.f30377r).generateAudioSessionId());
                C0585z c0585z = c7402d.f30348R;
                c0585z.f2100f = valueOf;
                RunnableC5620c runnableC5620c = new RunnableC5620c(c0585z, valueOf, i10);
                C5614D c5614d = (C5614D) c0585z.f2097c;
                if (c5614d.f22438a.getLooper().getThread().isAlive()) {
                    c5614d.m9245f(runnableC5620c);
                    return;
                }
                return;
            case 24:
                m2522a();
                return;
            case 25:
                C7547h c7547h = (C7547h) this.f4180n;
                C7540a m13068W = c7547h.m13068W();
                c7547h.m13073b0(m13068W, 1028, new C7446l(i9, m13068W));
                c7547h.f31057r.m9385d();
                return;
            case 26:
                C7776z c7776z = (C7776z) this.f4180n;
                if (c7776z.f31859k0 >= 300000) {
                    ((C7746B) c7776z.f31871t.f20878n).f31666f1 = true;
                    c7776z.f31859k0 = 0L;
                    return;
                }
                return;
            case 27:
                AbstractC8276x5.m13811S((SubtitleView) this.f4180n);
                return;
            case 28:
                Activity activity = (Activity) this.f4180n;
                if (activity.isFinishing()) {
                    return;
                }
                Class cls = AbstractC8893e.f37190a;
                int i14 = Build.VERSION.SDK_INT;
                if (i14 >= 28) {
                    activity.recreate();
                    return;
                }
                boolean z8 = i14 == 26 || i14 == 27;
                Method method = AbstractC8893e.f37195f;
                if ((!z8 || method != null) && (AbstractC8893e.f37194e != null || AbstractC8893e.f37193d != null)) {
                    try {
                        Object obj2 = AbstractC8893e.f37192c.get(activity);
                        if (obj2 != null && (obj = AbstractC8893e.f37191b.get(activity)) != null) {
                            Application application = activity.getApplication();
                            C8892d c8892d = new C8892d(activity);
                            application.registerActivityLifecycleCallbacks(c8892d);
                            Handler handler = AbstractC8893e.f37196g;
                            handler.post(new RunnableC10201z(c8892d, 15, obj2));
                            try {
                                if (i14 == 26 || i14 == 27) {
                                    Boolean bool4 = Boolean.FALSE;
                                    method.invoke(obj, obj2, null, null, 0, bool4, null, null, bool4, bool4);
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new RunnableC10201z(application, i8, c8892d));
                                return;
                            } finally {
                                handler.post(new RunnableC10201z(application, i8, c8892d));
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                }
                activity.recreate();
                return;
            default:
                C7402D c7402d2 = ((ListeningService) this.f4180n).f26596s;
                if (c7402d2 == null) {
                    AbstractC5444k.m9032l("player");
                    throw null;
                }
                c7402d2.mo5728p(false);
                C9528m0 c9528m0 = ListeningService.f26591A;
                c9528m0.getClass();
                c9528m0.m15773k(null, 0L);
                return;
        }
    }

    public /* synthetic */ RunnableC1218c(Object obj, int i8, Object obj2) {
        this.f4179m = i8;
        this.f4180n = obj;
    }
}

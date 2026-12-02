package p003A2;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.IBinder;
import android.telephony.TelephonyManager;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.chromium.net.UrlRequest;
import p029D2.C0585z;
import p047F3.ExecutorC1083v;
import p050F6.AbstractC1147p;
import p055G2.C1220e;
import p055G2.InterfaceC1211S;
import p055G2.InterfaceC1212T;
import p064H2.C1432l;
import p066H4.C1471x;
import p071I1.C1694e;
import p071I1.C1695f;
import p072I2.InterfaceC1718C;
import p091K4.C2481j5;
import p095L.C2770w;
import p109M4.C3057n0;
import p125O4.C3449t2;
import p129P.AbstractC3488b;
import p133P4.C3518i;
import p141Q4.C3698v;
import p164T1.C4476f;
import p172U1.C4657H0;
import p172U1.C4726z0;
import p174U3.AbstractC4759u;
import p174U3.C4743e;
import p174U3.C4757s;
import p174U3.InterfaceC4740b;
import p181V1.AbstractC4881d;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.C5611A;
import p199X1.C5614D;
import p199X1.C5625h;
import p199X1.C5632o;
import p199X1.C5638u;
import p199X1.C5640w;
import p199X1.C5641x;
import p199X1.InterfaceC5627j;
import p199X1.RunnableC5620c;
import p228a5.C5932G;
import p247c4.C6503l;
import p270f2.AbstractC7114a;
import p270f2.C7094F;
import p270f2.C7113Z;
import p270f2.C7132j;
import p270f2.C7155y;
import p270f2.C7156z;
import p270f2.InterfaceC7100L;
import p279g2.SurfaceHolderCallbackC7397A;
import p339m6.C10173M;
import p339m6.InterfaceFutureC10167G;
import p403u3.C11272S;
import p442z0.AbstractC12295c;

/* renamed from: A2.N */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0045N implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f99m;

    /* renamed from: n */
    public final /* synthetic */ Object f100n;

    /* renamed from: o */
    public final /* synthetic */ Object f101o;

    public /* synthetic */ RunnableC0045N(InterfaceC7100L interfaceC7100L, Exception exc, long j8, int i8) {
        this.f99m = i8;
        this.f100n = interfaceC7100L;
        this.f101o = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i8 = 3;
        int i9 = 8;
        int i10 = 1;
        int i11 = 0;
        switch (this.f99m) {
            case 0:
                ((InterfaceC5627j) this.f100n).accept(this.f101o);
                return;
            case 1:
                ((C0066e0) this.f100n).m236E((InterfaceC1718C) this.f101o);
                return;
            case 2:
                Runnable runnable = (Runnable) this.f100n;
                AbstractC5444k.m9028h(runnable, "$command");
                ExecutorC1083v executorC1083v = (ExecutorC1083v) this.f101o;
                AbstractC5444k.m9028h(executorC1083v, "this$0");
                try {
                    runnable.run();
                    return;
                } finally {
                    executorC1083v.m2176c();
                }
            case 3:
                ((C1220e) ((C2770w) this.f100n).f9799o).f4189s.mo1069b((C4657H0) this.f101o);
                return;
            case 4:
                ((InterfaceC1212T) this.f100n).mo1069b((C4657H0) this.f101o);
                return;
            case 5:
                C11272S c11272s = (C11272S) this.f100n;
                c11272s.getClass();
                String str = AbstractC5617G.f22445a;
                ((InterfaceC1211S) c11272s.f47927o).mo2491b((C4657H0) this.f101o);
                return;
            case 6:
                C11272S c11272s2 = (C11272S) this.f100n;
                c11272s2.getClass();
                String str2 = AbstractC5617G.f22445a;
                ((InterfaceC1211S) c11272s2.f47927o).mo2486H((Exception) this.f101o);
                return;
            case 7:
                C11272S c11272s3 = (C11272S) this.f100n;
                c11272s3.getClass();
                String str3 = AbstractC5617G.f22445a;
                ((InterfaceC1211S) c11272s3.f47927o).mo2493h((String) this.f101o);
                return;
            case 8:
                C1432l c1432l = (C1432l) this.f100n;
                SurfaceTexture surfaceTexture = c1432l.f5005s;
                Surface surface = c1432l.f5006t;
                SurfaceTexture surfaceTexture2 = (SurfaceTexture) this.f101o;
                Surface surface2 = new Surface(surfaceTexture2);
                c1432l.f5005s = surfaceTexture2;
                c1432l.f5006t = surface2;
                Iterator it = c1432l.f4999m.iterator();
                while (it.hasNext()) {
                    ((SurfaceHolderCallbackC7397A) it.next()).f30314m.m12813z1(surface2);
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 9:
                ViewGroup viewGroup = (ViewGroup) this.f100n;
                AbstractC5444k.m9028h(viewGroup, "$container");
                C1694e c1694e = (C1694e) this.f101o;
                AbstractC5444k.m9028h(c1694e, "this$0");
                viewGroup.endViewTransition(null);
                C1695f c1695f = c1694e.f5992b;
                throw null;
            case 10:
                C2481j5 c2481j5 = C2481j5.f8970a;
                C2481j5.m4706c((String) this.f100n, (String) this.f101o, "request", null);
                return;
            case 11:
                Socket socket = (Socket) this.f101o;
                if (System.currentTimeMillis() - ((C3449t2) this.f100n).f12448m.get() >= 60000) {
                    try {
                        socket.close();
                        return;
                    } catch (Throwable th) {
                        AbstractC4759u.m7903z(th);
                        return;
                    }
                }
                return;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((C3698v) this.f100n).f13420t = null;
                ((C1471x) this.f101o).mo15a();
                return;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C3698v c3698v = (C3698v) this.f101o;
                IBinder windowToken = c3698v.getWindowToken();
                InputMethodManager inputMethodManager = (InputMethodManager) this.f100n;
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
                boolean showSoftInput = inputMethodManager.showSoftInput(c3698v, 0);
                c3698v.setShowSoftInputOnFocus(false);
                C3057n0 c3057n0 = C3057n0.f11008a;
                List<InputMethodInfo> enabledInputMethodList = inputMethodManager.getEnabledInputMethodList();
                AbstractC5444k.m9027g(enabledInputMethodList, "getEnabledInputMethodList(...)");
                c3057n0.m5415e("TvNativeTextField show accepted=" + showSoftInput + " ime=" + AbstractC1147p.m2306R0(enabledInputMethodList, null, null, null, 0, null, new C3518i(i9), 31));
                C1471x c1471x = new C1471x(c3698v, i8, inputMethodManager);
                RunnableC0045N runnableC0045N = c3698v.f13420t;
                if (runnableC0045N != null) {
                    c3698v.removeCallbacks(runnableC0045N);
                }
                RunnableC0045N runnableC0045N2 = new RunnableC0045N(c3698v, 12, c1471x);
                c3698v.f13420t = runnableC0045N2;
                c3698v.postDelayed(runnableC0045N2, 250L);
                return;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C4743e c4743e = (C4743e) this.f100n;
                C6503l c6503l = (C6503l) this.f101o;
                synchronized (c4743e.f18780k) {
                    try {
                        ArrayList arrayList = c4743e.f18779j;
                        int size = arrayList.size();
                        int i12 = 0;
                        while (i12 < size) {
                            Object obj = arrayList.get(i12);
                            i12++;
                            ((InterfaceC4740b) obj).mo7831c(c6503l, false);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC4881d.f19493a = (AudioManager) ((Context) this.f100n).getSystemService("audio");
                ((C5625h) this.f101o).m9377g();
                return;
            case 16:
                C0585z c0585z = (C0585z) this.f100n;
                Object apply = ((C4476f) this.f101o).apply(c0585z.f2100f);
                c0585z.f2100f = apply;
                RunnableC5620c runnableC5620c = new RunnableC5620c(c0585z, apply, i10);
                C5614D c5614d = (C5614D) c0585z.f2097c;
                if (c5614d.f22438a.getLooper().getThread().isAlive()) {
                    c5614d.m9245f(runnableC5620c);
                    return;
                }
                return;
            case 17:
                C5641x c5641x = (C5641x) this.f100n;
                c5641x.getClass();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) this.f101o).registerReceiver(new C5640w(i11, c5641x), intentFilter);
                return;
            case 18:
                C5641x c5641x2 = (C5641x) ((C5640w) this.f100n).f22525b;
                c5641x2.getClass();
                Context context = (Context) this.f101o;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            i8 = type != 9 ? 8 : 7;
                                        }
                                        i8 = 5;
                                    }
                                }
                                i8 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                case AbstractC12295c.f51960e /* 15 */:
                                case 17:
                                    i8 = 4;
                                    break;
                                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                    i8 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i8 = 6;
                                    break;
                                case 18:
                                    i8 = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i8 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i8 = 1;
                        }
                    } catch (SecurityException unused) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i8 != 5) {
                        c5641x2.m9391c(i8);
                        return;
                    }
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        telephonyManager.getClass();
                        C5638u c5638u = new C5638u(c5641x2);
                        telephonyManager.registerTelephonyCallback((Executor) c5641x2.f22529c, c5638u);
                        telephonyManager.unregisterTelephonyCallback(c5638u);
                        return;
                    } catch (RuntimeException unused2) {
                        c5641x2.m9391c(5);
                        return;
                    }
                }
                i8 = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                c5641x2.m9391c(i8);
                return;
            case 19:
                if (((C10173M) this.f100n).isCancelled()) {
                    ((InterfaceFutureC10167G) this.f101o).cancel(false);
                    return;
                }
                return;
            case 20:
                WebView webView = (WebView) this.f100n;
                if (webView.isAttachedToWindow()) {
                    webView.evaluateJavascript("window.__miruroTvFocusKind ? window.__miruroTvFocusKind() : 'page';", new C5932G(i11, (InterfaceC5122Z) this.f101o));
                    return;
                }
                return;
            case 21:
                String uuid = ((UUID) this.f101o).toString();
                AbstractC5444k.m9027g(uuid, "id.toString()");
                AbstractC3488b.m6406n((C4757s) this.f100n, uuid);
                return;
            case 22:
                ((AbstractC7114a) this.f100n).f28620d.mo181a(C4726z0.m7823a((Exception) this.f101o));
                return;
            case 23:
                ((C7132j) this.f100n).f28702g.mo181a(C4726z0.m7823a((Exception) this.f101o));
                return;
            case 24:
                C7156z c7156z = (C7156z) this.f100n;
                c7156z.getClass();
                c7156z.f28803h.mo1237f(((C7155y) this.f101o).f28793b.f18575y);
                return;
            case 25:
                C7094F c7094f = (C7094F) this.f100n;
                c7094f.getClass();
                C5611A c5611a = (C5611A) this.f101o;
                c7094f.f28542j.mo1235b(c5611a.f22433a, c5611a.f22434b);
                return;
            case 26:
                C7094F c7094f2 = (C7094F) this.f100n;
                c7094f2.getClass();
                c7094f2.f28542j.mo1234a(C4726z0.m7823a((InterruptedException) this.f101o));
                return;
            case 27:
                ((C7094F) this.f100n).f28542j.mo1234a(C4726z0.m7823a((Exception) this.f101o));
                return;
            case 28:
                C7094F c7094f3 = (C7094F) this.f100n;
                c7094f3.getClass();
                c7094f3.f28542j.mo1234a(C4726z0.m7823a((C5632o) this.f101o));
                return;
            default:
                C7113Z c7113z = (C7113Z) this.f100n;
                c7113z.getClass();
                C4726z0 c4726z0 = (C4726z0) this.f101o;
                if (!AbstractC5147m.m8426E(c4726z0)) {
                    c4726z0 = C4726z0.m7823a(c4726z0);
                }
                c7113z.f28600e.mo2433a(c4726z0);
                return;
        }
    }

    public /* synthetic */ RunnableC0045N(Object obj, int i8, Object obj2) {
        this.f99m = i8;
        this.f100n = obj;
        this.f101o = obj2;
    }
}

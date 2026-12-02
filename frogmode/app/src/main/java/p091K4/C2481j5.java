package p091K4;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.concurrent.atomic.AtomicLong;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p055G2.RunnableC1218c;
import p102L6.EnumC2975a;
import p109M4.AbstractC3079y0;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p149R3.AbstractC3753a;
import p174U3.AbstractC4759u;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.C7703r;
import p293h7.C7716x0;
import p293h7.InterfaceC7692l0;
import p293h7.InterfaceC7701q;
import p304j$.util.concurrent.ConcurrentHashMap;
import p322k7.C9497U;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p442z0.AbstractC12295c;

/* renamed from: K4.j5 */
/* loaded from: classes.dex */
public final class C2481j5 {

    /* renamed from: a */
    public static final C2481j5 f8970a = new C2481j5();

    /* renamed from: b */
    public static final C2361ab f8971b;

    /* renamed from: c */
    public static final C9497U f8972c;

    /* renamed from: d */
    public static final Handler f8973d;

    /* renamed from: e */
    public static final AtomicLong f8974e;

    /* renamed from: f */
    public static final C10725c f8975f;

    /* renamed from: g */
    public static final ConcurrentHashMap f8976g;

    /* renamed from: h */
    public static volatile WebView f8977h;

    /* renamed from: i */
    public static volatile String f8978i;

    static {
        C2361ab c2361ab = new C2361ab("flixcloud");
        f8971b = c2361ab;
        f8972c = c2361ab.f8498e;
        f8973d = new Handler(Looper.getMainLooper());
        f8974e = new AtomicLong(0L);
        f8975f = new C10725c();
        f8976g = new ConcurrentHashMap();
    }

    /* renamed from: a */
    public static void m4704a(WebView webView) {
        Object m7903z;
        Object m7903z2;
        C3057n0 c3057n0 = C3057n0.f11008a;
        c3057n0.m5415e("FlixcloudBridge.attach");
        f8977h = webView;
        AbstractC3079y0.m5456c("flixcloud", true);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMixedContentMode(0);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setSupportMultipleWindows(false);
        String userAgentString = settings.getUserAgentString();
        AbstractC5444k.m9027g(userAgentString, "getUserAgentString(...)");
        settings.setUserAgentString(AbstractC7056w.m12388F0(userAgentString, "; wv", "", false));
        if (AbstractC5427e.m8892D("MUTE_AUDIO")) {
            try {
                AbstractC3753a.m6977d(webView);
                m7903z = C0900B.f3255a;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (!(m7903z instanceof C0913l)) {
                C3057n0.f11008a.m5415e("FlixcloudBridge audio muted");
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("FlixcloudBridge could not mute resolver audio", m1988a);
            }
        } else {
            c3057n0.m5415e("FlixcloudBridge audio mute API unavailable");
        }
        if (AbstractC5427e.m8892D("DOCUMENT_START_SCRIPT")) {
            try {
                m7903z2 = AbstractC3753a.m6974a(webView, "(function() {\n  if (window.__aniliFlixEarlyGuard) return;\n  window.__aniliFlixEarlyGuard = true;\n\n  function quiet(video) {\n    try {\n      video.muted = true;\n      video.defaultMuted = true;\n      video.autoplay = false;\n      if (!video.paused) video.pause();\n    } catch (e) {}\n  }\n\n  try {\n    var media = HTMLMediaElement.prototype;\n    if (!media.__aniliFlixPlayGuarded) {\n      media.__aniliFlixPlayGuarded = true;\n      media.play = function() {\n        quiet(this);\n        return Promise.resolve();\n      };\n    }\n  } catch (e) {}\n\n  function quietAll() {\n    try {\n      var videos = document.querySelectorAll('video, audio');\n      for (var i = 0; i < videos.length; i++) quiet(videos[i]);\n    } catch (e) {}\n  }\n\n  function watchForMedia() {\n    quietAll();\n    try {\n      var root = document.documentElement;\n      if (root) {\n        new MutationObserver(quietAll).observe(root, { childList: true, subtree: true });\n      }\n    } catch (e) {}\n  }\n\n  if (document.readyState === 'loading') {\n    document.addEventListener('DOMContentLoaded', watchForMedia, { once: true });\n  } else {\n    watchForMedia();\n  }\n  setInterval(quietAll, 100);\n})();", AbstractC12295c.m19518M("*"));
            } catch (Throwable th2) {
                m7903z2 = AbstractC4759u.m7903z(th2);
            }
            if (!(m7903z2 instanceof C0913l)) {
                C3057n0.f11008a.m5415e("FlixcloudBridge document-start playback guard installed");
            }
            Throwable m1988a2 = C0914m.m1988a(m7903z2);
            if (m1988a2 != null) {
                C3057n0.f11008a.m5419t("FlixcloudBridge could not install document-start playback guard", m1988a2);
            }
        } else {
            C3057n0.f11008a.m5415e("FlixcloudBridge document-start guard unavailable; using page-finished fallback");
        }
        webView.addJavascriptInterface(C2397d5.f8682a, "AndroidFlixcloud");
        int i8 = 0;
        webView.setWebChromeClient(new C2411e5(i8));
        webView.setWebViewClient(new C2425f5(i8));
    }

    /* renamed from: b */
    public static String m4705b(String str) {
        Uri parse = Uri.parse(str);
        Uri.Builder buildUpon = parse.buildUpon();
        if (parse.getQueryParameter("autoPlay") == null) {
            buildUpon.appendQueryParameter("autoPlay", "true");
        }
        if (parse.getQueryParameter("skI") == null) {
            buildUpon.appendQueryParameter("skI", "false");
        }
        if (parse.getQueryParameter("skO") == null) {
            buildUpon.appendQueryParameter("skO", "false");
        }
        if (parse.getQueryParameter("kuudere_ts") == null) {
            buildUpon.appendQueryParameter("kuudere_ts", String.valueOf(System.currentTimeMillis()));
        }
        String uri = buildUpon.build().toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        return uri;
    }

    /* renamed from: c */
    public static void m4706c(String str, String str2, String str3, String str4) {
        if (str == null) {
            return;
        }
        InterfaceC7701q interfaceC7701q = (InterfaceC7701q) f8976g.remove(str);
        if (interfaceC7701q != null) {
            ((C7703r) interfaceC7701q).m13344c0(str2 != null ? new C2495k5(str2, str4) : null);
        }
        if (str2 != null) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            String m4707d = m4707d(str2);
            boolean z8 = str4 != null;
            StringBuilder m519t = AbstractC0203L.m519t("FlixcloudBridge resolved source=", str3, " host=", m4707d, " playlistKey=");
            m519t.append(z8);
            c3057n0.m5415e(m519t.toString());
            f8973d.post(new RunnableC1218c(6, str));
        }
    }

    /* renamed from: d */
    public static String m4707d(String str) {
        Object m7903z;
        if (str != null) {
            try {
                m7903z = Uri.parse(str).getHost();
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            String str2 = (String) m7903z;
            if (str2 != null) {
                return str2;
            }
        }
        return "none";
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(3:(11:(2:3|(16:5|6|7|(1:(1:(14:11|12|13|14|(1:16)|(1:18)|35|20|(1:22)|23|24|25|26|27)(2:42|43))(3:44|45|46))(4:73|74|(1:76)|59)|47|48|50|51|52|53|54|55|56|57|(12:60|14|(0)|(0)|35|20|(0)|23|24|25|26|27)|59))|50|51|52|53|54|55|56|57|(0)|59)|47|48)|80|6|7|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0106, code lost:
    
        if (p266e7.AbstractC7049p.m12340O0(r0.m4716b(), ".m3u8", true) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x011a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x011b, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x011c: MOVE (r5 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:285), block:B:79:0x011b */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ed A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:13:0x0041, B:14:0x00e3, B:16:0x00ed, B:18:0x00fc), top: B:12:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fc A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #2 {all -> 0x0046, blocks: (B:13:0x0041, B:14:0x00e3, B:16:0x00ed, B:18:0x00fc), top: B:12:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0117 A[Catch: all -> 0x011a, TryCatch #5 {all -> 0x011a, blocks: (B:20:0x010a, B:22:0x0117, B:23:0x011e, B:37:0x0141, B:39:0x014e, B:40:0x0150, B:41:0x015b), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014e A[Catch: all -> 0x011a, TryCatch #5 {all -> 0x011a, blocks: (B:20:0x010a, B:22:0x0117, B:23:0x011e, B:37:0x0141, B:39:0x014e, B:40:0x0150, B:41:0x015b), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4708e(String str, String str2, long j8, AbstractC3097c abstractC3097c) {
        C2453h5 c2453h5;
        EnumC2975a enumC2975a;
        int i8;
        InterfaceC10723a interfaceC10723a;
        C2347Za m4495a;
        String str3;
        long j9;
        String str4;
        String valueOf;
        String str5;
        String str6;
        Object m13218J;
        InterfaceC10723a interfaceC10723a2;
        String str7;
        InterfaceC7692l0 interfaceC7692l0;
        C2347Za c2347Za;
        C2495k5 c2495k5;
        try {
            try {
                try {
                    try {
                        try {
                            if (abstractC3097c instanceof C2453h5) {
                                c2453h5 = (C2453h5) abstractC3097c;
                                int i9 = c2453h5.f8893x;
                                if ((i9 & Integer.MIN_VALUE) != 0) {
                                    c2453h5.f8893x = i9 - Integer.MIN_VALUE;
                                    Object obj = c2453h5.f8891v;
                                    enumC2975a = EnumC2975a.f10724m;
                                    i8 = c2453h5.f8893x;
                                    if (i8 != 0) {
                                        AbstractC4759u.m7881Y(obj);
                                        m4495a = f8971b.m4495a();
                                        C10725c c10725c = f8975f;
                                        c2453h5.f8885p = str;
                                        c2453h5.f8886q = str2;
                                        c2453h5.f8887r = m4495a;
                                        c2453h5.f8888s = c10725c;
                                        c2453h5.f8890u = j8;
                                        c2453h5.f8893x = 1;
                                        if (c10725c.m17199d(c2453h5) != enumC2975a) {
                                            str3 = str2;
                                            j9 = j8;
                                            str4 = str;
                                            interfaceC10723a = c10725c;
                                        }
                                        return enumC2975a;
                                    }
                                    if (i8 != 1) {
                                        if (i8 != 2) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        str7 = c2453h5.f8889t;
                                        interfaceC7692l0 = (InterfaceC7701q) c2453h5.f8888s;
                                        str6 = (String) c2453h5.f8887r;
                                        interfaceC10723a2 = (InterfaceC10723a) c2453h5.f8886q;
                                        c2347Za = (C2347Za) c2453h5.f8885p;
                                        try {
                                            AbstractC4759u.m7881Y(obj);
                                            c2495k5 = (C2495k5) obj;
                                            if (!((C7716x0) interfaceC7692l0).m13342a0()) {
                                                C3057n0.f11008a.m5415e("FlixcloudBridge timeout host=".concat(m4707d(str7)));
                                            }
                                            if (c2495k5 != null) {
                                            }
                                            c2495k5 = null;
                                            f8976g.remove(str6);
                                            if (AbstractC5444k.m9023c(f8978i, str6)) {
                                                f8978i = null;
                                            }
                                            f8973d.post(new RunnableC2383c5(0));
                                            try {
                                                ((C10725c) interfaceC10723a2).m17201f(null);
                                                c2347Za.close();
                                                return c2495k5;
                                            } catch (Throwable th) {
                                                th = th;
                                                C2347Za c2347Za2 = c2347Za;
                                                c2347Za2.close();
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            f8976g.remove(str6);
                                            if (AbstractC5444k.m9023c(f8978i, str6)) {
                                            }
                                            f8973d.post(new RunnableC2383c5(0));
                                            throw th;
                                        }
                                    }
                                    j9 = c2453h5.f8890u;
                                    interfaceC10723a = (InterfaceC10723a) c2453h5.f8888s;
                                    m4495a = (C2347Za) c2453h5.f8887r;
                                    String str8 = (String) c2453h5.f8886q;
                                    str4 = (String) c2453h5.f8885p;
                                    AbstractC4759u.m7881Y(obj);
                                    str3 = str8;
                                    valueOf = String.valueOf(f8974e.incrementAndGet());
                                    C7703r m13220a = AbstractC7635F.m13220a();
                                    f8976g.put(valueOf, m13220a);
                                    f8978i = valueOf;
                                    String m4705b = m4705b(str4);
                                    str5 = valueOf;
                                    f8973d.post(new RunnableC2439g5(SystemClock.elapsedRealtime() + j9, valueOf, m4705b, str3));
                                    C2467i5 c2467i5 = new C2467i5(m13220a, null);
                                    c2453h5.f8885p = m4495a;
                                    c2453h5.f8886q = interfaceC10723a;
                                    c2453h5.f8887r = str5;
                                    c2453h5.f8888s = m13220a;
                                    c2453h5.f8889t = m4705b;
                                    c2453h5.f8893x = 2;
                                    m13218J = AbstractC7635F.m13218J(j9, c2467i5, c2453h5);
                                    if (m13218J != enumC2975a) {
                                        interfaceC10723a2 = interfaceC10723a;
                                        str7 = m4705b;
                                        str6 = str5;
                                        interfaceC7692l0 = m13220a;
                                        obj = m13218J;
                                        c2347Za = m4495a;
                                        c2495k5 = (C2495k5) obj;
                                        if (!((C7716x0) interfaceC7692l0).m13342a0()) {
                                        }
                                        if (c2495k5 != null) {
                                        }
                                        c2495k5 = null;
                                        f8976g.remove(str6);
                                        if (AbstractC5444k.m9023c(f8978i, str6)) {
                                        }
                                        f8973d.post(new RunnableC2383c5(0));
                                        ((C10725c) interfaceC10723a2).m17201f(null);
                                        c2347Za.close();
                                        return c2495k5;
                                    }
                                    return enumC2975a;
                                }
                            }
                            f8973d.post(new RunnableC2439g5(SystemClock.elapsedRealtime() + j9, valueOf, m4705b, str3));
                            C2467i5 c2467i52 = new C2467i5(m13220a, null);
                            c2453h5.f8885p = m4495a;
                            c2453h5.f8886q = interfaceC10723a;
                            c2453h5.f8887r = str5;
                            c2453h5.f8888s = m13220a;
                            c2453h5.f8889t = m4705b;
                            c2453h5.f8893x = 2;
                            m13218J = AbstractC7635F.m13218J(j9, c2467i52, c2453h5);
                            if (m13218J != enumC2975a) {
                            }
                            return enumC2975a;
                        } catch (Throwable th3) {
                            th = th3;
                            str6 = str5;
                            f8976g.remove(str6);
                            if (AbstractC5444k.m9023c(f8978i, str6)) {
                                f8978i = null;
                            }
                            f8973d.post(new RunnableC2383c5(0));
                            throw th;
                        }
                        str5 = valueOf;
                    } catch (Throwable th4) {
                        th = th4;
                        str5 = valueOf;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    str5 = valueOf;
                }
                valueOf = String.valueOf(f8974e.incrementAndGet());
                C7703r m13220a2 = AbstractC7635F.m13220a();
                f8976g.put(valueOf, m13220a2);
                f8978i = valueOf;
                String m4705b2 = m4705b(str4);
            } catch (Throwable th6) {
                th = th6;
                ((C10725c) interfaceC10723a).m17201f(null);
                throw th;
            }
            if (i8 != 0) {
            }
        } catch (Throwable th7) {
            th = th7;
        }
        c2453h5 = new C2453h5(this, abstractC3097c);
        Object obj2 = c2453h5.f8891v;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c2453h5.f8893x;
    }
}

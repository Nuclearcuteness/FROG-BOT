package p091K4;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;
import p013B4.C0340b;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p102L6.EnumC2975a;
import p109M4.AbstractC3079y0;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p322k7.C9497U;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p395t2.AbstractC10980c;
import p423w7.C11862s;

/* renamed from: K4.L5 */
/* loaded from: classes.dex */
public final class C2153L5 {

    /* renamed from: a */
    public static final C2153L5 f7809a = new C2153L5();

    /* renamed from: b */
    public static final C2361ab f7810b;

    /* renamed from: c */
    public static final C9497U f7811c;

    /* renamed from: d */
    public static final Handler f7812d;

    /* renamed from: e */
    public static final C10725c f7813e;

    /* renamed from: f */
    public static final C10725c f7814f;

    /* renamed from: g */
    public static final C11862s f7815g;

    /* renamed from: h */
    public static volatile WebView f7816h;

    /* renamed from: i */
    public static volatile C2705z5 f7817i;

    /* renamed from: j */
    public static volatile boolean f7818j;

    /* renamed from: k */
    public static volatile boolean f7819k;

    /* renamed from: l */
    public static final String f7820l;

    /* renamed from: m */
    public static final String f7821m;

    /* renamed from: n */
    public static final String f7822n;

    /* renamed from: o */
    public static final String f7823o;

    /* renamed from: p */
    public static final String f7824p;

    static {
        C2361ab c2361ab = new C2361ab("hanime");
        f7810b = c2361ab;
        f7811c = c2361ab.f8498e;
        f7812d = new Handler(Looper.getMainLooper());
        f7813e = new C10725c();
        f7814f = new C10725c();
        f7815g = AbstractC10102f.m16041H(new C0340b(8));
        f7820l = "(function() {\n  if (window.__aniliHanimeHook) return;\n  window.__aniliHanimeHook = true;\n  window.__aniliHanimeSources = null;\n  var original = JSON.parse;\n  JSON.parse = function(text, reviver) {\n    var value = original.call(JSON, text, reviver);\n    try {\n      if (!window.__aniliHanimeSources && value && typeof value === 'object' &&\n          Object.prototype.toString.call(value.sources) === '[object Array]') {\n        window.__aniliHanimeSources = JSON.stringify(value.sources);\n      }\n    } catch (e) {}\n    return value;\n  };\n})();";
        f7821m = "window.__aniliHanimeSources || null;";
        f7822n = "(function() {\n  try {\n    return [\n      'ready=' + document.readyState,\n      'hook=' + (window.__aniliHanimeHook ? 1 : 0),\n      'videos=' + document.querySelectorAll('video').length,\n      'url=' + location.pathname,\n      'len=' + document.body.innerHTML.length\n    ].join(' ');\n  } catch (e) { return 'state-unreadable'; }\n})();";
        f7823o = "(function() {\n  try {\n    var s = window.ssignature, t = window.stime;\n    return (s && t) ? (String(s) + '|' + String(t)) : '';\n  } catch (e) { return ''; }\n})();";
        f7824p = "(function() {\n  if (window.__aniliHanimeQuiet) return;\n  window.__aniliHanimeQuiet = true;\n  function quiet() {\n    try {\n      var videos = document.querySelectorAll('video');\n      for (var i = 0; i < videos.length; i++) {\n        var video = videos[i];\n        video.muted = true;\n        video.autoplay = false;\n        if (!video.paused) video.pause();\n      }\n    } catch (e) {}\n  }\n  quiet();\n  setInterval(quiet, 100);\n})();";
    }

    /* renamed from: a */
    public static void m4295a(WebView webView) {
        C3057n0.f11008a.m5415e("HanimeBridge.attach");
        f7816h = webView;
        AbstractC3079y0.m5456c("hanime", true);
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
        webView.setWebChromeClient(new C2411e5(1));
        webView.setWebViewClient(new C2425f5(1));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:(1:28)|29|30|31|32|33|(1:35)|36|(1:38)|39|(4:42|(3:44|45|46)(1:48)|47|40)|49|50|(1:52)) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b0, code lost:
    
        if (r0 != r3) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0168, code lost:
    
        if (r0 == r3) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0188, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(300, r1) != r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00dc, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0188 -> B:13:0x0042). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4296b(WebView webView, long j8, AbstractC3097c abstractC3097c) {
        C2041D5 c2041d5;
        int i8;
        long elapsedRealtime;
        WebView webView2;
        int i9;
        WebView webView3;
        if (abstractC3097c instanceof C2041D5) {
            c2041d5 = (C2041D5) abstractC3097c;
            int i10 = c2041d5.f7406u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2041d5.f7406u = i10 - Integer.MIN_VALUE;
                Object obj = c2041d5.f7404s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2041d5.f7406u;
                C1157z c1157z = C1157z.f3959m;
                int i11 = 3;
                int i12 = 2;
                long j9 = 2000;
                int i13 = 1;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    elapsedRealtime = SystemClock.elapsedRealtime() + j8;
                    webView2 = webView;
                    i9 = 0;
                    if (SystemClock.elapsedRealtime() < elapsedRealtime) {
                    }
                    return c1157z;
                }
                if (i8 == 1) {
                    i9 = c2041d5.f7403r;
                    elapsedRealtime = c2041d5.f7402q;
                    webView3 = c2041d5.f7401p;
                    AbstractC4759u.m7881Y(obj);
                    C2069F5 c2069f5 = new C2069F5(webView3, null);
                    c2041d5.f7401p = webView3;
                    c2041d5.f7402q = elapsedRealtime;
                    c2041d5.f7403r = i9;
                    c2041d5.f7406u = i12;
                    obj = AbstractC7635F.m13218J(j9, c2069f5, c2041d5);
                } else if (i8 == 2) {
                    i9 = c2041d5.f7403r;
                    elapsedRealtime = c2041d5.f7402q;
                    webView3 = c2041d5.f7401p;
                    AbstractC4759u.m7881Y(obj);
                    String str = (String) obj;
                    if (str != null && !AbstractC7049p.m12354c1(str)) {
                        try {
                        } catch (Throwable th) {
                            th = th;
                        }
                        Object m7903z = (List) f7815g.m19038b(str, AbstractC10108l.m16108K(C2027C5.Companion.serializer()));
                        Throwable m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                            C3057n0.f11008a.m5419t("HanimeBridge sources did not decode", m1988a);
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = c1157z;
                        }
                        List list = (List) m7903z;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (((C2027C5) obj2).m4203e()) {
                                arrayList.add(obj2);
                            }
                        }
                        List m2324j1 = AbstractC1147p.m2324j1(arrayList, new C2133K(17));
                        C3057n0.f11008a.m5415e("HanimeBridge sources rungs=" + list.size() + " playable=" + m2324j1.size());
                        if (!m2324j1.isEmpty()) {
                            return m2324j1;
                        }
                    }
                    if (i9 % 20 != 5) {
                        C2083G5 c2083g5 = new C2083G5(webView3, null);
                        c2041d5.f7401p = webView3;
                        c2041d5.f7402q = elapsedRealtime;
                        c2041d5.f7403r = i9;
                        c2041d5.f7406u = i11;
                        j9 = 2000;
                        obj = AbstractC7635F.m13218J(2000L, c2083g5, c2041d5);
                    } else {
                        j9 = 2000;
                        i9++;
                        c2041d5.f7401p = webView3;
                        c2041d5.f7402q = elapsedRealtime;
                        c2041d5.f7403r = i9;
                        c2041d5.f7406u = 4;
                    }
                } else {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i9 = c2041d5.f7403r;
                        elapsedRealtime = c2041d5.f7402q;
                        webView3 = c2041d5.f7401p;
                        AbstractC4759u.m7881Y(obj);
                        webView2 = webView3;
                        i11 = 3;
                        i12 = 2;
                        i13 = 1;
                        if (SystemClock.elapsedRealtime() < elapsedRealtime || f7818j) {
                            return c1157z;
                        }
                        C2055E5 c2055e5 = new C2055E5(webView2, null);
                        c2041d5.f7401p = webView2;
                        c2041d5.f7402q = elapsedRealtime;
                        c2041d5.f7403r = i9;
                        c2041d5.f7406u = i13;
                        if (AbstractC7635F.m13218J(j9, c2055e5, c2041d5) != enumC2975a) {
                            webView3 = webView2;
                            C2069F5 c2069f52 = new C2069F5(webView3, null);
                            c2041d5.f7401p = webView3;
                            c2041d5.f7402q = elapsedRealtime;
                            c2041d5.f7403r = i9;
                            c2041d5.f7406u = i12;
                            obj = AbstractC7635F.m13218J(j9, c2069f52, c2041d5);
                        }
                        return enumC2975a;
                    }
                    i9 = c2041d5.f7403r;
                    elapsedRealtime = c2041d5.f7402q;
                    webView3 = c2041d5.f7401p;
                    AbstractC4759u.m7881Y(obj);
                    AbstractC10980c.m17938t("HanimeBridge waiting ", (String) obj, C3057n0.f11008a);
                    i9++;
                    c2041d5.f7401p = webView3;
                    c2041d5.f7402q = elapsedRealtime;
                    c2041d5.f7403r = i9;
                    c2041d5.f7406u = 4;
                }
            }
        }
        c2041d5 = new C2041D5(this, abstractC3097c);
        Object obj3 = c2041d5.f7404s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2041d5.f7406u;
        C1157z c1157z2 = C1157z.f3959m;
        int i112 = 3;
        int i122 = 2;
        long j92 = 2000;
        int i132 = 1;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4297c(long j8, AbstractC3097c abstractC3097c) {
        C2097H5 c2097h5;
        int i8;
        long elapsedRealtime;
        if (abstractC3097c instanceof C2097H5) {
            c2097h5 = (C2097H5) abstractC3097c;
            int i9 = c2097h5.f7611s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2097h5.f7611s = i9 - Integer.MIN_VALUE;
                Object obj = c2097h5.f7609q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2097h5.f7611s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    elapsedRealtime = SystemClock.elapsedRealtime() + j8;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    elapsedRealtime = c2097h5.f7608p;
                    AbstractC4759u.m7881Y(obj);
                }
                while (SystemClock.elapsedRealtime() < elapsedRealtime) {
                    WebView webView = f7816h;
                    if (webView != null) {
                        return webView;
                    }
                    c2097h5.f7608p = elapsedRealtime;
                    c2097h5.f7611s = 1;
                    if (AbstractC7635F.m13231l(100L, c2097h5) == enumC2975a) {
                        return enumC2975a;
                    }
                }
                C3057n0.f11008a.m5415e("HanimeBridge no WebView attached; is adult content enabled?");
                return null;
            }
        }
        c2097h5 = new C2097H5(this, abstractC3097c);
        Object obj2 = c2097h5.f7609q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2097h5.f7611s;
        if (i8 != 0) {
        }
        while (SystemClock.elapsedRealtime() < elapsedRealtime) {
        }
        C3057n0.f11008a.m5415e("HanimeBridge no WebView attached; is adult content enabled?");
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(5:(2:3|(12:5|6|7|(1:(1:(1:(1:(5:13|14|15|16|(2:18|(2:20|21)(3:23|24|(4:26|27|28|29)(1:30)))(4:32|33|34|35))(2:36|37))(4:38|39|24|(0)(0)))(7:40|41|42|(3:44|16|(0)(0))|33|34|35))(1:45))(3:70|(1:72)|21)|46|47|(4:49|50|(1:52)|(2:54|55))|56|58|59|(6:61|42|(0)|33|34|35)|21))|58|59|(0)|21)|7|(0)(0)|46|47|(0)|56) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x014a, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(400, r1) == r3) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0044, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00ce: MOVE (r4 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:207), block:B:75:0x00ce */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00eb A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:14:0x003d, B:16:0x00e3, B:18:0x00eb, B:24:0x0106, B:26:0x010a, B:30:0x013a, B:32:0x014d, B:39:0x0057, B:41:0x0062, B:42:0x00c0, B:44:0x00d1), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010a A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0044, blocks: (B:14:0x003d, B:16:0x00e3, B:18:0x00eb, B:24:0x0106, B:26:0x010a, B:30:0x013a, B:32:0x014d, B:39:0x0057, B:41:0x0062, B:42:0x00c0, B:44:0x00d1), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013a A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #1 {all -> 0x0044, blocks: (B:14:0x003d, B:16:0x00e3, B:18:0x00eb, B:24:0x0106, B:26:0x010a, B:30:0x013a, B:32:0x014d, B:39:0x0057, B:41:0x0062, B:42:0x00c0, B:44:0x00d1), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014d A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0044, blocks: (B:14:0x003d, B:16:0x00e3, B:18:0x00eb, B:24:0x0106, B:26:0x010a, B:30:0x013a, B:32:0x014d, B:39:0x0057, B:41:0x0062, B:42:0x00c0, B:44:0x00d1), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d1 A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #1 {all -> 0x0044, blocks: (B:14:0x003d, B:16:0x00e3, B:18:0x00eb, B:24:0x0106, B:26:0x010a, B:30:0x013a, B:32:0x014d, B:39:0x0057, B:41:0x0062, B:42:0x00c0, B:44:0x00d1), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088 A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:47:0x0084, B:49:0x0088, B:56:0x00a5), top: B:46:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [K4.Za] */
    /* JADX WARN: Type inference failed for: r9v2, types: [K4.Za] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x014a -> B:15:0x0040). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4298d(long j8, AbstractC3097c abstractC3097c) {
        C2111I5 c2111i5;
        Object obj;
        EnumC2975a enumC2975a;
        int i8;
        ?? r9;
        InterfaceC10723a interfaceC10723a;
        InterfaceC10723a interfaceC10723a2;
        long j9;
        C2705z5 c2705z5;
        InterfaceC10723a interfaceC10723a3;
        long j10;
        C2347Za c2347Za;
        WebView webView;
        long elapsedRealtime;
        C2347Za c2347Za2;
        C2347Za c2347Za3;
        WebView webView2;
        long j11;
        C2705z5 c2705z52;
        C2347Za c2347Za4;
        try {
            try {
                try {
                    if (abstractC3097c instanceof C2111I5) {
                        c2111i5 = (C2111I5) abstractC3097c;
                        int i9 = c2111i5.f7660v;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            c2111i5.f7660v = i9 - Integer.MIN_VALUE;
                            obj = c2111i5.f7658t;
                            enumC2975a = EnumC2975a.f10724m;
                            i8 = c2111i5.f7660v;
                            C2153L5 c2153l5 = f7809a;
                            r9 = 1;
                            if (i8 != 0) {
                                AbstractC4759u.m7881Y(obj);
                                C10725c c10725c = f7814f;
                                c2111i5.f7655q = c10725c;
                                j9 = j8;
                                c2111i5.f7654p = j9;
                                c2111i5.f7660v = 1;
                                if (c10725c.m17199d(c2111i5) != enumC2975a) {
                                    interfaceC10723a2 = c10725c;
                                }
                                return enumC2975a;
                            }
                            if (i8 == 1) {
                                j9 = c2111i5.f7654p;
                                interfaceC10723a2 = c2111i5.f7655q;
                                AbstractC4759u.m7881Y(obj);
                            } else {
                                if (i8 == 2) {
                                    j10 = c2111i5.f7654p;
                                    C2347Za c2347Za5 = c2111i5.f7656r;
                                    interfaceC10723a3 = c2111i5.f7655q;
                                    AbstractC4759u.m7881Y(obj);
                                    c2347Za = c2347Za5;
                                    webView = (WebView) obj;
                                    c2347Za2 = c2347Za;
                                    if (webView != null) {
                                        f7812d.post(new RunnableC2677x5(webView, "https://hanime.tv", 0));
                                        elapsedRealtime = SystemClock.elapsedRealtime() + j10;
                                        c2347Za4 = c2347Za;
                                        if (SystemClock.elapsedRealtime() < elapsedRealtime) {
                                        }
                                    }
                                    c2347Za2.close();
                                    ((C10725c) interfaceC10723a3).m17201f(null);
                                    return null;
                                }
                                if (i8 == 3) {
                                    j11 = c2111i5.f7654p;
                                    webView2 = c2111i5.f7657s;
                                    C2347Za c2347Za6 = c2111i5.f7656r;
                                    interfaceC10723a3 = c2111i5.f7655q;
                                    AbstractC4759u.m7881Y(obj);
                                    c2347Za3 = c2347Za6;
                                    c2705z52 = (C2705z5) obj;
                                    if (c2705z52 == null) {
                                    }
                                } else {
                                    if (i8 != 4) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    j11 = c2111i5.f7654p;
                                    webView2 = c2111i5.f7657s;
                                    C2347Za c2347Za7 = c2111i5.f7656r;
                                    interfaceC10723a3 = c2111i5.f7655q;
                                    AbstractC4759u.m7881Y(obj);
                                    C2347Za c2347Za8 = c2347Za7;
                                    elapsedRealtime = j11;
                                    webView = webView2;
                                    c2347Za4 = c2347Za8;
                                    if (SystemClock.elapsedRealtime() < elapsedRealtime) {
                                        C3057n0.f11008a.m5415e("HanimeBridge credentials timeout");
                                        c2347Za2 = c2347Za4;
                                        c2347Za2.close();
                                        ((C10725c) interfaceC10723a3).m17201f(null);
                                        return null;
                                    }
                                    C2125J5 c2125j5 = new C2125J5(webView, null);
                                    c2111i5.f7655q = interfaceC10723a3;
                                    c2111i5.f7656r = c2347Za4;
                                    c2111i5.f7657s = webView;
                                    c2111i5.f7654p = elapsedRealtime;
                                    c2111i5.f7660v = 3;
                                    Object m13218J = AbstractC7635F.m13218J(2000L, c2125j5, c2111i5);
                                    if (m13218J == enumC2975a) {
                                        return enumC2975a;
                                    }
                                    webView2 = webView;
                                    obj = m13218J;
                                    j11 = elapsedRealtime;
                                    c2347Za3 = c2347Za4;
                                    c2705z52 = (C2705z5) obj;
                                    if (c2705z52 == null) {
                                        C3057n0.f11008a.m5415e("HanimeBridge credentials read time=" + c2705z52.m4904c());
                                        f7817i = c2705z52;
                                        f7812d.post(new RunnableC2649v5(webView2, 0));
                                        c2347Za3.close();
                                        ((C10725c) interfaceC10723a3).m17201f(null);
                                        return c2705z52;
                                    }
                                    c2111i5.f7655q = interfaceC10723a3;
                                    c2111i5.f7656r = c2347Za3;
                                    c2111i5.f7657s = webView2;
                                    c2111i5.f7654p = j11;
                                    c2111i5.f7660v = 4;
                                    c2347Za8 = c2347Za3;
                                }
                            }
                            c2705z5 = f7817i;
                            if (c2705z5 != null) {
                                if (SystemClock.elapsedRealtime() - c2705z5.m4902a() >= 300000) {
                                    c2705z5 = null;
                                }
                                if (c2705z5 != null) {
                                    ((C10725c) interfaceC10723a2).m17201f(null);
                                    return c2705z5;
                                }
                            }
                            r9 = f7810b.m4495a();
                            c2111i5.f7655q = interfaceC10723a2;
                            c2111i5.f7656r = r9;
                            c2111i5.f7654p = j9;
                            c2111i5.f7660v = 2;
                            obj = c2153l5.m4297c(j9, c2111i5);
                            if (obj != enumC2975a) {
                                long j12 = j9;
                                interfaceC10723a3 = interfaceC10723a2;
                                j10 = j12;
                                c2347Za = r9;
                                webView = (WebView) obj;
                                c2347Za2 = c2347Za;
                                if (webView != null) {
                                }
                                c2347Za2.close();
                                ((C10725c) interfaceC10723a3).m17201f(null);
                                return null;
                            }
                            return enumC2975a;
                        }
                    }
                    c2111i5.f7655q = interfaceC10723a2;
                    c2111i5.f7656r = r9;
                    c2111i5.f7654p = j9;
                    c2111i5.f7660v = 2;
                    obj = c2153l5.m4297c(j9, c2111i5);
                    if (obj != enumC2975a) {
                    }
                    return enumC2975a;
                } catch (Throwable th) {
                    th = th;
                    r9.close();
                    throw th;
                }
                c2705z5 = f7817i;
                if (c2705z5 != null) {
                }
                r9 = f7810b.m4495a();
            } catch (Throwable th2) {
                th = th2;
                ((C10725c) interfaceC10723a2).m17201f(null);
                throw th;
            }
            if (i8 != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
            interfaceC10723a2 = interfaceC10723a;
        }
        c2111i5 = new C2111I5(this, abstractC3097c);
        obj = c2111i5.f7658t;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c2111i5.f7660v;
        C2153L5 c2153l52 = f7809a;
        r9 = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0102 A[Catch: all -> 0x0114, TRY_LEAVE, TryCatch #3 {all -> 0x0114, blocks: (B:17:0x00fa, B:19:0x0102), top: B:16:0x00fa }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:38:0x005d, B:39:0x00ad, B:41:0x00b2, B:42:0x00b7), top: B:37:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7 A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:38:0x005d, B:39:0x00ad, B:41:0x00b2, B:42:0x00b7), top: B:37:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [K4.Za] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v1, types: [K4.Za] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [K4.Za] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v16, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [q7.a] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4299e(String str, long j8, AbstractC3097c abstractC3097c) {
        C2139K5 c2139k5;
        Object obj;
        EnumC2975a enumC2975a;
        int i8;
        ?? r72;
        Object obj2;
        ?? r11;
        boolean z8;
        C2347Za m4495a;
        long j9;
        String str2;
        ?? r10;
        String str3;
        InterfaceC10723a interfaceC10723a;
        WebView webView;
        WebView webView2;
        InterfaceC10723a interfaceC10723a2;
        C2347Za c2347Za;
        String str4;
        List list;
        InterfaceC10723a interfaceC10723a3;
        try {
            try {
                try {
                    if (abstractC3097c instanceof C2139K5) {
                        c2139k5 = (C2139K5) abstractC3097c;
                        int i9 = c2139k5.f7752w;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            c2139k5.f7752w = i9 - Integer.MIN_VALUE;
                            obj = c2139k5.f7750u;
                            enumC2975a = EnumC2975a.f10724m;
                            i8 = c2139k5.f7752w;
                            C2153L5 c2153l5 = f7809a;
                            if (i8 != 0) {
                                z8 = false;
                                AbstractC4759u.m7881Y(obj);
                                m4495a = f7810b.m4495a();
                                C10725c c10725c = f7813e;
                                c2139k5.f7745p = str;
                                c2139k5.f7746q = m4495a;
                                c2139k5.f7747r = c10725c;
                                c2139k5.f7749t = j8;
                                c2139k5.f7752w = 1;
                                if (c10725c.m17199d(c2139k5) != enumC2975a) {
                                    j9 = j8;
                                    str2 = str;
                                    r72 = c10725c;
                                }
                                return enumC2975a;
                            }
                            if (i8 != 1) {
                                if (i8 != 2) {
                                    if (i8 != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    webView2 = c2139k5.f7748s;
                                    interfaceC10723a2 = c2139k5.f7747r;
                                    c2347Za = c2139k5.f7746q;
                                    str4 = c2139k5.f7745p;
                                    try {
                                        AbstractC4759u.m7881Y(obj);
                                        z8 = false;
                                        try {
                                            list = (List) obj;
                                            if (list.isEmpty()) {
                                                C3057n0.f11008a.m5415e("HanimeBridge resolve found nothing slug=" + str4);
                                            }
                                            f7819k = z8;
                                            f7812d.post(new RunnableC2649v5(webView2, 1));
                                            interfaceC10723a3 = interfaceC10723a2;
                                            r11 = c2347Za;
                                            ((C10725c) interfaceC10723a3).m17201f(null);
                                            r11.close();
                                            return list;
                                        } catch (Throwable th) {
                                            th = th;
                                            f7819k = z8;
                                            f7812d.post(new RunnableC2649v5(webView2, 1));
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z8 = false;
                                        f7819k = z8;
                                        f7812d.post(new RunnableC2649v5(webView2, 1));
                                        throw th;
                                    }
                                }
                                j9 = c2139k5.f7749t;
                                r72 = c2139k5.f7747r;
                                obj2 = c2139k5.f7746q;
                                z8 = false;
                                str3 = c2139k5.f7745p;
                                try {
                                    AbstractC4759u.m7881Y(obj);
                                    interfaceC10723a = r72;
                                    r10 = obj2;
                                    webView = (WebView) obj;
                                    if (webView != null) {
                                        list = C1157z.f3959m;
                                        r11 = r10;
                                        interfaceC10723a3 = interfaceC10723a;
                                        ((C10725c) interfaceC10723a3).m17201f(null);
                                        r11.close();
                                        return list;
                                    }
                                    String str5 = "https://hanime.tv/videos/hentai/" + str3;
                                    C3057n0.f11008a.m5415e("HanimeBridge resolve slug=" + str3);
                                    f7818j = z8;
                                    f7819k = true;
                                    try {
                                        f7812d.post(new RunnableC2677x5(webView, str5, 0));
                                        c2139k5.f7745p = str3;
                                        c2139k5.f7746q = r10;
                                        c2139k5.f7747r = interfaceC10723a;
                                        c2139k5.f7748s = webView;
                                        c2139k5.f7752w = 3;
                                        obj = c2153l5.m4296b(webView, j9, c2139k5);
                                        if (obj != enumC2975a) {
                                            interfaceC10723a2 = interfaceC10723a;
                                            c2347Za = r10;
                                            str4 = str3;
                                            webView2 = webView;
                                            list = (List) obj;
                                            if (list.isEmpty()) {
                                            }
                                            f7819k = z8;
                                            f7812d.post(new RunnableC2649v5(webView2, 1));
                                            interfaceC10723a3 = interfaceC10723a2;
                                            r11 = c2347Za;
                                            ((C10725c) interfaceC10723a3).m17201f(null);
                                            r11.close();
                                            return list;
                                        }
                                        return enumC2975a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        webView2 = webView;
                                        f7819k = z8;
                                        f7812d.post(new RunnableC2649v5(webView2, 1));
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    try {
                                        ((C10725c) r72).m17201f(null);
                                        throw th;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        r11 = obj2;
                                        r11.close();
                                        throw th;
                                    }
                                }
                            }
                            z8 = false;
                            j9 = c2139k5.f7749t;
                            InterfaceC10723a interfaceC10723a4 = c2139k5.f7747r;
                            m4495a = c2139k5.f7746q;
                            str2 = c2139k5.f7745p;
                            AbstractC4759u.m7881Y(obj);
                            r72 = interfaceC10723a4;
                            c2139k5.f7745p = str2;
                            c2139k5.f7746q = m4495a;
                            c2139k5.f7747r = r72;
                            c2139k5.f7749t = j9;
                            c2139k5.f7752w = 2;
                            obj = c2153l5.m4297c(j9, c2139k5);
                            if (obj != enumC2975a) {
                                r10 = m4495a;
                                str3 = str2;
                                interfaceC10723a = r72;
                                webView = (WebView) obj;
                                if (webView != null) {
                                }
                            }
                            return enumC2975a;
                        }
                    }
                    c2139k5.f7745p = str2;
                    c2139k5.f7746q = m4495a;
                    c2139k5.f7747r = r72;
                    c2139k5.f7749t = j9;
                    c2139k5.f7752w = 2;
                    obj = c2153l5.m4297c(j9, c2139k5);
                    if (obj != enumC2975a) {
                    }
                    return enumC2975a;
                } catch (Throwable th6) {
                    th = th6;
                    obj2 = m4495a;
                    ((C10725c) r72).m17201f(null);
                    throw th;
                }
                if (i8 != 0) {
                }
            } catch (Throwable th7) {
                th = th7;
                r11.close();
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            r72 = "https://hanime.tv/videos/hentai/";
            obj2 = enumC2975a;
        }
        c2139k5 = new C2139K5(this, abstractC3097c);
        obj = c2139k5.f7750u;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c2139k5.f7752w;
        C2153L5 c2153l52 = f7809a;
    }
}

package p300i5;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.util.Collection;
import java.util.Locale;
import java.util.Set;
import p005A4.AbstractC0165m;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p109M4.C3057n0;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p186V6.InterfaceC5045f;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7050q;
import p266e7.AbstractC7056w;
import p304j$.util.concurrent.ConcurrentHashMap;
import p349o.AbstractC10303E;

/* renamed from: i5.R1 */
/* loaded from: classes3.dex */
public final class C7961R1 extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ String f33256a;

    /* renamed from: b */
    public final /* synthetic */ ConcurrentHashMap f33257b;

    /* renamed from: c */
    public final /* synthetic */ C7944P1 f33258c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC5122Z f33259d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC5122Z f33260e;

    /* renamed from: f */
    public final /* synthetic */ InterfaceC5122Z f33261f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC5122Z f33262g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC5122Z f33263h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC5122Z f33264i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC5122Z f33265j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC5122Z f33266k;

    public C7961R1(String str, ConcurrentHashMap concurrentHashMap, C7944P1 c7944p1, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8) {
        this.f33256a = str;
        this.f33257b = concurrentHashMap;
        this.f33258c = c7944p1;
        this.f33259d = interfaceC5122Z;
        this.f33260e = interfaceC5122Z2;
        this.f33261f = interfaceC5122Z3;
        this.f33262g = interfaceC5122Z4;
        this.f33263h = interfaceC5122Z5;
        this.f33264i = interfaceC5122Z6;
        this.f33265j = interfaceC5122Z7;
        this.f33266k = interfaceC5122Z8;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        String str2;
        this.f33258c.f33168a = true;
        this.f33260e.setValue(str);
        C3057n0 c3057n0 = C3057n0.f11008a;
        String m13643w = AbstractC7979T1.m13643w(str);
        if (webView == null || (str2 = webView.getTitle()) == null) {
            str2 = "none";
        }
        AbstractC0165m.m381D("EmbedWebView page finished host=", m13643w, " title=", str2, c3057n0);
        if (webView != null) {
            webView.evaluateJavascript(AbstractC7979T1.f33365c, null);
        }
        if (webView != null) {
            webView.evaluateJavascript("(function() {\n  if (window.__aniliProgressHooked) return;\n  window.__aniliProgressHooked = true;\n  function findVideo() {\n    var v = document.querySelector('video');\n    if (v) return v;\n    var frames = document.querySelectorAll('iframe');\n    for (var i = 0; i < frames.length; i++) {\n      try {\n        var d = frames[i].contentDocument;\n        if (d) {\n          var fv = d.querySelector('video');\n          if (fv) return fv;\n        }\n      } catch (e) { /* cross-origin */ }\n    }\n    return null;\n  }\n  setInterval(function() {\n    try {\n      var v = findVideo();\n      if (v && !window.__aniliVideoReported) {\n        window.__aniliVideoReported = true;\n        AniliProgress.onVideoAvailable();\n      }\n      if (v && isFinite(v.duration) && v.duration > 0 && v.currentTime >= 0) {\n        AniliProgress.onTick(v.currentTime, v.duration, !v.paused, v.muted, v.volume);\n      }\n    } catch (e) { /* bridge detached */ }\n  }, 1000);\n})();", null);
        }
        if (((Number) this.f33261f.getValue()).longValue() <= 0 || webView == null) {
            return;
        }
        InterfaceC5122Z interfaceC5122Z = this.f33261f;
        AbstractC7979T1.m13614C(webView, "resumeAt", Double.valueOf(((Number) interfaceC5122Z.getValue()).longValue() / 1000.0d), AbstractC7050q.m12378t0("\n    (function() {\n      var attempts = 0;\n      var timer = setInterval(function() {\n        attempts++;\n        try {\n          var video = document.querySelector('video');\n          if (video && video.readyState >= 1) {\n            var target = " + (((Number) interfaceC5122Z.getValue()).longValue() / 1000.0d) + ";\n            video.currentTime = isFinite(video.duration) && video.duration > 0\n              ? Math.min(target, video.duration)\n              : target;\n            video.play();\n            clearInterval(timer);\n          } else if (attempts >= 30) {\n            clearInterval(timer);\n          }\n        } catch (e) {\n          if (attempts >= 30) clearInterval(timer);\n        }\n      }, 250);\n    })();\n"));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f33259d.setValue(null);
        this.f33260e.setValue(null);
        C3057n0.f11008a.m5415e("EmbedWebView page started host=".concat(AbstractC7979T1.m13643w(str)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
    
        r1 = r11.getDescription();
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String str;
        Integer num;
        String str2;
        int errorCode;
        CharSequence description;
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        if (webResourceError == null || description == null || (str = description.toString()) == null) {
            str = "The server did not respond";
        }
        String str3 = str;
        this.f33259d.setValue(str3);
        InterfaceC5045f interfaceC5045f = (InterfaceC5045f) this.f33262g.getValue();
        if (interfaceC5045f != null) {
            EnumC3170a enumC3170a = EnumC3170a.f11388P;
            Object[] objArr = new Object[0];
            if (webResourceError != null) {
                errorCode = webResourceError.getErrorCode();
                num = Integer.valueOf(errorCode);
            } else {
                num = null;
            }
            C0911j c0911j = new C0911j("webViewErrorCode", num);
            Uri url = webResourceRequest.getUrl();
            if (url == null || (str2 = url.getHost()) == null) {
                str2 = "unknown";
            }
            interfaceC5045f.mo360e(AbstractC3656a.m6791P(enumC3170a, objArr, str3, null, AbstractC1125G.m2226e0(c0911j, new C0911j("urlHost", str2), new C0911j("stage", "main_frame_error")), 4), (String) this.f33263h.getValue(), Long.valueOf(AbstractC7979T1.m13638r(this.f33264i)));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String str;
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        String str2 = "HTTP " + (webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : "error") + " from the video server";
        this.f33259d.setValue(str2);
        C3057n0 c3057n0 = C3057n0.f11008a;
        Integer valueOf = webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null;
        String reasonPhrase = webResourceResponse != null ? webResourceResponse.getReasonPhrase() : null;
        Uri url = webResourceRequest.getUrl();
        if (url == null || (str = url.getHost()) == null) {
            str = "unknown";
        }
        StringBuilder sb = new StringBuilder("EmbedWebView main-frame HTTP error status=");
        sb.append(valueOf);
        sb.append(" reason=");
        sb.append(reasonPhrase);
        sb.append(" host=");
        AbstractC10303E.m16442F(sb, str, c3057n0);
        this.f33265j.setValue(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String str;
        Boolean bool;
        Integer num;
        int rendererPriorityAtExit;
        boolean didCrash;
        boolean didCrash2;
        InterfaceC5045f interfaceC5045f = (InterfaceC5045f) this.f33262g.getValue();
        if (interfaceC5045f != null) {
            EnumC3170a enumC3170a = EnumC3170a.f11388P;
            Object[] objArr = new Object[0];
            if (renderProcessGoneDetail != null) {
                didCrash2 = renderProcessGoneDetail.didCrash();
                if (didCrash2) {
                    str = " (it crashed).";
                    String concat = "The embed's renderer process stopped".concat(str);
                    if (renderProcessGoneDetail == null) {
                        didCrash = renderProcessGoneDetail.didCrash();
                        bool = Boolean.valueOf(didCrash);
                    } else {
                        bool = null;
                    }
                    C0911j c0911j = new C0911j("didCrash", bool);
                    if (renderProcessGoneDetail == null) {
                        rendererPriorityAtExit = renderProcessGoneDetail.rendererPriorityAtExit();
                        num = Integer.valueOf(rendererPriorityAtExit);
                    } else {
                        num = null;
                    }
                    interfaceC5045f.mo360e(AbstractC3656a.m6791P(enumC3170a, objArr, concat, null, AbstractC1125G.m2226e0(c0911j, new C0911j("rendererPriorityAtExit", num), new C0911j("stage", "render_process_gone")), 4), (String) this.f33263h.getValue(), Long.valueOf(AbstractC7979T1.m13638r(this.f33264i)));
                }
            }
            str = " (the system reclaimed it).";
            String concat2 = "The embed's renderer process stopped".concat(str);
            if (renderProcessGoneDetail == null) {
            }
            C0911j c0911j2 = new C0911j("didCrash", bool);
            if (renderProcessGoneDetail == null) {
            }
            interfaceC5045f.mo360e(AbstractC3656a.m6791P(enumC3170a, objArr, concat2, null, AbstractC1125G.m2226e0(c0911j2, new C0911j("rendererPriorityAtExit", num), new C0911j("stage", "render_process_gone")), 4), (String) this.f33263h.getValue(), Long.valueOf(AbstractC7979T1.m13638r(this.f33264i)));
        }
        InterfaceC5122Z interfaceC5122Z = this.f33266k;
        if (((WebView) interfaceC5122Z.getValue()) == webView) {
            interfaceC5122Z.setValue(null);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String str;
        Uri url = webResourceRequest != null ? webResourceRequest.getUrl() : null;
        String host = url != null ? url.getHost() : null;
        if (host == null) {
            host = "";
        }
        String lowerCase = host.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String m12363l1 = AbstractC7049p.m12363l1(lowerCase, "www.");
        boolean z8 = true;
        boolean z9 = (m12363l1.length() <= 0 || (str = this.f33256a) == null || m12363l1.equals(str) || AbstractC7056w.m12383A0(m12363l1, ".".concat(str), false)) ? false : true;
        if (z9) {
            Set<String> set = AbstractC7979T1.f33363a;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str2 : set) {
                    if (m12363l1.equals(str2)) {
                        break;
                    }
                    if (AbstractC7056w.m12383A0(m12363l1, "." + str2, false)) {
                        break;
                    }
                }
            }
        }
        z8 = false;
        if (z9) {
            ConcurrentHashMap concurrentHashMap = this.f33257b;
            if (concurrentHashMap.size() < 40 && concurrentHashMap.putIfAbsent(m12363l1, Boolean.TRUE) == null) {
                C3057n0.f11008a.m5415e("EmbedWebView third-party subresource host=" + m12363l1 + (z8 ? " blocked=true" : ""));
            }
        }
        if (z8) {
            return new WebResourceResponse("text/plain", "utf-8", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (p266e7.AbstractC7056w.m12383A0(r6, "." + r4.f33256a, false) != false) goto L22;
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) {
            return true;
        }
        boolean z8 = false;
        if (!webResourceRequest.isForMainFrame()) {
            return false;
        }
        if (this.f33258c.f33168a) {
            return true;
        }
        String host = url.getHost();
        if (host == null) {
            host = "";
        }
        String lowerCase = host.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String m12363l1 = AbstractC7049p.m12363l1(lowerCase, "www.");
        String str = this.f33256a;
        if (str != null) {
            if (!m12363l1.equals(str)) {
            }
            z8 = true;
        }
        if (!z8) {
            C3057n0.f11008a.m5415e("EmbedWebView blocked main-frame nav targetHost=".concat(m12363l1));
        }
        return true ^ z8;
    }
}

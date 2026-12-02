package p091K4;

import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Locale;
import p003A2.RunnableC0045N;
import p109M4.AbstractC3079y0;
import p109M4.C3057n0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7050q;
import p266e7.AbstractC7056w;

/* renamed from: K4.f5 */
/* loaded from: classes3.dex */
public final class C2425f5 extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ int f8784a;

    public /* synthetic */ C2425f5(int i8) {
        this.f8784a = i8;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        switch (this.f8784a) {
            case 0:
                String str2 = C2481j5.f8978i;
                if (str2 != null) {
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    C2481j5 c2481j5 = C2481j5.f8970a;
                    c3057n0.m5415e("FlixcloudBridge page finished host=".concat(C2481j5.m4707d(str)));
                    if (webView != null) {
                        webView.evaluateJavascript(AbstractC7050q.m12378t0("\n        (function() {\n          if (window.__aniliFlixHooked) return;\n          window.__aniliFlixHooked = true;\n          function report(value) {\n            try {\n              var url = String(value || '');\n               if (url.indexOf('.m3u8') >= 0) {\n                 AndroidFlixcloud.onResolved('" + str2 + "', url, String(window.__pk || ''));\n               }\n            } catch (e) {}\n          }\n          // The page is opened with autoPlay so it runs its own decrypt flow, but nothing here\n          // needs a decoded frame: the URL is captured from loadSource/fetch/XHR. Leaving the\n          // video playing costs a hardware decoder instance, and a TV stick only has one to give\n          // — the system then preempts the episode the viewer is actually watching. Keep the page\n          // running and the picture stopped.\n          function quietVideos() {\n            try {\n              var videos = document.querySelectorAll('video');\n              for (var i = 0; i < videos.length; i++) {\n                var video = videos[i];\n                video.muted = true;\n                video.autoplay = false;\n                if (!video.paused) video.pause();\n              }\n            } catch (e) {}\n          }\n          function hookHls() {\n            try {\n              if (window.Hls && window.Hls.prototype && !window.Hls.prototype.__aniliFlixHooked) {\n                var original = window.Hls.prototype.loadSource;\n                window.Hls.prototype.__aniliFlixHooked = true;\n                window.Hls.prototype.loadSource = function(source) {\n                  report(source);\n                  return original.apply(this, arguments);\n                };\n              }\n            } catch (e) {}\n          }\n          try {\n            var originalFetch = window.fetch;\n            if (originalFetch && !originalFetch.__aniliFlixHooked) {\n              var wrappedFetch = function(input, init) {\n                report(typeof input === 'string' ? input : input && input.url);\n                return originalFetch.apply(this, arguments).then(function(response) {\n                  report(response && response.url);\n                  return response;\n                });\n              };\n              wrappedFetch.__aniliFlixHooked = true;\n              window.fetch = wrappedFetch;\n            }\n          } catch (e) {}\n          try {\n            var originalOpen = XMLHttpRequest.prototype.open;\n            if (originalOpen && !originalOpen.__aniliFlixHooked) {\n              XMLHttpRequest.prototype.open = function(method, url) {\n                report(url);\n                return originalOpen.apply(this, arguments);\n              };\n              XMLHttpRequest.prototype.open.__aniliFlixHooked = true;\n            }\n          } catch (e) {}\n          hookHls();\n          quietVideos();\n          setInterval(function() { hookHls(); quietVideos(); }, 100);\n        })();\n    "), null);
                        break;
                    }
                }
                break;
            case 1:
                if (webView != null) {
                    webView.evaluateJavascript(C2153L5.f7824p, null);
                    break;
                }
                break;
            default:
                super.onPageFinished(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Integer num;
        int errorCode;
        switch (this.f8784a) {
            case 0:
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    if (webResourceError != null) {
                        errorCode = webResourceError.getErrorCode();
                        num = Integer.valueOf(errorCode);
                    } else {
                        num = null;
                    }
                    c3057n0.m5415e("FlixcloudBridge main-frame error code=" + num + " description=" + ((Object) (webResourceError != null ? webResourceError.getDescription() : null)));
                    break;
                }
                break;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Boolean bool;
        Boolean bool2;
        boolean didCrash;
        boolean didCrash2;
        Boolean bool3;
        Boolean bool4;
        boolean didCrash3;
        boolean didCrash4;
        Boolean bool5;
        Integer num;
        boolean didCrash5;
        int rendererPriorityAtExit;
        boolean didCrash6;
        Boolean bool6 = null;
        switch (this.f8784a) {
            case 0:
                C3057n0 c3057n0 = C3057n0.f11008a;
                if (renderProcessGoneDetail != null) {
                    didCrash2 = renderProcessGoneDetail.didCrash();
                    bool = Boolean.valueOf(didCrash2);
                } else {
                    bool = null;
                }
                c3057n0.m5415e("FlixcloudBridge render process gone didCrash=" + bool);
                Object obj = AbstractC3079y0.f11085a;
                if (renderProcessGoneDetail != null) {
                    didCrash = renderProcessGoneDetail.didCrash();
                    bool2 = Boolean.valueOf(didCrash);
                } else {
                    bool2 = null;
                }
                AbstractC3079y0.m5455b("flixcloud", bool2);
                C2481j5 c2481j5 = C2481j5.f8970a;
                C2481j5.m4706c(C2481j5.f8978i, null, "render_gone", null);
                if (C2481j5.f8977h == webView) {
                    C2481j5.f8977h = null;
                    AbstractC3079y0.m5456c("flixcloud", false);
                    break;
                }
                break;
            case 1:
                C3057n0 c3057n02 = C3057n0.f11008a;
                if (renderProcessGoneDetail != null) {
                    didCrash4 = renderProcessGoneDetail.didCrash();
                    bool3 = Boolean.valueOf(didCrash4);
                } else {
                    bool3 = null;
                }
                c3057n02.m5415e("HanimeBridge render process gone didCrash=" + bool3);
                Object obj2 = AbstractC3079y0.f11085a;
                if (renderProcessGoneDetail != null) {
                    didCrash3 = renderProcessGoneDetail.didCrash();
                    bool4 = Boolean.valueOf(didCrash3);
                } else {
                    bool4 = null;
                }
                AbstractC3079y0.m5455b("hanime", bool4);
                C2153L5 c2153l5 = C2153L5.f7809a;
                C2153L5.f7818j = true;
                if (C2153L5.f7816h == webView) {
                    C2153L5.f7816h = null;
                    AbstractC3079y0.m5456c("hanime", false);
                    break;
                }
                break;
            default:
                C3057n0 c3057n03 = C3057n0.f11008a;
                if (renderProcessGoneDetail != null) {
                    didCrash6 = renderProcessGoneDetail.didCrash();
                    bool5 = Boolean.valueOf(didCrash6);
                } else {
                    bool5 = null;
                }
                if (renderProcessGoneDetail != null) {
                    rendererPriorityAtExit = renderProcessGoneDetail.rendererPriorityAtExit();
                    num = Integer.valueOf(rendererPriorityAtExit);
                } else {
                    num = null;
                }
                c3057n03.m5415e("PaheBridge render process gone didCrash=" + bool5 + " priority=" + num);
                Object obj3 = AbstractC3079y0.f11085a;
                if (renderProcessGoneDetail != null) {
                    didCrash5 = renderProcessGoneDetail.didCrash();
                    bool6 = Boolean.valueOf(didCrash5);
                }
                AbstractC3079y0.m5455b("animepahe", bool6);
                if (webView != null) {
                    C2542na c2542na = C2542na.f9166a;
                    C2542na.m4764f(webView);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        switch (this.f8784a) {
            case 0:
                String uri = (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString();
                if (uri == null) {
                    uri = "";
                }
                C2481j5 c2481j5 = C2481j5.f8970a;
                if (AbstractC7049p.m12340O0(uri, ".m3u8", true)) {
                    C2481j5.f8973d.postDelayed(new RunnableC0045N(C2481j5.f8978i, 10, uri), 250L);
                }
                return null;
            default:
                return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        Uri url2;
        switch (this.f8784a) {
            case 0:
                if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) {
                    return true;
                }
                boolean z8 = false;
                if (!webResourceRequest.isForMainFrame()) {
                    return false;
                }
                String host = url.getHost();
                if (host == null) {
                    host = "";
                }
                String lowerCase = host.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                if (AbstractC5444k.m9023c(url.getScheme(), "https") && (lowerCase.equals("flixcloud.cc") || AbstractC7056w.m12383A0(lowerCase, ".flixcloud.cc", false))) {
                    z8 = true;
                }
                if (!z8) {
                    C3057n0.f11008a.m5415e("FlixcloudBridge blocked nav host=".concat(lowerCase));
                }
                return true ^ z8;
            case 1:
                if (webResourceRequest == null || (url2 = webResourceRequest.getUrl()) == null) {
                    return true;
                }
                boolean z9 = false;
                if (!webResourceRequest.isForMainFrame()) {
                    return false;
                }
                String host2 = url2.getHost();
                if (host2 == null) {
                    host2 = "";
                }
                String lowerCase2 = host2.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                if (AbstractC5444k.m9023c(url2.getScheme(), "https") && (lowerCase2.equals("hanime.tv") || AbstractC7056w.m12383A0(lowerCase2, ".hanime.tv", false))) {
                    z9 = true;
                }
                if (!z9) {
                    C3057n0.f11008a.m5415e("HanimeBridge blocked nav host=".concat(lowerCase2));
                }
                return true ^ z9;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}

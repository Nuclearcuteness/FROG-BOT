package p091K4;

import android.webkit.WebView;

/* renamed from: K4.v5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC2649v5 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f9500m;

    /* renamed from: n */
    public final /* synthetic */ WebView f9501n;

    public /* synthetic */ RunnableC2649v5(WebView webView, int i8) {
        this.f9500m = i8;
        this.f9501n = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9500m) {
            case 0:
                WebView webView = this.f9501n;
                if (!C2153L5.f7819k) {
                    webView.loadUrl("about:blank");
                    break;
                }
                break;
            case 1:
                this.f9501n.loadUrl("about:blank");
                break;
            case 2:
                this.f9501n.loadUrl("https://animepahe.pw/");
                break;
            case 3:
                WebView webView2 = this.f9501n;
                if (webView2.isAttachedToWindow()) {
                    webView2.requestFocus();
                    break;
                }
                break;
            case 4:
                this.f9501n.requestFocus();
                break;
            default:
                WebView webView3 = this.f9501n;
                if (webView3.isAttachedToWindow()) {
                    webView3.evaluateJavascript("window.__miruroTvFocusInitial && window.__miruroTvFocusInitial();", null);
                    break;
                }
                break;
        }
    }
}

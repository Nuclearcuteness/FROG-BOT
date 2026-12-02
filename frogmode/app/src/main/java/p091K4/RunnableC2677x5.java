package p091K4;

import android.webkit.WebView;

/* renamed from: K4.x5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC2677x5 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f9582m;

    /* renamed from: n */
    public final /* synthetic */ WebView f9583n;

    /* renamed from: o */
    public final /* synthetic */ String f9584o;

    public /* synthetic */ RunnableC2677x5(WebView webView, String str, int i8) {
        this.f9582m = i8;
        this.f9583n = webView;
        this.f9584o = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9582m) {
            case 0:
                WebView webView = this.f9583n;
                webView.stopLoading();
                webView.loadUrl(this.f9584o);
                break;
            default:
                WebView webView2 = this.f9583n;
                if (webView2.isAttachedToWindow()) {
                    webView2.loadUrl(this.f9584o);
                    break;
                }
                break;
        }
    }
}

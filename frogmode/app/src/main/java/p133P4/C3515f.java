package p133P4;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: P4.f */
/* loaded from: classes3.dex */
public final class C3515f extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5122Z f12780a;

    public C3515f(InterfaceC5122Z interfaceC5122Z) {
        this.f12780a = interfaceC5122Z;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (webView != null) {
            webView.requestFocus();
        }
        C3057n0.f11008a.m5415e("AllAnime CAPTCHA page ready");
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Boolean bool;
        int rendererPriorityAtExit;
        boolean didCrash;
        C3057n0 c3057n0 = C3057n0.f11008a;
        Integer num = null;
        if (renderProcessGoneDetail != null) {
            didCrash = renderProcessGoneDetail.didCrash();
            bool = Boolean.valueOf(didCrash);
        } else {
            bool = null;
        }
        if (renderProcessGoneDetail != null) {
            rendererPriorityAtExit = renderProcessGoneDetail.rendererPriorityAtExit();
            num = Integer.valueOf(rendererPriorityAtExit);
        }
        c3057n0.m5415e("AllAnime CAPTCHA render process gone didCrash=" + bool + " priority=" + num);
        ((InterfaceC5040a) this.f12780a.getValue()).mo15a();
        return true;
    }
}

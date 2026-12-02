package p228a5;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Set;
import p005A4.AbstractC0165m;
import p109M4.C3057n0;
import p141Q4.C3679c;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.C5453t;

/* renamed from: a5.J */
/* loaded from: classes3.dex */
public final class C5938J extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ C5453t f23479a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5042c f23480b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC5042c f23481c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC5042c f23482d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC5122Z f23483e;

    /* renamed from: f */
    public final /* synthetic */ InterfaceC5122Z f23484f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC5122Z f23485g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC5122Z f23486h;

    /* renamed from: i */
    public final /* synthetic */ C3679c f23487i;

    public C5938J(C5453t c5453t, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C3679c c3679c) {
        this.f23479a = c5453t;
        this.f23480b = interfaceC5042c;
        this.f23481c = interfaceC5042c2;
        this.f23482d = interfaceC5042c3;
        this.f23483e = interfaceC5122Z;
        this.f23484f = interfaceC5122Z2;
        this.f23485g = interfaceC5122Z3;
        this.f23486h = interfaceC5122Z4;
        this.f23487i = c3679c;
    }

    /* renamed from: a */
    public final boolean m9838a(WebView webView, String str) {
        String str2;
        C5453t c5453t = this.f23479a;
        if (c5453t.f22109m || str == null || !((Boolean) this.f23480b.mo350c(str)).booleanValue() || (str2 = (String) this.f23481c.mo350c(str)) == null) {
            return false;
        }
        c5453t.f22109m = true;
        if (webView != null) {
            webView.stopLoading();
        }
        this.f23482d.mo350c(str2);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        C5940K.m9839f(this.f23487i, this.f23484f, this.f23485g, webView, str, "commit_visible");
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        String str2;
        if (AbstractC5444k.m9023c(str, "about:blank")) {
            return;
        }
        C5940K.m9839f(this.f23487i, this.f23484f, this.f23485g, webView, str, "finished");
        C3057n0 c3057n0 = C3057n0.f11008a;
        String m9844e = AbstractC5944M.m9844e(str);
        if (webView == null || (str2 = webView.getTitle()) == null) {
            str2 = "none";
        }
        AbstractC0165m.m381D("LoginWebView page finished host=", m9844e, " title=", str2, c3057n0);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Set set = AbstractC5944M.f23518a;
        this.f23483e.setValue(null);
        this.f23484f.setValue(Boolean.TRUE);
        this.f23485g.setValue(null);
        AbstractC5944M.m9843d(this.f23486h, false);
        C3057n0.f11008a.m5415e("LoginWebView page started host=".concat(AbstractC5944M.m9844e(str)));
        m9838a(webView, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        r6 = r6.getDescription();
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String str;
        String host;
        CharSequence charSequence;
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        InterfaceC5122Z interfaceC5122Z = this.f23484f;
        Set set = AbstractC5944M.f23518a;
        interfaceC5122Z.setValue(Boolean.FALSE);
        this.f23485g.setValue(EnumC6018x.f23934p);
        String str2 = "none";
        if (Build.VERSION.SDK_INT >= 23) {
            int errorCode = webResourceError != null ? webResourceError.getErrorCode() : 0;
            if (webResourceError == null || charSequence == null) {
                charSequence = "none";
            }
            str = "code=" + errorCode + " description=" + ((Object) charSequence);
        } else {
            str = "details=unavailable";
        }
        C3057n0 c3057n0 = C3057n0.f11008a;
        Uri url = webResourceRequest.getUrl();
        if (url != null && (host = url.getHost()) != null) {
            str2 = host;
        }
        AbstractC0165m.m381D("LoginWebView main frame error host=", str2, " ", str, c3057n0);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String str;
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        InterfaceC5122Z interfaceC5122Z = this.f23484f;
        Set set = AbstractC5944M.f23518a;
        interfaceC5122Z.setValue(Boolean.FALSE);
        this.f23485g.setValue(EnumC6018x.f23935q);
        C3057n0 c3057n0 = C3057n0.f11008a;
        Uri url = webResourceRequest.getUrl();
        if (url == null || (str = url.getHost()) == null) {
            str = "none";
        }
        c3057n0.m5415e("LoginWebView main frame HTTP error host=" + str + " status=" + (webResourceResponse != null ? webResourceResponse.getStatusCode() : 0));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return m9838a(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        return m9838a(webView, (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString());
    }
}

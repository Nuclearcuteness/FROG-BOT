package p133P4;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.concurrent.atomic.AtomicBoolean;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: P4.n */
/* loaded from: classes3.dex */
public final class C3523n extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ AtomicBoolean f12805a;

    /* renamed from: b */
    public final /* synthetic */ String f12806b;

    /* renamed from: c */
    public final /* synthetic */ String f12807c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC5122Z f12808d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC5122Z f12809e;

    public C3523n(AtomicBoolean atomicBoolean, String str, String str2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f12805a = atomicBoolean;
        this.f12806b = str;
        this.f12807c = str2;
        this.f12808d = interfaceC5122Z;
        this.f12809e = interfaceC5122Z2;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (webView != null) {
            webView.requestFocus();
        }
        InterfaceC5122Z interfaceC5122Z = this.f12808d;
        AtomicBoolean atomicBoolean = this.f12805a;
        String str2 = this.f12806b;
        String str3 = this.f12807c;
        AbstractC3524o.m6508d(atomicBoolean, str2, str3, interfaceC5122Z, "pageFinished");
        if (webView != null) {
            webView.postDelayed(new RunnableC3522m(atomicBoolean, webView, str3, this.f12809e, 0), 2500L);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Boolean bool;
        boolean didCrash;
        C3057n0 c3057n0 = C3057n0.f11008a;
        if (renderProcessGoneDetail != null) {
            didCrash = renderProcessGoneDetail.didCrash();
            bool = Boolean.valueOf(didCrash);
        } else {
            bool = null;
        }
        c3057n0.m5415e("Cloudflare challenge render process gone didCrash=" + bool);
        ((InterfaceC5040a) this.f12809e.getValue()).mo15a();
        return true;
    }
}

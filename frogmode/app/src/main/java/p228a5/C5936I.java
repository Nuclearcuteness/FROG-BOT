package p228a5;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.util.Set;
import p141Q4.C3679c;
import p188W.InterfaceC5122Z;

/* renamed from: a5.I */
/* loaded from: classes3.dex */
public final class C5936I extends WebChromeClient {

    /* renamed from: a */
    public final /* synthetic */ C3679c f23475a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5122Z f23476b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC5122Z f23477c;

    public C5936I(C3679c c3679c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f23475a = c3679c;
        this.f23476b = interfaceC5122Z;
        this.f23477c = interfaceC5122Z2;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i8) {
        Set set = AbstractC5944M.f23518a;
        if (i8 >= 65) {
            C5940K.m9839f(this.f23475a, this.f23476b, this.f23477c, webView, webView != null ? webView.getUrl() : null, "progress");
        }
    }
}

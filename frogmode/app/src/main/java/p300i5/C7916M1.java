package p300i5;

import android.os.Message;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import p109M4.C3057n0;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;

/* renamed from: i5.M1 */
/* loaded from: classes3.dex */
public final class C7916M1 extends WebChromeClient {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5122Z f32858a;

    public C7916M1(InterfaceC5122Z interfaceC5122Z) {
        this.f32858a = interfaceC5122Z;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z8, boolean z9, Message message) {
        C3057n0.f11008a.m5415e("EmbedWebView blocked popup isDialog=" + z8 + " userGesture=" + z9);
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        C3057n0.f11008a.m5415e("EmbedWebView custom fullscreen hidden");
        ((InterfaceC5042c) this.f32858a.getValue()).mo350c(Boolean.FALSE);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        C3057n0.f11008a.m5415e("EmbedWebView custom fullscreen requested");
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        ((InterfaceC5042c) this.f32858a.getValue()).mo350c(Boolean.TRUE);
    }
}

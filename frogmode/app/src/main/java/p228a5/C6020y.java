package p228a5;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.Set;
import p091K4.RunnableC2649v5;

/* renamed from: a5.y */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6020y implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ int f23975a;

    /* renamed from: b */
    public final /* synthetic */ WebView f23976b;

    public /* synthetic */ C6020y(WebView webView, int i8) {
        this.f23975a = i8;
        this.f23976b = webView;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        WebView webView = this.f23976b;
        switch (this.f23975a) {
            case 0:
                webView.postDelayed(new RunnableC2649v5(webView, 3), 100L);
                break;
            case 1:
                webView.postDelayed(new RunnableC2649v5(webView, 5), 180L);
                break;
            default:
                Set set = AbstractC5944M.f23518a;
                webView.postDelayed(new RunnableC2649v5(webView, 3), 100L);
                break;
        }
    }
}

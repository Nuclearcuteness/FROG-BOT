package p091K4;

import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import p109M4.C3057n0;

/* renamed from: K4.e5 */
/* loaded from: classes3.dex */
public final class C2411e5 extends WebChromeClient {

    /* renamed from: a */
    public final /* synthetic */ int f8738a;

    public /* synthetic */ C2411e5(int i8) {
        this.f8738a = i8;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z8, boolean z9, Message message) {
        switch (this.f8738a) {
            case 0:
                C3057n0.f11008a.m5415e("FlixcloudBridge blocked popup");
                break;
            default:
                C3057n0.f11008a.m5415e("HanimeBridge blocked popup");
                break;
        }
        return false;
    }
}

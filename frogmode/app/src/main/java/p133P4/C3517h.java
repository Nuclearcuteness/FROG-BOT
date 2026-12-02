package p133P4;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p228a5.C5932G;

/* renamed from: P4.h */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3517h implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ int f12783a;

    /* renamed from: b */
    public final /* synthetic */ Object f12784b;

    /* renamed from: c */
    public final /* synthetic */ Object f12785c;

    public /* synthetic */ C3517h(Object obj, int i8, Object obj2) {
        this.f12783a = i8;
        this.f12784b = obj;
        this.f12785c = obj2;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str;
        switch (this.f12783a) {
            case 0:
                if (!AbstractC5444k.m9023c((String) obj, "true")) {
                    C3057n0.m5402f(C3057n0.f11008a, "cloudflare", "cloudflare.challenge.nothing-to-solve", AbstractC1125G.m2225d0(new C0911j("host", (String) this.f12784b)), 8);
                    ((InterfaceC5040a) this.f12785c).mo15a();
                    break;
                }
                break;
            case 1:
                WebView webView = (WebView) this.f12784b;
                if (webView != null) {
                    webView.evaluateJavascript("window.__miruroTvFocusKind ? window.__miruroTvFocusKind() : 'page';", new C5932G(1, (InterfaceC5122Z) this.f12785c));
                    break;
                }
                break;
            default:
                WebView webView2 = (WebView) this.f12785c;
                if (!AbstractC5444k.m9023c((String) obj, "true") && (str = (String) this.f12784b) != null) {
                    try {
                        webView2.evaluateJavascript(str, null);
                        break;
                    } catch (Throwable th) {
                        AbstractC4759u.m7903z(th);
                    }
                }
                break;
        }
    }
}

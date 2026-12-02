package p091K4;

import android.webkit.WebView;
import p293h7.C7703r;

/* renamed from: K4.w5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC2663w5 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f9531m;

    /* renamed from: n */
    public final /* synthetic */ WebView f9532n;

    /* renamed from: o */
    public final /* synthetic */ C7703r f9533o;

    public /* synthetic */ RunnableC2663w5(WebView webView, C7703r c7703r, int i8) {
        this.f9531m = i8;
        this.f9532n = webView;
        this.f9533o = c7703r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9531m) {
            case 0:
                C2691y5 c2691y5 = new C2691y5(this.f9533o, 0);
                this.f9532n.evaluateJavascript(C2153L5.f7823o, c2691y5);
                break;
            default:
                C2691y5 c2691y52 = new C2691y5(this.f9533o, 2);
                this.f9532n.evaluateJavascript(C2153L5.f7821m, c2691y52);
                break;
        }
    }
}

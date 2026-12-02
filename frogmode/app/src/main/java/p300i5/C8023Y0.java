package p300i5;

import android.webkit.WebView;
import java.util.Set;
import p041E6.C0900B;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;

/* renamed from: i5.Y0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8023Y0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f33657m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f33658n;

    /* renamed from: o */
    public final /* synthetic */ C5136g0 f33659o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f33660p;

    public /* synthetic */ C8023Y0(InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5130d0 c5130d0, int i8) {
        this.f33657m = i8;
        this.f33658n = interfaceC5122Z;
        this.f33659o = c5136g0;
        this.f33660p = c5130d0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f33660p;
        C5136g0 c5136g0 = this.f33659o;
        InterfaceC5122Z interfaceC5122Z = this.f33658n;
        switch (this.f33657m) {
            case 0:
                Set set = AbstractC7979T1.f33363a;
                interfaceC5122Z.setValue(Boolean.FALSE);
                c5136g0.setValue(Boolean.TRUE);
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            case 1:
                C3057n0.f11008a.m5415e("EmbedWebView touch control playPause");
                Set set2 = AbstractC7979T1.f33363a;
                WebView webView = (WebView) interfaceC5122Z.getValue();
                if (webView != null) {
                    AbstractC7979T1.m13615D(webView, "toggle", null, AbstractC7979T1.f33368f, 4);
                }
                c5136g0.setValue(Boolean.valueOf(!AbstractC7979T1.m13640t(c5136g0)));
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
            default:
                C3057n0.f11008a.m5415e("EmbedWebView fallback playPause");
                Set set3 = AbstractC7979T1.f33363a;
                WebView webView2 = (WebView) interfaceC5122Z.getValue();
                if (webView2 != null) {
                    AbstractC7979T1.m13615D(webView2, "toggle", null, AbstractC7979T1.f33368f, 4);
                }
                c5136g0.setValue(Boolean.valueOf(!((Boolean) c5136g0.getValue()).booleanValue()));
                AbstractC5147m.m8423B(c5130d0, 1);
                break;
        }
        return c0900b;
    }
}

package p300i5;

import android.webkit.WebView;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;

/* renamed from: i5.g1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8102g1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34298m = 0;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f34299n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f34300o;

    public /* synthetic */ C8102g1(InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0) {
        this.f34300o = interfaceC5122Z;
        this.f34299n = c5136g0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f34300o;
        C5136g0 c5136g0 = this.f34299n;
        switch (this.f34298m) {
            case 0:
                C3057n0.f11008a.m5415e("EmbedWebView TV control playPause");
                Set set = AbstractC7979T1.f33363a;
                WebView webView = (WebView) interfaceC5122Z.getValue();
                if (webView != null) {
                    AbstractC7979T1.m13615D(webView, "toggle", null, AbstractC7979T1.f33368f, 4);
                }
                c5136g0.setValue(Boolean.valueOf(!AbstractC7979T1.m13640t(c5136g0)));
                break;
            default:
                List list = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.FALSE);
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C8102g1(C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z) {
        this.f34299n = c5136g0;
        this.f34300o = interfaceC5122Z;
    }
}

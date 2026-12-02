package p228a5;

import android.webkit.WebView;
import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p239b5.AbstractC6419w;
import p239b5.EnumC6351B0;
import p239b5.EnumC6375a;
import p239b5.EnumC6395k;
import p266e7.AbstractC7049p;
import p273f5.AbstractC7277l1;
import p396t3.C11122w;
import p442z0.AbstractC12295c;

/* renamed from: a5.z */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6022z implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f24013m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f24014n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f24015o;

    public /* synthetic */ C6022z(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f24013m = i8;
        this.f24014n = interfaceC5122Z;
        this.f24015o = interfaceC5122Z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        boolean z8 = false;
        Object[] objArr = 0;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f24015o;
        InterfaceC5122Z interfaceC5122Z2 = this.f24014n;
        switch (this.f24013m) {
            case 0:
                C5973a1 c5973a1 = (C5973a1) interfaceC5122Z2.getValue();
                WebView webView = (WebView) interfaceC5122Z.getValue();
                interfaceC5122Z2.setValue(null);
                if (c5973a1 != null && webView != null) {
                    webView.evaluateJavascript(AbstractC5944M.m9848i(c5973a1.f23694a, 24, c5973a1.f23697d), new C6020y(webView, objArr == true ? 1 : 0));
                    break;
                }
                break;
            case 1:
                interfaceC5122Z2.setValue(Boolean.FALSE);
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 2:
                AbstractC5927D0.m9831u(interfaceC5122Z2, false);
                AbstractC5927D0.m9830t(interfaceC5122Z, true);
                break;
            case 3:
                if (!((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                    interfaceC5122Z.setValue(Boolean.TRUE);
                    break;
                }
                break;
            case 4:
                Object obj = AbstractC6419w.f25915a;
                interfaceC5122Z2.setValue(null);
                interfaceC5122Z.setValue(EnumC6395k.f25821n);
                break;
            case 5:
                if (!AbstractC7049p.m12354c1((String) interfaceC5122Z2.getValue())) {
                    interfaceC5122Z.setValue(Boolean.TRUE);
                    break;
                }
                break;
            case 6:
                if (!AbstractC7049p.m12354c1((String) interfaceC5122Z2.getValue())) {
                    interfaceC5122Z.setValue(EnumC6351B0.f25660n);
                    break;
                }
                break;
            case 7:
                interfaceC5122Z2.setValue(null);
                interfaceC5122Z.setValue(EnumC6375a.f25771n);
                break;
            case 8:
                interfaceC5122Z2.setValue(null);
                interfaceC5122Z.setValue(EnumC6375a.f25772o);
                break;
            case 9:
                interfaceC5122Z2.setValue(null);
                interfaceC5122Z.setValue(EnumC6375a.f25770m);
                break;
            case 10:
                if (!((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                    Boolean bool = Boolean.TRUE;
                    interfaceC5122Z2.setValue(bool);
                    interfaceC5122Z.setValue(bool);
                    z8 = true;
                }
                break;
            case 11:
                interfaceC5122Z2.setValue(null);
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                interfaceC5122Z2.setValue(null);
                interfaceC5122Z.setValue(null);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                List list = AbstractC7277l1.f29576a;
                interfaceC5122Z2.setValue(null);
                interfaceC5122Z.setValue(null);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                interfaceC5122Z2.setValue(null);
                ((InterfaceC5042c) interfaceC5122Z.getValue()).mo350c(null);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                interfaceC5122Z2.setValue(Boolean.FALSE);
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 16:
                if (!((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
                break;
            case 17:
                C11122w c11122w = (C11122w) interfaceC5122Z2.getValue();
                if (c11122w != null) {
                    c11122w.mo5657F(true ^ c11122w.mo5745x0());
                    interfaceC5122Z.setValue(Boolean.valueOf(c11122w.mo5745x0()));
                    break;
                }
                break;
            case 18:
                interfaceC5122Z2.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z2.getValue()).booleanValue()));
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 19:
                interfaceC5122Z2.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z2.getValue()).booleanValue()));
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            default:
                interfaceC5122Z2.setValue(Boolean.TRUE);
                interfaceC5122Z.setValue(null);
                break;
        }
        return c0900b;
    }
}

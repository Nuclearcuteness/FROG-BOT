package p239b5;

import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.anilili.data.model.AiringSchedule;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p082J4.AbstractC1925s;
import p100L4.EnumC2893g;
import p100L4.EnumC2950x;
import p109M4.AbstractC3007C0;
import p109M4.C3057n0;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p264e5.AbstractC7027x0;
import p266e7.AbstractC7049p;
import p273f5.AbstractC7277l1;
import p273f5.C7272k;
import p291h5.AbstractC7598c;
import p291h5.C7601f;
import p300i5.AbstractC7979T1;
import p342n0.EnumC10262u;
import p350o0.C10333c;
import p437y4.C12252w;
import p442z0.AbstractC12295c;

/* renamed from: b5.W */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6371W implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f25749m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f25750n;

    public /* synthetic */ C6371W(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f25749m = i8;
        this.f25750n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AiringSchedule airingSchedule;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f25750n;
        switch (this.f25749m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                interfaceC5122Z.setValue(str);
                break;
            case 1:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u.m16368b()));
                break;
            case 2:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u2.m16367a()));
                break;
            case 3:
                if (((Boolean) obj).booleanValue() && (airingSchedule = (AiringSchedule) interfaceC5122Z.getValue()) != null) {
                    AbstractC1925s.m3969f(airingSchedule);
                }
                interfaceC5122Z.setValue(null);
                break;
            case 4:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                interfaceC5122Z.setValue(AbstractC7049p.m12332D1(32, str2));
                break;
            case 5:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "it");
                float f8 = AbstractC7027x0.f28337a;
                interfaceC5122Z.setValue(str3);
                break;
            case 6:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "it");
                float f9 = AbstractC7027x0.f28337a;
                interfaceC5122Z.setValue(str4);
                break;
            case 7:
                C7272k c7272k = (C7272k) obj;
                AbstractC5444k.m9028h(c7272k, "it");
                interfaceC5122Z.setValue(c7272k);
                break;
            case 8:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "it");
                interfaceC5122Z.setValue(str5);
                break;
            case 9:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "it");
                interfaceC5122Z.setValue(str6);
                break;
            case 10:
                interfaceC5122Z.setValue((C12252w) obj);
                break;
            case 11:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                List list = AbstractC7277l1.f29576a;
                interfaceC5122Z.setValue(bool);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                List list2 = AbstractC7277l1.f29576a;
                interfaceC5122Z.setValue(bool2);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "it");
                List list3 = AbstractC7277l1.f29576a;
                interfaceC5122Z.setValue(str7);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                String str8 = (String) obj;
                AbstractC5444k.m9028h(str8, "it");
                List list4 = AbstractC7277l1.f29576a;
                interfaceC5122Z.setValue(str8);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                String str9 = (String) obj;
                AbstractC5444k.m9028h(str9, "it");
                List list5 = AbstractC7277l1.f29576a;
                interfaceC5122Z.setValue(str9);
                break;
            case 16:
                EnumC2950x enumC2950x = (EnumC2950x) obj;
                AbstractC5444k.m9028h(enumC2950x, "it");
                List list6 = AbstractC7277l1.f29576a;
                break;
            case 17:
                EnumC2893g enumC2893g = (EnumC2893g) obj;
                AbstractC5444k.m9028h(enumC2893g, "source");
                if (enumC2893g == EnumC2893g.f10410r) {
                    List list7 = AbstractC7277l1.f29576a;
                    if (((String) interfaceC5122Z.getValue()) != null) {
                        break;
                    }
                }
                break;
            case 18:
                String str10 = (String) obj;
                AbstractC5444k.m9028h(str10, "it");
                interfaceC5122Z.setValue(str10);
                break;
            case 19:
                char charValue = ((Character) obj).charValue();
                interfaceC5122Z.setValue(((String) interfaceC5122Z.getValue()) + charValue);
                break;
            case 20:
                InterfaceC1041r interfaceC1041r = (InterfaceC1041r) obj;
                AbstractC5444k.m9028h(interfaceC1041r, "it");
                interfaceC5122Z.setValue(new C10333c(interfaceC1041r.mo2090g(0L)));
                break;
            case 21:
                InterfaceC1041r interfaceC1041r2 = (InterfaceC1041r) obj;
                AbstractC5444k.m9028h(interfaceC1041r2, "it");
                interfaceC5122Z.setValue(new C10333c(interfaceC1041r2.mo2090g(0L)));
                break;
            case 22:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                C7601f c7601f = new C7601f(interfaceC5122Z, null);
                AbstractC7598c.f31367d = c7601f;
                break;
            case 23:
                InterfaceC1041r interfaceC1041r3 = (InterfaceC1041r) obj;
                AbstractC5444k.m9028h(interfaceC1041r3, "it");
                interfaceC5122Z.setValue(new C10333c(interfaceC1041r3.mo2090g(0L)));
                break;
            case 24:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                interfaceC5122Z.setValue(bool3);
                break;
            case 25:
                EnumC10262u enumC10262u3 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u3, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u3.m16367a()));
                break;
            case 26:
                View view = (View) obj;
                AbstractC5444k.m9028h(view, "view");
                WebView webView = view instanceof WebView ? (WebView) view : null;
                if (webView != null) {
                    Set set = AbstractC7979T1.f33363a;
                    if (((WebView) interfaceC5122Z.getValue()) == webView) {
                        interfaceC5122Z.setValue(null);
                    }
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    String url = webView.getUrl();
                    if (url == null) {
                        url = "none";
                    }
                    int width = webView.getWidth();
                    int height = webView.getHeight();
                    StringBuilder m8450u = AbstractC5147m.m8450u("EmbedWebView release url=", width, url, " size=", "x");
                    m8450u.append(height);
                    c3057n0.m5415e(m8450u.toString());
                    AbstractC7979T1.m13612A(webView);
                    webView.removeJavascriptInterface("AniliProgress");
                    webView.clearHistory();
                    webView.removeAllViews();
                    webView.setWebChromeClient(null);
                    webView.setWebViewClient(new WebViewClient());
                    AbstractC3007C0.m5300b(webView, "embed-player");
                    webView.destroy();
                    break;
                }
                break;
            case 27:
                float f10 = ((C6450e) obj).f25985m;
                Set set2 = AbstractC7979T1.f33363a;
                interfaceC5122Z.setValue(new C6450e(f10));
                break;
            case 28:
                EnumC10262u enumC10262u4 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u4, "it");
                boolean m16367a = enumC10262u4.m16367a();
                Set set3 = AbstractC7979T1.f33363a;
                interfaceC5122Z.setValue(Boolean.valueOf(m16367a));
                break;
            default:
                EnumC10262u enumC10262u5 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u5, "it");
                boolean m16367a2 = enumC10262u5.m16367a();
                Set set4 = AbstractC7979T1.f33363a;
                interfaceC5122Z.setValue(Boolean.valueOf(m16367a2));
                break;
        }
        return c0900b;
    }
}

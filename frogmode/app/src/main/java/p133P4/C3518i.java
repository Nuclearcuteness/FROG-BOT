package p133P4;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodInfo;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Map;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p015B6.C0364b;
import p015B6.C0368f;
import p015B6.C0371i;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p091K4.C2153L5;
import p091K4.C2481j5;
import p091K4.C2542na;
import p109M4.AbstractC3007C0;
import p109M4.AbstractC3046i;
import p109M4.AbstractC3079y0;
import p109M4.C3057n0;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p293h7.C7703r;
import p293h7.InterfaceC7701q;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;
import p349o.AbstractC10303E;
import p359p0.C10516Y;
import p442z0.AbstractC12295c;

/* renamed from: P4.i */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3518i implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f12786m;

    public /* synthetic */ C3518i(int i8) {
        this.f12786m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f12786m) {
            case 0:
                WebView webView = (WebView) obj;
                AbstractC5444k.m9028h(webView, "view");
                C3057n0.f11008a.m5415e("Cloudflare challenge WebView release");
                webView.stopLoading();
                webView.setWebChromeClient(null);
                webView.setWebViewClient(new WebViewClient());
                webView.getSettings().setJavaScriptEnabled(false);
                webView.clearHistory();
                AbstractC3007C0.m5300b(webView, "cloudflare-challenge");
                webView.destroy();
                break;
            case 1:
                Context context = (Context) obj;
                AbstractC5444k.m9028h(context, "ctx");
                try {
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    c3057n0.m5415e("FlixcloudResolverWebView factory create WebView start");
                    c3057n0.m5420v("FlixcloudResolverWebView factory");
                    WebView webView2 = new WebView(context);
                    webView2.setImportantForAccessibility(4);
                    webView2.setFocusable(false);
                    webView2.setClickable(false);
                    webView2.setLayerType(1, null);
                    C2481j5 c2481j5 = C2481j5.f8970a;
                    C2481j5.m4704a(webView2);
                    AbstractC3007C0.m5299a(webView2, "flixcloud-resolver");
                    c3057n0.m5415e("FlixcloudResolverWebView factory create WebView complete");
                    break;
                } catch (Throwable th) {
                    AbstractC3046i.m5396d("System WebView unavailable; flixcloud native resolver disabled", th);
                    return new View(context);
                }
            case 2:
                View view = (View) obj;
                AbstractC5444k.m9028h(view, "view");
                WebView webView3 = view instanceof WebView ? (WebView) view : null;
                if (webView3 != null) {
                    C3057n0 c3057n02 = C3057n0.f11008a;
                    String url = webView3.getUrl();
                    AbstractC10303E.m16441E(AbstractC5147m.m8450u("FlixcloudResolverWebView release url=", webView3.getWidth(), url != null ? url : "none", " size=", "x"), webView3.getHeight(), c3057n02);
                    C2481j5 c2481j52 = C2481j5.f8970a;
                    if (C2481j5.f8977h == webView3) {
                        c3057n02.m5415e("FlixcloudBridge.detach");
                        C2481j5.f8977h = null;
                        AbstractC3079y0.m5456c("flixcloud", false);
                        C2481j5.f8978i = null;
                        Set entrySet = C2481j5.f8976g.entrySet();
                        AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
                        for (Map.Entry entry : AbstractC1147p.m2332r1(entrySet)) {
                            AbstractC5444k.m9025e(entry);
                            Object key = entry.getKey();
                            AbstractC5444k.m9027g(key, "component1(...)");
                            Object value = entry.getValue();
                            AbstractC5444k.m9027g(value, "component2(...)");
                            InterfaceC7701q interfaceC7701q = (InterfaceC7701q) value;
                            if (C2481j5.f8976g.remove((String) key, interfaceC7701q)) {
                                ((C7703r) interfaceC7701q).m13344c0(null);
                            }
                        }
                        webView3.removeJavascriptInterface("AndroidFlixcloud");
                    }
                    webView3.stopLoading();
                    webView3.setWebChromeClient(null);
                    webView3.setWebViewClient(new WebViewClient());
                    webView3.loadUrl("about:blank");
                    AbstractC3007C0.m5300b(webView3, "flixcloud-resolver");
                    webView3.destroy();
                }
                break;
            case 3:
                Context context2 = (Context) obj;
                AbstractC5444k.m9028h(context2, "ctx");
                try {
                    C3057n0 c3057n03 = C3057n0.f11008a;
                    c3057n03.m5415e("HanimeResolverWebView factory create WebView start");
                    WebView webView4 = new WebView(context2);
                    webView4.setImportantForAccessibility(4);
                    webView4.setFocusable(false);
                    webView4.setClickable(false);
                    webView4.setLayerType(1, null);
                    C2153L5 c2153l5 = C2153L5.f7809a;
                    C2153L5.m4295a(webView4);
                    AbstractC3007C0.m5299a(webView4, "hanime-resolver");
                    c3057n03.m5415e("HanimeResolverWebView factory create WebView complete");
                    break;
                } catch (Throwable th2) {
                    AbstractC3046i.m5396d("System WebView unavailable; hanime resolver disabled", th2);
                    return new View(context2);
                }
            case 4:
                View view2 = (View) obj;
                AbstractC5444k.m9028h(view2, "view");
                WebView webView5 = view2 instanceof WebView ? (WebView) view2 : null;
                if (webView5 != null) {
                    C3057n0 c3057n04 = C3057n0.f11008a;
                    c3057n04.m5415e("HanimeResolverWebView release");
                    C2153L5 c2153l52 = C2153L5.f7809a;
                    if (C2153L5.f7816h == webView5) {
                        c3057n04.m5415e("HanimeBridge.detach");
                        C2153L5.f7816h = null;
                        AbstractC3079y0.m5456c("hanime", false);
                    }
                    webView5.stopLoading();
                    webView5.setWebChromeClient(null);
                    webView5.setWebViewClient(new WebViewClient());
                    webView5.loadUrl("about:blank");
                    AbstractC3007C0.m5300b(webView5, "hanime-resolver");
                    webView5.destroy();
                }
                break;
            case 5:
                Context context3 = (Context) obj;
                AbstractC5444k.m9028h(context3, "ctx");
                try {
                    C3057n0.f11008a.m5420v("PaheResolverWebView factory");
                    WebView webView6 = new WebView(context3);
                    webView6.setImportantForAccessibility(4);
                    webView6.setFocusable(false);
                    webView6.setClickable(false);
                    webView6.setLayerType(2, null);
                    C2542na c2542na = C2542na.f9166a;
                    C2542na.m4763b(webView6);
                    AbstractC3007C0.m5299a(webView6, "animepahe-resolver");
                    break;
                } catch (Throwable th3) {
                    AbstractC3046i.m5396d("System WebView unavailable; AnimePahe disabled", th3);
                    return new View(context3);
                }
            case 6:
                View view3 = (View) obj;
                AbstractC5444k.m9028h(view3, "view");
                WebView webView7 = view3 instanceof WebView ? (WebView) view3 : null;
                if (webView7 != null) {
                    C3057n0 c3057n05 = C3057n0.f11008a;
                    String url2 = webView7.getUrl();
                    c3057n05.m5415e("PaheResolverWebView release url=".concat(url2 != null ? url2 : "none"));
                    C2542na c2542na2 = C2542na.f9166a;
                    C2542na.m4764f(webView7);
                    webView7.stopLoading();
                    webView7.setWebChromeClient(null);
                    webView7.setWebViewClient(new WebViewClient());
                    webView7.loadUrl("about:blank");
                    AbstractC3007C0.m5300b(webView7, "animepahe-resolver");
                    webView7.destroy();
                }
                break;
            case 7:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5636g(c3223k);
                break;
            case 8:
                String id = ((InputMethodInfo) obj).getId();
                AbstractC5444k.m9027g(id, "getId(...)");
                break;
            case 9:
                AbstractC5444k.m9028h((String) obj, "it");
                break;
            case 10:
                C0368f c0368f = (C0368f) obj;
                AbstractC5444k.m9028h(c0368f, "$this$hazeEffect");
                c0368f.m873C0(new C0371i());
                c0368f.m872B0(new C3518i(11));
                break;
            case 11:
                AbstractC5444k.m9028h((C0364b) obj, "it");
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int intValue = ((Integer) obj).intValue();
                if (intValue > 0) {
                    if (intValue < 100) {
                        if (intValue != 50) {
                            if (intValue < 50) {
                            }
                        }
                    }
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                int intValue2 = ((Integer) obj).intValue();
                if (intValue2 != 0) {
                    break;
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                break;
            case 16:
                if (((Boolean) obj).booleanValue()) {
                }
                break;
            case 17:
                int intValue3 = ((Integer) obj).intValue();
                if (intValue3 != 0) {
                    break;
                }
                break;
            case 18:
                AbstractC5444k.m9028h((C0364b) obj, "it");
                break;
            case 19:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                c10516y.m16930l(1.1f);
                c10516y.m16931m(1.1f);
                break;
            case 20:
                AbstractC5444k.m9028h((C3223k) obj, "$this$clearAndSetSemantics");
                break;
            case 21:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                AbstractC3234v.m5635f(c3223k2, "Loading");
                break;
            case 22:
                C0911j c0911j = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j, "<destruct>");
                break;
            case 23:
                C3223k c3223k3 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k3, "$this$semantics");
                AbstractC3234v.m5635f(c3223k3, "Refreshing");
                break;
            case 24:
                C3223k c3223k4 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k4, "$this$semantics");
                AbstractC3234v.m5635f(c3223k4, "Refreshing");
                break;
            case 25:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3058g(C10257p.f43721c);
                break;
            case 26:
                InterfaceC10251j interfaceC10251j2 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j2, "$this$focusProperties");
                interfaceC10251j2.mo3058g(C10257p.f43721c);
                break;
            case 27:
                InterfaceC10251j interfaceC10251j3 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j3, "$this$focusProperties");
                interfaceC10251j3.mo3052a(C10257p.f43721c);
                break;
            case 28:
                InterfaceC10251j interfaceC10251j4 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j4, "$this$focusProperties");
                interfaceC10251j4.mo3052a(C10257p.f43721c);
                break;
            default:
                C10516Y c10516y2 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y2, "$this$graphicsLayer");
                c10516y2.m16930l(1.16f);
                c10516y2.m16931m(1.16f);
                break;
        }
        return C0900B.f3255a;
    }
}

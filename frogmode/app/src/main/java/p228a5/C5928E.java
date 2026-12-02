package p228a5;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebView;
import java.util.List;
import java.util.Set;
import p003A2.RunnableC0045N;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p066H4.C1447I;
import p091K4.RunnableC2649v5;
import p095L.RunnableC2755h;
import p109M4.AbstractC3007C0;
import p109M4.AbstractC3046i;
import p109M4.C3022S;
import p109M4.C3057n0;
import p133P4.C3517h;
import p141Q4.C3679c;
import p150R4.C3869c1;
import p150R4.C3968w0;
import p175U4.C4785j;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.C5453t;
import p261e0.C6928a;
import p273f5.AbstractC7277l1;
import p273f5.C7203G0;
import p273f5.C7306v0;

/* renamed from: a5.E */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5928E implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f23412m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f23413n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f23414o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f23415p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f23416q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f23417r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f23418s;

    /* renamed from: t */
    public final /* synthetic */ Object f23419t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f23420u;

    /* renamed from: v */
    public final /* synthetic */ Object f23421v;

    /* renamed from: w */
    public final /* synthetic */ Object f23422w;

    /* renamed from: x */
    public final /* synthetic */ Object f23423x;

    /* renamed from: y */
    public final /* synthetic */ Object f23424y;

    public /* synthetic */ C5928E(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z4, C5136g0 c5136g02, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C5136g0 c5136g03, C5136g0 c5136g04, InterfaceC5122Z interfaceC5122Z7, C5136g0 c5136g05) {
        this.f23413n = interfaceC5122Z;
        this.f23414o = interfaceC5122Z2;
        this.f23415p = interfaceC5122Z3;
        this.f23419t = c5136g0;
        this.f23416q = interfaceC5122Z4;
        this.f23420u = c5136g02;
        this.f23417r = interfaceC5122Z5;
        this.f23418s = interfaceC5122Z6;
        this.f23421v = c5136g03;
        this.f23422w = c5136g04;
        this.f23423x = interfaceC5122Z7;
        this.f23424y = c5136g05;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        C5938J c5938j;
        Object obj2 = this.f23424y;
        Object obj3 = this.f23423x;
        Object obj4 = this.f23422w;
        Object obj5 = this.f23421v;
        InterfaceC5122Z interfaceC5122Z2 = this.f23420u;
        Object obj6 = this.f23419t;
        InterfaceC5122Z interfaceC5122Z3 = this.f23413n;
        int i8 = 0;
        switch (this.f23412m) {
            case 0:
                String str = (String) obj6;
                C5130d0 c5130d0 = (C5130d0) interfaceC5122Z2;
                C3679c c3679c = (C3679c) obj5;
                InterfaceC5122Z interfaceC5122Z4 = this.f23414o;
                InterfaceC5122Z interfaceC5122Z5 = this.f23415p;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj4;
                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj3;
                InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) obj2;
                InterfaceC5122Z interfaceC5122Z6 = this.f23416q;
                InterfaceC5122Z interfaceC5122Z7 = this.f23417r;
                final InterfaceC5122Z interfaceC5122Z8 = this.f23418s;
                Context context = (Context) obj;
                AbstractC5444k.m9028h(context, "ctx");
                try {
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    C3057n0.m5402f(c3057n0, "auth", "oauth.webview_create", AbstractC1125G.m2226e0(new C0911j("host", AbstractC5944M.m9844e(str)), new C0911j("attempt", Integer.valueOf(c5130d0.m8389f() + 1))), 8);
                    c3057n0.m5420v("LoginWebView factory");
                    C5453t c5453t = new C5453t();
                    final WebView webView = new WebView(context);
                    interfaceC5122Z3.setValue(webView);
                    webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    webView.setFocusable(true);
                    webView.setFocusableInTouchMode(true);
                    webView.getSettings().setJavaScriptEnabled(true);
                    webView.getSettings().setDomStorageEnabled(true);
                    webView.getSettings().setAllowFileAccess(false);
                    webView.getSettings().setAllowContentAccess(false);
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.setAcceptCookie(true);
                    cookieManager.setAcceptThirdPartyCookies(webView, true);
                    webView.setWebChromeClient(new C5936I(c3679c, interfaceC5122Z4, interfaceC5122Z5));
                    try {
                        c5938j = new C5938J(c5453t, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5122Z6, interfaceC5122Z4, interfaceC5122Z5, interfaceC5122Z7, c3679c);
                        interfaceC5122Z = interfaceC5122Z4;
                        interfaceC5122Z5 = interfaceC5122Z5;
                    } catch (Throwable th) {
                        th = th;
                        interfaceC5122Z = interfaceC5122Z4;
                        interfaceC5122Z5 = interfaceC5122Z5;
                    }
                    try {
                        webView.setWebViewClient(c5938j);
                        if (c3679c.m6847i()) {
                            webView.addJavascriptInterface(new C5953Q0(webView, new C4785j(20, interfaceC5122Z6)), "MiruroTvEditor");
                            webView.setOnKeyListener(new View.OnKeyListener() { // from class: a5.F
                                @Override // android.view.View.OnKeyListener
                                public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                                    String str2;
                                    if (keyEvent.getAction() == 0) {
                                        Boolean bool = null;
                                        WebView webView2 = view instanceof WebView ? (WebView) view : null;
                                        Set set = AbstractC5944M.f23518a;
                                        InterfaceC5122Z interfaceC5122Z9 = interfaceC5122Z8;
                                        if (!((Boolean) interfaceC5122Z9.getValue()).booleanValue()) {
                                            if (i9 == 20) {
                                                str2 = "window.__miruroTvMoveFocus && window.__miruroTvMoveFocus(1);";
                                            } else if (i9 == 19) {
                                                str2 = "window.__miruroTvMoveFocus && window.__miruroTvMoveFocus(-1);";
                                            } else if (AbstractC5944M.f23518a.contains(Integer.valueOf(i9))) {
                                                str2 = "window.__miruroTvActivate && window.__miruroTvActivate();";
                                            }
                                            webView.evaluateJavascript(str2, new C3517h(webView2, 1, interfaceC5122Z9));
                                            return true;
                                        }
                                        switch (i9) {
                                            case 19:
                                            case 21:
                                                bool = Boolean.TRUE;
                                                break;
                                            case 20:
                                            case 22:
                                                bool = Boolean.FALSE;
                                                break;
                                        }
                                        if (bool != null && webView2 != null) {
                                            webView2.post(new RunnableC2755h(webView2, bool.booleanValue() ? 65 : 0, 1));
                                        }
                                        if (webView2 != null) {
                                            webView2.postDelayed(new RunnableC0045N(webView2, 20, interfaceC5122Z9), 80L);
                                        }
                                        if (bool != null) {
                                            return true;
                                        }
                                    }
                                    return false;
                                }
                            });
                        }
                        SharedPreferences sharedPreferences = C1447I.f5069f;
                        if (sharedPreferences != null && sharedPreferences.getBoolean("login_cookies_stale", false)) {
                            SharedPreferences sharedPreferences2 = C1447I.f5069f;
                            if (sharedPreferences2 == null) {
                                AbstractC5444k.m9032l("prefs");
                                throw null;
                            }
                            sharedPreferences2.edit().remove("login_cookies_stale").apply();
                            AbstractC5944M.m9845f();
                        }
                        webView.loadUrl(str);
                        AbstractC3007C0.m5299a(webView, "account-login");
                        c3057n0.m5415e("LoginWebView load requested host=".concat(AbstractC5944M.m9844e(str)));
                        if (!c3679c.m6847i()) {
                            return webView;
                        }
                        webView.post(new RunnableC2649v5(webView, 4));
                        return webView;
                    } catch (Throwable th2) {
                        th = th2;
                        Set set = AbstractC5944M.f23518a;
                        interfaceC5122Z.setValue(Boolean.FALSE);
                        interfaceC5122Z5.setValue(EnumC6018x.f23936r);
                        C3057n0 c3057n02 = C3057n0.f11008a;
                        C0911j c0911j = new C0911j("host", AbstractC5944M.m9844e(str));
                        C0911j c0911j2 = new C0911j("attempt", Integer.valueOf(c5130d0.m8389f() + 1));
                        C0911j c0911j3 = new C0911j("errorType", th.getClass().getSimpleName());
                        String message = th.getMessage();
                        if (message == null) {
                            message = "none";
                        }
                        C3057n0.m5402f(c3057n02, "auth", "oauth.webview_unavailable", AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, new C0911j("message", message)), 8);
                        AbstractC3046i.m5396d("System WebView unavailable; login disabled", th);
                        return new View(context);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC5122Z = interfaceC5122Z4;
                }
                break;
            default:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$settingsSection");
                AbstractC0203L.m501b(interfaceC0425y, "Show subtitles by default", new C6928a(new C3022S(27, interfaceC5122Z3), true, 717241512), 2);
                List list = AbstractC7277l1.f29576a;
                if (((Boolean) interfaceC5122Z3.getValue()).booleanValue()) {
                    AbstractC0203L.m501b(interfaceC0425y, "Also on dubbed audio", new C6928a(new C3022S(28, this.f23414o), true, 1980242307), 2);
                }
                C5136g0 c5136g0 = (C5136g0) obj6;
                AbstractC0203L.m501b(interfaceC0425y, "Preferred subtitle language", new C6928a(new C7306v0(this.f23415p, c5136g0, 17), true, -1554995873), 2);
                AbstractC0203L.m501b(interfaceC0425y, "Second choice subtitles", new C6928a(new C7306v0(this.f23416q, c5136g0, 18), true, -3341344), 2);
                AbstractC0203L.m501b(interfaceC0425y, "Caption appearance", new C6928a(new C7203G0((C5136g0) interfaceC5122Z2, i8), true, 1548313185), 2);
                AbstractC0203L.m501b(interfaceC0425y, "OpenSubtitles", new C6928a(new C3869c1(this.f23417r, this.f23418s, obj5, (InterfaceC5122Z) obj4, 11), true, -1194999582), 2);
                AbstractC0203L.m501b(interfaceC0425y, "Subtitle search language", new C6928a(new C7306v0((InterfaceC5122Z) obj3, c5136g0, 19), true, 356654947), 2);
                String str2 = (String) ((C5136g0) obj2).getValue();
                if (str2 != null) {
                    AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C3968w0(str2, 16), true, 1879519112), 3);
                }
                return C0900B.f3255a;
        }
    }

    public /* synthetic */ C5928E(String str, C5130d0 c5130d0, C3679c c3679c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6) {
        this.f23419t = str;
        this.f23420u = c5130d0;
        this.f23421v = c3679c;
        this.f23413n = interfaceC5122Z;
        this.f23414o = interfaceC5122Z2;
        this.f23415p = interfaceC5122Z3;
        this.f23422w = interfaceC5042c;
        this.f23423x = interfaceC5042c2;
        this.f23424y = interfaceC5042c3;
        this.f23416q = interfaceC5122Z4;
        this.f23417r = interfaceC5122Z5;
        this.f23418s = interfaceC5122Z6;
    }
}

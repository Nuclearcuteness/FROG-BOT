package p300i5;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p091K4.C2657w;
import p109M4.AbstractC3007C0;
import p109M4.AbstractC3046i;
import p109M4.C3057n0;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p175U4.C4787l;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p239b5.C6371W;
import p248c5.C6554s;
import p261e0.AbstractC6929b;
import p264e5.C6971Q;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: i5.U0 */
/* loaded from: classes3.dex */
public final class C7987U0 implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f33418A;

    /* renamed from: B */
    public final /* synthetic */ boolean f33419B;

    /* renamed from: C */
    public final /* synthetic */ AtomicLong f33420C;

    /* renamed from: D */
    public final /* synthetic */ C5132e0 f33421D;

    /* renamed from: E */
    public final /* synthetic */ C5136g0 f33422E;

    /* renamed from: F */
    public final /* synthetic */ C5128c0 f33423F;

    /* renamed from: G */
    public final /* synthetic */ C7935O1 f33424G;

    /* renamed from: H */
    public final /* synthetic */ InterfaceC5122Z f33425H;

    /* renamed from: I */
    public final /* synthetic */ InterfaceC5122Z f33426I;

    /* renamed from: J */
    public final /* synthetic */ InterfaceC5122Z f33427J;

    /* renamed from: K */
    public final /* synthetic */ LinkedHashMap f33428K;

    /* renamed from: L */
    public final /* synthetic */ C7961R1 f33429L;

    /* renamed from: M */
    public final /* synthetic */ C7916M1 f33430M;

    /* renamed from: N */
    public final /* synthetic */ String f33431N;

    /* renamed from: O */
    public final /* synthetic */ C5136g0 f33432O;

    /* renamed from: P */
    public final /* synthetic */ C7944P1 f33433P;

    /* renamed from: Q */
    public final /* synthetic */ C5136g0 f33434Q;

    /* renamed from: R */
    public final /* synthetic */ InterfaceC5040a f33435R;

    /* renamed from: S */
    public final /* synthetic */ InterfaceC5122Z f33436S;

    /* renamed from: T */
    public final /* synthetic */ InterfaceC5122Z f33437T;

    /* renamed from: U */
    public final /* synthetic */ InterfaceC5122Z f33438U;

    /* renamed from: m */
    public final /* synthetic */ C3679c f33439m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f33440n;

    /* renamed from: o */
    public final /* synthetic */ C5136g0 f33441o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f33442p;

    /* renamed from: q */
    public final /* synthetic */ Handler f33443q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f33444r;

    /* renamed from: s */
    public final /* synthetic */ C5132e0 f33445s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f33446t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f33447u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f33448v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f33449w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f33450x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f33451y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f33452z;

    public C7987U0(C3679c c3679c, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5136g0 c5136g02, Handler handler, InterfaceC5122Z interfaceC5122Z2, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d0, C5136g0 c5136g03, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, boolean z8, AtomicLong atomicLong, C5132e0 c5132e02, C5136g0 c5136g04, C5128c0 c5128c0, C7935O1 c7935o1, InterfaceC5122Z interfaceC5122Z9, InterfaceC5122Z interfaceC5122Z10, InterfaceC5122Z interfaceC5122Z11, LinkedHashMap linkedHashMap, C7961R1 c7961r1, C7916M1 c7916m1, String str, C5136g0 c5136g05, C7944P1 c7944p1, C5136g0 c5136g06, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z12, InterfaceC5122Z interfaceC5122Z13, InterfaceC5122Z interfaceC5122Z14) {
        this.f33439m = c3679c;
        this.f33440n = interfaceC5122Z;
        this.f33441o = c5136g0;
        this.f33442p = c5136g02;
        this.f33443q = handler;
        this.f33444r = interfaceC5122Z2;
        this.f33445s = c5132e0;
        this.f33446t = interfaceC5122Z3;
        this.f33447u = c5130d0;
        this.f33448v = c5136g03;
        this.f33449w = interfaceC5122Z4;
        this.f33450x = interfaceC5122Z5;
        this.f33451y = interfaceC5122Z6;
        this.f33452z = interfaceC5122Z7;
        this.f33418A = interfaceC5122Z8;
        this.f33419B = z8;
        this.f33420C = atomicLong;
        this.f33421D = c5132e02;
        this.f33422E = c5136g04;
        this.f33423F = c5128c0;
        this.f33424G = c7935o1;
        this.f33425H = interfaceC5122Z9;
        this.f33426I = interfaceC5122Z10;
        this.f33427J = interfaceC5122Z11;
        this.f33428K = linkedHashMap;
        this.f33429L = c7961r1;
        this.f33430M = c7916m1;
        this.f33431N = str;
        this.f33432O = c5136g05;
        this.f33433P = c7944p1;
        this.f33434Q = c5136g06;
        this.f33435R = interfaceC5040a;
        this.f33436S = interfaceC5122Z12;
        this.f33437T = interfaceC5122Z13;
        this.f33438U = interfaceC5122Z14;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-1982596014);
            C5136g0 c5136g0 = this.f33434Q;
            if (((Boolean) c5136g0.getValue()).booleanValue()) {
                AbstractC8164m3.m13776b(AbstractC6929b.m12224b(-508004449, new C7960R0(c5136g0, this.f33435R), c5155q), c5155q, 6);
            }
            c5155q.m8536q(false);
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q.m8506Y(-1224400529);
            final C3679c c3679c = this.f33439m;
            boolean m8520g = c5155q.m8520g(c3679c);
            final InterfaceC5122Z interfaceC5122Z = this.f33440n;
            boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(this.f33441o);
            final C5136g0 c5136g02 = this.f33442p;
            boolean m8520g3 = m8520g2 | c5155q.m8520g(c5136g02) | c5155q.m8524i(this.f33443q);
            final InterfaceC5122Z interfaceC5122Z2 = this.f33444r;
            boolean m8520g4 = m8520g3 | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(this.f33445s);
            final InterfaceC5122Z interfaceC5122Z3 = this.f33446t;
            boolean m8520g5 = m8520g4 | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8520g(this.f33447u) | c5155q.m8520g(this.f33448v);
            final InterfaceC5122Z interfaceC5122Z4 = this.f33449w;
            boolean m8520g6 = m8520g5 | c5155q.m8520g(interfaceC5122Z4);
            final InterfaceC5122Z interfaceC5122Z5 = this.f33450x;
            boolean m8520g7 = m8520g6 | c5155q.m8520g(interfaceC5122Z5);
            final InterfaceC5122Z interfaceC5122Z6 = this.f33451y;
            boolean m8520g8 = m8520g7 | c5155q.m8520g(interfaceC5122Z6);
            final InterfaceC5122Z interfaceC5122Z7 = this.f33452z;
            boolean m8520g9 = m8520g8 | c5155q.m8520g(interfaceC5122Z7);
            final InterfaceC5122Z interfaceC5122Z8 = this.f33418A;
            boolean m8520g10 = m8520g9 | c5155q.m8520g(interfaceC5122Z8);
            boolean z8 = this.f33419B;
            boolean m8524i = c5155q.m8524i(this.f33420C) | m8520g10 | c5155q.m8522h(z8) | c5155q.m8520g(this.f33421D) | c5155q.m8520g(this.f33422E) | c5155q.m8520g(this.f33423F);
            C7935O1 c7935o1 = this.f33424G;
            boolean m8524i2 = m8524i | c5155q.m8524i(c7935o1);
            final InterfaceC5122Z interfaceC5122Z9 = this.f33425H;
            boolean m8520g11 = m8524i2 | c5155q.m8520g(interfaceC5122Z9);
            final InterfaceC5122Z interfaceC5122Z10 = this.f33426I;
            boolean m8520g12 = m8520g11 | c5155q.m8520g(interfaceC5122Z10) | c5155q.m8520g(this.f33427J);
            final LinkedHashMap linkedHashMap = this.f33428K;
            boolean m8524i3 = m8520g12 | c5155q.m8524i(linkedHashMap);
            C7961R1 c7961r1 = this.f33429L;
            boolean m8524i4 = m8524i3 | c5155q.m8524i(c7961r1) | c5155q.m8524i(this.f33430M);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8524i4 || m8497O == c5112u) {
                final InterfaceC5122Z interfaceC5122Z11 = this.f33427J;
                final Handler handler = this.f33443q;
                final C5136g0 c5136g03 = this.f33441o;
                final C5132e0 c5132e0 = this.f33445s;
                final InterfaceC5122Z interfaceC5122Z12 = this.f33436S;
                final C5130d0 c5130d0 = this.f33447u;
                final C5136g0 c5136g04 = this.f33448v;
                final boolean z9 = this.f33419B;
                final C7961R1 c7961r12 = this.f33429L;
                final C7916M1 c7916m1 = this.f33430M;
                final AtomicLong atomicLong = this.f33420C;
                final C7935O1 c7935o12 = this.f33424G;
                final C5132e0 c5132e02 = this.f33421D;
                final C5136g0 c5136g05 = this.f33422E;
                final C5128c0 c5128c0 = this.f33423F;
                final InterfaceC5122Z interfaceC5122Z13 = this.f33437T;
                final InterfaceC5122Z interfaceC5122Z14 = this.f33438U;
                InterfaceC5042c interfaceC5042c = new InterfaceC5042c() { // from class: i5.M0
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj3) {
                        Context context;
                        C3057n0 c3057n0;
                        C7978T0 c7978t0;
                        boolean z10;
                        C3679c c3679c2 = C3679c.this;
                        Handler handler2 = handler;
                        InterfaceC5122Z interfaceC5122Z15 = interfaceC5122Z;
                        C5136g0 c5136g06 = c5136g03;
                        C5136g0 c5136g07 = c5136g02;
                        InterfaceC5122Z interfaceC5122Z16 = interfaceC5122Z2;
                        C5132e0 c5132e03 = c5132e0;
                        InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z3;
                        InterfaceC5122Z interfaceC5122Z18 = interfaceC5122Z12;
                        C5130d0 c5130d02 = c5130d0;
                        C5136g0 c5136g08 = c5136g04;
                        InterfaceC5122Z interfaceC5122Z19 = interfaceC5122Z4;
                        InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z5;
                        InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z6;
                        InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z7;
                        InterfaceC5122Z interfaceC5122Z23 = interfaceC5122Z8;
                        C7961R1 c7961r13 = c7961r12;
                        C7916M1 c7916m12 = c7916m1;
                        AtomicLong atomicLong2 = atomicLong;
                        C7935O1 c7935o13 = c7935o12;
                        C5132e0 c5132e04 = c5132e02;
                        C5136g0 c5136g09 = c5136g05;
                        C5128c0 c5128c02 = c5128c0;
                        InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z9;
                        InterfaceC5122Z interfaceC5122Z25 = interfaceC5122Z10;
                        InterfaceC5122Z interfaceC5122Z26 = interfaceC5122Z11;
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        InterfaceC5122Z interfaceC5122Z27 = interfaceC5122Z13;
                        InterfaceC5122Z interfaceC5122Z28 = interfaceC5122Z14;
                        Context context2 = (Context) obj3;
                        AbstractC5444k.m9028h(context2, "ctx");
                        try {
                            c3057n0 = C3057n0.f11008a;
                            c3057n0.m5415e("EmbedWebView factory create WebView");
                            c3057n0.m5420v("EmbedWebView factory");
                            try {
                                c7978t0 = new C7978T0(context2, c3679c2, handler2, interfaceC5122Z15, c5136g06, c5136g07, interfaceC5122Z16, c5132e03, interfaceC5122Z17, interfaceC5122Z18, c5130d02, c5136g08, interfaceC5122Z19, interfaceC5122Z20, interfaceC5122Z21, interfaceC5122Z22, interfaceC5122Z23);
                                context = context2;
                            } catch (Throwable th) {
                                th = th;
                                context = context2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            context = context2;
                        }
                        try {
                            c7978t0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                            c7978t0.setBackgroundColor(-16777216);
                            boolean m6847i = c3679c2.m6847i();
                            boolean z11 = z9;
                            c7978t0.setFocusable(!m6847i || z11);
                            if (c3679c2.m6847i() && !z11) {
                                z10 = false;
                                c7978t0.setFocusableInTouchMode(z10);
                                WebSettings settings = c7978t0.getSettings();
                                settings.setJavaScriptEnabled(true);
                                settings.setDomStorageEnabled(true);
                                settings.setMediaPlaybackRequiresUserGesture(false);
                                settings.setLoadWithOverviewMode(true);
                                settings.setUseWideViewPort(true);
                                settings.setMixedContentMode(0);
                                settings.setAllowFileAccess(false);
                                settings.setAllowContentAccess(false);
                                settings.setSupportMultipleWindows(true);
                                settings.setJavaScriptCanOpenWindowsAutomatically(false);
                                String userAgentString = settings.getUserAgentString();
                                AbstractC5444k.m9027g(userAgentString, "getUserAgentString(...)");
                                settings.setUserAgentString(AbstractC7056w.m12388F0(userAgentString, "; wv", "", false));
                                c7978t0.addJavascriptInterface(new C7923M8(new C7905L0(atomicLong2, handler2, c7935o13, c5132e04, c5132e03, c5136g08, c5136g09, c5128c02, interfaceC5122Z24), new C6971Q(handler2, 10, interfaceC5122Z25), new C6554s(handler2, 11, interfaceC5122Z26), new C4787l(handler2, linkedHashMap2, c5136g06, c5136g07, interfaceC5122Z27, 6), new C2657w(handler2, c7935o13, interfaceC5122Z28, c5132e04, 11)), "AniliProgress");
                                c7978t0.setWebViewClient(c7961r13);
                                c7978t0.setWebChromeClient(c7916m12);
                                AbstractC7979T1.m13644x(c7978t0);
                                interfaceC5122Z27.setValue(c7978t0);
                                AbstractC3007C0.m5299a(c7978t0, "embed-player");
                                String userAgentString2 = c7978t0.getSettings().getUserAgentString();
                                AbstractC5444k.m9027g(userAgentString2, "getUserAgentString(...)");
                                c3057n0.m5415e("EmbedWebView factory complete userAgent=".concat(AbstractC7049p.m12332D1(100, userAgentString2)));
                                return c7978t0;
                            }
                            z10 = true;
                            c7978t0.setFocusableInTouchMode(z10);
                            WebSettings settings2 = c7978t0.getSettings();
                            settings2.setJavaScriptEnabled(true);
                            settings2.setDomStorageEnabled(true);
                            settings2.setMediaPlaybackRequiresUserGesture(false);
                            settings2.setLoadWithOverviewMode(true);
                            settings2.setUseWideViewPort(true);
                            settings2.setMixedContentMode(0);
                            settings2.setAllowFileAccess(false);
                            settings2.setAllowContentAccess(false);
                            settings2.setSupportMultipleWindows(true);
                            settings2.setJavaScriptCanOpenWindowsAutomatically(false);
                            String userAgentString3 = settings2.getUserAgentString();
                            AbstractC5444k.m9027g(userAgentString3, "getUserAgentString(...)");
                            settings2.setUserAgentString(AbstractC7056w.m12388F0(userAgentString3, "; wv", "", false));
                            c7978t0.addJavascriptInterface(new C7923M8(new C7905L0(atomicLong2, handler2, c7935o13, c5132e04, c5132e03, c5136g08, c5136g09, c5128c02, interfaceC5122Z24), new C6971Q(handler2, 10, interfaceC5122Z25), new C6554s(handler2, 11, interfaceC5122Z26), new C4787l(handler2, linkedHashMap2, c5136g06, c5136g07, interfaceC5122Z27, 6), new C2657w(handler2, c7935o13, interfaceC5122Z28, c5132e04, 11)), "AniliProgress");
                            c7978t0.setWebViewClient(c7961r13);
                            c7978t0.setWebChromeClient(c7916m12);
                            AbstractC7979T1.m13644x(c7978t0);
                            interfaceC5122Z27.setValue(c7978t0);
                            AbstractC3007C0.m5299a(c7978t0, "embed-player");
                            String userAgentString22 = c7978t0.getSettings().getUserAgentString();
                            AbstractC5444k.m9027g(userAgentString22, "getUserAgentString(...)");
                            c3057n0.m5415e("EmbedWebView factory complete userAgent=".concat(AbstractC7049p.m12332D1(100, userAgentString22)));
                            return c7978t0;
                        } catch (Throwable th3) {
                            th = th3;
                            AbstractC3046i.m5396d("System WebView unavailable; embed player disabled", th);
                            View view = new View(context);
                            view.setBackgroundColor(-16777216);
                            return view;
                        }
                    }
                };
                c5155q.m8525i0(interfaceC5042c);
                m8497O = interfaceC5042c;
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O;
            Object m507h = AbstractC0203L.m507h(5004770, c5155q, false);
            if (m507h == c5112u) {
                m507h = new C6371W(26, this.f33437T);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m507h;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1224400529);
            boolean m8524i5 = c5155q.m8524i(c7961r1) | c5155q.m8522h(z8) | c5155q.m8520g(c3679c) | c5155q.m8520g(this.f33431N) | c5155q.m8524i(c7935o1);
            final C5136g0 c5136g06 = this.f33432O;
            boolean m8520g13 = m8524i5 | c5155q.m8520g(c5136g06) | c5155q.m8524i(this.f33433P);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g13 || m8497O2 == c5112u) {
                final String str = this.f33431N;
                final C7935O1 c7935o13 = this.f33424G;
                final boolean z10 = this.f33419B;
                final C7961R1 c7961r13 = this.f33429L;
                final C7944P1 c7944p1 = this.f33433P;
                InterfaceC5042c interfaceC5042c4 = new InterfaceC5042c() { // from class: i5.N0
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj3) {
                        Object m7903z;
                        String str2;
                        Object m7903z2;
                        String str3;
                        Object m7903z3;
                        C3679c c3679c2 = C3679c.this;
                        boolean z11 = z10;
                        C7961R1 c7961r14 = c7961r13;
                        String str4 = str;
                        C7935O1 c7935o14 = c7935o13;
                        C7944P1 c7944p12 = c7944p1;
                        C5136g0 c5136g07 = c5136g06;
                        View view = (View) obj3;
                        AbstractC5444k.m9028h(view, "view");
                        String str5 = null;
                        WebView webView = view instanceof WebView ? (WebView) view : null;
                        if (webView != null) {
                            webView.setFocusable(!c3679c2.m6847i() || z11);
                            webView.setFocusableInTouchMode(!c3679c2.m6847i() || z11);
                            if (c3679c2.m6847i() && !z11) {
                                webView.clearFocus();
                            }
                            webView.setWebViewClient(c7961r14);
                            HashMap hashMap = new HashMap(2);
                            if (str4 != null) {
                                String str6 = !AbstractC7049p.m12354c1(str4) ? str4 : null;
                                if (str6 != null) {
                                    hashMap.put("Referer", str6);
                                }
                            }
                            String str7 = c7935o14.f33119a;
                            Set set = AbstractC7979T1.f33363a;
                            if (!AbstractC5444k.m9023c(str7, (String) c5136g07.getValue())) {
                                c7935o14.f33119a = (String) c5136g07.getValue();
                                c7944p12.f33168a = false;
                                AbstractC0165m.m381D("EmbedWebView loadUrl host=", AbstractC7979T1.m13643w((String) c5136g07.getValue()), " headers=", AbstractC1147p.m2306R0(hashMap.keySet(), null, null, null, 0, null, null, 63), C3057n0.f11008a);
                                try {
                                    m7903z = Uri.parse((String) c5136g07.getValue()).getHost();
                                } catch (Throwable th) {
                                    m7903z = AbstractC4759u.m7903z(th);
                                }
                                if (m7903z instanceof C0913l) {
                                    m7903z = null;
                                }
                                String str8 = (String) m7903z;
                                if (str8 != null) {
                                    String lowerCase = str8.toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                                    str2 = AbstractC7049p.m12363l1(lowerCase, "www.");
                                } else {
                                    str2 = null;
                                }
                                try {
                                    m7903z2 = Uri.parse(str4).getHost();
                                } catch (Throwable th2) {
                                    m7903z2 = AbstractC4759u.m7903z(th2);
                                }
                                if (m7903z2 instanceof C0913l) {
                                    m7903z2 = null;
                                }
                                String str9 = (String) m7903z2;
                                if (str9 != null) {
                                    String lowerCase2 = str9.toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                                    str3 = AbstractC7049p.m12363l1(lowerCase2, "www.");
                                } else {
                                    str3 = null;
                                }
                                boolean z12 = AbstractC5444k.m9023c(str2, "ok.ru") && AbstractC5444k.m9023c(str3, "allanime.day");
                                String str10 = (String) c5136g07.getValue();
                                AbstractC5444k.m9028h(str10, "<this>");
                                try {
                                    m7903z3 = new URI(str10).getHost();
                                } catch (Throwable th3) {
                                    m7903z3 = AbstractC4759u.m7903z(th3);
                                }
                                if (m7903z3 instanceof C0913l) {
                                    m7903z3 = null;
                                }
                                String str11 = (String) m7903z3;
                                if (str11 != null) {
                                    String lowerCase3 = str11.toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                                    str5 = AbstractC7049p.m12363l1(lowerCase3, "www.");
                                }
                                boolean z13 = AbstractC5444k.m9023c(str5, "abyssplayer.com") || (str5 != null && AbstractC7056w.m12383A0(str5, ".abyssplayer.com", false));
                                String str12 = (String) c5136g07.getValue();
                                AbstractC5444k.m9028h(str12, "<this>");
                                String m13618G = AbstractC7979T1.m13618G(str12);
                                String m13618G2 = AbstractC7979T1.m13618G(str4);
                                boolean z14 = (AbstractC5444k.m9023c(m13618G2, "thedaddy.li") || (m13618G2 != null && AbstractC7056w.m12383A0(m13618G2, ".thedaddy.li", false))) && AbstractC1147p.m2294F0(AbstractC1130L.m2244W("dembed.st", "optimserve.shop"), m13618G);
                                if (z12 || z13 || z14) {
                                    AbstractC0165m.m381D("EmbedWebView using iframe shell host=", AbstractC7979T1.m13643w((String) c5136g07.getValue()), " reason=", z14 ? "daddy-embed-required" : z13 ? "abyss-top-level-redirect" : "allanime-okru", C3057n0.f11008a);
                                    if (str4 == null) {
                                        str4 = (String) c5136g07.getValue();
                                    }
                                    String str13 = (String) c5136g07.getValue();
                                    AbstractC5444k.m9028h(str13, "url");
                                    webView.loadDataWithBaseURL(str4, AbstractC5147m.m8443n("<!doctype html><html><head><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"></head><body style=\"margin:0;background:#000;overflow:hidden\"><iframe src=\"", AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str13, "&", "&amp;", false), "\"", "&quot;", false), "<", "&lt;", false), ">", "&gt;", false), "\" allow=\"autoplay; fullscreen; encrypted-media; picture-in-picture\" allowfullscreen referrerpolicy=\"no-referrer-when-downgrade\" style=\"position:fixed;inset:0;width:100%;height:100%;border:0\"></iframe></body></html>"), "text/html", "UTF-8", null);
                                } else {
                                    webView.loadUrl((String) c5136g07.getValue(), hashMap);
                                }
                            }
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(interfaceC5042c4);
                m8497O2 = interfaceC5042c4;
            }
            c5155q.m8536q(false);
            AbstractC6102a.m10280a(interfaceC5042c2, fillElement, interfaceC5042c3, (InterfaceC5042c) m8497O2, c5155q, 3120, 4);
        }
        return C0900B.f3255a;
    }
}

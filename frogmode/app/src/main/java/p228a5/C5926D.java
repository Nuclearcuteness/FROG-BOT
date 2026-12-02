package p228a5;

import android.net.Uri;
import android.os.SystemClock;
import android.webkit.CookieManager;
import android.webkit.WebView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p091K4.AbstractC2194O4;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;

/* renamed from: a5.D */
/* loaded from: classes3.dex */
public final class C5926D extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f23396A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f23397B;

    /* renamed from: q */
    public long f23398q;

    /* renamed from: r */
    public String f23399r;

    /* renamed from: s */
    public WebView f23400s;

    /* renamed from: t */
    public int f23401t;

    /* renamed from: u */
    public int f23402u;

    /* renamed from: v */
    public final /* synthetic */ String f23403v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f23404w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f23405x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f23406y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f23407z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5926D(String str, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23403v = str;
        this.f23404w = interfaceC5122Z;
        this.f23405x = interfaceC5122Z2;
        this.f23406y = interfaceC5122Z3;
        this.f23407z = interfaceC5122Z4;
        this.f23396A = interfaceC5122Z5;
        this.f23397B = interfaceC5122Z6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C5926D) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5926D(this.f23403v, this.f23404w, this.f23405x, this.f23406y, this.f23407z, this.f23396A, this.f23397B, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x0126, code lost:
    
        r4 = p228a5.EnumC6016w.f23923n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004e, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(3000, r1) == r5) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00c0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0088 -> B:30:0x003e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00b4 -> B:6:0x00ba). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        long j8;
        int i8;
        Object m13309t;
        String str2;
        int i9;
        WebView webView;
        JSONObject jSONObject;
        long j9;
        char c6;
        EnumC6016w enumC6016w;
        EnumC6016w enumC6016w2;
        Object m7903z;
        Object m7903z2;
        boolean z8;
        Iterator it;
        String obj2;
        C5926D c5926d = this;
        int i10 = 2;
        boolean z9 = false;
        z9 = false;
        z9 = false;
        int i11 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i12 = c5926d.f23402u;
        WebView webView2 = null;
        if (i12 == 0) {
            AbstractC4759u.m7881Y(obj);
            str = "none";
            j8 = 0;
            i8 = 0;
            c5926d.f23399r = str;
            c5926d.f23400s = webView2;
            c5926d.f23398q = j8;
            c5926d.f23401t = i8;
            c5926d.f23402u = i11;
        } else if (i12 == 1) {
            int i13 = c5926d.f23401t;
            j8 = c5926d.f23398q;
            String str3 = c5926d.f23399r;
            AbstractC4759u.m7881Y(obj);
            i8 = i13;
            str = str3;
            InterfaceC5122Z interfaceC5122Z = c5926d.f23404w;
            Set set = AbstractC5944M.f23518a;
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue() || ((EnumC6018x) c5926d.f23405x.getValue()) != null) {
                c5926d = this;
                i10 = 2;
                z9 = false;
                i11 = 1;
                webView2 = null;
                c5926d.f23399r = str;
                c5926d.f23400s = webView2;
                c5926d.f23398q = j8;
                c5926d.f23401t = i8;
                c5926d.f23402u = i11;
            } else {
                WebView webView3 = (WebView) c5926d.f23406y.getValue();
                if (webView3 == null || !webView3.isAttachedToWindow()) {
                    webView3 = webView2;
                }
                if (webView3 != null) {
                    c5926d.f23399r = str;
                    c5926d.f23400s = webView3;
                    c5926d.f23398q = j8;
                    c5926d.f23401t = i8;
                    c5926d.f23402u = i10;
                    C7691l c7691l = new C7691l(i11, AbstractC4759u.m7870L(c5926d));
                    c7691l.m13310u();
                    webView3.evaluateJavascript("\n(function(){\n  try {\n    var token = document.querySelector(\n      'input[name=\"cf-turnstile-response\"],input[id^=\"cf-chl-widget\"][id$=\"_response\"]'\n    );\n    return {\n      title: document.title || '',\n      tokenPresent: !!token,\n      tokenChars: token ? (token.value || '').length : 0,\n      scaffold: !!document.querySelector(\n        '#challenge-form,#challenge-stage,#challenge-running,#challenge-error-text,' +\n        'iframe[src*=\"challenges.cloudflare.com\"]'\n      )\n    };\n  } catch (e) {\n    return { title: '', tokenPresent: false, tokenChars: 0, scaffold: false };\n  }\n})()\n", new C5942L(c7691l, z9 ? 1 : 0));
                    m13309t = c7691l.m13309t();
                    EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                    if (m13309t != enumC2975a) {
                        WebView webView4 = webView3;
                        str2 = str;
                        i9 = i8;
                        webView = webView4;
                        jSONObject = (JSONObject) m13309t;
                        if (jSONObject == null) {
                        }
                        enumC6016w2 = EnumC6016w.f23923n;
                        InterfaceC5122Z interfaceC5122Z2 = c5926d.f23407z;
                        if (enumC6016w == enumC6016w2) {
                        }
                        if (j8 != j9) {
                        }
                        z9 = false;
                        i11 = 1;
                        webView2 = null;
                        c5926d.f23399r = str;
                        c5926d.f23400s = webView2;
                        c5926d.f23398q = j8;
                        c5926d.f23401t = i8;
                        c5926d.f23402u = i11;
                    }
                    return enumC2975a;
                }
                j8 = 0;
                c5926d.f23399r = str;
                c5926d.f23400s = webView2;
                c5926d.f23398q = j8;
                c5926d.f23401t = i8;
                c5926d.f23402u = i11;
            }
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i9 = c5926d.f23401t;
            j8 = c5926d.f23398q;
            webView = c5926d.f23400s;
            str2 = c5926d.f23399r;
            AbstractC4759u.m7881Y(obj);
            m13309t = obj;
            jSONObject = (JSONObject) m13309t;
            if (jSONObject == null) {
                String optString = jSONObject.optString("title");
                boolean optBoolean = jSONObject.optBoolean("tokenPresent");
                j9 = 0;
                int optInt = jSONObject.optInt("tokenChars");
                boolean optBoolean2 = jSONObject.optBoolean("scaffold");
                Set set2 = AbstractC5944M.f23518a;
                List list = AbstractC2194O4.f7997a;
                if (optString != null && (obj2 = AbstractC7049p.m12333E1(optString).toString()) != null) {
                    String lowerCase = obj2.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    if (lowerCase.length() != 0) {
                        List list2 = AbstractC2194O4.f7997a;
                        c6 = 1;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (AbstractC7049p.m12340O0(lowerCase, (CharSequence) it2.next(), z9)) {
                                    break;
                                }
                            }
                        }
                        enumC6016w = (optBoolean || optInt <= 0) ? !optBoolean ? optBoolean2 ? EnumC6016w.f23923n : EnumC6016w.f23922m : EnumC6016w.f23924o : EnumC6016w.f23925p;
                    }
                }
                c6 = 1;
                if (optBoolean) {
                }
            } else {
                j9 = 0;
                c6 = 1;
                enumC6016w = EnumC6016w.f23922m;
            }
            enumC6016w2 = EnumC6016w.f23923n;
            InterfaceC5122Z interfaceC5122Z22 = c5926d.f23407z;
            if (enumC6016w == enumC6016w2 && enumC6016w != EnumC6016w.f23924o) {
                if (j8 != j9) {
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    C0911j c0911j = new C0911j("kind", str2);
                    C0911j c0911j2 = new C0911j("heldMs", new Long(SystemClock.elapsedRealtime() - j8));
                    C0911j[] c0911jArr = new C0911j[i10];
                    c0911jArr[0] = c0911j;
                    c0911jArr[c6] = c0911j2;
                    C3057n0.m5402f(c3057n0, "auth", "oauth.challenge_cleared", AbstractC1125G.m2226e0(c0911jArr), 8);
                }
                AbstractC5944M.m9843d(interfaceC5122Z22, false);
                i8 = i9;
                str = str2;
                j8 = j9;
            } else if (j8 != j9) {
                j8 = SystemClock.elapsedRealtime();
                String lowerCase2 = enumC6016w.name().toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                C3057n0 c3057n02 = C3057n0.f11008a;
                String url = webView.getUrl();
                if (url == null) {
                    url = c5926d.f23403v;
                }
                C0911j c0911j3 = new C0911j("host", AbstractC5944M.m9844e(url));
                C0911j c0911j4 = new C0911j("kind", lowerCase2);
                C0911j[] c0911jArr2 = new C0911j[i10];
                c0911jArr2[0] = c0911j3;
                c0911jArr2[c6] = c0911j4;
                C3057n0.m5402f(c3057n02, "auth", "oauth.challenge_detected", AbstractC1125G.m2226e0(c0911jArr2), 8);
                i8 = i9;
                str = lowerCase2;
            } else {
                long elapsedRealtime = SystemClock.elapsedRealtime() - j8;
                Set set3 = AbstractC5944M.f23518a;
                if (((C5973a1) c5926d.f23396A.getValue()) == null && !((Boolean) c5926d.f23397B.getValue()).booleanValue()) {
                    if (i9 == 0 && elapsedRealtime >= 15000) {
                        C3057n0 c3057n03 = C3057n0.f11008a;
                        C0911j c0911j5 = new C0911j("kind", str2);
                        C0911j c0911j6 = new C0911j("heldMs", new Long(elapsedRealtime));
                        C0911j[] c0911jArr3 = new C0911j[2];
                        c0911jArr3[0] = c0911j5;
                        c0911jArr3[c6] = c0911j6;
                        C3057n0.m5402f(c3057n03, "auth", "oauth.challenge_purge_reloaded", AbstractC1125G.m2226e0(c0911jArr3), 8);
                        String url2 = webView.getUrl();
                        if (url2 != null) {
                            try {
                            } catch (Throwable th) {
                                m7903z = AbstractC4759u.m7903z(th);
                            }
                            m7903z = Uri.parse(url2).getHost();
                            if (m7903z instanceof C0913l) {
                                m7903z = null;
                            }
                            String str4 = (String) m7903z;
                            if (str4 != null) {
                                CookieManager cookieManager = CookieManager.getInstance();
                                String m8443n = AbstractC5147m.m8443n("https://", str4, "/");
                                try {
                                } catch (Throwable th2) {
                                    m7903z2 = AbstractC4759u.m7903z(th2);
                                }
                                m7903z2 = cookieManager.getCookie(m8443n);
                                if (m7903z2 instanceof C0913l) {
                                    m7903z2 = null;
                                }
                                String str5 = (String) m7903z2;
                                if (str5 != null) {
                                    int i14 = 0;
                                    for (String str6 : AbstractC7049p.m12369r1(str5, new char[]{';'}, 0, 6)) {
                                        String obj3 = AbstractC7049p.m12333E1(AbstractC7049p.m12376y1('=', str6, str6)).toString();
                                        if (obj3.length() > 0) {
                                            String lowerCase3 = AbstractC7049p.m12333E1(obj3).toString().toLowerCase(Locale.ROOT);
                                            AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                                            if (lowerCase3.equals("cf_clearance") || lowerCase3.equals("__cf_bm") || lowerCase3.equals("__cfruid") || AbstractC7056w.m12391I0(lowerCase3, "cf_chl", false) || AbstractC7056w.m12391I0(lowerCase3, "cf_use_obsolete", false)) {
                                                Iterator it3 = AbstractC5944M.m9847h(str4).iterator();
                                                while (it3.hasNext()) {
                                                    String str7 = (String) it3.next();
                                                    try {
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append(obj3);
                                                        it = it3;
                                                        try {
                                                            sb.append("=; Path=/; Max-Age=0");
                                                            sb.append(str7);
                                                            cookieManager.setCookie(m8443n, sb.toString());
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            AbstractC4759u.m7903z(th);
                                                            it3 = it;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        it = it3;
                                                    }
                                                    it3 = it;
                                                }
                                                i14++;
                                            }
                                        }
                                    }
                                    if (i14 > 0) {
                                        try {
                                        } catch (Throwable th5) {
                                            AbstractC4759u.m7903z(th5);
                                        }
                                        cookieManager.flush();
                                        z8 = false;
                                        C3057n0.m5402f(C3057n0.f11008a, "auth", "oauth.challenge_cookies_purged", AbstractC1125G.m2226e0(new C0911j("host", str4), new C0911j("count", Integer.valueOf(i14))), 8);
                                        AbstractC5944M.m9843d(interfaceC5122Z22, z8);
                                        webView.reload();
                                        c5926d = this;
                                        str = str2;
                                        j8 = j9;
                                        i10 = 2;
                                        z9 = false;
                                        i11 = 1;
                                        webView2 = null;
                                        i8 = 1;
                                        c5926d.f23399r = str;
                                        c5926d.f23400s = webView2;
                                        c5926d.f23398q = j8;
                                        c5926d.f23401t = i8;
                                        c5926d.f23402u = i11;
                                    }
                                }
                            }
                        }
                        z8 = false;
                        AbstractC5944M.m9843d(interfaceC5122Z22, z8);
                        webView.reload();
                        c5926d = this;
                        str = str2;
                        j8 = j9;
                        i10 = 2;
                        z9 = false;
                        i11 = 1;
                        webView2 = null;
                        i8 = 1;
                        c5926d.f23399r = str;
                        c5926d.f23400s = webView2;
                        c5926d.f23398q = j8;
                        c5926d.f23401t = i8;
                        c5926d.f23402u = i11;
                    } else if (i9 != 0 && elapsedRealtime >= 15000 && !((Boolean) interfaceC5122Z22.getValue()).booleanValue()) {
                        C3057n0.m5402f(C3057n0.f11008a, "auth", "oauth.challenge_stuck", AbstractC1125G.m2226e0(new C0911j("kind", str2), new C0911j("heldMs", new Long(elapsedRealtime))), 8);
                        interfaceC5122Z22.setValue(Boolean.TRUE);
                        c5926d = this;
                        i8 = i9;
                        str = str2;
                        i10 = 2;
                    }
                }
                c5926d = this;
                i8 = i9;
                str = str2;
                i10 = 2;
            }
            z9 = false;
            i11 = 1;
            webView2 = null;
            c5926d.f23399r = str;
            c5926d.f23400s = webView2;
            c5926d.f23398q = j8;
            c5926d.f23401t = i8;
            c5926d.f23402u = i11;
        }
    }
}

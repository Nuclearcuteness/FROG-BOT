package p091K4;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.concurrent.atomic.AtomicLong;
import p041E6.C0900B;
import p041E6.C0913l;
import p055G2.RunnableC1237v;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7643J;
import p293h7.C7703r;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p340m7.C10207e;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: K4.na */
/* loaded from: classes.dex */
public final class C2542na {

    /* renamed from: a */
    public static final C2542na f9166a = new C2542na();

    /* renamed from: b */
    public static final C2361ab f9167b;

    /* renamed from: c */
    public static final C9497U f9168c;

    /* renamed from: d */
    public static final C9528m0 f9169d;

    /* renamed from: e */
    public static final C9497U f9170e;

    /* renamed from: f */
    public static final Handler f9171f;

    /* renamed from: g */
    public static final C10725c f9172g;

    /* renamed from: h */
    public static final AtomicLong f9173h;

    /* renamed from: i */
    public static final C10207e f9174i;

    /* renamed from: j */
    public static final C10725c f9175j;

    /* renamed from: k */
    public static volatile C7643J f9176k;

    /* renamed from: l */
    public static volatile long f9177l;

    /* renamed from: m */
    public static volatile WeakReference f9178m;

    /* renamed from: n */
    public static volatile C7703r f9179n;

    static {
        C2361ab c2361ab = new C2361ab("animepahe");
        f9167b = c2361ab;
        f9168c = c2361ab.f8498e;
        C9528m0 m15748b = AbstractC9502Z.m15748b(Boolean.FALSE);
        f9169d = m15748b;
        f9170e = new C9497U(m15748b);
        f9171f = new Handler(Looper.getMainLooper());
        f9172g = new C10725c();
        f9173h = new AtomicLong(0L);
        f9174i = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31475a));
        f9175j = new C10725c();
        f9178m = new WeakReference(null);
        f9179n = AbstractC7635F.m13220a();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4762a(WebView webView, InterfaceC5040a interfaceC5040a, AbstractC3097c abstractC3097c) {
        C2416ea c2416ea;
        int i8;
        String str;
        if (abstractC3097c instanceof C2416ea) {
            c2416ea = (C2416ea) abstractC3097c;
            int i9 = c2416ea.f8754q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2416ea.f8754q = i9 - Integer.MIN_VALUE;
                Object obj = c2416ea.f8753p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2416ea.f8754q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C7703r m13220a = AbstractC7635F.m13220a();
                    f9171f.post(new RunnableC1237v(webView, interfaceC5040a, m13220a, 4));
                    c2416ea.f8754q = 1;
                    obj = m13220a.m13329C(c2416ea);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                str = (String) obj;
                if (str != null) {
                    return null;
                }
                String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7049p.m12365n1(str), "\\u003C", "<", false), "\\u003E", ">", false), "\\u0026", "&", false), "\\n", "\n", false), "\\\"", "\"", false), "\\\\", "\\", false);
                return m12388F0.equals("null") ? "" : m12388F0;
            }
        }
        c2416ea = new C2416ea(abstractC3097c);
        Object obj2 = c2416ea.f8753p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2416ea.f8754q;
        if (i8 != 0) {
        }
        str = (String) obj2;
        if (str != null) {
        }
    }

    /* renamed from: b */
    public static void m4763b(WebView webView) {
        C3057n0.f11008a.m5415e("PaheBridge.attach");
        f9178m = new WeakReference(webView);
        C9528m0 c9528m0 = f9169d;
        Boolean bool = Boolean.TRUE;
        c9528m0.getClass();
        c9528m0.m15773k(null, bool);
        webView.setWebViewClient(new C2425f5(2));
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setMixedContentMode(1);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setSupportMultipleWindows(false);
        if (f9179n.m13342a0()) {
            return;
        }
        f9179n.m13344c0(C0900B.f3255a);
    }

    /* renamed from: f */
    public static void m4764f(WebView webView) {
        C3057n0.f11008a.m5415e("PaheBridge.detach");
        if (m4765i() == webView) {
            f9178m = new WeakReference(null);
            f9179n = AbstractC7635F.m13220a();
        }
    }

    /* renamed from: i */
    public static WebView m4765i() {
        return (WebView) f9178m.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4766c(long j8, AbstractC3097c abstractC3097c) {
        C2307W9 c2307w9;
        int i8;
        if (abstractC3097c instanceof C2307W9) {
            c2307w9 = (C2307W9) abstractC3097c;
            int i9 = c2307w9.f8357r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2307w9.f8357r = i9 - Integer.MIN_VALUE;
                Object obj = c2307w9.f8355p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2307w9.f8357r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    WebView m4765i = m4765i();
                    if (m4765i != null) {
                        return m4765i;
                    }
                    C2320X9 c2320x9 = new C2320X9();
                    c2307w9.f8357r = 1;
                    if (AbstractC7635F.m13218J(j8, c2320x9, c2307w9) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return m4765i();
            }
        }
        c2307w9 = new C2307W9(this, abstractC3097c);
        Object obj2 = c2307w9.f8355p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2307w9.f8357r;
        if (i8 != 0) {
        }
        return m4765i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a9, code lost:
    
        if (r13 == r2) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x004c, code lost:
    
        if (r3.m17199d(r1) == r2) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054 A[Catch: all -> 0x005f, TryCatch #0 {all -> 0x005f, blocks: (B:23:0x0050, B:25:0x0054, B:38:0x0061, B:40:0x006e, B:41:0x0086), top: B:22:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e A[Catch: all -> 0x005f, TryCatch #0 {all -> 0x005f, blocks: (B:23:0x0050, B:25:0x0054, B:38:0x0061, B:40:0x006e, B:41:0x0086), top: B:22:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0086 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #0 {all -> 0x005f, blocks: (B:23:0x0050, B:25:0x0054, B:38:0x0061, B:40:0x006e, B:41:0x0086), top: B:22:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4767d(long j8, AbstractC3097c abstractC3097c) {
        C2333Y9 c2333y9;
        int i8;
        C10725c c10725c;
        C7643J c7643j;
        long elapsedRealtime;
        try {
            if (abstractC3097c instanceof C2333Y9) {
                c2333y9 = (C2333Y9) abstractC3097c;
                int i9 = c2333y9.f8417t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c2333y9.f8417t = i9 - Integer.MIN_VALUE;
                    Object obj = c2333y9.f8415r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c2333y9.f8417t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c10725c = f9175j;
                        c2333y9.f8414q = c10725c;
                        c2333y9.f8413p = j8;
                        c2333y9.f8417t = 1;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            Boolean bool = (Boolean) obj;
                            return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                        }
                        j8 = c2333y9.f8413p;
                        c10725c = c2333y9.f8414q;
                        AbstractC4759u.m7881Y(obj);
                    }
                    c7643j = f9176k;
                    if (c7643j != null) {
                        if (!c7643j.mo13202b()) {
                            c7643j = null;
                        }
                        if (c7643j == null) {
                        }
                        c10725c.m17201f(null);
                        if (c7643j == null) {
                            return Boolean.FALSE;
                        }
                        C2346Z9 c2346z9 = new C2346Z9(c7643j, null);
                        c2333y9.f8414q = null;
                        c2333y9.f8417t = 2;
                        obj = AbstractC7635F.m13218J(j8, c2346z9, c2333y9);
                    }
                    elapsedRealtime = f9177l - SystemClock.elapsedRealtime();
                    if (elapsedRealtime <= 0) {
                        C3057n0.f11008a.m5415e("PaheBridge clearance cooling for " + elapsedRealtime + "ms");
                        c7643j = null;
                    } else {
                        c7643j = AbstractC7635F.m13224e(f9174i, null, null, new C2360aa(null), 3);
                        f9176k = c7643j;
                    }
                    c10725c.m17201f(null);
                    if (c7643j == null) {
                    }
                }
            }
            c7643j = f9176k;
            if (c7643j != null) {
            }
            elapsedRealtime = f9177l - SystemClock.elapsedRealtime();
            if (elapsedRealtime <= 0) {
            }
            c10725c.m17201f(null);
            if (c7643j == null) {
            }
        } catch (Throwable th) {
            c10725c.m17201f(null);
            throw th;
        }
        c2333y9 = new C2333Y9(this, abstractC3097c);
        Object obj2 = c2333y9.f8415r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2333y9.f8417t;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4768e(WebView webView, AbstractC3097c abstractC3097c) {
        C2374ba c2374ba;
        int i8;
        String str;
        if (abstractC3097c instanceof C2374ba) {
            c2374ba = (C2374ba) abstractC3097c;
            int i9 = c2374ba.f8557r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2374ba.f8557r = i9 - Integer.MIN_VALUE;
                Object obj = c2374ba.f8555p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2374ba.f8557r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2388ca c2388ca = new C2388ca(webView, null);
                    c2374ba.f8557r = 1;
                    obj = AbstractC7635F.m13218J(1000L, c2388ca, c2374ba);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                str = (String) obj;
                C3057n0 c3057n0 = C3057n0.f11008a;
                if (str == null) {
                    str = "none";
                }
                c3057n0.m5415e("PaheBridge origin not reached seen=".concat(str));
                return C0900B.f3255a;
            }
        }
        c2374ba = new C2374ba(this, abstractC3097c);
        Object obj2 = c2374ba.f8555p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2374ba.f8557r;
        if (i8 != 0) {
        }
        str = (String) obj2;
        C3057n0 c3057n02 = C3057n0.f11008a;
        if (str == null) {
        }
        c3057n02.m5415e("PaheBridge origin not reached seen=".concat(str));
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4769g(String str, String str2, long j8, AbstractC3097c abstractC3097c) {
        C2402da c2402da;
        Object obj;
        EnumC2975a enumC2975a;
        int i8;
        String str3;
        InterfaceC10723a interfaceC10723a;
        long j9;
        String str4;
        InterfaceC10723a interfaceC10723a2;
        WebView webView;
        Object m7903z;
        String str5;
        try {
            if (abstractC3097c instanceof C2402da) {
                c2402da = (C2402da) abstractC3097c;
                int i9 = c2402da.f8706v;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c2402da.f8706v = i9 - Integer.MIN_VALUE;
                    obj = c2402da.f8704t;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c2402da.f8706v;
                    C2542na c2542na = f9166a;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c2402da.f8700p = str;
                        c2402da.f8701q = str2;
                        C10725c c10725c = f9172g;
                        c2402da.f8702r = c10725c;
                        c2402da.f8703s = j8;
                        c2402da.f8706v = 1;
                        if (c10725c.m17199d(c2402da) != enumC2975a) {
                            str3 = str2;
                            interfaceC10723a = c10725c;
                            j9 = j8;
                            str4 = str;
                        }
                        return enumC2975a;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC10723a2 = (InterfaceC10723a) c2402da.f8700p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                str5 = (String) obj;
                                interfaceC10723a = interfaceC10723a2;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return str5;
                            } catch (Throwable th) {
                                th = th;
                                ((C10725c) interfaceC10723a2).m17201f(null);
                                throw th;
                            }
                        }
                        long j10 = c2402da.f8703s;
                        InterfaceC10723a interfaceC10723a3 = c2402da.f8702r;
                        String str6 = c2402da.f8701q;
                        String str7 = (String) c2402da.f8700p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            str3 = str6;
                            str4 = str7;
                            j9 = j10;
                            interfaceC10723a = interfaceC10723a3;
                            webView = (WebView) obj;
                            if (webView == null) {
                                str5 = null;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return str5;
                            }
                            try {
                                m7903z = new URI(str4).getHost();
                            } catch (Throwable th2) {
                                m7903z = AbstractC4759u.m7903z(th2);
                            }
                            if (m7903z instanceof C0913l) {
                                m7903z = null;
                            }
                            String str8 = (String) m7903z;
                            if (str8 == null) {
                                str8 = "";
                            }
                            f9171f.post(new RunnableC1237v(webView, str4, str3, 3));
                            C2268T9 c2268t9 = new C2268T9(str8, 0);
                            c2402da.f8700p = interfaceC10723a;
                            c2402da.f8701q = null;
                            c2402da.f8702r = null;
                            c2402da.f8706v = 3;
                            obj = AbstractC7635F.m13218J(j9, new C2472ia(c2268t9, null), c2402da);
                            if (obj != enumC2975a) {
                                interfaceC10723a2 = interfaceC10723a;
                                str5 = (String) obj;
                                interfaceC10723a = interfaceC10723a2;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return str5;
                            }
                            return enumC2975a;
                        } catch (Throwable th3) {
                            th = th3;
                            interfaceC10723a2 = interfaceC10723a3;
                            ((C10725c) interfaceC10723a2).m17201f(null);
                            throw th;
                        }
                    }
                    j9 = c2402da.f8703s;
                    interfaceC10723a = c2402da.f8702r;
                    str3 = c2402da.f8701q;
                    str4 = (String) c2402da.f8700p;
                    AbstractC4759u.m7881Y(obj);
                    c2402da.f8700p = str4;
                    c2402da.f8701q = str3;
                    c2402da.f8702r = interfaceC10723a;
                    c2402da.f8703s = j9;
                    c2402da.f8706v = 2;
                    obj = c2542na.m4766c(j9, c2402da);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    webView = (WebView) obj;
                    if (webView == null) {
                    }
                }
            }
            c2402da.f8700p = str4;
            c2402da.f8701q = str3;
            c2402da.f8702r = interfaceC10723a;
            c2402da.f8703s = j9;
            c2402da.f8706v = 2;
            obj = c2542na.m4766c(j9, c2402da);
            if (obj == enumC2975a) {
            }
            webView = (WebView) obj;
            if (webView == null) {
            }
        } catch (Throwable th4) {
            th = th4;
            interfaceC10723a2 = interfaceC10723a;
            ((C10725c) interfaceC10723a2).m17201f(null);
            throw th;
        }
        c2402da = new C2402da(this, abstractC3097c);
        obj = c2402da.f8704t;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c2402da.f8706v;
        C2542na c2542na2 = f9166a;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4770h(String str, long j8, AbstractC3097c abstractC3097c) {
        C2430fa c2430fa;
        int i8;
        String str2;
        Integer m12394L0;
        int intValue;
        if (abstractC3097c instanceof C2430fa) {
            c2430fa = (C2430fa) abstractC3097c;
            int i9 = c2430fa.f8800s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2430fa.f8800s = i9 - Integer.MIN_VALUE;
                Object obj = c2430fa.f8798q;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2430fa.f8800s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C1995A1 c1995a1 = new C1995A1(str, 4);
                    c2430fa.f8797p = str;
                    c2430fa.f8800s = 1;
                    obj = m4772k(j8, c1995a1, c2430fa);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c2430fa.f8797p;
                    AbstractC4759u.m7881Y(obj);
                }
                str2 = (String) obj;
                if (str2 != null && (m12394L0 = AbstractC7056w.m12394L0(AbstractC7049p.m12377z1(str2, "~~", str2))) != null) {
                    intValue = m12394L0.intValue();
                    String m12374w1 = AbstractC7049p.m12374w1(str2, "~~", str2);
                    if (intValue != 200) {
                        return m12374w1;
                    }
                    C3057n0.f11008a.m5415e("PaheBridge fetch status=" + intValue + " path=" + AbstractC7049p.m12376y1('?', str, str));
                }
                return null;
            }
        }
        c2430fa = new C2430fa(this, abstractC3097c);
        Object obj3 = c2430fa.f8798q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2430fa.f8800s;
        if (i8 != 0) {
        }
        str2 = (String) obj3;
        if (str2 != null) {
            intValue = m12394L0.intValue();
            String m12374w12 = AbstractC7049p.m12374w1(str2, "~~", str2);
            if (intValue != 200) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if (r14 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r14 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4771j(WebView webView, long j8, AbstractC3097c abstractC3097c) {
        C2444ga c2444ga;
        Object obj;
        int i8;
        String str;
        String str2;
        if (abstractC3097c instanceof C2444ga) {
            c2444ga = (C2444ga) abstractC3097c;
            int i9 = c2444ga.f8860t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2444ga.f8860t = i9 - Integer.MIN_VALUE;
                obj = c2444ga.f8858r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2444ga.f8860t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2458ha c2458ha = new C2458ha(webView, null);
                    c2444ga.f8856p = webView;
                    c2444ga.f8857q = j8;
                    c2444ga.f8860t = 1;
                    obj = AbstractC7635F.m13218J(1000L, c2458ha, c2444ga);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str2 = (String) c2444ga.f8856p;
                            AbstractC4759u.m7881Y(obj);
                            str = str2;
                            return Boolean.valueOf(AbstractC5444k.m9023c(str, "https://animepahe.pw"));
                        }
                        webView = (WebView) c2444ga.f8856p;
                        AbstractC4759u.m7881Y(obj);
                        str = (String) obj;
                        if (!AbstractC5444k.m9023c(str, "https://animepahe.pw")) {
                            c2444ga.f8856p = str;
                            c2444ga.f8860t = 3;
                            if (m4768e(webView, c2444ga) != obj2) {
                                str2 = str;
                                str = str2;
                            }
                            return obj2;
                        }
                        return Boolean.valueOf(AbstractC5444k.m9023c(str, "https://animepahe.pw"));
                    }
                    j8 = c2444ga.f8857q;
                    webView = (WebView) c2444ga.f8856p;
                    AbstractC4759u.m7881Y(obj);
                }
                if (!AbstractC5444k.m9023c((String) obj, "https://animepahe.pw")) {
                    return Boolean.TRUE;
                }
                f9171f.post(new RunnableC2649v5(webView, 2));
                C2294V9 c2294v9 = new C2294V9(0);
                c2444ga.f8856p = webView;
                c2444ga.f8860t = 2;
                obj = AbstractC7635F.m13218J(j8, new C2472ia(c2294v9, null), c2444ga);
            }
        }
        c2444ga = new C2444ga(this, abstractC3097c);
        obj = c2444ga.f8858r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2444ga.f8860t;
        if (i8 != 0) {
        }
        if (!AbstractC5444k.m9023c((String) obj, "https://animepahe.pw")) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(3:(1:(1:(7:14|15|16|17|18|19|20)(2:23|24))(6:25|26|27|28|29|(5:31|32|33|19|20)(1:34)))(7:42|43|44|45|46|47|(5:53|54|33|19|20)(3:49|(3:51|29|(0)(0))|36))|40|41)(7:66|67|68|70|71|(4:73|46|47|(0)(0))|36))(1:78))(1:85)|79|(1:81)(3:82|(6:84|67|68|70|71|(0))|36)))|90|6|7|(0)(0)|79|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0136, code lost:
    
        if (r0 == r5) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00ab, code lost:
    
        if (r6 == r5) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0045, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0113: MOVE (r6 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:276), block:B:88:0x0113 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010d A[Catch: all -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0112, blocks: (B:17:0x013b, B:40:0x014e, B:41:0x0151, B:31:0x010d), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0115 A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #3 {all -> 0x0045, blocks: (B:15:0x0040, B:16:0x0139, B:29:0x0105, B:34:0x0115), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f0 A[Catch: all -> 0x0148, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0148, blocks: (B:47:0x00e3, B:49:0x00f0), top: B:46:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Type inference failed for: r16v0, types: [K4.na] */
    /* JADX WARN: Type inference failed for: r2v0, types: [long] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [K4.Za] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9, types: [K4.Za] */
    /* JADX WARN: Type inference failed for: r6v14, types: [V6.c] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4772k(long j8, C1995A1 c1995a1, AbstractC3097c abstractC3097c) {
        C2514la c2514la;
        int i8;
        InterfaceC10723a interfaceC10723a;
        InterfaceC10723a interfaceC10723a2;
        C1995A1 c1995a12;
        Object m4767d;
        long j9;
        InterfaceC5042c interfaceC5042c;
        long j10;
        C2347Za m4495a;
        InterfaceC10723a interfaceC10723a3;
        long j11;
        WebView webView;
        long j12;
        InterfaceC10723a interfaceC10723a4;
        InterfaceC5042c interfaceC5042c2;
        C2347Za c2347Za;
        String str;
        ?? r22 = j8;
        try {
            if (abstractC3097c instanceof C2514la) {
                c2514la = (C2514la) abstractC3097c;
                int i9 = c2514la.f9080v;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c2514la.f9080v = i9 - Integer.MIN_VALUE;
                    Object obj = c2514la.f9078t;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c2514la.f9080v;
                    C2542na c2542na = f9166a;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c1995a12 = c1995a1;
                        c2514la.f9075q = c1995a12;
                        c2514la.f9074p = r22;
                        c2514la.f9080v = 1;
                        m4767d = m4767d(r22, c2514la);
                        j9 = r22;
                    } else {
                        if (i8 != 1) {
                            if (i8 == 2) {
                                long j13 = c2514la.f9074p;
                                InterfaceC10723a interfaceC10723a5 = (InterfaceC10723a) c2514la.f9076r;
                                interfaceC5042c = (InterfaceC5042c) c2514la.f9075q;
                                AbstractC4759u.m7881Y(obj);
                                j10 = j13;
                                interfaceC10723a2 = interfaceC10723a5;
                                try {
                                    m4495a = f9167b.m4495a();
                                    try {
                                        c2514la.f9075q = interfaceC5042c;
                                        c2514la.f9076r = interfaceC10723a2;
                                        c2514la.f9077s = m4495a;
                                        c2514la.f9074p = j10;
                                        c2514la.f9080v = 3;
                                        obj = c2542na.m4766c(j10, c2514la);
                                        if (obj != enumC2975a) {
                                            interfaceC10723a3 = interfaceC10723a2;
                                            j11 = j10;
                                            webView = (WebView) obj;
                                            if (webView != null) {
                                            }
                                        }
                                        return enumC2975a;
                                    } catch (Throwable th) {
                                        th = th;
                                        r22 = m4495a;
                                        r22.close();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    ((C10725c) interfaceC10723a2).m17201f(null);
                                    throw th;
                                }
                            }
                            if (i8 == 3) {
                                long j14 = c2514la.f9074p;
                                C2347Za c2347Za2 = c2514la.f9077s;
                                interfaceC10723a3 = (InterfaceC10723a) c2514la.f9076r;
                                interfaceC5042c = (InterfaceC5042c) c2514la.f9075q;
                                try {
                                    AbstractC4759u.m7881Y(obj);
                                    m4495a = c2347Za2;
                                    j11 = j14;
                                    try {
                                        webView = (WebView) obj;
                                        if (webView != null) {
                                            try {
                                                m4495a.close();
                                                str = null;
                                                ((C10725c) interfaceC10723a3).m17201f(null);
                                                return str;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                interfaceC10723a2 = interfaceC10723a3;
                                                ((C10725c) interfaceC10723a2).m17201f(null);
                                                throw th;
                                            }
                                        }
                                        c2514la.f9075q = interfaceC5042c;
                                        c2514la.f9076r = interfaceC10723a3;
                                        c2514la.f9077s = m4495a;
                                        c2514la.f9074p = j11;
                                        c2514la.f9080v = 4;
                                        obj = c2542na.m4771j(webView, j11, c2514la);
                                        if (obj != enumC2975a) {
                                            j12 = j11;
                                            interfaceC10723a4 = interfaceC10723a3;
                                            interfaceC5042c2 = interfaceC5042c;
                                            c2347Za = m4495a;
                                            if (((Boolean) obj).booleanValue()) {
                                            }
                                        }
                                        return enumC2975a;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r22 = m4495a;
                                        r22.close();
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    r22 = c2347Za2;
                                }
                            } else {
                                if (i8 != 4) {
                                    if (i8 != 5) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    C2347Za c2347Za3 = (C2347Za) c2514la.f9076r;
                                    interfaceC10723a4 = (InterfaceC10723a) c2514la.f9075q;
                                    AbstractC4759u.m7881Y(obj);
                                    r22 = c2347Za3;
                                    str = (String) obj;
                                    r22.close();
                                    interfaceC10723a3 = interfaceC10723a4;
                                    ((C10725c) interfaceC10723a3).m17201f(null);
                                    return str;
                                }
                                long j15 = c2514la.f9074p;
                                C2347Za c2347Za4 = c2514la.f9077s;
                                InterfaceC10723a interfaceC10723a6 = (InterfaceC10723a) c2514la.f9076r;
                                interfaceC5042c2 = (InterfaceC5042c) c2514la.f9075q;
                                try {
                                    AbstractC4759u.m7881Y(obj);
                                    c2347Za = c2347Za4;
                                    interfaceC10723a4 = interfaceC10723a6;
                                    j12 = j15;
                                    if (((Boolean) obj).booleanValue()) {
                                        c2347Za.close();
                                        interfaceC10723a3 = interfaceC10723a4;
                                        str = null;
                                        ((C10725c) interfaceC10723a3).m17201f(null);
                                        return str;
                                    }
                                    C2281U9 c2281u9 = new C2281U9(0, String.valueOf(f9173h.incrementAndGet()), interfaceC5042c2);
                                    c2514la.f9075q = interfaceC10723a4;
                                    c2514la.f9076r = c2347Za;
                                    c2514la.f9077s = null;
                                    c2514la.f9080v = 5;
                                    obj = AbstractC7635F.m13218J(j12, new C2472ia(c2281u9, null), c2514la);
                                    r22 = c2347Za;
                                } catch (Throwable th6) {
                                    th = th6;
                                    r22 = c2347Za4;
                                }
                            }
                            r22.close();
                            throw th;
                        }
                        long j16 = c2514la.f9074p;
                        ?? r62 = (InterfaceC5042c) c2514la.f9075q;
                        AbstractC4759u.m7881Y(obj);
                        m4767d = obj;
                        c1995a12 = r62;
                        j9 = j16;
                    }
                    if (((Boolean) m4767d).booleanValue()) {
                        return null;
                    }
                    c2514la.f9075q = c1995a12;
                    C10725c c10725c = f9172g;
                    c2514la.f9076r = c10725c;
                    c2514la.f9074p = j9;
                    c2514la.f9080v = 2;
                    if (c10725c.m17199d(c2514la) != enumC2975a) {
                        interfaceC5042c = c1995a12;
                        j10 = j9;
                        interfaceC10723a2 = c10725c;
                        m4495a = f9167b.m4495a();
                        c2514la.f9075q = interfaceC5042c;
                        c2514la.f9076r = interfaceC10723a2;
                        c2514la.f9077s = m4495a;
                        c2514la.f9074p = j10;
                        c2514la.f9080v = 3;
                        obj = c2542na.m4766c(j10, c2514la);
                        if (obj != enumC2975a) {
                        }
                    }
                    return enumC2975a;
                }
            }
            if (i8 != 0) {
            }
            if (((Boolean) m4767d).booleanValue()) {
            }
        } catch (Throwable th7) {
            th = th7;
            interfaceC10723a2 = interfaceC10723a;
        }
        c2514la = new C2514la(this, abstractC3097c);
        Object obj2 = c2514la.f9078t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2514la.f9080v;
        C2542na c2542na2 = f9166a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4773l(InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C2528ma c2528ma;
        int i8;
        Throwable th;
        C2347Za c2347Za;
        if (abstractC3097c instanceof C2528ma) {
            c2528ma = (C2528ma) abstractC3097c;
            int i9 = c2528ma.f9122s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2528ma.f9122s = i9 - Integer.MIN_VALUE;
                Object obj = c2528ma.f9120q;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2528ma.f9122s;
                C10207e c10207e = f9174i;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2347Za m4495a = f9167b.m4495a();
                    try {
                        c2528ma.f9119p = m4495a;
                        c2528ma.f9122s = 1;
                        Object mo350c = interfaceC5042c.mo350c(c2528ma);
                        if (mo350c == obj2) {
                            return obj2;
                        }
                        obj = mo350c;
                        c2347Za = m4495a;
                    } catch (Throwable th2) {
                        th = th2;
                        c2347Za = m4495a;
                        c2347Za.close();
                        AbstractC7635F.m13243x(c10207e, null, null, new C2500ka(), 3);
                        throw th;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c2347Za = c2528ma.f9119p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        c2347Za.close();
                        AbstractC7635F.m13243x(c10207e, null, null, new C2500ka(), 3);
                        throw th;
                    }
                }
                c2347Za.close();
                AbstractC7635F.m13243x(c10207e, null, null, new C2500ka(), 3);
                return obj;
            }
        }
        c2528ma = new C2528ma(this, abstractC3097c);
        Object obj3 = c2528ma.f9120q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2528ma.f9122s;
        C10207e c10207e2 = f9174i;
        if (i8 != 0) {
        }
        c2347Za.close();
        AbstractC7635F.m13243x(c10207e2, null, null, new C2500ka(), 3);
        return obj3;
    }
}

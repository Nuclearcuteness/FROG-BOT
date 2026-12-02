package p031D4;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.anilili.MiruroApp;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.List;
import java.util.Set;
import p013B4.C0340b;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p423w7.C11862s;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12501v;

/* renamed from: D4.m */
/* loaded from: classes.dex */
public final class C0624m {

    /* renamed from: e */
    public static C6491A f2218e;

    /* renamed from: f */
    public static C6491A f2219f;

    /* renamed from: g */
    public static C12470D f2220g;

    /* renamed from: k */
    public static final C9528m0 f2224k;

    /* renamed from: l */
    public static final C9497U f2225l;

    /* renamed from: a */
    public static final C0624m f2214a = new C0624m();

    /* renamed from: b */
    public static final List f2215b = AbstractC1148q.m2345h0("openid", "sdk.social_layer_presence");

    /* renamed from: c */
    public static final Set f2216c = AbstractC1130L.m2244W("127.0.0.1", "localhost");

    /* renamed from: d */
    public static final C11862s f2217d = AbstractC10102f.m16041H(new C0340b(2));

    /* renamed from: h */
    public static final C10725c f2221h = new C10725c();

    /* renamed from: i */
    public static final C9528m0 f2222i = AbstractC9502Z.m15748b(null);

    /* renamed from: j */
    public static final C9528m0 f2223j = AbstractC9502Z.m15748b(Boolean.FALSE);

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(null);
        f2224k = m15748b;
        f2225l = new C9497U(m15748b);
    }

    /* renamed from: a */
    public static final C0606U m1471a(C12501v c12501v) {
        C12470D c12470d = f2220g;
        if (c12470d == null) {
            throw new IllegalArgumentException("DiscordAuthManager not initialised");
        }
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://discord.com/api/v10/oauth2/token");
        c12472f.m19717g("POST", c12501v);
        C12476J m2010f = c12470d.m19710b(c12472f.m19712b()).m2010f();
        try {
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            if (m2010f.m19739e()) {
                C0603Q c0603q = (C0603Q) f2217d.m19038b(m19744m, C0603Q.Companion.serializer());
                C0606U c0606u = new C0606U(c0603q.m1456b() > 0 ? (c0603q.m1456b() * 1000) + System.currentTimeMillis() : 0L, c0603q.m1455a(), c0603q.m1457c());
                m2010f.close();
                return c0606u;
            }
            throw new IllegalStateException(("Discord token endpoint HTTP " + m2010f.f52603p + ": " + AbstractC7049p.m12332D1(200, m19744m)).toString());
        } finally {
        }
    }

    /* renamed from: b */
    public static final void m1472b(C0606U c0606u) {
        String m1461d = c0606u.m1461d();
        C9528m0 c9528m0 = f2222i;
        if (m1461d == null) {
            C0606U c0606u2 = (C0606U) c9528m0.getValue();
            m1461d = c0606u2 != null ? c0606u2.m1461d() : null;
        }
        C0606U m1458a = C0606U.m1458a(c0606u, m1461d);
        C6491A c6491a = f2218e;
        if (c6491a == null) {
            AbstractC5444k.m9032l("tokenStore");
            throw null;
        }
        c6491a.m11282S(f2217d.m19039c(C0606U.Companion.serializer(), m1458a));
        c9528m0.getClass();
        c9528m0.m15773k(null, m1458a);
        Boolean bool = Boolean.TRUE;
        C9528m0 c9528m02 = f2223j;
        c9528m02.getClass();
        c9528m02.m15773k(null, bool);
    }

    /* renamed from: c */
    public static String m1473c(EnumC0599M enumC0599M) {
        byte[] bArr = new byte[24];
        new SecureRandom().nextBytes(bArr);
        String encodeToString = Base64.encodeToString(bArr, 11);
        AbstractC5444k.m9027g(encodeToString, "let(...)");
        byte[] bArr2 = new byte[48];
        new SecureRandom().nextBytes(bArr2);
        String encodeToString2 = Base64.encodeToString(bArr2, 11);
        AbstractC5444k.m9027g(encodeToString2, "let(...)");
        C6491A c6491a = f2219f;
        if (c6491a == null) {
            AbstractC5444k.m9032l("pendingStore");
            throw null;
        }
        c6491a.m11282S(f2217d.m19039c(C0637z.Companion.serializer(), new C0637z(encodeToString, encodeToString2, enumC0599M.m1454a())));
        Uri.Builder appendQueryParameter = Uri.parse("https://discord.com/oauth2/authorize").buildUpon().appendQueryParameter("client_id", "1545324837306634250").appendQueryParameter("response_type", "code").appendQueryParameter("redirect_uri", enumC0599M.m1454a()).appendQueryParameter("scope", AbstractC1147p.m2306R0(f2215b, " ", null, null, 0, null, null, 62)).appendQueryParameter("state", encodeToString);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = encodeToString2.getBytes(AbstractC7034a.f28353b);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        String encodeToString3 = Base64.encodeToString(messageDigest.digest(bytes), 11);
        AbstractC5444k.m9027g(encodeToString3, "let(...)");
        String uri = appendQueryParameter.appendQueryParameter("code_challenge", encodeToString3).appendQueryParameter("code_challenge_method", "S256").build().toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        return uri;
    }

    /* renamed from: f */
    public static C9497U m1474f() {
        return f2225l;
    }

    /* renamed from: g */
    public static C9528m0 m1475g() {
        return f2223j;
    }

    /* renamed from: h */
    public static void m1476h(MiruroApp miruroApp, C12470D c12470d) {
        Object m7903z;
        C0606U c0606u;
        Context applicationContext = miruroApp.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        f2218e = new C6491A(applicationContext, "discord_tokens_v1");
        Context applicationContext2 = miruroApp.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext2, "getApplicationContext(...)");
        f2219f = new C6491A(applicationContext2, "discord_pending_auth_v1");
        f2220g = c12470d;
        C6491A c6491a = f2218e;
        if (c6491a == null) {
            AbstractC5444k.m9032l("tokenStore");
            throw null;
        }
        String m11275I = c6491a.m11275I();
        if (m11275I != null) {
            try {
                m7903z = (C0606U) f2217d.m19038b(m11275I, C0606U.Companion.serializer());
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            c0606u = (C0606U) m7903z;
        } else {
            c0606u = null;
        }
        C9528m0 c9528m0 = f2222i;
        c9528m0.m15772i(c0606u);
        Boolean valueOf = Boolean.valueOf(c9528m0.getValue() != null);
        C9528m0 c9528m02 = f2223j;
        c9528m02.getClass();
        c9528m02.m15773k(null, valueOf);
    }

    /* renamed from: i */
    public static boolean m1477i(String str) {
        AbstractC5444k.m9028h(str, "url");
        return m1479k(str) != null;
    }

    /* renamed from: j */
    public static Object m1478j(AbstractC3103i abstractC3103i) {
        Object m13216H;
        C9528m0 c9528m0 = f2222i;
        C0606U c0606u = (C0606U) c9528m0.getValue();
        String m1459b = c0606u != null ? c0606u.m1459b() : null;
        C6491A c6491a = f2218e;
        if (c6491a == null) {
            AbstractC5444k.m9032l("tokenStore");
            throw null;
        }
        c6491a.m11295g();
        C6491A c6491a2 = f2219f;
        if (c6491a2 == null) {
            AbstractC5444k.m9032l("pendingStore");
            throw null;
        }
        c6491a2.m11295g();
        c9528m0.m15772i(null);
        f2224k.m15772i(null);
        Boolean bool = Boolean.FALSE;
        C9528m0 c9528m02 = f2223j;
        c9528m02.getClass();
        c9528m02.m15773k(null, bool);
        return (m1459b != null && (m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C0623l(m1459b, null), abstractC3103i)) == EnumC2975a.f10724m) ? m13216H : C0900B.f3255a;
    }

    /* renamed from: k */
    public static Uri m1479k(String str) {
        Object m7903z;
        try {
            m7903z = Uri.parse(str);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Uri uri = (Uri) m7903z;
        if (uri == null || (uri.getQueryParameter("code") == null && uri.getQueryParameter("error") == null)) {
            return null;
        }
        boolean z8 = false;
        boolean z9 = AbstractC5444k.m9023c(uri.getScheme(), "discord-1545324837306634250") && AbstractC5444k.m9023c(uri.getPath(), "/authorize/callback");
        if ((AbstractC5444k.m9023c(uri.getScheme(), "http") || AbstractC5444k.m9023c(uri.getScheme(), "https")) && AbstractC1147p.m2294F0(f2216c, uri.getHost()) && AbstractC5444k.m9023c(uri.getPath(), "/discord/callback")) {
            z8 = true;
        }
        if (z9 || z8) {
            return uri;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1480d(String str, AbstractC3097c abstractC3097c) {
        C0618g c0618g;
        int i8;
        if (abstractC3097c instanceof C0618g) {
            c0618g = (C0618g) abstractC3097c;
            int i9 = c0618g.f2198r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0618g.f2198r = i9 - Integer.MIN_VALUE;
                Object obj = c0618g.f2196p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0618g.f2198r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C0619h c0619h = new C0619h(str, null);
                    c0618g.f2198r = 1;
                    obj = AbstractC7635F.m13216H(executorC10362d, c0619h, c0618g);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C0914m) obj).f3271m;
            }
        }
        c0618g = new C0618g(this, abstractC3097c);
        Object obj2 = c0618g.f2196p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0618g.f2198r;
        if (i8 != 0) {
        }
        return ((C0914m) obj2).f3271m;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:26:0x007c, B:29:0x0086, B:31:0x008e, B:33:0x009b, B:34:0x00a3, B:36:0x00a9, B:37:0x00ae), top: B:25:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1481e(AbstractC3097c abstractC3097c) {
        C0621j c0621j;
        int i8;
        InterfaceC10723a interfaceC10723a;
        InterfaceC10723a interfaceC10723a2;
        C0606U c0606u;
        String m1459b;
        try {
            if (abstractC3097c instanceof C0621j) {
                c0621j = (C0621j) abstractC3097c;
                int i9 = c0621j.f2207s;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c0621j.f2207s = i9 - Integer.MIN_VALUE;
                    Object obj = c0621j.f2205q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c0621j.f2207s;
                    C9528m0 c9528m0 = f2222i;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C0606U c0606u2 = (C0606U) c9528m0.getValue();
                        if (c0606u2 == null) {
                            return null;
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        if (c0606u2.m1460c() == 0 || currentTimeMillis < c0606u2.m1460c() - 300000) {
                            return c0606u2.m1459b();
                        }
                        C10725c c10725c = f2221h;
                        c0621j.f2204p = c10725c;
                        c0621j.f2207s = 1;
                        if (c10725c.m17199d(c0621j) != enumC2975a) {
                            interfaceC10723a = c10725c;
                        }
                        return enumC2975a;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC10723a2 = c0621j.f2204p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            m1459b = (String) obj;
                            interfaceC10723a = interfaceC10723a2;
                            ((C10725c) interfaceC10723a).m17201f(null);
                            return m1459b;
                        } catch (Throwable th) {
                            th = th;
                            ((C10725c) interfaceC10723a2).m17201f(null);
                            throw th;
                        }
                    }
                    interfaceC10723a = c0621j.f2204p;
                    AbstractC4759u.m7881Y(obj);
                    c0606u = (C0606U) c9528m0.getValue();
                    if (c0606u != null) {
                        m1459b = null;
                    } else if (c0606u.m1460c() == 0 || System.currentTimeMillis() >= c0606u.m1460c() - 300000) {
                        String m1461d = c0606u.m1461d();
                        if (m1461d != null) {
                            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                            C0622k c0622k = new C0622k(m1461d, c0606u, null);
                            c0621j.f2204p = interfaceC10723a;
                            c0621j.f2207s = 2;
                            obj = AbstractC7635F.m13216H(executorC10362d, c0622k, c0621j);
                            if (obj != enumC2975a) {
                                interfaceC10723a2 = interfaceC10723a;
                                m1459b = (String) obj;
                                interfaceC10723a = interfaceC10723a2;
                            }
                            return enumC2975a;
                        }
                        m1459b = c0606u.m1459b();
                    } else {
                        m1459b = c0606u.m1459b();
                    }
                    ((C10725c) interfaceC10723a).m17201f(null);
                    return m1459b;
                }
            }
            c0606u = (C0606U) c9528m0.getValue();
            if (c0606u != null) {
            }
            ((C10725c) interfaceC10723a).m17201f(null);
            return m1459b;
        } catch (Throwable th2) {
            th = th2;
            interfaceC10723a2 = interfaceC10723a;
            ((C10725c) interfaceC10723a2).m17201f(null);
            throw th;
        }
        c0621j = new C0621j(this, abstractC3097c);
        Object obj2 = c0621j.f2205q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0621j.f2207s;
        C9528m0 c9528m02 = f2222i;
        if (i8 != 0) {
        }
    }
}

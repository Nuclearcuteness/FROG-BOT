package p446z4;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.anilili.MiruroApp;
import java.security.SecureRandom;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;
import p413v6.C11553f;
import p423w7.C11862s;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12501v;

/* renamed from: z4.k */
/* loaded from: classes.dex */
public final class C12447k {

    /* renamed from: c */
    public static C6491A f52460c;

    /* renamed from: d */
    public static C12470D f52461d;

    /* renamed from: f */
    public static String f52463f;

    /* renamed from: g */
    public static String f52464g;

    /* renamed from: a */
    public static final C12447k f52458a = new C12447k();

    /* renamed from: b */
    public static final C11862s f52459b = AbstractC10102f.m16041H(new C11553f(24));

    /* renamed from: e */
    public static final C10725c f52462e = new C10725c();

    /* renamed from: h */
    public static final C9528m0 f52465h = AbstractC9502Z.m15748b(null);

    /* renamed from: i */
    public static final C9528m0 f52466i = AbstractC9502Z.m15748b(Boolean.FALSE);

    /* renamed from: a */
    public static final C12453q m19678a(C12501v c12501v) {
        C12470D c12470d = f52461d;
        if (c12470d == null) {
            throw new IllegalArgumentException("MalAuthManager not initialised");
        }
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://myanimelist.net/v1/oauth2/token");
        c12472f.m19717g("POST", c12501v);
        C12476J m2010f = c12470d.m19710b(c12472f.m19712b()).m2010f();
        try {
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            if (m2010f.m19739e()) {
                C12450n c12450n = (C12450n) f52459b.m19038b(m19744m, C12450n.Companion.serializer());
                C12453q c12453q = new C12453q((c12450n.m19690b() * 1000) + System.currentTimeMillis(), c12450n.m19689a(), c12450n.m19691c());
                m2010f.close();
                return c12453q;
            }
            throw new IllegalStateException(("MAL token endpoint HTTP " + m2010f.f52603p + ": " + AbstractC7049p.m12332D1(200, m19744m)).toString());
        } finally {
        }
    }

    /* renamed from: b */
    public static final void m19679b(C12453q c12453q) {
        C6491A c6491a = f52460c;
        if (c6491a == null) {
            AbstractC5444k.m9032l("tokenStore");
            throw null;
        }
        c6491a.m11282S(f52459b.m19039c(C12453q.Companion.serializer(), c12453q));
        C9528m0 c9528m0 = f52465h;
        c9528m0.getClass();
        c9528m0.m15773k(null, c12453q);
        Boolean bool = Boolean.TRUE;
        C9528m0 c9528m02 = f52466i;
        c9528m02.getClass();
        c9528m02.m15773k(null, bool);
    }

    /* renamed from: c */
    public static String m19680c() {
        String m19686k = m19686k(24);
        String m19686k2 = m19686k(32);
        f52463f = m19686k;
        f52464g = m19686k2;
        String uri = Uri.parse("https://myanimelist.net/v1/oauth2/authorize").buildUpon().appendQueryParameter("response_type", "code").appendQueryParameter("client_id", "4ae5f8056db821737a4f40f8816177cd").appendQueryParameter("state", m19686k).appendQueryParameter("code_challenge", m19686k2).appendQueryParameter("code_challenge_method", "plain").build().toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        return uri;
    }

    /* renamed from: d */
    public static String m19681d(String str, String str2) {
        String queryParameter;
        if (!m19683h(str)) {
            return null;
        }
        Uri parse = Uri.parse(str);
        if (!AbstractC5444k.m9023c(parse.getQueryParameter("state"), str2) || (queryParameter = parse.getQueryParameter("code")) == null || AbstractC7049p.m12354c1(queryParameter)) {
            return null;
        }
        return queryParameter;
    }

    /* renamed from: g */
    public static void m19682g(MiruroApp miruroApp, C12470D c12470d) {
        Object m7903z;
        C12453q c12453q;
        Context applicationContext = miruroApp.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        C6491A c6491a = new C6491A(applicationContext, "mal_tokens_v1");
        f52460c = c6491a;
        f52461d = c12470d;
        String m11275I = c6491a.m11275I();
        if (m11275I != null) {
            try {
                m7903z = (C12453q) f52459b.m19038b(m11275I, C12453q.Companion.serializer());
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            c12453q = (C12453q) m7903z;
        } else {
            c12453q = null;
        }
        C9528m0 c9528m0 = f52465h;
        c9528m0.m15772i(c12453q);
        Boolean valueOf = Boolean.valueOf(c9528m0.getValue() != null);
        C9528m0 c9528m02 = f52466i;
        c9528m02.getClass();
        c9528m02.m15773k(null, valueOf);
    }

    /* renamed from: h */
    public static boolean m19683h(String str) {
        Object m7903z;
        AbstractC5444k.m9028h(str, "url");
        try {
            m7903z = Uri.parse(str);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Uri uri = (Uri) m7903z;
        if (uri != null && AbstractC5444k.m9023c(uri.getHost(), "localhost")) {
            return (AbstractC5444k.m9023c(uri.getScheme(), "https") || AbstractC5444k.m9023c(uri.getScheme(), "http")) && uri.getQueryParameter("code") != null;
        }
        return false;
    }

    /* renamed from: i */
    public static void m19684i() {
        C6491A c6491a = f52460c;
        if (c6491a == null) {
            AbstractC5444k.m9032l("tokenStore");
            throw null;
        }
        c6491a.m11295g();
        f52465h.m15772i(null);
        Boolean bool = Boolean.FALSE;
        C9528m0 c9528m0 = f52466i;
        c9528m0.getClass();
        c9528m0.m15773k(null, bool);
        f52463f = null;
        f52464g = null;
    }

    /* renamed from: j */
    public static String m19685j(String str, String str2) {
        AbstractC5444k.m9028h(str, "state");
        AbstractC5444k.m9028h(str2, "challenge");
        String uri = Uri.parse("https://myanimelist.net/v1/oauth2/authorize").buildUpon().appendQueryParameter("response_type", "code").appendQueryParameter("client_id", "4ae5f8056db821737a4f40f8816177cd").appendQueryParameter("state", str).appendQueryParameter("code_challenge", str2).appendQueryParameter("code_challenge_method", "plain").build().toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        return uri;
    }

    /* renamed from: k */
    public static String m19686k(int i8) {
        byte[] bArr = new byte[i8];
        new SecureRandom().nextBytes(bArr);
        String encodeToString = Base64.encodeToString(bArr, 11);
        AbstractC5444k.m9027g(encodeToString, "let(...)");
        return encodeToString;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19687e(String str, AbstractC3097c abstractC3097c) {
        C12442g c12442g;
        int i8;
        if (abstractC3097c instanceof C12442g) {
            c12442g = (C12442g) abstractC3097c;
            int i9 = c12442g.f52445r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12442g.f52445r = i9 - Integer.MIN_VALUE;
                Object obj = c12442g.f52443p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12442g.f52445r;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str2 = f52464g;
                    if (str2 == null) {
                        throw new IllegalArgumentException("No MAL login in progress");
                    }
                    c12442g.f52445r = 1;
                    Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C12444h(str, str2, null), c12442g);
                    if (m13216H != enumC2975a) {
                        m13216H = c0900b;
                    }
                    if (m13216H == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                f52463f = null;
                f52464g = null;
                return c0900b;
            }
        }
        c12442g = new C12442g(this, abstractC3097c);
        Object obj2 = c12442g.f52443p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12442g.f52445r;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        f52463f = null;
        f52464g = null;
        return c0900b2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x006d, code lost:
    
        if (r15.m17199d(r0) == r1) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a A[Catch: all -> 0x008c, TryCatch #1 {all -> 0x008c, blocks: (B:26:0x0070, B:29:0x007a, B:31:0x0087, B:32:0x0091), top: B:25:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v5, types: [q7.a] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19688f(InterfaceC2717d interfaceC2717d) {
        C12445i c12445i;
        int i8;
        C10725c c10725c;
        ?? r02;
        Throwable th;
        C12453q c12453q;
        String m19692a;
        try {
            if (interfaceC2717d instanceof C12445i) {
                c12445i = (C12445i) interfaceC2717d;
                int i9 = c12445i.f52455s;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12445i.f52455s = i9 - Integer.MIN_VALUE;
                    Object obj = c12445i.f52453q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c12445i.f52455s;
                    C9528m0 c9528m0 = f52465h;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C12453q c12453q2 = (C12453q) c9528m0.getValue();
                        if (c12453q2 == null) {
                            return null;
                        }
                        if (System.currentTimeMillis() < c12453q2.m19693b() - 300000) {
                            return c12453q2.m19692a();
                        }
                        c10725c = f52462e;
                        c12445i.f52452p = c10725c;
                        c12445i.f52455s = 1;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r02 = c12445i.f52452p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                r02 = r02;
                                C10725c c10725c2 = r02;
                                m19692a = (String) obj;
                                c10725c = c10725c2;
                                c10725c.m17201f(null);
                                return m19692a;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C10725c) r02).m17201f(null);
                                throw th;
                            }
                        }
                        ?? r22 = c12445i.f52452p;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = r22;
                    }
                    c12453q = (C12453q) c9528m0.getValue();
                    if (c12453q != null) {
                        m19692a = null;
                    } else {
                        if (System.currentTimeMillis() >= c12453q.m19693b() - 300000) {
                            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                            C12446j c12446j = new C12446j(c12453q, null);
                            c12445i.f52452p = c10725c;
                            c12445i.f52455s = 2;
                            Object m13216H = AbstractC7635F.m13216H(executorC10362d, c12446j, c12445i);
                            if (m13216H != enumC2975a) {
                                r02 = c10725c;
                                obj = m13216H;
                                C10725c c10725c22 = r02;
                                m19692a = (String) obj;
                                c10725c = c10725c22;
                            }
                            return enumC2975a;
                        }
                        m19692a = c12453q.m19692a();
                    }
                    c10725c.m17201f(null);
                    return m19692a;
                }
            }
            c12453q = (C12453q) c9528m0.getValue();
            if (c12453q != null) {
            }
            c10725c.m17201f(null);
            return m19692a;
        } catch (Throwable th3) {
            r02 = c10725c;
            th = th3;
            ((C10725c) r02).m17201f(null);
            throw th;
        }
        c12445i = new C12445i(this, interfaceC2717d);
        Object obj2 = c12445i.f52453q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12445i.f52455s;
        C9528m0 c9528m02 = f52465h;
        if (i8 != 0) {
        }
    }
}

package p446z4;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.anilili.MiruroApp;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p091K4.C2613sb;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p317k2.C8991t;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p420w4.C11826u;
import p423w7.C11862s;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12501v;

/* renamed from: z4.J */
/* loaded from: classes3.dex */
public final class C12414J {

    /* renamed from: d */
    public static C6491A f52391d;

    /* renamed from: e */
    public static C6491A f52392e;

    /* renamed from: f */
    public static C12470D f52393f;

    /* renamed from: j */
    public static final C9528m0 f52397j;

    /* renamed from: k */
    public static final C9497U f52398k;

    /* renamed from: l */
    public static final C9528m0 f52399l;

    /* renamed from: m */
    public static final C9497U f52400m;

    /* renamed from: a */
    public static final C12414J f52388a = new C12414J();

    /* renamed from: b */
    public static final C11862s f52389b = AbstractC10102f.m16041H(new C11826u(21));

    /* renamed from: c */
    public static final C10207e f52390c = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: g */
    public static final C10725c f52394g = new C10725c();

    /* renamed from: h */
    public static final C9528m0 f52395h = AbstractC9502Z.m15748b(null);

    /* renamed from: i */
    public static final C9528m0 f52396i = AbstractC9502Z.m15748b(Boolean.FALSE);

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(null);
        f52397j = m15748b;
        f52398k = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(C12428Y.f52418a);
        f52399l = m15748b2;
        f52400m = new C9497U(m15748b2);
    }

    /* renamed from: a */
    public static final Object m19652a(String str, C12408D c12408d) {
        Object m7903z;
        C12425V c12425v;
        String str2;
        C12414J c12414j = f52388a;
        C6491A c6491a = f52392e;
        String str3 = null;
        if (c6491a == null) {
            AbstractC5444k.m9032l("pendingStore");
            throw null;
        }
        String m11275I = c6491a.m11275I();
        if (m11275I != null) {
            try {
                m7903z = (C12425V) f52389b.m19038b(m11275I, C12425V.Companion.serializer());
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            c12425v = (C12425V) m7903z;
        } else {
            c12425v = null;
        }
        if (c12425v == null) {
            throw new IllegalArgumentException("No Simkl sign-in was in progress.");
        }
        C6491A c6491a2 = f52392e;
        if (c6491a2 == null) {
            AbstractC5444k.m9032l("pendingStore");
            throw null;
        }
        c6491a2.m11295g();
        Uri parse = Uri.parse(str);
        if (!AbstractC5444k.m9023c(parse.getQueryParameter("state"), c12425v.f52414a)) {
            throw new IllegalArgumentException("Simkl sign-in state mismatch.");
        }
        String queryParameter = parse.getQueryParameter("error");
        if (queryParameter != null) {
            throw new IllegalStateException((queryParameter.equals("access_denied") ? "Simkl access was not approved." : AbstractC5147m.m8443n("Simkl refused the sign-in (", queryParameter, ").")).toString());
        }
        if (!AbstractC5444k.m9023c(parse.getQueryParameter("iss"), "https://simkl.com")) {
            throw new IllegalArgumentException("The sign-in did not come from Simkl.");
        }
        String queryParameter2 = parse.getQueryParameter("code");
        if (queryParameter2 != null && !AbstractC7049p.m12354c1(queryParameter2)) {
            str3 = queryParameter2;
        }
        if (str3 == null) {
            throw new IllegalArgumentException("Simkl returned no authorization code.");
        }
        C8991t c8991t = new C8991t(14);
        c8991t.m15087A("grant_type", "authorization_code");
        c8991t.m15087A("client_id", "6cb9e1ceb75ce68500b9c2a673a92a24c0fbbde1fe524c1b55b7540352cb090f");
        c8991t.m15087A("code", str3);
        c8991t.m15087A("redirect_uri", "anilili://auth/simkl");
        c8991t.m15087A("code_verifier", c12425v.f52415b);
        C0911j m19658h = m19658h("https://api.simkl.com/oauth2/token", c8991t.m15088C());
        int intValue = ((Number) m19658h.f3268m).intValue();
        String str4 = (String) m19658h.f3269n;
        if (200 <= intValue && intValue < 300) {
            m19659k(m19660l(str4));
            C3057n0.m5402f(C3057n0.f11008a, "auth", "simkl.token_exchange", AbstractC10303E.m16471y("flow", "browser"), 8);
            return c12414j.m19663j(c12408d);
        }
        String m19657g = m19657g(str4);
        if (m19657g == null || (str2 = AbstractC5147m.m8443n(" (", m19657g, ")")) == null) {
            str2 = "";
        }
        throw new IllegalStateException(AbstractC0203L.m513n("Simkl token endpoint HTTP ", intValue, str2).toString());
    }

    /* renamed from: b */
    public static String m19653b() {
        byte[] bArr = new byte[24];
        new SecureRandom().nextBytes(bArr);
        String encodeToString = Base64.encodeToString(bArr, 11);
        AbstractC5444k.m9027g(encodeToString, "let(...)");
        byte[] bArr2 = new byte[48];
        new SecureRandom().nextBytes(bArr2);
        String encodeToString2 = Base64.encodeToString(bArr2, 11);
        AbstractC5444k.m9027g(encodeToString2, "let(...)");
        C6491A c6491a = f52392e;
        if (c6491a == null) {
            AbstractC5444k.m9032l("pendingStore");
            throw null;
        }
        c6491a.m11282S(f52389b.m19039c(C12425V.Companion.serializer(), new C12425V(encodeToString, encodeToString2)));
        C12428Y c12428y = C12428Y.f52418a;
        C9528m0 c9528m0 = f52399l;
        c9528m0.getClass();
        c9528m0.m15773k(null, c12428y);
        Uri.Builder appendQueryParameter = Uri.parse("https://simkl.com/oauth2/authorize").buildUpon().appendQueryParameter("response_type", "code").appendQueryParameter("client_id", "6cb9e1ceb75ce68500b9c2a673a92a24c0fbbde1fe524c1b55b7540352cb090f").appendQueryParameter("redirect_uri", "anilili://auth/simkl").appendQueryParameter("scope", "media:read media:write").appendQueryParameter("state", encodeToString);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = encodeToString2.getBytes(AbstractC7034a.f28353b);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        String encodeToString3 = Base64.encodeToString(messageDigest.digest(bytes), 11);
        AbstractC5444k.m9027g(encodeToString3, "let(...)");
        String uri = appendQueryParameter.appendQueryParameter("code_challenge", encodeToString3).appendQueryParameter("code_challenge_method", "S256").build().toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        return uri;
    }

    /* renamed from: d */
    public static void m19654d() {
        C6491A c6491a = f52391d;
        if (c6491a == null) {
            AbstractC5444k.m9032l("tokenStore");
            throw null;
        }
        c6491a.m11295g();
        C6491A c6491a2 = f52392e;
        if (c6491a2 == null) {
            AbstractC5444k.m9032l("pendingStore");
            throw null;
        }
        c6491a2.m11295g();
        f52395h.m15772i(null);
        f52397j.m15772i(null);
        Boolean bool = Boolean.FALSE;
        C9528m0 c9528m0 = f52396i;
        c9528m0.getClass();
        c9528m0.m15773k(null, bool);
        C12428Y c12428y = C12428Y.f52418a;
        C9528m0 c9528m02 = f52399l;
        c9528m02.getClass();
        c9528m02.m15773k(null, c12428y);
    }

    /* renamed from: e */
    public static void m19655e(MiruroApp miruroApp, C12470D c12470d) {
        Object m7903z;
        C12443g0 c12443g0;
        Context applicationContext = miruroApp.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        f52391d = new C6491A(applicationContext, "simkl_tokens_v1");
        Context applicationContext2 = miruroApp.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext2, "getApplicationContext(...)");
        f52392e = new C6491A(applicationContext2, "simkl_pending_auth_v1");
        f52393f = c12470d;
        C6491A c6491a = f52391d;
        if (c6491a == null) {
            AbstractC5444k.m9032l("tokenStore");
            throw null;
        }
        String m11275I = c6491a.m11275I();
        if (m11275I != null) {
            try {
                m7903z = (C12443g0) f52389b.m19038b(m11275I, C12443g0.Companion.serializer());
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            c12443g0 = (C12443g0) m7903z;
        } else {
            c12443g0 = null;
        }
        C9528m0 c9528m0 = f52395h;
        c9528m0.m15772i(c12443g0);
        Boolean valueOf = Boolean.valueOf(c9528m0.getValue() != null);
        C9528m0 c9528m02 = f52396i;
        c9528m02.getClass();
        c9528m02.m15773k(null, valueOf);
        C12443g0 c12443g02 = (C12443g0) c9528m0.getValue();
        f52397j.m15772i(c12443g02 != null ? c12443g02.f52449d : null);
    }

    /* renamed from: f */
    public static boolean m19656f() {
        return f52395h.getValue() != null;
    }

    /* renamed from: g */
    public static String m19657g(String str) {
        Object m7903z;
        try {
            m7903z = ((C12422S) f52389b.m19038b(str, C12422S.Companion.serializer())).f52413a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        return (String) m7903z;
    }

    /* renamed from: h */
    public static C0911j m19658h(String str, C12501v c12501v) {
        C12470D c12470d = f52393f;
        if (c12470d == null) {
            throw new IllegalArgumentException("SimklAuthManager not initialised");
        }
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "anilili/1.0.30");
        c12472f.m19717g("POST", c12501v);
        C12476J m2010f = c12470d.m19710b(c12472f.m19712b()).m2010f();
        try {
            Integer valueOf = Integer.valueOf(m2010f.f52603p);
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            C0911j c0911j = new C0911j(valueOf, m19744m);
            m2010f.close();
            return c0911j;
        } finally {
        }
    }

    /* renamed from: k */
    public static void m19659k(C12443g0 c12443g0) {
        C6491A c6491a = f52391d;
        if (c6491a == null) {
            AbstractC5444k.m9032l("tokenStore");
            throw null;
        }
        c6491a.m11282S(f52389b.m19039c(C12443g0.Companion.serializer(), c12443g0));
        C9528m0 c9528m0 = f52395h;
        c9528m0.getClass();
        c9528m0.m15773k(null, c12443g0);
        f52397j.m15772i(c12443g0.f52449d);
        Boolean bool = Boolean.TRUE;
        C9528m0 c9528m02 = f52396i;
        c9528m02.getClass();
        c9528m02.m15773k(null, bool);
    }

    /* renamed from: l */
    public static C12443g0 m19660l(String str) {
        C12437d0 c12437d0 = (C12437d0) f52389b.m19038b(str, C12437d0.Companion.serializer());
        String str2 = c12437d0.f52435d;
        if (str2 != null && !AbstractC7049p.m12369r1(str2, new char[]{' '}, 0, 6).contains("media:write")) {
            throw new IllegalArgumentException("Simkl granted read-only access, so nothing could be tracked.");
        }
        return new C12443g0(System.currentTimeMillis() + (c12437d0.f52434c * 1000), c12437d0.f52432a, c12437d0.f52433b, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e1, code lost:
    
        if (r14 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a6, code lost:
    
        if (r14 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0132, code lost:
    
        if (r8.equals("authorization_pending") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0129, code lost:
    
        r14 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00a6 -> B:20:0x003e). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19661c(C12416L c12416l, AbstractC3097c abstractC3097c) {
        C12406B c12406b;
        int i8;
        int i9;
        int i10;
        C12416L c12416l2;
        int i11;
        C12406B c12406b2;
        if (abstractC3097c instanceof C12406B) {
            c12406b = (C12406B) abstractC3097c;
            int i12 = c12406b.f52372t;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c12406b.f52372t = i12 - Integer.MIN_VALUE;
                Object obj = c12406b.f52370r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c12406b.f52372t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    i9 = c12416l.f52406f;
                    if (System.currentTimeMillis() < c12416l.f52405e) {
                    }
                } else if (i8 == 1) {
                    i10 = c12406b.f52369q;
                    c12416l2 = c12406b.f52368p;
                    AbstractC4759u.m7881Y(obj);
                    C8991t c8991t = new C8991t(14);
                    c8991t.m15087A("grant_type", "urn:ietf:params:oauth:grant-type:device_code");
                    c8991t.m15087A("client_id", "6cb9e1ceb75ce68500b9c2a673a92a24c0fbbde1fe524c1b55b7540352cb090f");
                    c8991t.m15087A("device_code", c12416l2.f52404d);
                    C12501v m15088C = c8991t.m15088C();
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C12407C c12407c = new C12407C(m15088C, null);
                    c12406b.f52368p = c12416l2;
                    c12406b.f52369q = i10;
                    c12406b.f52372t = 2;
                    obj = AbstractC7635F.m13216H(executorC10362d, c12407c, c12406b);
                } else {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        C12426W c12426w = new C12426W((String) obj);
                        C9528m0 c9528m0 = f52399l;
                        c9528m0.getClass();
                        c9528m0.m15773k(null, c12426w);
                        return obj;
                    }
                    i10 = c12406b.f52369q;
                    c12416l2 = c12406b.f52368p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (IOException e3) {
                        e = e3;
                        C12406B c12406b3 = c12406b;
                        i11 = i10;
                        c12416l = c12416l2;
                        c12406b2 = c12406b3;
                        C3057n0.f11008a.m5419t("Simkl device poll failed", e);
                        i9 = i11;
                        c12406b = c12406b2;
                        if (System.currentTimeMillis() < c12416l.f52405e) {
                        }
                    }
                    C12406B c12406b4 = c12406b;
                    i11 = i10;
                    c12416l = c12416l2;
                    c12406b2 = c12406b4;
                    try {
                    } catch (IOException e8) {
                        e = e8;
                        C3057n0.f11008a.m5419t("Simkl device poll failed", e);
                        i9 = i11;
                        c12406b = c12406b2;
                        if (System.currentTimeMillis() < c12416l.f52405e) {
                        }
                    }
                    C0911j c0911j = (C0911j) obj;
                    int intValue = ((Number) c0911j.f3268m).intValue();
                    String str = (String) c0911j.f3269n;
                    if (200 > intValue || intValue >= 300) {
                        String m19657g = m19657g(str);
                        if (m19657g != null) {
                            int hashCode = m19657g.hashCode();
                            if (hashCode != -1916631087) {
                                if (hashCode == 772475936) {
                                    if (m19657g.equals("slow_down")) {
                                        i9 = i11 + 5;
                                        c12406b = c12406b2;
                                    }
                                } else if (hashCode == 1612125279 && m19657g.equals("expired_token")) {
                                    throw new C12415K();
                                }
                            }
                            if (System.currentTimeMillis() < c12416l.f52405e) {
                                throw new C12415K();
                            }
                            c12406b.f52368p = c12416l;
                            c12406b.f52369q = i9;
                            c12406b.f52372t = 1;
                            if (AbstractC7635F.m13231l(i9 * 1000, c12406b) != obj2) {
                                c12416l2 = c12416l;
                                i10 = i9;
                                C8991t c8991t2 = new C8991t(14);
                                c8991t2.m15087A("grant_type", "urn:ietf:params:oauth:grant-type:device_code");
                                c8991t2.m15087A("client_id", "6cb9e1ceb75ce68500b9c2a673a92a24c0fbbde1fe524c1b55b7540352cb090f");
                                c8991t2.m15087A("device_code", c12416l2.f52404d);
                                C12501v m15088C2 = c8991t2.m15088C();
                                ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                                C12407C c12407c2 = new C12407C(m15088C2, null);
                                c12406b.f52368p = c12416l2;
                                c12406b.f52369q = i10;
                                c12406b.f52372t = 2;
                                obj = AbstractC7635F.m13216H(executorC10362d2, c12407c2, c12406b);
                            }
                            return obj2;
                        }
                        String m19657g2 = m19657g(str);
                        if (m19657g2 == null) {
                            m19657g2 = "";
                        }
                        throw new IllegalStateException(("Simkl refused the code (HTTP " + intValue + " " + m19657g2 + ").").toString());
                    }
                    m19659k(m19660l(str));
                    C3057n0.m5402f(C3057n0.f11008a, "auth", "simkl.token_exchange", AbstractC10303E.m16471y("flow", "device"), 8);
                    c12406b2.f52368p = null;
                    c12406b2.f52372t = 3;
                    obj = m19663j(c12406b2);
                }
            }
        }
        c12406b = new C12406B(this, abstractC3097c);
        Object obj3 = c12406b.f52370r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c12406b.f52372t;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0056, code lost:
    
        if (r15.m17199d(r0) == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v17, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19662i(String str, AbstractC3097c abstractC3097c) {
        C12410F c12410f;
        int i8;
        C10725c c10725c;
        Throwable th;
        ?? r14;
        C12443g0 c12443g0;
        String str2;
        try {
            if (abstractC3097c instanceof C12410F) {
                c12410f = (C12410F) abstractC3097c;
                int i9 = c12410f.f52383t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12410f.f52383t = i9 - Integer.MIN_VALUE;
                    Object obj = c12410f.f52381r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c12410f.f52383t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c12410f.f52379p = str;
                        c10725c = f52394g;
                        c12410f.f52380q = c10725c;
                        c12410f.f52383t = 1;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r14 = (InterfaceC10723a) c12410f.f52379p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                r14 = r14;
                                str2 = (String) obj;
                                c10725c = r14;
                                c10725c.m17201f(null);
                                return str2;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C10725c) r14).m17201f(null);
                                throw th;
                            }
                        }
                        C10725c c10725c2 = c12410f.f52380q;
                        String str3 = (String) c12410f.f52379p;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = c10725c2;
                        str = str3;
                    }
                    c12443g0 = (C12443g0) f52395h.getValue();
                    if (c12443g0 != null) {
                        str2 = null;
                    } else {
                        str2 = c12443g0.f52446a;
                        if (AbstractC5444k.m9023c(str2, str) || System.currentTimeMillis() >= c12443g0.f52448c - 600000) {
                            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                            C12411G c12411g = new C12411G(c12443g0, null);
                            c12410f.f52379p = c10725c;
                            c12410f.f52380q = null;
                            c12410f.f52383t = 2;
                            Object m13216H = AbstractC7635F.m13216H(executorC10362d, c12411g, c12410f);
                            if (m13216H != enumC2975a) {
                                C10725c c10725c3 = c10725c;
                                obj = m13216H;
                                r14 = c10725c3;
                                str2 = (String) obj;
                                c10725c = r14;
                            }
                            return enumC2975a;
                        }
                    }
                    c10725c.m17201f(null);
                    return str2;
                }
            }
            c12443g0 = (C12443g0) f52395h.getValue();
            if (c12443g0 != null) {
            }
            c10725c.m17201f(null);
            return str2;
        } catch (Throwable th3) {
            C10725c c10725c4 = c10725c;
            th = th3;
            r14 = c10725c4;
            ((C10725c) r14).m17201f(null);
            throw th;
        }
        c12410f = new C12410F(this, abstractC3097c);
        Object obj2 = c12410f.f52381r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12410f.f52383t;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(11:5|6|7|(1:(1:10)(2:28|29))(3:30|31|(1:33))|11|12|(1:14)|15|(1:17)|18|(2:20|21)(3:23|(1:25)|26)))|36|6|7|(0)(0)|11|12|(0)|15|(0)|18|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0027, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0042, code lost:
    
        r5 = p174U3.AbstractC4759u.m7903z(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19663j(AbstractC3097c abstractC3097c) {
        C12412H c12412h;
        int i8;
        Object m7903z;
        Throwable m1988a;
        String str;
        if (abstractC3097c instanceof C12412H) {
            c12412h = (C12412H) abstractC3097c;
            int i9 = c12412h.f52387r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12412h.f52387r = i9 - Integer.MIN_VALUE;
                Object obj = c12412h.f52385p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12412h.f52387r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2613sb c2613sb = C2613sb.f9380a;
                    c12412h.f52387r = 1;
                    obj = c2613sb.m4855a(c12412h);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                m7903z = (String) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("Simkl account lookup failed", m1988a);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                str = (String) m7903z;
                if (str != null) {
                    return f52397j.getValue();
                }
                C12443g0 c12443g0 = (C12443g0) f52395h.getValue();
                if (c12443g0 != null) {
                    m19659k(C12443g0.m19677a(c12443g0, str));
                }
                return str;
            }
        }
        c12412h = new C12412H(this, abstractC3097c);
        Object obj2 = c12412h.f52385p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12412h.f52387r;
        if (i8 != 0) {
        }
        m7903z = (String) obj2;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
        if (m7903z instanceof C0913l) {
        }
        str = (String) m7903z;
        if (str != null) {
        }
    }
}

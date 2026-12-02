package p446z4;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.anilili.MiruroApp;
import java.security.SecureRandom;
import p041E6.C0913l;
import p082J4.AbstractC1922p;
import p082J4.C1907a;
import p082J4.C1912f;
import p166T3.C4503d;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7049p;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p395t2.AbstractC10980c;

/* renamed from: z4.e */
/* loaded from: classes.dex */
public final class C12438e {

    /* renamed from: a */
    public static final C12438e f52436a = new C12438e();

    /* renamed from: b */
    public static C6491A f52437b;

    /* renamed from: c */
    public static Context f52438c;

    /* renamed from: d */
    public static String f52439d;

    /* renamed from: e */
    public static final C9528m0 f52440e;

    /* renamed from: f */
    public static final C9497U f52441f;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(null);
        f52440e = m15748b;
        f52441f = new C9497U(m15748b);
    }

    /* renamed from: a */
    public static String m19666a() {
        byte[] bArr = new byte[24];
        new SecureRandom().nextBytes(bArr);
        String encodeToString = Base64.encodeToString(bArr, 11);
        f52439d = encodeToString;
        String uri = Uri.parse("https://anilist.co/api/v2/oauth/authorize").buildUpon().appendQueryParameter("client_id", "45552").appendQueryParameter("response_type", "token").appendQueryParameter("state", encodeToString).build().toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        return uri;
    }

    /* renamed from: b */
    public static void m19667b(boolean z8) {
        C6491A c6491a = f52437b;
        if (c6491a == null) {
            AbstractC5444k.m9032l("tokenStore");
            throw null;
        }
        c6491a.m11295g();
        f52440e.m15772i(null);
        f52439d = null;
        C1912f c1912f = C1912f.f6914a;
        Context context = f52438c;
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        C1912f.m3943a(context);
        if (z8) {
            C4503d c4503d = AbstractC1922p.f6944a;
            Context context2 = f52438c;
            if (context2 != null) {
                AbstractC1922p.m3962b(context2);
            } else {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
        }
    }

    /* renamed from: c */
    public static String m19668c() {
        String str = (String) f52440e.getValue();
        if (str == null) {
            return null;
        }
        if (!AbstractC12440f.m19674a(str)) {
            return str;
        }
        m19667b(false);
        return null;
    }

    /* renamed from: d */
    public static String m19669d(String str) {
        AbstractC5444k.m9028h(str, "url");
        String str2 = f52439d;
        if (str2 == null) {
            return null;
        }
        return m19673h(str, str2);
    }

    /* renamed from: e */
    public static void m19670e(MiruroApp miruroApp) {
        Context applicationContext = miruroApp.getApplicationContext();
        f52438c = applicationContext;
        if (applicationContext == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        C6491A c6491a = new C6491A(applicationContext, "anilist_token_v2");
        f52437b = c6491a;
        String m11275I = c6491a.m11275I();
        if (m11275I == null || AbstractC12440f.m19674a(m11275I)) {
            m11275I = null;
        }
        C9528m0 c9528m0 = f52440e;
        c9528m0.m15772i(m11275I);
        if (c9528m0.getValue() == null) {
            C6491A c6491a2 = f52437b;
            if (c6491a2 != null) {
                c6491a2.m11295g();
            } else {
                AbstractC5444k.m9032l("tokenStore");
                throw null;
            }
        }
    }

    /* renamed from: f */
    public static boolean m19671f(String str) {
        Object m7903z;
        String fragment;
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
        if (uri == null) {
            return false;
        }
        return (AbstractC5444k.m9023c(uri.getScheme(), "http") || AbstractC5444k.m9023c(uri.getScheme(), "https")) && AbstractC5444k.m9023c(uri.getHost(), "localhost") && (fragment = uri.getFragment()) != null && AbstractC7049p.m12340O0(fragment, "access_token=", false);
    }

    /* renamed from: g */
    public static void m19672g(String str) {
        String m17932n = AbstractC10980c.m17932n(str, "token", str);
        if (m17932n.length() <= 0) {
            throw new IllegalArgumentException("AniList returned an empty token");
        }
        C6491A c6491a = f52437b;
        if (c6491a == null) {
            AbstractC5444k.m9032l("tokenStore");
            throw null;
        }
        c6491a.m11282S(m17932n);
        C9528m0 c9528m0 = f52440e;
        c9528m0.getClass();
        c9528m0.m15773k(null, m17932n);
        f52439d = null;
        C1912f c1912f = C1912f.f6914a;
        Context context = f52438c;
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        C1912f.m3943a(context);
        C4503d c4503d = AbstractC1922p.f6944a;
        Context context2 = f52438c;
        if (context2 == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AbstractC1922p.m3962b(context2);
        C4503d c4503d2 = C1907a.f6882a;
        Context context3 = f52438c;
        if (context3 != null) {
            C1907a.m3940a(context3);
        } else {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
    }

    /* renamed from: h */
    public static String m19673h(String str, String str2) {
        String queryParameter;
        if (!m19671f(str)) {
            return null;
        }
        String fragment = Uri.parse(str).getFragment();
        if (fragment == null) {
            fragment = "";
        }
        Uri parse = Uri.parse("http://localhost/?".concat(fragment));
        if (!AbstractC5444k.m9023c(parse.getQueryParameter("state"), str2) || (queryParameter = parse.getQueryParameter("access_token")) == null || AbstractC7049p.m12354c1(queryParameter)) {
            return null;
        }
        return queryParameter;
    }
}

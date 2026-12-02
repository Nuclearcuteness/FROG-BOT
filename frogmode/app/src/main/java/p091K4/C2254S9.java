package p091K4;

import java.io.IOException;
import java.util.regex.Pattern;
import p041E6.C0913l;
import p041E6.C0914m;
import p068H7.C1497g;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p333m0.AbstractC10108l;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11862s;
import p423w7.C11869z;
import p446z4.AbstractC12440f;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12481b;

/* renamed from: K4.S9 */
/* loaded from: classes.dex */
public final class C2254S9 {

    /* renamed from: e */
    public static final C12468B f8181e;

    /* renamed from: a */
    public final C12470D f8182a;

    /* renamed from: b */
    public final C11862s f8183b;

    /* renamed from: c */
    public final String f8184c = "https://api.opensubtitles.com/api/v1";

    /* renamed from: d */
    public volatile String f8185d;

    static {
        Pattern pattern = C12468B.f52508d;
        f8181e = AbstractC12474H.m19727g("application/json; charset=utf-8");
    }

    public C2254S9(C12470D c12470d, C11862s c11862s) {
        this.f8182a = c12470d;
        this.f8183b = c11862s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r2 == null) goto L33;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C11869z m4407a(C1497g c1497g) {
        Object m7903z;
        Object m7903z2;
        String str;
        C12476J m2010f = this.f8182a.m19710b(c1497g).m2010f();
        try {
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            if (m2010f.m19739e()) {
                try {
                    m7903z = AbstractC11858o.m19053j(this.f8183b.m19040d(m19744m));
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    throw new IOException("OpenSubtitles returned an invalid response.", m1988a);
                }
                C11869z c11869z = (C11869z) m7903z;
                m2010f.close();
                return c11869z;
            }
            if (m2010f.f52603p == 401) {
                this.f8185d = null;
            }
            try {
                AbstractC11857n abstractC11857n = (AbstractC11857n) AbstractC11858o.m19053j(this.f8183b.m19040d(m19744m)).get("message");
                m7903z2 = abstractC11857n != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n)) : null;
            } catch (Throwable th2) {
                m7903z2 = AbstractC4759u.m7903z(th2);
            }
            if (m7903z2 instanceof C0913l) {
                m7903z2 = null;
            }
            String str2 = (String) m7903z2;
            if (str2 != null) {
                str = AbstractC7049p.m12354c1(str2) ? null : str2;
            }
            str = "OpenSubtitles HTTP " + m2010f.f52603p;
            throw new IOException(str);
        } finally {
        }
    }

    /* renamed from: b */
    public final boolean m4408b() {
        String str = this.f8185d;
        if (str == null || AbstractC12440f.m19674a(str)) {
            str = null;
        }
        return str != null;
    }

    /* renamed from: c */
    public final void m4409c(String str, String str2) {
        String m19048e;
        AbstractC5444k.m9028h(str, "username");
        AbstractC5444k.m9028h(str2, "password");
        if (AbstractC7049p.m12354c1("")) {
            throw new IllegalStateException("OpenSubtitles is not configured in this build. Add a free API consumer key first.");
        }
        if (AbstractC7049p.m12354c1(str)) {
            throw new IllegalArgumentException("Enter your OpenSubtitles username.");
        }
        if (AbstractC7049p.m12354c1(str2)) {
            throw new IllegalArgumentException("Enter your OpenSubtitles password.");
        }
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16139r0(c11837a, "username", AbstractC7049p.m12333E1(str).toString());
        AbstractC10108l.m16139r0(c11837a, "password", str2);
        C12473G m19748d = C12481b.m19748d(c11837a.m19033a().toString(), f8181e);
        C12472F m4410d = m4410d(this.f8184c.concat("/login"));
        m4410d.m19717g("POST", m19748d);
        AbstractC11857n abstractC11857n = (AbstractC11857n) m4407a(m4410d.m19712b()).get("token");
        if (abstractC11857n != null && (m19048e = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n))) != null) {
            if (AbstractC7049p.m12354c1(m19048e)) {
                m19048e = null;
            }
            if (m19048e != null) {
                this.f8185d = m19048e;
                return;
            }
        }
        throw new IOException("OpenSubtitles did not return a login token.");
    }

    /* renamed from: d */
    public final C12472F m4410d(String str) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("Accept", "application/json");
        c12472f.m19715e("Api-Key", "");
        c12472f.m19715e("User-Agent", "Frog Anime v1.0.30");
        String str2 = this.f8185d;
        if (str2 != null) {
            if (AbstractC7049p.m12354c1(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                c12472f.m19715e("Authorization", "Bearer ".concat(str2));
            }
        }
        return c12472f;
    }
}

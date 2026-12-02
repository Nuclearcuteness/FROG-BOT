package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.SourcesResult;
import java.util.Iterator;
import java.util.regex.Pattern;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.C1157z;
import p174U3.AbstractC4759u;
import p181V1.AbstractC4881d;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p414v7.C11557A;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12481b;

/* renamed from: K4.i0 */
/* loaded from: classes.dex */
public final class C2462i0 {

    /* renamed from: e */
    public static final C12468B f8918e;

    /* renamed from: a */
    public final C12470D f8919a;

    /* renamed from: b */
    public final C11862s f8920b;

    /* renamed from: c */
    public volatile C2448h0 f8921c;

    /* renamed from: d */
    public final Object f8922d = new Object();

    static {
        Pattern pattern = C12468B.f52508d;
        f8918e = AbstractC12474H.m19727g("application/json");
    }

    public C2462i0(C12470D c12470d, C11862s c11862s) {
        this.f8919a = c12470d;
        this.f8920b = c11862s;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0911j m4677a(String str, String str2) {
        Object m7903z;
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "application/json");
        c12472f.m19715e("Referer", "https://anichan.to/");
        if (str2 != null) {
            c12472f.m19715e("Cookie", str2);
        }
        c12472f.m19714d();
        C12476J m2010f = this.f8919a.m19710b(c12472f.m19712b()).m2010f();
        Object obj = null;
        try {
            try {
                C11862s c11862s = this.f8920b;
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
                Object m19040d = c11862s.m19040d(m19744m);
                m7903z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
            } finally {
                if (m7903z instanceof C0913l) {
                }
                C0911j c0911j = new C0911j(Integer.valueOf(m2010f.f52603p), (C11869z) obj);
                m2010f.close();
                return c0911j;
            }
            if (m7903z instanceof C0913l) {
                obj = m7903z;
            }
            C0911j c0911j2 = new C0911j(Integer.valueOf(m2010f.f52603p), (C11869z) obj);
            m2010f.close();
            return c0911j2;
        } finally {
        }
    }

    /* renamed from: b */
    public final String m4678b() {
        Object obj;
        Object m7903z;
        Double d8;
        synchronized (this.f8922d) {
            C2448h0 c2448h0 = this.f8921c;
            Long l8 = null;
            if (c2448h0 != null) {
                if (System.currentTimeMillis() >= c2448h0.m4662b()) {
                    c2448h0 = null;
                }
                if (c2448h0 != null) {
                    return c2448h0.m4661a();
                }
            }
            C12472F c12472f = new C12472F();
            c12472f.m19719i("https://anichan.to/api/watch/session");
            c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
            c12472f.m19715e("Referer", "https://anichan.to/");
            c12472f.m19717g("POST", C12481b.m19748d("{\"token\":\"\"}", f8918e));
            C12476J m2010f = this.f8919a.m19710b(c12472f.m19712b()).m2010f();
            try {
                if (!m2010f.m19739e()) {
                    throw new IllegalStateException(("AniChan session refused with HTTP " + m2010f.f52603p).toString());
                }
                Iterator it = m2010f.f52605r.m19773m("Set-Cookie").iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (AbstractC7056w.m12391I0((String) obj, "anichan_ws=", false)) {
                        break;
                    }
                }
                String str = (String) obj;
                if (str == null) {
                    throw new IllegalStateException("AniChan session response carried no anichan_ws cookie");
                }
                String m12376y1 = AbstractC7049p.m12376y1(';', str, str);
                try {
                    C11862s c11862s = this.f8920b;
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    Object m19040d = c11862s.m19040d(m19744m);
                    m7903z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                C11869z c11869z = (C11869z) m7903z;
                if (c11869z != null) {
                    Object obj2 = c11869z.get("exp");
                    AbstractC11841E abstractC11841E = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                    if (abstractC11841E != null) {
                        C11557A c11557a = AbstractC11858o.f50173a;
                        d8 = AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
                    } else {
                        d8 = null;
                    }
                    if (d8 != null) {
                        l8 = Long.valueOf((long) (d8.doubleValue() * 1000));
                    }
                }
                this.f8921c = new C2448h0((l8 != null ? l8.longValue() : System.currentTimeMillis() + 7200000) - 60000, m12376y1);
                m2010f.close();
                return m12376y1;
            } finally {
            }
        }
    }

    /* renamed from: c */
    public final SourcesResult m4679c(Media media, String str, int i8) {
        AbstractC5444k.m9028h(media, "media");
        AbstractC5444k.m9028h(str, "audio");
        String str2 = str.equalsIgnoreCase("dub") ? "dub" : "sub";
        StringBuilder m517r = AbstractC0203L.m517r(media.getId(), i8, "https://anichan.to/api/watch/servers?anilistId=", "&ep=", "&category=");
        m517r.append(str2);
        String sb = m517r.toString();
        C0911j m4677a = m4677a(sb, m4678b());
        int intValue = ((Number) m4677a.f3268m).intValue();
        C11869z c11869z = (C11869z) m4677a.f3269n;
        if (intValue == 401) {
            synchronized (this.f8922d) {
                this.f8921c = null;
            }
            C0911j m4677a2 = m4677a(sb, m4678b());
            intValue = ((Number) m4677a2.f3268m).intValue();
            c11869z = (C11869z) m4677a2.f3269n;
        }
        if (intValue == 200) {
            Object obj = c11869z != null ? (AbstractC11857n) c11869z.get("servers") : null;
            C11849f c11849f = obj instanceof C11849f ? (C11849f) obj : null;
            if (c11849f == null) {
                c11849f = new C11849f(C1157z.f3959m);
            }
            return AbstractC4881d.m8091Y(c11849f);
        }
        throw new IllegalStateException(("AniChan HTTP " + intValue + " for episode " + i8).toString());
    }
}

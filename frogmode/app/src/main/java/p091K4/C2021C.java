package p091K4;

import com.anilili.data.model.StreamItem;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p005A4.AbstractC0165m;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p050F6.C1127I;
import p050F6.C1157z;
import p068H7.C1497g;
import p070I0.C1633q;
import p100L4.C2792A;
import p129P.AbstractC3488b;
import p136P7.C3591m;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6901l;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p304j$.util.Map;
import p311j5.AbstractC8939a;
import p349o.AbstractC10303E;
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
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12481b;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: K4.C */
/* loaded from: classes.dex */
public final class C2021C {

    /* renamed from: f */
    public static final C2699z f7318f = new C2699z();

    /* renamed from: g */
    public static final C12468B f7319g;

    /* renamed from: h */
    public static final Set f7320h;

    /* renamed from: i */
    public static final List f7321i;

    /* renamed from: a */
    public final C12470D f7322a;

    /* renamed from: b */
    public final C11862s f7323b;

    /* renamed from: c */
    public final String f7324c;

    /* renamed from: d */
    public final InterfaceC5040a f7325d;

    /* renamed from: e */
    public final InterfaceC5040a f7326e;

    static {
        Pattern pattern = C12468B.f52508d;
        f7319g = AbstractC12474H.m19727g("application/json");
        f7320h = AbstractC1130L.m2244W(EnumC7048o.f28389n, EnumC7048o.f28391p);
        f7321i = AbstractC1148q.m2345h0("vidstreaming", "gogo", "playgo1.cc", "playtaku", "vidcloud");
    }

    public C2021C(C12470D c12470d, C11862s c11862s) {
        C2685y c2685y = C2685y.f9614u;
        C1633q c1633q = new C1633q(0, f7318f, C2699z.class, "secureToken", "secureToken()Ljava/lang/String;", 0, 3);
        this.f7322a = c12470d;
        this.f7323b = c11862s;
        this.f7324c = "https://slwatch.co";
        this.f7325d = c2685y;
        this.f7326e = c1633q;
    }

    /* renamed from: a */
    public static String m4181a(String str, byte[] bArr, byte[] bArr2, boolean z8) {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(z8 ? 1 : 2, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(bArr));
        if (z8) {
            byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
            AbstractC5444k.m9027g(bytes, "getBytes(...)");
            byte[] doFinal = cipher.doFinal(bytes);
            AbstractC5444k.m9027g(doFinal, "doFinal(...)");
            C3591m c3591m = C3591m.f12992p;
            return C2792A.m5116v(doFinal).mo6591a();
        }
        C3591m c3591m2 = C3591m.f12992p;
        C3591m m5105j = C2792A.m5105j(str);
        if (m5105j == null) {
            throw new IllegalArgumentException("Invalid Base64");
        }
        byte[] doFinal2 = cipher.doFinal(m5105j.mo6604r());
        AbstractC5444k.m9027g(doFinal2, "doFinal(...)");
        return new String(doFinal2, AbstractC7034a.f28352a);
    }

    /* renamed from: b */
    public static String m4182b(String str, String str2) {
        Object obj;
        C6901l c6901l = new C6901l(C7047n.m12321c(AbstractC8939a.m14908b("<(?:body|div)\\b[^>]*\\bclass\\s*=\\s*([\\\"'])(.*?)\\1[^>]*>", f7320h), str));
        loop0: while (true) {
            if (!c6901l.hasNext()) {
                obj = null;
                break;
            }
            obj = c6901l.next();
            C7045l c7045l = (C7045l) obj;
            if (str2.equals("body") && AbstractC7056w.m12391I0(c7045l.m12319c(), "<body", true)) {
                break;
            }
            List m12328h = AbstractC8939a.m14907a("\\s+").m12328h((CharSequence) ((C1127I) c7045l.m12317a()).get(2), 0);
            if (!(m12328h instanceof Collection) || !m12328h.isEmpty()) {
                Iterator it = m12328h.iterator();
                while (it.hasNext()) {
                    if (AbstractC7056w.m12384B0((String) it.next(), str2, true)) {
                        break loop0;
                    }
                }
            }
        }
        C7045l c7045l2 = (C7045l) obj;
        String str3 = c7045l2 != null ? (String) ((C1127I) c7045l2.m12317a()).get(2) : null;
        return str3 == null ? "" : str3;
    }

    /* renamed from: c */
    public static byte[] m4183c(String str, String str2) {
        String m12374w1 = AbstractC7049p.m12374w1(str, str2, "");
        int length = m12374w1.length();
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                break;
            }
            if (!Character.isDigit(m12374w1.charAt(i8))) {
                m12374w1 = m12374w1.substring(0, i8);
                AbstractC5444k.m9027g(m12374w1, "substring(...)");
                break;
            }
            i8++;
        }
        byte[] bytes = m12374w1.getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        return bytes;
    }

    /* renamed from: e */
    public static String m4184e(String str, String str2) {
        String str3;
        String str4;
        String quote = Pattern.quote(str2);
        String m378A = AbstractC0165m.m378A(quote, "quote(...)", "\\\"", quote, "\\\"\\s*:\\s*\\\"([^\\\"]+)\\\"");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        C7047n c7047n = new C7047n(m378A, enumC7048o);
        String quote2 = Pattern.quote(str2);
        Iterator it = AbstractC1148q.m2345h0(c7047n, new C7047n(AbstractC0165m.m378A(quote2, "quote(...)", "\\\\\\\"", quote2, "\\\\\\\"\\s*:\\s*\\\\\\\"([^\\\"]+)\\\\\\\""), enumC7048o)).iterator();
        do {
            str3 = null;
            if (!it.hasNext()) {
                break;
            }
            C7045l m12323b = ((C7047n) it.next()).m12323b(str, 0);
            if (m12323b != null && (str4 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
                str3 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str4, "\\u0026", "&", false), "\\/", "/", false);
            }
        } while (str3 == null);
        return str3;
    }

    /* renamed from: f */
    public static String m4185f(String str, C11869z c11869z) {
        String m4185f;
        String m4187i = m4187i(str, c11869z);
        if (m4187i != null) {
            return m4187i;
        }
        for (Object obj : c11869z.f50184m.values()) {
            if (obj instanceof C11869z) {
                String m4185f2 = m4185f(str, (C11869z) obj);
                if (m4185f2 != null) {
                    return m4185f2;
                }
            } else if (obj instanceof C11849f) {
                for (AbstractC11857n abstractC11857n : (Iterable) obj) {
                    C11869z c11869z2 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
                    if (c11869z2 != null && (m4185f = m4185f(str, c11869z2)) != null) {
                        return m4185f;
                    }
                }
            } else {
                continue;
            }
        }
        return null;
    }

    /* renamed from: h */
    public static String m4186h(String str, String str2) {
        if (str2 == null || AbstractC7049p.m12354c1(str2)) {
            str2 = null;
        }
        if (AbstractC7049p.m12354c1(str)) {
            str = null;
        }
        return AbstractC1147p.m2306R0(AbstractC1147p.m2295G0(AbstractC1145n.m2276j0(new String[]{"MKissa", str2, str})), " ", null, null, 0, null, null, 62);
    }

    /* renamed from: i */
    public static String m4187i(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }

    /* renamed from: p */
    public static StreamItem m4188p(String str, String str2, String str3, String str4, String str5, Map map) {
        return new StreamItem(str, str2, str3, str4, str5, false, null, null, null, map, false, 0L, null, null, 15616, null);
    }

    /* renamed from: d */
    public final C1993A m4189d(C1497g c1497g) {
        C12476J m2010f = this.f7322a.m19710b(c1497g).m2010f();
        try {
            if (!m2010f.m19739e()) {
                throw new IllegalStateException(("External host returned HTTP " + m2010f.f52603p).toString());
            }
            String str = ((C12505z) m2010f.f52600m.f5254b).f52740i;
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            C1993A c1993a = new C1993A(str, m19744m);
            m2010f.close();
            return c1993a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(m2010f, th);
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public final String m4190g(String str, Map map) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19714d();
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        Map.EL.forEach(map, new C2671x(new C2007B(c12472f, 0), 0));
        return m4189d(c12472f.m19712b()).m4153a();
    }

    /* renamed from: j */
    public final List m4191j(String str, String str2, String str3) {
        Object m7903z;
        Object obj = C1157z.f3959m;
        AbstractC5444k.m9028h(str2, "sourceName");
        AbstractC5444k.m9028h(str3, "audio");
        try {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            List list = f7321i;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC7049p.m12340O0(lowerCase, (CharSequence) it.next(), false)) {
                        m7903z = m4193l(str, str2, str3);
                        break;
                    }
                }
            }
            if (AbstractC7049p.m12340O0(lowerCase, "dood", false)) {
                m7903z = AbstractC1148q.m2347j0(m4192k(str, str2, str3));
            } else {
                if (!AbstractC7049p.m12340O0(lowerCase, "ok.ru", false) && !AbstractC7049p.m12340O0(lowerCase, "okru", false)) {
                    m7903z = AbstractC7049p.m12340O0(lowerCase, "mp4upload.com", false) ? m4194m(str, str2, str3) : AbstractC7049p.m12340O0(lowerCase, "streamlare.com", false) ? m4196o(str, str2, str3) : obj;
                }
                m7903z = m4195n(str, str2, str3);
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            obj = m7903z;
        }
        return (List) obj;
    }

    /* renamed from: k */
    public final StreamItem m4192k(String str, String str2, String str3) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19714d();
        C1993A m4189d = m4189d(c12472f.m19712b());
        String m4154b = m4189d.m4154b();
        C7045l m12323b = AbstractC8939a.m14907a("/pass_md5/[^'\\\"\\s<]+").m12323b(m4189d.m4153a(), 0);
        if (m12323b != null) {
            String m12319c = m12323b.m12319c();
            URI uri = new URI(m4154b);
            String m8428G = AbstractC5147m.m8428G(uri.getScheme(), "://", uri.getRawAuthority());
            String m4161a = AbstractC2017B9.m4161a(m8428G, m12319c);
            String m12375x1 = AbstractC7049p.m12375x1('/', m4161a, m4161a);
            String obj = AbstractC7049p.m12333E1(m4190g(m4161a, AbstractC1125G.m2225d0(new C0911j("Referer", m4154b)))).toString();
            if (AbstractC7056w.m12391I0(obj, "http://", false) || AbstractC7056w.m12391I0(obj, "https://", false)) {
                C7045l m12323b2 = AbstractC8939a.m14907a("\\b\\d{3,4}p\\b").m12323b(AbstractC7049p.m12377z1(AbstractC7049p.m12374w1(m4189d.m4153a(), "<title>", ""), "</title>", ""), 0);
                String m12319c2 = m12323b2 != null ? m12323b2.m12319c() : null;
                String str4 = obj + this.f7326e.mo15a() + "?token=" + m12375x1 + "&expiry=" + this.f7325d.mo15a();
                if (m12319c2 == null) {
                    m12319c2 = "Doodstream";
                }
                return m4188p(str4, "mp4", m4186h(str2, m12319c2), str3, m8428G.concat("/"), AbstractC1125G.m2226e0(new C0911j("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36"), new C0911j("Referer", m8428G.concat("/"))));
            }
        }
        return null;
    }

    /* renamed from: l */
    public final List m4193l(String str, String str2, String str3) {
        C7045l m12323b;
        String m4187i;
        String m4187i2;
        StreamItem m4188p;
        C1119A c1119a = C1119A.f3913m;
        String m4190g = m4190g(str, c1119a);
        byte[] m4183c = m4183c(m4182b(m4190g, "wrapper"), "container-");
        byte[] m4183c2 = m4183c(m4182b(m4190g, "body"), "container-");
        byte[] m4183c3 = m4183c(m4182b(m4190g, "videocontent"), "videocontent-");
        int length = m4183c.length;
        List<AbstractC11857n> list = C1157z.f3959m;
        if (length != 0 && m4183c2.length != 0 && m4183c3.length != 0 && (m12323b = AbstractC8939a.m14908b("<script\\b[^>]*\\bdata-value\\s*=\\s*([\\\"']).*?\\1[^>]*>", f7320h).m12323b(m4190g, 0)) != null) {
            String m4181a = m4181a(AbstractC2017B9.m4164d(m12323b.m12319c(), "data-value"), m4183c, m4183c2, false);
            String m12373v1 = AbstractC7049p.m12373v1('&', m4181a, m4181a);
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, str);
            C12505z m19777d = c12504y.m19777d();
            String m19793h = m19777d.m19793h("id");
            if (m19793h != null) {
                String m4181a2 = m4181a(m19793h, m4183c, m4183c2, true);
                String str4 = m19777d.f52732a + "://" + m19777d.f52735d;
                StringBuilder sb = new StringBuilder();
                sb.append(str4);
                sb.append("/encrypt-ajax.php?id=");
                sb.append(m4181a2);
                sb.append("&");
                sb.append(m12373v1);
                String m4190g2 = m4190g(AbstractC5147m.m8448s(sb, "&alias=", m19793h), AbstractC1125G.m2225d0(new C0911j("X-Requested-With", "XMLHttpRequest")));
                C11862s c11862s = this.f7323b;
                AbstractC11857n m19040d = c11862s.m19040d(m4190g2);
                C11869z c11869z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                if (c11869z != null && (m4187i = m4187i("data", c11869z)) != null) {
                    AbstractC11857n m19040d2 = c11862s.m19040d(m4181a(m4187i, m4183c, m4183c3, false));
                    C11869z c11869z2 = m19040d2 instanceof C11869z ? (C11869z) m19040d2 : null;
                    AbstractC11857n abstractC11857n = c11869z2 != null ? (AbstractC11857n) c11869z2.get("source") : null;
                    List list2 = abstractC11857n instanceof C11849f ? (C11849f) abstractC11857n : null;
                    if (list2 != null) {
                        list = list2;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (AbstractC11857n abstractC11857n2 : list) {
                        C11869z c11869z3 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                        if (c11869z3 == null || (m4187i2 = m4187i("file", c11869z3)) == null) {
                            m4188p = null;
                        } else {
                            String str5 = "hls";
                            if (!AbstractC7056w.m12384B0(m4187i("type", c11869z3), "hls", true) && !AbstractC7049p.m12340O0(m4187i2, ".m3u8", true)) {
                                str5 = AbstractC7049p.m12340O0(m4187i2, ".mpd", true) ? "dash" : "mp4";
                            }
                            m4188p = m4188p(m4187i2, str5, m4186h(str2, m4187i("label", c11869z3)), str3, str, c1119a);
                        }
                        if (m4188p != null) {
                            arrayList.add(m4188p);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return list;
    }

    /* renamed from: m */
    public final List m4194m(String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        String m4190g = m4190g(str, AbstractC1125G.m2225d0(new C0911j("Referer", "https://mp4upload.com/")));
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        Iterator it = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC8939a.m14909c("<script\\b[^>]*>([\\s\\S]*?)</script>"), m4190g), new C2601s(1))).iterator();
        while (true) {
            str4 = null;
            if (!it.hasNext()) {
                str5 = null;
                break;
            }
            str5 = (String) it.next();
            if (AbstractC2049E.m4223a(str5)) {
                str5 = AbstractC2049E.m4224b(str5);
            } else if (!AbstractC7049p.m12340O0(str5, "player.src", false) && !AbstractC7049p.m12340O0(str5, ".src(", false)) {
                str5 = null;
            }
            if (str5 != null) {
                break;
            }
        }
        C1157z c1157z = C1157z.f3959m;
        if (str5 == null) {
            return c1157z;
        }
        Iterator it2 = AbstractC1148q.m2345h0(AbstractC8939a.m14907a("\\.src\\(\\s*\\{?[\\s\\S]*?src\\s*:\\s*[\\\"']([^\\\"']+)"), AbstractC8939a.m14907a("\\.src\\(\\s*[\\\"']([^\\\"']+)"), AbstractC8939a.m14907a("\\bfile\\s*:\\s*[\\\"']([^\\\"']+)")).iterator();
        while (true) {
            if (!it2.hasNext()) {
                str6 = null;
                break;
            }
            C7045l m12323b = ((C7047n) it2.next()).m12323b(str5, 0);
            str6 = m12323b != null ? (String) ((C1127I) m12323b.m12317a()).get(1) : null;
            if (str6 != null) {
                break;
            }
        }
        if (str6 == null) {
            return c1157z;
        }
        String m12388F0 = AbstractC7056w.m12388F0(str6, "\\/", "/", false);
        EnumC7048o enumC7048o2 = EnumC7048o.f28389n;
        C7045l m12323b2 = AbstractC8939a.m14909c("\\bHEIGHT\\s*=\\s*(\\d+)").m12323b(str5, 0);
        if (m12323b2 != null && (str7 = (String) ((C1127I) m12323b2.m12317a()).get(1)) != null) {
            str4 = str7.concat("p");
        }
        String str8 = AbstractC7049p.m12340O0(m12388F0, ".m3u8", true) ? "hls" : "mp4";
        if (str4 == null) {
            str4 = "auto";
        }
        return AbstractC4759u.m7871M(m4188p(m12388F0, str8, m4186h(str2, "MP4Upload ".concat(str4)), str3, "https://mp4upload.com/", AbstractC10303E.m16471y("Referer", "https://mp4upload.com/")));
    }

    /* renamed from: n */
    public final List m4195n(String str, String str2, String str3) {
        C1119A c1119a = C1119A.f3913m;
        C7045l m12323b = AbstractC8939a.m14908b("<div\\b[^>]*\\bdata-options\\s*=\\s*([\\\"']).*?\\1[^>]*>", f7320h).m12323b(m4190g(str, c1119a), 0);
        if (m12323b == null) {
            return C1157z.f3959m;
        }
        String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC2017B9.m4164d(m12323b.m12319c(), "data-options"), "\\u0026", "&", false), "\\/", "/", false);
        String m4184e = m4184e(m12388F0, "ondemandHls");
        if (m4184e != null) {
            return AbstractC4759u.m7871M(m4188p(m4184e, "hls", m4186h(str2, "Ok.ru HLS"), str3, str, c1119a));
        }
        String m4184e2 = m4184e(m12388F0, "ondemandDash");
        if (m4184e2 != null) {
            return AbstractC4759u.m7871M(m4188p(m4184e2, "dash", m4186h(str2, "Ok.ru DASH"), str3, str, c1119a));
        }
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC8939a.m14909c("(?:\\\\?\\\"name\\\\?\\\"\\s*:\\s*\\\\?\\\"([^\\\"]+)\\\\?\\\")[\\s\\S]*?(?:\\\\?\\\"url\\\\?\\\"\\s*:\\s*\\\\?\\\"([^\\\"]+)\\\\?\\\")"), m12388F0), new C2657w(this, str2, str3, str, 0)));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : m12199B0) {
            if (hashSet.add(((StreamItem) obj).getUrl())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public final List m4196o(String str, String str2, String str3) {
        String m12336H1 = AbstractC7049p.m12336H1(AbstractC7049p.m12376y1('?', str, str), '/');
        String m12375x1 = AbstractC7049p.m12375x1('/', m12336H1, m12336H1);
        boolean m12354c1 = AbstractC7049p.m12354c1(m12375x1);
        C1157z c1157z = C1157z.f3959m;
        if (!m12354c1) {
            C12473G m19748d = C12481b.m19748d(AbstractC5147m.m8443n("{\"id\":\"", m12375x1, "\"}"), f7319g);
            C12472F c12472f = new C12472F();
            c12472f.m19719i(this.f7324c + "/api/video/stream/get");
            c12472f.m19717g("POST", m19748d);
            c12472f.m19715e("Content-Type", "application/json");
            AbstractC11857n m19040d = this.f7323b.m19040d(m4189d(c12472f.m19712b()).m4153a());
            C11869z c11869z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
            if (c11869z != null) {
                String m4185f = m4185f("type", c11869z);
                String m4185f2 = m4185f("file", c11869z);
                String m12388F0 = m4185f2 != null ? AbstractC7056w.m12388F0(m4185f2, "\\/", "/", false) : null;
                C1119A c1119a = C1119A.f3913m;
                if (m12388F0 != null && !AbstractC7049p.m12354c1(m12388F0) && (AbstractC7056w.m12384B0(m4185f, "hls", true) || AbstractC7049p.m12340O0(m12388F0, ".m3u8", true))) {
                    return AbstractC4759u.m7871M(m4188p(m12388F0, "hls", m4186h(str2, "Streamlare HLS"), str3, str, c1119a));
                }
                if (m12388F0 != null && !AbstractC7049p.m12354c1(m12388F0) && (AbstractC7056w.m12391I0(m12388F0, "https://", false) || AbstractC7056w.m12391I0(m12388F0, "http://", false))) {
                    return AbstractC4759u.m7871M(m4188p(m12388F0, "mp4", m4186h(str2, "Streamlare"), str3, str, c1119a));
                }
            }
        }
        return c1157z;
    }
}

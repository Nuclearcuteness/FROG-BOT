package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1157z;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p304j$.util.DesugarCollections;
import p349o.AbstractC10303E;
import p423w7.AbstractC11857n;
import p423w7.C11862s;
import p423w7.C11869z;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.Rc */
/* loaded from: classes.dex */
public final class C2243Rc {

    /* renamed from: g */
    public static final Set f8133g = AbstractC12295c.m19518M("apn.moedot.net");

    /* renamed from: a */
    public final C12470D f8134a;

    /* renamed from: b */
    public final C11862s f8135b;

    /* renamed from: c */
    public final Map f8136c = m4401a(64);

    /* renamed from: d */
    public final Map f8137d = m4401a(128);

    /* renamed from: e */
    public final Map f8138e = m4401a(256);

    /* renamed from: f */
    public final Map f8139f = m4401a(256);

    public C2243Rc(C12470D c12470d, C11862s c11862s) {
        this.f8134a = c12470d;
        this.f8135b = c11862s;
    }

    /* renamed from: a */
    public static Map m4401a(int i8) {
        Map synchronizedMap = DesugarCollections.synchronizedMap(new C2093H1(i8, 5));
        AbstractC5444k.m9027g(synchronizedMap, "synchronizedMap(...)");
        return synchronizedMap;
    }

    /* renamed from: e */
    public static boolean m4402e(String str) {
        Object m7903z;
        try {
            m7903z = new URI(str).getHost();
            if (m7903z == null) {
                m7903z = "";
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        String lowerCase = ((String) (m7903z instanceof C0913l ? "" : m7903z)).toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return f8133g.contains(lowerCase);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (r6 != null) goto L31;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SourcesResult m4403f(List list) {
        Object m7903z;
        String m16467u;
        List list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        int i8 = 0;
        for (Object obj : list2) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            String str = (String) obj;
            String str2 = AbstractC7049p.m12340O0(str, ".m3u8", true) ? "hls" : "mp4";
            try {
                m7903z = new URI(str).getHost();
                if (m7903z == null) {
                    m7903z = "";
                }
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            String str3 = (String) (m7903z instanceof C0913l ? "" : m7903z);
            String m12376y1 = AbstractC7049p.m12376y1('.', str3, str3);
            String str4 = AbstractC7049p.m12354c1(m12376y1) ? null : m12376y1;
            if (str4 != null) {
                m16467u = "Mirror " + i9 + " (" + str4 + ")";
            }
            m16467u = AbstractC10303E.m16467u(i9, "Mirror ");
            arrayList.add(new StreamItem(str, str2, m16467u, null, null, i8 == 0, null, null, null, null, true, 0L, null, null, 15104, null));
            i8 = i9;
        }
        return new SourcesResult(arrayList, C1157z.f3959m, null, null, 0L, 16, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:37|38|39|(1:41)(1:92)|42|43|(1:45)|46|(1:48)|49|(9:51|52|53|(1:55)|56|(1:58)|59|(1:61)(1:87)|(2:86|81)(1:63))(1:91)|64|65|66|67|(1:69)|70|(1:72)|73|(1:82)(3:75|76|(2:78|79)(1:80))|81) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01aa, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2230Qc m4404b(Media media, C2665w7 c2665w7) {
        Integer num;
        Object m7903z;
        Throwable m1988a;
        Object m7903z2;
        Object m7903z3;
        Integer valueOf = Integer.valueOf(media.getId());
        Map map = this.f8136c;
        C2230Qc c2230Qc = (C2230Qc) map.get(valueOf);
        if (c2230Qc != null) {
            return c2230Qc;
        }
        Integer valueOf2 = Integer.valueOf(media.getId());
        Map map2 = this.f8137d;
        Long l8 = (Long) map2.get(valueOf2);
        if (l8 != null) {
            if (System.currentTimeMillis() - l8.longValue() < 21600000) {
                throw new IllegalStateException("XFDM has no entry for this title");
            }
        }
        Map map3 = this.f8138e;
        C2230Qc c2230Qc2 = null;
        if (c2665w7 != null && (num = c2665w7.f9535a) != null) {
            int intValue = num.intValue();
            String str = (String) map3.get(Integer.valueOf(media.getId()));
            if (str != null) {
                try {
                    m7903z = m4406d("https://dm1.xfdm.pro".concat(str));
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                    m1988a = null;
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                String str2 = (String) m7903z;
                List m4379a = str2 != null ? AbstractC2216Pc.m4379a(str2) : null;
                if (m4379a == null) {
                    m4379a = C1157z.f3959m;
                }
                if (m4379a.isEmpty()) {
                } else {
                    c2230Qc2 = new C2230Qc(str, m4379a);
                }
            } else {
                m1988a = null;
            }
            List list = c2665w7.f9538d;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!AbstractC7049p.m12354c1((String) obj)) {
                    arrayList.add(obj);
                }
            }
            List m2326l1 = AbstractC1147p.m2326l1(arrayList, 3);
            if (!m2326l1.isEmpty()) {
                Iterator it = m2326l1.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str3 = (String) it.next();
                        try {
                            C7047n c7047n = AbstractC2216Pc.f8058a;
                            C11862s c11862s = this.f8135b;
                            String encode = URLEncoder.encode(str3, StandardCharsets.UTF_8.name());
                            AbstractC5444k.m9027g(encode, "encode(...)");
                            AbstractC11857n m19040d = c11862s.m19040d(m4406d("https://dm1.xfdm.pro/index.php/ajax/suggest?mid=1&wd=" + encode + "&limit=50"));
                            m7903z2 = AbstractC2216Pc.m4380b(m19040d instanceof C11869z ? (C11869z) m19040d : null, intValue);
                        } catch (Throwable th2) {
                            m7903z2 = AbstractC4759u.m7903z(th2);
                        }
                        Throwable m1988a2 = C0914m.m1988a(m7903z2);
                        if (m1988a2 != null) {
                            m1988a = m1988a2;
                        }
                        if (m7903z2 instanceof C0913l) {
                            m7903z2 = null;
                        }
                        String str4 = (String) m7903z2;
                        if (str4 == null) {
                            try {
                                String encode2 = URLEncoder.encode(str3, StandardCharsets.UTF_8.name());
                                AbstractC5444k.m9027g(encode2, "encode(...)");
                                m7903z3 = m4406d("https://dm1.xfdm.pro/search.html?wd=" + encode2);
                            } catch (Throwable th3) {
                                m7903z3 = AbstractC4759u.m7903z(th3);
                            }
                            Throwable m1988a3 = C0914m.m1988a(m7903z3);
                            if (m1988a3 != null) {
                                m1988a = m1988a3;
                            }
                            if (m7903z3 instanceof C0913l) {
                                m7903z3 = null;
                            }
                            String str5 = (String) m7903z3;
                            str4 = str5 != null ? AbstractC2216Pc.m4381c(intValue, str5) : null;
                            if (str4 == null) {
                                continue;
                            }
                        }
                        String str6 = str4;
                        Object m7903z4 = m4406d("https://dm1.xfdm.pro" + str6);
                        Throwable m1988a4 = C0914m.m1988a(m7903z4);
                        if (m1988a4 != null) {
                            m1988a = m1988a4;
                        }
                        if (m7903z4 instanceof C0913l) {
                            m7903z4 = null;
                        }
                        String str7 = (String) m7903z4;
                        if (str7 != null) {
                            List m4379a2 = AbstractC2216Pc.m4379a(str7);
                            if (!m4379a2.isEmpty()) {
                                c2230Qc2 = new C2230Qc(str6, m4379a2);
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else if (m1988a != null) {
                        throw m1988a;
                    }
                }
            } else if (m1988a != null) {
                throw m1988a;
            }
        }
        if (c2230Qc2 == null) {
            map2.put(Integer.valueOf(media.getId()), Long.valueOf(System.currentTimeMillis()));
            throw new IllegalStateException("XFDM has no entry for this title");
        }
        map.put(Integer.valueOf(media.getId()), c2230Qc2);
        map3.put(Integer.valueOf(media.getId()), c2230Qc2.m4389b());
        return c2230Qc2;
    }

    /* renamed from: c */
    public final C2328Y4 m4405c(Media media, C2665w7 c2665w7, C2414e8 c2414e8) {
        Map m4602a;
        Set keySet;
        AbstractC5444k.m9028h(media, "media");
        C1120B c1120b = C1120B.f3914m;
        if (c2414e8 != null && (m4602a = c2414e8.m4602a()) != null && (keySet = m4602a.keySet()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = keySet.iterator();
            while (it.hasNext()) {
                Integer m12394L0 = AbstractC7056w.m12394L0((String) it.next());
                if (m12394L0 != null) {
                    arrayList.add(m12394L0);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                return new C2328Y4(AbstractC1147p.m2337w1(arrayList), c1120b);
            }
        }
        List m4388a = m4404b(media, c2665w7).m4388a();
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m4388a, 10));
        Iterator it2 = m4388a.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((C2202Oc) it2.next()).m4342a()));
        }
        return new C2328Y4(AbstractC1147p.m2337w1(arrayList2), c1120b);
    }

    /* renamed from: d */
    public final String m4406d(String str) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "text/html,application/xhtml+xml,*/*");
        c12472f.m19715e("Referer", "https://dm1.xfdm.pro/");
        c12472f.m19714d();
        C12476J m2010f = this.f8134a.m19710b(c12472f.m19712b()).m2010f();
        try {
            if (m2010f.m19739e()) {
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
                m2010f.close();
                return m19744m;
            }
            throw new IllegalStateException(("XFDM HTTP " + m2010f.f52603p + " for " + str).toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(m2010f, th);
                throw th2;
            }
        }
    }
}

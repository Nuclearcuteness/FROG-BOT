package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p038E3.C0767b;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1127I;
import p050F6.C1157z;
import p068H7.C1497g;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p300i5.AbstractC7972S3;
import p304j$.util.concurrent.ConcurrentHashMap;
import p311j5.AbstractC8939a;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12504y;

/* renamed from: K4.T1 */
/* loaded from: classes.dex */
public final class C2260T1 {

    /* renamed from: f */
    public static final List f8203f = AbstractC1148q.m2345h0("https://www3.anikai.cc", "https://www1.anikai.cc", "https://www2.anikai.cc", "https://www4.anikai.cc", "https://anikai.cc");

    /* renamed from: a */
    public final C12470D f8204a;

    /* renamed from: b */
    public final List f8205b;

    /* renamed from: c */
    public final InterfaceC5040a f8206c;

    /* renamed from: d */
    public final ConcurrentHashMap f8207d;

    /* renamed from: e */
    public volatile int f8208e;

    public C2260T1(C12470D c12470d) {
        C2232R1 c2232r1 = C2232R1.f8098u;
        List list = f8203f;
        AbstractC5444k.m9028h(list, "mirrors");
        this.f8204a = c12470d;
        this.f8205b = list;
        this.f8206c = c2232r1;
        this.f8207d = new ConcurrentHashMap();
    }

    /* renamed from: a */
    public static final int m4417a(C2260T1 c2260t1, String str) {
        c2260t1.getClass();
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        if (AbstractC8939a.m14909c("vivibebe\\.|bibiemb\\.|vibeplayer\\.").m12322a(str)) {
            return 3;
        }
        return AbstractC8939a.m14909c("megaup|4spromax").m12322a(str) ? 1 : 2;
    }

    /* renamed from: d */
    public static String m4418d(String str) {
        Object m7903z;
        try {
            URI uri = new URI(str);
            m7903z = uri.getScheme() + "://" + uri.getAuthority();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object m12376y1 = AbstractC7049p.m12376y1('/', str, "");
        if (m7903z instanceof C0913l) {
            m7903z = m12376y1;
        }
        return (String) m7903z;
    }

    /* renamed from: g */
    public static double m4419g(String str, Media media) {
        Double valueOf;
        Iterator it = m4420j(media).iterator();
        if (it.hasNext()) {
            double m4176p = AbstractC2017B9.m4176p((String) it.next(), str);
            while (it.hasNext()) {
                m4176p = Math.max(m4176p, AbstractC2017B9.m4176p((String) it.next(), str));
            }
            valueOf = Double.valueOf(m4176p);
        } else {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.doubleValue();
        }
        return 0.0d;
    }

    /* renamed from: j */
    public static List m4420j(Media media) {
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2276j0.get(i8);
            i8++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC1147p.m2295G0(arrayList);
    }

    /* renamed from: b */
    public final String m4421b(C1497g c1497g) {
        C12476J m2010f = this.f8204a.m19710b(c1497g).m2010f();
        try {
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            if (m2010f.m19739e()) {
                m2010f.close();
                return m19744m;
            }
            throw new IllegalStateException(("AnimeKai HTTP " + m2010f.f52603p).toString());
        } finally {
        }
    }

    /* renamed from: c */
    public final String m4422c(String str, String str2) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Referer", str2);
        c12472f.m19715e("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        c12472f.m19715e("Accept-Language", "en-US,en;q=0.9");
        c12472f.m19714d();
        return m4421b(c12472f.m19712b());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0107  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SourcesResult m4423e(C2205P1 c2205p1, String str, String str2, ArrayList arrayList) {
        String m4161a;
        Object m7903z;
        C12476J m2010f;
        boolean z8;
        C7047n c7047n = AbstractC2017B9.f7277a;
        String m4161a2 = AbstractC2017B9.m4161a(str, c2205p1.m4352b());
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        int i8 = 0;
        if (AbstractC8939a.m14909c("anikai\\.(?:to|cc)/iframe/").m12322a(m4161a2)) {
            C7045l m12323b = AbstractC8939a.m14909c("<iframe\\b[^>]*src=[\"']([^\"']+)[\"']").m12323b(m4422c(m4161a2, str.concat("/")), 0);
            String str3 = m12323b != null ? (String) ((C1127I) m12323b.m12317a()).get(1) : null;
            if (str3 != null && !AbstractC7049p.m12354c1(str3)) {
                m4161a2 = AbstractC2017B9.m4161a(m4161a2, str3);
            }
        }
        String m8442m = AbstractC5147m.m8442m(m4418d(m4161a2), "/");
        String concat = str.concat("/");
        C12472F c12472f = new C12472F();
        c12472f.m19719i(m4161a2);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Referer", concat);
        c12472f.m19715e("Accept", "text/html,*/*");
        c12472f.m19714d();
        String m4421b = m4421b(c12472f.m19712b());
        String m13602q = AbstractC7972S3.m13602q(m4421b);
        if (m13602q != null && (m4161a = AbstractC2017B9.m4161a(m4161a2, m13602q)) != null) {
            try {
                String m4418d = m4418d(m4161a);
                C12472F c12472f2 = new C12472F();
                c12472f2.m19719i(m4161a);
                c12472f2.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                c12472f2.m19715e("Referer", m8442m);
                c12472f2.m19715e("Origin", m4418d);
                c12472f2.m19714d();
                m2010f = this.f8204a.m19710b(c12472f2.m19712b()).m2010f();
                try {
                } finally {
                }
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m2010f.m19739e()) {
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
                if (AbstractC7056w.m12391I0(AbstractC7049p.m12337I1(m19744m).toString(), "#EXTM3U", false)) {
                    z8 = true;
                    m2010f.close();
                    m7903z = Boolean.valueOf(z8);
                    Object obj = Boolean.FALSE;
                    if (m7903z instanceof C0913l) {
                        m7903z = obj;
                    }
                    if (((Boolean) m7903z).booleanValue()) {
                        ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC7972S3.m13601p(m4161a2), AbstractC7972S3.m13577H(m4421b)), arrayList);
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        int size = m2317c1.size();
                        while (i8 < size) {
                            Object obj2 = m2317c1.get(i8);
                            i8++;
                            if (hashSet.add(((SubtitleItem) obj2).getUrl())) {
                                arrayList2.add(obj2);
                            }
                        }
                        return new SourcesResult(AbstractC4759u.m7871M(new StreamItem(m4161a, "hls", AbstractC5147m.m8427F("AnimeKai ", c2205p1.m4351a()), str2, m8442m, true, null, null, null, null, false, 0L, null, null, 16128, null)), arrayList2, null, null, 0L, 16, null);
                    }
                }
            }
            z8 = false;
            m2010f.close();
            m7903z = Boolean.valueOf(z8);
            Object obj3 = Boolean.FALSE;
            if (m7903z instanceof C0913l) {
            }
            if (((Boolean) m7903z).booleanValue()) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0126  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2246S1 m4424f(Media media, C0767b c0767b) {
        double d8;
        Object m7903z;
        Object m7903z2;
        String str;
        List<String> m4420j = m4420j(media);
        int min = Math.min(2, this.f8205b.size());
        for (int i8 = 0; i8 < min && !c0767b.m1747U(); i8++) {
            String str2 = (String) this.f8205b.get((this.f8208e + i8) % this.f8205b.size());
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            C0911j c0911j = null;
            int i9 = 0;
            for (String str3 : m4420j) {
                if (c0767b.m1747U()) {
                    break;
                }
                try {
                    m7903z = m4425h(str2, str3);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Object obj = C1157z.f3959m;
                if (m7903z instanceof C0913l) {
                    m7903z = obj;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) m7903z) {
                    if (linkedHashSet.add(((C2191O1) obj2).m4338a())) {
                        arrayList.add(obj2);
                    }
                }
                for (C2191O1 c2191o1 : AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList, new C2574q0(this, 2, media)), 7)) {
                    double m4419g = m4419g(c2191o1.m4339b(), media);
                    if (c0911j == null || m4419g > ((Number) c0911j.f3269n).doubleValue()) {
                        c0911j = new C0911j(c2191o1.m4338a(), Double.valueOf(m4419g));
                    }
                    if (media.getIdMal() != null && i9 < 4) {
                        if (c0767b.m1747U()) {
                            break;
                        }
                        i9++;
                        try {
                            String m4338a = c2191o1.m4338a();
                            StringBuilder sb = new StringBuilder();
                            sb.append(str2);
                            try {
                                sb.append("/watch/");
                                sb.append(m4338a);
                                m7903z2 = m4422c(sb.toString(), str2 + "/");
                            } catch (Throwable th2) {
                                th = th2;
                                m7903z2 = AbstractC4759u.m7903z(th);
                                if (m7903z2 instanceof C0913l) {
                                }
                                str = (String) m7903z2;
                                if (str != null) {
                                    return m4426i(str2, c2191o1.m4338a());
                                }
                                continue;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        if (m7903z2 instanceof C0913l) {
                            m7903z2 = null;
                        }
                        str = (String) m7903z2;
                        if (str != null && AbstractC5444k.m9023c(AbstractC7972S3.m13574E(str), media.getIdMal())) {
                            return m4426i(str2, c2191o1.m4338a());
                        }
                    }
                }
                d8 = 0.35d;
                if (media.getIdMal() == null) {
                    if ((c0911j != null ? ((Number) c0911j.f3269n).doubleValue() : 0.0d) >= 0.35d) {
                        break;
                    }
                }
            }
            d8 = 0.35d;
            if (c0911j != null) {
                C0911j c0911j2 = ((Number) c0911j.f3269n).doubleValue() >= d8 ? c0911j : null;
                if (c0911j2 != null) {
                    return m4426i(str2, (String) c0911j2.f3268m);
                }
            }
        }
        this.f8208e = (this.f8208e + 2) % this.f8205b.size();
        if (c0767b.m1747U()) {
            throw new IllegalStateException("AnimeKai match search ran out of time");
        }
        throw new IllegalStateException("AnimeKai match not found");
    }

    /* renamed from: h */
    public final ArrayList m4425h(String str, String str2) {
        String str3 = str + "/browser";
        AbstractC5444k.m9028h(str3, "<this>");
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, str3);
        C12504y m19791f = c12504y.m19777d().m19791f();
        m19791f.m19776c("keyword", str2);
        return AbstractC7972S3.m13578I(m4422c(m19791f.m19777d().f52740i, AbstractC5147m.m8442m(str, "/")));
    }

    /* renamed from: i */
    public final C2246S1 m4426i(String str, String str2) {
        int indexOf = this.f8205b.indexOf(str);
        Integer valueOf = Integer.valueOf(indexOf);
        if (indexOf < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            this.f8208e = valueOf.intValue();
        }
        return new C2246S1(str, str2);
    }
}

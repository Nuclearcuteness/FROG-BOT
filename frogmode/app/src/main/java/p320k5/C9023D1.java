package p320k5;

import android.net.Uri;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p068H7.C1497g;
import p125O4.AbstractC3265D2;
import p136P7.InterfaceC3590l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p193W4.C5370l1;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.C6900k;
import p259d7.C6908s;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7043j;
import p266e7.C7044k;
import p266e7.C7045l;
import p266e7.C7047n;
import p304j$.time.LocalDate;
import p304j$.util.concurrent.ConcurrentHashMap;
import p361p2.C10577r;
import p423w7.C11852i;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: k5.D1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9023D1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f37762m;

    public /* synthetic */ C9023D1(int i8) {
        this.f37762m = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0330  */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        String str;
        Object obj2;
        Object obj3;
        boolean z8;
        C0900B c0900b = C0900B.f3255a;
        boolean z9 = false;
        r8 = 0;
        int i8 = 0;
        boolean z10 = false;
        r8 = false;
        boolean z11 = false;
        z9 = false;
        str = "";
        String str2 = null;
        String str3 = null;
        byte[] m2271e0 = null;
        switch (this.f37762m) {
            case 0:
                C9132P2 c9132p2 = (C9132P2) obj;
                AbstractC5444k.m9028h(c9132p2, "it");
                return Boolean.valueOf(AbstractC5444k.m9023c(c9132p2.f38354e, "HENTAI_MANGA"));
            case 1:
                C9132P2 c9132p22 = (C9132P2) obj;
                AbstractC5444k.m9028h(c9132p22, "it");
                return Boolean.valueOf(AbstractC5444k.m9023c(c9132p22.f38354e, "MODEL_POST"));
            case 2:
                C9132P2 c9132p23 = (C9132P2) obj;
                if (AbstractC5444k.m9023c(c9132p23.f38354e, "MODEL_POST") && !AbstractC7049p.m12354c1(c9132p23.f38361l)) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            case 3:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                return c0900b;
            case 4:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "language");
                ConcurrentHashMap concurrentHashMap = C9290g2.f39162d;
                Object obj4 = concurrentHashMap.get(str4);
                if (obj4 == null) {
                    Locale locale = (Locale) ((Map) C9290g2.f39163e.getValue()).get(str4);
                    if (locale == null) {
                        locale = Locale.forLanguageTag(str4);
                    }
                    obj4 = locale.getDisplayLanguage(Locale.ENGLISH);
                    Object putIfAbsent = concurrentHashMap.putIfAbsent(str4, obj4);
                    if (putIfAbsent != null) {
                        obj4 = putIfAbsent;
                    }
                }
                AbstractC5444k.m9027g(obj4, "getOrPut(...)");
                return (CharSequence) obj4;
            case 5:
                C12476J c12476j = (C12476J) obj;
                AbstractC12477K abstractC12477K = c12476j.f52606s;
                InterfaceC3590l mo2384l = abstractC12477K != null ? abstractC12477K.mo2384l() : null;
                if (!c12476j.m19739e() || mo2384l == null || mo2384l.mo6574j(2097153L)) {
                    return null;
                }
                return mo2384l.mo6583v();
            case 6:
                Throwable th = (Throwable) obj;
                AbstractC5444k.m9028h(th, "it");
                return th.getCause();
            case 7:
                C12476J c12476j2 = (C12476J) obj;
                AbstractC9136P6.m15274d(c12476j2);
                C10577r c10577r = new C10577r();
                Uri parse = Uri.parse(((C12505z) c12476j2.f52600m.f5254b).f52740i);
                AbstractC12477K abstractC12477K2 = c12476j2.f52606s;
                if (abstractC12477K2 != null) {
                    return c10577r.mo1600X(parse, abstractC12477K2.m19742b());
                }
                throw new IllegalStateException("Required value was null.");
            case 8:
                C11852i c11852i2 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i2, "$this$Json");
                c11852i2.f50154c = true;
                return c0900b;
            case 9:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "match");
                try {
                    Object host = new URI(c7045l.m12319c()).getHost();
                    obj2 = str;
                    if (host != null) {
                        obj2 = host;
                    }
                } catch (Throwable th2) {
                    obj2 = AbstractC4759u.m7903z(th2);
                }
                boolean z12 = obj2 instanceof C0913l;
                Object obj5 = obj2;
                if (z12) {
                    obj5 = "media host";
                }
                return (CharSequence) obj5;
            case 10:
                C12476J c12476j3 = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j3, "response");
                if (!c12476j3.m19739e()) {
                    throw new IllegalStateException(("Live token HTTP " + c12476j3.f52603p).toString());
                }
                AbstractC12477K abstractC12477K3 = c12476j3.f52606s;
                byte[] m19743c = abstractC12477K3 != null ? abstractC12477K3.m19743c() : new byte[0];
                byte[] bArr = m19743c.length != 0 ? m19743c : null;
                if (bArr != null) {
                    return bArr;
                }
                throw new IllegalStateException("Live token returned no data");
            case 11:
                C12476J c12476j4 = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j4, "response");
                boolean m19739e = c12476j4.m19739e();
                C1497g c1497g = c12476j4.f52600m;
                if (!m19739e) {
                    StringBuilder m8452w = AbstractC5147m.m8452w("Manifest ", ((C12505z) c1497g.f5254b).f52735d, " HTTP ");
                    m8452w.append(c12476j4.f52603p);
                    throw new IllegalStateException(m8452w.toString().toString());
                }
                AbstractC12477K abstractC12477K4 = c12476j4.f52606s;
                String m19744m = abstractC12477K4 != null ? abstractC12477K4.m19744m() : null;
                str = m19744m != null ? m19744m : "";
                if (AbstractC7049p.m12354c1(str)) {
                    throw new IllegalStateException("Live manifest returned no data");
                }
                return new C9441w3(str, ((C12505z) c1497g.f5254b).f52740i);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C12476J c12476j5 = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j5, "response");
                boolean m19739e2 = c12476j5.m19739e();
                C1497g c1497g2 = c12476j5.f52600m;
                if (!m19739e2) {
                    StringBuilder m8452w2 = AbstractC5147m.m8452w("Player ", ((C12505z) c1497g2.f5254b).f52735d, " HTTP ");
                    m8452w2.append(c12476j5.f52603p);
                    throw new IllegalStateException(m8452w2.toString().toString());
                }
                AbstractC12477K abstractC12477K5 = c12476j5.f52606s;
                String m19744m2 = abstractC12477K5 != null ? abstractC12477K5.m19744m() : null;
                str = m19744m2 != null ? m19744m2 : "";
                if (AbstractC7049p.m12354c1(str)) {
                    throw new IllegalStateException("Live resolver returned no data");
                }
                return new C9441w3(str, ((C12505z) c1497g2.f5254b).f52740i);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "it");
                C9115N3 c9115n3 = C9115N3.f38260a;
                return C9115N3.m15242l(c7045l2.m12319c());
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "it");
                if (!AbstractC7049p.m12354c1(str5) && !AbstractC7049p.m12371t1(str5, '#')) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            case AbstractC12295c.f51960e /* 15 */:
                String str6 = (String) obj;
                return str6 == null ? "" : str6;
            case 16:
                C9007B3 c9007b3 = (C9007B3) obj;
                AbstractC5444k.m9028h(c9007b3, "it");
                return Boolean.valueOf(c9007b3.f37705b > 1);
            case 17:
                C7045l c7045l3 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l3, "match");
                C9115N3 c9115n32 = C9115N3.f38260a;
                try {
                    byte[] m15237g = C9115N3.m15237g((String) ((C1127I) c7045l3.m12317a()).get(2));
                    Charset charset = StandardCharsets.UTF_8;
                    AbstractC5444k.m9027g(charset, "UTF_8");
                    String obj6 = AbstractC7049p.m12333E1(new String(m15237g, charset)).toString();
                    boolean m15245q = C9115N3.m15245q(obj6);
                    obj3 = obj6;
                    if (!m15245q) {
                        obj3 = null;
                    }
                } catch (Throwable th3) {
                    obj3 = AbstractC4759u.m7903z(th3);
                }
                return (String) (obj3 instanceof C0913l ? null : obj3);
            case 18:
                C12476J c12476j6 = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j6, "response");
                if (!c12476j6.m19739e()) {
                    StringBuilder m8452w3 = AbstractC5147m.m8452w("Segment ", ((C12505z) c12476j6.f52600m.f5254b).f52735d, " HTTP ");
                    m8452w3.append(c12476j6.f52603p);
                    throw new IllegalStateException(m8452w3.toString().toString());
                }
                String m19737c = C12476J.m19737c("Content-Type", c12476j6);
                String str7 = str;
                if (m19737c != null) {
                    str7 = m19737c;
                }
                String lowerCase = str7.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                if (AbstractC7049p.m12340O0(lowerCase, "text/html", false)) {
                    throw new IllegalStateException("Live segment returned a web page");
                }
                byte[] m19743c2 = c12476j6.m19741l(32768L).m19743c();
                int length = m19743c2.length;
                if (length <= 0) {
                    throw new IllegalStateException("Live segment returned no data");
                }
                if (length >= 12) {
                    byte[] m2271e02 = AbstractC1145n.m2271e0(m19743c2, 0, 4);
                    Charset charset2 = AbstractC7034a.f28352a;
                    byte[] bytes = "RIFF".getBytes(charset2);
                    AbstractC5444k.m9027g(bytes, "getBytes(...)");
                    if (Arrays.equals(m2271e02, bytes)) {
                        byte[] m2271e03 = AbstractC1145n.m2271e0(m19743c2, 8, 12);
                        byte[] bytes2 = "WEBP".getBytes(charset2);
                        AbstractC5444k.m9027g(bytes2, "getBytes(...)");
                        if (Arrays.equals(m2271e03, bytes2)) {
                            z8 = true;
                            if (AbstractC7049p.m12340O0(lowerCase, "image/webp", false) && !z8) {
                                if (!AbstractC3265D2.m5774E(m19743c2)) {
                                    if (length > 128) {
                                        length = 128;
                                    }
                                    byte[] copyOf = Arrays.copyOf(m19743c2, length);
                                    AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                                    Charset charset3 = StandardCharsets.ISO_8859_1;
                                    AbstractC5444k.m9027g(charset3, "ISO_8859_1");
                                    String str8 = new String(copyOf, charset3);
                                    if (AbstractC7049p.m12340O0(str8, "<html", true) || AbstractC7049p.m12340O0(str8, "<!doctype", true)) {
                                        throw new IllegalStateException("Live segment returned a web page");
                                    }
                                    return Boolean.valueOf(z10);
                                }
                                byte[] m5818l = AbstractC3265D2.m5818l(564, m19743c2);
                                if (m5818l == null) {
                                    byte[] m5818l2 = AbstractC3265D2.m5818l(Integer.MAX_VALUE, m19743c2);
                                    if (m5818l2 != null) {
                                        m2271e0 = m5818l2;
                                    } else {
                                        byte[] copyOf2 = Arrays.copyOf(m19743c2, m19743c2.length);
                                        AbstractC5444k.m9027g(copyOf2, "copyOf(...)");
                                        Integer m5815j0 = AbstractC3265D2.m5815j0(copyOf2);
                                        if (m5815j0 != null) {
                                            m2271e0 = AbstractC1145n.m2271e0(copyOf2, m5815j0.intValue(), copyOf2.length);
                                        }
                                    }
                                    m5818l = m2271e0;
                                }
                                if (m5818l != null && m5818l.length >= 564) {
                                    Iterable c6434f = new C6434f(0, 2, 1);
                                    if (!(c6434f instanceof Collection) || !((Collection) c6434f).isEmpty()) {
                                        C6433e it = c6434f.iterator();
                                        while (it.f25940o) {
                                            if ((m5818l[it.mo2221a() * 188] & 255) == 71) {
                                            }
                                        }
                                    }
                                }
                                throw new IllegalStateException("PNG response contains no live media");
                            }
                            if (!z8) {
                                throw new IllegalStateException("Live segments use an unsupported wrapper");
                            }
                            z10 = true;
                            return Boolean.valueOf(z10);
                        }
                    }
                }
                z8 = false;
                if (AbstractC7049p.m12340O0(lowerCase, "image/webp", false)) {
                }
                if (!z8) {
                }
                z10 = true;
                return Boolean.valueOf(z10);
            case 19:
                Throwable th4 = (Throwable) obj;
                C9115N3 c9115n33 = C9115N3.f38260a;
                String message = th4.getMessage();
                String str9 = str;
                if (message != null) {
                    str9 = message;
                }
                String m12332D1 = AbstractC7049p.m12332D1(180, new C7047n("https?://[^\\s;,]+").m12326f(new C9023D1(9), str9));
                return AbstractC7049p.m12354c1(m12332D1) ? th4.getClass().getSimpleName() : m12332D1;
            case 20:
                C9186V3 c9186v3 = (C9186V3) obj;
                AbstractC5444k.m9028h(c9186v3, "it");
                return AbstractC7049p.m12363l1(c9186v3.f38675a, "daddy-live-");
            case 21:
                C9150R3 c9150r3 = (C9150R3) obj;
                AbstractC5444k.m9028h(c9150r3, "event");
                ArrayList m15285d = c9150r3.m15285d();
                if (!m15285d.isEmpty()) {
                    int size = m15285d.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj7 = m15285d.get(i9);
                        i9++;
                        C9352m4 c9352m4 = C9352m4.f39410a;
                        if (C9352m4.m15552G(((C9159S3) obj7).f38506b) > 0 && (i8 = i8 + 1) < 0) {
                            AbstractC1148q.m2352o0();
                            throw null;
                        }
                    }
                }
                return Integer.valueOf(i8);
            case 22:
                C9150R3 c9150r32 = (C9150R3) obj;
                AbstractC5444k.m9028h(c9150r32, "event");
                return Integer.valueOf(c9150r32.m15285d().size());
            case 23:
                C9150R3 c9150r33 = (C9150R3) obj;
                AbstractC5444k.m9028h(c9150r33, "event");
                return Integer.valueOf(c9150r33.f38452b.length());
            case 24:
                C0911j c0911j = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j, "<destruct>");
                LocalDate localDate = (LocalDate) c0911j.f3268m;
                String str10 = (String) c0911j.f3269n;
                List<String> m2296H0 = AbstractC1147p.m2296H0(C9352m4.f39433x.m12328h(str10, 0), 1);
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2296H0, 10));
                for (String str11 : m2296H0) {
                    C9352m4 c9352m42 = C9352m4.f39410a;
                    C7045l m12323b = C9352m4.f39434y.m12323b(str11, 0);
                    String str12 = m12323b != null ? (String) AbstractC1147p.m2302N0(1, m12323b.m12317a()) : null;
                    if (str12 == null) {
                        str12 = "";
                    }
                    arrayList.add(new C0911j(C9352m4.m15559h(str12), str11));
                }
                boolean isEmpty = arrayList.isEmpty();
                Collection collection = arrayList;
                if (isEmpty) {
                    collection = AbstractC4759u.m7871M(new C0911j("", str10));
                }
                return new C6900k(AbstractC1147p.m2292D0((List) collection), new C5370l1(21, localDate), C6908s.f27715u);
            case 25:
                C9150R3 c9150r34 = (C9150R3) obj;
                AbstractC5444k.m9028h(c9150r34, "it");
                return c9150r34.f38458h + "|" + c9150r34.f38451a + "|" + c9150r34.f38452b + "|" + c9150r34.f38455e;
            case 26:
                C7045l c7045l4 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l4, "match");
                Integer m12394L0 = AbstractC7056w.m12394L0((String) ((C1127I) c7045l4.m12317a()).get(1));
                if (m12394L0 != null) {
                    C9352m4 c9352m43 = C9352m4.f39410a;
                    str3 = C9352m4.m15569s(m12394L0.intValue());
                }
                str = str3 != null ? str3 : "";
                return AbstractC7049p.m12354c1(str) ? c7045l4.m12319c() : str;
            case 27:
                C7045l c7045l5 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l5, "match");
                Integer m12393K0 = AbstractC7056w.m12393K0(16, (String) ((C1127I) c7045l5.m12317a()).get(1));
                if (m12393K0 != null) {
                    C9352m4 c9352m44 = C9352m4.f39410a;
                    str2 = C9352m4.m15569s(m12393K0.intValue());
                }
                str = str2 != null ? str2 : "";
                return AbstractC7049p.m12354c1(str) ? c7045l5.m12319c() : str;
            case 28:
                C7045l c7045l6 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l6, "channelMatch");
                C7044k c7044k = c7045l6.f28385c;
                C7043j m12316h = c7044k.m12316h(1);
                String str13 = m12316h != null ? m12316h.f28380a : null;
                if (str13 == null) {
                    str13 = "";
                }
                String obj8 = AbstractC7049p.m12333E1(str13).toString();
                C9352m4 c9352m45 = C9352m4.f39410a;
                C7043j m12316h2 = c7044k.m12316h(2);
                String str14 = m12316h2 != null ? m12316h2.f28380a : null;
                String m15559h = C9352m4.m15559h(str14 != null ? str14 : "");
                if (AbstractC7049p.m12354c1(obj8) || AbstractC7049p.m12354c1(m15559h)) {
                    return null;
                }
                return new C9159S3(obj8, m15559h);
            default:
                C9177U3 c9177u3 = (C9177U3) obj;
                AbstractC5444k.m9028h(c9177u3, "it");
                return c9177u3.f38607g.f38675a;
        }
    }
}

package p193W4;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p013B4.C0340b;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1126H;
import p050F6.C1127I;
import p050F6.C1157z;
import p078J.C1799C0;
import p091K4.C1995A1;
import p093K6.InterfaceC2717d;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p150R4.C3906j3;
import p152R6.C3998j;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p187V7.C5056h;
import p187V7.C5060l;
import p188W.AbstractC5147m;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p196W7.C5470F;
import p205X7.C5682e;
import p205X7.C5685h;
import p222a.AbstractC5852a;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p293h7.InterfaceC7631D;
import p449z7.C12505z;

/* renamed from: W4.s0 */
/* loaded from: classes3.dex */
public final class C5397s0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f21964q;

    /* renamed from: r */
    public String f21965r;

    /* renamed from: s */
    public int f21966s;

    /* renamed from: t */
    public /* synthetic */ Object f21967t;

    /* renamed from: u */
    public final /* synthetic */ C5359i2 f21968u;

    /* renamed from: v */
    public final /* synthetic */ C5411w f21969v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5397s0(C5359i2 c5359i2, C5411w c5411w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21968u = c5359i2;
        this.f21969v = c5411w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5397s0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5397s0 c5397s0 = new C5397s0(this.f21968u, this.f21969v, interfaceC2717d);
        c5397s0.f21967t = obj;
        return c5397s0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x00b2, code lost:
    
        if (r12.equals("mangakakalot") == false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x00d2, code lost:
    
        r1 = p193W4.C5364k.m8848g(r6);
        r5 = p193W4.C5364k.m8856o(r1, "chapterImages");
        r6 = p050F6.AbstractC1147p.m2317c1(p193W4.C5364k.m8856o(r1, "cdns"), p193W4.C5364k.m8856o(r1, "backupImage"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x00f7, code lost:
    
        if (r5.isEmpty() != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x00fd, code lost:
    
        if (r6.isEmpty() != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x00ff, code lost:
    
        r5 = r5;
        r1 = new java.util.ArrayList(p050F6.AbstractC1149r.m2354q0(r5, 10));
        r2 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0112, code lost:
    
        if (r2.hasNext() == false) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0114, code lost:
    
        r5 = (java.lang.String) r2.next();
        r1.add(p266e7.AbstractC7049p.m12336H1((java.lang.String) p050F6.AbstractC1147p.m2299K0(r6), '/') + "/" + p266e7.AbstractC7049p.m12338J1(r5, '/'));
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0146, code lost:
    
        r2 = new java.util.ArrayList();
        r5 = r1.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x014f, code lost:
    
        if (r3 >= r5) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0151, code lost:
    
        r6 = r1.get(r3);
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x015d, code lost:
    
        if (p193W4.C5364k.m8852k((java.lang.String) r6) == false) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x015f, code lost:
    
        r2.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0163, code lost:
    
        r7 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0166, code lost:
    
        r7 = p259d7.AbstractC6904o.m12199B0(p259d7.AbstractC6904o.m12204q0(p259d7.AbstractC6904o.m12205r0(p259d7.AbstractC6904o.m12210w0(p266e7.C7047n.m12321c(new p266e7.C7047n("<img[^>]*src=\"(https:[^\"]+)\"[^>]*>"), r1), new p150R4.C3906j3(25)), new p078J.C1799C0(1, r20, p193W4.C5364k.class, "httpsImage", "httpsImage(Ljava/lang/String;)Z", 0, 28)), new p013B4.C0340b(22)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x00ce, code lost:
    
        if (r12.equals("mangabat") == false) goto L155;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0965 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0857 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0840 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x068c  */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [F6.z, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v41, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v44, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        Collection collection;
        Object m8756c;
        C5407u2 c5407u2;
        String str;
        Object m8756c2;
        C5395r2 c5395r2;
        Object m8756c3;
        C5306U c5306u;
        String str2;
        Collection collection2;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        JSONArray optJSONArray;
        String optString;
        C7045l m12323b;
        String str3;
        String str4;
        C12505z m8873a;
        C7045l m12324d;
        String str5;
        C7047n c7047n;
        List m12199B0;
        C5060l m8932p;
        C0911j c0911j;
        String str6;
        Integer m12394L0;
        String str7;
        C6897h c6897h;
        Object obj2;
        C12505z c12505z;
        C5060l m9658U;
        ?? r3 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i13 = this.f21966s;
        ?? r72 = C1157z.f3959m;
        C5411w c5411w = this.f21969v;
        C5359i2 c5359i2 = this.f21968u;
        if (i13 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f21967t;
            C5371l2 c5371l2 = C5371l2.f21793a;
            if (!C5371l2.m8865e(c5359i2.f21757c)) {
                return r72;
            }
            C5364k c5364k = C5364k.f21771a;
            String str8 = c5359i2.f21757c;
            AbstractC5444k.m9028h(str8, "kind");
            if (!AbstractC1130L.m2244W("qi", "mangadex", "vortex", "demon", "flame", "asura", "mangabat", "mangakakalot", "mangak").contains(str8)) {
                AbstractC5444k.m9028h(str8, "kind");
                if (AbstractC7056w.m12391I0(str8, "custom-madara:", false)) {
                    C5257D0 c5257d0 = C5257D0.f21180a;
                    String m8765m = C5257D0.m8765m(c5411w.f22018b);
                    EnumC7048o enumC7048o = EnumC7048o.f28391p;
                    Pattern compile = Pattern.compile("<div[^>]*class=[\"'][^\"']*reading-content[^\"']*[\"'][^>]*>(.*?)(?:<div[^>]*class=[\"'][^\"']*comments-area|</body>)", C2792A.m5099a(32));
                    AbstractC5444k.m9027g(compile, "compile(...)");
                    Matcher matcher = compile.matcher(m8765m);
                    AbstractC5444k.m9027g(matcher, "matcher(...)");
                    C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, m8765m);
                    if (m6403k != null && (str2 = (String) ((C1127I) m6403k.m12317a()).get(1)) != null) {
                        m8765m = str2;
                    }
                    List m12199B02 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(new C7047n("<img\\s+([^>]+)>", enumC7048o), m8765m), new C0158f(27, c5411w)), new C0340b(22)));
                    if (m12199B02.isEmpty()) {
                        throw new IllegalStateException("No pages returned by this source");
                    }
                    return m12199B02;
                }
                C5306U c5306u2 = AbstractC5309V.f21480a;
                c5306u2.getClass();
                if (AbstractC5444k.m9023c(str8, "king-of-shojo")) {
                    C5257D0 c5257d02 = C5257D0.f21180a;
                    String str9 = c5411w.f22018b;
                    this.f21967t = interfaceC7631D;
                    this.f21964q = c5306u2;
                    this.f21966s = 1;
                    m8756c3 = C5257D0.m8756c(str9, this);
                    if (m8756c3 != enumC2975a) {
                        c5306u = c5306u2;
                        String str10 = (String) m8756c3;
                        c5306u.getClass();
                        AbstractC5444k.m9028h(str10, "html");
                        m12323b = c5306u.f21471e.m12323b(str10, 0);
                        if (m12323b != null) {
                            r72 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(c5306u.f21472f, str3), new C5300S(c5306u, i12)), new C0340b(22)));
                        }
                    }
                } else if (AbstractC5444k.m9023c(str8, "qtoon")) {
                    C5395r2 c5395r22 = C5395r2.f21931a;
                    str = c5411w.f22018b;
                    C5257D0 c5257d03 = C5257D0.f21180a;
                    this.f21967t = interfaceC7631D;
                    this.f21964q = c5395r22;
                    this.f21965r = str;
                    this.f21966s = 2;
                    m8756c2 = C5257D0.m8756c(str, this);
                    if (m8756c2 != enumC2975a) {
                        c5395r2 = c5395r22;
                        str4 = (String) m8756c2;
                        c5395r2.getClass();
                        AbstractC5444k.m9028h(str, "chapter");
                        AbstractC5444k.m9028h(str4, "html");
                        m8873a = C5395r2.m8873a(str);
                        if (m8873a != null) {
                            r72 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(C5395r2.f21938h, str4), new C1995A1(AbstractC5147m.m8443n("/qtoon/chapters/en/", str5, "/"), 14)), new C0340b(22)));
                        }
                    }
                } else {
                    if (!AbstractC5444k.m9023c(str8, "weeb")) {
                        collection = null;
                        if (collection == null) {
                            Collection collection3 = collection;
                            if (!collection3.isEmpty()) {
                                return collection3;
                            }
                            throw new IllegalStateException(("No pages returned by " + c5359i2.f21755a).toString());
                        }
                        C5257D0 c5257d04 = C5257D0.f21180a;
                        String m8765m2 = C5257D0.m8765m(c5411w.f22018b);
                        String str11 = c5359i2.f21757c;
                        int hashCode = str11.hashCode();
                        if (hashCode == 114643) {
                            if (str11.equals("tcb")) {
                                c7047n = new C7047n("<img class=\"fixed-ratio-content\" src=\"([^\"]+)\"");
                                m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(C7047n.m12321c(c7047n, m8765m2), new C5325a0(6)), new C5321Z(c5359i2, interfaceC7631D)), new C0340b(22)));
                                if (!m12199B0.isEmpty()) {
                                }
                            }
                            throw new IllegalStateException("Unsupported reader source");
                        }
                        if (hashCode == 3433450) {
                            if (str11.equals("park")) {
                                c7047n = new C7047n("<img src=\"(https://[^\"]+)\"[^>]*class=\"ts-main-image");
                                m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(C7047n.m12321c(c7047n, m8765m2), new C5325a0(6)), new C5321Z(c5359i2, interfaceC7631D)), new C0340b(22)));
                                if (!m12199B0.isEmpty()) {
                                }
                            }
                            throw new IllegalStateException("Unsupported reader source");
                        }
                        if (hashCode == 3496342 && str11.equals("read")) {
                            c7047n = new C7047n("<img id=\"image-\\d+\" src=\"\\s*(https://www\\.mangaread\\.org/wp-content/uploads/WP-manga/[^\"]+)\" class=\"wp-manga-chapter-img\"");
                            m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(C7047n.m12321c(c7047n, m8765m2), new C5325a0(6)), new C5321Z(c5359i2, interfaceC7631D)), new C0340b(22)));
                            if (!m12199B0.isEmpty()) {
                                return m12199B0;
                            }
                            throw new IllegalStateException(("No pages returned by " + c5359i2.f21755a).toString());
                        }
                        throw new IllegalStateException("Unsupported reader source");
                    }
                    C5407u2 c5407u22 = C5407u2.f22003a;
                    C5257D0 c5257d05 = C5257D0.f21180a;
                    String m8442m = AbstractC5147m.m8442m(c5411w.f22018b, "/images?is_prev=False");
                    this.f21967t = interfaceC7631D;
                    this.f21964q = c5407u22;
                    this.f21966s = 3;
                    m8756c = C5257D0.m8756c(m8442m, this);
                    if (m8756c != enumC2975a) {
                        c5407u2 = c5407u22;
                        String str12 = (String) m8756c;
                        c5407u2.getClass();
                        AbstractC5444k.m9028h(str12, "html");
                        C5056h m9043a = C5470F.m9043a(str12, C5407u2.f22004b.f52740i);
                        m9043a.getClass();
                        AbstractC4587d.m7629G("chapter-images");
                        m8932p = AbstractC5427e.m8932p(new C5685h(8, "chapter-images", r3), m9043a);
                        if (m8932p != null) {
                        }
                    }
                }
                return enumC2975a;
            }
            AbstractC5444k.m9028h(c5411w, "chapter");
            int hashCode2 = str8.hashCode();
            String str13 = c5411w.f22018b;
            switch (hashCode2) {
                case -1081429193:
                    if (str8.equals("mangak")) {
                        String m8848g = C5364k.m8848g(str13);
                        if (!AbstractC7049p.m12340O0(m8848g, "<script id=\"__NEXT_DATA__\"", false)) {
                            throw new IllegalStateException("MangaK page data unavailable");
                        }
                        String m12374w1 = AbstractC7049p.m12374w1(m8848g, "<script id=\"__NEXT_DATA__\"", m8848g);
                        String m12373v1 = AbstractC7049p.m12373v1('>', m12374w1, m12374w1);
                        JSONArray jSONArray = new JSONObject(AbstractC7049p.m12377z1(m12373v1, "</script>", m12373v1)).getJSONObject("props").getJSONObject("pageProps").getJSONObject("initialChapter").getJSONArray("images");
                        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                        ?? arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
                        C6433e it = m6345m0.iterator();
                        while (it.f25940o) {
                            arrayList.add(jSONArray.optString(it.mo2221a()));
                        }
                        r72 = new ArrayList();
                        int size = arrayList.size();
                        while (r3 < size) {
                            Object obj3 = arrayList.get(r3);
                            r3++;
                            if (C5364k.m8852k((String) obj3)) {
                                r72.add(obj3);
                            }
                        }
                    }
                    collection2 = (Collection) r72;
                    if (collection2.isEmpty()) {
                        return (List) collection2;
                    }
                    throw new IllegalStateException(("No public pages returned by " + c5359i2.f21755a).toString());
                case -810705746:
                    if (str8.equals("vortex") && (optJSONObject = new JSONObject(C5364k.m8848g(str13)).optJSONObject("chapter")) != null) {
                        if (optJSONObject.optBoolean("isPermanentlyLocked") || optJSONObject.optBoolean("isLockedByCoins") || optJSONObject.optBoolean("isShortLinkLocked")) {
                            throw new IllegalStateException("This chapter is locked");
                        }
                        JSONArray optJSONArray2 = optJSONObject.optJSONArray("images");
                        if (optJSONArray2 != null) {
                            C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                            ArrayList arrayList2 = new ArrayList();
                            C6433e it2 = m6345m02.iterator();
                            while (it2.f25940o) {
                                JSONObject optJSONObject4 = optJSONArray2.optJSONObject(it2.mo2221a());
                                if (optJSONObject4 != null) {
                                    arrayList2.add(optJSONObject4);
                                }
                            }
                            List m2324j1 = AbstractC1147p.m2324j1(arrayList2, new C5340e(i12));
                            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                            Iterator it3 = m2324j1.iterator();
                            while (it3.hasNext()) {
                                String optString2 = ((JSONObject) it3.next()).optString("url");
                                AbstractC5444k.m9027g(optString2, "optString(...)");
                                arrayList3.add(AbstractC7056w.m12388F0(optString2, " ", "%20", false));
                            }
                            r72 = new ArrayList();
                            int size2 = arrayList3.size();
                            while (i11 < size2) {
                                Object obj4 = arrayList3.get(i11);
                                i11++;
                                if (C5364k.m8852k((String) obj4)) {
                                    r72.add(obj4);
                                }
                            }
                        }
                    }
                    collection2 = (Collection) r72;
                    if (collection2.isEmpty()) {
                    }
                    break;
                case 3608:
                    if (str8.equals("qi")) {
                        JSONObject jSONObject = new JSONObject(C5364k.m8848g(str13));
                        if (jSONObject.optBoolean("requiresPurchase")) {
                            throw new IllegalStateException("This chapter requires purchase");
                        }
                        JSONArray optJSONArray3 = jSONObject.optJSONArray("images");
                        if (optJSONArray3 != null) {
                            C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                            ArrayList arrayList4 = new ArrayList();
                            C6433e it4 = m6345m03.iterator();
                            while (it4.f25940o) {
                                JSONObject optJSONObject5 = optJSONArray3.optJSONObject(it4.mo2221a());
                                String optString3 = optJSONObject5 != null ? optJSONObject5.optString("url") : null;
                                if (optString3 != null) {
                                    arrayList4.add(optString3);
                                }
                            }
                            r72 = new ArrayList();
                            int size3 = arrayList4.size();
                            while (i10 < size3) {
                                Object obj5 = arrayList4.get(i10);
                                i10++;
                                if (C5364k.m8852k((String) obj5)) {
                                    r72.add(obj5);
                                }
                            }
                        }
                    }
                    collection2 = (Collection) r72;
                    if (collection2.isEmpty()) {
                    }
                    break;
                case 93123570:
                    if (str8.equals("asura") && (optJSONObject2 = new JSONObject(C5364k.m8848g(str13)).optJSONObject("data")) != null && (optJSONObject3 = optJSONObject2.optJSONObject("chapter")) != null && (optJSONArray = optJSONObject3.optJSONArray("pages")) != null) {
                        C6434f m6345m04 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                        ArrayList arrayList5 = new ArrayList();
                        C6433e it5 = m6345m04.iterator();
                        while (it5.f25940o) {
                            JSONObject optJSONObject6 = optJSONArray.optJSONObject(it5.mo2221a());
                            if (optJSONObject6 == null) {
                                optString = null;
                            } else {
                                JSONArray optJSONArray4 = optJSONObject6.optJSONArray("tiles");
                                if ((optJSONArray4 != null ? optJSONArray4.length() : 0) > 0) {
                                    throw new IllegalStateException("This Asura chapter uses scrambled images");
                                }
                                optString = optJSONObject6.optString("url");
                            }
                            if (optString != null) {
                                arrayList5.add(optString);
                            }
                        }
                        r72 = new ArrayList();
                        int size4 = arrayList5.size();
                        while (i9 < size4) {
                            Object obj6 = arrayList5.get(i9);
                            i9++;
                            if (C5364k.m8852k((String) obj6)) {
                                r72.add(obj6);
                            }
                        }
                    }
                    collection2 = (Collection) r72;
                    if (collection2.isEmpty()) {
                    }
                    break;
                case 95469291:
                    if (str8.equals("demon")) {
                        r72 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(C7047n.m12321c(C5364k.f21779i, C5364k.m8848g(str13)), new C3906j3(24)), new C1799C0(1, c5364k, C5364k.class, "httpsImage", "httpsImage(Ljava/lang/String;)Z", 0, 26)), new C0340b(22)));
                    }
                    collection2 = (Collection) r72;
                    if (collection2.isEmpty()) {
                    }
                    break;
                case 97513267:
                    if (str8.equals("flame")) {
                        String path = new URI(str13).getPath();
                        AbstractC5444k.m9027g(path, "getPath(...)");
                        List m12369r1 = AbstractC7049p.m12369r1(AbstractC7049p.m12334F1(path, '/'), new char[]{'/'}, 0, 6);
                        String str14 = (String) m12369r1.get(1);
                        String str15 = (String) m12369r1.get(2);
                        StringBuilder m519t = AbstractC0203L.m519t("series/", str14, "/", str15, ".json?id=");
                        m519t.append(str14);
                        m519t.append("&token=");
                        m519t.append(str15);
                        JSONObject jSONObject2 = C5364k.m8850i(m519t.toString()).getJSONObject("pageProps").getJSONObject("chapter");
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("images");
                        long optLong = jSONObject2.optLong("release_date");
                        Iterator<String> keys = jSONObject3.keys();
                        AbstractC5444k.m9027g(keys, "keys(...)");
                        r72 = AbstractC6904o.m12199B0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(AbstractC6904o.m12211x0(new C3998j(AbstractC6904o.m12202o0(keys), new C5340e(r3), 1), new C5328b(jSONObject3, 1)), new C5332c(optLong, str14, str15)), new C1799C0(1, c5364k, C5364k.class, "httpsImage", "httpsImage(Ljava/lang/String;)Z", 0, 27)));
                    }
                    collection2 = (Collection) r72;
                    if (collection2.isEmpty()) {
                    }
                    break;
                case 128625633:
                    break;
                case 128627683:
                    if (str8.equals("mangadex")) {
                        r72 = C5364k.m8857p(c5411w).f22029a;
                    }
                    collection2 = (Collection) r72;
                    if (collection2.isEmpty()) {
                    }
                    break;
                case 1954992241:
                    break;
                default:
                    collection2 = (Collection) r72;
                    if (collection2.isEmpty()) {
                    }
                    break;
            }
        } else if (i13 == 1) {
            c5306u = (C5306U) this.f21964q;
            interfaceC7631D = (InterfaceC7631D) this.f21967t;
            AbstractC4759u.m7881Y(obj);
            m8756c3 = obj;
            String str102 = (String) m8756c3;
            c5306u.getClass();
            AbstractC5444k.m9028h(str102, "html");
            m12323b = c5306u.f21471e.m12323b(str102, 0);
            if (m12323b != null && (str3 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
                r72 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(c5306u.f21472f, str3), new C5300S(c5306u, i12)), new C0340b(22)));
            }
        } else if (i13 == 2) {
            str = this.f21965r;
            c5395r2 = (C5395r2) this.f21964q;
            interfaceC7631D = (InterfaceC7631D) this.f21967t;
            AbstractC4759u.m7881Y(obj);
            m8756c2 = obj;
            str4 = (String) m8756c2;
            c5395r2.getClass();
            AbstractC5444k.m9028h(str, "chapter");
            AbstractC5444k.m9028h(str4, "html");
            m8873a = C5395r2.m8873a(str);
            if (m8873a != null && (m12324d = C5395r2.f21934d.m12324d(m8873a.m19787b())) != null && (str5 = (String) ((C1127I) m12324d.m12317a()).get(1)) != null) {
                r72 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(C5395r2.f21938h, str4), new C1995A1(AbstractC5147m.m8443n("/qtoon/chapters/en/", str5, "/"), 14)), new C0340b(22)));
            }
        } else {
            if (i13 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5407u2 = (C5407u2) this.f21964q;
            interfaceC7631D = (InterfaceC7631D) this.f21967t;
            AbstractC4759u.m7881Y(obj);
            m8756c = obj;
            String str122 = (String) m8756c;
            c5407u2.getClass();
            AbstractC5444k.m9028h(str122, "html");
            C5056h m9043a2 = C5470F.m9043a(str122, C5407u2.f22004b.f52740i);
            m9043a2.getClass();
            AbstractC4587d.m7629G("chapter-images");
            m8932p = AbstractC5427e.m8932p(new C5685h(8, "chapter-images", r3), m9043a2);
            if (m8932p != null) {
                C5682e m9657T = AbstractC5852a.m9657T("img[alt]", m8932p);
                AbstractC5444k.m9027g(m9657T, "select(...)");
                ArrayList arrayList6 = new ArrayList();
                int size5 = m9657T.size();
                int i14 = 0;
                while (i14 < size5) {
                    Object obj7 = m9657T.get(i14);
                    i14 += i12;
                    C5060l c5060l = (C5060l) obj7;
                    String mo8283h = c5060l.mo8283h("alt");
                    AbstractC5444k.m9027g(mo8283h, "attr(...)");
                    C7045l m12324d2 = C5407u2.f22006d.m12324d(AbstractC7049p.m12333E1(mo8283h).toString());
                    if (m12324d2 != null && (str6 = (String) ((C1127I) m12324d2.m12317a()).get(i12)) != null && (m12394L0 = AbstractC7056w.m12394L0(str6)) != null) {
                        if (m12394L0.intValue() < i12) {
                            c0911j = null;
                        } else {
                            List m2345h0 = AbstractC1148q.m2345h0(c5060l.mo8283h("data-src"), c5060l.mo8283h("data-original"), c5060l.mo8283h("src"));
                            String mo8283h2 = c5060l.mo8283h("data-srcset");
                            String mo8283h3 = c5060l.mo8283h("srcset");
                            C5060l c5060l2 = c5060l.f20497m;
                            char c6 = 0;
                            if (c5060l2 != null) {
                                if (!AbstractC5444k.m9023c(c5060l2.f20478p.f22192n, "picture")) {
                                    c5060l2 = null;
                                }
                                if (c5060l2 != null && (m9658U = AbstractC5852a.m9658U("source[srcset]", c5060l2)) != null) {
                                    str7 = m9658U.mo8283h("srcset");
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    List<String> m2345h02 = AbstractC1148q.m2345h0(mo8283h2, mo8283h3, str7);
                                    ArrayList arrayList7 = new ArrayList();
                                    for (String str16 : m2345h02) {
                                        AbstractC5444k.m9025e(str16);
                                        char[] cArr = new char[1];
                                        cArr[c6] = ',';
                                        C1127I m2291C0 = AbstractC1147p.m2291C0(AbstractC7049p.m12369r1(str16, cArr, 0, 6));
                                        ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(m2291C0, 10));
                                        Iterator it6 = m2291C0.iterator();
                                        while (true) {
                                            ListIterator listIterator = ((C1126H) it6).f3918m;
                                            if (listIterator.hasPrevious()) {
                                                String obj8 = AbstractC7049p.m12333E1((String) listIterator.previous()).toString();
                                                arrayList8.add(AbstractC7049p.m12376y1(' ', obj8, obj8));
                                            }
                                        }
                                        AbstractC1154w.m2361v0(arrayList7, arrayList8);
                                        c6 = 0;
                                    }
                                    c6897h = new C6897h(AbstractC6904o.m12211x0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(AbstractC1147p.m2317c1(m2345h0, arrayList7)), C5403t2.f21985u), new C5271I(1, C5407u2.f22004b, C12505z.class, "resolve", "resolve(Ljava/lang/String;)Lokhttp3/HttpUrl;", 0, 2)));
                                    while (true) {
                                        if (c6897h.hasNext()) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = c6897h.next();
                                        C12505z c12505z2 = (C12505z) obj2;
                                        if (c12505z2.f52741j && c12505z2.f52733b.length() == 0 && c12505z2.f52734c.length() == 0) {
                                            Set<String> set = C5407u2.f22007e;
                                            if (!(set instanceof Collection) || !set.isEmpty()) {
                                                for (String str17 : set) {
                                                    String str18 = c12505z2.f52735d;
                                                    if (AbstractC5444k.m9023c(str18, str17)) {
                                                        break;
                                                    }
                                                    if (AbstractC7056w.m12383A0(str18, "." + str17, false)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c12505z = (C12505z) obj2;
                                    if (c12505z != null) {
                                        c0911j = new C0911j(m12394L0, c12505z.f52740i);
                                    }
                                }
                            }
                            str7 = null;
                            if (str7 == null) {
                            }
                            List<String> m2345h022 = AbstractC1148q.m2345h0(mo8283h2, mo8283h3, str7);
                            ArrayList arrayList72 = new ArrayList();
                            while (r3.hasNext()) {
                            }
                            c6897h = new C6897h(AbstractC6904o.m12211x0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(AbstractC1147p.m2317c1(m2345h0, arrayList72)), C5403t2.f21985u), new C5271I(1, C5407u2.f22004b, C12505z.class, "resolve", "resolve(Ljava/lang/String;)Lokhttp3/HttpUrl;", 0, 2)));
                            while (true) {
                                if (c6897h.hasNext()) {
                                }
                            }
                            c12505z = (C12505z) obj2;
                            if (c12505z != null) {
                            }
                        }
                        if (c0911j == null) {
                            arrayList6.add(c0911j);
                        }
                        i12 = 1;
                    }
                    c0911j = null;
                    if (c0911j == null) {
                    }
                    i12 = 1;
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList9 = new ArrayList();
                int size6 = arrayList6.size();
                int i15 = 0;
                while (i15 < size6) {
                    Object obj9 = arrayList6.get(i15);
                    i15++;
                    if (hashSet.add(Integer.valueOf(((Number) ((C0911j) obj9).f3268m).intValue()))) {
                        arrayList9.add(obj9);
                    }
                }
                List m2324j12 = AbstractC1147p.m2324j1(arrayList9, new C5340e(7));
                r72 = new ArrayList(AbstractC1149r.m2354q0(m2324j12, 10));
                Iterator it7 = m2324j12.iterator();
                while (it7.hasNext()) {
                    r72.add((String) ((C0911j) it7.next()).f3269n);
                }
            }
        }
        collection = r72;
        if (collection == null) {
        }
    }
}

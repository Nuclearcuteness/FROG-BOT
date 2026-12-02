package p193W4;

import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1127I;
import p059G6.C1326d;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p150R4.C3906j3;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.C6901l;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: W4.h */
/* loaded from: classes3.dex */
public final class C5352h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21718q;

    /* renamed from: r */
    public /* synthetic */ Object f21719r;

    /* renamed from: s */
    public final /* synthetic */ C5379n2 f21720s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC3103i f21721t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5352h(C5379n2 c5379n2, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21720s = c5379n2;
        this.f21721t = (AbstractC3103i) interfaceC5044e;
    }

    /* renamed from: s */
    public static final C7643J m8838s(InterfaceC7631D interfaceC7631D, InterfaceC5044e interfaceC5044e, String str, InterfaceC5040a interfaceC5040a) {
        return AbstractC7635F.m13224e(interfaceC7631D, AbstractC7655P.f31476b, null, new C5348g(interfaceC5040a, str, interfaceC5044e, null), 2);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5352h) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5352h c5352h = new C5352h(this.f21720s, this.f21721t, interfaceC2717d);
        c5352h.f21719r = obj;
        return c5352h;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        final int i8 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f21718q;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f21719r;
            C1326d m7859A = AbstractC4759u.m7859A();
            C5371l2 c5371l2 = C5371l2.f21793a;
            boolean m8862b = C5371l2.m8862b("qi");
            ?? r52 = this.f21721t;
            final C5379n2 c5379n2 = this.f21720s;
            if (m8862b) {
                final int i10 = 0;
                m7859A.add(m8838s(interfaceC7631D, r52, "qi", new InterfaceC5040a() { // from class: W4.f
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Object obj2;
                        Object obj3;
                        String str;
                        Iterator it;
                        String str2;
                        Object obj4;
                        String str3;
                        Object obj5;
                        Object obj6;
                        String str4;
                        Object obj7;
                        List list;
                        Object obj8;
                        Object obj9;
                        Object obj10;
                        int i11;
                        String str5;
                        String str6;
                        JSONArray optJSONArray;
                        Object obj11;
                        String str7;
                        String str8 = "altTitles";
                        int i12 = 0;
                        int i13 = 1;
                        switch (i10) {
                            case 0:
                                C5364k c5364k = C5364k.f21771a;
                                C5379n2 c5379n22 = c5379n2;
                                JSONArray optJSONArray2 = new JSONObject(C5364k.m8848g("https://api.qimanga.com/api/v1/series/search?page=1&perPage=20&q=".concat(C5364k.m8847f(c5379n22.f21845b)))).optJSONArray("data");
                                if (optJSONArray2 != null) {
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                                    ArrayList arrayList = new ArrayList();
                                    C6433e it2 = m6345m0.iterator();
                                    while (it2.f25940o) {
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(it2.mo2221a());
                                        if (optJSONObject != null) {
                                            arrayList.add(optJSONObject);
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 < size) {
                                            obj2 = arrayList.get(i14);
                                            i14++;
                                            JSONObject jSONObject = (JSONObject) obj2;
                                            C5364k c5364k2 = C5364k.f21771a;
                                            String optString = jSONObject.optString("title");
                                            AbstractC5444k.m9027g(optString, "optString(...)");
                                            String optString2 = jSONObject.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString2, "optString(...)");
                                            if (!C5364k.m8859r(c5379n22, optString, optString2) || AbstractC5444k.m9023c(jSONObject.optString("type"), "NOVEL")) {
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    JSONObject jSONObject2 = (JSONObject) obj2;
                                    if (jSONObject2 != null) {
                                        return new C5359i2("Qi Scans", AbstractC5147m.m8427F("https://qimanga.com/series/", jSONObject2.getString("slug")), "qi");
                                    }
                                }
                                return null;
                            case 1:
                                C5364k c5364k3 = C5364k.f21771a;
                                C5379n2 c5379n23 = c5379n2;
                                Iterator it3 = c5379n23.f21853j.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj3 = it3.next();
                                        C0911j c0911j = (C0911j) obj3;
                                        String str9 = (String) c0911j.f3268m;
                                        String str10 = (String) c0911j.f3269n;
                                        if (!AbstractC7056w.m12384B0(str9, "MangaDex", true) || !AbstractC7056w.m12391I0(str10, "https://mangadex.org/title/", false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                C0911j c0911j2 = (C0911j) obj3;
                                if (c0911j2 == null || (str3 = (String) c0911j2.f3269n) == null) {
                                    str = null;
                                } else {
                                    String m12374w1 = AbstractC7049p.m12374w1(str3, "/title/", str3);
                                    str = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                                }
                                if (str != null && !AbstractC7049p.m12354c1(str)) {
                                    return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(str), "mangadex");
                                }
                                List m2345h0 = AbstractC1148q.m2345h0(c5379n23.f21845b, c5379n23.f21846c);
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj12 : m2345h0) {
                                    if (!AbstractC7049p.m12354c1((String) obj12)) {
                                        arrayList2.add(obj12);
                                    }
                                }
                                Iterator it4 = AbstractC1147p.m2295G0(arrayList2).iterator();
                                while (it4.hasNext()) {
                                    JSONArray optJSONArray3 = new JSONObject(C5364k.m8849h("https://api.mangadex.org/manga?limit=20&title=".concat(C5364k.m8847f((String) it4.next())))).optJSONArray("data");
                                    if (optJSONArray3 != null) {
                                        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                                        ArrayList arrayList3 = new ArrayList();
                                        C6433e it5 = m6345m02.iterator();
                                        while (it5.f25940o) {
                                            JSONObject optJSONObject2 = optJSONArray3.optJSONObject(it5.mo2221a());
                                            if (optJSONObject2 != null) {
                                                arrayList3.add(optJSONObject2);
                                            }
                                        }
                                        int size2 = arrayList3.size();
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 < size2) {
                                                obj4 = arrayList3.get(i15);
                                                i15++;
                                                it = it4;
                                                JSONObject optJSONObject3 = ((JSONObject) obj4).optJSONObject("attributes");
                                                if (optJSONObject3 != null) {
                                                    C5364k c5364k4 = C5364k.f21771a;
                                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(C5364k.m8855n(optJSONObject3.optJSONObject("title")), C5364k.m8853l(optJSONObject3.optJSONArray(str8)));
                                                    if (!m2317c1.isEmpty()) {
                                                        int size3 = m2317c1.size();
                                                        str2 = str8;
                                                        int i16 = 0;
                                                        while (i16 < size3) {
                                                            Object obj13 = m2317c1.get(i16);
                                                            i16++;
                                                            ArrayList arrayList4 = m2317c1;
                                                            if (!C5364k.m8859r(c5379n23, (String) obj13, "")) {
                                                                m2317c1 = arrayList4;
                                                            }
                                                        }
                                                        it4 = it;
                                                        str8 = str2;
                                                    }
                                                }
                                                str2 = str8;
                                                it4 = it;
                                                str8 = str2;
                                            } else {
                                                it = it4;
                                                str2 = str8;
                                                obj4 = null;
                                            }
                                        }
                                        JSONObject jSONObject3 = (JSONObject) obj4;
                                        if (jSONObject3 != null) {
                                            String optString3 = jSONObject3.optString("id");
                                            AbstractC5444k.m9025e(optString3);
                                            if (!AbstractC7049p.m12354c1(optString3)) {
                                                return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(optString3), "mangadex");
                                            }
                                        }
                                        it4 = it;
                                        str8 = str2;
                                    }
                                }
                                return null;
                            case 2:
                                C5364k c5364k5 = C5364k.f21771a;
                                C5379n2 c5379n24 = c5379n2;
                                Iterator it6 = c5379n24.f21853j.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        obj5 = it6.next();
                                        C0911j c0911j3 = (C0911j) obj5;
                                        String str11 = (String) c0911j3.f3268m;
                                        String str12 = (String) c0911j3.f3269n;
                                        if (!AbstractC7056w.m12384B0(str11, "Vortex Scans", true) || !AbstractC7056w.m12391I0(str12, "https://vortexscans.org/series/", false)) {
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                }
                                C0911j c0911j4 = (C0911j) obj5;
                                if (c0911j4 != null && (str4 = (String) c0911j4.f3269n) != null) {
                                    return new C5359i2("Vortex Scans", str4, "vortex");
                                }
                                JSONArray optJSONArray4 = new JSONObject(C5364k.m8848g("https://api.vortexscans.org/api/query?perPage=18&searchTerm=" + C5364k.m8847f(c5379n24.f21845b) + "&page=1")).optJSONArray("posts");
                                if (optJSONArray4 != null) {
                                    C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray4.length());
                                    ArrayList arrayList5 = new ArrayList();
                                    C6433e it7 = m6345m03.iterator();
                                    while (it7.f25940o) {
                                        JSONObject optJSONObject4 = optJSONArray4.optJSONObject(it7.mo2221a());
                                        if (optJSONObject4 != null) {
                                            arrayList5.add(optJSONObject4);
                                        }
                                    }
                                    int size4 = arrayList5.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < size4) {
                                            Object obj14 = arrayList5.get(i17);
                                            i17++;
                                            JSONObject jSONObject4 = (JSONObject) obj14;
                                            C5364k c5364k6 = C5364k.f21771a;
                                            int i18 = size4;
                                            String optString4 = jSONObject4.optString("postTitle");
                                            AbstractC5444k.m9027g(optString4, "optString(...)");
                                            String optString5 = jSONObject4.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString5, "optString(...)");
                                            if (!C5364k.m8859r(c5379n24, optString4, optString5) || AbstractC5444k.m9023c(jSONObject4.optString("seriesType"), "NOVEL") || jSONObject4.optBoolean("isNovel")) {
                                                size4 = i18;
                                            } else {
                                                obj6 = obj14;
                                            }
                                        } else {
                                            obj6 = null;
                                        }
                                    }
                                    JSONObject jSONObject5 = (JSONObject) obj6;
                                    if (jSONObject5 != null) {
                                        return new C5359i2("Vortex Scans", "https://vortexscans.org/series/" + jSONObject5.getString("slug") + "#" + jSONObject5.getInt("id"), "vortex");
                                    }
                                }
                                return null;
                            case 3:
                                C5364k c5364k7 = C5364k.f21771a;
                                C5379n2 c5379n25 = c5379n2;
                                C6901l c6901l = new C6901l(C7047n.m12321c(C5364k.f21777g, C5364k.m8848g("https://demonicscans.org/search.php?manga=".concat(C5364k.m8847f(c5379n25.f21845b)))));
                                while (true) {
                                    if (c6901l.hasNext()) {
                                        obj7 = c6901l.next();
                                        C5364k c5364k8 = C5364k.f21771a;
                                        if (C5364k.m8859r(c5379n25, C5364k.m8846e((String) ((C1127I) ((C7045l) obj7).m12317a()).get(2)), "")) {
                                        }
                                    } else {
                                        obj7 = null;
                                    }
                                }
                                C7045l c7045l = (C7045l) obj7;
                                if (c7045l == null) {
                                    return null;
                                }
                                String uri = new URI("https://demonicscans.org").resolve(AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(1), "&amp;", "&", false)).toString();
                                AbstractC5444k.m9027g(uri, "toString(...)");
                                return new C5359i2("Manga Demon", uri, "demon");
                            case 4:
                                C5379n2 c5379n26 = c5379n2;
                                C5364k c5364k9 = C5364k.f21771a;
                                long currentTimeMillis = System.currentTimeMillis();
                                C0911j c0911j5 = C5364k.f21773c;
                                if (c0911j5 == null || currentTimeMillis - ((Number) c0911j5.f3268m).longValue() >= 600000) {
                                    JSONArray jSONArray = C5364k.m8850i("browse.json").getJSONObject("pageProps").getJSONArray("series");
                                    C6434f m6345m04 = AbstractC3487a.m6345m0(0, jSONArray.length());
                                    ArrayList arrayList6 = new ArrayList();
                                    C6433e it8 = m6345m04.iterator();
                                    while (it8.f25940o) {
                                        JSONObject optJSONObject5 = jSONArray.optJSONObject(it8.mo2221a());
                                        if (optJSONObject5 != null) {
                                            arrayList6.add(optJSONObject5);
                                        }
                                    }
                                    C5364k.f21773c = new C0911j(Long.valueOf(currentTimeMillis), arrayList6);
                                    list = arrayList6;
                                } else {
                                    list = (List) c0911j5.f3269n;
                                }
                                Iterator it9 = list.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        obj8 = it9.next();
                                        JSONObject jSONObject6 = (JSONObject) obj8;
                                        C5364k c5364k10 = C5364k.f21771a;
                                        String optString6 = jSONObject6.optString("title");
                                        AbstractC5444k.m9027g(optString6, "optString(...)");
                                        JSONArray optJSONArray5 = jSONObject6.optJSONArray("altTitles");
                                        String m2306R0 = optJSONArray5 != null ? AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray5.length()), "•", null, null, 0, null, new C5324a(optJSONArray5, 2), 30) : null;
                                        if (m2306R0 == null) {
                                            m2306R0 = "";
                                        }
                                        if (C5364k.m8859r(c5379n26, optString6, m2306R0)) {
                                        }
                                    } else {
                                        obj8 = null;
                                    }
                                }
                                JSONObject jSONObject7 = (JSONObject) obj8;
                                if (jSONObject7 == null) {
                                    return null;
                                }
                                return new C5359i2("Flame Comics", AbstractC10303E.m16467u(jSONObject7.getInt("series_id"), "https://flamecomics.xyz/series/"), "flame");
                            case 5:
                                C5364k c5364k11 = C5364k.f21771a;
                                C5379n2 c5379n27 = c5379n2;
                                Iterator it10 = c5379n27.f21853j.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        obj9 = it10.next();
                                        C0911j c0911j6 = (C0911j) obj9;
                                        String str13 = (String) c0911j6.f3268m;
                                        String str14 = (String) c0911j6.f3269n;
                                        if (!AbstractC7056w.m12384B0(str13, "Asura Scans", true) || !AbstractC7056w.m12391I0(str14, "https://api.asurascans.com/api/series/", false)) {
                                        }
                                    } else {
                                        obj9 = null;
                                    }
                                }
                                C0911j c0911j7 = (C0911j) obj9;
                                if (c0911j7 != null && (str6 = (String) c0911j7.f3269n) != null) {
                                    return new C5359i2("Asura Scans", str6, "asura");
                                }
                                JSONArray optJSONArray6 = new JSONObject(C5364k.m8848g("https://api.asurascans.com/api/series?offset=0&limit=20&search=".concat(C5364k.m8847f(c5379n27.f21845b)))).optJSONArray("data");
                                if (optJSONArray6 != null) {
                                    C6434f m6345m05 = AbstractC3487a.m6345m0(0, optJSONArray6.length());
                                    ArrayList arrayList7 = new ArrayList();
                                    C6433e it11 = m6345m05.iterator();
                                    while (it11.f25940o) {
                                        JSONObject optJSONObject6 = optJSONArray6.optJSONObject(it11.mo2221a());
                                        if (optJSONObject6 != null) {
                                            arrayList7.add(optJSONObject6);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < size5) {
                                            obj10 = arrayList7.get(i19);
                                            i19++;
                                            JSONObject jSONObject8 = (JSONObject) obj10;
                                            JSONArray optJSONArray7 = jSONObject8.optJSONArray("alt_titles");
                                            if (optJSONArray7 != null) {
                                                i11 = size5;
                                                str5 = AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray7.length()), "•", null, null, 0, null, new C5324a(optJSONArray7, 1), 30);
                                            } else {
                                                i11 = size5;
                                                str5 = null;
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            C5364k c5364k12 = C5364k.f21771a;
                                            String optString7 = jSONObject8.optString("title");
                                            AbstractC5444k.m9027g(optString7, "optString(...)");
                                            if (!C5364k.m8859r(c5379n27, optString7, str5)) {
                                                size5 = i11;
                                            }
                                        } else {
                                            obj10 = null;
                                        }
                                    }
                                    JSONObject jSONObject9 = (JSONObject) obj10;
                                    if (jSONObject9 != null) {
                                        return new C5359i2("Asura Scans", AbstractC5147m.m8427F("https://api.asurascans.com/api/series/", jSONObject9.getString("slug")), "asura");
                                    }
                                }
                                return null;
                            case 6:
                                C5364k c5364k13 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "Mangabat", "https://www.mangabats.com", "mangabat");
                            case 7:
                                C5364k c5364k14 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "MangaKakalot", "https://www.kakamanga.com", "mangakakalot");
                            default:
                                C5364k c5364k15 = C5364k.f21771a;
                                C5379n2 c5379n28 = c5379n2;
                                String str15 = c5379n28.f21845b;
                                StringBuilder sb = new StringBuilder();
                                int length = str15.length();
                                for (int i20 = 0; i20 < length; i20++) {
                                    char charAt = str15.charAt(i20);
                                    if (Character.isLetterOrDigit(charAt) || charAt == ' ') {
                                        sb.append(charAt);
                                    }
                                }
                                String m12332D1 = AbstractC7049p.m12332D1(50, AbstractC7049p.m12333E1(sb.toString()).toString());
                                if (m12332D1.length() != 0) {
                                    JSONObject optJSONObject7 = new JSONObject(C5364k.m8848g("https://api.mangak.io/titles/search?q=" + C5364k.m8847f(m12332D1) + "&page=1&limit=24")).optJSONObject("data");
                                    if (optJSONObject7 != null && (optJSONArray = optJSONObject7.optJSONArray("items")) != null) {
                                        C6434f m6345m06 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                        ArrayList arrayList8 = new ArrayList();
                                        C6433e it12 = m6345m06.iterator();
                                        while (it12.f25940o) {
                                            JSONObject optJSONObject8 = optJSONArray.optJSONObject(it12.mo2221a());
                                            if (optJSONObject8 != null) {
                                                arrayList8.add(optJSONObject8);
                                            }
                                        }
                                        int size6 = arrayList8.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size6) {
                                                obj11 = arrayList8.get(i21);
                                                i21 += i13;
                                                JSONObject jSONObject10 = (JSONObject) obj11;
                                                JSONArray optJSONArray8 = jSONObject10.optJSONArray("alt_names");
                                                if (optJSONArray8 != null) {
                                                    C6434f m6345m07 = AbstractC3487a.m6345m0(i12, optJSONArray8.length());
                                                    ArrayList arrayList9 = new ArrayList();
                                                    C6433e it13 = m6345m07.iterator();
                                                    while (it13.f25940o) {
                                                        JSONObject optJSONObject9 = optJSONArray8.optJSONObject(it13.mo2221a());
                                                        if (optJSONObject9 != null) {
                                                            arrayList9.add(optJSONObject9);
                                                        }
                                                    }
                                                    str7 = AbstractC1147p.m2306R0(arrayList9, "•", null, null, 0, null, new C3906j3(20), 30);
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                if (!jSONObject10.optBoolean("is_adult")) {
                                                    C5364k c5364k16 = C5364k.f21771a;
                                                    String optString8 = jSONObject10.optString("name");
                                                    AbstractC5444k.m9027g(optString8, "optString(...)");
                                                    if (C5364k.m8859r(c5379n28, optString8, str7)) {
                                                    }
                                                }
                                                i12 = 0;
                                                i13 = 1;
                                            } else {
                                                obj11 = null;
                                            }
                                        }
                                        JSONObject jSONObject11 = (JSONObject) obj11;
                                        if (jSONObject11 != null) {
                                            String optString9 = jSONObject11.optString("url");
                                            AbstractC5444k.m9025e(optString9);
                                            if (!AbstractC7049p.m12371t1(optString9, '/')) {
                                                optString9 = null;
                                            }
                                            if (optString9 != null) {
                                                return new C5359i2("MangaK", AbstractC5147m.m8444o("https://mangak.io", optString9, "#", jSONObject11.getString("id")), "mangak");
                                            }
                                        }
                                    }
                                }
                                return null;
                        }
                    }
                }));
            }
            if (C5371l2.m8862b("mangadex")) {
                m7859A.add(m8838s(interfaceC7631D, r52, "mangadex", new InterfaceC5040a() { // from class: W4.f
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Object obj2;
                        Object obj3;
                        String str;
                        Iterator it;
                        String str2;
                        Object obj4;
                        String str3;
                        Object obj5;
                        Object obj6;
                        String str4;
                        Object obj7;
                        List list;
                        Object obj8;
                        Object obj9;
                        Object obj10;
                        int i11;
                        String str5;
                        String str6;
                        JSONArray optJSONArray;
                        Object obj11;
                        String str7;
                        String str8 = "altTitles";
                        int i12 = 0;
                        int i13 = 1;
                        switch (i8) {
                            case 0:
                                C5364k c5364k = C5364k.f21771a;
                                C5379n2 c5379n22 = c5379n2;
                                JSONArray optJSONArray2 = new JSONObject(C5364k.m8848g("https://api.qimanga.com/api/v1/series/search?page=1&perPage=20&q=".concat(C5364k.m8847f(c5379n22.f21845b)))).optJSONArray("data");
                                if (optJSONArray2 != null) {
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                                    ArrayList arrayList = new ArrayList();
                                    C6433e it2 = m6345m0.iterator();
                                    while (it2.f25940o) {
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(it2.mo2221a());
                                        if (optJSONObject != null) {
                                            arrayList.add(optJSONObject);
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 < size) {
                                            obj2 = arrayList.get(i14);
                                            i14++;
                                            JSONObject jSONObject = (JSONObject) obj2;
                                            C5364k c5364k2 = C5364k.f21771a;
                                            String optString = jSONObject.optString("title");
                                            AbstractC5444k.m9027g(optString, "optString(...)");
                                            String optString2 = jSONObject.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString2, "optString(...)");
                                            if (!C5364k.m8859r(c5379n22, optString, optString2) || AbstractC5444k.m9023c(jSONObject.optString("type"), "NOVEL")) {
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    JSONObject jSONObject2 = (JSONObject) obj2;
                                    if (jSONObject2 != null) {
                                        return new C5359i2("Qi Scans", AbstractC5147m.m8427F("https://qimanga.com/series/", jSONObject2.getString("slug")), "qi");
                                    }
                                }
                                return null;
                            case 1:
                                C5364k c5364k3 = C5364k.f21771a;
                                C5379n2 c5379n23 = c5379n2;
                                Iterator it3 = c5379n23.f21853j.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj3 = it3.next();
                                        C0911j c0911j = (C0911j) obj3;
                                        String str9 = (String) c0911j.f3268m;
                                        String str10 = (String) c0911j.f3269n;
                                        if (!AbstractC7056w.m12384B0(str9, "MangaDex", true) || !AbstractC7056w.m12391I0(str10, "https://mangadex.org/title/", false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                C0911j c0911j2 = (C0911j) obj3;
                                if (c0911j2 == null || (str3 = (String) c0911j2.f3269n) == null) {
                                    str = null;
                                } else {
                                    String m12374w1 = AbstractC7049p.m12374w1(str3, "/title/", str3);
                                    str = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                                }
                                if (str != null && !AbstractC7049p.m12354c1(str)) {
                                    return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(str), "mangadex");
                                }
                                List m2345h0 = AbstractC1148q.m2345h0(c5379n23.f21845b, c5379n23.f21846c);
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj12 : m2345h0) {
                                    if (!AbstractC7049p.m12354c1((String) obj12)) {
                                        arrayList2.add(obj12);
                                    }
                                }
                                Iterator it4 = AbstractC1147p.m2295G0(arrayList2).iterator();
                                while (it4.hasNext()) {
                                    JSONArray optJSONArray3 = new JSONObject(C5364k.m8849h("https://api.mangadex.org/manga?limit=20&title=".concat(C5364k.m8847f((String) it4.next())))).optJSONArray("data");
                                    if (optJSONArray3 != null) {
                                        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                                        ArrayList arrayList3 = new ArrayList();
                                        C6433e it5 = m6345m02.iterator();
                                        while (it5.f25940o) {
                                            JSONObject optJSONObject2 = optJSONArray3.optJSONObject(it5.mo2221a());
                                            if (optJSONObject2 != null) {
                                                arrayList3.add(optJSONObject2);
                                            }
                                        }
                                        int size2 = arrayList3.size();
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 < size2) {
                                                obj4 = arrayList3.get(i15);
                                                i15++;
                                                it = it4;
                                                JSONObject optJSONObject3 = ((JSONObject) obj4).optJSONObject("attributes");
                                                if (optJSONObject3 != null) {
                                                    C5364k c5364k4 = C5364k.f21771a;
                                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(C5364k.m8855n(optJSONObject3.optJSONObject("title")), C5364k.m8853l(optJSONObject3.optJSONArray(str8)));
                                                    if (!m2317c1.isEmpty()) {
                                                        int size3 = m2317c1.size();
                                                        str2 = str8;
                                                        int i16 = 0;
                                                        while (i16 < size3) {
                                                            Object obj13 = m2317c1.get(i16);
                                                            i16++;
                                                            ArrayList arrayList4 = m2317c1;
                                                            if (!C5364k.m8859r(c5379n23, (String) obj13, "")) {
                                                                m2317c1 = arrayList4;
                                                            }
                                                        }
                                                        it4 = it;
                                                        str8 = str2;
                                                    }
                                                }
                                                str2 = str8;
                                                it4 = it;
                                                str8 = str2;
                                            } else {
                                                it = it4;
                                                str2 = str8;
                                                obj4 = null;
                                            }
                                        }
                                        JSONObject jSONObject3 = (JSONObject) obj4;
                                        if (jSONObject3 != null) {
                                            String optString3 = jSONObject3.optString("id");
                                            AbstractC5444k.m9025e(optString3);
                                            if (!AbstractC7049p.m12354c1(optString3)) {
                                                return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(optString3), "mangadex");
                                            }
                                        }
                                        it4 = it;
                                        str8 = str2;
                                    }
                                }
                                return null;
                            case 2:
                                C5364k c5364k5 = C5364k.f21771a;
                                C5379n2 c5379n24 = c5379n2;
                                Iterator it6 = c5379n24.f21853j.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        obj5 = it6.next();
                                        C0911j c0911j3 = (C0911j) obj5;
                                        String str11 = (String) c0911j3.f3268m;
                                        String str12 = (String) c0911j3.f3269n;
                                        if (!AbstractC7056w.m12384B0(str11, "Vortex Scans", true) || !AbstractC7056w.m12391I0(str12, "https://vortexscans.org/series/", false)) {
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                }
                                C0911j c0911j4 = (C0911j) obj5;
                                if (c0911j4 != null && (str4 = (String) c0911j4.f3269n) != null) {
                                    return new C5359i2("Vortex Scans", str4, "vortex");
                                }
                                JSONArray optJSONArray4 = new JSONObject(C5364k.m8848g("https://api.vortexscans.org/api/query?perPage=18&searchTerm=" + C5364k.m8847f(c5379n24.f21845b) + "&page=1")).optJSONArray("posts");
                                if (optJSONArray4 != null) {
                                    C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray4.length());
                                    ArrayList arrayList5 = new ArrayList();
                                    C6433e it7 = m6345m03.iterator();
                                    while (it7.f25940o) {
                                        JSONObject optJSONObject4 = optJSONArray4.optJSONObject(it7.mo2221a());
                                        if (optJSONObject4 != null) {
                                            arrayList5.add(optJSONObject4);
                                        }
                                    }
                                    int size4 = arrayList5.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < size4) {
                                            Object obj14 = arrayList5.get(i17);
                                            i17++;
                                            JSONObject jSONObject4 = (JSONObject) obj14;
                                            C5364k c5364k6 = C5364k.f21771a;
                                            int i18 = size4;
                                            String optString4 = jSONObject4.optString("postTitle");
                                            AbstractC5444k.m9027g(optString4, "optString(...)");
                                            String optString5 = jSONObject4.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString5, "optString(...)");
                                            if (!C5364k.m8859r(c5379n24, optString4, optString5) || AbstractC5444k.m9023c(jSONObject4.optString("seriesType"), "NOVEL") || jSONObject4.optBoolean("isNovel")) {
                                                size4 = i18;
                                            } else {
                                                obj6 = obj14;
                                            }
                                        } else {
                                            obj6 = null;
                                        }
                                    }
                                    JSONObject jSONObject5 = (JSONObject) obj6;
                                    if (jSONObject5 != null) {
                                        return new C5359i2("Vortex Scans", "https://vortexscans.org/series/" + jSONObject5.getString("slug") + "#" + jSONObject5.getInt("id"), "vortex");
                                    }
                                }
                                return null;
                            case 3:
                                C5364k c5364k7 = C5364k.f21771a;
                                C5379n2 c5379n25 = c5379n2;
                                C6901l c6901l = new C6901l(C7047n.m12321c(C5364k.f21777g, C5364k.m8848g("https://demonicscans.org/search.php?manga=".concat(C5364k.m8847f(c5379n25.f21845b)))));
                                while (true) {
                                    if (c6901l.hasNext()) {
                                        obj7 = c6901l.next();
                                        C5364k c5364k8 = C5364k.f21771a;
                                        if (C5364k.m8859r(c5379n25, C5364k.m8846e((String) ((C1127I) ((C7045l) obj7).m12317a()).get(2)), "")) {
                                        }
                                    } else {
                                        obj7 = null;
                                    }
                                }
                                C7045l c7045l = (C7045l) obj7;
                                if (c7045l == null) {
                                    return null;
                                }
                                String uri = new URI("https://demonicscans.org").resolve(AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(1), "&amp;", "&", false)).toString();
                                AbstractC5444k.m9027g(uri, "toString(...)");
                                return new C5359i2("Manga Demon", uri, "demon");
                            case 4:
                                C5379n2 c5379n26 = c5379n2;
                                C5364k c5364k9 = C5364k.f21771a;
                                long currentTimeMillis = System.currentTimeMillis();
                                C0911j c0911j5 = C5364k.f21773c;
                                if (c0911j5 == null || currentTimeMillis - ((Number) c0911j5.f3268m).longValue() >= 600000) {
                                    JSONArray jSONArray = C5364k.m8850i("browse.json").getJSONObject("pageProps").getJSONArray("series");
                                    C6434f m6345m04 = AbstractC3487a.m6345m0(0, jSONArray.length());
                                    ArrayList arrayList6 = new ArrayList();
                                    C6433e it8 = m6345m04.iterator();
                                    while (it8.f25940o) {
                                        JSONObject optJSONObject5 = jSONArray.optJSONObject(it8.mo2221a());
                                        if (optJSONObject5 != null) {
                                            arrayList6.add(optJSONObject5);
                                        }
                                    }
                                    C5364k.f21773c = new C0911j(Long.valueOf(currentTimeMillis), arrayList6);
                                    list = arrayList6;
                                } else {
                                    list = (List) c0911j5.f3269n;
                                }
                                Iterator it9 = list.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        obj8 = it9.next();
                                        JSONObject jSONObject6 = (JSONObject) obj8;
                                        C5364k c5364k10 = C5364k.f21771a;
                                        String optString6 = jSONObject6.optString("title");
                                        AbstractC5444k.m9027g(optString6, "optString(...)");
                                        JSONArray optJSONArray5 = jSONObject6.optJSONArray("altTitles");
                                        String m2306R0 = optJSONArray5 != null ? AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray5.length()), "•", null, null, 0, null, new C5324a(optJSONArray5, 2), 30) : null;
                                        if (m2306R0 == null) {
                                            m2306R0 = "";
                                        }
                                        if (C5364k.m8859r(c5379n26, optString6, m2306R0)) {
                                        }
                                    } else {
                                        obj8 = null;
                                    }
                                }
                                JSONObject jSONObject7 = (JSONObject) obj8;
                                if (jSONObject7 == null) {
                                    return null;
                                }
                                return new C5359i2("Flame Comics", AbstractC10303E.m16467u(jSONObject7.getInt("series_id"), "https://flamecomics.xyz/series/"), "flame");
                            case 5:
                                C5364k c5364k11 = C5364k.f21771a;
                                C5379n2 c5379n27 = c5379n2;
                                Iterator it10 = c5379n27.f21853j.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        obj9 = it10.next();
                                        C0911j c0911j6 = (C0911j) obj9;
                                        String str13 = (String) c0911j6.f3268m;
                                        String str14 = (String) c0911j6.f3269n;
                                        if (!AbstractC7056w.m12384B0(str13, "Asura Scans", true) || !AbstractC7056w.m12391I0(str14, "https://api.asurascans.com/api/series/", false)) {
                                        }
                                    } else {
                                        obj9 = null;
                                    }
                                }
                                C0911j c0911j7 = (C0911j) obj9;
                                if (c0911j7 != null && (str6 = (String) c0911j7.f3269n) != null) {
                                    return new C5359i2("Asura Scans", str6, "asura");
                                }
                                JSONArray optJSONArray6 = new JSONObject(C5364k.m8848g("https://api.asurascans.com/api/series?offset=0&limit=20&search=".concat(C5364k.m8847f(c5379n27.f21845b)))).optJSONArray("data");
                                if (optJSONArray6 != null) {
                                    C6434f m6345m05 = AbstractC3487a.m6345m0(0, optJSONArray6.length());
                                    ArrayList arrayList7 = new ArrayList();
                                    C6433e it11 = m6345m05.iterator();
                                    while (it11.f25940o) {
                                        JSONObject optJSONObject6 = optJSONArray6.optJSONObject(it11.mo2221a());
                                        if (optJSONObject6 != null) {
                                            arrayList7.add(optJSONObject6);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < size5) {
                                            obj10 = arrayList7.get(i19);
                                            i19++;
                                            JSONObject jSONObject8 = (JSONObject) obj10;
                                            JSONArray optJSONArray7 = jSONObject8.optJSONArray("alt_titles");
                                            if (optJSONArray7 != null) {
                                                i11 = size5;
                                                str5 = AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray7.length()), "•", null, null, 0, null, new C5324a(optJSONArray7, 1), 30);
                                            } else {
                                                i11 = size5;
                                                str5 = null;
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            C5364k c5364k12 = C5364k.f21771a;
                                            String optString7 = jSONObject8.optString("title");
                                            AbstractC5444k.m9027g(optString7, "optString(...)");
                                            if (!C5364k.m8859r(c5379n27, optString7, str5)) {
                                                size5 = i11;
                                            }
                                        } else {
                                            obj10 = null;
                                        }
                                    }
                                    JSONObject jSONObject9 = (JSONObject) obj10;
                                    if (jSONObject9 != null) {
                                        return new C5359i2("Asura Scans", AbstractC5147m.m8427F("https://api.asurascans.com/api/series/", jSONObject9.getString("slug")), "asura");
                                    }
                                }
                                return null;
                            case 6:
                                C5364k c5364k13 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "Mangabat", "https://www.mangabats.com", "mangabat");
                            case 7:
                                C5364k c5364k14 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "MangaKakalot", "https://www.kakamanga.com", "mangakakalot");
                            default:
                                C5364k c5364k15 = C5364k.f21771a;
                                C5379n2 c5379n28 = c5379n2;
                                String str15 = c5379n28.f21845b;
                                StringBuilder sb = new StringBuilder();
                                int length = str15.length();
                                for (int i20 = 0; i20 < length; i20++) {
                                    char charAt = str15.charAt(i20);
                                    if (Character.isLetterOrDigit(charAt) || charAt == ' ') {
                                        sb.append(charAt);
                                    }
                                }
                                String m12332D1 = AbstractC7049p.m12332D1(50, AbstractC7049p.m12333E1(sb.toString()).toString());
                                if (m12332D1.length() != 0) {
                                    JSONObject optJSONObject7 = new JSONObject(C5364k.m8848g("https://api.mangak.io/titles/search?q=" + C5364k.m8847f(m12332D1) + "&page=1&limit=24")).optJSONObject("data");
                                    if (optJSONObject7 != null && (optJSONArray = optJSONObject7.optJSONArray("items")) != null) {
                                        C6434f m6345m06 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                        ArrayList arrayList8 = new ArrayList();
                                        C6433e it12 = m6345m06.iterator();
                                        while (it12.f25940o) {
                                            JSONObject optJSONObject8 = optJSONArray.optJSONObject(it12.mo2221a());
                                            if (optJSONObject8 != null) {
                                                arrayList8.add(optJSONObject8);
                                            }
                                        }
                                        int size6 = arrayList8.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size6) {
                                                obj11 = arrayList8.get(i21);
                                                i21 += i13;
                                                JSONObject jSONObject10 = (JSONObject) obj11;
                                                JSONArray optJSONArray8 = jSONObject10.optJSONArray("alt_names");
                                                if (optJSONArray8 != null) {
                                                    C6434f m6345m07 = AbstractC3487a.m6345m0(i12, optJSONArray8.length());
                                                    ArrayList arrayList9 = new ArrayList();
                                                    C6433e it13 = m6345m07.iterator();
                                                    while (it13.f25940o) {
                                                        JSONObject optJSONObject9 = optJSONArray8.optJSONObject(it13.mo2221a());
                                                        if (optJSONObject9 != null) {
                                                            arrayList9.add(optJSONObject9);
                                                        }
                                                    }
                                                    str7 = AbstractC1147p.m2306R0(arrayList9, "•", null, null, 0, null, new C3906j3(20), 30);
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                if (!jSONObject10.optBoolean("is_adult")) {
                                                    C5364k c5364k16 = C5364k.f21771a;
                                                    String optString8 = jSONObject10.optString("name");
                                                    AbstractC5444k.m9027g(optString8, "optString(...)");
                                                    if (C5364k.m8859r(c5379n28, optString8, str7)) {
                                                    }
                                                }
                                                i12 = 0;
                                                i13 = 1;
                                            } else {
                                                obj11 = null;
                                            }
                                        }
                                        JSONObject jSONObject11 = (JSONObject) obj11;
                                        if (jSONObject11 != null) {
                                            String optString9 = jSONObject11.optString("url");
                                            AbstractC5444k.m9025e(optString9);
                                            if (!AbstractC7049p.m12371t1(optString9, '/')) {
                                                optString9 = null;
                                            }
                                            if (optString9 != null) {
                                                return new C5359i2("MangaK", AbstractC5147m.m8444o("https://mangak.io", optString9, "#", jSONObject11.getString("id")), "mangak");
                                            }
                                        }
                                    }
                                }
                                return null;
                        }
                    }
                }));
            }
            if (C5371l2.m8862b("vortex")) {
                final int i11 = 2;
                m7859A.add(m8838s(interfaceC7631D, r52, "vortex", new InterfaceC5040a() { // from class: W4.f
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Object obj2;
                        Object obj3;
                        String str;
                        Iterator it;
                        String str2;
                        Object obj4;
                        String str3;
                        Object obj5;
                        Object obj6;
                        String str4;
                        Object obj7;
                        List list;
                        Object obj8;
                        Object obj9;
                        Object obj10;
                        int i112;
                        String str5;
                        String str6;
                        JSONArray optJSONArray;
                        Object obj11;
                        String str7;
                        String str8 = "altTitles";
                        int i12 = 0;
                        int i13 = 1;
                        switch (i11) {
                            case 0:
                                C5364k c5364k = C5364k.f21771a;
                                C5379n2 c5379n22 = c5379n2;
                                JSONArray optJSONArray2 = new JSONObject(C5364k.m8848g("https://api.qimanga.com/api/v1/series/search?page=1&perPage=20&q=".concat(C5364k.m8847f(c5379n22.f21845b)))).optJSONArray("data");
                                if (optJSONArray2 != null) {
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                                    ArrayList arrayList = new ArrayList();
                                    C6433e it2 = m6345m0.iterator();
                                    while (it2.f25940o) {
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(it2.mo2221a());
                                        if (optJSONObject != null) {
                                            arrayList.add(optJSONObject);
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 < size) {
                                            obj2 = arrayList.get(i14);
                                            i14++;
                                            JSONObject jSONObject = (JSONObject) obj2;
                                            C5364k c5364k2 = C5364k.f21771a;
                                            String optString = jSONObject.optString("title");
                                            AbstractC5444k.m9027g(optString, "optString(...)");
                                            String optString2 = jSONObject.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString2, "optString(...)");
                                            if (!C5364k.m8859r(c5379n22, optString, optString2) || AbstractC5444k.m9023c(jSONObject.optString("type"), "NOVEL")) {
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    JSONObject jSONObject2 = (JSONObject) obj2;
                                    if (jSONObject2 != null) {
                                        return new C5359i2("Qi Scans", AbstractC5147m.m8427F("https://qimanga.com/series/", jSONObject2.getString("slug")), "qi");
                                    }
                                }
                                return null;
                            case 1:
                                C5364k c5364k3 = C5364k.f21771a;
                                C5379n2 c5379n23 = c5379n2;
                                Iterator it3 = c5379n23.f21853j.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj3 = it3.next();
                                        C0911j c0911j = (C0911j) obj3;
                                        String str9 = (String) c0911j.f3268m;
                                        String str10 = (String) c0911j.f3269n;
                                        if (!AbstractC7056w.m12384B0(str9, "MangaDex", true) || !AbstractC7056w.m12391I0(str10, "https://mangadex.org/title/", false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                C0911j c0911j2 = (C0911j) obj3;
                                if (c0911j2 == null || (str3 = (String) c0911j2.f3269n) == null) {
                                    str = null;
                                } else {
                                    String m12374w1 = AbstractC7049p.m12374w1(str3, "/title/", str3);
                                    str = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                                }
                                if (str != null && !AbstractC7049p.m12354c1(str)) {
                                    return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(str), "mangadex");
                                }
                                List m2345h0 = AbstractC1148q.m2345h0(c5379n23.f21845b, c5379n23.f21846c);
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj12 : m2345h0) {
                                    if (!AbstractC7049p.m12354c1((String) obj12)) {
                                        arrayList2.add(obj12);
                                    }
                                }
                                Iterator it4 = AbstractC1147p.m2295G0(arrayList2).iterator();
                                while (it4.hasNext()) {
                                    JSONArray optJSONArray3 = new JSONObject(C5364k.m8849h("https://api.mangadex.org/manga?limit=20&title=".concat(C5364k.m8847f((String) it4.next())))).optJSONArray("data");
                                    if (optJSONArray3 != null) {
                                        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                                        ArrayList arrayList3 = new ArrayList();
                                        C6433e it5 = m6345m02.iterator();
                                        while (it5.f25940o) {
                                            JSONObject optJSONObject2 = optJSONArray3.optJSONObject(it5.mo2221a());
                                            if (optJSONObject2 != null) {
                                                arrayList3.add(optJSONObject2);
                                            }
                                        }
                                        int size2 = arrayList3.size();
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 < size2) {
                                                obj4 = arrayList3.get(i15);
                                                i15++;
                                                it = it4;
                                                JSONObject optJSONObject3 = ((JSONObject) obj4).optJSONObject("attributes");
                                                if (optJSONObject3 != null) {
                                                    C5364k c5364k4 = C5364k.f21771a;
                                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(C5364k.m8855n(optJSONObject3.optJSONObject("title")), C5364k.m8853l(optJSONObject3.optJSONArray(str8)));
                                                    if (!m2317c1.isEmpty()) {
                                                        int size3 = m2317c1.size();
                                                        str2 = str8;
                                                        int i16 = 0;
                                                        while (i16 < size3) {
                                                            Object obj13 = m2317c1.get(i16);
                                                            i16++;
                                                            ArrayList arrayList4 = m2317c1;
                                                            if (!C5364k.m8859r(c5379n23, (String) obj13, "")) {
                                                                m2317c1 = arrayList4;
                                                            }
                                                        }
                                                        it4 = it;
                                                        str8 = str2;
                                                    }
                                                }
                                                str2 = str8;
                                                it4 = it;
                                                str8 = str2;
                                            } else {
                                                it = it4;
                                                str2 = str8;
                                                obj4 = null;
                                            }
                                        }
                                        JSONObject jSONObject3 = (JSONObject) obj4;
                                        if (jSONObject3 != null) {
                                            String optString3 = jSONObject3.optString("id");
                                            AbstractC5444k.m9025e(optString3);
                                            if (!AbstractC7049p.m12354c1(optString3)) {
                                                return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(optString3), "mangadex");
                                            }
                                        }
                                        it4 = it;
                                        str8 = str2;
                                    }
                                }
                                return null;
                            case 2:
                                C5364k c5364k5 = C5364k.f21771a;
                                C5379n2 c5379n24 = c5379n2;
                                Iterator it6 = c5379n24.f21853j.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        obj5 = it6.next();
                                        C0911j c0911j3 = (C0911j) obj5;
                                        String str11 = (String) c0911j3.f3268m;
                                        String str12 = (String) c0911j3.f3269n;
                                        if (!AbstractC7056w.m12384B0(str11, "Vortex Scans", true) || !AbstractC7056w.m12391I0(str12, "https://vortexscans.org/series/", false)) {
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                }
                                C0911j c0911j4 = (C0911j) obj5;
                                if (c0911j4 != null && (str4 = (String) c0911j4.f3269n) != null) {
                                    return new C5359i2("Vortex Scans", str4, "vortex");
                                }
                                JSONArray optJSONArray4 = new JSONObject(C5364k.m8848g("https://api.vortexscans.org/api/query?perPage=18&searchTerm=" + C5364k.m8847f(c5379n24.f21845b) + "&page=1")).optJSONArray("posts");
                                if (optJSONArray4 != null) {
                                    C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray4.length());
                                    ArrayList arrayList5 = new ArrayList();
                                    C6433e it7 = m6345m03.iterator();
                                    while (it7.f25940o) {
                                        JSONObject optJSONObject4 = optJSONArray4.optJSONObject(it7.mo2221a());
                                        if (optJSONObject4 != null) {
                                            arrayList5.add(optJSONObject4);
                                        }
                                    }
                                    int size4 = arrayList5.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < size4) {
                                            Object obj14 = arrayList5.get(i17);
                                            i17++;
                                            JSONObject jSONObject4 = (JSONObject) obj14;
                                            C5364k c5364k6 = C5364k.f21771a;
                                            int i18 = size4;
                                            String optString4 = jSONObject4.optString("postTitle");
                                            AbstractC5444k.m9027g(optString4, "optString(...)");
                                            String optString5 = jSONObject4.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString5, "optString(...)");
                                            if (!C5364k.m8859r(c5379n24, optString4, optString5) || AbstractC5444k.m9023c(jSONObject4.optString("seriesType"), "NOVEL") || jSONObject4.optBoolean("isNovel")) {
                                                size4 = i18;
                                            } else {
                                                obj6 = obj14;
                                            }
                                        } else {
                                            obj6 = null;
                                        }
                                    }
                                    JSONObject jSONObject5 = (JSONObject) obj6;
                                    if (jSONObject5 != null) {
                                        return new C5359i2("Vortex Scans", "https://vortexscans.org/series/" + jSONObject5.getString("slug") + "#" + jSONObject5.getInt("id"), "vortex");
                                    }
                                }
                                return null;
                            case 3:
                                C5364k c5364k7 = C5364k.f21771a;
                                C5379n2 c5379n25 = c5379n2;
                                C6901l c6901l = new C6901l(C7047n.m12321c(C5364k.f21777g, C5364k.m8848g("https://demonicscans.org/search.php?manga=".concat(C5364k.m8847f(c5379n25.f21845b)))));
                                while (true) {
                                    if (c6901l.hasNext()) {
                                        obj7 = c6901l.next();
                                        C5364k c5364k8 = C5364k.f21771a;
                                        if (C5364k.m8859r(c5379n25, C5364k.m8846e((String) ((C1127I) ((C7045l) obj7).m12317a()).get(2)), "")) {
                                        }
                                    } else {
                                        obj7 = null;
                                    }
                                }
                                C7045l c7045l = (C7045l) obj7;
                                if (c7045l == null) {
                                    return null;
                                }
                                String uri = new URI("https://demonicscans.org").resolve(AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(1), "&amp;", "&", false)).toString();
                                AbstractC5444k.m9027g(uri, "toString(...)");
                                return new C5359i2("Manga Demon", uri, "demon");
                            case 4:
                                C5379n2 c5379n26 = c5379n2;
                                C5364k c5364k9 = C5364k.f21771a;
                                long currentTimeMillis = System.currentTimeMillis();
                                C0911j c0911j5 = C5364k.f21773c;
                                if (c0911j5 == null || currentTimeMillis - ((Number) c0911j5.f3268m).longValue() >= 600000) {
                                    JSONArray jSONArray = C5364k.m8850i("browse.json").getJSONObject("pageProps").getJSONArray("series");
                                    C6434f m6345m04 = AbstractC3487a.m6345m0(0, jSONArray.length());
                                    ArrayList arrayList6 = new ArrayList();
                                    C6433e it8 = m6345m04.iterator();
                                    while (it8.f25940o) {
                                        JSONObject optJSONObject5 = jSONArray.optJSONObject(it8.mo2221a());
                                        if (optJSONObject5 != null) {
                                            arrayList6.add(optJSONObject5);
                                        }
                                    }
                                    C5364k.f21773c = new C0911j(Long.valueOf(currentTimeMillis), arrayList6);
                                    list = arrayList6;
                                } else {
                                    list = (List) c0911j5.f3269n;
                                }
                                Iterator it9 = list.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        obj8 = it9.next();
                                        JSONObject jSONObject6 = (JSONObject) obj8;
                                        C5364k c5364k10 = C5364k.f21771a;
                                        String optString6 = jSONObject6.optString("title");
                                        AbstractC5444k.m9027g(optString6, "optString(...)");
                                        JSONArray optJSONArray5 = jSONObject6.optJSONArray("altTitles");
                                        String m2306R0 = optJSONArray5 != null ? AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray5.length()), "•", null, null, 0, null, new C5324a(optJSONArray5, 2), 30) : null;
                                        if (m2306R0 == null) {
                                            m2306R0 = "";
                                        }
                                        if (C5364k.m8859r(c5379n26, optString6, m2306R0)) {
                                        }
                                    } else {
                                        obj8 = null;
                                    }
                                }
                                JSONObject jSONObject7 = (JSONObject) obj8;
                                if (jSONObject7 == null) {
                                    return null;
                                }
                                return new C5359i2("Flame Comics", AbstractC10303E.m16467u(jSONObject7.getInt("series_id"), "https://flamecomics.xyz/series/"), "flame");
                            case 5:
                                C5364k c5364k11 = C5364k.f21771a;
                                C5379n2 c5379n27 = c5379n2;
                                Iterator it10 = c5379n27.f21853j.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        obj9 = it10.next();
                                        C0911j c0911j6 = (C0911j) obj9;
                                        String str13 = (String) c0911j6.f3268m;
                                        String str14 = (String) c0911j6.f3269n;
                                        if (!AbstractC7056w.m12384B0(str13, "Asura Scans", true) || !AbstractC7056w.m12391I0(str14, "https://api.asurascans.com/api/series/", false)) {
                                        }
                                    } else {
                                        obj9 = null;
                                    }
                                }
                                C0911j c0911j7 = (C0911j) obj9;
                                if (c0911j7 != null && (str6 = (String) c0911j7.f3269n) != null) {
                                    return new C5359i2("Asura Scans", str6, "asura");
                                }
                                JSONArray optJSONArray6 = new JSONObject(C5364k.m8848g("https://api.asurascans.com/api/series?offset=0&limit=20&search=".concat(C5364k.m8847f(c5379n27.f21845b)))).optJSONArray("data");
                                if (optJSONArray6 != null) {
                                    C6434f m6345m05 = AbstractC3487a.m6345m0(0, optJSONArray6.length());
                                    ArrayList arrayList7 = new ArrayList();
                                    C6433e it11 = m6345m05.iterator();
                                    while (it11.f25940o) {
                                        JSONObject optJSONObject6 = optJSONArray6.optJSONObject(it11.mo2221a());
                                        if (optJSONObject6 != null) {
                                            arrayList7.add(optJSONObject6);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < size5) {
                                            obj10 = arrayList7.get(i19);
                                            i19++;
                                            JSONObject jSONObject8 = (JSONObject) obj10;
                                            JSONArray optJSONArray7 = jSONObject8.optJSONArray("alt_titles");
                                            if (optJSONArray7 != null) {
                                                i112 = size5;
                                                str5 = AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray7.length()), "•", null, null, 0, null, new C5324a(optJSONArray7, 1), 30);
                                            } else {
                                                i112 = size5;
                                                str5 = null;
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            C5364k c5364k12 = C5364k.f21771a;
                                            String optString7 = jSONObject8.optString("title");
                                            AbstractC5444k.m9027g(optString7, "optString(...)");
                                            if (!C5364k.m8859r(c5379n27, optString7, str5)) {
                                                size5 = i112;
                                            }
                                        } else {
                                            obj10 = null;
                                        }
                                    }
                                    JSONObject jSONObject9 = (JSONObject) obj10;
                                    if (jSONObject9 != null) {
                                        return new C5359i2("Asura Scans", AbstractC5147m.m8427F("https://api.asurascans.com/api/series/", jSONObject9.getString("slug")), "asura");
                                    }
                                }
                                return null;
                            case 6:
                                C5364k c5364k13 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "Mangabat", "https://www.mangabats.com", "mangabat");
                            case 7:
                                C5364k c5364k14 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "MangaKakalot", "https://www.kakamanga.com", "mangakakalot");
                            default:
                                C5364k c5364k15 = C5364k.f21771a;
                                C5379n2 c5379n28 = c5379n2;
                                String str15 = c5379n28.f21845b;
                                StringBuilder sb = new StringBuilder();
                                int length = str15.length();
                                for (int i20 = 0; i20 < length; i20++) {
                                    char charAt = str15.charAt(i20);
                                    if (Character.isLetterOrDigit(charAt) || charAt == ' ') {
                                        sb.append(charAt);
                                    }
                                }
                                String m12332D1 = AbstractC7049p.m12332D1(50, AbstractC7049p.m12333E1(sb.toString()).toString());
                                if (m12332D1.length() != 0) {
                                    JSONObject optJSONObject7 = new JSONObject(C5364k.m8848g("https://api.mangak.io/titles/search?q=" + C5364k.m8847f(m12332D1) + "&page=1&limit=24")).optJSONObject("data");
                                    if (optJSONObject7 != null && (optJSONArray = optJSONObject7.optJSONArray("items")) != null) {
                                        C6434f m6345m06 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                        ArrayList arrayList8 = new ArrayList();
                                        C6433e it12 = m6345m06.iterator();
                                        while (it12.f25940o) {
                                            JSONObject optJSONObject8 = optJSONArray.optJSONObject(it12.mo2221a());
                                            if (optJSONObject8 != null) {
                                                arrayList8.add(optJSONObject8);
                                            }
                                        }
                                        int size6 = arrayList8.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size6) {
                                                obj11 = arrayList8.get(i21);
                                                i21 += i13;
                                                JSONObject jSONObject10 = (JSONObject) obj11;
                                                JSONArray optJSONArray8 = jSONObject10.optJSONArray("alt_names");
                                                if (optJSONArray8 != null) {
                                                    C6434f m6345m07 = AbstractC3487a.m6345m0(i12, optJSONArray8.length());
                                                    ArrayList arrayList9 = new ArrayList();
                                                    C6433e it13 = m6345m07.iterator();
                                                    while (it13.f25940o) {
                                                        JSONObject optJSONObject9 = optJSONArray8.optJSONObject(it13.mo2221a());
                                                        if (optJSONObject9 != null) {
                                                            arrayList9.add(optJSONObject9);
                                                        }
                                                    }
                                                    str7 = AbstractC1147p.m2306R0(arrayList9, "•", null, null, 0, null, new C3906j3(20), 30);
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                if (!jSONObject10.optBoolean("is_adult")) {
                                                    C5364k c5364k16 = C5364k.f21771a;
                                                    String optString8 = jSONObject10.optString("name");
                                                    AbstractC5444k.m9027g(optString8, "optString(...)");
                                                    if (C5364k.m8859r(c5379n28, optString8, str7)) {
                                                    }
                                                }
                                                i12 = 0;
                                                i13 = 1;
                                            } else {
                                                obj11 = null;
                                            }
                                        }
                                        JSONObject jSONObject11 = (JSONObject) obj11;
                                        if (jSONObject11 != null) {
                                            String optString9 = jSONObject11.optString("url");
                                            AbstractC5444k.m9025e(optString9);
                                            if (!AbstractC7049p.m12371t1(optString9, '/')) {
                                                optString9 = null;
                                            }
                                            if (optString9 != null) {
                                                return new C5359i2("MangaK", AbstractC5147m.m8444o("https://mangak.io", optString9, "#", jSONObject11.getString("id")), "mangak");
                                            }
                                        }
                                    }
                                }
                                return null;
                        }
                    }
                }));
            }
            if (C5371l2.m8862b("demon")) {
                final int i12 = 3;
                m7859A.add(m8838s(interfaceC7631D, r52, "demon", new InterfaceC5040a() { // from class: W4.f
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Object obj2;
                        Object obj3;
                        String str;
                        Iterator it;
                        String str2;
                        Object obj4;
                        String str3;
                        Object obj5;
                        Object obj6;
                        String str4;
                        Object obj7;
                        List list;
                        Object obj8;
                        Object obj9;
                        Object obj10;
                        int i112;
                        String str5;
                        String str6;
                        JSONArray optJSONArray;
                        Object obj11;
                        String str7;
                        String str8 = "altTitles";
                        int i122 = 0;
                        int i13 = 1;
                        switch (i12) {
                            case 0:
                                C5364k c5364k = C5364k.f21771a;
                                C5379n2 c5379n22 = c5379n2;
                                JSONArray optJSONArray2 = new JSONObject(C5364k.m8848g("https://api.qimanga.com/api/v1/series/search?page=1&perPage=20&q=".concat(C5364k.m8847f(c5379n22.f21845b)))).optJSONArray("data");
                                if (optJSONArray2 != null) {
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                                    ArrayList arrayList = new ArrayList();
                                    C6433e it2 = m6345m0.iterator();
                                    while (it2.f25940o) {
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(it2.mo2221a());
                                        if (optJSONObject != null) {
                                            arrayList.add(optJSONObject);
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 < size) {
                                            obj2 = arrayList.get(i14);
                                            i14++;
                                            JSONObject jSONObject = (JSONObject) obj2;
                                            C5364k c5364k2 = C5364k.f21771a;
                                            String optString = jSONObject.optString("title");
                                            AbstractC5444k.m9027g(optString, "optString(...)");
                                            String optString2 = jSONObject.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString2, "optString(...)");
                                            if (!C5364k.m8859r(c5379n22, optString, optString2) || AbstractC5444k.m9023c(jSONObject.optString("type"), "NOVEL")) {
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    JSONObject jSONObject2 = (JSONObject) obj2;
                                    if (jSONObject2 != null) {
                                        return new C5359i2("Qi Scans", AbstractC5147m.m8427F("https://qimanga.com/series/", jSONObject2.getString("slug")), "qi");
                                    }
                                }
                                return null;
                            case 1:
                                C5364k c5364k3 = C5364k.f21771a;
                                C5379n2 c5379n23 = c5379n2;
                                Iterator it3 = c5379n23.f21853j.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj3 = it3.next();
                                        C0911j c0911j = (C0911j) obj3;
                                        String str9 = (String) c0911j.f3268m;
                                        String str10 = (String) c0911j.f3269n;
                                        if (!AbstractC7056w.m12384B0(str9, "MangaDex", true) || !AbstractC7056w.m12391I0(str10, "https://mangadex.org/title/", false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                C0911j c0911j2 = (C0911j) obj3;
                                if (c0911j2 == null || (str3 = (String) c0911j2.f3269n) == null) {
                                    str = null;
                                } else {
                                    String m12374w1 = AbstractC7049p.m12374w1(str3, "/title/", str3);
                                    str = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                                }
                                if (str != null && !AbstractC7049p.m12354c1(str)) {
                                    return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(str), "mangadex");
                                }
                                List m2345h0 = AbstractC1148q.m2345h0(c5379n23.f21845b, c5379n23.f21846c);
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj12 : m2345h0) {
                                    if (!AbstractC7049p.m12354c1((String) obj12)) {
                                        arrayList2.add(obj12);
                                    }
                                }
                                Iterator it4 = AbstractC1147p.m2295G0(arrayList2).iterator();
                                while (it4.hasNext()) {
                                    JSONArray optJSONArray3 = new JSONObject(C5364k.m8849h("https://api.mangadex.org/manga?limit=20&title=".concat(C5364k.m8847f((String) it4.next())))).optJSONArray("data");
                                    if (optJSONArray3 != null) {
                                        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                                        ArrayList arrayList3 = new ArrayList();
                                        C6433e it5 = m6345m02.iterator();
                                        while (it5.f25940o) {
                                            JSONObject optJSONObject2 = optJSONArray3.optJSONObject(it5.mo2221a());
                                            if (optJSONObject2 != null) {
                                                arrayList3.add(optJSONObject2);
                                            }
                                        }
                                        int size2 = arrayList3.size();
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 < size2) {
                                                obj4 = arrayList3.get(i15);
                                                i15++;
                                                it = it4;
                                                JSONObject optJSONObject3 = ((JSONObject) obj4).optJSONObject("attributes");
                                                if (optJSONObject3 != null) {
                                                    C5364k c5364k4 = C5364k.f21771a;
                                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(C5364k.m8855n(optJSONObject3.optJSONObject("title")), C5364k.m8853l(optJSONObject3.optJSONArray(str8)));
                                                    if (!m2317c1.isEmpty()) {
                                                        int size3 = m2317c1.size();
                                                        str2 = str8;
                                                        int i16 = 0;
                                                        while (i16 < size3) {
                                                            Object obj13 = m2317c1.get(i16);
                                                            i16++;
                                                            ArrayList arrayList4 = m2317c1;
                                                            if (!C5364k.m8859r(c5379n23, (String) obj13, "")) {
                                                                m2317c1 = arrayList4;
                                                            }
                                                        }
                                                        it4 = it;
                                                        str8 = str2;
                                                    }
                                                }
                                                str2 = str8;
                                                it4 = it;
                                                str8 = str2;
                                            } else {
                                                it = it4;
                                                str2 = str8;
                                                obj4 = null;
                                            }
                                        }
                                        JSONObject jSONObject3 = (JSONObject) obj4;
                                        if (jSONObject3 != null) {
                                            String optString3 = jSONObject3.optString("id");
                                            AbstractC5444k.m9025e(optString3);
                                            if (!AbstractC7049p.m12354c1(optString3)) {
                                                return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(optString3), "mangadex");
                                            }
                                        }
                                        it4 = it;
                                        str8 = str2;
                                    }
                                }
                                return null;
                            case 2:
                                C5364k c5364k5 = C5364k.f21771a;
                                C5379n2 c5379n24 = c5379n2;
                                Iterator it6 = c5379n24.f21853j.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        obj5 = it6.next();
                                        C0911j c0911j3 = (C0911j) obj5;
                                        String str11 = (String) c0911j3.f3268m;
                                        String str12 = (String) c0911j3.f3269n;
                                        if (!AbstractC7056w.m12384B0(str11, "Vortex Scans", true) || !AbstractC7056w.m12391I0(str12, "https://vortexscans.org/series/", false)) {
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                }
                                C0911j c0911j4 = (C0911j) obj5;
                                if (c0911j4 != null && (str4 = (String) c0911j4.f3269n) != null) {
                                    return new C5359i2("Vortex Scans", str4, "vortex");
                                }
                                JSONArray optJSONArray4 = new JSONObject(C5364k.m8848g("https://api.vortexscans.org/api/query?perPage=18&searchTerm=" + C5364k.m8847f(c5379n24.f21845b) + "&page=1")).optJSONArray("posts");
                                if (optJSONArray4 != null) {
                                    C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray4.length());
                                    ArrayList arrayList5 = new ArrayList();
                                    C6433e it7 = m6345m03.iterator();
                                    while (it7.f25940o) {
                                        JSONObject optJSONObject4 = optJSONArray4.optJSONObject(it7.mo2221a());
                                        if (optJSONObject4 != null) {
                                            arrayList5.add(optJSONObject4);
                                        }
                                    }
                                    int size4 = arrayList5.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < size4) {
                                            Object obj14 = arrayList5.get(i17);
                                            i17++;
                                            JSONObject jSONObject4 = (JSONObject) obj14;
                                            C5364k c5364k6 = C5364k.f21771a;
                                            int i18 = size4;
                                            String optString4 = jSONObject4.optString("postTitle");
                                            AbstractC5444k.m9027g(optString4, "optString(...)");
                                            String optString5 = jSONObject4.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString5, "optString(...)");
                                            if (!C5364k.m8859r(c5379n24, optString4, optString5) || AbstractC5444k.m9023c(jSONObject4.optString("seriesType"), "NOVEL") || jSONObject4.optBoolean("isNovel")) {
                                                size4 = i18;
                                            } else {
                                                obj6 = obj14;
                                            }
                                        } else {
                                            obj6 = null;
                                        }
                                    }
                                    JSONObject jSONObject5 = (JSONObject) obj6;
                                    if (jSONObject5 != null) {
                                        return new C5359i2("Vortex Scans", "https://vortexscans.org/series/" + jSONObject5.getString("slug") + "#" + jSONObject5.getInt("id"), "vortex");
                                    }
                                }
                                return null;
                            case 3:
                                C5364k c5364k7 = C5364k.f21771a;
                                C5379n2 c5379n25 = c5379n2;
                                C6901l c6901l = new C6901l(C7047n.m12321c(C5364k.f21777g, C5364k.m8848g("https://demonicscans.org/search.php?manga=".concat(C5364k.m8847f(c5379n25.f21845b)))));
                                while (true) {
                                    if (c6901l.hasNext()) {
                                        obj7 = c6901l.next();
                                        C5364k c5364k8 = C5364k.f21771a;
                                        if (C5364k.m8859r(c5379n25, C5364k.m8846e((String) ((C1127I) ((C7045l) obj7).m12317a()).get(2)), "")) {
                                        }
                                    } else {
                                        obj7 = null;
                                    }
                                }
                                C7045l c7045l = (C7045l) obj7;
                                if (c7045l == null) {
                                    return null;
                                }
                                String uri = new URI("https://demonicscans.org").resolve(AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(1), "&amp;", "&", false)).toString();
                                AbstractC5444k.m9027g(uri, "toString(...)");
                                return new C5359i2("Manga Demon", uri, "demon");
                            case 4:
                                C5379n2 c5379n26 = c5379n2;
                                C5364k c5364k9 = C5364k.f21771a;
                                long currentTimeMillis = System.currentTimeMillis();
                                C0911j c0911j5 = C5364k.f21773c;
                                if (c0911j5 == null || currentTimeMillis - ((Number) c0911j5.f3268m).longValue() >= 600000) {
                                    JSONArray jSONArray = C5364k.m8850i("browse.json").getJSONObject("pageProps").getJSONArray("series");
                                    C6434f m6345m04 = AbstractC3487a.m6345m0(0, jSONArray.length());
                                    ArrayList arrayList6 = new ArrayList();
                                    C6433e it8 = m6345m04.iterator();
                                    while (it8.f25940o) {
                                        JSONObject optJSONObject5 = jSONArray.optJSONObject(it8.mo2221a());
                                        if (optJSONObject5 != null) {
                                            arrayList6.add(optJSONObject5);
                                        }
                                    }
                                    C5364k.f21773c = new C0911j(Long.valueOf(currentTimeMillis), arrayList6);
                                    list = arrayList6;
                                } else {
                                    list = (List) c0911j5.f3269n;
                                }
                                Iterator it9 = list.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        obj8 = it9.next();
                                        JSONObject jSONObject6 = (JSONObject) obj8;
                                        C5364k c5364k10 = C5364k.f21771a;
                                        String optString6 = jSONObject6.optString("title");
                                        AbstractC5444k.m9027g(optString6, "optString(...)");
                                        JSONArray optJSONArray5 = jSONObject6.optJSONArray("altTitles");
                                        String m2306R0 = optJSONArray5 != null ? AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray5.length()), "•", null, null, 0, null, new C5324a(optJSONArray5, 2), 30) : null;
                                        if (m2306R0 == null) {
                                            m2306R0 = "";
                                        }
                                        if (C5364k.m8859r(c5379n26, optString6, m2306R0)) {
                                        }
                                    } else {
                                        obj8 = null;
                                    }
                                }
                                JSONObject jSONObject7 = (JSONObject) obj8;
                                if (jSONObject7 == null) {
                                    return null;
                                }
                                return new C5359i2("Flame Comics", AbstractC10303E.m16467u(jSONObject7.getInt("series_id"), "https://flamecomics.xyz/series/"), "flame");
                            case 5:
                                C5364k c5364k11 = C5364k.f21771a;
                                C5379n2 c5379n27 = c5379n2;
                                Iterator it10 = c5379n27.f21853j.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        obj9 = it10.next();
                                        C0911j c0911j6 = (C0911j) obj9;
                                        String str13 = (String) c0911j6.f3268m;
                                        String str14 = (String) c0911j6.f3269n;
                                        if (!AbstractC7056w.m12384B0(str13, "Asura Scans", true) || !AbstractC7056w.m12391I0(str14, "https://api.asurascans.com/api/series/", false)) {
                                        }
                                    } else {
                                        obj9 = null;
                                    }
                                }
                                C0911j c0911j7 = (C0911j) obj9;
                                if (c0911j7 != null && (str6 = (String) c0911j7.f3269n) != null) {
                                    return new C5359i2("Asura Scans", str6, "asura");
                                }
                                JSONArray optJSONArray6 = new JSONObject(C5364k.m8848g("https://api.asurascans.com/api/series?offset=0&limit=20&search=".concat(C5364k.m8847f(c5379n27.f21845b)))).optJSONArray("data");
                                if (optJSONArray6 != null) {
                                    C6434f m6345m05 = AbstractC3487a.m6345m0(0, optJSONArray6.length());
                                    ArrayList arrayList7 = new ArrayList();
                                    C6433e it11 = m6345m05.iterator();
                                    while (it11.f25940o) {
                                        JSONObject optJSONObject6 = optJSONArray6.optJSONObject(it11.mo2221a());
                                        if (optJSONObject6 != null) {
                                            arrayList7.add(optJSONObject6);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < size5) {
                                            obj10 = arrayList7.get(i19);
                                            i19++;
                                            JSONObject jSONObject8 = (JSONObject) obj10;
                                            JSONArray optJSONArray7 = jSONObject8.optJSONArray("alt_titles");
                                            if (optJSONArray7 != null) {
                                                i112 = size5;
                                                str5 = AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray7.length()), "•", null, null, 0, null, new C5324a(optJSONArray7, 1), 30);
                                            } else {
                                                i112 = size5;
                                                str5 = null;
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            C5364k c5364k12 = C5364k.f21771a;
                                            String optString7 = jSONObject8.optString("title");
                                            AbstractC5444k.m9027g(optString7, "optString(...)");
                                            if (!C5364k.m8859r(c5379n27, optString7, str5)) {
                                                size5 = i112;
                                            }
                                        } else {
                                            obj10 = null;
                                        }
                                    }
                                    JSONObject jSONObject9 = (JSONObject) obj10;
                                    if (jSONObject9 != null) {
                                        return new C5359i2("Asura Scans", AbstractC5147m.m8427F("https://api.asurascans.com/api/series/", jSONObject9.getString("slug")), "asura");
                                    }
                                }
                                return null;
                            case 6:
                                C5364k c5364k13 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "Mangabat", "https://www.mangabats.com", "mangabat");
                            case 7:
                                C5364k c5364k14 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "MangaKakalot", "https://www.kakamanga.com", "mangakakalot");
                            default:
                                C5364k c5364k15 = C5364k.f21771a;
                                C5379n2 c5379n28 = c5379n2;
                                String str15 = c5379n28.f21845b;
                                StringBuilder sb = new StringBuilder();
                                int length = str15.length();
                                for (int i20 = 0; i20 < length; i20++) {
                                    char charAt = str15.charAt(i20);
                                    if (Character.isLetterOrDigit(charAt) || charAt == ' ') {
                                        sb.append(charAt);
                                    }
                                }
                                String m12332D1 = AbstractC7049p.m12332D1(50, AbstractC7049p.m12333E1(sb.toString()).toString());
                                if (m12332D1.length() != 0) {
                                    JSONObject optJSONObject7 = new JSONObject(C5364k.m8848g("https://api.mangak.io/titles/search?q=" + C5364k.m8847f(m12332D1) + "&page=1&limit=24")).optJSONObject("data");
                                    if (optJSONObject7 != null && (optJSONArray = optJSONObject7.optJSONArray("items")) != null) {
                                        C6434f m6345m06 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                        ArrayList arrayList8 = new ArrayList();
                                        C6433e it12 = m6345m06.iterator();
                                        while (it12.f25940o) {
                                            JSONObject optJSONObject8 = optJSONArray.optJSONObject(it12.mo2221a());
                                            if (optJSONObject8 != null) {
                                                arrayList8.add(optJSONObject8);
                                            }
                                        }
                                        int size6 = arrayList8.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size6) {
                                                obj11 = arrayList8.get(i21);
                                                i21 += i13;
                                                JSONObject jSONObject10 = (JSONObject) obj11;
                                                JSONArray optJSONArray8 = jSONObject10.optJSONArray("alt_names");
                                                if (optJSONArray8 != null) {
                                                    C6434f m6345m07 = AbstractC3487a.m6345m0(i122, optJSONArray8.length());
                                                    ArrayList arrayList9 = new ArrayList();
                                                    C6433e it13 = m6345m07.iterator();
                                                    while (it13.f25940o) {
                                                        JSONObject optJSONObject9 = optJSONArray8.optJSONObject(it13.mo2221a());
                                                        if (optJSONObject9 != null) {
                                                            arrayList9.add(optJSONObject9);
                                                        }
                                                    }
                                                    str7 = AbstractC1147p.m2306R0(arrayList9, "•", null, null, 0, null, new C3906j3(20), 30);
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                if (!jSONObject10.optBoolean("is_adult")) {
                                                    C5364k c5364k16 = C5364k.f21771a;
                                                    String optString8 = jSONObject10.optString("name");
                                                    AbstractC5444k.m9027g(optString8, "optString(...)");
                                                    if (C5364k.m8859r(c5379n28, optString8, str7)) {
                                                    }
                                                }
                                                i122 = 0;
                                                i13 = 1;
                                            } else {
                                                obj11 = null;
                                            }
                                        }
                                        JSONObject jSONObject11 = (JSONObject) obj11;
                                        if (jSONObject11 != null) {
                                            String optString9 = jSONObject11.optString("url");
                                            AbstractC5444k.m9025e(optString9);
                                            if (!AbstractC7049p.m12371t1(optString9, '/')) {
                                                optString9 = null;
                                            }
                                            if (optString9 != null) {
                                                return new C5359i2("MangaK", AbstractC5147m.m8444o("https://mangak.io", optString9, "#", jSONObject11.getString("id")), "mangak");
                                            }
                                        }
                                    }
                                }
                                return null;
                        }
                    }
                }));
            }
            if (C5371l2.m8862b("flame")) {
                final int i13 = 4;
                m7859A.add(m8838s(interfaceC7631D, r52, "flame", new InterfaceC5040a() { // from class: W4.f
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Object obj2;
                        Object obj3;
                        String str;
                        Iterator it;
                        String str2;
                        Object obj4;
                        String str3;
                        Object obj5;
                        Object obj6;
                        String str4;
                        Object obj7;
                        List list;
                        Object obj8;
                        Object obj9;
                        Object obj10;
                        int i112;
                        String str5;
                        String str6;
                        JSONArray optJSONArray;
                        Object obj11;
                        String str7;
                        String str8 = "altTitles";
                        int i122 = 0;
                        int i132 = 1;
                        switch (i13) {
                            case 0:
                                C5364k c5364k = C5364k.f21771a;
                                C5379n2 c5379n22 = c5379n2;
                                JSONArray optJSONArray2 = new JSONObject(C5364k.m8848g("https://api.qimanga.com/api/v1/series/search?page=1&perPage=20&q=".concat(C5364k.m8847f(c5379n22.f21845b)))).optJSONArray("data");
                                if (optJSONArray2 != null) {
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                                    ArrayList arrayList = new ArrayList();
                                    C6433e it2 = m6345m0.iterator();
                                    while (it2.f25940o) {
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(it2.mo2221a());
                                        if (optJSONObject != null) {
                                            arrayList.add(optJSONObject);
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 < size) {
                                            obj2 = arrayList.get(i14);
                                            i14++;
                                            JSONObject jSONObject = (JSONObject) obj2;
                                            C5364k c5364k2 = C5364k.f21771a;
                                            String optString = jSONObject.optString("title");
                                            AbstractC5444k.m9027g(optString, "optString(...)");
                                            String optString2 = jSONObject.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString2, "optString(...)");
                                            if (!C5364k.m8859r(c5379n22, optString, optString2) || AbstractC5444k.m9023c(jSONObject.optString("type"), "NOVEL")) {
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    JSONObject jSONObject2 = (JSONObject) obj2;
                                    if (jSONObject2 != null) {
                                        return new C5359i2("Qi Scans", AbstractC5147m.m8427F("https://qimanga.com/series/", jSONObject2.getString("slug")), "qi");
                                    }
                                }
                                return null;
                            case 1:
                                C5364k c5364k3 = C5364k.f21771a;
                                C5379n2 c5379n23 = c5379n2;
                                Iterator it3 = c5379n23.f21853j.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj3 = it3.next();
                                        C0911j c0911j = (C0911j) obj3;
                                        String str9 = (String) c0911j.f3268m;
                                        String str10 = (String) c0911j.f3269n;
                                        if (!AbstractC7056w.m12384B0(str9, "MangaDex", true) || !AbstractC7056w.m12391I0(str10, "https://mangadex.org/title/", false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                C0911j c0911j2 = (C0911j) obj3;
                                if (c0911j2 == null || (str3 = (String) c0911j2.f3269n) == null) {
                                    str = null;
                                } else {
                                    String m12374w1 = AbstractC7049p.m12374w1(str3, "/title/", str3);
                                    str = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                                }
                                if (str != null && !AbstractC7049p.m12354c1(str)) {
                                    return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(str), "mangadex");
                                }
                                List m2345h0 = AbstractC1148q.m2345h0(c5379n23.f21845b, c5379n23.f21846c);
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj12 : m2345h0) {
                                    if (!AbstractC7049p.m12354c1((String) obj12)) {
                                        arrayList2.add(obj12);
                                    }
                                }
                                Iterator it4 = AbstractC1147p.m2295G0(arrayList2).iterator();
                                while (it4.hasNext()) {
                                    JSONArray optJSONArray3 = new JSONObject(C5364k.m8849h("https://api.mangadex.org/manga?limit=20&title=".concat(C5364k.m8847f((String) it4.next())))).optJSONArray("data");
                                    if (optJSONArray3 != null) {
                                        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                                        ArrayList arrayList3 = new ArrayList();
                                        C6433e it5 = m6345m02.iterator();
                                        while (it5.f25940o) {
                                            JSONObject optJSONObject2 = optJSONArray3.optJSONObject(it5.mo2221a());
                                            if (optJSONObject2 != null) {
                                                arrayList3.add(optJSONObject2);
                                            }
                                        }
                                        int size2 = arrayList3.size();
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 < size2) {
                                                obj4 = arrayList3.get(i15);
                                                i15++;
                                                it = it4;
                                                JSONObject optJSONObject3 = ((JSONObject) obj4).optJSONObject("attributes");
                                                if (optJSONObject3 != null) {
                                                    C5364k c5364k4 = C5364k.f21771a;
                                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(C5364k.m8855n(optJSONObject3.optJSONObject("title")), C5364k.m8853l(optJSONObject3.optJSONArray(str8)));
                                                    if (!m2317c1.isEmpty()) {
                                                        int size3 = m2317c1.size();
                                                        str2 = str8;
                                                        int i16 = 0;
                                                        while (i16 < size3) {
                                                            Object obj13 = m2317c1.get(i16);
                                                            i16++;
                                                            ArrayList arrayList4 = m2317c1;
                                                            if (!C5364k.m8859r(c5379n23, (String) obj13, "")) {
                                                                m2317c1 = arrayList4;
                                                            }
                                                        }
                                                        it4 = it;
                                                        str8 = str2;
                                                    }
                                                }
                                                str2 = str8;
                                                it4 = it;
                                                str8 = str2;
                                            } else {
                                                it = it4;
                                                str2 = str8;
                                                obj4 = null;
                                            }
                                        }
                                        JSONObject jSONObject3 = (JSONObject) obj4;
                                        if (jSONObject3 != null) {
                                            String optString3 = jSONObject3.optString("id");
                                            AbstractC5444k.m9025e(optString3);
                                            if (!AbstractC7049p.m12354c1(optString3)) {
                                                return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(optString3), "mangadex");
                                            }
                                        }
                                        it4 = it;
                                        str8 = str2;
                                    }
                                }
                                return null;
                            case 2:
                                C5364k c5364k5 = C5364k.f21771a;
                                C5379n2 c5379n24 = c5379n2;
                                Iterator it6 = c5379n24.f21853j.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        obj5 = it6.next();
                                        C0911j c0911j3 = (C0911j) obj5;
                                        String str11 = (String) c0911j3.f3268m;
                                        String str12 = (String) c0911j3.f3269n;
                                        if (!AbstractC7056w.m12384B0(str11, "Vortex Scans", true) || !AbstractC7056w.m12391I0(str12, "https://vortexscans.org/series/", false)) {
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                }
                                C0911j c0911j4 = (C0911j) obj5;
                                if (c0911j4 != null && (str4 = (String) c0911j4.f3269n) != null) {
                                    return new C5359i2("Vortex Scans", str4, "vortex");
                                }
                                JSONArray optJSONArray4 = new JSONObject(C5364k.m8848g("https://api.vortexscans.org/api/query?perPage=18&searchTerm=" + C5364k.m8847f(c5379n24.f21845b) + "&page=1")).optJSONArray("posts");
                                if (optJSONArray4 != null) {
                                    C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray4.length());
                                    ArrayList arrayList5 = new ArrayList();
                                    C6433e it7 = m6345m03.iterator();
                                    while (it7.f25940o) {
                                        JSONObject optJSONObject4 = optJSONArray4.optJSONObject(it7.mo2221a());
                                        if (optJSONObject4 != null) {
                                            arrayList5.add(optJSONObject4);
                                        }
                                    }
                                    int size4 = arrayList5.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < size4) {
                                            Object obj14 = arrayList5.get(i17);
                                            i17++;
                                            JSONObject jSONObject4 = (JSONObject) obj14;
                                            C5364k c5364k6 = C5364k.f21771a;
                                            int i18 = size4;
                                            String optString4 = jSONObject4.optString("postTitle");
                                            AbstractC5444k.m9027g(optString4, "optString(...)");
                                            String optString5 = jSONObject4.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString5, "optString(...)");
                                            if (!C5364k.m8859r(c5379n24, optString4, optString5) || AbstractC5444k.m9023c(jSONObject4.optString("seriesType"), "NOVEL") || jSONObject4.optBoolean("isNovel")) {
                                                size4 = i18;
                                            } else {
                                                obj6 = obj14;
                                            }
                                        } else {
                                            obj6 = null;
                                        }
                                    }
                                    JSONObject jSONObject5 = (JSONObject) obj6;
                                    if (jSONObject5 != null) {
                                        return new C5359i2("Vortex Scans", "https://vortexscans.org/series/" + jSONObject5.getString("slug") + "#" + jSONObject5.getInt("id"), "vortex");
                                    }
                                }
                                return null;
                            case 3:
                                C5364k c5364k7 = C5364k.f21771a;
                                C5379n2 c5379n25 = c5379n2;
                                C6901l c6901l = new C6901l(C7047n.m12321c(C5364k.f21777g, C5364k.m8848g("https://demonicscans.org/search.php?manga=".concat(C5364k.m8847f(c5379n25.f21845b)))));
                                while (true) {
                                    if (c6901l.hasNext()) {
                                        obj7 = c6901l.next();
                                        C5364k c5364k8 = C5364k.f21771a;
                                        if (C5364k.m8859r(c5379n25, C5364k.m8846e((String) ((C1127I) ((C7045l) obj7).m12317a()).get(2)), "")) {
                                        }
                                    } else {
                                        obj7 = null;
                                    }
                                }
                                C7045l c7045l = (C7045l) obj7;
                                if (c7045l == null) {
                                    return null;
                                }
                                String uri = new URI("https://demonicscans.org").resolve(AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(1), "&amp;", "&", false)).toString();
                                AbstractC5444k.m9027g(uri, "toString(...)");
                                return new C5359i2("Manga Demon", uri, "demon");
                            case 4:
                                C5379n2 c5379n26 = c5379n2;
                                C5364k c5364k9 = C5364k.f21771a;
                                long currentTimeMillis = System.currentTimeMillis();
                                C0911j c0911j5 = C5364k.f21773c;
                                if (c0911j5 == null || currentTimeMillis - ((Number) c0911j5.f3268m).longValue() >= 600000) {
                                    JSONArray jSONArray = C5364k.m8850i("browse.json").getJSONObject("pageProps").getJSONArray("series");
                                    C6434f m6345m04 = AbstractC3487a.m6345m0(0, jSONArray.length());
                                    ArrayList arrayList6 = new ArrayList();
                                    C6433e it8 = m6345m04.iterator();
                                    while (it8.f25940o) {
                                        JSONObject optJSONObject5 = jSONArray.optJSONObject(it8.mo2221a());
                                        if (optJSONObject5 != null) {
                                            arrayList6.add(optJSONObject5);
                                        }
                                    }
                                    C5364k.f21773c = new C0911j(Long.valueOf(currentTimeMillis), arrayList6);
                                    list = arrayList6;
                                } else {
                                    list = (List) c0911j5.f3269n;
                                }
                                Iterator it9 = list.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        obj8 = it9.next();
                                        JSONObject jSONObject6 = (JSONObject) obj8;
                                        C5364k c5364k10 = C5364k.f21771a;
                                        String optString6 = jSONObject6.optString("title");
                                        AbstractC5444k.m9027g(optString6, "optString(...)");
                                        JSONArray optJSONArray5 = jSONObject6.optJSONArray("altTitles");
                                        String m2306R0 = optJSONArray5 != null ? AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray5.length()), "•", null, null, 0, null, new C5324a(optJSONArray5, 2), 30) : null;
                                        if (m2306R0 == null) {
                                            m2306R0 = "";
                                        }
                                        if (C5364k.m8859r(c5379n26, optString6, m2306R0)) {
                                        }
                                    } else {
                                        obj8 = null;
                                    }
                                }
                                JSONObject jSONObject7 = (JSONObject) obj8;
                                if (jSONObject7 == null) {
                                    return null;
                                }
                                return new C5359i2("Flame Comics", AbstractC10303E.m16467u(jSONObject7.getInt("series_id"), "https://flamecomics.xyz/series/"), "flame");
                            case 5:
                                C5364k c5364k11 = C5364k.f21771a;
                                C5379n2 c5379n27 = c5379n2;
                                Iterator it10 = c5379n27.f21853j.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        obj9 = it10.next();
                                        C0911j c0911j6 = (C0911j) obj9;
                                        String str13 = (String) c0911j6.f3268m;
                                        String str14 = (String) c0911j6.f3269n;
                                        if (!AbstractC7056w.m12384B0(str13, "Asura Scans", true) || !AbstractC7056w.m12391I0(str14, "https://api.asurascans.com/api/series/", false)) {
                                        }
                                    } else {
                                        obj9 = null;
                                    }
                                }
                                C0911j c0911j7 = (C0911j) obj9;
                                if (c0911j7 != null && (str6 = (String) c0911j7.f3269n) != null) {
                                    return new C5359i2("Asura Scans", str6, "asura");
                                }
                                JSONArray optJSONArray6 = new JSONObject(C5364k.m8848g("https://api.asurascans.com/api/series?offset=0&limit=20&search=".concat(C5364k.m8847f(c5379n27.f21845b)))).optJSONArray("data");
                                if (optJSONArray6 != null) {
                                    C6434f m6345m05 = AbstractC3487a.m6345m0(0, optJSONArray6.length());
                                    ArrayList arrayList7 = new ArrayList();
                                    C6433e it11 = m6345m05.iterator();
                                    while (it11.f25940o) {
                                        JSONObject optJSONObject6 = optJSONArray6.optJSONObject(it11.mo2221a());
                                        if (optJSONObject6 != null) {
                                            arrayList7.add(optJSONObject6);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < size5) {
                                            obj10 = arrayList7.get(i19);
                                            i19++;
                                            JSONObject jSONObject8 = (JSONObject) obj10;
                                            JSONArray optJSONArray7 = jSONObject8.optJSONArray("alt_titles");
                                            if (optJSONArray7 != null) {
                                                i112 = size5;
                                                str5 = AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray7.length()), "•", null, null, 0, null, new C5324a(optJSONArray7, 1), 30);
                                            } else {
                                                i112 = size5;
                                                str5 = null;
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            C5364k c5364k12 = C5364k.f21771a;
                                            String optString7 = jSONObject8.optString("title");
                                            AbstractC5444k.m9027g(optString7, "optString(...)");
                                            if (!C5364k.m8859r(c5379n27, optString7, str5)) {
                                                size5 = i112;
                                            }
                                        } else {
                                            obj10 = null;
                                        }
                                    }
                                    JSONObject jSONObject9 = (JSONObject) obj10;
                                    if (jSONObject9 != null) {
                                        return new C5359i2("Asura Scans", AbstractC5147m.m8427F("https://api.asurascans.com/api/series/", jSONObject9.getString("slug")), "asura");
                                    }
                                }
                                return null;
                            case 6:
                                C5364k c5364k13 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "Mangabat", "https://www.mangabats.com", "mangabat");
                            case 7:
                                C5364k c5364k14 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "MangaKakalot", "https://www.kakamanga.com", "mangakakalot");
                            default:
                                C5364k c5364k15 = C5364k.f21771a;
                                C5379n2 c5379n28 = c5379n2;
                                String str15 = c5379n28.f21845b;
                                StringBuilder sb = new StringBuilder();
                                int length = str15.length();
                                for (int i20 = 0; i20 < length; i20++) {
                                    char charAt = str15.charAt(i20);
                                    if (Character.isLetterOrDigit(charAt) || charAt == ' ') {
                                        sb.append(charAt);
                                    }
                                }
                                String m12332D1 = AbstractC7049p.m12332D1(50, AbstractC7049p.m12333E1(sb.toString()).toString());
                                if (m12332D1.length() != 0) {
                                    JSONObject optJSONObject7 = new JSONObject(C5364k.m8848g("https://api.mangak.io/titles/search?q=" + C5364k.m8847f(m12332D1) + "&page=1&limit=24")).optJSONObject("data");
                                    if (optJSONObject7 != null && (optJSONArray = optJSONObject7.optJSONArray("items")) != null) {
                                        C6434f m6345m06 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                        ArrayList arrayList8 = new ArrayList();
                                        C6433e it12 = m6345m06.iterator();
                                        while (it12.f25940o) {
                                            JSONObject optJSONObject8 = optJSONArray.optJSONObject(it12.mo2221a());
                                            if (optJSONObject8 != null) {
                                                arrayList8.add(optJSONObject8);
                                            }
                                        }
                                        int size6 = arrayList8.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size6) {
                                                obj11 = arrayList8.get(i21);
                                                i21 += i132;
                                                JSONObject jSONObject10 = (JSONObject) obj11;
                                                JSONArray optJSONArray8 = jSONObject10.optJSONArray("alt_names");
                                                if (optJSONArray8 != null) {
                                                    C6434f m6345m07 = AbstractC3487a.m6345m0(i122, optJSONArray8.length());
                                                    ArrayList arrayList9 = new ArrayList();
                                                    C6433e it13 = m6345m07.iterator();
                                                    while (it13.f25940o) {
                                                        JSONObject optJSONObject9 = optJSONArray8.optJSONObject(it13.mo2221a());
                                                        if (optJSONObject9 != null) {
                                                            arrayList9.add(optJSONObject9);
                                                        }
                                                    }
                                                    str7 = AbstractC1147p.m2306R0(arrayList9, "•", null, null, 0, null, new C3906j3(20), 30);
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                if (!jSONObject10.optBoolean("is_adult")) {
                                                    C5364k c5364k16 = C5364k.f21771a;
                                                    String optString8 = jSONObject10.optString("name");
                                                    AbstractC5444k.m9027g(optString8, "optString(...)");
                                                    if (C5364k.m8859r(c5379n28, optString8, str7)) {
                                                    }
                                                }
                                                i122 = 0;
                                                i132 = 1;
                                            } else {
                                                obj11 = null;
                                            }
                                        }
                                        JSONObject jSONObject11 = (JSONObject) obj11;
                                        if (jSONObject11 != null) {
                                            String optString9 = jSONObject11.optString("url");
                                            AbstractC5444k.m9025e(optString9);
                                            if (!AbstractC7049p.m12371t1(optString9, '/')) {
                                                optString9 = null;
                                            }
                                            if (optString9 != null) {
                                                return new C5359i2("MangaK", AbstractC5147m.m8444o("https://mangak.io", optString9, "#", jSONObject11.getString("id")), "mangak");
                                            }
                                        }
                                    }
                                }
                                return null;
                        }
                    }
                }));
            }
            if (C5371l2.m8862b("asura")) {
                final int i14 = 5;
                m7859A.add(m8838s(interfaceC7631D, r52, "asura", new InterfaceC5040a() { // from class: W4.f
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Object obj2;
                        Object obj3;
                        String str;
                        Iterator it;
                        String str2;
                        Object obj4;
                        String str3;
                        Object obj5;
                        Object obj6;
                        String str4;
                        Object obj7;
                        List list;
                        Object obj8;
                        Object obj9;
                        Object obj10;
                        int i112;
                        String str5;
                        String str6;
                        JSONArray optJSONArray;
                        Object obj11;
                        String str7;
                        String str8 = "altTitles";
                        int i122 = 0;
                        int i132 = 1;
                        switch (i14) {
                            case 0:
                                C5364k c5364k = C5364k.f21771a;
                                C5379n2 c5379n22 = c5379n2;
                                JSONArray optJSONArray2 = new JSONObject(C5364k.m8848g("https://api.qimanga.com/api/v1/series/search?page=1&perPage=20&q=".concat(C5364k.m8847f(c5379n22.f21845b)))).optJSONArray("data");
                                if (optJSONArray2 != null) {
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                                    ArrayList arrayList = new ArrayList();
                                    C6433e it2 = m6345m0.iterator();
                                    while (it2.f25940o) {
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(it2.mo2221a());
                                        if (optJSONObject != null) {
                                            arrayList.add(optJSONObject);
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i142 = 0;
                                    while (true) {
                                        if (i142 < size) {
                                            obj2 = arrayList.get(i142);
                                            i142++;
                                            JSONObject jSONObject = (JSONObject) obj2;
                                            C5364k c5364k2 = C5364k.f21771a;
                                            String optString = jSONObject.optString("title");
                                            AbstractC5444k.m9027g(optString, "optString(...)");
                                            String optString2 = jSONObject.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString2, "optString(...)");
                                            if (!C5364k.m8859r(c5379n22, optString, optString2) || AbstractC5444k.m9023c(jSONObject.optString("type"), "NOVEL")) {
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    JSONObject jSONObject2 = (JSONObject) obj2;
                                    if (jSONObject2 != null) {
                                        return new C5359i2("Qi Scans", AbstractC5147m.m8427F("https://qimanga.com/series/", jSONObject2.getString("slug")), "qi");
                                    }
                                }
                                return null;
                            case 1:
                                C5364k c5364k3 = C5364k.f21771a;
                                C5379n2 c5379n23 = c5379n2;
                                Iterator it3 = c5379n23.f21853j.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj3 = it3.next();
                                        C0911j c0911j = (C0911j) obj3;
                                        String str9 = (String) c0911j.f3268m;
                                        String str10 = (String) c0911j.f3269n;
                                        if (!AbstractC7056w.m12384B0(str9, "MangaDex", true) || !AbstractC7056w.m12391I0(str10, "https://mangadex.org/title/", false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                C0911j c0911j2 = (C0911j) obj3;
                                if (c0911j2 == null || (str3 = (String) c0911j2.f3269n) == null) {
                                    str = null;
                                } else {
                                    String m12374w1 = AbstractC7049p.m12374w1(str3, "/title/", str3);
                                    str = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                                }
                                if (str != null && !AbstractC7049p.m12354c1(str)) {
                                    return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(str), "mangadex");
                                }
                                List m2345h0 = AbstractC1148q.m2345h0(c5379n23.f21845b, c5379n23.f21846c);
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj12 : m2345h0) {
                                    if (!AbstractC7049p.m12354c1((String) obj12)) {
                                        arrayList2.add(obj12);
                                    }
                                }
                                Iterator it4 = AbstractC1147p.m2295G0(arrayList2).iterator();
                                while (it4.hasNext()) {
                                    JSONArray optJSONArray3 = new JSONObject(C5364k.m8849h("https://api.mangadex.org/manga?limit=20&title=".concat(C5364k.m8847f((String) it4.next())))).optJSONArray("data");
                                    if (optJSONArray3 != null) {
                                        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                                        ArrayList arrayList3 = new ArrayList();
                                        C6433e it5 = m6345m02.iterator();
                                        while (it5.f25940o) {
                                            JSONObject optJSONObject2 = optJSONArray3.optJSONObject(it5.mo2221a());
                                            if (optJSONObject2 != null) {
                                                arrayList3.add(optJSONObject2);
                                            }
                                        }
                                        int size2 = arrayList3.size();
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 < size2) {
                                                obj4 = arrayList3.get(i15);
                                                i15++;
                                                it = it4;
                                                JSONObject optJSONObject3 = ((JSONObject) obj4).optJSONObject("attributes");
                                                if (optJSONObject3 != null) {
                                                    C5364k c5364k4 = C5364k.f21771a;
                                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(C5364k.m8855n(optJSONObject3.optJSONObject("title")), C5364k.m8853l(optJSONObject3.optJSONArray(str8)));
                                                    if (!m2317c1.isEmpty()) {
                                                        int size3 = m2317c1.size();
                                                        str2 = str8;
                                                        int i16 = 0;
                                                        while (i16 < size3) {
                                                            Object obj13 = m2317c1.get(i16);
                                                            i16++;
                                                            ArrayList arrayList4 = m2317c1;
                                                            if (!C5364k.m8859r(c5379n23, (String) obj13, "")) {
                                                                m2317c1 = arrayList4;
                                                            }
                                                        }
                                                        it4 = it;
                                                        str8 = str2;
                                                    }
                                                }
                                                str2 = str8;
                                                it4 = it;
                                                str8 = str2;
                                            } else {
                                                it = it4;
                                                str2 = str8;
                                                obj4 = null;
                                            }
                                        }
                                        JSONObject jSONObject3 = (JSONObject) obj4;
                                        if (jSONObject3 != null) {
                                            String optString3 = jSONObject3.optString("id");
                                            AbstractC5444k.m9025e(optString3);
                                            if (!AbstractC7049p.m12354c1(optString3)) {
                                                return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(optString3), "mangadex");
                                            }
                                        }
                                        it4 = it;
                                        str8 = str2;
                                    }
                                }
                                return null;
                            case 2:
                                C5364k c5364k5 = C5364k.f21771a;
                                C5379n2 c5379n24 = c5379n2;
                                Iterator it6 = c5379n24.f21853j.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        obj5 = it6.next();
                                        C0911j c0911j3 = (C0911j) obj5;
                                        String str11 = (String) c0911j3.f3268m;
                                        String str12 = (String) c0911j3.f3269n;
                                        if (!AbstractC7056w.m12384B0(str11, "Vortex Scans", true) || !AbstractC7056w.m12391I0(str12, "https://vortexscans.org/series/", false)) {
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                }
                                C0911j c0911j4 = (C0911j) obj5;
                                if (c0911j4 != null && (str4 = (String) c0911j4.f3269n) != null) {
                                    return new C5359i2("Vortex Scans", str4, "vortex");
                                }
                                JSONArray optJSONArray4 = new JSONObject(C5364k.m8848g("https://api.vortexscans.org/api/query?perPage=18&searchTerm=" + C5364k.m8847f(c5379n24.f21845b) + "&page=1")).optJSONArray("posts");
                                if (optJSONArray4 != null) {
                                    C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray4.length());
                                    ArrayList arrayList5 = new ArrayList();
                                    C6433e it7 = m6345m03.iterator();
                                    while (it7.f25940o) {
                                        JSONObject optJSONObject4 = optJSONArray4.optJSONObject(it7.mo2221a());
                                        if (optJSONObject4 != null) {
                                            arrayList5.add(optJSONObject4);
                                        }
                                    }
                                    int size4 = arrayList5.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < size4) {
                                            Object obj14 = arrayList5.get(i17);
                                            i17++;
                                            JSONObject jSONObject4 = (JSONObject) obj14;
                                            C5364k c5364k6 = C5364k.f21771a;
                                            int i18 = size4;
                                            String optString4 = jSONObject4.optString("postTitle");
                                            AbstractC5444k.m9027g(optString4, "optString(...)");
                                            String optString5 = jSONObject4.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString5, "optString(...)");
                                            if (!C5364k.m8859r(c5379n24, optString4, optString5) || AbstractC5444k.m9023c(jSONObject4.optString("seriesType"), "NOVEL") || jSONObject4.optBoolean("isNovel")) {
                                                size4 = i18;
                                            } else {
                                                obj6 = obj14;
                                            }
                                        } else {
                                            obj6 = null;
                                        }
                                    }
                                    JSONObject jSONObject5 = (JSONObject) obj6;
                                    if (jSONObject5 != null) {
                                        return new C5359i2("Vortex Scans", "https://vortexscans.org/series/" + jSONObject5.getString("slug") + "#" + jSONObject5.getInt("id"), "vortex");
                                    }
                                }
                                return null;
                            case 3:
                                C5364k c5364k7 = C5364k.f21771a;
                                C5379n2 c5379n25 = c5379n2;
                                C6901l c6901l = new C6901l(C7047n.m12321c(C5364k.f21777g, C5364k.m8848g("https://demonicscans.org/search.php?manga=".concat(C5364k.m8847f(c5379n25.f21845b)))));
                                while (true) {
                                    if (c6901l.hasNext()) {
                                        obj7 = c6901l.next();
                                        C5364k c5364k8 = C5364k.f21771a;
                                        if (C5364k.m8859r(c5379n25, C5364k.m8846e((String) ((C1127I) ((C7045l) obj7).m12317a()).get(2)), "")) {
                                        }
                                    } else {
                                        obj7 = null;
                                    }
                                }
                                C7045l c7045l = (C7045l) obj7;
                                if (c7045l == null) {
                                    return null;
                                }
                                String uri = new URI("https://demonicscans.org").resolve(AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(1), "&amp;", "&", false)).toString();
                                AbstractC5444k.m9027g(uri, "toString(...)");
                                return new C5359i2("Manga Demon", uri, "demon");
                            case 4:
                                C5379n2 c5379n26 = c5379n2;
                                C5364k c5364k9 = C5364k.f21771a;
                                long currentTimeMillis = System.currentTimeMillis();
                                C0911j c0911j5 = C5364k.f21773c;
                                if (c0911j5 == null || currentTimeMillis - ((Number) c0911j5.f3268m).longValue() >= 600000) {
                                    JSONArray jSONArray = C5364k.m8850i("browse.json").getJSONObject("pageProps").getJSONArray("series");
                                    C6434f m6345m04 = AbstractC3487a.m6345m0(0, jSONArray.length());
                                    ArrayList arrayList6 = new ArrayList();
                                    C6433e it8 = m6345m04.iterator();
                                    while (it8.f25940o) {
                                        JSONObject optJSONObject5 = jSONArray.optJSONObject(it8.mo2221a());
                                        if (optJSONObject5 != null) {
                                            arrayList6.add(optJSONObject5);
                                        }
                                    }
                                    C5364k.f21773c = new C0911j(Long.valueOf(currentTimeMillis), arrayList6);
                                    list = arrayList6;
                                } else {
                                    list = (List) c0911j5.f3269n;
                                }
                                Iterator it9 = list.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        obj8 = it9.next();
                                        JSONObject jSONObject6 = (JSONObject) obj8;
                                        C5364k c5364k10 = C5364k.f21771a;
                                        String optString6 = jSONObject6.optString("title");
                                        AbstractC5444k.m9027g(optString6, "optString(...)");
                                        JSONArray optJSONArray5 = jSONObject6.optJSONArray("altTitles");
                                        String m2306R0 = optJSONArray5 != null ? AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray5.length()), "•", null, null, 0, null, new C5324a(optJSONArray5, 2), 30) : null;
                                        if (m2306R0 == null) {
                                            m2306R0 = "";
                                        }
                                        if (C5364k.m8859r(c5379n26, optString6, m2306R0)) {
                                        }
                                    } else {
                                        obj8 = null;
                                    }
                                }
                                JSONObject jSONObject7 = (JSONObject) obj8;
                                if (jSONObject7 == null) {
                                    return null;
                                }
                                return new C5359i2("Flame Comics", AbstractC10303E.m16467u(jSONObject7.getInt("series_id"), "https://flamecomics.xyz/series/"), "flame");
                            case 5:
                                C5364k c5364k11 = C5364k.f21771a;
                                C5379n2 c5379n27 = c5379n2;
                                Iterator it10 = c5379n27.f21853j.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        obj9 = it10.next();
                                        C0911j c0911j6 = (C0911j) obj9;
                                        String str13 = (String) c0911j6.f3268m;
                                        String str14 = (String) c0911j6.f3269n;
                                        if (!AbstractC7056w.m12384B0(str13, "Asura Scans", true) || !AbstractC7056w.m12391I0(str14, "https://api.asurascans.com/api/series/", false)) {
                                        }
                                    } else {
                                        obj9 = null;
                                    }
                                }
                                C0911j c0911j7 = (C0911j) obj9;
                                if (c0911j7 != null && (str6 = (String) c0911j7.f3269n) != null) {
                                    return new C5359i2("Asura Scans", str6, "asura");
                                }
                                JSONArray optJSONArray6 = new JSONObject(C5364k.m8848g("https://api.asurascans.com/api/series?offset=0&limit=20&search=".concat(C5364k.m8847f(c5379n27.f21845b)))).optJSONArray("data");
                                if (optJSONArray6 != null) {
                                    C6434f m6345m05 = AbstractC3487a.m6345m0(0, optJSONArray6.length());
                                    ArrayList arrayList7 = new ArrayList();
                                    C6433e it11 = m6345m05.iterator();
                                    while (it11.f25940o) {
                                        JSONObject optJSONObject6 = optJSONArray6.optJSONObject(it11.mo2221a());
                                        if (optJSONObject6 != null) {
                                            arrayList7.add(optJSONObject6);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < size5) {
                                            obj10 = arrayList7.get(i19);
                                            i19++;
                                            JSONObject jSONObject8 = (JSONObject) obj10;
                                            JSONArray optJSONArray7 = jSONObject8.optJSONArray("alt_titles");
                                            if (optJSONArray7 != null) {
                                                i112 = size5;
                                                str5 = AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray7.length()), "•", null, null, 0, null, new C5324a(optJSONArray7, 1), 30);
                                            } else {
                                                i112 = size5;
                                                str5 = null;
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            C5364k c5364k12 = C5364k.f21771a;
                                            String optString7 = jSONObject8.optString("title");
                                            AbstractC5444k.m9027g(optString7, "optString(...)");
                                            if (!C5364k.m8859r(c5379n27, optString7, str5)) {
                                                size5 = i112;
                                            }
                                        } else {
                                            obj10 = null;
                                        }
                                    }
                                    JSONObject jSONObject9 = (JSONObject) obj10;
                                    if (jSONObject9 != null) {
                                        return new C5359i2("Asura Scans", AbstractC5147m.m8427F("https://api.asurascans.com/api/series/", jSONObject9.getString("slug")), "asura");
                                    }
                                }
                                return null;
                            case 6:
                                C5364k c5364k13 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "Mangabat", "https://www.mangabats.com", "mangabat");
                            case 7:
                                C5364k c5364k14 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "MangaKakalot", "https://www.kakamanga.com", "mangakakalot");
                            default:
                                C5364k c5364k15 = C5364k.f21771a;
                                C5379n2 c5379n28 = c5379n2;
                                String str15 = c5379n28.f21845b;
                                StringBuilder sb = new StringBuilder();
                                int length = str15.length();
                                for (int i20 = 0; i20 < length; i20++) {
                                    char charAt = str15.charAt(i20);
                                    if (Character.isLetterOrDigit(charAt) || charAt == ' ') {
                                        sb.append(charAt);
                                    }
                                }
                                String m12332D1 = AbstractC7049p.m12332D1(50, AbstractC7049p.m12333E1(sb.toString()).toString());
                                if (m12332D1.length() != 0) {
                                    JSONObject optJSONObject7 = new JSONObject(C5364k.m8848g("https://api.mangak.io/titles/search?q=" + C5364k.m8847f(m12332D1) + "&page=1&limit=24")).optJSONObject("data");
                                    if (optJSONObject7 != null && (optJSONArray = optJSONObject7.optJSONArray("items")) != null) {
                                        C6434f m6345m06 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                        ArrayList arrayList8 = new ArrayList();
                                        C6433e it12 = m6345m06.iterator();
                                        while (it12.f25940o) {
                                            JSONObject optJSONObject8 = optJSONArray.optJSONObject(it12.mo2221a());
                                            if (optJSONObject8 != null) {
                                                arrayList8.add(optJSONObject8);
                                            }
                                        }
                                        int size6 = arrayList8.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size6) {
                                                obj11 = arrayList8.get(i21);
                                                i21 += i132;
                                                JSONObject jSONObject10 = (JSONObject) obj11;
                                                JSONArray optJSONArray8 = jSONObject10.optJSONArray("alt_names");
                                                if (optJSONArray8 != null) {
                                                    C6434f m6345m07 = AbstractC3487a.m6345m0(i122, optJSONArray8.length());
                                                    ArrayList arrayList9 = new ArrayList();
                                                    C6433e it13 = m6345m07.iterator();
                                                    while (it13.f25940o) {
                                                        JSONObject optJSONObject9 = optJSONArray8.optJSONObject(it13.mo2221a());
                                                        if (optJSONObject9 != null) {
                                                            arrayList9.add(optJSONObject9);
                                                        }
                                                    }
                                                    str7 = AbstractC1147p.m2306R0(arrayList9, "•", null, null, 0, null, new C3906j3(20), 30);
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                if (!jSONObject10.optBoolean("is_adult")) {
                                                    C5364k c5364k16 = C5364k.f21771a;
                                                    String optString8 = jSONObject10.optString("name");
                                                    AbstractC5444k.m9027g(optString8, "optString(...)");
                                                    if (C5364k.m8859r(c5379n28, optString8, str7)) {
                                                    }
                                                }
                                                i122 = 0;
                                                i132 = 1;
                                            } else {
                                                obj11 = null;
                                            }
                                        }
                                        JSONObject jSONObject11 = (JSONObject) obj11;
                                        if (jSONObject11 != null) {
                                            String optString9 = jSONObject11.optString("url");
                                            AbstractC5444k.m9025e(optString9);
                                            if (!AbstractC7049p.m12371t1(optString9, '/')) {
                                                optString9 = null;
                                            }
                                            if (optString9 != null) {
                                                return new C5359i2("MangaK", AbstractC5147m.m8444o("https://mangak.io", optString9, "#", jSONObject11.getString("id")), "mangak");
                                            }
                                        }
                                    }
                                }
                                return null;
                        }
                    }
                }));
            }
            if (C5371l2.m8862b("mangabat")) {
                final int i15 = 6;
                m7859A.add(m8838s(interfaceC7631D, r52, "mangabat", new InterfaceC5040a() { // from class: W4.f
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Object obj2;
                        Object obj3;
                        String str;
                        Iterator it;
                        String str2;
                        Object obj4;
                        String str3;
                        Object obj5;
                        Object obj6;
                        String str4;
                        Object obj7;
                        List list;
                        Object obj8;
                        Object obj9;
                        Object obj10;
                        int i112;
                        String str5;
                        String str6;
                        JSONArray optJSONArray;
                        Object obj11;
                        String str7;
                        String str8 = "altTitles";
                        int i122 = 0;
                        int i132 = 1;
                        switch (i15) {
                            case 0:
                                C5364k c5364k = C5364k.f21771a;
                                C5379n2 c5379n22 = c5379n2;
                                JSONArray optJSONArray2 = new JSONObject(C5364k.m8848g("https://api.qimanga.com/api/v1/series/search?page=1&perPage=20&q=".concat(C5364k.m8847f(c5379n22.f21845b)))).optJSONArray("data");
                                if (optJSONArray2 != null) {
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                                    ArrayList arrayList = new ArrayList();
                                    C6433e it2 = m6345m0.iterator();
                                    while (it2.f25940o) {
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(it2.mo2221a());
                                        if (optJSONObject != null) {
                                            arrayList.add(optJSONObject);
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i142 = 0;
                                    while (true) {
                                        if (i142 < size) {
                                            obj2 = arrayList.get(i142);
                                            i142++;
                                            JSONObject jSONObject = (JSONObject) obj2;
                                            C5364k c5364k2 = C5364k.f21771a;
                                            String optString = jSONObject.optString("title");
                                            AbstractC5444k.m9027g(optString, "optString(...)");
                                            String optString2 = jSONObject.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString2, "optString(...)");
                                            if (!C5364k.m8859r(c5379n22, optString, optString2) || AbstractC5444k.m9023c(jSONObject.optString("type"), "NOVEL")) {
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    JSONObject jSONObject2 = (JSONObject) obj2;
                                    if (jSONObject2 != null) {
                                        return new C5359i2("Qi Scans", AbstractC5147m.m8427F("https://qimanga.com/series/", jSONObject2.getString("slug")), "qi");
                                    }
                                }
                                return null;
                            case 1:
                                C5364k c5364k3 = C5364k.f21771a;
                                C5379n2 c5379n23 = c5379n2;
                                Iterator it3 = c5379n23.f21853j.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj3 = it3.next();
                                        C0911j c0911j = (C0911j) obj3;
                                        String str9 = (String) c0911j.f3268m;
                                        String str10 = (String) c0911j.f3269n;
                                        if (!AbstractC7056w.m12384B0(str9, "MangaDex", true) || !AbstractC7056w.m12391I0(str10, "https://mangadex.org/title/", false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                C0911j c0911j2 = (C0911j) obj3;
                                if (c0911j2 == null || (str3 = (String) c0911j2.f3269n) == null) {
                                    str = null;
                                } else {
                                    String m12374w1 = AbstractC7049p.m12374w1(str3, "/title/", str3);
                                    str = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                                }
                                if (str != null && !AbstractC7049p.m12354c1(str)) {
                                    return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(str), "mangadex");
                                }
                                List m2345h0 = AbstractC1148q.m2345h0(c5379n23.f21845b, c5379n23.f21846c);
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj12 : m2345h0) {
                                    if (!AbstractC7049p.m12354c1((String) obj12)) {
                                        arrayList2.add(obj12);
                                    }
                                }
                                Iterator it4 = AbstractC1147p.m2295G0(arrayList2).iterator();
                                while (it4.hasNext()) {
                                    JSONArray optJSONArray3 = new JSONObject(C5364k.m8849h("https://api.mangadex.org/manga?limit=20&title=".concat(C5364k.m8847f((String) it4.next())))).optJSONArray("data");
                                    if (optJSONArray3 != null) {
                                        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                                        ArrayList arrayList3 = new ArrayList();
                                        C6433e it5 = m6345m02.iterator();
                                        while (it5.f25940o) {
                                            JSONObject optJSONObject2 = optJSONArray3.optJSONObject(it5.mo2221a());
                                            if (optJSONObject2 != null) {
                                                arrayList3.add(optJSONObject2);
                                            }
                                        }
                                        int size2 = arrayList3.size();
                                        int i152 = 0;
                                        while (true) {
                                            if (i152 < size2) {
                                                obj4 = arrayList3.get(i152);
                                                i152++;
                                                it = it4;
                                                JSONObject optJSONObject3 = ((JSONObject) obj4).optJSONObject("attributes");
                                                if (optJSONObject3 != null) {
                                                    C5364k c5364k4 = C5364k.f21771a;
                                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(C5364k.m8855n(optJSONObject3.optJSONObject("title")), C5364k.m8853l(optJSONObject3.optJSONArray(str8)));
                                                    if (!m2317c1.isEmpty()) {
                                                        int size3 = m2317c1.size();
                                                        str2 = str8;
                                                        int i16 = 0;
                                                        while (i16 < size3) {
                                                            Object obj13 = m2317c1.get(i16);
                                                            i16++;
                                                            ArrayList arrayList4 = m2317c1;
                                                            if (!C5364k.m8859r(c5379n23, (String) obj13, "")) {
                                                                m2317c1 = arrayList4;
                                                            }
                                                        }
                                                        it4 = it;
                                                        str8 = str2;
                                                    }
                                                }
                                                str2 = str8;
                                                it4 = it;
                                                str8 = str2;
                                            } else {
                                                it = it4;
                                                str2 = str8;
                                                obj4 = null;
                                            }
                                        }
                                        JSONObject jSONObject3 = (JSONObject) obj4;
                                        if (jSONObject3 != null) {
                                            String optString3 = jSONObject3.optString("id");
                                            AbstractC5444k.m9025e(optString3);
                                            if (!AbstractC7049p.m12354c1(optString3)) {
                                                return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(optString3), "mangadex");
                                            }
                                        }
                                        it4 = it;
                                        str8 = str2;
                                    }
                                }
                                return null;
                            case 2:
                                C5364k c5364k5 = C5364k.f21771a;
                                C5379n2 c5379n24 = c5379n2;
                                Iterator it6 = c5379n24.f21853j.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        obj5 = it6.next();
                                        C0911j c0911j3 = (C0911j) obj5;
                                        String str11 = (String) c0911j3.f3268m;
                                        String str12 = (String) c0911j3.f3269n;
                                        if (!AbstractC7056w.m12384B0(str11, "Vortex Scans", true) || !AbstractC7056w.m12391I0(str12, "https://vortexscans.org/series/", false)) {
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                }
                                C0911j c0911j4 = (C0911j) obj5;
                                if (c0911j4 != null && (str4 = (String) c0911j4.f3269n) != null) {
                                    return new C5359i2("Vortex Scans", str4, "vortex");
                                }
                                JSONArray optJSONArray4 = new JSONObject(C5364k.m8848g("https://api.vortexscans.org/api/query?perPage=18&searchTerm=" + C5364k.m8847f(c5379n24.f21845b) + "&page=1")).optJSONArray("posts");
                                if (optJSONArray4 != null) {
                                    C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray4.length());
                                    ArrayList arrayList5 = new ArrayList();
                                    C6433e it7 = m6345m03.iterator();
                                    while (it7.f25940o) {
                                        JSONObject optJSONObject4 = optJSONArray4.optJSONObject(it7.mo2221a());
                                        if (optJSONObject4 != null) {
                                            arrayList5.add(optJSONObject4);
                                        }
                                    }
                                    int size4 = arrayList5.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < size4) {
                                            Object obj14 = arrayList5.get(i17);
                                            i17++;
                                            JSONObject jSONObject4 = (JSONObject) obj14;
                                            C5364k c5364k6 = C5364k.f21771a;
                                            int i18 = size4;
                                            String optString4 = jSONObject4.optString("postTitle");
                                            AbstractC5444k.m9027g(optString4, "optString(...)");
                                            String optString5 = jSONObject4.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString5, "optString(...)");
                                            if (!C5364k.m8859r(c5379n24, optString4, optString5) || AbstractC5444k.m9023c(jSONObject4.optString("seriesType"), "NOVEL") || jSONObject4.optBoolean("isNovel")) {
                                                size4 = i18;
                                            } else {
                                                obj6 = obj14;
                                            }
                                        } else {
                                            obj6 = null;
                                        }
                                    }
                                    JSONObject jSONObject5 = (JSONObject) obj6;
                                    if (jSONObject5 != null) {
                                        return new C5359i2("Vortex Scans", "https://vortexscans.org/series/" + jSONObject5.getString("slug") + "#" + jSONObject5.getInt("id"), "vortex");
                                    }
                                }
                                return null;
                            case 3:
                                C5364k c5364k7 = C5364k.f21771a;
                                C5379n2 c5379n25 = c5379n2;
                                C6901l c6901l = new C6901l(C7047n.m12321c(C5364k.f21777g, C5364k.m8848g("https://demonicscans.org/search.php?manga=".concat(C5364k.m8847f(c5379n25.f21845b)))));
                                while (true) {
                                    if (c6901l.hasNext()) {
                                        obj7 = c6901l.next();
                                        C5364k c5364k8 = C5364k.f21771a;
                                        if (C5364k.m8859r(c5379n25, C5364k.m8846e((String) ((C1127I) ((C7045l) obj7).m12317a()).get(2)), "")) {
                                        }
                                    } else {
                                        obj7 = null;
                                    }
                                }
                                C7045l c7045l = (C7045l) obj7;
                                if (c7045l == null) {
                                    return null;
                                }
                                String uri = new URI("https://demonicscans.org").resolve(AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(1), "&amp;", "&", false)).toString();
                                AbstractC5444k.m9027g(uri, "toString(...)");
                                return new C5359i2("Manga Demon", uri, "demon");
                            case 4:
                                C5379n2 c5379n26 = c5379n2;
                                C5364k c5364k9 = C5364k.f21771a;
                                long currentTimeMillis = System.currentTimeMillis();
                                C0911j c0911j5 = C5364k.f21773c;
                                if (c0911j5 == null || currentTimeMillis - ((Number) c0911j5.f3268m).longValue() >= 600000) {
                                    JSONArray jSONArray = C5364k.m8850i("browse.json").getJSONObject("pageProps").getJSONArray("series");
                                    C6434f m6345m04 = AbstractC3487a.m6345m0(0, jSONArray.length());
                                    ArrayList arrayList6 = new ArrayList();
                                    C6433e it8 = m6345m04.iterator();
                                    while (it8.f25940o) {
                                        JSONObject optJSONObject5 = jSONArray.optJSONObject(it8.mo2221a());
                                        if (optJSONObject5 != null) {
                                            arrayList6.add(optJSONObject5);
                                        }
                                    }
                                    C5364k.f21773c = new C0911j(Long.valueOf(currentTimeMillis), arrayList6);
                                    list = arrayList6;
                                } else {
                                    list = (List) c0911j5.f3269n;
                                }
                                Iterator it9 = list.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        obj8 = it9.next();
                                        JSONObject jSONObject6 = (JSONObject) obj8;
                                        C5364k c5364k10 = C5364k.f21771a;
                                        String optString6 = jSONObject6.optString("title");
                                        AbstractC5444k.m9027g(optString6, "optString(...)");
                                        JSONArray optJSONArray5 = jSONObject6.optJSONArray("altTitles");
                                        String m2306R0 = optJSONArray5 != null ? AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray5.length()), "•", null, null, 0, null, new C5324a(optJSONArray5, 2), 30) : null;
                                        if (m2306R0 == null) {
                                            m2306R0 = "";
                                        }
                                        if (C5364k.m8859r(c5379n26, optString6, m2306R0)) {
                                        }
                                    } else {
                                        obj8 = null;
                                    }
                                }
                                JSONObject jSONObject7 = (JSONObject) obj8;
                                if (jSONObject7 == null) {
                                    return null;
                                }
                                return new C5359i2("Flame Comics", AbstractC10303E.m16467u(jSONObject7.getInt("series_id"), "https://flamecomics.xyz/series/"), "flame");
                            case 5:
                                C5364k c5364k11 = C5364k.f21771a;
                                C5379n2 c5379n27 = c5379n2;
                                Iterator it10 = c5379n27.f21853j.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        obj9 = it10.next();
                                        C0911j c0911j6 = (C0911j) obj9;
                                        String str13 = (String) c0911j6.f3268m;
                                        String str14 = (String) c0911j6.f3269n;
                                        if (!AbstractC7056w.m12384B0(str13, "Asura Scans", true) || !AbstractC7056w.m12391I0(str14, "https://api.asurascans.com/api/series/", false)) {
                                        }
                                    } else {
                                        obj9 = null;
                                    }
                                }
                                C0911j c0911j7 = (C0911j) obj9;
                                if (c0911j7 != null && (str6 = (String) c0911j7.f3269n) != null) {
                                    return new C5359i2("Asura Scans", str6, "asura");
                                }
                                JSONArray optJSONArray6 = new JSONObject(C5364k.m8848g("https://api.asurascans.com/api/series?offset=0&limit=20&search=".concat(C5364k.m8847f(c5379n27.f21845b)))).optJSONArray("data");
                                if (optJSONArray6 != null) {
                                    C6434f m6345m05 = AbstractC3487a.m6345m0(0, optJSONArray6.length());
                                    ArrayList arrayList7 = new ArrayList();
                                    C6433e it11 = m6345m05.iterator();
                                    while (it11.f25940o) {
                                        JSONObject optJSONObject6 = optJSONArray6.optJSONObject(it11.mo2221a());
                                        if (optJSONObject6 != null) {
                                            arrayList7.add(optJSONObject6);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < size5) {
                                            obj10 = arrayList7.get(i19);
                                            i19++;
                                            JSONObject jSONObject8 = (JSONObject) obj10;
                                            JSONArray optJSONArray7 = jSONObject8.optJSONArray("alt_titles");
                                            if (optJSONArray7 != null) {
                                                i112 = size5;
                                                str5 = AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray7.length()), "•", null, null, 0, null, new C5324a(optJSONArray7, 1), 30);
                                            } else {
                                                i112 = size5;
                                                str5 = null;
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            C5364k c5364k12 = C5364k.f21771a;
                                            String optString7 = jSONObject8.optString("title");
                                            AbstractC5444k.m9027g(optString7, "optString(...)");
                                            if (!C5364k.m8859r(c5379n27, optString7, str5)) {
                                                size5 = i112;
                                            }
                                        } else {
                                            obj10 = null;
                                        }
                                    }
                                    JSONObject jSONObject9 = (JSONObject) obj10;
                                    if (jSONObject9 != null) {
                                        return new C5359i2("Asura Scans", AbstractC5147m.m8427F("https://api.asurascans.com/api/series/", jSONObject9.getString("slug")), "asura");
                                    }
                                }
                                return null;
                            case 6:
                                C5364k c5364k13 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "Mangabat", "https://www.mangabats.com", "mangabat");
                            case 7:
                                C5364k c5364k14 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "MangaKakalot", "https://www.kakamanga.com", "mangakakalot");
                            default:
                                C5364k c5364k15 = C5364k.f21771a;
                                C5379n2 c5379n28 = c5379n2;
                                String str15 = c5379n28.f21845b;
                                StringBuilder sb = new StringBuilder();
                                int length = str15.length();
                                for (int i20 = 0; i20 < length; i20++) {
                                    char charAt = str15.charAt(i20);
                                    if (Character.isLetterOrDigit(charAt) || charAt == ' ') {
                                        sb.append(charAt);
                                    }
                                }
                                String m12332D1 = AbstractC7049p.m12332D1(50, AbstractC7049p.m12333E1(sb.toString()).toString());
                                if (m12332D1.length() != 0) {
                                    JSONObject optJSONObject7 = new JSONObject(C5364k.m8848g("https://api.mangak.io/titles/search?q=" + C5364k.m8847f(m12332D1) + "&page=1&limit=24")).optJSONObject("data");
                                    if (optJSONObject7 != null && (optJSONArray = optJSONObject7.optJSONArray("items")) != null) {
                                        C6434f m6345m06 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                        ArrayList arrayList8 = new ArrayList();
                                        C6433e it12 = m6345m06.iterator();
                                        while (it12.f25940o) {
                                            JSONObject optJSONObject8 = optJSONArray.optJSONObject(it12.mo2221a());
                                            if (optJSONObject8 != null) {
                                                arrayList8.add(optJSONObject8);
                                            }
                                        }
                                        int size6 = arrayList8.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size6) {
                                                obj11 = arrayList8.get(i21);
                                                i21 += i132;
                                                JSONObject jSONObject10 = (JSONObject) obj11;
                                                JSONArray optJSONArray8 = jSONObject10.optJSONArray("alt_names");
                                                if (optJSONArray8 != null) {
                                                    C6434f m6345m07 = AbstractC3487a.m6345m0(i122, optJSONArray8.length());
                                                    ArrayList arrayList9 = new ArrayList();
                                                    C6433e it13 = m6345m07.iterator();
                                                    while (it13.f25940o) {
                                                        JSONObject optJSONObject9 = optJSONArray8.optJSONObject(it13.mo2221a());
                                                        if (optJSONObject9 != null) {
                                                            arrayList9.add(optJSONObject9);
                                                        }
                                                    }
                                                    str7 = AbstractC1147p.m2306R0(arrayList9, "•", null, null, 0, null, new C3906j3(20), 30);
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                if (!jSONObject10.optBoolean("is_adult")) {
                                                    C5364k c5364k16 = C5364k.f21771a;
                                                    String optString8 = jSONObject10.optString("name");
                                                    AbstractC5444k.m9027g(optString8, "optString(...)");
                                                    if (C5364k.m8859r(c5379n28, optString8, str7)) {
                                                    }
                                                }
                                                i122 = 0;
                                                i132 = 1;
                                            } else {
                                                obj11 = null;
                                            }
                                        }
                                        JSONObject jSONObject11 = (JSONObject) obj11;
                                        if (jSONObject11 != null) {
                                            String optString9 = jSONObject11.optString("url");
                                            AbstractC5444k.m9025e(optString9);
                                            if (!AbstractC7049p.m12371t1(optString9, '/')) {
                                                optString9 = null;
                                            }
                                            if (optString9 != null) {
                                                return new C5359i2("MangaK", AbstractC5147m.m8444o("https://mangak.io", optString9, "#", jSONObject11.getString("id")), "mangak");
                                            }
                                        }
                                    }
                                }
                                return null;
                        }
                    }
                }));
            }
            if (C5371l2.m8862b("mangakakalot")) {
                final int i16 = 7;
                m7859A.add(m8838s(interfaceC7631D, r52, "mangakakalot", new InterfaceC5040a() { // from class: W4.f
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Object obj2;
                        Object obj3;
                        String str;
                        Iterator it;
                        String str2;
                        Object obj4;
                        String str3;
                        Object obj5;
                        Object obj6;
                        String str4;
                        Object obj7;
                        List list;
                        Object obj8;
                        Object obj9;
                        Object obj10;
                        int i112;
                        String str5;
                        String str6;
                        JSONArray optJSONArray;
                        Object obj11;
                        String str7;
                        String str8 = "altTitles";
                        int i122 = 0;
                        int i132 = 1;
                        switch (i16) {
                            case 0:
                                C5364k c5364k = C5364k.f21771a;
                                C5379n2 c5379n22 = c5379n2;
                                JSONArray optJSONArray2 = new JSONObject(C5364k.m8848g("https://api.qimanga.com/api/v1/series/search?page=1&perPage=20&q=".concat(C5364k.m8847f(c5379n22.f21845b)))).optJSONArray("data");
                                if (optJSONArray2 != null) {
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                                    ArrayList arrayList = new ArrayList();
                                    C6433e it2 = m6345m0.iterator();
                                    while (it2.f25940o) {
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(it2.mo2221a());
                                        if (optJSONObject != null) {
                                            arrayList.add(optJSONObject);
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i142 = 0;
                                    while (true) {
                                        if (i142 < size) {
                                            obj2 = arrayList.get(i142);
                                            i142++;
                                            JSONObject jSONObject = (JSONObject) obj2;
                                            C5364k c5364k2 = C5364k.f21771a;
                                            String optString = jSONObject.optString("title");
                                            AbstractC5444k.m9027g(optString, "optString(...)");
                                            String optString2 = jSONObject.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString2, "optString(...)");
                                            if (!C5364k.m8859r(c5379n22, optString, optString2) || AbstractC5444k.m9023c(jSONObject.optString("type"), "NOVEL")) {
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    JSONObject jSONObject2 = (JSONObject) obj2;
                                    if (jSONObject2 != null) {
                                        return new C5359i2("Qi Scans", AbstractC5147m.m8427F("https://qimanga.com/series/", jSONObject2.getString("slug")), "qi");
                                    }
                                }
                                return null;
                            case 1:
                                C5364k c5364k3 = C5364k.f21771a;
                                C5379n2 c5379n23 = c5379n2;
                                Iterator it3 = c5379n23.f21853j.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj3 = it3.next();
                                        C0911j c0911j = (C0911j) obj3;
                                        String str9 = (String) c0911j.f3268m;
                                        String str10 = (String) c0911j.f3269n;
                                        if (!AbstractC7056w.m12384B0(str9, "MangaDex", true) || !AbstractC7056w.m12391I0(str10, "https://mangadex.org/title/", false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                C0911j c0911j2 = (C0911j) obj3;
                                if (c0911j2 == null || (str3 = (String) c0911j2.f3269n) == null) {
                                    str = null;
                                } else {
                                    String m12374w1 = AbstractC7049p.m12374w1(str3, "/title/", str3);
                                    str = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                                }
                                if (str != null && !AbstractC7049p.m12354c1(str)) {
                                    return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(str), "mangadex");
                                }
                                List m2345h0 = AbstractC1148q.m2345h0(c5379n23.f21845b, c5379n23.f21846c);
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj12 : m2345h0) {
                                    if (!AbstractC7049p.m12354c1((String) obj12)) {
                                        arrayList2.add(obj12);
                                    }
                                }
                                Iterator it4 = AbstractC1147p.m2295G0(arrayList2).iterator();
                                while (it4.hasNext()) {
                                    JSONArray optJSONArray3 = new JSONObject(C5364k.m8849h("https://api.mangadex.org/manga?limit=20&title=".concat(C5364k.m8847f((String) it4.next())))).optJSONArray("data");
                                    if (optJSONArray3 != null) {
                                        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                                        ArrayList arrayList3 = new ArrayList();
                                        C6433e it5 = m6345m02.iterator();
                                        while (it5.f25940o) {
                                            JSONObject optJSONObject2 = optJSONArray3.optJSONObject(it5.mo2221a());
                                            if (optJSONObject2 != null) {
                                                arrayList3.add(optJSONObject2);
                                            }
                                        }
                                        int size2 = arrayList3.size();
                                        int i152 = 0;
                                        while (true) {
                                            if (i152 < size2) {
                                                obj4 = arrayList3.get(i152);
                                                i152++;
                                                it = it4;
                                                JSONObject optJSONObject3 = ((JSONObject) obj4).optJSONObject("attributes");
                                                if (optJSONObject3 != null) {
                                                    C5364k c5364k4 = C5364k.f21771a;
                                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(C5364k.m8855n(optJSONObject3.optJSONObject("title")), C5364k.m8853l(optJSONObject3.optJSONArray(str8)));
                                                    if (!m2317c1.isEmpty()) {
                                                        int size3 = m2317c1.size();
                                                        str2 = str8;
                                                        int i162 = 0;
                                                        while (i162 < size3) {
                                                            Object obj13 = m2317c1.get(i162);
                                                            i162++;
                                                            ArrayList arrayList4 = m2317c1;
                                                            if (!C5364k.m8859r(c5379n23, (String) obj13, "")) {
                                                                m2317c1 = arrayList4;
                                                            }
                                                        }
                                                        it4 = it;
                                                        str8 = str2;
                                                    }
                                                }
                                                str2 = str8;
                                                it4 = it;
                                                str8 = str2;
                                            } else {
                                                it = it4;
                                                str2 = str8;
                                                obj4 = null;
                                            }
                                        }
                                        JSONObject jSONObject3 = (JSONObject) obj4;
                                        if (jSONObject3 != null) {
                                            String optString3 = jSONObject3.optString("id");
                                            AbstractC5444k.m9025e(optString3);
                                            if (!AbstractC7049p.m12354c1(optString3)) {
                                                return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(optString3), "mangadex");
                                            }
                                        }
                                        it4 = it;
                                        str8 = str2;
                                    }
                                }
                                return null;
                            case 2:
                                C5364k c5364k5 = C5364k.f21771a;
                                C5379n2 c5379n24 = c5379n2;
                                Iterator it6 = c5379n24.f21853j.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        obj5 = it6.next();
                                        C0911j c0911j3 = (C0911j) obj5;
                                        String str11 = (String) c0911j3.f3268m;
                                        String str12 = (String) c0911j3.f3269n;
                                        if (!AbstractC7056w.m12384B0(str11, "Vortex Scans", true) || !AbstractC7056w.m12391I0(str12, "https://vortexscans.org/series/", false)) {
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                }
                                C0911j c0911j4 = (C0911j) obj5;
                                if (c0911j4 != null && (str4 = (String) c0911j4.f3269n) != null) {
                                    return new C5359i2("Vortex Scans", str4, "vortex");
                                }
                                JSONArray optJSONArray4 = new JSONObject(C5364k.m8848g("https://api.vortexscans.org/api/query?perPage=18&searchTerm=" + C5364k.m8847f(c5379n24.f21845b) + "&page=1")).optJSONArray("posts");
                                if (optJSONArray4 != null) {
                                    C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray4.length());
                                    ArrayList arrayList5 = new ArrayList();
                                    C6433e it7 = m6345m03.iterator();
                                    while (it7.f25940o) {
                                        JSONObject optJSONObject4 = optJSONArray4.optJSONObject(it7.mo2221a());
                                        if (optJSONObject4 != null) {
                                            arrayList5.add(optJSONObject4);
                                        }
                                    }
                                    int size4 = arrayList5.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < size4) {
                                            Object obj14 = arrayList5.get(i17);
                                            i17++;
                                            JSONObject jSONObject4 = (JSONObject) obj14;
                                            C5364k c5364k6 = C5364k.f21771a;
                                            int i18 = size4;
                                            String optString4 = jSONObject4.optString("postTitle");
                                            AbstractC5444k.m9027g(optString4, "optString(...)");
                                            String optString5 = jSONObject4.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString5, "optString(...)");
                                            if (!C5364k.m8859r(c5379n24, optString4, optString5) || AbstractC5444k.m9023c(jSONObject4.optString("seriesType"), "NOVEL") || jSONObject4.optBoolean("isNovel")) {
                                                size4 = i18;
                                            } else {
                                                obj6 = obj14;
                                            }
                                        } else {
                                            obj6 = null;
                                        }
                                    }
                                    JSONObject jSONObject5 = (JSONObject) obj6;
                                    if (jSONObject5 != null) {
                                        return new C5359i2("Vortex Scans", "https://vortexscans.org/series/" + jSONObject5.getString("slug") + "#" + jSONObject5.getInt("id"), "vortex");
                                    }
                                }
                                return null;
                            case 3:
                                C5364k c5364k7 = C5364k.f21771a;
                                C5379n2 c5379n25 = c5379n2;
                                C6901l c6901l = new C6901l(C7047n.m12321c(C5364k.f21777g, C5364k.m8848g("https://demonicscans.org/search.php?manga=".concat(C5364k.m8847f(c5379n25.f21845b)))));
                                while (true) {
                                    if (c6901l.hasNext()) {
                                        obj7 = c6901l.next();
                                        C5364k c5364k8 = C5364k.f21771a;
                                        if (C5364k.m8859r(c5379n25, C5364k.m8846e((String) ((C1127I) ((C7045l) obj7).m12317a()).get(2)), "")) {
                                        }
                                    } else {
                                        obj7 = null;
                                    }
                                }
                                C7045l c7045l = (C7045l) obj7;
                                if (c7045l == null) {
                                    return null;
                                }
                                String uri = new URI("https://demonicscans.org").resolve(AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(1), "&amp;", "&", false)).toString();
                                AbstractC5444k.m9027g(uri, "toString(...)");
                                return new C5359i2("Manga Demon", uri, "demon");
                            case 4:
                                C5379n2 c5379n26 = c5379n2;
                                C5364k c5364k9 = C5364k.f21771a;
                                long currentTimeMillis = System.currentTimeMillis();
                                C0911j c0911j5 = C5364k.f21773c;
                                if (c0911j5 == null || currentTimeMillis - ((Number) c0911j5.f3268m).longValue() >= 600000) {
                                    JSONArray jSONArray = C5364k.m8850i("browse.json").getJSONObject("pageProps").getJSONArray("series");
                                    C6434f m6345m04 = AbstractC3487a.m6345m0(0, jSONArray.length());
                                    ArrayList arrayList6 = new ArrayList();
                                    C6433e it8 = m6345m04.iterator();
                                    while (it8.f25940o) {
                                        JSONObject optJSONObject5 = jSONArray.optJSONObject(it8.mo2221a());
                                        if (optJSONObject5 != null) {
                                            arrayList6.add(optJSONObject5);
                                        }
                                    }
                                    C5364k.f21773c = new C0911j(Long.valueOf(currentTimeMillis), arrayList6);
                                    list = arrayList6;
                                } else {
                                    list = (List) c0911j5.f3269n;
                                }
                                Iterator it9 = list.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        obj8 = it9.next();
                                        JSONObject jSONObject6 = (JSONObject) obj8;
                                        C5364k c5364k10 = C5364k.f21771a;
                                        String optString6 = jSONObject6.optString("title");
                                        AbstractC5444k.m9027g(optString6, "optString(...)");
                                        JSONArray optJSONArray5 = jSONObject6.optJSONArray("altTitles");
                                        String m2306R0 = optJSONArray5 != null ? AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray5.length()), "•", null, null, 0, null, new C5324a(optJSONArray5, 2), 30) : null;
                                        if (m2306R0 == null) {
                                            m2306R0 = "";
                                        }
                                        if (C5364k.m8859r(c5379n26, optString6, m2306R0)) {
                                        }
                                    } else {
                                        obj8 = null;
                                    }
                                }
                                JSONObject jSONObject7 = (JSONObject) obj8;
                                if (jSONObject7 == null) {
                                    return null;
                                }
                                return new C5359i2("Flame Comics", AbstractC10303E.m16467u(jSONObject7.getInt("series_id"), "https://flamecomics.xyz/series/"), "flame");
                            case 5:
                                C5364k c5364k11 = C5364k.f21771a;
                                C5379n2 c5379n27 = c5379n2;
                                Iterator it10 = c5379n27.f21853j.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        obj9 = it10.next();
                                        C0911j c0911j6 = (C0911j) obj9;
                                        String str13 = (String) c0911j6.f3268m;
                                        String str14 = (String) c0911j6.f3269n;
                                        if (!AbstractC7056w.m12384B0(str13, "Asura Scans", true) || !AbstractC7056w.m12391I0(str14, "https://api.asurascans.com/api/series/", false)) {
                                        }
                                    } else {
                                        obj9 = null;
                                    }
                                }
                                C0911j c0911j7 = (C0911j) obj9;
                                if (c0911j7 != null && (str6 = (String) c0911j7.f3269n) != null) {
                                    return new C5359i2("Asura Scans", str6, "asura");
                                }
                                JSONArray optJSONArray6 = new JSONObject(C5364k.m8848g("https://api.asurascans.com/api/series?offset=0&limit=20&search=".concat(C5364k.m8847f(c5379n27.f21845b)))).optJSONArray("data");
                                if (optJSONArray6 != null) {
                                    C6434f m6345m05 = AbstractC3487a.m6345m0(0, optJSONArray6.length());
                                    ArrayList arrayList7 = new ArrayList();
                                    C6433e it11 = m6345m05.iterator();
                                    while (it11.f25940o) {
                                        JSONObject optJSONObject6 = optJSONArray6.optJSONObject(it11.mo2221a());
                                        if (optJSONObject6 != null) {
                                            arrayList7.add(optJSONObject6);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < size5) {
                                            obj10 = arrayList7.get(i19);
                                            i19++;
                                            JSONObject jSONObject8 = (JSONObject) obj10;
                                            JSONArray optJSONArray7 = jSONObject8.optJSONArray("alt_titles");
                                            if (optJSONArray7 != null) {
                                                i112 = size5;
                                                str5 = AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray7.length()), "•", null, null, 0, null, new C5324a(optJSONArray7, 1), 30);
                                            } else {
                                                i112 = size5;
                                                str5 = null;
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            C5364k c5364k12 = C5364k.f21771a;
                                            String optString7 = jSONObject8.optString("title");
                                            AbstractC5444k.m9027g(optString7, "optString(...)");
                                            if (!C5364k.m8859r(c5379n27, optString7, str5)) {
                                                size5 = i112;
                                            }
                                        } else {
                                            obj10 = null;
                                        }
                                    }
                                    JSONObject jSONObject9 = (JSONObject) obj10;
                                    if (jSONObject9 != null) {
                                        return new C5359i2("Asura Scans", AbstractC5147m.m8427F("https://api.asurascans.com/api/series/", jSONObject9.getString("slug")), "asura");
                                    }
                                }
                                return null;
                            case 6:
                                C5364k c5364k13 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "Mangabat", "https://www.mangabats.com", "mangabat");
                            case 7:
                                C5364k c5364k14 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "MangaKakalot", "https://www.kakamanga.com", "mangakakalot");
                            default:
                                C5364k c5364k15 = C5364k.f21771a;
                                C5379n2 c5379n28 = c5379n2;
                                String str15 = c5379n28.f21845b;
                                StringBuilder sb = new StringBuilder();
                                int length = str15.length();
                                for (int i20 = 0; i20 < length; i20++) {
                                    char charAt = str15.charAt(i20);
                                    if (Character.isLetterOrDigit(charAt) || charAt == ' ') {
                                        sb.append(charAt);
                                    }
                                }
                                String m12332D1 = AbstractC7049p.m12332D1(50, AbstractC7049p.m12333E1(sb.toString()).toString());
                                if (m12332D1.length() != 0) {
                                    JSONObject optJSONObject7 = new JSONObject(C5364k.m8848g("https://api.mangak.io/titles/search?q=" + C5364k.m8847f(m12332D1) + "&page=1&limit=24")).optJSONObject("data");
                                    if (optJSONObject7 != null && (optJSONArray = optJSONObject7.optJSONArray("items")) != null) {
                                        C6434f m6345m06 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                        ArrayList arrayList8 = new ArrayList();
                                        C6433e it12 = m6345m06.iterator();
                                        while (it12.f25940o) {
                                            JSONObject optJSONObject8 = optJSONArray.optJSONObject(it12.mo2221a());
                                            if (optJSONObject8 != null) {
                                                arrayList8.add(optJSONObject8);
                                            }
                                        }
                                        int size6 = arrayList8.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size6) {
                                                obj11 = arrayList8.get(i21);
                                                i21 += i132;
                                                JSONObject jSONObject10 = (JSONObject) obj11;
                                                JSONArray optJSONArray8 = jSONObject10.optJSONArray("alt_names");
                                                if (optJSONArray8 != null) {
                                                    C6434f m6345m07 = AbstractC3487a.m6345m0(i122, optJSONArray8.length());
                                                    ArrayList arrayList9 = new ArrayList();
                                                    C6433e it13 = m6345m07.iterator();
                                                    while (it13.f25940o) {
                                                        JSONObject optJSONObject9 = optJSONArray8.optJSONObject(it13.mo2221a());
                                                        if (optJSONObject9 != null) {
                                                            arrayList9.add(optJSONObject9);
                                                        }
                                                    }
                                                    str7 = AbstractC1147p.m2306R0(arrayList9, "•", null, null, 0, null, new C3906j3(20), 30);
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                if (!jSONObject10.optBoolean("is_adult")) {
                                                    C5364k c5364k16 = C5364k.f21771a;
                                                    String optString8 = jSONObject10.optString("name");
                                                    AbstractC5444k.m9027g(optString8, "optString(...)");
                                                    if (C5364k.m8859r(c5379n28, optString8, str7)) {
                                                    }
                                                }
                                                i122 = 0;
                                                i132 = 1;
                                            } else {
                                                obj11 = null;
                                            }
                                        }
                                        JSONObject jSONObject11 = (JSONObject) obj11;
                                        if (jSONObject11 != null) {
                                            String optString9 = jSONObject11.optString("url");
                                            AbstractC5444k.m9025e(optString9);
                                            if (!AbstractC7049p.m12371t1(optString9, '/')) {
                                                optString9 = null;
                                            }
                                            if (optString9 != null) {
                                                return new C5359i2("MangaK", AbstractC5147m.m8444o("https://mangak.io", optString9, "#", jSONObject11.getString("id")), "mangak");
                                            }
                                        }
                                    }
                                }
                                return null;
                        }
                    }
                }));
            }
            if (C5371l2.m8862b("mangak")) {
                final int i17 = 8;
                m7859A.add(m8838s(interfaceC7631D, r52, "mangak", new InterfaceC5040a() { // from class: W4.f
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Object obj2;
                        Object obj3;
                        String str;
                        Iterator it;
                        String str2;
                        Object obj4;
                        String str3;
                        Object obj5;
                        Object obj6;
                        String str4;
                        Object obj7;
                        List list;
                        Object obj8;
                        Object obj9;
                        Object obj10;
                        int i112;
                        String str5;
                        String str6;
                        JSONArray optJSONArray;
                        Object obj11;
                        String str7;
                        String str8 = "altTitles";
                        int i122 = 0;
                        int i132 = 1;
                        switch (i17) {
                            case 0:
                                C5364k c5364k = C5364k.f21771a;
                                C5379n2 c5379n22 = c5379n2;
                                JSONArray optJSONArray2 = new JSONObject(C5364k.m8848g("https://api.qimanga.com/api/v1/series/search?page=1&perPage=20&q=".concat(C5364k.m8847f(c5379n22.f21845b)))).optJSONArray("data");
                                if (optJSONArray2 != null) {
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                                    ArrayList arrayList = new ArrayList();
                                    C6433e it2 = m6345m0.iterator();
                                    while (it2.f25940o) {
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(it2.mo2221a());
                                        if (optJSONObject != null) {
                                            arrayList.add(optJSONObject);
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i142 = 0;
                                    while (true) {
                                        if (i142 < size) {
                                            obj2 = arrayList.get(i142);
                                            i142++;
                                            JSONObject jSONObject = (JSONObject) obj2;
                                            C5364k c5364k2 = C5364k.f21771a;
                                            String optString = jSONObject.optString("title");
                                            AbstractC5444k.m9027g(optString, "optString(...)");
                                            String optString2 = jSONObject.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString2, "optString(...)");
                                            if (!C5364k.m8859r(c5379n22, optString, optString2) || AbstractC5444k.m9023c(jSONObject.optString("type"), "NOVEL")) {
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    JSONObject jSONObject2 = (JSONObject) obj2;
                                    if (jSONObject2 != null) {
                                        return new C5359i2("Qi Scans", AbstractC5147m.m8427F("https://qimanga.com/series/", jSONObject2.getString("slug")), "qi");
                                    }
                                }
                                return null;
                            case 1:
                                C5364k c5364k3 = C5364k.f21771a;
                                C5379n2 c5379n23 = c5379n2;
                                Iterator it3 = c5379n23.f21853j.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj3 = it3.next();
                                        C0911j c0911j = (C0911j) obj3;
                                        String str9 = (String) c0911j.f3268m;
                                        String str10 = (String) c0911j.f3269n;
                                        if (!AbstractC7056w.m12384B0(str9, "MangaDex", true) || !AbstractC7056w.m12391I0(str10, "https://mangadex.org/title/", false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                C0911j c0911j2 = (C0911j) obj3;
                                if (c0911j2 == null || (str3 = (String) c0911j2.f3269n) == null) {
                                    str = null;
                                } else {
                                    String m12374w1 = AbstractC7049p.m12374w1(str3, "/title/", str3);
                                    str = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
                                }
                                if (str != null && !AbstractC7049p.m12354c1(str)) {
                                    return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(str), "mangadex");
                                }
                                List m2345h0 = AbstractC1148q.m2345h0(c5379n23.f21845b, c5379n23.f21846c);
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj12 : m2345h0) {
                                    if (!AbstractC7049p.m12354c1((String) obj12)) {
                                        arrayList2.add(obj12);
                                    }
                                }
                                Iterator it4 = AbstractC1147p.m2295G0(arrayList2).iterator();
                                while (it4.hasNext()) {
                                    JSONArray optJSONArray3 = new JSONObject(C5364k.m8849h("https://api.mangadex.org/manga?limit=20&title=".concat(C5364k.m8847f((String) it4.next())))).optJSONArray("data");
                                    if (optJSONArray3 != null) {
                                        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray3.length());
                                        ArrayList arrayList3 = new ArrayList();
                                        C6433e it5 = m6345m02.iterator();
                                        while (it5.f25940o) {
                                            JSONObject optJSONObject2 = optJSONArray3.optJSONObject(it5.mo2221a());
                                            if (optJSONObject2 != null) {
                                                arrayList3.add(optJSONObject2);
                                            }
                                        }
                                        int size2 = arrayList3.size();
                                        int i152 = 0;
                                        while (true) {
                                            if (i152 < size2) {
                                                obj4 = arrayList3.get(i152);
                                                i152++;
                                                it = it4;
                                                JSONObject optJSONObject3 = ((JSONObject) obj4).optJSONObject("attributes");
                                                if (optJSONObject3 != null) {
                                                    C5364k c5364k4 = C5364k.f21771a;
                                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(C5364k.m8855n(optJSONObject3.optJSONObject("title")), C5364k.m8853l(optJSONObject3.optJSONArray(str8)));
                                                    if (!m2317c1.isEmpty()) {
                                                        int size3 = m2317c1.size();
                                                        str2 = str8;
                                                        int i162 = 0;
                                                        while (i162 < size3) {
                                                            Object obj13 = m2317c1.get(i162);
                                                            i162++;
                                                            ArrayList arrayList4 = m2317c1;
                                                            if (!C5364k.m8859r(c5379n23, (String) obj13, "")) {
                                                                m2317c1 = arrayList4;
                                                            }
                                                        }
                                                        it4 = it;
                                                        str8 = str2;
                                                    }
                                                }
                                                str2 = str8;
                                                it4 = it;
                                                str8 = str2;
                                            } else {
                                                it = it4;
                                                str2 = str8;
                                                obj4 = null;
                                            }
                                        }
                                        JSONObject jSONObject3 = (JSONObject) obj4;
                                        if (jSONObject3 != null) {
                                            String optString3 = jSONObject3.optString("id");
                                            AbstractC5444k.m9025e(optString3);
                                            if (!AbstractC7049p.m12354c1(optString3)) {
                                                return new C5359i2("MangaDex", "https://mangadex.org/title/".concat(optString3), "mangadex");
                                            }
                                        }
                                        it4 = it;
                                        str8 = str2;
                                    }
                                }
                                return null;
                            case 2:
                                C5364k c5364k5 = C5364k.f21771a;
                                C5379n2 c5379n24 = c5379n2;
                                Iterator it6 = c5379n24.f21853j.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        obj5 = it6.next();
                                        C0911j c0911j3 = (C0911j) obj5;
                                        String str11 = (String) c0911j3.f3268m;
                                        String str12 = (String) c0911j3.f3269n;
                                        if (!AbstractC7056w.m12384B0(str11, "Vortex Scans", true) || !AbstractC7056w.m12391I0(str12, "https://vortexscans.org/series/", false)) {
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                }
                                C0911j c0911j4 = (C0911j) obj5;
                                if (c0911j4 != null && (str4 = (String) c0911j4.f3269n) != null) {
                                    return new C5359i2("Vortex Scans", str4, "vortex");
                                }
                                JSONArray optJSONArray4 = new JSONObject(C5364k.m8848g("https://api.vortexscans.org/api/query?perPage=18&searchTerm=" + C5364k.m8847f(c5379n24.f21845b) + "&page=1")).optJSONArray("posts");
                                if (optJSONArray4 != null) {
                                    C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray4.length());
                                    ArrayList arrayList5 = new ArrayList();
                                    C6433e it7 = m6345m03.iterator();
                                    while (it7.f25940o) {
                                        JSONObject optJSONObject4 = optJSONArray4.optJSONObject(it7.mo2221a());
                                        if (optJSONObject4 != null) {
                                            arrayList5.add(optJSONObject4);
                                        }
                                    }
                                    int size4 = arrayList5.size();
                                    int i172 = 0;
                                    while (true) {
                                        if (i172 < size4) {
                                            Object obj14 = arrayList5.get(i172);
                                            i172++;
                                            JSONObject jSONObject4 = (JSONObject) obj14;
                                            C5364k c5364k6 = C5364k.f21771a;
                                            int i18 = size4;
                                            String optString4 = jSONObject4.optString("postTitle");
                                            AbstractC5444k.m9027g(optString4, "optString(...)");
                                            String optString5 = jSONObject4.optString("alternativeTitles");
                                            AbstractC5444k.m9027g(optString5, "optString(...)");
                                            if (!C5364k.m8859r(c5379n24, optString4, optString5) || AbstractC5444k.m9023c(jSONObject4.optString("seriesType"), "NOVEL") || jSONObject4.optBoolean("isNovel")) {
                                                size4 = i18;
                                            } else {
                                                obj6 = obj14;
                                            }
                                        } else {
                                            obj6 = null;
                                        }
                                    }
                                    JSONObject jSONObject5 = (JSONObject) obj6;
                                    if (jSONObject5 != null) {
                                        return new C5359i2("Vortex Scans", "https://vortexscans.org/series/" + jSONObject5.getString("slug") + "#" + jSONObject5.getInt("id"), "vortex");
                                    }
                                }
                                return null;
                            case 3:
                                C5364k c5364k7 = C5364k.f21771a;
                                C5379n2 c5379n25 = c5379n2;
                                C6901l c6901l = new C6901l(C7047n.m12321c(C5364k.f21777g, C5364k.m8848g("https://demonicscans.org/search.php?manga=".concat(C5364k.m8847f(c5379n25.f21845b)))));
                                while (true) {
                                    if (c6901l.hasNext()) {
                                        obj7 = c6901l.next();
                                        C5364k c5364k8 = C5364k.f21771a;
                                        if (C5364k.m8859r(c5379n25, C5364k.m8846e((String) ((C1127I) ((C7045l) obj7).m12317a()).get(2)), "")) {
                                        }
                                    } else {
                                        obj7 = null;
                                    }
                                }
                                C7045l c7045l = (C7045l) obj7;
                                if (c7045l == null) {
                                    return null;
                                }
                                String uri = new URI("https://demonicscans.org").resolve(AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(1), "&amp;", "&", false)).toString();
                                AbstractC5444k.m9027g(uri, "toString(...)");
                                return new C5359i2("Manga Demon", uri, "demon");
                            case 4:
                                C5379n2 c5379n26 = c5379n2;
                                C5364k c5364k9 = C5364k.f21771a;
                                long currentTimeMillis = System.currentTimeMillis();
                                C0911j c0911j5 = C5364k.f21773c;
                                if (c0911j5 == null || currentTimeMillis - ((Number) c0911j5.f3268m).longValue() >= 600000) {
                                    JSONArray jSONArray = C5364k.m8850i("browse.json").getJSONObject("pageProps").getJSONArray("series");
                                    C6434f m6345m04 = AbstractC3487a.m6345m0(0, jSONArray.length());
                                    ArrayList arrayList6 = new ArrayList();
                                    C6433e it8 = m6345m04.iterator();
                                    while (it8.f25940o) {
                                        JSONObject optJSONObject5 = jSONArray.optJSONObject(it8.mo2221a());
                                        if (optJSONObject5 != null) {
                                            arrayList6.add(optJSONObject5);
                                        }
                                    }
                                    C5364k.f21773c = new C0911j(Long.valueOf(currentTimeMillis), arrayList6);
                                    list = arrayList6;
                                } else {
                                    list = (List) c0911j5.f3269n;
                                }
                                Iterator it9 = list.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        obj8 = it9.next();
                                        JSONObject jSONObject6 = (JSONObject) obj8;
                                        C5364k c5364k10 = C5364k.f21771a;
                                        String optString6 = jSONObject6.optString("title");
                                        AbstractC5444k.m9027g(optString6, "optString(...)");
                                        JSONArray optJSONArray5 = jSONObject6.optJSONArray("altTitles");
                                        String m2306R0 = optJSONArray5 != null ? AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray5.length()), "•", null, null, 0, null, new C5324a(optJSONArray5, 2), 30) : null;
                                        if (m2306R0 == null) {
                                            m2306R0 = "";
                                        }
                                        if (C5364k.m8859r(c5379n26, optString6, m2306R0)) {
                                        }
                                    } else {
                                        obj8 = null;
                                    }
                                }
                                JSONObject jSONObject7 = (JSONObject) obj8;
                                if (jSONObject7 == null) {
                                    return null;
                                }
                                return new C5359i2("Flame Comics", AbstractC10303E.m16467u(jSONObject7.getInt("series_id"), "https://flamecomics.xyz/series/"), "flame");
                            case 5:
                                C5364k c5364k11 = C5364k.f21771a;
                                C5379n2 c5379n27 = c5379n2;
                                Iterator it10 = c5379n27.f21853j.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        obj9 = it10.next();
                                        C0911j c0911j6 = (C0911j) obj9;
                                        String str13 = (String) c0911j6.f3268m;
                                        String str14 = (String) c0911j6.f3269n;
                                        if (!AbstractC7056w.m12384B0(str13, "Asura Scans", true) || !AbstractC7056w.m12391I0(str14, "https://api.asurascans.com/api/series/", false)) {
                                        }
                                    } else {
                                        obj9 = null;
                                    }
                                }
                                C0911j c0911j7 = (C0911j) obj9;
                                if (c0911j7 != null && (str6 = (String) c0911j7.f3269n) != null) {
                                    return new C5359i2("Asura Scans", str6, "asura");
                                }
                                JSONArray optJSONArray6 = new JSONObject(C5364k.m8848g("https://api.asurascans.com/api/series?offset=0&limit=20&search=".concat(C5364k.m8847f(c5379n27.f21845b)))).optJSONArray("data");
                                if (optJSONArray6 != null) {
                                    C6434f m6345m05 = AbstractC3487a.m6345m0(0, optJSONArray6.length());
                                    ArrayList arrayList7 = new ArrayList();
                                    C6433e it11 = m6345m05.iterator();
                                    while (it11.f25940o) {
                                        JSONObject optJSONObject6 = optJSONArray6.optJSONObject(it11.mo2221a());
                                        if (optJSONObject6 != null) {
                                            arrayList7.add(optJSONObject6);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < size5) {
                                            obj10 = arrayList7.get(i19);
                                            i19++;
                                            JSONObject jSONObject8 = (JSONObject) obj10;
                                            JSONArray optJSONArray7 = jSONObject8.optJSONArray("alt_titles");
                                            if (optJSONArray7 != null) {
                                                i112 = size5;
                                                str5 = AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray7.length()), "•", null, null, 0, null, new C5324a(optJSONArray7, 1), 30);
                                            } else {
                                                i112 = size5;
                                                str5 = null;
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            C5364k c5364k12 = C5364k.f21771a;
                                            String optString7 = jSONObject8.optString("title");
                                            AbstractC5444k.m9027g(optString7, "optString(...)");
                                            if (!C5364k.m8859r(c5379n27, optString7, str5)) {
                                                size5 = i112;
                                            }
                                        } else {
                                            obj10 = null;
                                        }
                                    }
                                    JSONObject jSONObject9 = (JSONObject) obj10;
                                    if (jSONObject9 != null) {
                                        return new C5359i2("Asura Scans", AbstractC5147m.m8427F("https://api.asurascans.com/api/series/", jSONObject9.getString("slug")), "asura");
                                    }
                                }
                                return null;
                            case 6:
                                C5364k c5364k13 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "Mangabat", "https://www.mangabats.com", "mangabat");
                            case 7:
                                C5364k c5364k14 = C5364k.f21771a;
                                return C5364k.m8842a(c5379n2, "MangaKakalot", "https://www.kakamanga.com", "mangakakalot");
                            default:
                                C5364k c5364k15 = C5364k.f21771a;
                                C5379n2 c5379n28 = c5379n2;
                                String str15 = c5379n28.f21845b;
                                StringBuilder sb = new StringBuilder();
                                int length = str15.length();
                                for (int i20 = 0; i20 < length; i20++) {
                                    char charAt = str15.charAt(i20);
                                    if (Character.isLetterOrDigit(charAt) || charAt == ' ') {
                                        sb.append(charAt);
                                    }
                                }
                                String m12332D1 = AbstractC7049p.m12332D1(50, AbstractC7049p.m12333E1(sb.toString()).toString());
                                if (m12332D1.length() != 0) {
                                    JSONObject optJSONObject7 = new JSONObject(C5364k.m8848g("https://api.mangak.io/titles/search?q=" + C5364k.m8847f(m12332D1) + "&page=1&limit=24")).optJSONObject("data");
                                    if (optJSONObject7 != null && (optJSONArray = optJSONObject7.optJSONArray("items")) != null) {
                                        C6434f m6345m06 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                        ArrayList arrayList8 = new ArrayList();
                                        C6433e it12 = m6345m06.iterator();
                                        while (it12.f25940o) {
                                            JSONObject optJSONObject8 = optJSONArray.optJSONObject(it12.mo2221a());
                                            if (optJSONObject8 != null) {
                                                arrayList8.add(optJSONObject8);
                                            }
                                        }
                                        int size6 = arrayList8.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size6) {
                                                obj11 = arrayList8.get(i21);
                                                i21 += i132;
                                                JSONObject jSONObject10 = (JSONObject) obj11;
                                                JSONArray optJSONArray8 = jSONObject10.optJSONArray("alt_names");
                                                if (optJSONArray8 != null) {
                                                    C6434f m6345m07 = AbstractC3487a.m6345m0(i122, optJSONArray8.length());
                                                    ArrayList arrayList9 = new ArrayList();
                                                    C6433e it13 = m6345m07.iterator();
                                                    while (it13.f25940o) {
                                                        JSONObject optJSONObject9 = optJSONArray8.optJSONObject(it13.mo2221a());
                                                        if (optJSONObject9 != null) {
                                                            arrayList9.add(optJSONObject9);
                                                        }
                                                    }
                                                    str7 = AbstractC1147p.m2306R0(arrayList9, "•", null, null, 0, null, new C3906j3(20), 30);
                                                } else {
                                                    str7 = null;
                                                }
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                if (!jSONObject10.optBoolean("is_adult")) {
                                                    C5364k c5364k16 = C5364k.f21771a;
                                                    String optString8 = jSONObject10.optString("name");
                                                    AbstractC5444k.m9027g(optString8, "optString(...)");
                                                    if (C5364k.m8859r(c5379n28, optString8, str7)) {
                                                    }
                                                }
                                                i122 = 0;
                                                i132 = 1;
                                            } else {
                                                obj11 = null;
                                            }
                                        }
                                        JSONObject jSONObject11 = (JSONObject) obj11;
                                        if (jSONObject11 != null) {
                                            String optString9 = jSONObject11.optString("url");
                                            AbstractC5444k.m9025e(optString9);
                                            if (!AbstractC7049p.m12371t1(optString9, '/')) {
                                                optString9 = null;
                                            }
                                            if (optString9 != null) {
                                                return new C5359i2("MangaK", AbstractC5147m.m8444o("https://mangak.io", optString9, "#", jSONObject11.getString("id")), "mangak");
                                            }
                                        }
                                    }
                                }
                                return null;
                        }
                    }
                }));
            }
            C1326d m7898t = AbstractC4759u.m7898t(m7859A);
            this.f21718q = 1;
            obj = AbstractC7635F.m13225f(m7898t, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return AbstractC1147p.m2297I0((Iterable) obj);
    }
}

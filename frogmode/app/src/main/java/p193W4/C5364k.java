package p193W4;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p013B4.C0340b;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1127I;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p150R4.C3906j3;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p304j$.time.Instant;
import p304j$.util.concurrent.ConcurrentHashMap;
import p375q7.C10730h;
import p449z7.AbstractC12477K;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: W4.k */
/* loaded from: classes3.dex */
public final class C5364k {

    /* renamed from: b */
    public static volatile String f21772b;

    /* renamed from: c */
    public static volatile C0911j f21773c;

    /* renamed from: f */
    public static final C12470D f21776f;

    /* renamed from: g */
    public static final C7047n f21777g;

    /* renamed from: h */
    public static final C7047n f21778h;

    /* renamed from: i */
    public static final C7047n f21779i;

    /* renamed from: j */
    public static final C7047n f21780j;

    /* renamed from: a */
    public static final C5364k f21771a = new C5364k();

    /* renamed from: d */
    public static final C10730h f21774d = new C10730h(5);

    /* renamed from: e */
    public static final ConcurrentHashMap f21775e = new ConcurrentHashMap();

    static {
        C12469C c12469c = new C12469C();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c12469c.m19706b(5L, timeUnit);
        c12469c.m19708d(7L, timeUnit);
        c12469c.m19705a(9L, timeUnit);
        f21776f = new C12470D(c12469c);
        EnumC7048o enumC7048o = EnumC7048o.f28391p;
        f21777g = new C7047n("<a\\s+href=\"([^\"]+)\"[^>]*>.*?<div class=\"[^\"]*seach-right[^\"]*\"[^>]*>\\s*<div>([^<]+)</div>", enumC7048o);
        f21778h = new C7047n("<a[^>]*href=\"([^\"]+)\"[^>]*class=\"chplinks\"[^>]*>(.*?)</a>", enumC7048o);
        f21779i = new C7047n("<img[^>]*class=\"imgholder\"[^>]*src=\"(https:[^\"]+)\"", enumC7048o);
        f21780j = new C7047n("<[^>]+>");
    }

    /* renamed from: a */
    public static final C5359i2 m8842a(C5379n2 c5379n2, String str, String str2, String str3) {
        JSONArray optJSONArray;
        Iterator it = AbstractC1147p.m2295G0(AbstractC1148q.m2345h0(c5379n2.f21845b, c5379n2.f21846c)).iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            Pattern compile = Pattern.compile("[^a-z0-9]+");
            AbstractC5444k.m9027g(compile, "compile(...)");
            String replaceAll = compile.matcher(lowerCase).replaceAll("-");
            AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
            String m12334F1 = AbstractC7049p.m12334F1(replaceAll, '-');
            if (m12334F1.length() != 0) {
                JSONObject jSONObject = new JSONObject(m8848g(str2 + "/api/manga/" + m12334F1 + "/chapters?limit=1"));
                if (jSONObject.optBoolean("success")) {
                    JSONObject optJSONObject = jSONObject.optJSONObject("data");
                    if (((optJSONObject == null || (optJSONArray = optJSONObject.optJSONArray("chapters")) == null) ? 0 : optJSONArray.length()) > 0) {
                        return new C5359i2(str, AbstractC5147m.m8428G(str2, "/manga/", m12334F1), str3);
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6 A[Catch: all -> 0x00fe, TryCatch #0 {all -> 0x00fe, blocks: (B:3:0x0002, B:5:0x000c, B:7:0x0018, B:11:0x002a, B:15:0x0033, B:17:0x0056, B:19:0x005c, B:21:0x0064, B:23:0x006c, B:25:0x007b, B:27:0x0083, B:30:0x008e, B:32:0x00a6, B:33:0x00ba, B:35:0x00c0, B:38:0x00db, B:43:0x00df, B:45:0x00e5, B:47:0x00f9), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0109  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m8843b(String str) {
        Object m7903z;
        long nanoTime;
        ConcurrentHashMap concurrentHashMap;
        JSONObject jSONObject;
        int i8;
        boolean z8;
        JSONObject optJSONObject;
        try {
            nanoTime = System.nanoTime() / 1000000;
            concurrentHashMap = f21775e;
            C0911j c0911j = (C0911j) concurrentHashMap.get(str);
            jSONObject = null;
            if (c0911j != null) {
                if (nanoTime - ((Number) c0911j.f3268m).longValue() >= 1800000) {
                    c0911j = null;
                }
                if (c0911j != null) {
                    return ((Boolean) c0911j.f3269n).booleanValue();
                }
            }
            JSONArray optJSONArray = new JSONObject(m8849h("https://api.mangadex.org/chapter?limit=1&manga=" + str + "&translatedLanguage%5B%5D=en&includeExternalUrl=0&includeEmptyPages=0&includeFutureUpdates=0")).optJSONArray("data");
            i8 = 0;
            if (optJSONArray != null && (optJSONObject = optJSONArray.optJSONObject(0)) != null) {
                jSONObject = optJSONObject.optJSONObject("attributes");
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (jSONObject != null && jSONObject.optInt("pages") > 0) {
            String optString = jSONObject.optString("externalUrl");
            AbstractC5444k.m9025e(optString);
            if ((AbstractC7049p.m12354c1(optString) || optString.equals("null")) && !jSONObject.optBoolean("isUnavailable")) {
                z8 = true;
                concurrentHashMap.put(str, new C0911j(Long.valueOf(nanoTime), Boolean.valueOf(z8)));
                if (concurrentHashMap.size() > 256) {
                    Set entrySet = concurrentHashMap.entrySet();
                    AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : entrySet) {
                        if (nanoTime - ((Number) ((C0911j) ((Map.Entry) obj).getValue()).f3268m).longValue() >= 1800000) {
                            arrayList.add(obj);
                        }
                    }
                    int size = arrayList.size();
                    while (i8 < size) {
                        Object obj2 = arrayList.get(i8);
                        i8++;
                        Map.Entry entry = (Map.Entry) obj2;
                        concurrentHashMap.remove(entry.getKey(), entry.getValue());
                    }
                }
                m7903z = Boolean.valueOf(z8);
                Object obj3 = Boolean.FALSE;
                if (m7903z instanceof C0913l) {
                    m7903z = obj3;
                }
                return ((Boolean) m7903z).booleanValue();
            }
        }
        z8 = false;
        concurrentHashMap.put(str, new C0911j(Long.valueOf(nanoTime), Boolean.valueOf(z8)));
        if (concurrentHashMap.size() > 256) {
        }
        m7903z = Boolean.valueOf(z8);
        Object obj32 = Boolean.FALSE;
        if (m7903z instanceof C0913l) {
        }
        return ((Boolean) m7903z).booleanValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:11|(4:13|(2:14|(2:16|(1:18)(1:102))(2:103|104))|19|(29:21|22|(1:24)(1:101)|25|(2:26|(2:28|(1:30)(1:98))(2:99|100))|31|(1:97)(1:35)|(1:37)|38|(1:40)|(1:42)(1:96)|(1:44)(1:95)|45|(1:47)(1:94)|48|(5:51|(1:66)(1:59)|(3:61|62|63)(1:65)|64|49)|67|68|(3:70|(1:72)|73)(1:93)|74|75|76|(1:78)|79|(1:81)(1:89)|82|(1:84)(1:88)|85|86))|105|22|(0)(0)|25|(3:26|(0)(0)|98)|31|(1:33)|97|(0)|38|(0)|(0)(0)|(0)(0)|45|(0)(0)|48|(1:49)|67|68|(0)(0)|74|75|76|(0)|79|(0)(0)|82|(0)(0)|85|86) */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0164, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0165, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.lang.Object] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C5379n2 m8844c(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String str;
        C6897h c6897h;
        Object obj;
        String optString;
        C6433e it;
        Double m12381w0;
        int i8;
        Object m7903z;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        JSONObject optJSONObject4;
        JSONObject optJSONObject5;
        String str2;
        String optString2 = jSONObject.optString("id");
        if (AbstractC7049p.m12354c1(optString2)) {
            optString2 = null;
        }
        if (optString2 != null && (optJSONObject = jSONObject.optJSONObject("attributes")) != null) {
            List m8855n = m8855n(optJSONObject.optJSONObject("title"));
            List m8853l = m8853l(optJSONObject.optJSONArray("altTitles"));
            String m8854m = m8854m(optJSONObject.optJSONObject("title"), "en");
            if (m8854m != null || (m8854m = (String) AbstractC1147p.m2301M0(m8855n)) != null) {
                String str3 = m8854m;
                String m8854m2 = m8854m(optJSONObject.optJSONObject("title"), "ja-ro");
                if (m8854m2 == null) {
                    Iterator it2 = m8853l.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            str2 = 0;
                            break;
                        }
                        str2 = it2.next();
                        if (!AbstractC5444k.m9023c((String) str2, str3)) {
                            break;
                        }
                    }
                    m8854m2 = str2;
                    if (m8854m2 == null) {
                        str = "";
                        JSONArray optJSONArray = jSONObject.optJSONArray("relationships");
                        c6897h = new C6897h(AbstractC6904o.m12211x0(AbstractC1147p.m2292D0(AbstractC3487a.m6345m0(0, optJSONArray == null ? optJSONArray.length() : 0)), new C5324a(optJSONArray, 0)));
                        while (true) {
                            if (c6897h.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = c6897h.next();
                            if (AbstractC5444k.m9023c(((JSONObject) obj).optString("type"), "cover_art")) {
                                break;
                            }
                        }
                        JSONObject jSONObject2 = (JSONObject) obj;
                        optString = (jSONObject2 != null || (optJSONObject5 = jSONObject2.optJSONObject("attributes")) == null) ? null : optJSONObject5.optString("fileName");
                        if (optString == null) {
                            optString = "";
                        }
                        if (AbstractC7049p.m12354c1(optString)) {
                            optString = null;
                        }
                        String m8445p = optString == null ? AbstractC5147m.m8445p("https://uploads.mangadex.org/covers/", optString2, "/", optString, ".512.jpg") : null;
                        String str4 = m8445p != null ? "" : m8445p;
                        JSONArray optJSONArray2 = optJSONObject.optJSONArray("tags");
                        C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2 == null ? optJSONArray2.length() : 0);
                        ArrayList arrayList = new ArrayList();
                        it = m6345m0.iterator();
                        while (it.f25940o) {
                            String m8854m3 = (optJSONArray2 == null || (optJSONObject2 = optJSONArray2.optJSONObject(it.mo2221a())) == null || (optJSONObject3 = optJSONObject2.optJSONObject("attributes")) == null || (optJSONObject4 = optJSONObject3.optJSONObject("name")) == null) ? null : m8854m(optJSONObject4, "en");
                            if (m8854m3 != null) {
                                arrayList.add(m8854m3);
                            }
                        }
                        String optString3 = optJSONObject.optString("lastChapter");
                        AbstractC5444k.m9027g(optString3, "optString(...)");
                        m12381w0 = AbstractC7055v.m12381w0(optString3);
                        if (m12381w0 == null) {
                            int doubleValue = (int) m12381w0.doubleValue();
                            i8 = doubleValue >= 1 ? doubleValue : 1;
                        } else {
                            i8 = 1;
                        }
                        m7903z = Long.valueOf(Instant.parse(optJSONObject.optString("updatedAt")).getEpochSecond());
                        if (m7903z instanceof C0913l) {
                            m7903z = 0L;
                        }
                        long longValue = ((Number) m7903z).longValue();
                        int i9 = (int) ((-("mangadex:".concat(optString2).hashCode() & 2147483647L)) - 1);
                        String m8854m4 = m8854m(optJSONObject.optJSONObject("description"), "en");
                        String str5 = m8854m4 != null ? "" : m8854m4;
                        List m7871M = AbstractC4759u.m7871M(new C0911j("MangaDex", "https://mangadex.org/title/".concat(optString2)));
                        int optInt = optJSONObject.optInt("year");
                        return new C5379n2(i9, str3, str, str4, "", str5, arrayList, 0, i8, m7871M, longValue, str4, optInt >= 0 ? 0 : optInt, null, 8192);
                    }
                }
                str = m8854m2;
                JSONArray optJSONArray3 = jSONObject.optJSONArray("relationships");
                c6897h = new C6897h(AbstractC6904o.m12211x0(AbstractC1147p.m2292D0(AbstractC3487a.m6345m0(0, optJSONArray3 == null ? optJSONArray3.length() : 0)), new C5324a(optJSONArray3, 0)));
                while (true) {
                    if (c6897h.hasNext()) {
                    }
                }
                JSONObject jSONObject22 = (JSONObject) obj;
                if (jSONObject22 != null) {
                }
                if (optString == null) {
                }
                if (AbstractC7049p.m12354c1(optString)) {
                }
                if (optString == null) {
                }
                if (m8445p != null) {
                }
                JSONArray optJSONArray22 = optJSONObject.optJSONArray("tags");
                C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray22 == null ? optJSONArray22.length() : 0);
                ArrayList arrayList2 = new ArrayList();
                it = m6345m02.iterator();
                while (it.f25940o) {
                }
                String optString32 = optJSONObject.optString("lastChapter");
                AbstractC5444k.m9027g(optString32, "optString(...)");
                m12381w0 = AbstractC7055v.m12381w0(optString32);
                if (m12381w0 == null) {
                }
                m7903z = Long.valueOf(Instant.parse(optJSONObject.optString("updatedAt")).getEpochSecond());
                if (m7903z instanceof C0913l) {
                }
                long longValue2 = ((Number) m7903z).longValue();
                int i92 = (int) ((-("mangadex:".concat(optString2).hashCode() & 2147483647L)) - 1);
                String m8854m42 = m8854m(optJSONObject.optJSONObject("description"), "en");
                if (m8854m42 != null) {
                }
                List m7871M2 = AbstractC4759u.m7871M(new C0911j("MangaDex", "https://mangadex.org/title/".concat(optString2)));
                int optInt2 = optJSONObject.optInt("year");
                return new C5379n2(i92, str3, str, str4, "", str5, arrayList2, 0, i8, m7871M2, longValue2, str4, optInt2 >= 0 ? 0 : optInt2, null, 8192);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x023c A[SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m8845d(String str) {
        String str2;
        String str3;
        int i8;
        Object m7903z;
        C5379n2 c5379n2;
        String str4;
        JSONObject optJSONObject;
        String str5 = str;
        String str6 = "new";
        if (!str5.equals("new") && !str5.equals("latest")) {
            throw new IllegalStateException("Unsupported Asura home order");
        }
        int i9 = 1;
        JSONArray optJSONArray = new JSONObject(m8848g("https://api.asurascans.com/api/series?offset=0&limit=" + (str5.equals("new") ? 50 : AbstractC3487a.m6301E(18, 1, 50)) + "&sort=" + str5)).optJSONArray("data");
        if (optJSONArray == null) {
            return C1157z.f3959m;
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            JSONObject optJSONObject2 = optJSONArray.optJSONObject(it.mo2221a());
            if (optJSONObject2 != null) {
                arrayList.add(optJSONObject2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            JSONObject jSONObject = (JSONObject) arrayList.get(i10);
            int optInt = jSONObject.optInt("chapter_count");
            if (optInt > 0) {
                int optInt2 = jSONObject.optInt("id");
                Integer valueOf = Integer.valueOf(optInt2);
                if (optInt2 <= 0) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    int intValue = valueOf.intValue();
                    String optString = jSONObject.optString("slug");
                    if (AbstractC7049p.m12354c1(optString)) {
                        optString = null;
                    }
                    if (optString != null) {
                        String optString2 = jSONObject.optString("title");
                        AbstractC5444k.m9027g(optString2, "optString(...)");
                        String obj = AbstractC7049p.m12333E1(optString2).toString();
                        if (AbstractC7049p.m12354c1(obj)) {
                            obj = null;
                        }
                        if (obj != null) {
                            String optString3 = jSONObject.optString("cover");
                            if (!m8852k(optString3)) {
                                optString3 = null;
                            }
                            String str7 = optString3 == null ? "" : optString3;
                            JSONArray optJSONArray2 = jSONObject.optJSONArray("alt_titles");
                            JSONArray optJSONArray3 = jSONObject.optJSONArray("genres");
                            String optString4 = jSONObject.optString(str5.equals(str6) ? "created_at" : "updated_at");
                            str2 = str6;
                            int i12 = (int) ((-(("asura:" + intValue).hashCode() & 2147483647L)) - 1);
                            C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray2 != null ? optJSONArray2.length() : 0);
                            ArrayList arrayList3 = new ArrayList();
                            C6433e it2 = m6345m02.iterator();
                            while (it2.f25940o) {
                                String optString5 = optJSONArray2 != null ? optJSONArray2.optString(it2.mo2221a()) : null;
                                if (optString5 != null) {
                                    arrayList3.add(optString5);
                                }
                            }
                            String str8 = (String) AbstractC1147p.m2301M0(arrayList3);
                            String str9 = str8 != null ? str8 : "";
                            String optString6 = jSONObject.optString("description");
                            AbstractC5444k.m9027g(optString6, "optString(...)");
                            C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray3 != null ? optJSONArray3.length() : 0);
                            ArrayList arrayList4 = new ArrayList();
                            C6433e it3 = m6345m03.iterator();
                            while (it3.f25940o) {
                                int mo2221a = it3.mo2221a();
                                if (optJSONArray3 == null || (optJSONObject = optJSONArray3.optJSONObject(mo2221a)) == null || (str4 = optJSONObject.optString("name")) == null || AbstractC7049p.m12354c1(str4)) {
                                    str4 = null;
                                }
                                if (str4 != null) {
                                    arrayList4.add(str4);
                                }
                            }
                            double optDouble = jSONObject.optDouble("rating");
                            Double valueOf2 = Double.valueOf(optDouble);
                            if (optDouble <= 0.0d) {
                                valueOf2 = null;
                            }
                            if (valueOf2 != null) {
                                str3 = optString6;
                                i8 = AbstractC3487a.m6301E((int) (valueOf2.doubleValue() * 10), 1, 100);
                            } else {
                                str3 = optString6;
                                i8 = 0;
                            }
                            List m7871M = AbstractC4759u.m7871M(new C0911j("Asura Scans", "https://api.asurascans.com/api/series/".concat(optString)));
                            try {
                                m7903z = Long.valueOf(Instant.parse(optString4).getEpochSecond());
                            } catch (Throwable th) {
                                m7903z = AbstractC4759u.m7903z(th);
                            }
                            if (m7903z instanceof C0913l) {
                                m7903z = 0L;
                            }
                            long longValue = ((Number) m7903z).longValue();
                            int optInt3 = jSONObject.optInt("year");
                            String str10 = str7;
                            c5379n2 = new C5379n2(i12, obj, str9, str10, "", str3, arrayList4, i8, optInt, m7871M, longValue, str10, optInt3 < 0 ? 0 : optInt3, null, 8192);
                            if (c5379n2 == null) {
                                arrayList2.add(c5379n2);
                            }
                            str5 = str;
                            str6 = str2;
                            i10 = i11;
                            i9 = 1;
                        }
                    }
                }
            }
            str2 = str6;
            c5379n2 = null;
            if (c5379n2 == null) {
            }
            str5 = str;
            str6 = str2;
            i10 = i11;
            i9 = 1;
        }
        return AbstractC1147p.m2326l1(arrayList2, AbstractC3487a.m6301E(18, i9, 50));
    }

    /* renamed from: e */
    public static String m8846e(String str) {
        String m12327g = f21780j.m12327g(str, " ");
        Pattern compile = Pattern.compile("\\s+");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(m12327g).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        return AbstractC7049p.m12333E1(replaceAll).toString();
    }

    /* renamed from: f */
    public static String m8847f(String str) {
        String encode = URLEncoder.encode(str, "UTF-8");
        AbstractC5444k.m9027g(encode, "encode(...)");
        return encode;
    }

    /* renamed from: g */
    public static String m8848g(String str) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Chrome/119.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "application/json, text/html, */*");
        C12476J m2010f = f21776f.m19710b(c12472f.m19712b()).m2010f();
        try {
            if (m2010f.m19739e()) {
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                if (abstractC12477K == null) {
                    throw new IllegalStateException("Empty source response");
                }
                String m19744m = abstractC12477K.m19744m();
                m2010f.close();
                return m19744m;
            }
            throw new IllegalStateException((((C12505z) m2010f.f52600m.f5254b).f52735d + " returned HTTP " + m2010f.f52603p).toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(m2010f, th);
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public static String m8849h(String str) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "FrogMode/1.0.11 (Android; +https://frogmode.to)");
        c12472f.m19715e("Accept", "application/json");
        C12476J m2010f = f21776f.m19710b(c12472f.m19712b()).m2010f();
        try {
            if (!m2010f.m19739e()) {
                throw new IllegalStateException(("MangaDex returned HTTP " + m2010f.f52603p).toString());
            }
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            if (abstractC12477K == null) {
                throw new IllegalStateException("MangaDex sent an empty response");
            }
            String m19744m = abstractC12477K.m19744m();
            m2010f.close();
            return m19744m;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(m2010f, th);
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public static JSONObject m8850i(String str) {
        try {
            return m8851j(str);
        } catch (Exception e3) {
            String message = e3.getMessage();
            if (message == null || !AbstractC7049p.m12340O0(message, "HTTP 404", false)) {
                throw e3;
            }
            f21772b = null;
            return m8851j(str);
        }
    }

    /* renamed from: j */
    public static final JSONObject m8851j(String str) {
        String str2 = f21772b;
        if (str2 == null) {
            Pattern compile = Pattern.compile("\"buildId\":\"([^\"]+)\"");
            AbstractC5444k.m9027g(compile, "compile(...)");
            String m8848g = m8848g("https://flamecomics.xyz");
            Matcher matcher = compile.matcher(m8848g);
            AbstractC5444k.m9027g(matcher, "matcher(...)");
            C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, m8848g);
            if (m6403k == null || (str2 = (String) ((C1127I) m6403k.m12317a()).get(1)) == null) {
                str2 = null;
            } else {
                f21772b = str2;
            }
            if (str2 == null) {
                throw new IllegalStateException("Flame build id unavailable");
            }
        }
        return new JSONObject(m8848g("https://flamecomics.xyz/_next/data/" + str2 + "/" + str));
    }

    /* renamed from: k */
    public static boolean m8852k(String str) {
        return AbstractC7056w.m12391I0(str, "https://", false) && str.length() < 2048;
    }

    /* renamed from: l */
    public static List m8853l(JSONArray jSONArray) {
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray != null ? jSONArray.length() : 0);
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            AbstractC1154w.m2361v0(arrayList, m8855n(jSONArray != null ? jSONArray.optJSONObject(it.mo2221a()) : null));
        }
        return AbstractC1147p.m2295G0(arrayList);
    }

    /* renamed from: m */
    public static String m8854m(JSONObject jSONObject, String str) {
        String optString;
        if (jSONObject == null || (optString = jSONObject.optString(str)) == null || AbstractC7049p.m12354c1(optString) || optString.equals("null")) {
            return null;
        }
        return optString;
    }

    /* renamed from: n */
    public static List m8855n(JSONObject jSONObject) {
        Iterator<String> keys;
        List m12199B0 = (jSONObject == null || (keys = jSONObject.keys()) == null) ? null : AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(AbstractC6904o.m12202o0(keys), new C5328b(jSONObject, 0)), new C0340b(22)));
        return m12199B0 == null ? C1157z.f3959m : m12199B0;
    }

    /* renamed from: o */
    public static final List m8856o(String str, String str2) {
        ArrayList arrayList;
        String str3;
        String concat = str2.concat("\\s*=\\s*\\[([^]]+)]");
        AbstractC5444k.m9028h(concat, "pattern");
        Pattern compile = Pattern.compile(concat);
        AbstractC5444k.m9027g(compile, "compile(...)");
        Matcher matcher = compile.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
        if (m6403k == null || (str3 = (String) ((C1127I) m6403k.m12317a()).get(1)) == null) {
            arrayList = null;
        } else {
            List m12369r1 = AbstractC7049p.m12369r1(str3, new char[]{','}, 0, 6);
            arrayList = new ArrayList(AbstractC1149r.m2354q0(m12369r1, 10));
            Iterator it = m12369r1.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC7049p.m12336H1(AbstractC7056w.m12388F0(AbstractC7049p.m12334F1(AbstractC7049p.m12333E1((String) it.next()).toString(), '\"'), "\\/", "/", false), '/'));
            }
        }
        return arrayList == null ? C1157z.f3959m : arrayList;
    }

    /* renamed from: p */
    public static C5414x m8857p(C5411w c5411w) {
        String str;
        AbstractC5444k.m9028h(c5411w, "chapter");
        JSONObject jSONObject = new JSONObject(m8849h(c5411w.f22018b));
        String optString = jSONObject.optString("baseUrl");
        AbstractC5444k.m9027g(optString, "optString(...)");
        String m12336H1 = AbstractC7049p.m12336H1(optString, '/');
        JSONObject optJSONObject = jSONObject.optJSONObject("chapter");
        if (optJSONObject == null) {
            return new C5414x(3, (List) null);
        }
        String optString2 = optJSONObject.optString("hash");
        if (AbstractC7056w.m12391I0(m12336H1, "https://", false)) {
            AbstractC5444k.m9025e(optString2);
            if (!AbstractC7049p.m12354c1(optString2)) {
                JSONArray optJSONArray = optJSONObject.optJSONArray("data");
                JSONArray optJSONArray2 = optJSONObject.optJSONArray("dataSaver");
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int max = Math.max(optJSONArray != null ? optJSONArray.length() : 0, optJSONArray2 != null ? optJSONArray2.length() : 0);
                for (int i8 = 0; i8 < max; i8++) {
                    String m8858q = m8858q(m12336H1, optString2, optJSONArray, i8, "data");
                    String m8858q2 = m8858q(m12336H1, optString2, optJSONArray2, i8, "data-saver");
                    if (m8858q != null) {
                        str = m8858q;
                    } else if (m8858q2 != null) {
                        str = m8858q2;
                    }
                    if (m8858q != null && m8858q2 != null) {
                        linkedHashMap.put(Integer.valueOf(arrayList.size()), m8858q2);
                    }
                    arrayList.add(str);
                }
                return new C5414x(arrayList, linkedHashMap);
            }
        }
        return new C5414x(3, (List) null);
    }

    /* renamed from: q */
    public static final String m8858q(String str, String str2, JSONArray jSONArray, int i8, String str3) {
        String optString;
        if (jSONArray != null && (optString = jSONArray.optString(i8)) != null) {
            if (AbstractC7049p.m12354c1(optString)) {
                optString = null;
            }
            if (optString != null) {
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC7049p.m12369r1(optString, new char[]{'/'}, 0, 6), "/", null, null, 0, null, new C3906j3(23), 30);
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("/");
                sb.append(str3);
                sb.append("/");
                sb.append(str2);
                String m8448s = AbstractC5147m.m8448s(sb, "/", m2306R0);
                if (m8448s != null && m8852k(m8448s)) {
                    return m8448s;
                }
            }
        }
        return null;
    }

    /* renamed from: r */
    public static boolean m8859r(C5379n2 c5379n2, String str, String str2) {
        List m2345h0 = AbstractC1148q.m2345h0(c5379n2.f21845b, c5379n2.f21846c);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
        Iterator it = m2345h0.iterator();
        while (it.hasNext()) {
            arrayList.add(m8860s((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(str), AbstractC7049p.m12369r1(str2, new char[]{8226, ',', ';'}, 0, 6));
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2317c1, 10));
        int size2 = m2317c1.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = m2317c1.get(i9);
            i9++;
            arrayList3.add(m8860s((String) obj2));
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj3 = arrayList3.get(i10);
            i10++;
            if (!AbstractC7049p.m12354c1((String) obj3)) {
                arrayList4.add(obj3);
            }
        }
        if (!arrayList4.isEmpty()) {
            int size4 = arrayList4.size();
            int i11 = 0;
            while (i11 < size4) {
                Object obj4 = arrayList4.get(i11);
                i11++;
                String str3 = (String) obj4;
                if (!arrayList2.isEmpty()) {
                    int size5 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size5) {
                        Object obj5 = arrayList2.get(i12);
                        i12++;
                        if (AbstractC5444k.m9023c((String) obj5, str3)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: s */
    public static String m8860s(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        Pattern compile = Pattern.compile("[^a-z0-9]");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(lowerCase).replaceAll("");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0339 A[SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m8861t() {
        ArrayList arrayList;
        int i8;
        int i9;
        C5379n2 c5379n2;
        Object next;
        Object m7903z;
        Object m7903z2;
        long j8;
        int i10;
        int i11;
        int i12;
        long j9;
        String optString;
        Object m7903z3;
        String str;
        JSONObject optJSONObject;
        ArrayList arrayList2;
        JSONArray optJSONArray = new JSONObject(m8848g("https://api.vortexscans.org/api/query?perPage=" + AbstractC3487a.m6301E(18, 1, 50) + "&searchTerm=&page=1")).optJSONArray("posts");
        if (optJSONArray == null) {
            return C1157z.f3959m;
        }
        int i13 = 0;
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
        ArrayList arrayList3 = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            JSONObject optJSONObject2 = optJSONArray.optJSONObject(it.mo2221a());
            if (optJSONObject2 != null) {
                arrayList3.add(optJSONObject2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i14 = 0;
        while (i14 < size) {
            int i15 = i14 + 1;
            JSONObject jSONObject = (JSONObject) arrayList3.get(i14);
            if (!AbstractC5444k.m9023c(jSONObject.optString("seriesType"), "NOVEL") && !jSONObject.optBoolean("isNovel")) {
                int optInt = jSONObject.optInt("id");
                Integer valueOf = Integer.valueOf(optInt);
                if (optInt <= 0) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    int intValue = valueOf.intValue();
                    String optString2 = jSONObject.optString("slug");
                    String str2 = !AbstractC7049p.m12354c1(optString2) ? optString2 : null;
                    if (str2 != null) {
                        String optString3 = jSONObject.optString("postTitle");
                        AbstractC5444k.m9027g(optString3, "optString(...)");
                        String obj = AbstractC7049p.m12333E1(optString3).toString();
                        String str3 = !AbstractC7049p.m12354c1(obj) ? obj : null;
                        if (str3 != null) {
                            JSONArray optJSONArray2 = jSONObject.optJSONArray("chapters");
                            C6434f m6345m02 = AbstractC3487a.m6345m0(i13, optJSONArray2 != null ? optJSONArray2.length() : 0);
                            ArrayList arrayList5 = new ArrayList();
                            C6433e it2 = m6345m02.iterator();
                            while (it2.f25940o) {
                                JSONObject optJSONObject3 = optJSONArray2 != null ? optJSONArray2.optJSONObject(it2.mo2221a()) : null;
                                if (optJSONObject3 != null) {
                                    arrayList5.add(optJSONObject3);
                                }
                            }
                            ArrayList arrayList6 = new ArrayList();
                            int size2 = arrayList5.size();
                            int i16 = 0;
                            while (i16 < size2) {
                                Object obj2 = arrayList5.get(i16);
                                i16++;
                                JSONObject jSONObject2 = (JSONObject) obj2;
                                if (jSONObject2.optBoolean("isLocked")) {
                                    arrayList2 = arrayList3;
                                } else {
                                    arrayList2 = arrayList3;
                                    if (jSONObject2.optBoolean("isAccessible", true)) {
                                        arrayList6.add(obj2);
                                    }
                                }
                                arrayList3 = arrayList2;
                            }
                            arrayList = arrayList3;
                            Iterator it3 = arrayList6.iterator();
                            long j10 = 0;
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (it3.hasNext()) {
                                    try {
                                        m7903z = Long.valueOf(Instant.parse(((JSONObject) next).optString("createdAt")).getEpochSecond());
                                    } catch (Throwable th) {
                                        m7903z = AbstractC4759u.m7903z(th);
                                    }
                                    if (m7903z instanceof C0913l) {
                                        m7903z = 0L;
                                    }
                                    long longValue = ((Number) m7903z).longValue();
                                    while (true) {
                                        Object next2 = it3.next();
                                        try {
                                            m7903z2 = Long.valueOf(Instant.parse(((JSONObject) next2).optString("createdAt")).getEpochSecond());
                                        } catch (Throwable th2) {
                                            m7903z2 = AbstractC4759u.m7903z(th2);
                                        }
                                        Object valueOf2 = Long.valueOf(j10);
                                        j8 = j10;
                                        if (m7903z2 instanceof C0913l) {
                                            m7903z2 = valueOf2;
                                        }
                                        long longValue2 = ((Number) m7903z2).longValue();
                                        if (longValue < longValue2) {
                                            next = next2;
                                            longValue = longValue2;
                                        }
                                        if (!it3.hasNext()) {
                                            break;
                                        }
                                        j10 = j8;
                                        size = size;
                                    }
                                } else {
                                    j8 = 0;
                                }
                            } else {
                                j8 = 0;
                                next = null;
                            }
                            JSONObject jSONObject3 = (JSONObject) next;
                            JSONArray optJSONArray3 = jSONObject.optJSONArray("genres");
                            JSONArray optJSONArray4 = jSONObject.optJSONArray("alternativeTitles");
                            String optString4 = jSONObject.optString("featuredImage");
                            if (!m8852k(optString4)) {
                                optString4 = null;
                            }
                            String str4 = optString4 == null ? "" : optString4;
                            int i17 = (int) ((-(("vortex:" + intValue).hashCode() & 2147483647L)) - 1);
                            C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray4 != null ? optJSONArray4.length() : 0);
                            ArrayList arrayList7 = new ArrayList();
                            C6433e it4 = m6345m03.iterator();
                            i8 = size;
                            while (it4.f25940o) {
                                String optString5 = optJSONArray4 != null ? optJSONArray4.optString(it4.mo2221a()) : null;
                                if (optString5 != null) {
                                    arrayList7.add(optString5);
                                }
                            }
                            String str5 = (String) AbstractC1147p.m2301M0(arrayList7);
                            String str6 = str5 != null ? str5 : "";
                            String optString6 = jSONObject.optString("description");
                            AbstractC5444k.m9027g(optString6, "optString(...)");
                            C6434f m6345m04 = AbstractC3487a.m6345m0(0, optJSONArray3 != null ? optJSONArray3.length() : 0);
                            ArrayList arrayList8 = new ArrayList();
                            C6433e it5 = m6345m04.iterator();
                            while (it5.f25940o) {
                                int mo2221a = it5.mo2221a();
                                if (optJSONArray3 == null || (optJSONObject = optJSONArray3.optJSONObject(mo2221a)) == null || (str = optJSONObject.optString("name")) == null || AbstractC7049p.m12354c1(str)) {
                                    str = null;
                                }
                                if (str != null) {
                                    arrayList8.add(str);
                                }
                            }
                            double optDouble = jSONObject.optDouble("averageRating");
                            Double valueOf3 = optDouble > 0.0d ? Double.valueOf(optDouble) : null;
                            if (valueOf3 != null) {
                                i9 = i15;
                                i10 = AbstractC3487a.m6301E((int) (10 * valueOf3.doubleValue()), 1, 100);
                            } else {
                                i9 = i15;
                                i10 = 0;
                            }
                            if (jSONObject3 != null) {
                                i11 = intValue;
                                int optDouble2 = (int) jSONObject3.optDouble("number");
                                if (optDouble2 < 1) {
                                    optDouble2 = 1;
                                }
                                i12 = optDouble2;
                            } else {
                                i11 = intValue;
                                i12 = 1;
                            }
                            List m7871M = AbstractC4759u.m7871M(new C0911j("Vortex Scans", "https://vortexscans.org/series/" + str2 + "#" + i11));
                            if (jSONObject3 == null || (optString = jSONObject3.optString("createdAt")) == null) {
                                j9 = j8;
                            } else {
                                try {
                                    m7903z3 = Long.valueOf(Instant.parse(optString).getEpochSecond());
                                } catch (Throwable th3) {
                                    m7903z3 = AbstractC4759u.m7903z(th3);
                                }
                                Object valueOf4 = Long.valueOf(j8);
                                if (m7903z3 instanceof C0913l) {
                                    m7903z3 = valueOf4;
                                }
                                j9 = ((Number) m7903z3).longValue();
                            }
                            int optInt2 = jSONObject.optInt("releaseYear");
                            c5379n2 = new C5379n2(i17, str3, str6, str4, "", optString6, arrayList8, i10, i12, m7871M, j9, str4, optInt2 < 0 ? 0 : optInt2, null, 8192);
                            if (c5379n2 == null) {
                                arrayList4.add(c5379n2);
                            }
                            i14 = i9;
                            arrayList3 = arrayList;
                            size = i8;
                            i13 = 0;
                        }
                    }
                }
            }
            arrayList = arrayList3;
            i8 = size;
            i9 = i15;
            c5379n2 = null;
            if (c5379n2 == null) {
            }
            i14 = i9;
            arrayList3 = arrayList;
            size = i8;
            i13 = 0;
        }
        return arrayList4;
    }
}

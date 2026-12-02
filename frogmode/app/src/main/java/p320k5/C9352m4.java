package p320k5;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.C0916o;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1127I;
import p050F6.C1157z;
import p059G6.C1326d;
import p059G6.C1329g;
import p068H7.C1497g;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7042i;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p300i5.C7903K8;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.util.concurrent.ConcurrentHashMap;
import p317k2.C8991t;
import p329l5.C9602B4;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p357o7.C10363e;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12487h;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.m4 */
/* loaded from: classes3.dex */
public final class C9352m4 {

    /* renamed from: A */
    public static final C7047n f39399A;

    /* renamed from: B */
    public static final List f39400B;

    /* renamed from: C */
    public static final Set f39401C;

    /* renamed from: D */
    public static final C7047n f39402D;

    /* renamed from: E */
    public static final C0916o f39403E;

    /* renamed from: F */
    public static final List f39404F;

    /* renamed from: G */
    public static final List f39405G;

    /* renamed from: H */
    public static final List f39406H;

    /* renamed from: I */
    public static final List f39407I;

    /* renamed from: J */
    public static final C7047n f39408J;

    /* renamed from: K */
    public static final C7047n f39409K;

    /* renamed from: a */
    public static final C9352m4 f39410a = new C9352m4();

    /* renamed from: b */
    public static final C7047n f39411b = new C7047n("[A-Za-z0-9_-]{1,24}");

    /* renamed from: c */
    public static volatile C9133P3 f39412c;

    /* renamed from: d */
    public static volatile Object f39413d;

    /* renamed from: e */
    public static volatile Object f39414e;

    /* renamed from: f */
    public static volatile Object f39415f;

    /* renamed from: g */
    public static final C10725c f39416g;

    /* renamed from: h */
    public static final C0916o f39417h;

    /* renamed from: i */
    public static final C7047n f39418i;

    /* renamed from: j */
    public static final C7047n f39419j;

    /* renamed from: k */
    public static final C7047n f39420k;

    /* renamed from: l */
    public static final C7047n f39421l;

    /* renamed from: m */
    public static final C7047n f39422m;

    /* renamed from: n */
    public static final C7047n f39423n;

    /* renamed from: o */
    public static final C7047n f39424o;

    /* renamed from: p */
    public static final C7047n f39425p;

    /* renamed from: q */
    public static final C7047n f39426q;

    /* renamed from: r */
    public static final C7047n f39427r;

    /* renamed from: s */
    public static final C7047n f39428s;

    /* renamed from: t */
    public static final C7047n f39429t;

    /* renamed from: u */
    public static final C7047n f39430u;

    /* renamed from: v */
    public static final C7047n f39431v;

    /* renamed from: w */
    public static final C7047n f39432w;

    /* renamed from: x */
    public static final C7047n f39433x;

    /* renamed from: y */
    public static final C7047n f39434y;

    /* renamed from: z */
    public static final C7047n f39435z;

    static {
        C1119A c1119a = C1119A.f3913m;
        f39413d = c1119a;
        f39414e = c1119a;
        f39415f = C1157z.f3959m;
        f39416g = new C10725c();
        f39417h = AbstractC12295c.m19507B(new C9405s3(1));
        f39418i = new C7047n("[^\\p{L}\\p{N}]+");
        f39419j = new C7047n("([\\w-]+)=\"([^\"]*)\"");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f39420k = new C7047n("&#(\\d+);", enumC7048o);
        f39421l = new C7047n("&#x([0-9a-f]+);", enumC7048o);
        f39422m = new C7047n("(?is)<a\\b([^>]*)>(.*?)</a>");
        f39423n = new C7047n("(?i)\\bclass\\s*=\\s*[\"'][^\"']*\\bcard\\b[^\"']*[\"']");
        f39424o = new C7047n("(?i)\\bhref\\s*=\\s*[\"']/watch\\.php\\?id=([^\"'&]+)");
        f39425p = new C7047n("(?is)<div\\b[^>]*class\\s*=\\s*[\"'][^\"']*\\bcard__title\\b[^\"']*[\"'][^>]*>(.*?)</div>");
        f39426q = new C7047n("(?is)<div\\b[^>]*\\bclass\\s*=\\s*[\"']schedule__event(?:\\s+[^\"']*)?[\"'][^>]*>");
        f39427r = new C7047n("(?i)\\bdata-time\\s*=\\s*[\"']([^\"']+)[\"']");
        f39428s = new C7047n("(?is)<span\\b[^>]*\\bclass\\s*=\\s*[\"']schedule__eventTitle[\"'][^>]*>(.*?)</span>");
        f39429t = new C7047n("(?is)<div\\b[^>]*\\bclass\\s*=\\s*[\"']schedule__channels[\"'][^>]*>(.*?)</div>");
        f39430u = new C7047n("\\b(?:NCAAF|NFL|NBA|WNBA|MLB|NHL|AHL|ECHL|OHL|QMJHL|USHL|NCAA|College|High School|U Sports)\\b", enumC7048o);
        f39431v = new C7047n("(?is)<div\\s+class=[\"']schedule__dayTitle[\"'][^>]*>(.*?)</div>");
        f39432w = new C7047n("(\\d{1,2})(?:st|nd|rd|th)\\b", enumC7048o);
        f39433x = new C7047n("(?is)<div\\s+class=[\"']schedule__category(?:\\s+[^\"']*)?[\"'][^>]*>");
        f39434y = new C7047n("(?is)<div\\s+class=[\"']card__meta[\"'][^>]*>(.*?)</div>");
        f39435z = new C7047n("(?s)<a[^>]+href=\"/watch\\.php\\?id=([^\"]+)\"[^>]*>(.*?)</a>");
        f39399A = new C7047n("\\s+(?:vs?\\.?|versus|@)\\s+", enumC7048o);
        f39400B = AbstractC1148q.m2345h0("General", "News", "Sports", "Entertainment", "Movies", "Kids", "Music", "Documentary", "Lifestyle", "Business", "Education", "Religious");
        f39401C = AbstractC1130L.m2244W("adult", "xxx", "nsfw", "18+");
        f39402D = new C7047n("@(?:sd|hd|fhd|uhd|[248]k|[1-9]\\d{2,3}p)$");
        f39403E = AbstractC12295c.m19507B(new C9405s3(2));
        f39404F = AbstractC1148q.m2345h0("sport", "espn", "nfl", "nba", "mlb", "nhl", "dazn", "bein", "golf", "racing", "ufc", "wwe", "cricket", "tennis", "soccer", "football", "f1 ", "formula 1");
        f39405G = AbstractC1148q.m2345h0("sport", "sports", "espn", "tnt", "fox", "cbs", "nbc", "abc", "dazn", "bein", "willow", "cricket", "golf", "tennis", "racing", "ufc", "wwe", "fight", "nhl", "nba", "nfl", "mlb", "gamecenter", "game center", "league pass", "peacock", "hotstar", "event", "ppv", "eurosport", "tsn", "sportsnet", "sky", "astro", "sony ten", "sony sports", "star sports", "supersport", "network", "formula", "motogp");
        f39406H = AbstractC1148q.m2345h0("news", "weather", "cnn", "msnbc", "cnbc", "newsmax", "bbc world", "bloomberg");
        f39407I = AbstractC1148q.m2345h0("kid", "children", "animation", "disney channel", "nickelodeon", "nick jr", "cartoon network", "boomerang");
        f39408J = new C7047n("\\s*\\((?:united states|usa|us|canada|united kingdom|uk|australia)\\)\\s*(?:us|usa|ca|uk|au)?\\s*$", enumC7048o);
        f39409K = new C7047n("\\s*\\((?:\\d{3,4}p|sd|hd|fhd|uhd|4k)\\)\\s*$", enumC7048o);
    }

    /* renamed from: A */
    public static String m15548A(String str, String str2) {
        AbstractC5444k.m9028h(str2, "name");
        String str3 = str + " " + str2;
        Locale locale = Locale.ROOT;
        String m516q = AbstractC0203L.m516q(locale, "ROOT", str3, locale, "toLowerCase(...)");
        List list = f39404F;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC7049p.m12340O0(m516q, (CharSequence) it.next(), false)) {
                    return "Sports";
                }
            }
        }
        List list2 = f39406H;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (AbstractC7049p.m12340O0(m516q, (CharSequence) it2.next(), false)) {
                    return "News";
                }
            }
        }
        if (AbstractC7049p.m12340O0(m516q, "movie", false) || AbstractC7049p.m12340O0(m516q, "cinema", false)) {
            return "Movies";
        }
        if (AbstractC7049p.m12340O0(m516q, "music", false)) {
            return "Music";
        }
        List list3 = f39407I;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                if (AbstractC7049p.m12340O0(m516q, (CharSequence) it3.next(), false)) {
                    return "Kids";
                }
            }
        }
        return (AbstractC7049p.m12340O0(m516q, "document", false) || AbstractC7049p.m12340O0(m516q, "science", false) || AbstractC7049p.m12340O0(m516q, "history", false)) ? "Documentary" : AbstractC7049p.m12340O0(m516q, "business", false) ? "Business" : AbstractC7049p.m12340O0(m516q, "education", false) ? "Education" : (AbstractC7049p.m12340O0(m516q, "lifestyle", false) || AbstractC7049p.m12340O0(m516q, "cooking", false) || AbstractC7049p.m12340O0(m516q, "travel", false)) ? "Lifestyle" : AbstractC7049p.m12340O0(m516q, "relig", false) ? "Religious" : (AbstractC7049p.m12340O0(m516q, "entertain", false) || AbstractC7049p.m12340O0(m516q, "comedy", false) || AbstractC7049p.m12340O0(m516q, "series", false)) ? "Entertainment" : "General";
    }

    /* JADX WARN: Can't wrap try/catch for region: R(39:105|(1:107)|108|(1:110)(1:209)|111|(1:115)|116|(2:118|(3:199|(3:202|(4:204|205|20|21)(1:206)|200)|207))(1:208)|122|(1:124)|125|(1:127)|128|(1:130)|131|(1:133)|(1:135)(1:198)|136|(4:138|(1:140)|141|(20:143|144|(1:146)|147|(1:(1:153)(1:152))|154|155|156|157|158|159|(4:161|(1:165)|190|(8:168|(1:170)(1:189)|171|(3:174|(2:180|181)(1:178)|172)|187|188|(1:183)(1:185)|184))|191|(0)(0)|171|(1:172)|187|188|(0)(0)|184))|197|144|(0)|147|(0)|154|155|156|157|158|159|(0)|191|(0)(0)|171|(1:172)|187|188|(0)(0)|184) */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x03fd, code lost:
    
        if (r3 == 0) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x03e7, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03e6, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x040c  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m15549B(String str, C9370o4 c9370o4) {
        C12505z c12505z;
        Iterator it;
        C12505z c12505z2;
        boolean z8;
        ArrayList arrayList;
        String str2;
        Object m7903z;
        Iterator<String> keys;
        Iterator it2;
        C12505z c12505z3;
        List list;
        String str3;
        ArrayList arrayList2;
        String str4;
        String str5;
        C12505z c12505z4;
        String str6;
        int i8;
        String str7;
        C12505z c12505z5;
        C6434f m12318b;
        boolean z9 = true;
        AbstractC5444k.m9028h(str, "text");
        AbstractC5444k.m9028h(c9370o4, "definition");
        boolean z10 = c9370o4.f39540f;
        String str8 = c9370o4.f39537c;
        boolean z11 = z10 && AbstractC7056w.m12391I0(str8, "https://iptv-org.github.io/iptv/", false);
        ArrayList arrayList3 = new ArrayList();
        AbstractC5444k.m9028h(str8, "<this>");
        String str9 = null;
        try {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, str8);
            c12505z = c12504y.m19777d();
        } catch (IllegalArgumentException unused) {
            c12505z = null;
        }
        C12505z c12505z6 = (c12505z == null || !c12505z.f52741j) ? null : c12505z;
        Iterator it3 = AbstractC7049p.m12358g1(str).iterator();
        String str10 = null;
        String str11 = "";
        String str12 = str11;
        while (true) {
            C7042i c7042i = (C7042i) it3;
            if (!c7042i.hasNext()) {
                return arrayList3;
            }
            String obj = AbstractC7049p.m12333E1((String) c7042i.next()).toString();
            if (AbstractC7056w.m12391I0(obj, "#EXTINF", z9)) {
                str10 = obj;
                it = it3;
                c12505z2 = c12505z6;
                z8 = z11;
                arrayList = arrayList3;
                str2 = str9;
                str11 = "";
                str12 = str11;
            } else {
                if (AbstractC7056w.m12391I0(obj, "#EXTVLCOPT:http-referrer=", z9) || AbstractC7056w.m12391I0(obj, "#EXTVLCOPT:http-referer=", z9)) {
                    it = it3;
                    c12505z2 = c12505z6;
                    z8 = z11;
                    arrayList = arrayList3;
                    str2 = str9;
                    str11 = AbstractC7049p.m12333E1(AbstractC7049p.m12373v1('=', obj, obj)).toString();
                } else if (AbstractC7056w.m12391I0(obj, "#EXTVLCOPT:http-user-agent=", z9)) {
                    str12 = AbstractC7049p.m12333E1(AbstractC7049p.m12373v1('=', obj, obj)).toString();
                    it = it3;
                    c12505z2 = c12505z6;
                    z8 = z11;
                    arrayList = arrayList3;
                    str2 = str9;
                } else {
                    String str13 = "Referer";
                    if (AbstractC7056w.m12391I0(obj, "#EXTHTTP:", z9)) {
                        try {
                            m7903z = new JSONObject(AbstractC7049p.m12373v1(':', obj, obj));
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        JSONObject jSONObject = (JSONObject) m7903z;
                        if (jSONObject != null && (keys = jSONObject.keys()) != null) {
                            while (keys.hasNext()) {
                                String next = keys.next();
                                if (AbstractC7056w.m12384B0(next, "Referer", z9)) {
                                    String optString = jSONObject.optString(next);
                                    AbstractC5444k.m9027g(optString, "optString(...)");
                                    it2 = it3;
                                    str11 = optString;
                                } else {
                                    it2 = it3;
                                    if (AbstractC7056w.m12384B0(next, "User-Agent", true)) {
                                        String optString2 = jSONObject.optString(next);
                                        AbstractC5444k.m9027g(optString2, "optString(...)");
                                        str12 = optString2;
                                    }
                                }
                                it3 = it2;
                                z9 = true;
                            }
                        }
                        it = it3;
                        c12505z2 = c12505z6;
                        z8 = z11;
                        arrayList = arrayList3;
                        str2 = null;
                    } else {
                        it = it3;
                        if (str10 == null || obj.length() <= 0 || AbstractC7049p.m12371t1(obj, '#')) {
                            c12505z2 = c12505z6;
                            z8 = z11;
                            arrayList = arrayList3;
                            str2 = null;
                            if (obj.length() > 0) {
                                if (AbstractC7049p.m12371t1(obj, '#')) {
                                }
                            }
                        } else {
                            String m12376y1 = AbstractC7049p.m12376y1('|', obj, obj);
                            try {
                                C12504y c12504y2 = new C12504y();
                                c12504y2.m19782i(null, m12376y1);
                                c12505z3 = c12504y2.m19777d();
                            } catch (IllegalArgumentException unused2) {
                                c12505z3 = null;
                            }
                            if (c12505z3 == null) {
                                c12505z3 = c12505z6 != null ? c12505z6.m19796k(m12376y1) : null;
                            }
                            if (c12505z3 != null) {
                                if (!c12505z3.f52741j || c12505z3.f52733b.length() != 0 || c12505z3.f52734c.length() != 0) {
                                    c12505z3 = null;
                                }
                                if (c12505z3 != null) {
                                    if (AbstractC7049p.m12341P0(obj, '|')) {
                                        C12504y m19791f = c12505z3.m19791f();
                                        m19791f.m19780g(AbstractC7049p.m12373v1('|', obj, obj));
                                        C12505z m19777d = m19791f.m19777d();
                                        Iterator it4 = m19777d.m19794i().iterator();
                                        while (it4.hasNext()) {
                                            String str14 = (String) it4.next();
                                            Iterator it5 = it4;
                                            String str15 = str13;
                                            if (AbstractC7056w.m12384B0(str14, str13, true) || AbstractC7056w.m12384B0(str14, "Referrer", true)) {
                                                String m19793h = m19777d.m19793h(str14);
                                                str11 = m19793h == null ? "" : m19793h;
                                            } else if (AbstractC7056w.m12384B0(str14, "User-Agent", true)) {
                                                String m19793h2 = m19777d.m19793h(str14);
                                                str12 = m19793h2 == null ? "" : m19793h2;
                                            }
                                            it4 = it5;
                                            str13 = str15;
                                        }
                                    }
                                    List m12199B0 = AbstractC6904o.m12199B0(C7047n.m12321c(f39419j, str10));
                                    List list2 = m12199B0;
                                    int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list2, 10));
                                    if (m2224c0 < 16) {
                                        m2224c0 = 16;
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                                    Iterator it6 = list2.iterator();
                                    while (true) {
                                        list = m12199B0;
                                        if (!it6.hasNext()) {
                                            break;
                                        }
                                        C7045l c7045l = (C7045l) it6.next();
                                        Iterator it7 = it6;
                                        String str16 = (String) ((C1127I) c7045l.m12317a()).get(1);
                                        Locale locale = Locale.ROOT;
                                        linkedHashMap.put(AbstractC0203L.m516q(locale, "ROOT", str16, locale, "toLowerCase(...)"), ((C1127I) c7045l.m12317a()).get(2));
                                        m12199B0 = list;
                                        it6 = it7;
                                    }
                                    C7045l c7045l2 = (C7045l) AbstractC1147p.m2308T0(list);
                                    c12505z2 = c12505z6;
                                    int m12351Z0 = AbstractC7049p.m12351Z0(str10, ',', (c7045l2 == null || (m12318b = c7045l2.m12318b()) == null) ? 0 : m12318b.f25936n + 1, 4);
                                    if (m12351Z0 >= 0) {
                                        String substring = str10.substring(m12351Z0 + 1);
                                        AbstractC5444k.m9027g(substring, "substring(...)");
                                        str3 = AbstractC7049p.m12333E1(substring).toString();
                                    } else {
                                        str3 = "";
                                    }
                                    if (AbstractC7049p.m12354c1(str3) && (str3 = (String) linkedHashMap.get("tvg-name")) == null) {
                                        str3 = "";
                                    }
                                    if (!AbstractC7049p.m12354c1(str3)) {
                                        String str17 = (String) linkedHashMap.get("tvg-id");
                                        if (str17 == null) {
                                            str17 = "";
                                        }
                                        String m15575z = AbstractC7049p.m12354c1(str17) ? m15575z(str3) : str17;
                                        String str18 = c9370o4.f39539e;
                                        if (AbstractC7049p.m12354c1(str18) && (str18 = (String) linkedHashMap.get("group-title")) == null) {
                                            str18 = "";
                                        }
                                        String str19 = c9370o4.f39535a;
                                        z8 = z11;
                                        if (m15555J(str19)) {
                                            arrayList2 = arrayList3;
                                            List m12369r1 = AbstractC7049p.m12369r1(str18, new char[]{';', '|'}, 0, 6);
                                            if (!(m12369r1 instanceof Collection) || !m12369r1.isEmpty()) {
                                                Iterator it8 = m12369r1.iterator();
                                                while (it8.hasNext()) {
                                                    String obj2 = AbstractC7049p.m12333E1((String) it8.next()).toString();
                                                    Locale locale2 = Locale.ROOT;
                                                    if (f39401C.contains(AbstractC0203L.m516q(locale2, "ROOT", obj2, locale2, "toLowerCase(...)"))) {
                                                        arrayList = arrayList2;
                                                        str2 = null;
                                                        str10 = null;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            arrayList2 = arrayList3;
                                        }
                                        String m15548A = m15548A(str18, str3);
                                        String str20 = (String) linkedHashMap.get("tvg-quality");
                                        if (str20 == null) {
                                            str20 = "";
                                        }
                                        if (AbstractC7049p.m12354c1(str20)) {
                                            str20 = "Auto";
                                        }
                                        String str21 = str20;
                                        String m15560i = m15560i(str3);
                                        String str22 = (String) linkedHashMap.get("tvg-logo");
                                        if (str22 == null) {
                                            str22 = "";
                                        }
                                        if (!AbstractC7056w.m12391I0(str22, "https://", false)) {
                                            str22 = null;
                                        }
                                        String str23 = str22 == null ? "" : str22;
                                        boolean m9023c = AbstractC5444k.m9023c(str19, "iptv-world");
                                        String str24 = c9370o4.f39538d;
                                        if (m9023c) {
                                            String m12375x1 = AbstractC7049p.m12375x1('.', AbstractC7049p.m12376y1('@', str17, str17), "");
                                            Locale locale3 = Locale.ROOT;
                                            AbstractC5444k.m9027g(locale3, "ROOT");
                                            String upperCase = m12375x1.toUpperCase(locale3);
                                            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                                            Map map = (Map) f39403E.getValue();
                                            if (upperCase.equals("UK")) {
                                                upperCase = "GB";
                                            }
                                            String str25 = (String) map.get(upperCase);
                                            if (str25 != null) {
                                                str4 = str25;
                                                str5 = (String) linkedHashMap.get("tvg-language");
                                                if (str5 == null) {
                                                    str5 = "";
                                                }
                                                if (AbstractC7049p.m12354c1(str5)) {
                                                    str5 = (z8 && ((Set) f39417h.getValue()).contains(str17)) ? "en" : "";
                                                }
                                                String str26 = str5;
                                                String str27 = str19 + "-" + AbstractC3487a.m6337i0(obj.hashCode(), 16);
                                                AbstractC5444k.m9028h(str11, "<this>");
                                                C12504y c12504y3 = new C12504y();
                                                str2 = null;
                                                c12504y3.m19782i(null, str11);
                                                c12505z4 = c12504y3.m19777d();
                                                if (c12505z4 != 0) {
                                                    if (c12505z4.f52741j && c12505z4.f52733b.length() == 0) {
                                                        int length = c12505z4.f52734c.length();
                                                        c12505z5 = c12505z4;
                                                    }
                                                    c12505z5 = str2;
                                                    if (c12505z5 != 0) {
                                                        str6 = c12505z5.f52740i;
                                                        String str28 = str6 != null ? "" : str6;
                                                        for (i8 = 0; i8 < str12.length(); i8++) {
                                                            char charAt = str12.charAt(i8);
                                                            if (charAt < ' ' || charAt == 127) {
                                                                str7 = str2;
                                                                break;
                                                            }
                                                        }
                                                        str7 = str12;
                                                        String str29 = str17;
                                                        arrayList = arrayList2;
                                                        arrayList.add(new C9177U3(m15575z, m15560i, str23, m15548A, str4, str29, new C9186V3(str27, c9370o4.f39535a, c9370o4.f39536b, c12505z3.f52740i, str28, str7 != null ? "" : str7, str21, (String) null, (List) null, 896), str26));
                                                    }
                                                }
                                                str6 = str2;
                                                if (str6 != null) {
                                                }
                                                while (i8 < str12.length()) {
                                                }
                                                str7 = str12;
                                                String str292 = str17;
                                                arrayList = arrayList2;
                                                arrayList.add(new C9177U3(m15575z, m15560i, str23, m15548A, str4, str292, new C9186V3(str27, c9370o4.f39535a, c9370o4.f39536b, c12505z3.f52740i, str28, str7 != null ? "" : str7, str21, (String) null, (List) null, 896), str26));
                                            }
                                        }
                                        str4 = str24;
                                        str5 = (String) linkedHashMap.get("tvg-language");
                                        if (str5 == null) {
                                        }
                                        if (AbstractC7049p.m12354c1(str5)) {
                                        }
                                        String str262 = str5;
                                        String str272 = str19 + "-" + AbstractC3487a.m6337i0(obj.hashCode(), 16);
                                        AbstractC5444k.m9028h(str11, "<this>");
                                        C12504y c12504y32 = new C12504y();
                                        str2 = null;
                                        c12504y32.m19782i(null, str11);
                                        c12505z4 = c12504y32.m19777d();
                                        if (c12505z4 != 0) {
                                        }
                                        str6 = str2;
                                        if (str6 != null) {
                                        }
                                        while (i8 < str12.length()) {
                                        }
                                        str7 = str12;
                                        String str2922 = str17;
                                        arrayList = arrayList2;
                                        arrayList.add(new C9177U3(m15575z, m15560i, str23, m15548A, str4, str2922, new C9186V3(str272, c9370o4.f39535a, c9370o4.f39536b, c12505z3.f52740i, str28, str7 != null ? "" : str7, str21, (String) null, (List) null, 896), str262));
                                    }
                                    z8 = z11;
                                    arrayList = arrayList3;
                                    str2 = null;
                                }
                            }
                            c12505z2 = c12505z6;
                            z8 = z11;
                            arrayList = arrayList3;
                            str2 = null;
                        }
                        str10 = str2;
                    }
                }
                str9 = str2;
                arrayList3 = arrayList;
                c12505z6 = c12505z2;
                z11 = z8;
                z9 = true;
                it3 = it;
            }
            break;
            str9 = str2;
            arrayList3 = arrayList;
            c12505z6 = c12505z2;
            z11 = z8;
            z9 = true;
            it3 = it;
        }
    }

    /* renamed from: C */
    public static String m15550C(C12476J c12476j) {
        if (!c12476j.m19739e()) {
            throw new IllegalStateException(("Live TV source HTTP " + c12476j.f52603p).toString());
        }
        AbstractC12477K abstractC12477K = c12476j.f52606s;
        String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
        if (m19744m == null) {
            m19744m = "";
        }
        if (AbstractC7049p.m12354c1(m19744m)) {
            throw new IllegalStateException("Live TV source returned no data");
        }
        return m19744m;
    }

    /* renamed from: G */
    public static int m15552G(String str) {
        String m8443n = AbstractC5147m.m8443n(" ", m15575z(str), " ");
        List<String> list = f39405G;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        int i8 = 0;
        for (String str2 : list) {
            if (!AbstractC7049p.m12340O0(m8443n, " " + str2 + " ", false)) {
                if (!AbstractC7049p.m12340O0(m8443n, " " + str2, false)) {
                    continue;
                }
            }
            i8++;
            if (i8 < 0) {
                AbstractC1148q.m2352o0();
                throw null;
            }
        }
        return i8;
    }

    /* renamed from: H */
    public static C1497g m15553H(String str, boolean z8) {
        if (AbstractC10102f.f43269a == null) {
            throw new IllegalStateException("Media engine is not initialized");
        }
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "application/x-mpegURL,text/plain,text/html,*/*;q=0.8");
        if (z8) {
            c12472f.m19713c(C12487h.f52655n);
        }
        return c12472f.m19712b();
    }

    /* renamed from: I */
    public static ArrayList m15554I(long j8, List list) {
        Object m7903z;
        Iterator it;
        String str;
        String str2;
        boolean z8;
        int i8;
        int i9;
        ArrayList arrayList;
        Iterator it2;
        Object m7903z2;
        AbstractC5444k.m9028h(list, "events");
        List<C9150R3> list2 = list;
        ArrayList arrayList2 = new ArrayList();
        for (C9150R3 c9150r3 : list2) {
            try {
                LocalDate localDate = c9150r3.f38458h;
                if (localDate == null) {
                    localDate = LocalDate.now();
                }
                AbstractC5444k.m9025e(localDate);
                m7903z2 = new C0911j(c9150r3, Long.valueOf(m15566o(c9150r3, localDate)));
            } catch (Throwable th) {
                m7903z2 = AbstractC4759u.m7903z(th);
            }
            C0911j c0911j = (C0911j) (m7903z2 instanceof C0913l ? null : m7903z2);
            if (c0911j != null) {
                arrayList2.add(c0911j);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            C0911j c0911j2 = (C0911j) obj;
            C9150R3 c9150r32 = (C9150R3) c0911j2.f3268m;
            long longValue = ((Number) c0911j2.f3269n).longValue();
            ArrayList m15285d = c9150r32.m15285d();
            ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(m15285d, 10));
            int size2 = m15285d.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = m15285d.get(i11);
                i11++;
                arrayList4.add(new C0911j(((C9159S3) obj2).f38505a, new C0911j(c9150r32, Long.valueOf(longValue))));
            }
            AbstractC1154w.m2361v0(arrayList3, arrayList4);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size3 = arrayList3.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj3 = arrayList3.get(i12);
            i12++;
            C0911j c0911j3 = (C0911j) obj3;
            String str3 = (String) c0911j3.f3268m;
            Object obj4 = linkedHashMap.get(str3);
            if (obj4 == null) {
                obj4 = AbstractC5147m.m8453x(str3, linkedHashMap);
            }
            ((List) obj4).add((C0911j) c0911j3.f3269n);
        }
        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            C9150R3 c9150r33 = (C9150R3) it3.next();
            try {
                LocalDate localDate2 = c9150r33.f38458h;
                if (localDate2 == null) {
                    localDate2 = LocalDate.now();
                }
                AbstractC5444k.m9025e(localDate2);
                m7903z = Long.valueOf(m15566o(c9150r33, localDate2));
            } catch (Throwable th2) {
                m7903z = AbstractC4759u.m7903z(th2);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            Long l8 = (Long) m7903z;
            if (l8 != null) {
                long longValue2 = l8.longValue();
                ArrayList m15285d2 = c9150r33.m15285d();
                ArrayList arrayList6 = new ArrayList();
                int size4 = m15285d2.size();
                boolean z9 = false;
                int i13 = 0;
                while (i13 < size4) {
                    Object obj5 = m15285d2.get(i13);
                    i13++;
                    Iterable iterable = (List) linkedHashMap.get(((C9159S3) obj5).f38505a);
                    if (iterable == null) {
                        iterable = C1157z.f3959m;
                    }
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj6 : iterable) {
                        C9150R3 c9150r34 = (C9150R3) ((C0911j) obj6).f3268m;
                        if (AbstractC5444k.m9023c(c9150r34, c9150r33)) {
                            arrayList = m15285d2;
                            it2 = it3;
                        } else {
                            arrayList = m15285d2;
                            String str4 = c9150r33.f38462l;
                            if (AbstractC7049p.m12354c1(str4)) {
                                it2 = it3;
                            } else {
                                it2 = it3;
                                if (str4.equals(c9150r34.f38462l)) {
                                }
                            }
                            if (!AbstractC5444k.m9023c(c9150r33.f38452b, c9150r34.f38452b) || !AbstractC5444k.m9023c(c9150r33.f38463m, c9150r34.f38463m)) {
                                arrayList7.add(obj6);
                            }
                        }
                        m15285d2 = arrayList;
                        it3 = it2;
                    }
                    ArrayList arrayList8 = m15285d2;
                    Iterator it4 = it3;
                    boolean isEmpty = arrayList7.isEmpty();
                    EnumC9351m3 enumC9351m3 = c9150r33.f38460j;
                    if (!isEmpty) {
                        int size5 = arrayList7.size();
                        int i14 = 0;
                        while (i14 < size5) {
                            Object obj7 = arrayList7.get(i14);
                            i14++;
                            C0911j c0911j4 = (C0911j) obj7;
                            C9150R3 c9150r35 = (C9150R3) c0911j4.f3268m;
                            long longValue3 = ((Number) c0911j4.f3269n).longValue();
                            EnumC9351m3 enumC9351m32 = c9150r35.f38460j;
                            EnumC9351m3 enumC9351m33 = EnumC9351m3.f39393m;
                            if (enumC9351m32 == enumC9351m33 && longValue3 <= longValue2 && longValue2 <= j8 && (longValue3 == longValue2 || enumC9351m3 == enumC9351m33)) {
                                z8 = true;
                                break;
                            }
                        }
                    }
                    z8 = false;
                    if (z8) {
                        z9 = true;
                    }
                    if (!z8) {
                        if (!arrayList7.isEmpty()) {
                            int size6 = arrayList7.size();
                            int i15 = 0;
                            while (i15 < size6) {
                                Object obj8 = arrayList7.get(i15);
                                int i16 = i15 + 1;
                                C0911j c0911j5 = (C0911j) obj8;
                                C9150R3 c9150r36 = (C9150R3) c0911j5.f3268m;
                                long longValue4 = ((Number) c0911j5.f3269n).longValue();
                                if (longValue4 <= longValue2 || longValue4 > j8) {
                                    i8 = size6;
                                } else {
                                    EnumC9351m3 enumC9351m34 = EnumC9351m3.f39393m;
                                    i8 = size6;
                                    if (enumC9351m3 != enumC9351m34 || c9150r36.f38460j != enumC9351m34) {
                                        i9 = i16;
                                        if (!AbstractC7049p.m12340O0(c9150r36.f38457g, "upcoming", true)) {
                                            EnumC9351m3 enumC9351m35 = EnumC9351m3.f39394n;
                                            EnumC9351m3 enumC9351m36 = c9150r36.f38460j;
                                            if (enumC9351m36 != enumC9351m35 && enumC9351m36 != EnumC9351m3.f39395o && enumC9351m36 != EnumC9351m3.f39397q) {
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                        size6 = i8;
                                        i15 = i9;
                                    }
                                }
                                i9 = i16;
                                size6 = i8;
                                i15 = i9;
                            }
                        }
                        arrayList6.add(obj5);
                    }
                    m15285d2 = arrayList8;
                    it3 = it4;
                }
                it = it3;
                C9159S3 c9159s3 = (C9159S3) AbstractC1147p.m2301M0(arrayList6);
                String str5 = c9159s3 != null ? c9159s3.f38505a : null;
                String str6 = str5 == null ? "" : str5;
                C9159S3 c9159s32 = (C9159S3) AbstractC1147p.m2301M0(arrayList6);
                String str7 = c9159s32 != null ? c9159s32.f38506b : null;
                String str8 = str7 == null ? "" : str7;
                if (c9150r33.m15284c() && arrayList6.isEmpty() && z9) {
                    str2 = "Waiting for the previous game to finish on this channel";
                } else {
                    boolean m15284c = c9150r33.m15284c();
                    String str9 = c9150r33.f38461k;
                    if (m15284c && arrayList6.isEmpty() && AbstractC7049p.m12354c1(str9)) {
                        str2 = "Broadcast moved on";
                    } else {
                        str = str9;
                        c9150r33 = C9150R3.m15282a(c9150r33, str8, str6, arrayList6, null, null, str, null, 7115);
                    }
                }
                str = str2;
                c9150r33 = C9150R3.m15282a(c9150r33, str8, str6, arrayList6, null, null, str, null, 7115);
            } else {
                it = it3;
            }
            arrayList5.add(c9150r33);
            it3 = it;
        }
        return arrayList5;
    }

    /* renamed from: J */
    public static boolean m15555J(String str) {
        return AbstractC5444k.m9023c(str, "iptv-world") || AbstractC5444k.m9023c(str, "public-iptv");
    }

    /* renamed from: a */
    public static C9132P2 m15556a(C9142Q3 c9142q3, int i8, String str) {
        int i9 = c9142q3.f38407a;
        int m15186q = AbstractC9053G4.m15186q(i9, EnumC9062H4.f37941v.f37946m);
        List list = c9142q3.f38414h;
        int size = list.size();
        String str2 = list.size() == 1 ? "" : "s";
        StringBuilder sb = new StringBuilder("Watch ");
        sb.append(c9142q3.f38409c);
        sb.append(" live. ");
        sb.append(size);
        sb.append(" community feed");
        sb.append(str2);
        sb.append(" available · ");
        String str3 = c9142q3.f38412f;
        String m8448s = AbstractC5147m.m8448s(sb, str3, ".");
        List m2295G0 = AbstractC1147p.m2295G0(AbstractC1148q.m2345h0(str, str3));
        String str4 = c9142q3.f38409c;
        String str5 = c9142q3.f38410d;
        return new C9132P2(i9, i8, str4, str, "LIVE TV", 0, 0, 1, 0, false, m15186q, str5, str5, m8448s, m2295G0, null, null, null, false, false, null, 16744448);
    }

    /* renamed from: c */
    public static String m15557c(String str) {
        AbstractC5444k.m9028h(str, "name");
        return m15575z(AbstractC7056w.m12388F0(AbstractC7049p.m12333E1(f39409K.m12327g(f39408J.m12327g(str, ""), "")).toString(), "+", " plus ", false));
    }

    /* renamed from: d */
    public static String m15558d(String str) {
        Locale locale = Locale.ROOT;
        String m516q = AbstractC0203L.m516q(locale, "ROOT", str, locale, "toLowerCase(...)");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        Pattern compile = Pattern.compile("\\bhk\\s+china\\b", C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(m516q).replaceAll("hong kong");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        Pattern compile2 = Pattern.compile("\\bhk\\b", C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile2, "compile(...)");
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll("hong kong");
        AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
        Pattern compile3 = Pattern.compile("\\busa\\b|\\bu\\.s\\.a\\.\\b", C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile3, "compile(...)");
        String replaceAll3 = compile3.matcher(replaceAll2).replaceAll("united states");
        AbstractC5444k.m9027g(replaceAll3, "replaceAll(...)");
        Pattern compile4 = Pattern.compile("\\bnz\\b", C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile4, "compile(...)");
        String replaceAll4 = compile4.matcher(replaceAll3).replaceAll("new zealand");
        AbstractC5444k.m9027g(replaceAll4, "replaceAll(...)");
        Pattern compile5 = Pattern.compile("\\buae\\b", C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile5, "compile(...)");
        String replaceAll5 = compile5.matcher(replaceAll4).replaceAll("united arab emirates");
        AbstractC5444k.m9027g(replaceAll5, "replaceAll(...)");
        return AbstractC7056w.m12388F0(m15575z(replaceAll5), " ", "", false);
    }

    /* renamed from: h */
    public static String m15559h(String str) {
        Pattern compile = Pattern.compile("<[^>]+>");
        AbstractC5444k.m9027g(compile, "compile(...)");
        AbstractC5444k.m9028h(str, "input");
        String replaceAll = compile.matcher(str).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(replaceAll, "&nbsp;", " ", true), "&ndash;", "–", true), "&mdash;", "—", true), "&hellip;", "…", true);
        String m12326f = f39420k.m12326f(new C9023D1(26), m12388F0);
        return m15560i(m15560i(f39421l.m12326f(new C9023D1(27), m12326f)));
    }

    /* renamed from: i */
    public static String m15560i(String str) {
        Pattern compile = Pattern.compile("<[^>]+>");
        AbstractC5444k.m9027g(compile, "compile(...)");
        AbstractC5444k.m9028h(str, "input");
        String replaceAll = compile.matcher(str).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(replaceAll, "&amp;", "&", true), "&quot;", "\"", true), "&#39;", "'", true), "&apos;", "'", true), "&lt;", "<", true), "&gt;", ">", true);
        Pattern compile2 = Pattern.compile("\\s+");
        AbstractC5444k.m9027g(compile2, "compile(...)");
        String replaceAll2 = compile2.matcher(m12388F0).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
        return AbstractC7049p.m12333E1(replaceAll2).toString();
    }

    /* renamed from: j */
    public static final C9186V3 m15561j(ArrayList arrayList, String str, String str2, String str3, String str4) {
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            arrayList2.add(AbstractC5147m.m8445p("https://thedaddy.li/", str3, "/stream-", (String) ((C0911j) obj).f3268m, ".php"));
        }
        return new C9186V3(AbstractC5147m.m8444o("daddy-live-", str, "-", str3), "daddy-live-".concat(str3), AbstractC5147m.m8428G(str2, " · ", str4), (String) AbstractC1147p.m2299K0(arrayList2), AbstractC5147m.m8427F("https://thedaddy.li/watch.php?id=", str), "Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36", "Live HLS", "native-live-resolver", AbstractC1147p.m2296H0(arrayList2, 1), Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
    }

    /* renamed from: k */
    public static String m15562k(C9150R3 c9150r3) {
        EnumC9351m3 enumC9351m3 = c9150r3.f38460j;
        int i8 = enumC9351m3 == null ? -1 : AbstractC9195W3.f38753a[enumC9351m3.ordinal()];
        if (i8 == 1) {
            return "This game has finished. Its channel is now showing another programme.";
        }
        if (i8 == 2) {
            return "This game has not started yet.";
        }
        if (i8 == 3) {
            return "The broadcast is delayed. Check again when play resumes.";
        }
        String str = c9150r3.f38461k;
        return i8 != 4 ? AbstractC7049p.m12354c1(str) ? "The guide has not published an active feed for this event." : str : AbstractC7049p.m12354c1(str) ? "This game is postponed or cancelled." : str;
    }

    /* renamed from: l */
    public static final boolean m15563l(String str, String... strArr) {
        for (String str2 : strArr) {
            if (AbstractC7049p.m12340O0(str, m15575z(str2), false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static final boolean m15564m(String str, String... strArr) {
        for (String str2 : strArr) {
            String m15575z = m15575z(str2);
            if (!AbstractC7049p.m12354c1(m15575z)) {
                if (AbstractC7049p.m12340O0(str, " " + m15575z + " ", false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02cb A[LOOP:10: B:109:0x02c9->B:110:0x02cb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0374  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9142Q3 m15565n(C9150R3 c9150r3, C9142Q3 c9142q3, List list) {
        String str;
        int size;
        int i8;
        int size2;
        int i9;
        int size3;
        int i10;
        int size4;
        int i11;
        int i12;
        int size5;
        String str2;
        String str3;
        String str4;
        Collection collection;
        String str5;
        int i13 = 1;
        AbstractC5444k.m9028h(c9150r3, "event");
        ArrayList m15285d = c9150r3.m15285d();
        ArrayList arrayList = new ArrayList();
        Iterator it = m15285d.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (m15552G(((C9159S3) next).f38506b) > 0) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = arrayList.isEmpty() ? m15285d : arrayList;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size6 = arrayList2.size();
        int i14 = 0;
        while (i14 < size6) {
            Object obj = arrayList2.get(i14);
            i14++;
            linkedHashSet.add(((C9159S3) obj).f38505a);
        }
        LocalDate localDate = c9150r3.f38458h;
        String localDate2 = localDate != null ? localDate.toString() : null;
        String str6 = "";
        if (localDate2 == null) {
            localDate2 = "";
        }
        String m2306R0 = AbstractC1147p.m2306R0(linkedHashSet, " ", null, null, 0, null, null, 62);
        String str7 = c9150r3.f38451a;
        String str8 = c9150r3.f38452b;
        String m15575z = m15575z(AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(localDate2, str7, str8, m2306R0), " ", null, null, 0, null, null, 62));
        boolean m15283b = c9150r3.m15283b();
        Iterable iterable = C1157z.f3959m;
        if (m15283b) {
            ArrayList arrayList3 = new ArrayList();
            int size7 = arrayList2.size();
            int i15 = 0;
            while (i15 < size7) {
                Object obj2 = arrayList2.get(i15);
                i15++;
                C9159S3 c9159s3 = (C9159S3) obj2;
                String obj3 = AbstractC7049p.m12333E1(c9159s3.f38505a).toString();
                if (AbstractC7049p.m12354c1(obj3)) {
                    obj3 = null;
                }
                C0911j c0911j = obj3 != null ? new C0911j(obj3, c9159s3.f38506b) : null;
                if (c0911j != null) {
                    arrayList3.add(c0911j);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            int size8 = arrayList3.size();
            int i16 = 0;
            while (i16 < size8) {
                Object obj4 = arrayList3.get(i16);
                i16 += i13;
                if (hashSet.add((String) ((C0911j) obj4).f3268m)) {
                    arrayList4.add(obj4);
                }
                i13 = 1;
            }
            if (!arrayList4.isEmpty()) {
                String str9 = (String) ((C0911j) AbstractC1147p.m2299K0(arrayList4)).f3268m;
                CharSequence charSequence = (CharSequence) ((C0911j) AbstractC1147p.m2299K0(arrayList4)).f3269n;
                if (AbstractC7049p.m12354c1(charSequence)) {
                    charSequence = AbstractC5147m.m8427F("Event channel ", str9);
                }
                String str10 = (String) charSequence;
                List m2345h0 = AbstractC1148q.m2345h0(m15561j(arrayList4, str9, str10, "cast", "Native A"), m15561j(arrayList4, str9, str10, "casting", "Native B"), m15561j(arrayList4, str9, str10, "player", "Native C"), m15561j(arrayList4, str9, str10, "plus", "Native D"), m15561j(arrayList4, str9, str10, "stream", "Native E"), m15561j(arrayList4, str9, str10, "watch", "Native F"), m15561j(arrayList4, str9, str10, "hub", "Native G"));
                List list2 = m2345h0;
                boolean z8 = false;
                Object obj5 = null;
                for (Object obj6 : list2) {
                    List list3 = m2345h0;
                    String str11 = str6;
                    if (!AbstractC7049p.m12340O0(((C9186V3) obj6).f38678d, "/plus/", false)) {
                        m2345h0 = list3;
                        str6 = str11;
                    } else {
                        if (z8) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        obj5 = obj6;
                        m2345h0 = list3;
                        str6 = str11;
                        z8 = true;
                    }
                }
                List list4 = m2345h0;
                str = str6;
                if (!z8) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                C9186V3 c9186v3 = (C9186V3) obj5;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj7 : list2) {
                    if (((C9186V3) obj7) != c9186v3) {
                        arrayList5.add(obj7);
                    }
                }
                ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
                int size9 = arrayList5.size();
                int i17 = 0;
                while (i17 < size9) {
                    Object obj8 = arrayList5.get(i17);
                    i17++;
                    C9186V3 c9186v32 = (C9186V3) obj8;
                    arrayList6.add(AbstractC1147p.m2317c1(AbstractC4759u.m7871M(c9186v32.f38678d), c9186v32.f38683i));
                }
                C1326d m7859A = AbstractC4759u.m7859A();
                m7859A.add(c9186v3.f38678d);
                m7859A.addAll(c9186v3.f38683i);
                int size10 = arrayList6.size();
                for (int i18 = 0; i18 < size10; i18++) {
                    int size11 = arrayList4.size();
                    for (int i19 = 0; i19 < size11; i19++) {
                        m7859A.add(((List) arrayList6.get((i19 + i18) % arrayList6.size())).get(i19));
                    }
                }
                List m2295G0 = AbstractC1147p.m2295G0(AbstractC4759u.m7898t(m7859A));
                iterable = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(C9186V3.m15327a((C9186V3) AbstractC1147p.m2299K0(list4), AbstractC5147m.m8443n("daddy-live-", str9, "-auto"), (String) AbstractC1147p.m2299K0(m2295G0), AbstractC1147p.m2296H0(m2295G0, 1), null, 754)), list2);
                ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC1148q.m2347j0(c9142q3), list);
                ArrayList arrayList7 = new ArrayList();
                size = m2317c1.size();
                i8 = 0;
                while (i8 < size) {
                    Object obj9 = m2317c1.get(i8);
                    i8++;
                    if (!m15570t(((C9142Q3) obj9).f38409c)) {
                        arrayList7.add(obj9);
                    }
                }
                ArrayList arrayList8 = new ArrayList();
                size2 = arrayList7.size();
                i9 = 0;
                while (i9 < size2) {
                    Object obj10 = arrayList7.get(i9);
                    i9++;
                    AbstractC1154w.m2361v0(arrayList8, ((C9142Q3) obj10).f38414h);
                }
                ArrayList arrayList9 = new ArrayList();
                size3 = arrayList8.size();
                i10 = 0;
                while (i10 < size3) {
                    Object obj11 = arrayList8.get(i10);
                    i10++;
                    C9186V3 c9186v33 = (C9186V3) obj11;
                    if (c9150r3.m15283b() && !AbstractC7056w.m12384B0(c9186v33.f38682h, "native-live-resolver", true)) {
                        arrayList9.add(obj11);
                    }
                }
                int i20 = 1;
                Iterable iterable2 = iterable;
                ArrayList m2317c12 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC1147p.m2326l1(iterable2, 1), arrayList9), AbstractC1147p.m2296H0(iterable2, 1));
                ArrayList arrayList10 = new ArrayList();
                size4 = m2317c12.size();
                i11 = 0;
                while (i11 < size4) {
                    Object obj12 = m2317c12.get(i11);
                    i11 += i20;
                    if (AbstractC7056w.m12391I0(((C9186V3) obj12).f38678d, "https://", false)) {
                        arrayList10.add(obj12);
                    }
                    i20 = 1;
                }
                i12 = 0;
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList11 = new ArrayList();
                size5 = arrayList10.size();
                while (i12 < size5) {
                    Object obj13 = arrayList10.get(i12);
                    i12++;
                    if (hashSet2.add(((C9186V3) obj13).f38678d)) {
                        arrayList11.add(obj13);
                    }
                }
                C9159S3 c9159s32 = (C9159S3) AbstractC1147p.m2301M0(arrayList2);
                str2 = c9159s32 == null ? c9159s32.f38506b : null;
                if (str2 == null) {
                    str2 = str;
                }
                if (AbstractC7049p.m12354c1(str2)) {
                    str2 = c9150r3.f38453c;
                }
                if (AbstractC7049p.m12354c1(str2)) {
                    str2 = str8;
                }
                int hashCode = (m15575z.hashCode() & 268435455) + 800000000;
                String concat = "schedule-".concat(m15575z);
                String str12 = !AbstractC7049p.m12354c1(str8) ? str2 : str8;
                String str13 = c9142q3 == null ? c9142q3.f38410d : null;
                String str14 = str13 != null ? str : str13;
                str3 = c9150r3.f38454d;
                if (AbstractC7049p.m12354c1(str3)) {
                    str4 = str3;
                } else {
                    if (c9142q3 == null || (str5 = c9142q3.f38411e) == null) {
                        str5 = "Sports";
                    }
                    str4 = str5;
                }
                String str15 = c9142q3 == null ? c9142q3.f38412f : null;
                String str16 = str15 != null ? str : str15;
                String str17 = c9142q3 == null ? c9142q3.f38413g : null;
                String str18 = str17 != null ? str : str17;
                String m15575z2 = m15575z(AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(str8, str2, AbstractC1147p.m2306R0(arrayList2, " ", null, null, 0, null, C9272e4.f39088t, 30), str3, c9150r3.f38457g), " ", null, null, 0, null, null, 62));
                collection = c9142q3 == null ? c9142q3.f38416j : null;
                if (collection == null) {
                    collection = C1120B.f3914m;
                }
                return new C9142Q3(hashCode, concat, str12, str14, str4, str16, str18, arrayList11, m15575z2, AbstractC1130L.m2242U(linkedHashSet, collection), !c9150r3.m15283b() ? str : m15562k(c9150r3), null, 2048);
            }
        }
        str = "";
        ArrayList m2317c13 = AbstractC1147p.m2317c1(AbstractC1148q.m2347j0(c9142q3), list);
        ArrayList arrayList72 = new ArrayList();
        size = m2317c13.size();
        i8 = 0;
        while (i8 < size) {
        }
        ArrayList arrayList82 = new ArrayList();
        size2 = arrayList72.size();
        i9 = 0;
        while (i9 < size2) {
        }
        ArrayList arrayList92 = new ArrayList();
        size3 = arrayList82.size();
        i10 = 0;
        while (i10 < size3) {
        }
        int i202 = 1;
        Iterable iterable22 = iterable;
        ArrayList m2317c122 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC1147p.m2326l1(iterable22, 1), arrayList92), AbstractC1147p.m2296H0(iterable22, 1));
        ArrayList arrayList102 = new ArrayList();
        size4 = m2317c122.size();
        i11 = 0;
        while (i11 < size4) {
        }
        i12 = 0;
        HashSet hashSet22 = new HashSet();
        ArrayList arrayList112 = new ArrayList();
        size5 = arrayList102.size();
        while (i12 < size5) {
        }
        C9159S3 c9159s322 = (C9159S3) AbstractC1147p.m2301M0(arrayList2);
        if (c9159s322 == null) {
        }
        if (str2 == null) {
        }
        if (AbstractC7049p.m12354c1(str2)) {
        }
        if (AbstractC7049p.m12354c1(str2)) {
        }
        int hashCode2 = (m15575z.hashCode() & 268435455) + 800000000;
        String concat2 = "schedule-".concat(m15575z);
        if (!AbstractC7049p.m12354c1(str8)) {
        }
        if (c9142q3 == null) {
        }
        if (str13 != null) {
        }
        str3 = c9150r3.f38454d;
        if (AbstractC7049p.m12354c1(str3)) {
        }
        if (c9142q3 == null) {
        }
        if (str15 != null) {
        }
        if (c9142q3 == null) {
        }
        if (str17 != null) {
        }
        String m15575z22 = m15575z(AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(str8, str2, AbstractC1147p.m2306R0(arrayList2, " ", null, null, 0, null, C9272e4.f39088t, 30), str3, c9150r3.f38457g), " ", null, null, 0, null, null, 62));
        if (c9142q3 == null) {
        }
        if (collection == null) {
        }
        return new C9142Q3(hashCode2, concat2, str12, str14, str4, str16, str18, arrayList112, m15575z22, AbstractC1130L.m2242U(linkedHashSet, collection), !c9150r3.m15283b() ? str : m15562k(c9150r3), null, 2048);
    }

    /* renamed from: o */
    public static long m15566o(C9150R3 c9150r3, LocalDate localDate) {
        AbstractC5444k.m9028h(c9150r3, "event");
        AbstractC5444k.m9028h(localDate, "fallbackDate");
        Long l8 = c9150r3.f38459i;
        if (l8 != null) {
            return l8.longValue();
        }
        LocalDate localDate2 = c9150r3.f38458h;
        if (localDate2 != null) {
            localDate = localDate2;
        }
        return localDate.mo14121z(LocalTime.parse(c9150r3.f38451a)).mo14138p(ZoneId.m14178of("Europe/London")).toEpochSecond();
    }

    /* renamed from: p */
    public static String m15567p(C9352m4 c9352m4, String str) {
        C12470D c12470d = AbstractC10102f.f43270b;
        if (c12470d == null) {
            c9352m4.getClass();
            AbstractC5444k.m9032l("httpClient");
            throw null;
        }
        c9352m4.getClass();
        C12476J m2010f = c12470d.m19710b(m15553H(str, false)).m2010f();
        try {
            String m15550C = m15550C(m2010f);
            m2010f.close();
            return m15550C;
        } finally {
        }
    }

    /* renamed from: q */
    public static String m15568q(C9177U3 c9177u3) {
        String obj = AbstractC7049p.m12333E1(c9177u3.f38606f).toString();
        Locale locale = Locale.ROOT;
        String m12327g = f39402D.m12327g(AbstractC0203L.m516q(locale, "ROOT", obj, locale, "toLowerCase(...)"), "");
        String m15575z = m15575z(c9177u3.f38605e);
        if (AbstractC7049p.m12354c1(m12327g)) {
            m12327g = m15557c(c9177u3.f38602b);
        }
        return m15575z + "|" + ((Object) m12327g);
    }

    /* renamed from: s */
    public static String m15569s(int i8) {
        Object m7903z;
        try {
            char[] chars = Character.toChars(i8);
            AbstractC5444k.m9027g(chars, "toChars(...)");
            m7903z = new String(chars);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = "";
        }
        return (String) m7903z;
    }

    /* renamed from: t */
    public static boolean m15570t(String str) {
        String m15557c = m15557c(str);
        return AbstractC7049p.m12340O0(m15557c, "espn plus", false) || AbstractC7049p.m12340O0(m15557c, "espnplus", false) || AbstractC7049p.m12340O0(m15557c, "sky sports plus", false) || AbstractC7049p.m12340O0(m15557c, "skysportsplus", false) || AbstractC7049p.m12340O0(m15557c, "peacock", false) || AbstractC7049p.m12340O0(m15557c, "nhl gamecenter", false) || AbstractC7049p.m12340O0(m15557c, "nhl game center", false) || AbstractC7049p.m12340O0(m15557c, "nba gamecenter", false) || AbstractC7049p.m12340O0(m15557c, "nba game center", false) || AbstractC7049p.m12340O0(m15557c, "nba gamepass", false) || AbstractC7049p.m12340O0(m15557c, "nba game pass", false) || AbstractC7049p.m12340O0(m15557c, "nba league pass", false) || AbstractC7049p.m12340O0(m15557c, "nba leaguepass", false) || AbstractC7049p.m12340O0(m15557c, "sportsnet plus", false) || AbstractC7049p.m12340O0(m15557c, "prime video", false) || AbstractC7049p.m12340O0(m15557c, "amazon prime", false) || AbstractC7056w.m12391I0(m15557c, "floracing", false) || AbstractC7056w.m12391I0(m15557c, "flo racing", false) || AbstractC7056w.m12391I0(m15557c, "dirtvision", false) || AbstractC7056w.m12391I0(m15557c, "triller tv", false) || AbstractC7056w.m12391I0(m15557c, "trillertv", false) || AbstractC7056w.m12391I0(m15557c, "ufc fight pass", false) || AbstractC7056w.m12391I0(m15557c, "ufcfightpass", false) || AbstractC7056w.m12391I0(m15557c, "netflix", false) || AbstractC1130L.m2244W("dazn", "dazn usa", "dazn uk", "dazn canada").contains(m15557c) || AbstractC7056w.m12391I0(m15557c, "event ppv", false) || AbstractC7056w.m12391I0(m15557c, "event sd", false) || AbstractC7056w.m12391I0(m15557c, "event hd", false) || AbstractC7056w.m12391I0(m15557c, "backup stream", false);
    }

    /* renamed from: u */
    public static boolean m15571u(C9150R3 c9150r3, long j8) {
        Object m7903z;
        EnumC9351m3 enumC9351m3 = c9150r3.f38460j;
        if (enumC9351m3 == null) {
            try {
                LocalDate localDate = c9150r3.f38458h;
                if (localDate == null) {
                    localDate = LocalDate.now();
                }
                AbstractC5444k.m9025e(localDate);
                m7903z = Long.valueOf(m15566o(c9150r3, localDate));
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            Long l8 = (Long) m7903z;
            if (l8 != null) {
                long longValue = l8.longValue();
                return longValue <= j8 && j8 < m15573w(c9150r3.f38454d) + longValue;
            }
        } else if (enumC9351m3 == EnumC9351m3.f39393m) {
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public static Object m15572v(List list, C9602B4 c9602b4) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31475a, new C9292g4(list, null), c9602b4);
    }

    /* renamed from: w */
    public static long m15573w(String str) {
        AbstractC5444k.m9028h(str, "category");
        switch (str.hashCode()) {
            case -1901016001:
                return str.equals("Motorsport") ? 14400L : 10800L;
            case -1793456901:
                return !str.equals("Tennis") ? 10800L : 18000L;
            case -1656446864:
                return !str.equals("Baseball") ? 10800L : 14400L;
            case -1598014511:
                return !str.equals("Cricket") ? 10800L : 32400L;
            case -1402885117:
                return !str.equals("Cycling") ? 10800L : 18000L;
            case -738329286:
                return !str.equals("Winter Sports") ? 10800L : 18000L;
            case -218001069:
                return !str.equals("Athletics") ? 10800L : 18000L;
            case 2225282:
                return !str.equals("Golf") ? 10800L : 32400L;
            case 459313037:
                return !str.equals("Football") ? 10800L : 14400L;
            case 479023659:
                return !str.equals("Combat Sports") ? 10800L : 21600L;
            case 1185104177:
                return !str.equals("Horse Racing") ? 10800L : 18000L;
            case 1838464481:
                return !str.equals("Equestrian") ? 10800L : 18000L;
            default:
                return 10800L;
        }
    }

    /* renamed from: y */
    public static ArrayList m15574y(C8991t c8991t, C9150R3 c9150r3) {
        ArrayList m15285d = c9150r3.m15285d();
        ArrayList arrayList = new ArrayList();
        Iterator it = m15285d.iterator();
        while (it.hasNext()) {
            C9159S3 c9159s3 = (C9159S3) it.next();
            String m15557c = m15557c(c9159s3.f38506b);
            String str = c9159s3.f38506b;
            boolean m15570t = m15570t(str);
            C1329g c1329g = (C1329g) c8991t.f37639o;
            String str2 = c9159s3.f38505a;
            Iterable iterable = (List) c1329g.get(str2);
            if (iterable == null) {
                iterable = C1157z.f3959m;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                C9142Q3 c9142q3 = (C9142Q3) obj;
                if (AbstractC7049p.m12354c1(str) || AbstractC5444k.m9023c(m15557c(c9142q3.f38409c), m15557c)) {
                    if (!m15570t || AbstractC5444k.m9023c(c9142q3.f38416j, AbstractC12295c.m19518M(str2))) {
                        arrayList2.add(obj);
                    }
                }
            }
            AbstractC1154w.m2361v0(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            arrayList3.add(m15557c(((C9142Q3) obj2).f38409c));
        }
        Set m2337w1 = AbstractC1147p.m2337w1(arrayList3);
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(m15285d, 10));
        int size2 = m15285d.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = m15285d.get(i10);
            i10++;
            arrayList4.add(((C9159S3) obj3).f38506b);
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj4 = arrayList4.get(i11);
            i11++;
            String str3 = (String) obj4;
            if (!AbstractC7049p.m12354c1(str3) && !m15570t(str3)) {
                arrayList5.add(obj4);
            }
        }
        ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
        int size4 = arrayList5.size();
        int i12 = 0;
        while (i12 < size4) {
            Object obj5 = arrayList5.get(i12);
            i12++;
            arrayList6.add(m15557c((String) obj5));
        }
        ArrayList arrayList7 = new ArrayList();
        int size5 = arrayList6.size();
        int i13 = 0;
        while (i13 < size5) {
            Object obj6 = arrayList6.get(i13);
            i13++;
            if (!m2337w1.contains((String) obj6)) {
                arrayList7.add(obj6);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        int size6 = arrayList7.size();
        int i14 = 0;
        while (i14 < size6) {
            Object obj7 = arrayList7.get(i14);
            i14++;
            List list = (List) ((LinkedHashMap) c8991t.f37638n).get((String) obj7);
            C9142Q3 c9142q32 = list != null ? (C9142Q3) AbstractC1147p.m2322h1(list) : null;
            if (c9142q32 != null) {
                arrayList8.add(c9142q32);
            }
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList, arrayList8);
        HashSet hashSet = new HashSet();
        ArrayList arrayList9 = new ArrayList();
        int size7 = m2317c1.size();
        while (i8 < size7) {
            Object obj8 = m2317c1.get(i8);
            i8++;
            if (hashSet.add(Integer.valueOf(((C9142Q3) obj8).f38407a))) {
                arrayList9.add(obj8);
            }
        }
        return arrayList9;
    }

    /* renamed from: z */
    public static String m15575z(String str) {
        Locale locale = Locale.ROOT;
        return AbstractC7049p.m12333E1(f39418i.m12327g(AbstractC0203L.m516q(locale, "ROOT", str, locale, "toLowerCase(...)"), " ")).toString();
    }

    /* renamed from: D */
    public final LinkedHashMap m15576D(boolean z8, List list) {
        AbstractC5444k.m9028h(list, "events");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C9150R3) obj).m15284c()) {
                arrayList.add(obj);
            }
        }
        C8991t c8991t = null;
        if (z8) {
            C9133P3 c9133p3 = f39412c;
            if (c9133p3 == null || !AbstractC5444k.m9023c(c9133p3.f38377d, C9379p4.m15600c())) {
                c9133p3 = null;
            }
            if (c9133p3 != null) {
                c8991t = c9133p3.f38376c;
            }
        }
        return m15577F(arrayList, c8991t);
    }

    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object, java.util.Map] */
    /* renamed from: F */
    public final LinkedHashMap m15577F(List list, C8991t c8991t) {
        List<C9150R3> list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        for (C9150R3 c9150r3 : list2) {
            List m15574y = c8991t != null ? m15574y(c8991t, c9150r3) : null;
            if (m15574y == null) {
                m15574y = C1157z.f3959m;
            }
            arrayList.add(m15565n(c9150r3, (C9142Q3) AbstractC1147p.m2301M0(m15574y), AbstractC1147p.m2296H0(m15574y, 1)));
        }
        int i8 = 0;
        if (!arrayList.isEmpty()) {
            synchronized (this) {
                try {
                    ?? r13 = f39413d;
                    int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
                    if (m2224c0 < 16) {
                        m2224c0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList.get(i9);
                        i9++;
                        linkedHashMap.put(Integer.valueOf(((C9142Q3) obj).f38407a), obj);
                    }
                    f39413d = AbstractC1125G.m2229h0(r13, linkedHashMap);
                    ?? r132 = f39414e;
                    ArrayList m2339y1 = AbstractC1147p.m2339y1(arrayList, list);
                    int m2224c02 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m2339y1, 10));
                    if (m2224c02 < 16) {
                        m2224c02 = 16;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c02);
                    int size2 = m2339y1.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj2 = m2339y1.get(i10);
                        i10++;
                        C0911j c0911j = (C0911j) obj2;
                        linkedHashMap2.put(Integer.valueOf(((C9142Q3) c0911j.f3268m).f38407a), (C9150R3) c0911j.f3269n);
                    }
                    f39414e = AbstractC1125G.m2229h0(r132, linkedHashMap2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ArrayList m2339y12 = AbstractC1147p.m2339y1(list2, arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size3 = m2339y12.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj3 = m2339y12.get(i11);
            i11++;
            if (((C9150R3) ((C0911j) obj3).f3268m).m15283b()) {
                arrayList2.add(obj3);
            }
        }
        int m2224c03 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(m2224c03 >= 16 ? m2224c03 : 16);
        int size4 = arrayList2.size();
        while (i8 < size4) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            C0911j c0911j2 = (C0911j) obj4;
            C9150R3 c9150r32 = (C9150R3) c0911j2.f3268m;
            C9142Q3 c9142q3 = (C9142Q3) c0911j2.f3269n;
            linkedHashMap3.put(c9150r32, m15556a(c9142q3, 1, c9142q3.f38411e));
        }
        return linkedHashMap3;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00dc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15578b(String str, String str2, int i8, int i9, AbstractC3097c abstractC3097c) {
        C9204X3 c9204x3;
        int i10;
        int i11;
        String str3;
        String str4;
        int i12;
        C9133P3 c9133p3;
        C9133P3 c9133p32;
        Set set;
        List list;
        Iterator it;
        int i13;
        int i14;
        String str5;
        String str6;
        List list2;
        long j8;
        long size;
        long j9;
        long size2;
        String str7;
        if (abstractC3097c instanceof C9204X3) {
            c9204x3 = (C9204X3) abstractC3097c;
            int i15 = c9204x3.f38798w;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c9204x3.f38798w = i15 - Integer.MIN_VALUE;
                Object obj = c9204x3.f38796u;
                Object obj2 = EnumC2975a.f10724m;
                i10 = c9204x3.f38798w;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String m15575z = m15575z(str);
                    c9204x3.f38791p = str2;
                    c9204x3.f38792q = m15575z;
                    i11 = i8;
                    c9204x3.f38794s = i11;
                    c9204x3.f38795t = i9;
                    c9204x3.f38798w = 1;
                    Object m15579e = m15579e(c9204x3);
                    if (m15579e != obj2) {
                        str3 = m15575z;
                        obj = m15579e;
                        str4 = str2;
                        i12 = i9;
                    }
                    return obj2;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i13 = c9204x3.f38795t;
                    i14 = c9204x3.f38794s;
                    c9133p32 = c9204x3.f38793r;
                    str5 = c9204x3.f38792q;
                    str6 = c9204x3.f38791p;
                    AbstractC4759u.m7881Y(obj);
                    set = (Set) obj;
                    str4 = str6;
                    str3 = str5;
                    i11 = i14;
                    i12 = i13;
                    if (AbstractC7049p.m12354c1(str3) || !(str4 == null || AbstractC7049p.m12354c1(str4))) {
                        List list3 = c9133p32.f38374a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : list3) {
                            C9142Q3 c9142q3 = (C9142Q3) obj3;
                            if (AbstractC7049p.m12354c1(str3) || AbstractC7049p.m12340O0(c9142q3.f38415i, str3, false)) {
                                if (str4 != null && !AbstractC7049p.m12354c1(str4) && !AbstractC7056w.m12384B0(c9142q3.f38411e, str4, true)) {
                                    Set set2 = c9142q3.f38418l;
                                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                        Iterator it2 = set2.iterator();
                                        while (it2.hasNext()) {
                                            if (set.contains((String) it2.next())) {
                                            }
                                        }
                                    }
                                }
                                arrayList.add(obj3);
                                break;
                            }
                        }
                        list2 = arrayList;
                    } else {
                        list2 = c9133p32.f38374a;
                    }
                    int i16 = i11 >= 1 ? 1 : i11;
                    if (i12 < 1) {
                        i12 = 1;
                    }
                    long j10 = i12;
                    j8 = (i16 - 1) * j10;
                    size = list2.size();
                    if (j8 > size) {
                        j8 = size;
                    }
                    int i17 = (int) j8;
                    j9 = i17 + j10;
                    size2 = list2.size();
                    if (j9 > size2) {
                        j9 = size2;
                    }
                    int i18 = (int) j9;
                    List subList = list2.subList(i17, i18);
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(subList, 10));
                    int i19 = 0;
                    for (Object obj4 : subList) {
                        int i20 = i19 + 1;
                        if (i19 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        C9142Q3 c9142q32 = (C9142Q3) obj4;
                        if (str4 != null) {
                            Set set3 = c9142q32.f38418l;
                            if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                                Iterator it3 = set3.iterator();
                                while (it3.hasNext()) {
                                    if (set.contains((String) it3.next())) {
                                        str7 = str4;
                                        break;
                                    }
                                }
                            }
                            str7 = null;
                            if (str7 != null) {
                                arrayList2.add(m15556a(c9142q32, i19 + i17 + 1, str7));
                                i19 = i20;
                            }
                        }
                        str7 = c9142q32.f38411e;
                        arrayList2.add(m15556a(c9142q32, i19 + i17 + 1, str7));
                        i19 = i20;
                    }
                    return new C9190V7(arrayList2, i16, i18 >= list2.size(), new Integer(list2.size()), 16);
                }
                i12 = c9204x3.f38795t;
                i11 = c9204x3.f38794s;
                str3 = c9204x3.f38792q;
                str4 = c9204x3.f38791p;
                AbstractC4759u.m7881Y(obj);
                c9133p3 = (C9133P3) obj;
                if (str4 != null && !AbstractC7049p.m12354c1(str4)) {
                    list = c9133p3.f38377d;
                    if ((list instanceof Collection) || !list.isEmpty()) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5444k.m9023c(((C9370o4) it.next()).f39535a, "famelack")) {
                                C9290g2 c9290g2 = C9290g2.f39159a;
                                c9204x3.f38791p = str4;
                                c9204x3.f38792q = str3;
                                c9204x3.f38793r = c9133p3;
                                c9204x3.f38794s = i11;
                                c9204x3.f38795t = i12;
                                c9204x3.f38798w = 2;
                                Object m13230k = AbstractC7635F.m13230k(new C9260d2(str4, null), c9204x3);
                                if (m13230k != obj2) {
                                    c9133p32 = c9133p3;
                                    obj = m13230k;
                                    i13 = i12;
                                    i14 = i11;
                                    str5 = str3;
                                    str6 = str4;
                                    set = (Set) obj;
                                    str4 = str6;
                                    str3 = str5;
                                    i11 = i14;
                                    i12 = i13;
                                    if (AbstractC7049p.m12354c1(str3)) {
                                    }
                                    List list32 = c9133p32.f38374a;
                                    ArrayList arrayList3 = new ArrayList();
                                    while (r3.hasNext()) {
                                    }
                                    list2 = arrayList3;
                                    if (i11 >= 1) {
                                    }
                                    if (i12 < 1) {
                                    }
                                    long j102 = i12;
                                    j8 = (i16 - 1) * j102;
                                    size = list2.size();
                                    if (j8 > size) {
                                    }
                                    int i172 = (int) j8;
                                    j9 = i172 + j102;
                                    size2 = list2.size();
                                    if (j9 > size2) {
                                    }
                                    int i182 = (int) j9;
                                    List subList2 = list2.subList(i172, i182);
                                    ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(subList2, 10));
                                    int i192 = 0;
                                    while (r8.hasNext()) {
                                    }
                                    return new C9190V7(arrayList22, i16, i182 >= list2.size(), new Integer(list2.size()), 16);
                                }
                                return obj2;
                            }
                        }
                    }
                }
                c9133p32 = c9133p3;
                set = C1120B.f3914m;
                if (AbstractC7049p.m12354c1(str3)) {
                }
                List list322 = c9133p32.f38374a;
                ArrayList arrayList32 = new ArrayList();
                while (r3.hasNext()) {
                }
                list2 = arrayList32;
                if (i11 >= 1) {
                }
                if (i12 < 1) {
                }
                long j1022 = i12;
                j8 = (i16 - 1) * j1022;
                size = list2.size();
                if (j8 > size) {
                }
                int i1722 = (int) j8;
                j9 = i1722 + j1022;
                size2 = list2.size();
                if (j9 > size2) {
                }
                int i1822 = (int) j9;
                List subList22 = list2.subList(i1722, i1822);
                ArrayList arrayList222 = new ArrayList(AbstractC1149r.m2354q0(subList22, 10));
                int i1922 = 0;
                while (r8.hasNext()) {
                }
                return new C9190V7(arrayList222, i16, i1822 >= list2.size(), new Integer(list2.size()), 16);
            }
        }
        c9204x3 = new C9204X3(this, abstractC3097c);
        Object obj5 = c9204x3.f38796u;
        Object obj22 = EnumC2975a.f10724m;
        i10 = c9204x3.f38798w;
        if (i10 != 0) {
        }
        c9133p3 = (C9133P3) obj5;
        if (str4 != null) {
            list = c9133p3.f38377d;
            if (list instanceof Collection) {
            }
            it = list.iterator();
            while (it.hasNext()) {
            }
        }
        c9133p32 = c9133p3;
        set = C1120B.f3914m;
        if (AbstractC7049p.m12354c1(str3)) {
        }
        List list3222 = c9133p32.f38374a;
        ArrayList arrayList322 = new ArrayList();
        while (r3.hasNext()) {
        }
        list2 = arrayList322;
        if (i11 >= 1) {
        }
        if (i12 < 1) {
        }
        long j10222 = i12;
        j8 = (i16 - 1) * j10222;
        size = list2.size();
        if (j8 > size) {
        }
        int i17222 = (int) j8;
        j9 = i17222 + j10222;
        size2 = list2.size();
        if (j9 > size2) {
        }
        int i18222 = (int) j9;
        List subList222 = list2.subList(i17222, i18222);
        ArrayList arrayList2222 = new ArrayList(AbstractC1149r.m2354q0(subList222, 10));
        int i19222 = 0;
        while (r8.hasNext()) {
        }
        return new C9190V7(arrayList2222, i16, i18222 >= list2.size(), new Integer(list2.size()), 16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0078, code lost:
    
        if (r10.m17199d(r0) == r1) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d4 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:14:0x00c7, B:16:0x00d4, B:18:0x00e0), top: B:12:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0085 A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:41:0x007b, B:43:0x0085, B:49:0x0097), top: B:40:0x007b }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v7, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.List] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15579e(AbstractC3097c abstractC3097c) {
        C9213Y3 c9213y3;
        EnumC2975a enumC2975a;
        int i8;
        C10725c c10725c;
        ?? r02;
        Throwable th;
        C9133P3 c9133p3;
        Object m13230k;
        InterfaceC10723a interfaceC10723a;
        ArrayList arrayList;
        List list;
        try {
            if (abstractC3097c instanceof C9213Y3) {
                c9213y3 = (C9213Y3) abstractC3097c;
                int i9 = c9213y3.f38836t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9213y3.f38836t = i9 - Integer.MIN_VALUE;
                    Object obj = c9213y3.f38834r;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c9213y3.f38836t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C9133P3 c9133p32 = f39412c;
                        if (c9133p32 == null || !AbstractC5444k.m9023c(c9133p32.f38377d, C9379p4.m15600c())) {
                            c9133p32 = null;
                        }
                        if (c9133p32 != null) {
                            return c9133p32;
                        }
                        c10725c = f39416g;
                        c9213y3.f38832p = c10725c;
                        c9213y3.f38836t = 1;
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                list = c9213y3.f38833q;
                                r02 = c9213y3.f38832p;
                                try {
                                    AbstractC4759u.m7881Y(obj);
                                    r02 = r02;
                                    c9133p3 = (C9133P3) obj;
                                    if (!c9133p3.f38374a.isEmpty()) {
                                        C9379p4 c9379p4 = C9379p4.f39575a;
                                        if (AbstractC5444k.m9023c(list, C9379p4.m15600c())) {
                                            f39412c = c9133p3;
                                        }
                                    }
                                    c10725c = r02;
                                    c10725c.m17201f(null);
                                    return c9133p3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ((C10725c) r02).m17201f(null);
                                    throw th;
                                }
                            }
                            List list2 = c9213y3.f38833q;
                            interfaceC10723a = c9213y3.f38832p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                arrayList = list2;
                                C10363e c10363e = AbstractC7655P.f31475a;
                                C9222Z3 c9222z3 = new C9222Z3((List) obj, arrayList, null);
                                c9213y3.f38832p = interfaceC10723a;
                                c9213y3.f38833q = arrayList;
                                c9213y3.f38836t = 3;
                                obj = AbstractC7635F.m13216H(c10363e, c9222z3, c9213y3);
                                if (obj != enumC2975a) {
                                    list = arrayList;
                                    r02 = interfaceC10723a;
                                    c9133p3 = (C9133P3) obj;
                                    if (!c9133p3.f38374a.isEmpty()) {
                                    }
                                    c10725c = r02;
                                    c10725c.m17201f(null);
                                    return c9133p3;
                                }
                                return enumC2975a;
                            } catch (Throwable th3) {
                                th = th3;
                                r02 = interfaceC10723a;
                                ((C10725c) r02).m17201f(null);
                                throw th;
                            }
                        }
                        ?? r22 = c9213y3.f38832p;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = r22;
                    }
                    C9379p4 c9379p42 = C9379p4.f39575a;
                    ArrayList m15600c = C9379p4.m15600c();
                    c9133p3 = f39412c;
                    if (c9133p3 != null) {
                        if (!AbstractC5444k.m9023c(c9133p3.f38377d, m15600c)) {
                            c9133p3 = null;
                        }
                        if (c9133p3 != null) {
                            c10725c.m17201f(null);
                            return c9133p3;
                        }
                    }
                    C9242b4 c9242b4 = new C9242b4(m15600c, null);
                    c9213y3.f38832p = c10725c;
                    c9213y3.f38833q = m15600c;
                    c9213y3.f38836t = 2;
                    m13230k = AbstractC7635F.m13230k(c9242b4, c9213y3);
                    if (m13230k != enumC2975a) {
                        interfaceC10723a = c10725c;
                        obj = m13230k;
                        arrayList = m15600c;
                        C10363e c10363e2 = AbstractC7655P.f31475a;
                        C9222Z3 c9222z32 = new C9222Z3((List) obj, arrayList, null);
                        c9213y3.f38832p = interfaceC10723a;
                        c9213y3.f38833q = arrayList;
                        c9213y3.f38836t = 3;
                        obj = AbstractC7635F.m13216H(c10363e2, c9222z32, c9213y3);
                        if (obj != enumC2975a) {
                        }
                    }
                    return enumC2975a;
                }
            }
            C9379p4 c9379p422 = C9379p4.f39575a;
            ArrayList m15600c2 = C9379p4.m15600c();
            c9133p3 = f39412c;
            if (c9133p3 != null) {
            }
            C9242b4 c9242b42 = new C9242b4(m15600c2, null);
            c9213y3.f38832p = c10725c;
            c9213y3.f38833q = m15600c2;
            c9213y3.f38836t = 2;
            m13230k = AbstractC7635F.m13230k(c9242b42, c9213y3);
            if (m13230k != enumC2975a) {
            }
            return enumC2975a;
        } catch (Throwable th4) {
            r02 = c10725c;
            th = th4;
            ((C10725c) r02).m17201f(null);
            throw th;
        }
        c9213y3 = new C9213Y3(this, abstractC3097c);
        Object obj2 = c9213y3.f38834r;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c9213y3.f38836t;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0144, code lost:
    
        if (r0 == r5) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.List] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15580f(int i8, AbstractC3097c abstractC3097c) {
        C9252c4 c9252c4;
        int i9;
        C9142Q3 c9142q3;
        C9150R3 c9150r3;
        Object obj;
        C9150R3 c9150r32;
        int i10;
        Object m7903z;
        C9150R3 c9150r33;
        C9352m4 c9352m4;
        boolean z8 = true;
        if (abstractC3097c instanceof C9252c4) {
            c9252c4 = (C9252c4) abstractC3097c;
            int i11 = c9252c4.f39003u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9252c4.f39003u = i11 - Integer.MIN_VALUE;
                Object obj2 = c9252c4.f39001s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9252c4.f39003u;
                C1157z c1157z = C1157z.f3959m;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    c9142q3 = (C9142Q3) f39413d.get(new Integer(i8));
                    if (c9142q3 != null) {
                        c9150r3 = (C9150R3) f39414e.get(new Integer(i8));
                        if (c9150r3 == null) {
                            return c9142q3;
                        }
                        ?? r02 = f39415f;
                        AbstractC5444k.m9028h(r02, "guide");
                        if (r02.isEmpty()) {
                            c9150r32 = c9150r3;
                        } else {
                            Iterator it = ((Iterable) r02).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it.next();
                                C9150R3 c9150r34 = (C9150R3) obj;
                                String str = c9150r3.f38462l;
                                if ((!AbstractC7049p.m12354c1(str) && c9150r34.f38462l.equals(str)) || (AbstractC5444k.m9023c(c9150r34.f38452b, c9150r3.f38452b) && AbstractC5444k.m9023c(c9150r34.f38463m, c9150r3.f38463m))) {
                                    break;
                                }
                            }
                            c9150r32 = (C9150R3) obj;
                        }
                        if (c9150r32 == null) {
                            return C9142Q3.m15275a(c9142q3, "This event is no longer in the current schedule.");
                        }
                        if (!c9150r32.m15284c()) {
                            String str2 = c9150r32.f38461k;
                            if (AbstractC7049p.m12354c1(str2)) {
                                str2 = "No active broadcast is listed for this game.";
                            }
                            return C9142Q3.m15275a(c9142q3, str2);
                        }
                        ConcurrentHashMap concurrentHashMap = C9396r3.f39652a;
                        List m7871M = AbstractC4759u.m7871M(c9150r32);
                        LocalDate localDate = c9150r32.f38458h;
                        if (localDate == null) {
                            localDate = LocalDate.now();
                        }
                        AbstractC5444k.m9025e(localDate);
                        c9252c4.f38999q = c9142q3;
                        c9252c4.f39000r = c9150r3;
                        c9252c4.f39003u = 2;
                        obj2 = C9396r3.m15628g(m7871M, localDate, c9252c4);
                    } else {
                        if (800000000 <= i8 && i8 < 1068435456) {
                            return new C9142Q3(i8, AbstractC10303E.m16467u(i8, "expired-event-"), "Scheduled event", "", "Sports", "", "", c1157z, null, null, "This event is no longer in the current schedule.", null, 2816);
                        }
                        c9252c4.f38998p = i8;
                        c9252c4.f39003u = 1;
                        obj2 = m15579e(c9252c4);
                        if (obj2 != enumC2975a) {
                            i10 = i8;
                            return (C9142Q3) ((C9133P3) obj2).f38375b.get(new Integer(i10));
                        }
                    }
                    return enumC2975a;
                }
                if (i9 == 1) {
                    i10 = c9252c4.f38998p;
                    AbstractC4759u.m7881Y(obj2);
                    return (C9142Q3) ((C9133P3) obj2).f38375b.get(new Integer(i10));
                }
                if (i9 != 2) {
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9352m4 = (C9352m4) c9252c4.f39000r;
                    c9150r33 = (C9150R3) c9252c4.f38999q;
                    AbstractC4759u.m7881Y(obj2);
                    C8991t c8991t = ((C9133P3) obj2).f38376c;
                    c9352m4.getClass();
                    ArrayList m15574y = m15574y(c8991t, c9150r33);
                    return m15565n(c9150r33, (C9142Q3) AbstractC1147p.m2301M0(m15574y), AbstractC1147p.m2296H0(m15574y, 1));
                }
                c9150r3 = (C9150R3) c9252c4.f39000r;
                c9142q3 = (C9142Q3) c9252c4.f38999q;
                AbstractC4759u.m7881Y(obj2);
                C9150R3 c9150r35 = (C9150R3) AbstractC1147p.m2321g1((List) obj2);
                long epochSecond = Instant.now().getEpochSecond();
                C9150R3 c9150r36 = (C9150R3) AbstractC1147p.m2307S0(m15554I(epochSecond, AbstractC1147p.m2318d1((Collection) f39415f, c9150r35)));
                if (!c9150r36.m15283b()) {
                    return C9142Q3.m15275a(c9142q3, m15562k(c9150r36));
                }
                int i12 = 0;
                if (!m15571u(c9150r36, epochSecond)) {
                    try {
                        LocalDate localDate2 = c9150r36.f38458h;
                        if (localDate2 == null) {
                            localDate2 = LocalDate.now();
                        }
                        AbstractC5444k.m9025e(localDate2);
                        if (epochSecond >= m15566o(c9150r36, localDate2)) {
                            z8 = false;
                        }
                        m7903z = Boolean.valueOf(z8);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    Object obj3 = Boolean.FALSE;
                    if (m7903z instanceof C0913l) {
                        m7903z = obj3;
                    }
                    return C9142Q3.m15275a(c9142q3, ((Boolean) m7903z).booleanValue() ? "This game has not started yet." : "This scheduled broadcast has ended. Open a current event from the schedule.");
                }
                ArrayList m15285d = c9150r36.m15285d();
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m15285d, 10));
                int size = m15285d.size();
                int i13 = 0;
                while (i13 < size) {
                    Object obj4 = m15285d.get(i13);
                    i13++;
                    arrayList.add(((C9159S3) obj4).f38505a);
                }
                ArrayList m15285d2 = c9150r3.m15285d();
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m15285d2, 10));
                int size2 = m15285d2.size();
                while (i12 < size2) {
                    Object obj5 = m15285d2.get(i12);
                    i12++;
                    arrayList2.add(((C9159S3) obj5).f38505a);
                }
                if (arrayList.equals(arrayList2) && !c9142q3.f38414h.isEmpty() && c9150r3.m15283b()) {
                    return c9142q3;
                }
                c9252c4.f38999q = c9150r36;
                c9252c4.f39000r = this;
                c9252c4.f39003u = 3;
                Object m15579e = m15579e(c9252c4);
                if (m15579e != enumC2975a) {
                    c9150r33 = c9150r36;
                    obj2 = m15579e;
                    c9352m4 = this;
                    C8991t c8991t2 = ((C9133P3) obj2).f38376c;
                    c9352m4.getClass();
                    ArrayList m15574y2 = m15574y(c8991t2, c9150r33);
                    return m15565n(c9150r33, (C9142Q3) AbstractC1147p.m2301M0(m15574y2), AbstractC1147p.m2296H0(m15574y2, 1));
                }
                return enumC2975a;
            }
        }
        c9252c4 = new C9252c4(this, abstractC3097c);
        Object obj22 = c9252c4.f39001s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9252c4.f39003u;
        C1157z c1157z2 = C1157z.f3959m;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15581g(AbstractC3097c abstractC3097c) {
        C9262d4 c9262d4;
        int i8;
        if (abstractC3097c instanceof C9262d4) {
            c9262d4 = (C9262d4) abstractC3097c;
            int i9 = c9262d4.f39041r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9262d4.f39041r = i9 - Integer.MIN_VALUE;
                Object obj = c9262d4.f39039p;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c9262d4.f39041r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9262d4.f39041r = 1;
                    obj = m15579e(c9262d4);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C9133P3) obj).f38374a;
            }
        }
        c9262d4 = new C9262d4(this, abstractC3097c);
        Object obj3 = c9262d4.f39039p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9262d4.f39041r;
        if (i8 != 0) {
        }
        return ((C9133P3) obj3).f38374a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15582r(AbstractC3097c abstractC3097c) {
        C9282f4 c9282f4;
        int i8;
        List list;
        if (abstractC3097c instanceof C9282f4) {
            c9282f4 = (C9282f4) abstractC3097c;
            int i9 = c9282f4.f39129r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9282f4.f39129r = i9 - Integer.MIN_VALUE;
                Object obj = c9282f4.f39127p;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c9282f4.f39129r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9282f4.f39129r = 1;
                    obj = m15581g(c9282f4);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    throw new IllegalStateException("No enabled Live TV source returned playable channels");
                }
                AbstractC5444k.m9028h(list, "channels");
                int i10 = 0;
                if (list.size() > 1200) {
                    List list2 = f39400B;
                    List<String> list3 = list2;
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                    for (String str : list3) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : list) {
                            if (AbstractC5444k.m9023c(((C9142Q3) obj3).f38411e, str)) {
                                arrayList2.add(obj3);
                            }
                        }
                        arrayList.add(arrayList2);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : list) {
                        if (!list2.contains(((C9142Q3) obj4).f38411e)) {
                            arrayList3.add(obj4);
                        }
                    }
                    ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList, AbstractC4759u.m7871M(arrayList3));
                    ArrayList arrayList4 = new ArrayList(1200);
                    int i11 = 0;
                    while (arrayList4.size() < 1200) {
                        int size = m2317c1.size();
                        boolean z8 = false;
                        int i12 = 0;
                        while (i12 < size) {
                            Object obj5 = m2317c1.get(i12);
                            i12++;
                            C9142Q3 c9142q3 = (C9142Q3) AbstractC1147p.m2302N0(i11, (List) obj5);
                            if (c9142q3 != null) {
                                if (arrayList4.size() < 1200) {
                                    arrayList4.add(c9142q3);
                                }
                                z8 = true;
                            }
                        }
                        if (!z8) {
                            break;
                        }
                        i11++;
                    }
                    list = arrayList4;
                }
                List list4 = list;
                ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
                int i13 = 0;
                for (Object obj6 : list4) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C9142Q3 c9142q32 = (C9142Q3) obj6;
                    arrayList5.add(m15556a(c9142q32, i14, c9142q32.f38411e));
                    i13 = i14;
                }
                ArrayList arrayList6 = new ArrayList();
                int size2 = arrayList5.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj7 = arrayList5.get(i15);
                    i15++;
                    if (!AbstractC7049p.m12354c1(((C9132P2) obj7).f38361l)) {
                        arrayList6.add(obj7);
                    }
                }
                List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList6, new C9392r(12)), 6);
                if (m2326l1.isEmpty()) {
                    m2326l1 = AbstractC1147p.m2326l1(arrayList5, 6);
                }
                List list5 = m2326l1;
                List m2326l12 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList5, new C7903K8(8, new C9392r(11))), 30);
                ArrayList arrayList7 = new ArrayList();
                int size3 = arrayList5.size();
                while (i10 < size3) {
                    Object obj8 = arrayList5.get(i10);
                    i10++;
                    if (AbstractC1130L.m2244W("Sports", "News", "Entertainment").contains(((C9132P2) obj8).f38353d)) {
                        arrayList7.add(obj8);
                    }
                }
                List m2326l13 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList7, new C9392r(13)), 30);
                if (m2326l13.isEmpty()) {
                    m2326l13 = AbstractC1147p.m2326l1(arrayList5, 30);
                }
                return new C9199W7(list5, m2326l12, m2326l13, AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList5, new C9392r(14)), 30), arrayList5);
            }
        }
        c9282f4 = new C9282f4(this, abstractC3097c);
        Object obj9 = c9282f4.f39127p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9282f4.f39129r;
        if (i8 != 0) {
        }
        list = (List) obj9;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public final String m15583x(C9370o4 c9370o4) {
        C0913l c0913l;
        C9379p4 c9379p4 = C9379p4.f39575a;
        C9361n4 m15599b = C9379p4.m15599b(c9370o4);
        if (m15599b != null && m15599b.f39479b) {
            return m15599b.f39478a;
        }
        try {
            String m15567p = m15567p(this, c9370o4.f39537c);
            C9379p4.m15598a(m15567p, c9370o4);
            c0913l = m15567p;
        } catch (Throwable th) {
            c0913l = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(c0913l);
        Object obj = c0913l;
        if (m1988a != null) {
            obj = m15599b != null ? m15599b.f39478a : null;
        }
        return (String) obj;
    }
}

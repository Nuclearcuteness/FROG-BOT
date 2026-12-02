package p193W4;

import android.os.SystemClock;
import android.util.LruCache;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p150R4.C3906j3;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p187V7.C5056h;
import p187V7.C5060l;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p196W7.C5470F;
import p205X7.C5682e;
import p222a.AbstractC5852a;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p293h7.InterfaceC7631D;
import p304j$.time.Instant;
import p349o.AbstractC10303E;
import p449z7.C12505z;

/* renamed from: W4.g0 */
/* loaded from: classes3.dex */
public final class C5349g0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f21712q;

    /* renamed from: r */
    public int f21713r;

    /* renamed from: s */
    public final /* synthetic */ C5359i2 f21714s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5349g0(C5359i2 c5359i2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21714s = c5359i2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5349g0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5349g0(this.f21714s, interfaceC2717d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0100, code lost:
    
        if (r0 == r6) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x013b, code lost:
    
        if (r0 == r6) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0244, code lost:
    
        if (r0 == r6) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0436, code lost:
    
        if (r7.equals("mangakakalot") == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0647, code lost:
    
        r0 = new java.net.URI(r14).getPath();
        p195W6.AbstractC5444k.m9027g(r0, "getPath(...)");
        r0 = p266e7.AbstractC7049p.m12375x1('/', r0, r0);
        r3 = p266e7.AbstractC7049p.m12377z1(r14, "/manga/", r14);
        r4 = new org.json.JSONObject(p193W4.C5364k.m8848g(r3 + "/api/manga/" + r0 + "/chapters?limit=-1"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0687, code lost:
    
        if (r4.optBoolean("success") != false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x068b, code lost:
    
        r4 = r4.optJSONObject("data");
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x068f, code lost:
    
        if (r4 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0691, code lost:
    
        r4 = r4.optJSONArray(r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0695, code lost:
    
        if (r4 != null) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0699, code lost:
    
        r5 = p129P.AbstractC3487a.m6345m0(0, r4.length());
        r7 = new java.util.ArrayList();
        r5 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x06ad, code lost:
    
        if (r5.f25940o == false) goto L469;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x06af, code lost:
    
        r8 = r4.optJSONObject(r5.mo2221a());
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x06b7, code lost:
    
        if (r8 == null) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x06b9, code lost:
    
        r7.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x06bd, code lost:
    
        r13 = new java.util.ArrayList();
        r4 = r7.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x06c7, code lost:
    
        if (r5 >= r4) goto L473;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x06c9, code lost:
    
        r8 = r7.get(r5);
        r5 = r5 + 1;
        r8 = (org.json.JSONObject) r8;
        r9 = r8.optString("chapter_slug");
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x06dd, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1(r9) != false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e0, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x06e1, code lost:
    
        if (r9 != null) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x06e3, code lost:
    
        r15 = r35;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0709, code lost:
    
        if (r10 == null) goto L475;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x070b, code lost:
    
        r13.add(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x070e, code lost:
    
        r35 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x06e7, code lost:
    
        r8 = r8.optString("chapter_name", "Chapter");
        p195W6.AbstractC5444k.m9027g(r8, "optString(...)");
        r11 = new java.lang.StringBuilder();
        r11.append(r3);
        r11.append("/manga/");
        r11.append(r0);
        r15 = r35;
        r10 = new p193W4.C5411w(r8, p188W.AbstractC5147m.m8448s(r11, r15, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0643, code lost:
    
        if (r7.equals("mangabat") == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x07bb, code lost:
    
        if (r4 == null) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x08c4, code lost:
    
        if (((java.lang.Boolean) r0).booleanValue() == false) goto L326;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0319 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.util.ArrayList] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5359i2 c5359i2;
        String str;
        String str2;
        JSONArray optJSONArray;
        Collection arrayList;
        C5411w c5411w;
        JSONObject optJSONObject;
        JSONArray optJSONArray2;
        ArrayList arrayList2;
        C5411w c5411w2;
        int i8;
        JSONArray jSONArray;
        String str3;
        String str4;
        String str5;
        String str6;
        Object m7903z;
        String optString;
        Object next;
        String str7;
        JSONObject optJSONObject2;
        String str8;
        int i9;
        JSONArray jSONArray2;
        int i10;
        C5306U c5306u;
        C5407u2 c5407u2;
        String str9;
        Object m8756c;
        C5395r2 c5395r2;
        Object m8756c2;
        Object m8756c3;
        C5411w c5411w3;
        String str10;
        String m8267c0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i11 = this.f21713r;
        C5359i2 c5359i22 = this.f21714s;
        if (i11 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5371l2 c5371l2 = C5371l2.f21793a;
            boolean m8865e = C5371l2.m8865e(c5359i22.f21757c);
            C1157z c1157z = C1157z.f3959m;
            if (!m8865e) {
                return c1157z;
            }
            LruCache lruCache = C5257D0.f21195p;
            String str11 = c5359i22.f21756b;
            C0911j c0911j = (C0911j) lruCache.get(str11);
            if (c0911j != null) {
                if (SystemClock.elapsedRealtime() - ((Number) c0911j.f3268m).longValue() >= 300000) {
                    c0911j = null;
                }
                if (c0911j != null) {
                    return c0911j.f3269n;
                }
            }
            String str12 = c5359i22.f21757c;
            c5359i2 = c5359i22;
            str = "chapters";
            str2 = "";
            if (!AbstractC5444k.m9023c(str12, "qi") && !AbstractC5444k.m9023c(str12, "mangadex") && !AbstractC5444k.m9023c(str12, "vortex") && !AbstractC5444k.m9023c(str12, "demon") && !AbstractC5444k.m9023c(str12, "flame") && !AbstractC5444k.m9023c(str12, "asura") && !AbstractC5444k.m9023c(str12, "mangabat") && !AbstractC5444k.m9023c(str12, "mangakakalot") && !AbstractC5444k.m9023c(str12, "mangak")) {
                c5306u = AbstractC5309V.f21480a;
                c5306u.getClass();
                if (AbstractC5444k.m9023c(str12, "king-of-shojo")) {
                    this.f21712q = c5306u;
                    this.f21713r = 1;
                    m8756c3 = C5257D0.m8756c(str11, this);
                } else if (AbstractC5444k.m9023c(str12, "qtoon")) {
                    c5395r2 = C5395r2.f21931a;
                    this.f21712q = c5395r2;
                    this.f21713r = 2;
                    m8756c2 = C5257D0.m8756c(str11, this);
                } else if (AbstractC5444k.m9023c(str12, "tcb")) {
                    C5257D0 c5257d0 = C5257D0.f21180a;
                    List m8757d = C5257D0.m8757d(C5257D0.m8765m(str11));
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : m8757d) {
                        if (AbstractC7056w.m12391I0((String) ((C0911j) obj2).f3269n, "/chapters/", false)) {
                            arrayList3.add(obj2);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList3.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj3 = arrayList3.get(i12);
                        i12++;
                        if (hashSet.add((String) ((C0911j) obj3).f3269n)) {
                            arrayList4.add(obj3);
                        }
                    }
                    arrayList = new ArrayList(AbstractC1149r.m2354q0(arrayList4, 10));
                    int size2 = arrayList4.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        Object obj4 = arrayList4.get(i13);
                        i13++;
                        C0911j c0911j2 = (C0911j) obj4;
                        arrayList.add(new C5411w((String) c0911j2.f3268m, "https://tcbonepiecechapters.com" + c0911j2.f3269n));
                    }
                } else if (AbstractC5444k.m9023c(str12, "weeb")) {
                    c5407u2 = C5407u2.f22003a;
                    AbstractC5444k.m9028h(str11, "url");
                    C12505z m8875a = C5407u2.m8875a(str11, "series");
                    if (m8875a != null) {
                        C12505z m19796k = C5407u2.f22004b.m19796k("series/" + m8875a.f52737f.get(1) + "/full-chapter-list");
                        if (m19796k != null) {
                            str9 = m19796k.f52740i;
                            if (str9 != null) {
                                throw new IllegalStateException("Invalid Weeb Central series");
                            }
                            this.f21712q = c5407u2;
                            this.f21713r = 3;
                            m8756c = C5257D0.m8756c(str9, this);
                        }
                    }
                    str9 = null;
                    if (str9 != null) {
                    }
                } else if (AbstractC5444k.m9023c(str12, "park")) {
                    C7047n c7047n = new C7047n("<a href=\"(/read/[^\"]+)\" title=\"([^\"]+)\"");
                    C5257D0 c5257d02 = C5257D0.f21180a;
                    arrayList = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(C7047n.m12321c(c7047n, C5257D0.m8765m(str11)), new C5325a0(2)), new C5325a0(3)));
                } else if (AbstractC5444k.m9023c(str12, "read")) {
                    C7047n c7047n2 = new C7047n("<li class=\"wp-manga-chapter[^\"]*\"[^>]*>.*?<a href=\"(https://www\\.mangaread\\.org/manga/[^\"]+/)\"[^>]*>\\s*([^<]+)", EnumC7048o.f28391p);
                    C5257D0 c5257d03 = C5257D0.f21180a;
                    arrayList = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(C7047n.m12321c(c7047n2, C5257D0.m8765m(str11)), new C5325a0(4)), new C5325a0(5)));
                } else {
                    AbstractC5444k.m9028h(str12, "kind");
                    if (AbstractC7056w.m12391I0(str12, "custom-madara:", false)) {
                        C5257D0 c5257d04 = C5257D0.f21180a;
                        arrayList = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(new C7047n("<li[^>]*class=[\"'][^\"']*wp-manga-chapter[^\"']*[\"'][^>]*>.*?<a[^>]*href=[\"']([^\"']+)[\"'][^>]*>(.*?)</a>", EnumC7048o.f28391p), C5257D0.m8765m(str11)), new C5321Z(c5359i2)), C5353h0.f21722t));
                        c5359i2 = c5359i2;
                    }
                    arrayList = c1157z;
                }
                return enumC2975a;
            }
            C5364k c5364k = C5364k.f21771a;
            c5359i2 = c5359i2;
            String str13 = "url";
            String str14 = "/chapters/";
            String str15 = ".0";
            String str16 = "number";
            String str17 = "/";
            switch (str12.hashCode()) {
                case -1081429193:
                    if (str12.equals("mangak")) {
                        JSONObject optJSONObject3 = new JSONObject(C5364k.m8848g("https://api.mangak.io/titles/" + AbstractC7049p.m12375x1('#', str11, str11) + "/chapters")).optJSONObject("data");
                        if (optJSONObject3 != null && (optJSONArray = optJSONObject3.optJSONArray(str)) != null) {
                            C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                            ArrayList arrayList5 = new ArrayList();
                            C6433e it = m6345m0.iterator();
                            while (it.f25940o) {
                                JSONObject optJSONObject4 = optJSONArray.optJSONObject(it.mo2221a());
                                if (optJSONObject4 != null) {
                                    arrayList5.add(optJSONObject4);
                                }
                            }
                            arrayList = new ArrayList();
                            int size3 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size3) {
                                Object obj5 = arrayList5.get(i14);
                                i14++;
                                JSONObject jSONObject = (JSONObject) obj5;
                                String str18 = str13;
                                String optString2 = jSONObject.optString(str18);
                                AbstractC5444k.m9025e(optString2);
                                if (!AbstractC7049p.m12371t1(optString2, '/')) {
                                    optString2 = null;
                                }
                                if (optString2 == null) {
                                    c5411w = null;
                                } else {
                                    String optString3 = jSONObject.optString("name", "Chapter");
                                    AbstractC5444k.m9027g(optString3, "optString(...)");
                                    c5411w = new C5411w(optString3, "https://mangak.io".concat(optString2));
                                }
                                if (c5411w != null) {
                                    arrayList.add(c5411w);
                                }
                                str13 = str18;
                            }
                            break;
                        }
                    }
                    arrayList = c1157z;
                    break;
                case -810705746:
                    if (str12.equals("vortex") && (optJSONObject = new JSONObject(C5364k.m8848g("https://api.vortexscans.org/api/chapters?postId=".concat(AbstractC7049p.m12375x1('#', str11, str11)))).optJSONObject("post")) != null && (optJSONArray2 = optJSONObject.optJSONArray(str)) != null) {
                        C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                        arrayList2 = new ArrayList();
                        C6433e it2 = m6345m02.iterator();
                        while (it2.f25940o) {
                            JSONObject optJSONObject5 = optJSONArray2.optJSONObject(it2.mo2221a());
                            if (optJSONObject5 == null || optJSONObject5.optBoolean("isLocked") || !optJSONObject5.optBoolean("isAccessible", true) || optJSONObject5.optBoolean("isPermanentlyLocked") || optJSONObject5.optBoolean("isLockedByCoins") || optJSONObject5.optBoolean("isShortLinkLocked")) {
                                c5411w2 = null;
                            } else {
                                String optString4 = optJSONObject5.optString(str16);
                                AbstractC5444k.m9027g(optString4, "optString(...)");
                                String m12364m1 = AbstractC7049p.m12364m1(optString4, str15);
                                String optString5 = optJSONObject5.optString("title");
                                AbstractC5444k.m9025e(optString5);
                                if (AbstractC7049p.m12354c1(optString5) || optString5.equals("null")) {
                                    optString5 = null;
                                }
                                String concat = optString5 != null ? " - ".concat(optString5) : null;
                                if (concat == null) {
                                    concat = str2;
                                }
                                c5411w2 = new C5411w(AbstractC5147m.m8443n("Chapter ", m12364m1, concat), AbstractC10303E.m16467u(optJSONObject5.getInt("id"), "https://api.vortexscans.org/api/chapter?chapterId="));
                            }
                            if (c5411w2 != null) {
                                arrayList2.add(c5411w2);
                            }
                        }
                        arrayList = arrayList2;
                        break;
                    }
                    arrayList = c1157z;
                    break;
                case 3608:
                    String str19 = str15;
                    if (str12.equals("qi")) {
                        String path = new URI(str11).getPath();
                        AbstractC5444k.m9027g(path, "getPath(...)");
                        String m12375x1 = AbstractC7049p.m12375x1('/', path, path);
                        arrayList2 = new ArrayList();
                        int i15 = 1;
                        while (true) {
                            JSONObject jSONObject2 = new JSONObject(C5364k.m8848g("https://api.qimanga.com/api/v1/series/" + m12375x1 + "/chapters?page=" + i15 + "&perPage=100&sort=desc"));
                            int optInt = jSONObject2.optInt("totalPages", 1);
                            if (optInt > 12) {
                                optInt = 12;
                            }
                            JSONArray optJSONArray3 = jSONObject2.optJSONArray("data");
                            if (optJSONArray3 != null) {
                                int length = optJSONArray3.length();
                                int i16 = i15;
                                int i17 = 0;
                                while (i17 < length) {
                                    int i18 = length;
                                    JSONObject optJSONObject6 = optJSONArray3.optJSONObject(i17);
                                    if (optJSONObject6 == null) {
                                        i8 = i17;
                                    } else {
                                        i8 = i17;
                                        if (!optJSONObject6.optBoolean("requiresPurchase")) {
                                            jSONArray = optJSONArray3;
                                            if (AbstractC5444k.m9023c(optJSONObject6.optString("publishStatus"), "PUBLIC")) {
                                                String optString6 = optJSONObject6.optString(str16);
                                                AbstractC5444k.m9027g(optString6, "optString(...)");
                                                String m12364m12 = AbstractC7049p.m12364m1(optString6, str19);
                                                String optString7 = optJSONObject6.optString("title");
                                                AbstractC5444k.m9025e(optString7);
                                                if (AbstractC7049p.m12354c1(optString7) || optString7.equals("null")) {
                                                    optString7 = null;
                                                }
                                                String concat2 = optString7 != null ? " - ".concat(optString7) : null;
                                                if (concat2 == null) {
                                                    concat2 = str2;
                                                }
                                                str3 = str19;
                                                arrayList2.add(new C5411w(AbstractC5147m.m8443n("Chapter ", m12364m12, concat2), AbstractC5147m.m8444o("https://api.qimanga.com/api/v1/series/", m12375x1, str14, optJSONObject6.getString("slug"))));
                                                i17 = i8 + 1;
                                                length = i18;
                                                optJSONArray3 = jSONArray;
                                                str19 = str3;
                                            }
                                            str3 = str19;
                                            i17 = i8 + 1;
                                            length = i18;
                                            optJSONArray3 = jSONArray;
                                            str19 = str3;
                                        }
                                    }
                                    jSONArray = optJSONArray3;
                                    str3 = str19;
                                    i17 = i8 + 1;
                                    length = i18;
                                    optJSONArray3 = jSONArray;
                                    str19 = str3;
                                }
                                String str20 = str19;
                                i15 = i16 + 1;
                                if (i15 <= optInt) {
                                    str19 = str20;
                                }
                            }
                        }
                        arrayList = arrayList2;
                        break;
                    }
                    arrayList = c1157z;
                    break;
                case 93123570:
                    if (str12.equals("asura")) {
                        arrayList = new ArrayList();
                        int i19 = 0;
                        while (true) {
                            JSONArray optJSONArray4 = new JSONObject(C5364k.m8848g(str11 + "/chapters?offset=" + i19 + "&limit=200")).optJSONArray("data");
                            if (optJSONArray4 == null) {
                                break;
                            } else {
                                int length2 = optJSONArray4.length();
                                int i20 = 0;
                                while (i20 < length2) {
                                    JSONObject optJSONObject7 = optJSONArray4.optJSONObject(i20);
                                    if (optJSONObject7 != null && !optJSONObject7.optBoolean("is_premium")) {
                                        String optString8 = optJSONObject7.optString("early_access_until");
                                        AbstractC5444k.m9025e(optString8);
                                        if (!AbstractC7049p.m12354c1(optString8) && !optString8.equals("null")) {
                                            try {
                                                m7903z = Boolean.valueOf(Instant.parse(optString8).isAfter(Instant.now()));
                                            } catch (Throwable th) {
                                                m7903z = AbstractC4759u.m7903z(th);
                                            }
                                            Object obj6 = Boolean.FALSE;
                                            if (m7903z instanceof C0913l) {
                                                m7903z = obj6;
                                            }
                                            break;
                                        }
                                        str4 = str16;
                                        String optString9 = optJSONObject7.optString(str4);
                                        AbstractC5444k.m9027g(optString9, "optString(...)");
                                        str5 = str15;
                                        String m12364m13 = AbstractC7049p.m12364m1(optString9, str5);
                                        str6 = str14;
                                        arrayList.add(new C5411w("Chapter ".concat(m12364m13), AbstractC5147m.m8428G(str11, str6, m12364m13)));
                                        i20++;
                                        str16 = str4;
                                        str15 = str5;
                                        str14 = str6;
                                    }
                                    str6 = str14;
                                    str5 = str15;
                                    str4 = str16;
                                    i20++;
                                    str16 = str4;
                                    str15 = str5;
                                    str14 = str6;
                                }
                                String str21 = str14;
                                String str22 = str15;
                                String str23 = str16;
                                i19 += optJSONArray4.length();
                                if (optJSONArray4.length() == 200 && i19 < 1200) {
                                    str16 = str23;
                                    str15 = str22;
                                    str14 = str21;
                                }
                            }
                        }
                    }
                    arrayList = c1157z;
                    break;
                case 95469291:
                    if (str12.equals("demon")) {
                        arrayList = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(C7047n.m12321c(C5364k.f21778h, C5364k.m8848g(str11)), new C3906j3(21)), new C3906j3(22)), C5336d.f21618t));
                        break;
                    }
                    arrayList = c1157z;
                    break;
                case 97513267:
                    if (str12.equals("flame")) {
                        String path2 = new URI(str11).getPath();
                        AbstractC5444k.m9027g(path2, "getPath(...)");
                        String m12375x12 = AbstractC7049p.m12375x1('/', path2, path2);
                        JSONArray jSONArray3 = C5364k.m8850i("series/" + m12375x12 + ".json?id=" + m12375x12).getJSONObject("pageProps").getJSONArray(str);
                        C6434f m6345m03 = AbstractC3487a.m6345m0(0, jSONArray3.length());
                        ArrayList arrayList6 = new ArrayList();
                        C6433e it3 = m6345m03.iterator();
                        while (it3.f25940o) {
                            JSONObject optJSONObject8 = jSONArray3.optJSONObject(it3.mo2221a());
                            if (optJSONObject8 != null) {
                                arrayList6.add(optJSONObject8);
                            }
                        }
                        arrayList = new ArrayList(AbstractC1149r.m2354q0(arrayList6, 10));
                        int size4 = arrayList6.size();
                        int i21 = 0;
                        while (i21 < size4) {
                            Object obj7 = arrayList6.get(i21);
                            int i22 = i21 + 1;
                            JSONObject jSONObject3 = (JSONObject) obj7;
                            String optString10 = jSONObject3.optString("chapter");
                            AbstractC5444k.m9027g(optString10, "optString(...)");
                            Double m12381w0 = AbstractC7055v.m12381w0(optString10);
                            ArrayList arrayList7 = arrayList6;
                            if (m12381w0 != null) {
                                double doubleValue = m12381w0.doubleValue();
                                if (doubleValue % 1.0d == 0.0d) {
                                    optString = String.valueOf((int) doubleValue);
                                    break;
                                } else {
                                    optString = String.valueOf(doubleValue);
                                    break;
                                }
                            }
                            optString = jSONObject3.optString("chapter");
                            String optString11 = jSONObject3.optString("title");
                            AbstractC5444k.m9025e(optString11);
                            if (AbstractC7049p.m12354c1(optString11) || optString11.equals("null")) {
                                optString11 = null;
                            }
                            String concat3 = optString11 != null ? " - ".concat(optString11) : null;
                            if (concat3 == null) {
                                concat3 = str2;
                            }
                            arrayList.add(new C5411w(AbstractC5147m.m8443n("Chapter ", optString, concat3), AbstractC5147m.m8444o("https://flamecomics.xyz/series/", m12375x12, str17, jSONObject3.getString("token"))));
                            arrayList6 = arrayList7;
                            i21 = i22;
                        }
                        break;
                    }
                    arrayList = c1157z;
                    break;
                case 128625633:
                    break;
                case 128627683:
                    if (str12.equals("mangadex")) {
                        String path3 = new URI(str11).getPath();
                        AbstractC5444k.m9027g(path3, "getPath(...)");
                        String m12375x13 = AbstractC7049p.m12375x1('/', path3, path3);
                        ArrayList arrayList8 = new ArrayList();
                        int i23 = 0;
                        while (true) {
                            JSONObject jSONObject4 = new JSONObject(C5364k.m8849h("https://api.mangadex.org/manga/" + m12375x13 + "/feed?limit=500&offset=" + i23 + "&translatedLanguage%5B%5D=en&includeFutureUpdates=0&order%5Bchapter%5D=asc"));
                            JSONArray optJSONArray5 = jSONObject4.optJSONArray("data");
                            if (optJSONArray5 != null) {
                                int optInt2 = jSONObject4.optInt("total", optJSONArray5.length());
                                int i24 = 0;
                                for (int length3 = optJSONArray5.length(); i24 < length3; length3 = i10) {
                                    JSONObject optJSONObject9 = optJSONArray5.optJSONObject(i24);
                                    if (optJSONObject9 == null || (optJSONObject2 = optJSONObject9.optJSONObject("attributes")) == null) {
                                        str8 = m12375x13;
                                        i9 = i23;
                                        jSONArray2 = optJSONArray5;
                                    } else {
                                        str8 = m12375x13;
                                        if (optJSONObject2.optBoolean("isUnavailable") || optJSONObject2.optInt("pages") <= 0) {
                                            i9 = i23;
                                        } else {
                                            i9 = i23;
                                            String optString12 = optJSONObject2.optString("externalUrl");
                                            AbstractC5444k.m9025e(optString12);
                                            if (AbstractC7049p.m12354c1(optString12) || optString12.equals("null")) {
                                                String optString13 = optJSONObject2.optString("chapter");
                                                AbstractC5444k.m9025e(optString13);
                                                if (AbstractC7049p.m12354c1(optString13) || optString13.equals("null")) {
                                                    optString13 = null;
                                                }
                                                jSONArray2 = optJSONArray5;
                                                String optString14 = optJSONObject2.optString("title");
                                                AbstractC5444k.m9025e(optString14);
                                                if (AbstractC7049p.m12354c1(optString14) || optString14.equals("null")) {
                                                    optString14 = null;
                                                }
                                                if (optString13 != null && optString14 != null) {
                                                    optString14 = AbstractC5147m.m8444o("Chapter ", optString13, " - ", optString14);
                                                } else if (optString13 != null) {
                                                    optString14 = "Chapter ".concat(optString13);
                                                } else if (optString14 == null) {
                                                    optString14 = "Oneshot";
                                                }
                                                String optString15 = optJSONObject9.optString("id");
                                                AbstractC5444k.m9025e(optString15);
                                                if (!AbstractC7049p.m12354c1(optString15)) {
                                                    i10 = length3;
                                                    arrayList8.add(new C0911j(new C5411w(optString14, "https://api.mangadex.org/at-home/server/".concat(optString15)), Integer.valueOf(optJSONObject2.optInt("pages"))));
                                                    i24++;
                                                    m12375x13 = str8;
                                                    i23 = i9;
                                                    optJSONArray5 = jSONArray2;
                                                }
                                            }
                                        }
                                        jSONArray2 = optJSONArray5;
                                    }
                                    i10 = length3;
                                    i24++;
                                    m12375x13 = str8;
                                    i23 = i9;
                                    optJSONArray5 = jSONArray2;
                                }
                                String str24 = m12375x13;
                                i23 = optJSONArray5.length() + i23;
                                if (i23 < optInt2 && i23 < 10000) {
                                    m12375x13 = str24;
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int size5 = arrayList8.size();
                        int i25 = 0;
                        while (i25 < size5) {
                            Object obj8 = arrayList8.get(i25);
                            i25++;
                            String str25 = ((C5411w) ((C0911j) obj8).f3268m).f22017a;
                            EnumC7048o enumC7048o = EnumC7048o.f28389n;
                            Pattern compile = Pattern.compile("Chapter\\s+([^\\s-]+)", C2792A.m5099a(2));
                            AbstractC5444k.m9027g(compile, "compile(...)");
                            AbstractC5444k.m9028h(str25, "input");
                            Matcher matcher = compile.matcher(str25);
                            AbstractC5444k.m9027g(matcher, "matcher(...)");
                            C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str25);
                            if (m6403k != null && (str7 = (String) ((C1127I) m6403k.m12317a()).get(1)) != null) {
                                str25 = str7;
                            }
                            Object obj9 = linkedHashMap.get(str25);
                            if (obj9 == null) {
                                obj9 = AbstractC5147m.m8453x(str25, linkedHashMap);
                            }
                            ((List) obj9).add(obj8);
                        }
                        Collection values = linkedHashMap.values();
                        arrayList = new ArrayList();
                        Iterator it4 = values.iterator();
                        while (it4.hasNext()) {
                            Iterator it5 = ((List) it4.next()).iterator();
                            if (it5.hasNext()) {
                                next = it5.next();
                                if (it5.hasNext()) {
                                    int intValue = ((Number) ((C0911j) next).f3269n).intValue();
                                    do {
                                        Object next2 = it5.next();
                                        int intValue2 = ((Number) ((C0911j) next2).f3269n).intValue();
                                        if (intValue < intValue2) {
                                            next = next2;
                                            intValue = intValue2;
                                        }
                                    } while (it5.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            C0911j c0911j3 = (C0911j) next;
                            C5411w c5411w4 = c0911j3 != null ? (C5411w) c0911j3.f3268m : null;
                            if (c5411w4 != null) {
                                arrayList.add(c5411w4);
                            }
                        }
                        break;
                    }
                    arrayList = c1157z;
                    break;
                case 1954992241:
                    break;
                default:
                    arrayList = c1157z;
                    break;
            }
        } else if (i11 == 1) {
            C5306U c5306u2 = (C5306U) this.f21712q;
            AbstractC4759u.m7881Y(obj);
            c5306u = c5306u2;
            c5359i2 = c5359i22;
            m8756c3 = obj;
            String str26 = (String) m8756c3;
            c5306u.getClass();
            AbstractC5444k.m9028h(str26, "html");
            arrayList = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(c5306u.f21469c, str26), new C5300S(c5306u, 0)), C5303T.f21462t));
        } else if (i11 == 2) {
            c5395r2 = (C5395r2) this.f21712q;
            AbstractC4759u.m7881Y(obj);
            m8756c2 = obj;
            c5359i2 = c5359i22;
            String str27 = (String) m8756c2;
            c5395r2.getClass();
            AbstractC5444k.m9028h(str27, "html");
            arrayList = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(C5395r2.f21937g, str27), new C5325a0(21)), C5391q2.f21919t));
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C5407u2 c5407u22 = (C5407u2) this.f21712q;
            AbstractC4759u.m7881Y(obj);
            c5407u2 = c5407u22;
            str = "chapters";
            str2 = "";
            c5359i2 = c5359i22;
            m8756c = obj;
            String str28 = (String) m8756c;
            c5407u2.getClass();
            AbstractC5444k.m9028h(str28, "html");
            String str29 = str2;
            C5056h m9043a = C5470F.m9043a(str28, str29);
            m9043a.getClass();
            C5682e m9657T = AbstractC5852a.m9657T("a[href]", m9043a);
            AbstractC5444k.m9027g(m9657T, "select(...)");
            ArrayList arrayList9 = new ArrayList();
            int size6 = m9657T.size();
            int i26 = 0;
            while (i26 < size6) {
                Object obj10 = m9657T.get(i26);
                i26++;
                C5060l c5060l = (C5060l) obj10;
                C5407u2 c5407u23 = C5407u2.f22003a;
                String mo8283h = c5060l.mo8283h("href");
                AbstractC5444k.m9027g(mo8283h, "attr(...)");
                String str30 = str;
                C12505z m8875a2 = C5407u2.m8875a(mo8283h, str30);
                if (m8875a2 != null) {
                    C5060l m9658U = AbstractC5852a.m9658U(".grow > span, [data-chapter-title]", c5060l);
                    String obj11 = (m9658U == null || (m8267c0 = m9658U.m8267c0()) == null) ? null : AbstractC7049p.m12333E1(m8267c0).toString();
                    if (obj11 == null) {
                        obj11 = str29;
                    }
                    if (AbstractC7049p.m12354c1(obj11)) {
                        String m8266b0 = c5060l.m8266b0();
                        AbstractC5444k.m9027g(m8266b0, "ownText(...)");
                        obj11 = AbstractC7049p.m12333E1(m8266b0).toString();
                    }
                    if (AbstractC7049p.m12354c1(obj11)) {
                        C5682e m9657T2 = AbstractC5852a.m9657T("span", c5060l);
                        AbstractC5444k.m9027g(m9657T2, "select(...)");
                        int size7 = m9657T2.size();
                        int i27 = 0;
                        while (true) {
                            if (i27 >= size7) {
                                str10 = null;
                                break;
                            }
                            Object obj12 = m9657T2.get(i27);
                            i27++;
                            String m8266b02 = ((C5060l) obj12).m8266b0();
                            AbstractC5444k.m9027g(m8266b02, "ownText(...)");
                            str10 = AbstractC7049p.m12333E1(m8266b02).toString();
                            if (AbstractC7049p.m12354c1(str10)) {
                                str10 = null;
                            }
                            if (str10 != null) {
                                break;
                            }
                        }
                        obj11 = str10 == null ? str29 : str10;
                    }
                    if (AbstractC7049p.m12354c1(obj11)) {
                        obj11 = null;
                    }
                    if (obj11 != null) {
                        c5411w3 = new C5411w(obj11, m8875a2.f52740i);
                        if (c5411w3 == null) {
                            arrayList9.add(c5411w3);
                        }
                        str = str30;
                    }
                }
                c5411w3 = null;
                if (c5411w3 == null) {
                }
                str = str30;
            }
            HashSet hashSet2 = new HashSet();
            arrayList = new ArrayList();
            int size8 = arrayList9.size();
            int i28 = 0;
            while (i28 < size8) {
                Object obj13 = arrayList9.get(i28);
                i28++;
                if (hashSet2.add(((C5411w) obj13).f22018b)) {
                    arrayList.add(obj13);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            C5257D0.f21195p.put(c5359i2.f21756b, new C0911j(new Long(SystemClock.elapsedRealtime()), arrayList));
        }
        return arrayList;
    }
}

package p320k5;

import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaPage;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.WatchedFilter;
import java.io.Serializable;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import p008B.AbstractC0203L;
import p020C2.C0444d;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.C0916o;
import p041E6.C0917p;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1127I;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p068H7.C1497g;
import p091K4.C2110I4;
import p091K4.C2379c1;
import p100L4.C2792A;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p125O4.C3391h2;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p189W0.C5179E;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p239b5.C6365P;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p259d7.C6901l;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p266e7.InterfaceC7037d;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p300i5.C7903K8;
import p300i5.C8077d6;
import p304j$.time.Instant;
import p304j$.time.OffsetDateTime;
import p304j$.time.Year;
import p304j$.time.ZoneOffset;
import p304j$.util.Map;
import p304j$.util.concurrent.ConcurrentHashMap;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;
import p442z0.AbstractC12295c;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12487h;

/* renamed from: k5.f0 */
/* loaded from: classes3.dex */
public final class C9278f0 {

    /* renamed from: d */
    public static long f39113d;

    /* renamed from: a */
    public static final C9278f0 f39110a = new C9278f0();

    /* renamed from: b */
    public static final ConcurrentHashMap f39111b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final C10725c f39112c = new C10725c();

    /* renamed from: e */
    public static final C5179E f39114e = new C5179E(20);

    /* renamed from: f */
    public static final C0916o f39115f = AbstractC12295c.m19507B(new C6365P(20));

    /* renamed from: g */
    public static final C2110I4 f39116g = new C2110I4(128, 0.75f, true, 2);

    /* renamed from: h */
    public static final Set f39117h = AbstractC1130L.m2244W("hanime", "hentaihaven", "hstream");

    /* renamed from: i */
    public static final List f39118i = AbstractC1148q.m2345h0(new C9365o("New", "/"), new C9365o("Doujinshi", "/category/doujinshi/"), new C9365o("Manga", "/category/manga/"), new C9365o("Comic", "/tag/comic/"), new C9365o("Full Color", "/tag/full-color/"));

    /* JADX WARN: Removed duplicated region for block: B:12:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15410B(String str, boolean z8, List list, C9132P2 c9132p2, boolean z9, AbstractC3097c abstractC3097c) {
        C9173U c9173u;
        int i8;
        List list2;
        C9132P2 c9132p22;
        JSONObject optJSONObject;
        String m15414G;
        String m15414G2;
        StreamItem streamItem;
        String m15411C;
        boolean z10 = z9;
        if (abstractC3097c instanceof C9173U) {
            c9173u = (C9173U) abstractC3097c;
            int i9 = c9173u.f38587t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9173u.f38587t = i9 - Integer.MIN_VALUE;
                Object obj = c9173u.f38586s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9173u.f38587t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String m8442m = AbstractC5147m.m8442m(z10 ? "https://cum.st" : "https://coomer.st", str);
                    c9173u.f38583p = list;
                    c9173u.f38584q = c9132p2;
                    c9173u.f38585r = z10;
                    c9173u.f38587t = 1;
                    obj = m15426n(m8442m, true, z8, c9173u);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    list2 = list;
                    c9132p22 = c9132p2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = c9173u.f38585r;
                    c9132p22 = c9173u.f38584q;
                    list2 = c9173u.f38583p;
                    AbstractC4759u.m7881Y(obj);
                }
                JSONObject jSONObject = new JSONObject((String) obj);
                optJSONObject = jSONObject.optJSONObject("post");
                if (optJSONObject == null) {
                    optJSONObject = jSONObject;
                }
                m15414G = m15414G(optJSONObject, "id");
                m15414G2 = m15414G(optJSONObject, "creatorId");
                if (AbstractC7049p.m12354c1(m15414G2)) {
                    m15414G2 = m15414G(optJSONObject, "user");
                }
                if ((AbstractC7049p.m12354c1(m15414G) && !m15414G.equals(list2.get(3))) || (!AbstractC7049p.m12354c1(m15414G2) && !m15414G2.equals(list2.get(2)))) {
                    throw new IllegalArgumentException("The post identity changed.");
                }
                if (!z10) {
                    return m15422h(c9132p22.f38361l, m15434w(optJSONObject));
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject("post");
                if (optJSONObject2 == null) {
                    optJSONObject2 = jSONObject;
                }
                C1326d m7859A = AbstractC4759u.m7859A();
                JSONObject optJSONObject3 = optJSONObject2.optJSONObject("file");
                if (optJSONObject3 != null) {
                    String optString = optJSONObject3.optString("path");
                    AbstractC5444k.m9027g(optString, "optString(...)");
                    if (AbstractC7049p.m12354c1(optString)) {
                        optJSONObject3 = null;
                    }
                    if (optJSONObject3 != null) {
                        m7859A.add(optJSONObject3);
                    }
                }
                JSONArray optJSONArray = optJSONObject2.optJSONArray("attachments");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                int length = optJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject optJSONObject4 = optJSONArray.optJSONObject(i10);
                    if (optJSONObject4 != null) {
                        m7859A.add(optJSONObject4);
                    }
                }
                C1326d m7898t = AbstractC4759u.m7898t(m7859A);
                HashMap hashMap = new HashMap();
                Iterator it = AbstractC1148q.m2345h0("previews", "attachments", "videos").iterator();
                while (it.hasNext()) {
                    JSONArray optJSONArray2 = jSONObject.optJSONArray((String) it.next());
                    if (optJSONArray2 == null) {
                        optJSONArray2 = new JSONArray();
                    }
                    int length2 = optJSONArray2.length();
                    for (int i11 = 0; i11 < length2; i11++) {
                        JSONObject optJSONObject5 = optJSONArray2.optJSONObject(i11);
                        if (optJSONObject5 != null) {
                            String optString2 = optJSONObject5.optString("path");
                            String optString3 = optJSONObject5.optString("server");
                            AbstractC5444k.m9025e(optString2);
                            if (!AbstractC7049p.m12354c1(optString2)) {
                                AbstractC5444k.m9025e(optString3);
                                if (AbstractC7056w.m12391I0(optString3, "https://", false)) {
                                    hashMap.put(optString2, optString3);
                                }
                            }
                        }
                    }
                }
                ListIterator listIterator = m7898t.listIterator(0);
                while (true) {
                    C1325c c1325c = (C1325c) listIterator;
                    if (!c1325c.hasNext()) {
                        break;
                    }
                    JSONObject jSONObject2 = (JSONObject) c1325c.next();
                    String optString4 = jSONObject2.optString("server");
                    AbstractC5444k.m9025e(optString4);
                    if (AbstractC7056w.m12391I0(optString4, "https://", false)) {
                        hashMap.put(jSONObject2.optString("path"), optString4);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator2 = m7898t.listIterator(0);
                while (true) {
                    C1325c c1325c2 = (C1325c) listIterator2;
                    if (!c1325c2.hasNext()) {
                        break;
                    }
                    Object next = c1325c2.next();
                    if (hashSet.add(((JSONObject) next).optString("path"))) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj2 = arrayList.get(i12);
                    i12++;
                    String optString5 = ((JSONObject) obj2).optString("path");
                    if (!m15431t(optString5)) {
                        optString5 = null;
                    }
                    if (optString5 == null) {
                        m15411C = null;
                    } else {
                        m15411C = m15411C(hashMap, optString5);
                        linkedHashMap.put(m15411C, "https://coomer.st/thumbnail/data".concat(optString5));
                    }
                    if (m15411C != null) {
                        arrayList2.add(m15411C);
                    }
                }
                List m2295G0 = AbstractC1147p.m2295G0(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList.size();
                int i13 = 0;
                while (i13 < size2) {
                    Object obj3 = arrayList.get(i13);
                    i13++;
                    JSONObject jSONObject3 = (JSONObject) obj3;
                    String optString6 = jSONObject3.optString("path");
                    if (!m15433v(optString6)) {
                        optString6 = null;
                    }
                    if (optString6 == null) {
                        streamItem = null;
                    } else {
                        String m15411C2 = m15411C(hashMap, optString6);
                        String optString7 = jSONObject3.optString("name");
                        if (AbstractC7049p.m12354c1(optString7)) {
                            optString7 = "Original";
                        }
                        String str2 = optString7;
                        C9347m c9347m = C9347m.f39369a;
                        streamItem = new StreamItem(m15411C2, "mp4", str2, C9347m.m15543a(jSONObject3), "https://coomer.st/", true, null, null, null, AbstractC1125G.m2226e0(new C0911j("Referer", "https://coomer.st/"), new C0911j("User-Agent", "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Mobile Safari/537.36")), true, 0L, null, null, 14592, null);
                    }
                    if (streamItem != null) {
                        arrayList3.add(streamItem);
                    }
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                int size3 = arrayList3.size();
                int i14 = 0;
                while (i14 < size3) {
                    Object obj4 = arrayList3.get(i14);
                    i14++;
                    if (hashSet2.add(((StreamItem) obj4).getUrl())) {
                        arrayList4.add(obj4);
                    }
                }
                return new C9277f(m2295G0, arrayList4, linkedHashMap, C1119A.f3913m);
            }
        }
        c9173u = new C9173U(abstractC3097c);
        Object obj5 = c9173u.f38586s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9173u.f38587t;
        if (i8 != 0) {
        }
        JSONObject jSONObject4 = new JSONObject((String) obj5);
        optJSONObject = jSONObject4.optJSONObject("post");
        if (optJSONObject == null) {
        }
        m15414G = m15414G(optJSONObject, "id");
        m15414G2 = m15414G(optJSONObject, "creatorId");
        if (AbstractC7049p.m12354c1(m15414G2)) {
        }
        if (AbstractC7049p.m12354c1(m15414G)) {
        }
        if (!z10) {
        }
    }

    /* renamed from: C */
    public static final String m15411C(HashMap hashMap, String str) {
        String str2 = (String) hashMap.get(str);
        if (str2 == null) {
            str2 = "https://coomer.st";
        }
        return AbstractC5147m.m8428G(AbstractC7049p.m12336H1(str2, '/'), "/data", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0072 -> B:12:0x007b). Please report as a decompilation issue!!! */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15412E(List list, C5457x c5457x, C5457x c5457x2, C5457x c5457x3, boolean z8, AbstractC3097c abstractC3097c) {
        C9238b0 c9238b0;
        int i8;
        C5457x c5457x4;
        C5457x c5457x5;
        boolean z9;
        Iterator it;
        C9238b0 c9238b02;
        C5457x c5457x6;
        Object m7903z;
        EnumC2975a enumC2975a;
        C0900B c0900b;
        C5457x c5457x7;
        boolean z10;
        C9238b0 c9238b03;
        Object m7903z2;
        Object obj;
        String str;
        Object obj2;
        String str2;
        Object obj3;
        int i9 = 1;
        if (abstractC3097c instanceof C9238b0) {
            c9238b0 = (C9238b0) abstractC3097c;
            int i10 = c9238b0.f38954v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9238b0.f38954v = i10 - Integer.MIN_VALUE;
                Object obj4 = c9238b0.f38953u;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c9238b0.f38954v;
                C0900B c0900b2 = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj4);
                    c5457x4 = c5457x2;
                    c5457x5 = c5457x3;
                    z9 = z8;
                    it = list.iterator();
                    c9238b02 = c9238b0;
                    c5457x6 = c5457x;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z11 = c9238b0.f38952t;
                    Iterator it2 = c9238b0.f38951s;
                    C5457x c5457x8 = c9238b0.f38950r;
                    C5457x c5457x9 = c9238b0.f38949q;
                    C5457x c5457x10 = c9238b0.f38948p;
                    try {
                        AbstractC4759u.m7881Y(obj4);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    m7903z = (C9374p) obj4;
                    C5457x c5457x11 = c5457x9;
                    C9238b0 c9238b04 = c9238b0;
                    c5457x6 = c5457x10;
                    it = it2;
                    C5457x c5457x12 = c5457x8;
                    boolean z12 = z11;
                    c5457x4 = c5457x11;
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null && c5457x12.f22113m == null) {
                        c5457x12.f22113m = m1988a;
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    C9374p c9374p = (C9374p) m7903z;
                    if (c9374p != null) {
                        enumC2975a = enumC2975a2;
                        c0900b = c0900b2;
                        c5457x7 = c5457x12;
                        z10 = z12;
                        c9238b03 = c9238b04;
                    } else {
                        C9347m c9347m = C9347m.f39369a;
                        String str3 = c9374p.f39559a;
                        ArrayList arrayList = new ArrayList();
                        char c6 = 1;
                        char c8 = 0;
                        enumC2975a = enumC2975a2;
                        Iterator it3 = AbstractC1148q.m2345h0(new C0911j("Auto · HLS", "setVideoHLS"), new C0911j("High", "setVideoUrlHigh"), new C0911j("Data saver", "setVideoUrlLow")).iterator();
                        while (true) {
                            Iterator it4 = it3;
                            if (!it3.hasNext()) {
                                break;
                            }
                            C0900B c0900b3 = c0900b2;
                            C0911j c0911j = (C0911j) it4.next();
                            C5457x c5457x13 = c5457x12;
                            String str4 = (String) c0911j.f3268m;
                            boolean z13 = z12;
                            String m8442m = AbstractC5147m.m8442m((String) c0911j.f3269n, "\\s*\\(\\s*(?:'([^']+)'|\\\"([^\\\"]+)\\\")\\s*\\)");
                            C9238b0 c9238b05 = c9238b04;
                            EnumC7048o[] enumC7048oArr = new EnumC7048o[2];
                            enumC7048oArr[c8] = EnumC7048o.f28389n;
                            enumC7048oArr[c6] = EnumC7048o.f28391p;
                            Set m2244W = AbstractC1130L.m2244W(enumC7048oArr);
                            AbstractC5444k.m9028h(m8442m, "pattern");
                            Iterator it5 = m2244W.iterator();
                            int i11 = 0;
                            while (it5.hasNext()) {
                                i11 |= ((EnumC7048o) ((InterfaceC7037d) it5.next())).f28393m;
                            }
                            Pattern compile = Pattern.compile(m8442m, C2792A.m5099a(i11));
                            AbstractC5444k.m9027g(compile, "compile(...)");
                            Matcher matcher = compile.matcher(str3);
                            AbstractC5444k.m9027g(matcher, "matcher(...)");
                            C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str3);
                            if (m6403k != null) {
                                Iterator it6 = AbstractC1147p.m2296H0(m6403k.m12317a(), 1).iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        obj3 = null;
                                        break;
                                    }
                                    obj3 = it6.next();
                                    if (!AbstractC7049p.m12354c1((String) obj3)) {
                                        break;
                                    }
                                }
                                str2 = (String) obj3;
                            } else {
                                str2 = null;
                            }
                            C9347m.m15547e(arrayList, str4, str2);
                            it3 = it4;
                            z12 = z13;
                            c9238b04 = c9238b05;
                            c5457x12 = c5457x13;
                            c0900b2 = c0900b3;
                            c6 = 1;
                            c8 = 0;
                        }
                        c0900b = c0900b2;
                        c5457x7 = c5457x12;
                        z10 = z12;
                        c9238b03 = c9238b04;
                        for (C0911j c0911j2 : AbstractC1148q.m2345h0(new C0911j("Auto · HLS", AbstractC1148q.m2345h0("hls", "hlsUrl", "videoHLS")), new C0911j("High", AbstractC1148q.m2345h0("videoUrlHigh", "contentUrl", "videoUrl")), new C0911j("Data saver", AbstractC4759u.m7871M("videoUrlLow")))) {
                            String str5 = (String) c0911j2.f3268m;
                            for (String str6 : (List) c0911j2.f3269n) {
                                AbstractC5444k.m9028h(str6, "literal");
                                String quote = Pattern.quote(str6);
                                AbstractC5444k.m9027g(quote, "quote(...)");
                                String m8443n = AbstractC5147m.m8443n("[\\\"']", quote, "[\\\"']\\s*:\\s*(?:'([^']+)'|\\\"([^\\\"]+)\\\")");
                                Set m2244W2 = AbstractC1130L.m2244W(EnumC7048o.f28389n, EnumC7048o.f28391p);
                                AbstractC5444k.m9028h(m8443n, "pattern");
                                Iterator it7 = m2244W2.iterator();
                                int i12 = 0;
                                while (it7.hasNext()) {
                                    i12 |= ((EnumC7048o) ((InterfaceC7037d) it7.next())).f28393m;
                                }
                                Pattern compile2 = Pattern.compile(m8443n, C2792A.m5099a(i12));
                                AbstractC5444k.m9027g(compile2, "compile(...)");
                                Matcher matcher2 = compile2.matcher(str3);
                                AbstractC5444k.m9027g(matcher2, "matcher(...)");
                                C7045l m6403k2 = AbstractC3488b.m6403k(matcher2, 0, str3);
                                if (m6403k2 != null) {
                                    Iterator it8 = AbstractC1147p.m2296H0(m6403k2.m12317a(), 1).iterator();
                                    while (true) {
                                        if (!it8.hasNext()) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = it8.next();
                                        if (!AbstractC7049p.m12354c1((String) obj2)) {
                                            break;
                                        }
                                    }
                                    str = (String) obj2;
                                } else {
                                    str = null;
                                }
                                C9347m.m15547e(arrayList, str5, str);
                            }
                        }
                        C6901l c6901l = new C6901l(C7047n.m12321c(new C7047n("<source\\b[^>]*\\bsrc\\s*=\\s*(?:'([^']+)'|\\\"([^\\\"]+)\\\")[^>]*>", AbstractC1130L.m2244W(EnumC7048o.f28389n, EnumC7048o.f28391p)), str3));
                        while (c6901l.hasNext()) {
                            Iterator it9 = AbstractC1147p.m2296H0(((C7045l) c6901l.next()).m12317a(), 1).iterator();
                            while (true) {
                                if (!it9.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it9.next();
                                if (!AbstractC7049p.m12354c1((String) obj)) {
                                    break;
                                }
                            }
                            C9347m.m15547e(arrayList, "Direct", (String) obj);
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C6901l c6901l2 = new C6901l(C7047n.m12321c(C9347m.f39376h, str3));
                        while (c6901l2.hasNext()) {
                            try {
                                m7903z2 = new JSONTokener((String) ((C1127I) ((C7045l) c6901l2.next()).m12317a()).get(1)).nextValue();
                            } catch (Throwable th2) {
                                m7903z2 = AbstractC4759u.m7903z(th2);
                            }
                            if (m7903z2 instanceof C0913l) {
                                m7903z2 = null;
                            }
                            C9347m.m15544b(linkedHashMap, m7903z2);
                        }
                        if (!linkedHashMap.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
                            int size = arrayList.size();
                            int i13 = 0;
                            while (i13 < size) {
                                Object obj5 = arrayList.get(i13);
                                i13++;
                                C9317j c9317j = (C9317j) obj5;
                                String str7 = (String) linkedHashMap.get(c9317j.f39261b);
                                String str8 = c9317j.f39260a;
                                AbstractC5444k.m9028h(str8, "label");
                                arrayList2.add(new C9317j(str8, c9317j.f39261b, str7));
                            }
                            arrayList = arrayList2;
                        }
                        if (!arrayList.isEmpty()) {
                            c5457x6.f22113m = c9374p;
                            c5457x4.f22113m = arrayList;
                            return c0900b;
                        }
                    }
                    z9 = z10;
                    c9238b02 = c9238b03;
                    enumC2975a2 = enumC2975a;
                    c5457x5 = c5457x7;
                    c0900b2 = c0900b;
                    i9 = 1;
                    if (it.hasNext()) {
                        String str9 = (String) it.next();
                        C9278f0 c9278f0 = f39110a;
                        try {
                        } catch (Throwable th3) {
                            Iterator it10 = it;
                            c5457x10 = c5457x6;
                            c9238b0 = c9238b02;
                            c5457x9 = c5457x4;
                            z11 = z9;
                            c5457x8 = c5457x5;
                            it2 = it10;
                            m7903z = AbstractC4759u.m7903z(th3);
                        }
                        c9238b02.f38948p = c5457x6;
                        c9238b02.f38949q = c5457x4;
                        c9238b02.f38950r = c5457x5;
                        c9238b02.f38951s = it;
                        c9238b02.f38952t = z9;
                        c9238b02.f38954v = i9;
                        obj4 = c9278f0.m15444p(str9, z9, c9238b02);
                        if (obj4 == enumC2975a2) {
                            return enumC2975a2;
                        }
                        Iterator it11 = it;
                        c5457x10 = c5457x6;
                        c9238b0 = c9238b02;
                        c5457x9 = c5457x4;
                        z11 = z9;
                        c5457x8 = c5457x5;
                        it2 = it11;
                        m7903z = (C9374p) obj4;
                        C5457x c5457x112 = c5457x9;
                        C9238b0 c9238b042 = c9238b0;
                        c5457x6 = c5457x10;
                        it = it2;
                        C5457x c5457x122 = c5457x8;
                        boolean z122 = z11;
                        c5457x4 = c5457x112;
                        Throwable m1988a2 = C0914m.m1988a(m7903z);
                        if (m1988a2 != null) {
                            c5457x122.f22113m = m1988a2;
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        C9374p c9374p2 = (C9374p) m7903z;
                        if (c9374p2 != null) {
                        }
                        z9 = z10;
                        c9238b02 = c9238b03;
                        enumC2975a2 = enumC2975a;
                        c5457x5 = c5457x7;
                        c0900b2 = c0900b;
                        i9 = 1;
                        if (it.hasNext()) {
                            return c0900b2;
                        }
                    }
                }
            }
        }
        c9238b0 = new C9238b0(abstractC3097c);
        Object obj42 = c9238b0.f38953u;
        EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
        i8 = c9238b0.f38954v;
        C0900B c0900b22 = C0900B.f3255a;
        if (i8 != 0) {
        }
    }

    /* renamed from: F */
    public static int m15413F(String str, String str2) {
        int hashCode = ((str + "|" + str2).hashCode() & 1073741823) | 1073741824;
        if (hashCode < 1) {
            return 1;
        }
        return hashCode;
    }

    /* renamed from: G */
    public static String m15414G(JSONObject jSONObject, String str) {
        String obj;
        Object opt = jSONObject.opt(str);
        String str2 = null;
        if (opt != null) {
            if (opt == JSONObject.NULL) {
                opt = null;
            }
            if (opt != null && (obj = opt.toString()) != null && !obj.equalsIgnoreCase("null")) {
                str2 = obj;
            }
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: I */
    public static /* synthetic */ Serializable m15415I(int i8, int i9, AbstractC3103i abstractC3103i) {
        C9278f0 c9278f0 = f39110a;
        String str = (i9 & 2) != 0 ? null : "Popular";
        if ((i9 & 4) != 0) {
            i8 = 1;
        }
        return c9278f0.m15440H(i8, abstractC3103i, "popular", str);
    }

    /* renamed from: a */
    public static final ArrayList m15416a() {
        Set set = f39117h;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            String str = (String) obj;
            C9366o0 c9366o0 = C9366o0.f39506a;
            if (C9366o0.m15587b(str) && !((Set) ((C9528m0) C2880c2.f10225c2.f40064m).getValue()).contains(str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m15417b(ArrayList arrayList, AbstractC3097c abstractC3097c) {
        C9401s c9401s;
        int i8;
        LinkedHashMap linkedHashMap;
        C9227a c9227a;
        String str;
        ArrayList arrayList2 = arrayList;
        if (abstractC3097c instanceof C9401s) {
            c9401s = (C9401s) abstractC3097c;
            int i9 = c9401s.f39681s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9401s.f39681s = i9 - Integer.MIN_VALUE;
                Object obj = c9401s.f39680r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9401s.f39681s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList2.get(i10);
                        i10++;
                        if (AbstractC7056w.m12391I0(((C9132P2) obj2).f38365p, "models-public|", false)) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj3 = arrayList3.get(i11);
                        i11++;
                        C9227a m15592c = AbstractC9375p0.m15592c((C9132P2) obj3);
                        if (m15592c != null) {
                            arrayList4.add(m15592c);
                        }
                    }
                    List<Map.Entry> m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(AbstractC3656a.m6814u(new C0444d(4, arrayList4)).entrySet(), new C7903K8(3, new C9392r(0))), 12);
                    ArrayList arrayList5 = new ArrayList();
                    for (Map.Entry entry : m2326l1) {
                        int size3 = arrayList2.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size3) {
                                c9227a = null;
                                break;
                            }
                            Object obj4 = arrayList2.get(i12);
                            i12++;
                            c9227a = AbstractC9375p0.m15592c((C9132P2) obj4);
                            if (c9227a == null || !AbstractC5444k.m9023c(c9227a.m15385b(), entry.getKey())) {
                                c9227a = null;
                            }
                            if (c9227a != null) {
                                break;
                            }
                        }
                        if (c9227a != null) {
                            arrayList5.add(c9227a);
                        }
                    }
                    linkedHashMap = new LinkedHashMap();
                    C9428v c9428v = new C9428v(arrayList5, linkedHashMap, null);
                    c9401s.f39678p = arrayList2;
                    c9401s.f39679q = linkedHashMap;
                    c9401s.f39681s = 1;
                    if (AbstractC7635F.m13230k(c9428v, c9401s) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LinkedHashMap linkedHashMap2 = c9401s.f39679q;
                    List list = c9401s.f39678p;
                    AbstractC4759u.m7881Y(obj);
                    linkedHashMap = linkedHashMap2;
                    arrayList2 = list;
                }
                ArrayList<C9132P2> arrayList6 = arrayList2;
                ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(arrayList6, 10));
                for (C9132P2 c9132p2 : arrayList6) {
                    if (AbstractC7056w.m12391I0(c9132p2.f38365p, "models-public|", false)) {
                        C9227a m15592c2 = AbstractC9375p0.m15592c(c9132p2);
                        if (m15592c2 != null) {
                            str = (String) linkedHashMap.get(m15592c2.m15385b());
                            if (str == null) {
                                str = (String) f39111b.get(m15592c2.m15385b());
                            }
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            str = "";
                        }
                        if (!AbstractC7049p.m12354c1(str)) {
                            c9132p2 = C9132P2.m15267a(c9132p2, null, null, null, 0, 0, null, null, null, null, null, null, AbstractC7049p.m12363l1(str, "@"), 0, null, null, 16646143);
                        }
                    }
                    arrayList7.add(c9132p2);
                }
                return arrayList7;
            }
        }
        c9401s = new C9401s(abstractC3097c);
        Object obj5 = c9401s.f39680r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9401s.f39681s;
        if (i8 != 0) {
        }
        ArrayList<C9132P2> arrayList62 = arrayList2;
        ArrayList arrayList72 = new ArrayList(AbstractC1149r.m2354q0(arrayList62, 10));
        while (r0.hasNext()) {
        }
        return arrayList72;
    }

    /* renamed from: c */
    public static final C9199W7 m15418c(C9278f0 c9278f0, List list, List list2, List list3, boolean z8) {
        int i8 = 1;
        c9278f0.getClass();
        List list4 = list2;
        List list5 = list3;
        ArrayList m15596g = AbstractC9375p0.m15596g(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(list, list4), list5));
        if (z8 && m15596g.isEmpty()) {
            throw new IllegalStateException("18+ sources are temporarily unavailable");
        }
        return new C9199W7(AbstractC1147p.m2326l1(m15430s(AbstractC1147p.m2326l1(list, 3), AbstractC1147p.m2326l1(list4, 3), AbstractC1147p.m2326l1(list5, 3)), 9), AbstractC1147p.m2326l1(m15596g, 36), AbstractC1147p.m2326l1(m15430s(list2, list, list3), 36), AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(m15596g, new C9392r(i8)), 36), m15596g);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|7|(1:(1:(3:11|12|13)(2:30|31))(3:32|33|34))(6:35|(3:37|(1:39)|(1:41))|42|43|(3:45|(1:47)|34)(1:49)|48)|14|(1:16)|17|(2:19|(1:21))|(1:24)|(2:26|27)(1:29)))|54|6|7|(0)(0)|14|(0)|17|(0)|(0)|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c2, code lost:
    
        if (r14 == r4) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f8, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0110, code lost:
    
        throw r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d8 A[Catch: Exception -> 0x0036, CancellationException -> 0x00f8, TryCatch #2 {CancellationException -> 0x00f8, Exception -> 0x0036, blocks: (B:12:0x0031, B:13:0x00c5, B:14:0x00cc, B:16:0x00d8, B:17:0x00de, B:19:0x00ed, B:33:0x0043, B:34:0x0098, B:42:0x0061, B:45:0x0073, B:49:0x00a0), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ed A[Catch: Exception -> 0x0036, CancellationException -> 0x00f8, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00f8, Exception -> 0x0036, blocks: (B:12:0x0031, B:13:0x00c5, B:14:0x00cc, B:16:0x00d8, B:17:0x00de, B:19:0x00ed, B:33:0x0043, B:34:0x0098, B:42:0x0061, B:45:0x0073, B:49:0x00a0), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15419d(C9227a c9227a, AbstractC3097c abstractC3097c) {
        C9155S c9155s;
        int i8;
        String str;
        JSONObject jSONObject;
        String optString;
        String m15171b;
        C9278f0 c9278f0 = f39110a;
        if (abstractC3097c instanceof C9155S) {
            c9155s = (C9155S) abstractC3097c;
            int i9 = c9155s.f38487r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9155s.f38487r = i9 - Integer.MIN_VALUE;
                Object obj = c9155s.f38486q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9155s.f38487r;
                ConcurrentHashMap concurrentHashMap = f39111b;
                str = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str2 = (String) concurrentHashMap.get(c9227a.m15385b());
                    if (str2 != null) {
                        if (AbstractC7049p.m12354c1(str2)) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            return str2;
                        }
                    }
                    boolean m9023c = AbstractC5444k.m9023c(c9227a.f38889c, "models-cumst");
                    String str3 = c9227a.f38888b;
                    String str4 = c9227a.f38887a;
                    if (m9023c) {
                        String str5 = "https://cum.st/api/v1/" + str4 + "/user/" + m15425k(str3) + "/profile";
                        c9155s.f38485p = c9227a;
                        c9155s.f38487r = 1;
                        obj = m15427o(c9278f0, str5, c9155s, 6);
                        if (obj == enumC2975a) {
                        }
                        jSONObject = new JSONObject((String) obj);
                    } else {
                        String str6 = "https://coomer.st/api/v1/" + str4 + "/user/" + m15425k(str3) + "/profile";
                        c9155s.f38485p = c9227a;
                        c9155s.f38487r = 2;
                        obj = m15427o(c9278f0, str6, c9155s, 4);
                    }
                    return enumC2975a;
                }
                if (i8 == 1) {
                    c9227a = c9155s.f38485p;
                    AbstractC4759u.m7881Y(obj);
                    jSONObject = new JSONObject((String) obj);
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9227a = c9155s.f38485p;
                    AbstractC4759u.m7881Y(obj);
                    jSONObject = new JSONObject((String) obj);
                }
                optString = jSONObject.optString("displayName");
                if (AbstractC7049p.m12354c1(optString)) {
                    optString = jSONObject.optString("name");
                }
                AbstractC5444k.m9027g(optString, "ifBlank(...)");
                m15171b = AbstractC9053G4.m15171b(optString);
                if (!AbstractC7049p.m12354c1(m15171b)) {
                    if (!m15171b.equalsIgnoreCase(c9227a.f38888b)) {
                        str = m15171b;
                    }
                }
                if (str != null) {
                    concurrentHashMap.put(c9227a.m15385b(), str);
                }
                return str != null ? AbstractC7049p.m12363l1(c9227a.m15384a(), "@") : str;
            }
        }
        c9155s = new C9155S(abstractC3097c);
        Object obj2 = c9155s.f38486q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9155s.f38487r;
        ConcurrentHashMap concurrentHashMap2 = f39111b;
        str = null;
        if (i8 != 0) {
        }
        optString = jSONObject.optString("displayName");
        if (AbstractC7049p.m12354c1(optString)) {
        }
        AbstractC5444k.m9027g(optString, "ifBlank(...)");
        m15171b = AbstractC9053G4.m15171b(optString);
        if (!AbstractC7049p.m12354c1(m15171b)) {
        }
        if (str != null) {
        }
        if (str != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x032c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0294  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList m15420e(C9278f0 c9278f0, String str, int i8) {
        JSONArray optJSONArray;
        Object obj;
        int i9;
        int i10;
        JSONArray jSONArray;
        Object m7903z;
        C6433e c6433e;
        int optInt;
        C9132P2 c9132p2;
        c9278f0.getClass();
        String obj2 = AbstractC7049p.m12333E1(str).toString();
        int i11 = 0;
        if (AbstractC7056w.m12391I0(obj2, "[", false)) {
            optJSONArray = new JSONArray(obj2);
        } else {
            optJSONArray = new JSONObject(obj2).optJSONArray("posts");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, Math.min(optJSONArray.length(), 50));
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            int mo2221a = it.mo2221a();
            JSONObject optJSONObject = optJSONArray.optJSONObject(mo2221a);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("id");
                AbstractC5444k.m9025e(optString);
                String str2 = !AbstractC7049p.m12354c1(optString) ? optString : null;
                if (str2 != null) {
                    String optString2 = optJSONObject.optString("user");
                    AbstractC5444k.m9025e(optString2);
                    String str3 = !AbstractC7049p.m12354c1(optString2) ? optString2 : null;
                    if (str3 != null) {
                        String optString3 = optJSONObject.optString("service");
                        AbstractC5444k.m9025e(optString3);
                        String str4 = !AbstractC7049p.m12354c1(optString3) ? optString3 : null;
                        if (str4 != null) {
                            C1326d m7859A = AbstractC4759u.m7859A();
                            JSONObject optJSONObject2 = optJSONObject.optJSONObject("file");
                            if (optJSONObject2 != null) {
                                String optString4 = optJSONObject2.optString("path");
                                AbstractC5444k.m9027g(optString4, "optString(...)");
                                if (AbstractC7049p.m12354c1(optString4)) {
                                    optJSONObject2 = null;
                                }
                                if (optJSONObject2 != null) {
                                    m7859A.add(optJSONObject2);
                                }
                            }
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray("attachments");
                            if (optJSONArray2 == null) {
                                optJSONArray2 = new JSONArray();
                            }
                            int length = optJSONArray2.length();
                            for (int i12 = 0; i12 < length; i12++) {
                                JSONObject optJSONObject3 = optJSONArray2.optJSONObject(i12);
                                if (optJSONObject3 != null) {
                                    m7859A.add(optJSONObject3);
                                }
                            }
                            C1326d m7898t = AbstractC4759u.m7898t(m7859A);
                            ListIterator listIterator = m7898t.listIterator(i11);
                            while (true) {
                                C1325c c1325c = (C1325c) listIterator;
                                if (!c1325c.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = c1325c.next();
                                String optString5 = ((JSONObject) obj).optString("path");
                                AbstractC5444k.m9027g(optString5, "optString(...)");
                                if (m15431t(optString5)) {
                                    break;
                                }
                            }
                            JSONObject jSONObject = (JSONObject) obj;
                            String optString6 = jSONObject != null ? jSONObject.optString("path") : null;
                            String str5 = optString6 == null ? "" : optString6;
                            if (!m7898t.isEmpty()) {
                                ListIterator listIterator2 = m7898t.listIterator(i11);
                                i9 = 0;
                                while (true) {
                                    C1325c c1325c2 = (C1325c) listIterator2;
                                    if (!c1325c2.hasNext()) {
                                        break;
                                    }
                                    String optString7 = ((JSONObject) c1325c2.next()).optString("path");
                                    AbstractC5444k.m9027g(optString7, "optString(...)");
                                    if (m15431t(optString7) && (i9 = i9 + 1) < 0) {
                                        AbstractC1148q.m2352o0();
                                        throw null;
                                    }
                                }
                            } else {
                                i9 = 0;
                            }
                            if (!m7898t.isEmpty()) {
                                ListIterator listIterator3 = m7898t.listIterator(0);
                                i10 = 0;
                                while (true) {
                                    C1325c c1325c3 = (C1325c) listIterator3;
                                    if (!c1325c3.hasNext()) {
                                        break;
                                    }
                                    ListIterator listIterator4 = listIterator3;
                                    String optString8 = ((JSONObject) c1325c3.next()).optString("path");
                                    AbstractC5444k.m9027g(optString8, "optString(...)");
                                    if (m15433v(optString8) && (i10 = i10 + 1) < 0) {
                                        AbstractC1148q.m2352o0();
                                        throw null;
                                    }
                                    listIterator3 = listIterator4;
                                }
                            } else {
                                i10 = 0;
                            }
                            if (i9 + i10 == 0) {
                                c9132p2 = null;
                                jSONArray = optJSONArray;
                                c6433e = it;
                            } else {
                                String str6 = (i9 <= 0 || i10 <= 0) ? i10 > 0 ? "Videos" : "Photos" : "Mixed";
                                String m15595f = AbstractC9375p0.m15595f(str4);
                                String optString9 = optJSONObject.optString("creator_name");
                                if (AbstractC7049p.m12354c1(optString9)) {
                                    optString9 = optJSONObject.optString("name");
                                }
                                AbstractC5444k.m9027g(optString9, "ifBlank(...)");
                                String m15428q = m15428q(AbstractC9053G4.m15171b(optString9), str3, str4);
                                String optString10 = optJSONObject.optString("title");
                                if (AbstractC7049p.m12354c1(optString10)) {
                                    optString10 = optJSONObject.optString("substring");
                                }
                                AbstractC5444k.m9027g(optString10, "ifBlank(...)");
                                String m15171b = AbstractC9053G4.m15171b(optString10);
                                try {
                                    jSONArray = optJSONArray;
                                    try {
                                        m7903z = Integer.valueOf(OffsetDateTime.parse(optJSONObject.optString("published") + "Z").getYear());
                                    } catch (Throwable th) {
                                        th = th;
                                        m7903z = AbstractC4759u.m7903z(th);
                                        Object valueOf = Integer.valueOf(Year.now().getValue());
                                        if (m7903z instanceof C0913l) {
                                        }
                                        int intValue = ((Number) m7903z).intValue();
                                        c6433e = it;
                                        int m15413F = m15413F("model", str4 + "|" + str3 + "|" + str2);
                                        int i13 = i8 + mo2221a + 1;
                                        EnumC9348m0 enumC9348m0 = EnumC9348m0.f39378n;
                                        optInt = optJSONObject.optInt("fav_count");
                                        if (optInt > 38) {
                                        }
                                        int m6301E = AbstractC3487a.m6301E(optInt + 60, 0, 98);
                                        int i14 = m7898t.f4575n;
                                        if (i14 >= 1) {
                                        }
                                        int m15413F2 = m15413F("model-seed", str2);
                                        if (AbstractC7049p.m12354c1(str5)) {
                                        }
                                        if (r0 == null) {
                                        }
                                        if (r0 != null) {
                                        }
                                        if (AbstractC7049p.m12354c1(str5)) {
                                        }
                                        if (str5 == null) {
                                        }
                                        if (r0 != null) {
                                        }
                                        if (AbstractC7049p.m12354c1(m15171b)) {
                                        }
                                        String str7 = m15171b;
                                        List m2345h0 = AbstractC1148q.m2345h0("Models", str6, m15595f);
                                        StringBuilder m519t = AbstractC0203L.m519t("models-public|", str4, "|", str3, "|");
                                        m519t.append(str2);
                                        String sb = m519t.toString();
                                        StringBuilder m519t2 = AbstractC0203L.m519t("https://coomer.st/", str4, "/user/", str3, "/post/");
                                        m519t2.append(str2);
                                        c9132p2 = new C9132P2(m15413F, i13, m15428q, "Models", "MODEL_POST", intValue, m6301E, r25, 0, true, m15413F2, r29, r30, str7, m2345h0, sb, m519t2.toString(), m15428q, false, false, null, 16515072);
                                        if (c9132p2 != null) {
                                        }
                                        optJSONArray = jSONArray;
                                        it = c6433e;
                                        i11 = 0;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    jSONArray = optJSONArray;
                                }
                                Object valueOf2 = Integer.valueOf(Year.now().getValue());
                                if (m7903z instanceof C0913l) {
                                    m7903z = valueOf2;
                                }
                                int intValue2 = ((Number) m7903z).intValue();
                                c6433e = it;
                                int m15413F3 = m15413F("model", str4 + "|" + str3 + "|" + str2);
                                int i132 = i8 + mo2221a + 1;
                                EnumC9348m0 enumC9348m02 = EnumC9348m0.f39378n;
                                optInt = optJSONObject.optInt("fav_count");
                                if (optInt > 38) {
                                    optInt = 38;
                                }
                                int m6301E2 = AbstractC3487a.m6301E(optInt + 60, 0, 98);
                                int i142 = m7898t.f4575n;
                                int i15 = i142 >= 1 ? 1 : i142;
                                int m15413F22 = m15413F("model-seed", str2);
                                String str8 = AbstractC7049p.m12354c1(str5) ? str5 : null;
                                String concat = str8 == null ? "https://coomer.st/thumbnail/data".concat(str8) : null;
                                String str9 = concat != null ? "" : concat;
                                if (AbstractC7049p.m12354c1(str5)) {
                                    str5 = null;
                                }
                                String concat2 = str5 == null ? "https://coomer.st/data".concat(str5) : null;
                                String str10 = concat2 != null ? "" : concat2;
                                if (AbstractC7049p.m12354c1(m15171b)) {
                                    int i16 = m7898t.f4575n;
                                    if (i16 < 1) {
                                        i16 = 1;
                                    }
                                    m15171b = m15428q + " · " + m15595f + " · " + i16 + " media items";
                                }
                                String str72 = m15171b;
                                List m2345h02 = AbstractC1148q.m2345h0("Models", str6, m15595f);
                                StringBuilder m519t3 = AbstractC0203L.m519t("models-public|", str4, "|", str3, "|");
                                m519t3.append(str2);
                                String sb2 = m519t3.toString();
                                StringBuilder m519t22 = AbstractC0203L.m519t("https://coomer.st/", str4, "/user/", str3, "/post/");
                                m519t22.append(str2);
                                c9132p2 = new C9132P2(m15413F3, i132, m15428q, "Models", "MODEL_POST", intValue2, m6301E2, i15, 0, true, m15413F22, str9, str10, str72, m2345h02, sb2, m519t22.toString(), m15428q, false, false, null, 16515072);
                            }
                            if (c9132p2 != null) {
                                arrayList.add(c9132p2);
                            }
                            optJSONArray = jSONArray;
                            it = c6433e;
                            i11 = 0;
                        }
                    }
                }
            }
            jSONArray = optJSONArray;
            c6433e = it;
            c9132p2 = null;
            if (c9132p2 != null) {
            }
            optJSONArray = jSONArray;
            it = c6433e;
            i11 = 0;
        }
        return AbstractC9375p0.m15596g(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15421f(long j8, InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C9248c0 c9248c0;
        int i8;
        if (abstractC3097c instanceof C9248c0) {
            c9248c0 = (C9248c0) abstractC3097c;
            int i9 = c9248c0.f38987q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9248c0.f38987q = i9 - Integer.MIN_VALUE;
                Object obj = c9248c0.f38986p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9248c0.f38987q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9258d0 c9258d0 = new C9258d0(interfaceC5042c, null);
                    c9248c0.f38987q = 1;
                    obj = AbstractC7635F.m13218J(j8, c9258d0, c9248c0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                List list = (List) obj;
                return list != null ? C1157z.f3959m : list;
            }
        }
        c9248c0 = new C9248c0(abstractC3097c);
        Object obj2 = c9248c0.f38986p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9248c0.f38987q;
        if (i8 != 0) {
        }
        List list2 = (List) obj2;
        if (list2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0046 A[SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9277f m15422h(String str, ArrayList arrayList) {
        C0917p c0917p;
        int i8 = 1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = (JSONObject) it.next();
            String m15436y = m15436y(jSONObject, true);
            if (m15436y != null) {
                String optString = jSONObject.optString("storageKey");
                if (AbstractC7049p.m12354c1(optString)) {
                    optString = null;
                }
                if (optString != null) {
                    c0917p = new C0917p(jSONObject, optString, m15436y);
                    if (c0917p == null) {
                        arrayList3.add(c0917p);
                    }
                }
            }
            c0917p = null;
            if (c0917p == null) {
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            JSONObject jSONObject2 = (JSONObject) it2.next();
            String m15436y2 = m15436y(jSONObject2, false);
            if (m15436y2 != null) {
                String optString2 = jSONObject2.optString("storageKey");
                if (AbstractC7049p.m12354c1(optString2)) {
                    optString2 = null;
                }
                if (optString2 != null) {
                    String m15173d = AbstractC9053G4.m15173d(optString2, m15436y2);
                    arrayList2.add(m15173d);
                    linkedHashMap.put(m15173d, AbstractC9053G4.m15174e(optString2));
                    int optInt = jSONObject2.optInt("width");
                    int optInt2 = jSONObject2.optInt("height");
                    if (optInt > 0 && optInt2 > 0) {
                        linkedHashMap2.put(m15173d, new C9267e(optInt, optInt2));
                    }
                }
            }
        }
        int size = arrayList3.size();
        int i9 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList3.get(i10);
            i10 += i8;
            int i11 = i9 + 1;
            if (i9 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C0917p c0917p2 = (C0917p) obj;
            JSONObject jSONObject3 = (JSONObject) c0917p2.f3278m;
            String str2 = (String) c0917p2.f3279n;
            String str3 = (String) c0917p2.f3280o;
            String m15173d2 = AbstractC9053G4.m15173d(str2, str3);
            int optInt3 = jSONObject3.optInt("width");
            Integer valueOf = optInt3 > 0 ? Integer.valueOf(optInt3) : null;
            int optInt4 = jSONObject3.optInt("height");
            Integer valueOf2 = optInt4 > 0 ? Integer.valueOf(optInt4) : null;
            String lowerCase = AbstractC7049p.m12375x1('.', str3, "mp4").toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            ArrayList arrayList5 = arrayList2;
            if (!AbstractC1130L.m2244W("mp4", "webm", "mov", "m4v").contains(lowerCase)) {
                lowerCase = null;
            }
            String str4 = lowerCase == null ? "mp4" : lowerCase;
            String m16467u = arrayList3.size() > 1 ? AbstractC10303E.m16467u(i11, "Video ") : "Original";
            C9347m c9347m = C9347m.f39369a;
            arrayList4.add(new StreamItem(m15173d2, str4, m16467u, C9347m.m15543a(jSONObject3), "https://cum.st/", true, valueOf, valueOf2, null, AbstractC1125G.m2226e0(new C0911j("Referer", "https://cum.st/"), new C0911j("User-Agent", "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Mobile Safari/537.36")), true, 0L, null, null, 14592, null));
            linkedHashMap.put(m15173d2, AbstractC9053G4.m15174e(str2));
            if (valueOf != null && valueOf2 != null) {
                linkedHashMap2.put(m15173d2, new C9267e(valueOf.intValue(), valueOf2.intValue()));
            }
            i9 = i11;
            arrayList2 = arrayList5;
            i8 = 1;
        }
        List m2295G0 = AbstractC1147p.m2295G0(arrayList2);
        if (!AbstractC7049p.m12354c1(str)) {
            Iterator it3 = m2295G0.iterator();
            while (it3.hasNext()) {
                Map.EL.putIfAbsent(linkedHashMap, (String) it3.next(), str);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList4.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList4.get(i12);
            i12++;
            if (hashSet.add(((StreamItem) obj2).getUrl())) {
                arrayList6.add(obj2);
            }
        }
        return new C9277f(m2295G0, arrayList6, linkedHashMap, linkedHashMap2);
    }

    /* renamed from: i */
    public static void m15423i(String str, C9277f c9277f, boolean z8) {
        if (c9277f.f39106a.isEmpty() && c9277f.f39107b.isEmpty()) {
            return;
        }
        C2110I4 c2110i4 = f39116g;
        synchronized (c2110i4) {
            if (!z8) {
                try {
                    C9356n c9356n = (C9356n) c2110i4.get(str);
                    if (c9356n != null && c9356n.f39452b) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c2110i4.put(str, new C9356n(c9277f, z8));
        }
    }

    /* renamed from: j */
    public static C9277f m15424j(String str) {
        C9277f c9277f;
        C2110I4 c2110i4 = f39116g;
        synchronized (c2110i4) {
            C9356n c9356n = (C9356n) c2110i4.get(str);
            c9277f = c9356n != null ? c9356n.f39451a : null;
        }
        return c9277f;
    }

    /* renamed from: k */
    public static String m15425k(String str) {
        String encode = URLEncoder.encode(str, StandardCharsets.UTF_8.name());
        AbstractC5444k.m9027g(encode, "encode(...)");
        return encode;
    }

    /* renamed from: n */
    public static Object m15426n(String str, boolean z8, boolean z9, AbstractC3097c abstractC3097c) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Mobile Safari/537.36");
        if (z8) {
            c12472f.m19715e("Accept", "application/json");
        }
        if (z9) {
            c12472f.m19713c(C12487h.f52655n);
        }
        C1497g m19712b = c12472f.m19712b();
        C12470D c12470d = AbstractC10102f.f43270b;
        if (c12470d != null) {
            return AbstractC9053G4.m15176g(c12470d, m19712b, new C8077d6(16), abstractC3097c);
        }
        AbstractC5444k.m9032l("httpClient");
        throw null;
    }

    /* renamed from: o */
    public static /* synthetic */ Object m15427o(C9278f0 c9278f0, String str, AbstractC3097c abstractC3097c, int i8) {
        boolean z8 = (i8 & 2) == 0;
        c9278f0.getClass();
        return m15426n(str, z8, false, abstractC3097c);
    }

    /* renamed from: q */
    public static String m15428q(String str, String str2, String str3) {
        String m15429r = m15429r(str);
        String m15429r2 = m15429r(str2);
        return m15429r == null ? m15429r2 == null ? AbstractC5147m.m8442m(AbstractC9375p0.m15595f(str3), " creator") : m15429r2 : m15429r;
    }

    /* renamed from: r */
    public static final String m15429r(String str) {
        String m12363l1 = AbstractC7049p.m12363l1(AbstractC7049p.m12333E1(str).toString(), "@");
        if (AbstractC7049p.m12354c1(m12363l1)) {
            return null;
        }
        for (int i8 = 0; i8 < m12363l1.length(); i8++) {
            if (!Character.isDigit(m12363l1.charAt(i8))) {
                if (AbstractC7056w.m12391I0(m12363l1, "http://", true) || AbstractC7056w.m12391I0(m12363l1, "https://", true) || AbstractC7056w.m12391I0(m12363l1, "www.", true) || m12363l1.equalsIgnoreCase("model_post") || m12363l1.equalsIgnoreCase("model post") || m12363l1.equalsIgnoreCase("post") || m12363l1.equalsIgnoreCase("unknown")) {
                    return null;
                }
                return m12363l1;
            }
        }
        return null;
    }

    /* renamed from: s */
    public static C1326d m15430s(List... listArr) {
        Integer valueOf;
        C1326d m7859A = AbstractC4759u.m7859A();
        if (listArr.length == 0) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(listArr[0].size());
            int i8 = 1;
            int length = listArr.length - 1;
            if (1 <= length) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(listArr[i8].size());
                    if (valueOf.compareTo(valueOf2) < 0) {
                        valueOf = valueOf2;
                    }
                    if (i8 == length) {
                        break;
                    }
                    i8++;
                }
            }
        }
        int intValue = valueOf != null ? valueOf.intValue() : 0;
        for (int i9 = 0; i9 < intValue; i9++) {
            for (List list : listArr) {
                Object m2302N0 = AbstractC1147p.m2302N0(i9, list);
                if (m2302N0 != null) {
                    m7859A.add(m2302N0);
                }
            }
        }
        return AbstractC4759u.m7898t(m7859A);
    }

    /* renamed from: t */
    public static boolean m15431t(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return AbstractC7056w.m12383A0(lowerCase, ".jpg", false) || AbstractC7056w.m12383A0(lowerCase, ".jpeg", false) || AbstractC7056w.m12383A0(lowerCase, ".png", false) || AbstractC7056w.m12383A0(lowerCase, ".webp", false) || AbstractC7056w.m12383A0(lowerCase, ".gif", false);
    }

    /* renamed from: u */
    public static boolean m15432u(JSONObject jSONObject) {
        String optString = jSONObject.optString("kind");
        AbstractC5444k.m9027g(optString, "optString(...)");
        Locale locale = Locale.ROOT;
        String lowerCase = optString.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String optString2 = jSONObject.optString("mimeType");
        AbstractC5444k.m9027g(optString2, "optString(...)");
        String lowerCase2 = optString2.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
        if (lowerCase.equals("video") || AbstractC7056w.m12391I0(lowerCase2, "video/", false)) {
            return true;
        }
        String optString3 = jSONObject.optString("originalFilename");
        AbstractC5444k.m9027g(optString3, "optString(...)");
        return m15433v(optString3);
    }

    /* renamed from: v */
    public static boolean m15433v(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return AbstractC7056w.m12383A0(lowerCase, ".mp4", false) || AbstractC7056w.m12383A0(lowerCase, ".webm", false) || AbstractC7056w.m12383A0(lowerCase, ".mov", false) || AbstractC7056w.m12383A0(lowerCase, ".m4v", false);
    }

    /* renamed from: w */
    public static ArrayList m15434w(JSONObject jSONObject) {
        C1326d m7859A = AbstractC4759u.m7859A();
        JSONObject optJSONObject = jSONObject.optJSONObject("file");
        if (optJSONObject != null) {
            m7859A.add(optJSONObject);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("attachments");
        if (optJSONArray == null && (optJSONArray = jSONObject.optJSONArray("media")) == null) {
            optJSONArray = new JSONArray();
        }
        int length = optJSONArray.length();
        for (int i8 = 0; i8 < length; i8++) {
            JSONObject optJSONObject2 = optJSONArray.optJSONObject(i8);
            if (optJSONObject2 != null) {
                m7859A.add(optJSONObject2);
            }
        }
        C1326d m7898t = AbstractC4759u.m7898t(m7859A);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = m7898t.listIterator(0);
        while (true) {
            C1325c c1325c = (C1325c) listIterator;
            if (!c1325c.hasNext()) {
                return arrayList;
            }
            Object next = c1325c.next();
            JSONObject jSONObject2 = (JSONObject) next;
            String optString = jSONObject2.optString("storageKey");
            if (AbstractC7049p.m12354c1(optString)) {
                optString = jSONObject2.optString("id");
            }
            if (hashSet.add(optString)) {
                arrayList.add(next);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x036b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m15435x(String str, int i8, String str2, String str3, String str4) {
        JSONArray optJSONArray;
        int i9;
        JSONArray jSONArray;
        C6433e c6433e;
        int i10;
        Object m7903z;
        String str5;
        String str6;
        C9132P2 c9132p2;
        String str7;
        int i11 = 1;
        String obj = AbstractC7049p.m12333E1(str).toString();
        if (AbstractC7056w.m12391I0(obj, "[", false)) {
            optJSONArray = new JSONArray(obj);
        } else {
            optJSONArray = new JSONObject(obj).optJSONArray("posts");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, Math.min(optJSONArray.length(), 50));
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            int mo2221a = it.mo2221a();
            JSONObject optJSONObject = optJSONArray.optJSONObject(mo2221a);
            if (optJSONObject != null) {
                String m15414G = m15414G(optJSONObject, "id");
                String str8 = !AbstractC7049p.m12354c1(m15414G) ? m15414G : null;
                if (str8 != null) {
                    String m15414G2 = m15414G(optJSONObject, "service");
                    if (AbstractC7049p.m12354c1(m15414G2)) {
                        m15414G2 = str2;
                    }
                    String str9 = !AbstractC7049p.m12354c1(m15414G2) ? m15414G2 : null;
                    if (str9 != null) {
                        String m15414G3 = m15414G(optJSONObject, "creatorId");
                        if (AbstractC7049p.m12354c1(m15414G3)) {
                            m15414G3 = m15414G(optJSONObject, "user");
                        }
                        if (AbstractC7049p.m12354c1(m15414G3)) {
                            m15414G3 = str3;
                        }
                        String str10 = !AbstractC7049p.m12354c1(m15414G3) ? m15414G3 : null;
                        if (str10 != null) {
                            String m15414G4 = m15414G(optJSONObject, "creatorName");
                            if (AbstractC7049p.m12354c1(m15414G4)) {
                                m15414G4 = m15414G(optJSONObject, "displayName");
                            }
                            if (AbstractC7049p.m12354c1(m15414G4)) {
                                m15414G4 = str4;
                            }
                            String m15428q = m15428q(AbstractC9053G4.m15171b(m15414G4), str10, str9);
                            ArrayList m15434w = m15434w(optJSONObject);
                            if (m15434w.isEmpty()) {
                                i9 = 0;
                            } else {
                                int size = m15434w.size();
                                i9 = 0;
                                int i12 = 0;
                                while (i12 < size) {
                                    Object obj2 = m15434w.get(i12);
                                    i12 += i11;
                                    JSONObject jSONObject = (JSONObject) obj2;
                                    String optString = jSONObject.optString("kind");
                                    AbstractC5444k.m9027g(optString, "optString(...)");
                                    int i13 = size;
                                    Locale locale = Locale.ROOT;
                                    String lowerCase = optString.toLowerCase(locale);
                                    JSONArray jSONArray2 = optJSONArray;
                                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                                    C6433e c6433e2 = it;
                                    String optString2 = jSONObject.optString("mimeType");
                                    AbstractC5444k.m9027g(optString2, "optString(...)");
                                    String lowerCase2 = optString2.toLowerCase(locale);
                                    AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                                    if (!m15432u(jSONObject)) {
                                        if (!AbstractC1130L.m2244W("image", "gif").contains(lowerCase) && !AbstractC7056w.m12391I0(lowerCase2, "image/", false)) {
                                            String optString3 = jSONObject.optString("originalFilename");
                                            AbstractC5444k.m9027g(optString3, "optString(...)");
                                            if (!m15431t(optString3)) {
                                                continue;
                                            }
                                        }
                                        i9++;
                                        if (i9 < 0) {
                                            AbstractC1148q.m2352o0();
                                            throw null;
                                        }
                                    }
                                    size = i13;
                                    optJSONArray = jSONArray2;
                                    it = c6433e2;
                                    i11 = 1;
                                }
                            }
                            jSONArray = optJSONArray;
                            c6433e = it;
                            if (m15434w.isEmpty()) {
                                i10 = 0;
                            } else {
                                int size2 = m15434w.size();
                                i10 = 0;
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj3 = m15434w.get(i14);
                                    i14++;
                                    if (m15432u((JSONObject) obj3) && (i10 = i10 + 1) < 0) {
                                        AbstractC1148q.m2352o0();
                                        throw null;
                                    }
                                }
                            }
                            if (i9 + i10 == 0) {
                                c9132p2 = null;
                            } else {
                                String str11 = (i9 <= 0 || i10 <= 0) ? i10 > 0 ? "Videos" : "Photos" : "Mixed";
                                String m15414G5 = m15414G(optJSONObject, "title");
                                if (AbstractC7049p.m12354c1(m15414G5)) {
                                    m15414G5 = m15414G(optJSONObject, "captionText");
                                }
                                if (AbstractC7049p.m12354c1(m15414G5)) {
                                    m15414G5 = m15414G(optJSONObject, "caption");
                                }
                                if (AbstractC7049p.m12354c1(m15414G5)) {
                                    m15414G5 = m15414G(optJSONObject, "substring");
                                }
                                String m15171b = AbstractC9053G4.m15171b(m15414G5);
                                long optLong = optJSONObject.optLong("published");
                                Long valueOf = Long.valueOf(optLong);
                                if (optLong <= 0) {
                                    valueOf = null;
                                }
                                try {
                                    m7903z = Integer.valueOf(Instant.ofEpochSecond(valueOf != null ? valueOf.longValue() : optJSONObject.optLong("added")).atZone(ZoneOffset.UTC).getYear());
                                } catch (Throwable th) {
                                    m7903z = AbstractC4759u.m7903z(th);
                                }
                                Object valueOf2 = Integer.valueOf(Year.now().getValue());
                                if (m7903z instanceof C0913l) {
                                    m7903z = valueOf2;
                                }
                                int intValue = ((Number) m7903z).intValue();
                                int size3 = m15434w.size();
                                int i15 = 0;
                                while (true) {
                                    if (i15 >= size3) {
                                        str5 = null;
                                        break;
                                    }
                                    Object obj4 = m15434w.get(i15);
                                    i15++;
                                    String optString4 = ((JSONObject) obj4).optString("storageKey");
                                    if (AbstractC7049p.m12354c1(optString4)) {
                                        optString4 = null;
                                    }
                                    str5 = optString4 != null ? AbstractC9053G4.m15174e(optString4) : null;
                                    if (str5 != null) {
                                        break;
                                    }
                                }
                                String str12 = "";
                                if (str5 == null) {
                                    str5 = "";
                                }
                                StringBuilder m519t = AbstractC0203L.m519t("models-cumst|", str9, "|", str10, "|");
                                m519t.append(str8);
                                String sb = m519t.toString();
                                C9277f m15422h = m15422h(str5, m15434w);
                                String str13 = (String) AbstractC1147p.m2301M0(m15422h.f39106a);
                                if (str13 == null) {
                                    Iterator it2 = m15422h.f39108c.values().iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            str6 = str12;
                                            str7 = 0;
                                            break;
                                        }
                                        str7 = it2.next();
                                        str6 = str12;
                                        if (!AbstractC5444k.m9023c((String) str7, str5)) {
                                            break;
                                        }
                                        str12 = str6;
                                    }
                                    str13 = str7;
                                } else {
                                    str6 = "";
                                }
                                int m15413F = m15413F("model-cumst", str9 + "|" + str10 + "|" + str8);
                                int i16 = i8 + mo2221a + 1;
                                EnumC9348m0 enumC9348m0 = EnumC9348m0.f39378n;
                                int optInt = optJSONObject.optInt("bookmarked");
                                if (optInt > 38) {
                                    optInt = 38;
                                }
                                int m6301E = AbstractC3487a.m6301E(optInt + 60, 0, 98);
                                int size4 = m15434w.size();
                                int i17 = size4 < 1 ? 1 : size4;
                                int m15413F2 = m15413F("model-cumst-seed", str8);
                                String str14 = str13 == null ? str6 : str13;
                                if (AbstractC7049p.m12354c1(m15171b)) {
                                    String m15595f = AbstractC9375p0.m15595f(str9);
                                    int size5 = m15434w.size();
                                    if (size5 < 1) {
                                        size5 = 1;
                                    }
                                    m15171b = m15428q + " · " + m15595f + " · " + size5 + " media items";
                                }
                                String str15 = m15171b;
                                List m2345h0 = AbstractC1148q.m2345h0("Models", str11, AbstractC9375p0.m15595f(str9));
                                StringBuilder m519t2 = AbstractC0203L.m519t("https://cum.st/creators/", str9, "/", str10, "/post/");
                                m519t2.append(str8);
                                C9132P2 c9132p22 = new C9132P2(m15413F, i16, m15428q, "Models", "MODEL_POST", intValue, m6301E, i17, 0, true, m15413F2, str5, str14, str15, m2345h0, sb, m519t2.toString(), m15428q, false, false, null, 16515072);
                                m15423i(sb, m15422h, false);
                                c9132p2 = c9132p22;
                            }
                            if (c9132p2 == null) {
                                arrayList.add(c9132p2);
                            }
                            optJSONArray = jSONArray;
                            it = c6433e;
                            i11 = 1;
                        }
                    }
                }
            }
            jSONArray = optJSONArray;
            c6433e = it;
            c9132p2 = null;
            if (c9132p2 == null) {
            }
            optJSONArray = jSONArray;
            it = c6433e;
            i11 = 1;
        }
        return AbstractC9375p0.m15596g(arrayList);
    }

    /* renamed from: y */
    public static String m15436y(JSONObject jSONObject, boolean z8) {
        String str;
        Object obj;
        Object obj2;
        String optString;
        JSONArray optJSONArray = jSONObject.optJSONArray("variants");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        int i8 = 0;
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(it.mo2221a());
            String str2 = (optJSONObject == null || (optString = optJSONObject.optString("name")) == null || AbstractC7049p.m12354c1(optString)) ? null : optString;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        String optString2 = jSONObject.optString("originalFilename");
        String optString3 = jSONObject.optString("kind");
        AbstractC5444k.m9027g(optString3, "optString(...)");
        Locale locale = Locale.ROOT;
        String lowerCase = optString3.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String optString4 = jSONObject.optString("mimeType");
        AbstractC5444k.m9027g(optString4, "optString(...)");
        String lowerCase2 = optString4.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
        if (z8) {
            ArrayList arrayList2 = new ArrayList();
            str = null;
            int size = arrayList.size();
            while (i8 < size) {
                Object obj3 = arrayList.get(i8);
                i8++;
                if (m15433v((String) obj3)) {
                    arrayList2.add(obj3);
                }
            }
            if (!arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size2) {
                        obj2 = null;
                        break;
                    }
                    Object obj4 = arrayList2.get(i9);
                    i9++;
                    if (AbstractC7056w.m12391I0((String) obj4, "original", true)) {
                        obj2 = obj4;
                        break;
                    }
                }
                String str3 = (String) obj2;
                return str3 == null ? (String) AbstractC1147p.m2299K0(arrayList2) : str3;
            }
            AbstractC5444k.m9025e(optString2);
            String lowerCase3 = AbstractC7049p.m12375x1('.', optString2, "").toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
            if (AbstractC1130L.m2244W("video", "gif").contains(lowerCase) || AbstractC7056w.m12391I0(lowerCase2, "video/", false) || m15433v(optString2)) {
                if (!AbstractC1130L.m2244W("mp4", "webm", "mov", "m4v").contains(lowerCase3)) {
                    lowerCase3 = null;
                }
                if (lowerCase3 != null) {
                    return "original.".concat(lowerCase3);
                }
            }
        } else {
            str = null;
            if (!lowerCase.equals("video") && !AbstractC7056w.m12391I0(lowerCase2, "video/", false)) {
                AbstractC5444k.m9025e(optString2);
                if (!m15433v(optString2)) {
                    ArrayList arrayList3 = new ArrayList();
                    int size3 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj5 = arrayList.get(i10);
                        i10++;
                        if (m15431t((String) obj5)) {
                            arrayList3.add(obj5);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        int size4 = arrayList3.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= size4) {
                                obj = null;
                                break;
                            }
                            Object obj6 = arrayList3.get(i11);
                            i11++;
                            if (AbstractC7056w.m12391I0((String) obj6, "original", true)) {
                                obj = obj6;
                                break;
                            }
                        }
                        String str4 = (String) obj;
                        return str4 == null ? (String) AbstractC1147p.m2299K0(arrayList3) : str4;
                    }
                    String lowerCase4 = AbstractC7049p.m12375x1('.', optString2, "").toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase4, "toLowerCase(...)");
                    if (!AbstractC1130L.m2244W("jpg", "jpeg", "png", "webp", "gif").contains(lowerCase4)) {
                        lowerCase4 = null;
                    }
                    if (lowerCase4 != null) {
                        return "original.".concat(lowerCase4);
                    }
                }
            }
        }
        return str;
    }

    /* renamed from: z */
    public static Object m15437z(String str, ArrayList arrayList, AbstractC3103i abstractC3103i, int i8) {
        if ((i8 & 2) != 0) {
            arrayList = null;
        }
        return AbstractC7635F.m13230k(new C9138Q(arrayList, (i8 & 4) != 0, str, null), abstractC3103i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0130, code lost:
    
        if (r1.f39107b.isEmpty() == false) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0156 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x011d -> B:13:0x011e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0156 -> B:19:0x00f3). Please report as a decompilation issue!!! */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15438A(C9132P2 c9132p2, boolean z8, AbstractC3097c abstractC3097c) {
        C9164T c9164t;
        int i8;
        boolean z9;
        C9132P2 c9132p22;
        List list;
        C9164T c9164t2;
        String str;
        ?? r3;
        Iterator it;
        C9277f m15424j;
        boolean z10;
        Exception e3;
        C9277f c9277f;
        if (abstractC3097c instanceof C9164T) {
            c9164t = (C9164T) abstractC3097c;
            int i9 = c9164t.f38544y;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9164t.f38544y = i9 - Integer.MIN_VALUE;
                Object obj = c9164t.f38542w;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9164t.f38544y;
                if (i8 == 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = c9164t.f38540u;
                    r3 = c9164t.f38541v;
                    boolean z11 = c9164t.f38539t;
                    it = c9164t.f38538s;
                    str = c9164t.f38537r;
                    List list2 = c9164t.f38536q;
                    C9132P2 c9132p23 = c9164t.f38535p;
                    try {
                        try {
                            AbstractC4759u.m7881Y(obj);
                            c9164t2 = c9164t;
                            c9132p22 = c9132p23;
                            list = list2;
                            z9 = z11;
                            r3 = r3;
                        } catch (CancellationException e8) {
                            throw e8;
                        }
                    } catch (Exception e9) {
                        e3 = e9;
                        c9164t2 = c9164t;
                        c9132p22 = c9132p23;
                        list = list2;
                        z9 = z11;
                        r3 = r3;
                        if (!AbstractC1147p.m2294F0(AbstractC1130L.m2244W("Source returned HTTP 401", "Source returned HTTP 403"), e3.getMessage())) {
                        }
                        throw e3;
                    }
                    try {
                    } catch (Exception e10) {
                        e3 = e10;
                        r3 = r3;
                        if (!AbstractC1147p.m2294F0(AbstractC1130L.m2244W("Source returned HTTP 401", "Source returned HTTP 403"), e3.getMessage())) {
                        }
                        throw e3;
                    }
                    c9277f = (C9277f) obj;
                    if (c9277f.f39106a.isEmpty()) {
                        r3 = r3;
                    }
                    m15423i(c9132p22.f38365p, c9277f, true);
                    return c9277f;
                }
                AbstractC4759u.m7881Y(obj);
                if (!z8 && (m15424j = m15424j(c9132p2.f38365p)) != null) {
                    return m15424j;
                }
                List m12369r1 = AbstractC7049p.m12369r1(c9132p2.f38365p, new char[]{'|'}, 0, 6);
                if (m12369r1.size() != 4 || !AbstractC1130L.m2244W("models-public", "models-cumst").contains(m12369r1.get(0))) {
                    throw new IllegalArgumentException("Not a Models item");
                }
                String str2 = "/api/v1/" + m12369r1.get(1) + "/user/" + m12369r1.get(2) + "/post/" + m12369r1.get(3);
                boolean m9023c = AbstractC5444k.m9023c(m12369r1.get(0), "models-cumst");
                if (z8 && m15424j(c9132p2.f38365p) != null) {
                    m9023c = !m9023c;
                }
                z9 = z8;
                c9132p22 = c9132p2;
                list = m12369r1;
                c9164t2 = c9164t;
                str = str2;
                r3 = m9023c;
                it = AbstractC1148q.m2345h0(Boolean.valueOf(m9023c), Boolean.valueOf(!m9023c)).iterator();
                if (it.hasNext()) {
                    throw new IllegalStateException("No media was published for this post.");
                }
                boolean booleanValue = ((Boolean) it.next()).booleanValue();
                try {
                } catch (Exception e11) {
                    e3 = e11;
                    z10 = booleanValue;
                    r3 = r3;
                    if (!AbstractC1147p.m2294F0(AbstractC1130L.m2244W("Source returned HTTP 401", "Source returned HTTP 403"), e3.getMessage()) || z10 != r3) {
                        throw e3;
                    }
                    if (it.hasNext()) {
                    }
                }
                c9164t2.f38535p = c9132p22;
                c9164t2.f38536q = list;
                c9164t2.f38537r = str;
                c9164t2.f38538s = it;
                c9164t2.f38539t = z9;
                c9164t2.f38541v = r3;
                c9164t2.f38540u = booleanValue;
                c9164t2.f38544y = 1;
                obj = m15410B(str, z9, list, c9132p22, booleanValue, c9164t2);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                z10 = booleanValue;
                r3 = r3;
                c9277f = (C9277f) obj;
                if (c9277f.f39106a.isEmpty()) {
                }
                m15423i(c9132p22.f38365p, c9277f, true);
                return c9277f;
            }
        }
        c9164t = new C9164T(this, abstractC3097c);
        Object obj2 = c9164t.f38542w;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9164t.f38544y;
        if (i8 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m15439D(C9132P2 c9132p2, AbstractC3097c abstractC3097c) {
        C9228a0 c9228a0;
        int i8;
        C5457x c5457x;
        Object m7903z;
        String str;
        String str2;
        List m2295G0;
        C5457x c5457x2;
        C5457x c5457x3;
        C9132P2 c9132p22;
        List list;
        C5457x c5457x4;
        C5457x c5457x5;
        C5457x c5457x6;
        C5457x c5457x7;
        List list2;
        C5457x c5457x8;
        C5457x c5457x9;
        C5457x c5457x10;
        C9132P2 c9132p23;
        Object obj;
        C9132P2 c9132p24 = c9132p2;
        if (abstractC3097c instanceof C9228a0) {
            c9228a0 = (C9228a0) abstractC3097c;
            int i9 = c9228a0.f38897w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9228a0.f38897w = i9 - Integer.MIN_VALUE;
                C9228a0 c9228a02 = c9228a0;
                Object obj2 = c9228a02.f38895u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9228a02.f38897w;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (!AbstractC5444k.m9023c(c9132p24.f38365p, "lilypad-video")) {
                        throw new IllegalArgumentException("Not a LilyPad video item");
                    }
                    C5457x c5457x11 = new C5457x();
                    C5457x c5457x12 = new C5457x();
                    c5457x12.f22113m = C1157z.f3959m;
                    c5457x = new C5457x();
                    String obj3 = AbstractC7049p.m12333E1(c9132p24.f38366q).toString();
                    try {
                        m7903z = new URI(obj3);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    URI uri = (URI) m7903z;
                    if (uri == null || (str = uri.getRawPath()) == null || !AbstractC7056w.m12391I0(str, "/video", true)) {
                        str = null;
                    }
                    if (str != null) {
                        String rawQuery = uri.getRawQuery();
                        String concat = rawQuery != null ? "?".concat(rawQuery) : null;
                        if (concat == null) {
                            concat = "";
                        }
                        str2 = str.concat(concat);
                    } else {
                        str2 = null;
                    }
                    C1326d m7859A = AbstractC4759u.m7859A();
                    if (!AbstractC7056w.m12391I0(obj3, "https://", true)) {
                        obj3 = null;
                    }
                    if (obj3 != null) {
                        m7859A.add(obj3);
                    }
                    if (str2 != null) {
                        m7859A.add("https://www.xvideos.com".concat(str2));
                        m7859A.add("https://xvideos.com".concat(str2));
                    }
                    m2295G0 = AbstractC1147p.m2295G0(AbstractC4759u.m7898t(m7859A));
                    c9228a02.f38890p = c9132p24;
                    c9228a02.f38891q = c5457x11;
                    c9228a02.f38892r = c5457x12;
                    c9228a02.f38893s = c5457x;
                    c9228a02.f38894t = m2295G0;
                    c9228a02.f38897w = 1;
                    if (m15412E(m2295G0, c5457x11, c5457x12, c5457x, false, c9228a02) != enumC2975a) {
                        c5457x2 = c5457x11;
                        c5457x3 = c5457x12;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c5457x10 = c9228a02.f38893s;
                        c5457x9 = c9228a02.f38892r;
                        c5457x8 = c9228a02.f38891q;
                        c9132p23 = c9228a02.f38890p;
                        AbstractC4759u.m7881Y(obj2);
                        c5457x = c5457x10;
                        c5457x2 = c5457x8;
                        c9132p24 = c9132p23;
                        c5457x3 = c5457x9;
                        if (!((List) c5457x3.f22113m).isEmpty() && (obj = c5457x.f22113m) != null) {
                            throw ((Throwable) obj);
                        }
                        C9374p c9374p = (C9374p) c5457x2.f22113m;
                        String str3 = c9374p == null ? c9374p.f39560b : c9132p24.f38366q;
                        Iterable<C9317j> iterable = (Iterable) c5457x3.f22113m;
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                        for (C9317j c9317j : iterable) {
                            String str4 = c9317j.f39261b;
                            arrayList.add(new StreamItem(str4, AbstractC7049p.m12340O0(str4, ".m3u8", true) ? "hls" : "mp4", c9317j.f39260a, c9317j.f39262c, str3, true, null, null, null, AbstractC1125G.m2226e0(new C0911j("Referer", str3), new C0911j("User-Agent", "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Mobile Safari/537.36")), true, 0L, null, null, 14592, null));
                        }
                        return arrayList;
                    }
                    list = c9228a02.f38894t;
                    c5457x4 = c9228a02.f38893s;
                    c5457x3 = c9228a02.f38892r;
                    c5457x2 = c9228a02.f38891q;
                    c9132p22 = c9228a02.f38890p;
                    try {
                        AbstractC4759u.m7881Y(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        AbstractC4759u.m7903z(th);
                        c5457x5 = c5457x2;
                        c5457x6 = c5457x3;
                        C9132P2 c9132p25 = c9132p22;
                        c5457x7 = c5457x4;
                        list2 = list;
                        c9228a02.f38890p = c9132p25;
                        c9228a02.f38891q = c5457x5;
                        c9228a02.f38892r = c5457x6;
                        c9228a02.f38893s = c5457x7;
                        c9228a02.f38894t = null;
                        c9228a02.f38897w = 3;
                        if (m15412E(list2, c5457x5, c5457x6, c5457x7, true, c9228a02) != enumC2975a) {
                        }
                        return enumC2975a;
                    }
                    c5457x5 = c5457x2;
                    c5457x6 = c5457x3;
                    C9132P2 c9132p252 = c9132p22;
                    c5457x7 = c5457x4;
                    list2 = list;
                    c9228a02.f38890p = c9132p252;
                    c9228a02.f38891q = c5457x5;
                    c9228a02.f38892r = c5457x6;
                    c9228a02.f38893s = c5457x7;
                    c9228a02.f38894t = null;
                    c9228a02.f38897w = 3;
                    if (m15412E(list2, c5457x5, c5457x6, c5457x7, true, c9228a02) != enumC2975a) {
                        c5457x8 = c5457x5;
                        c5457x9 = c5457x6;
                        c5457x10 = c5457x7;
                        c9132p23 = c9132p252;
                        c5457x = c5457x10;
                        c5457x2 = c5457x8;
                        c9132p24 = c9132p23;
                        c5457x3 = c5457x9;
                        if (!((List) c5457x3.f22113m).isEmpty()) {
                        }
                        C9374p c9374p2 = (C9374p) c5457x2.f22113m;
                        String str32 = c9374p2 == null ? c9374p2.f39560b : c9132p24.f38366q;
                        Iterable<C9317j> iterable2 = (Iterable) c5457x3.f22113m;
                        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(iterable2, 10));
                        while (r0.hasNext()) {
                        }
                        return arrayList2;
                    }
                    return enumC2975a;
                }
                List list3 = c9228a02.f38894t;
                C5457x c5457x13 = c9228a02.f38893s;
                c5457x3 = c9228a02.f38892r;
                c5457x2 = c9228a02.f38891q;
                C9132P2 c9132p26 = c9228a02.f38890p;
                AbstractC4759u.m7881Y(obj2);
                m2295G0 = list3;
                c9132p24 = c9132p26;
                c5457x = c5457x13;
                if (((List) c5457x3.f22113m).isEmpty()) {
                    try {
                        c9228a02.f38890p = c9132p24;
                        c9228a02.f38891q = c5457x2;
                        c9228a02.f38892r = c5457x3;
                        c9228a02.f38893s = c5457x;
                        c9228a02.f38894t = m2295G0;
                        c9228a02.f38897w = 2;
                        obj2 = m15444p("https://www.xvideos.com/", true, c9228a02);
                    } catch (Throwable th3) {
                        th = th3;
                        C5457x c5457x14 = c5457x;
                        c9132p22 = c9132p24;
                        list = m2295G0;
                        c5457x4 = c5457x14;
                        AbstractC4759u.m7903z(th);
                        c5457x5 = c5457x2;
                        c5457x6 = c5457x3;
                        C9132P2 c9132p2522 = c9132p22;
                        c5457x7 = c5457x4;
                        list2 = list;
                        c9228a02.f38890p = c9132p2522;
                        c9228a02.f38891q = c5457x5;
                        c9228a02.f38892r = c5457x6;
                        c9228a02.f38893s = c5457x7;
                        c9228a02.f38894t = null;
                        c9228a02.f38897w = 3;
                        if (m15412E(list2, c5457x5, c5457x6, c5457x7, true, c9228a02) != enumC2975a) {
                        }
                        return enumC2975a;
                    }
                    if (obj2 != enumC2975a) {
                        C5457x c5457x15 = c5457x;
                        c9132p22 = c9132p24;
                        list = m2295G0;
                        c5457x4 = c5457x15;
                        c5457x5 = c5457x2;
                        c5457x6 = c5457x3;
                        C9132P2 c9132p25222 = c9132p22;
                        c5457x7 = c5457x4;
                        list2 = list;
                        c9228a02.f38890p = c9132p25222;
                        c9228a02.f38891q = c5457x5;
                        c9228a02.f38892r = c5457x6;
                        c9228a02.f38893s = c5457x7;
                        c9228a02.f38894t = null;
                        c9228a02.f38897w = 3;
                        if (m15412E(list2, c5457x5, c5457x6, c5457x7, true, c9228a02) != enumC2975a) {
                        }
                    }
                    return enumC2975a;
                }
                if (!((List) c5457x3.f22113m).isEmpty()) {
                }
                C9374p c9374p22 = (C9374p) c5457x2.f22113m;
                String str322 = c9374p22 == null ? c9374p22.f39560b : c9132p24.f38366q;
                Iterable<C9317j> iterable22 = (Iterable) c5457x3.f22113m;
                ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(iterable22, 10));
                while (r0.hasNext()) {
                }
                return arrayList22;
            }
        }
        c9228a0 = new C9228a0(this, abstractC3097c);
        C9228a0 c9228a022 = c9228a0;
        Object obj22 = c9228a022.f38895u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9228a022.f38897w;
        if (i8 != 0) {
        }
        if (((List) c5457x3.f22113m).isEmpty()) {
        }
        if (!((List) c5457x3.f22113m).isEmpty()) {
        }
        C9374p c9374p222 = (C9374p) c5457x2.f22113m;
        String str3222 = c9374p222 == null ? c9374p222.f39560b : c9132p24.f38366q;
        Iterable<C9317j> iterable222 = (Iterable) c5457x3.f22113m;
        ArrayList arrayList222 = new ArrayList(AbstractC1149r.m2354q0(iterable222, 10));
        while (r0.hasNext()) {
        }
        return arrayList222;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* renamed from: H */
    public final java.io.Serializable m15440H(int r44, p111M6.AbstractC3097c r45, java.lang.String r46, java.lang.String r47) {
        /*
            Method dump skipped, instructions count: 752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p320k5.C9278f0.m15440H(int, M6.c, java.lang.String, java.lang.String):java.io.Serializable");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m15441g(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C9383q c9383q;
        int i9;
        int i10;
        if (abstractC3097c instanceof C9383q) {
            c9383q = (C9383q) abstractC3097c;
            int i11 = c9383q.f39605s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9383q.f39605s = i11 - Integer.MIN_VALUE;
                C9383q c9383q2 = c9383q;
                Object obj = c9383q2.f39603q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9383q2.f39605s;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2379c1 c2379c1 = AbstractC10102f.f43272d;
                    if (c2379c1 == null) {
                        AbstractC5444k.m9032l("aniList");
                        throw null;
                    }
                    Set m19518M = AbstractC12295c.m19518M("Hentai");
                    String str3 = (str2 == null || AbstractC7049p.m12354c1(str2)) ? null : str2;
                    if (str3 == null) {
                        str3 = "";
                    }
                    LinkedHashSet m2243V = AbstractC1130L.m2243V(m19518M, str3);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : m2243V) {
                        if (!AbstractC7049p.m12354c1((String) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                    DiscoverFilters discoverFilters = new DiscoverFilters(str, AbstractC1147p.m2337w1(arrayList), (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, "POPULARITY_DESC", 1048572, (AbstractC5439f) null);
                    c9383q2.f39602p = i8;
                    c9383q2.f39605s = 1;
                    obj = C2379c1.m4512i(c2379c1, discoverFilters, i8, false, null, null, c9383q2, 48);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    i10 = i8;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c9383q2.f39602p;
                    AbstractC4759u.m7881Y(obj);
                }
                List<Media> items = ((MediaPage) obj).getItems();
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(items, 10));
                int i12 = 0;
                for (Object obj3 : items) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    Media media = (Media) obj3;
                    C9256c8 c9256c8 = C9256c8.f39014a;
                    C9132P2 m15396c = C9256c8.m15396c(((i10 - 1) * 30) + i12 + 1, media);
                    EnumC9348m0 enumC9348m0 = EnumC9348m0.f39378n;
                    arrayList2.add(C9132P2.m15267a(m15396c, null, "Hentai", "HENTAI_ANIME", 0, 0, null, null, null, AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(AbstractC1148q.m2345h0("Hentai", "Anime"), media.getGenres())), "adult-anime", AbstractC10303E.m16467u(media.getId(), "anilist:"), null, 0, null, null, 16662503));
                    i12 = i13;
                }
                return arrayList2;
            }
        }
        c9383q = new C9383q(this, abstractC3097c);
        C9383q c9383q22 = c9383q;
        Object obj4 = c9383q22.f39603q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9383q22.f39605s;
        if (i9 != 0) {
        }
        List<Media> items2 = ((MediaPage) obj4).getItems();
        ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(items2, 10));
        int i122 = 0;
        while (r0.hasNext()) {
        }
        return arrayList22;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m15442l(int i8, AbstractC3097c abstractC3097c, String str, String str2, String str3) {
        C9003B c9003b;
        int i9;
        String m513n;
        C9347m c9347m;
        String str4;
        int i10 = i8;
        int i11 = 0;
        if (abstractC3097c instanceof C9003B) {
            c9003b = (C9003B) abstractC3097c;
            int i12 = c9003b.f37696u;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c9003b.f37696u = i12 - Integer.MIN_VALUE;
                Object obj = c9003b.f37694s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9003b.f37696u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (!AbstractC7049p.m12354c1(str)) {
                        m513n = "https://hentaifox.com/search/?q=" + m15425k(str) + "&page=" + (i10 < 1 ? 1 : i10);
                    } else if (str3 == null || AbstractC7049p.m12354c1(str3)) {
                        m513n = i10 <= 1 ? "https://hentaifox.com/" : AbstractC0203L.m513n("https://hentaifox.com/page/", i10, "/");
                    } else if (i10 <= 1) {
                        m513n = "https://hentaifox.com".concat(str3);
                    } else {
                        m513n = "https://hentaifox.com" + AbstractC7049p.m12336H1(str3, '/') + "/page/" + i10 + "/";
                    }
                    c9347m = C9347m.f39369a;
                    c9003b.f37691p = str2;
                    c9003b.f37692q = c9347m;
                    c9003b.f37693r = i10;
                    c9003b.f37696u = 1;
                    obj = m15427o(this, m513n, c9003b, 6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    str4 = str2;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c9003b.f37693r;
                    c9347m = c9003b.f37692q;
                    str4 = c9003b.f37691p;
                    AbstractC4759u.m7881Y(obj);
                }
                String str5 = (String) obj;
                c9347m.getClass();
                AbstractC5444k.m9028h(str5, "html");
                List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(C7047n.m12321c(C9347m.f39375g, str5), new C8077d6(11)), new C8077d6(12)), C9337l.f39333t));
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12199B0, 10));
                for (Object obj2 : m12199B0) {
                    int i13 = i11 + 1;
                    if (i11 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C9287g c9287g = (C9287g) obj2;
                    int m15413F = m15413F("fox", c9287g.f39152a);
                    int i14 = ((i10 - 1) * 30) + i11 + 1;
                    EnumC9348m0 enumC9348m0 = EnumC9348m0.f39378n;
                    String str6 = c9287g.f39152a;
                    arrayList.add(new C9132P2(m15413F, i14, c9287g.f39154c, "Hentai", "HENTAI_MANGA", 0, (m15413F("fox-score", str6) % 33) + 65, 1, 0, true, m15413F("fox-seed", str6), c9287g.f39153b, null, "Illustrated gallery. Page count is resolved when opened.", AbstractC1147p.m2295G0(AbstractC1145n.m2276j0(new String[]{"Hentai", "Manga", str4})), "hentaifox", AbstractC5147m.m8443n("https://hentaifox.com/gallery/", str6, "/"), null, false, false, null, 16650240));
                    i11 = i13;
                }
                return arrayList;
            }
        }
        c9003b = new C9003B(this, abstractC3097c);
        Object obj3 = c9003b.f37694s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9003b.f37696u;
        if (i9 != 0) {
        }
        String str52 = (String) obj3;
        c9347m.getClass();
        AbstractC5444k.m9028h(str52, "html");
        List m12199B02 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(C7047n.m12321c(C9347m.f39375g, str52), new C8077d6(11)), new C8077d6(12)), C9337l.f39333t));
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m12199B02, 10));
        while (r2.hasNext()) {
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15443m(C9132P2 c9132p2, AbstractC3097c abstractC3097c) {
        C9030E c9030e;
        int i8;
        C9347m c9347m;
        String m15546d;
        C9297h c9297h;
        Object obj;
        String str;
        JSONObject jSONObject;
        List list;
        String str2;
        String optString;
        String str3;
        Object m7903z;
        String host;
        String m15546d2;
        String m15546d3;
        Integer m12394L0;
        if (abstractC3097c instanceof C9030E) {
            c9030e = (C9030E) abstractC3097c;
            int i9 = c9030e.f37781s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9030e.f37781s = i9 - Integer.MIN_VALUE;
                Object obj2 = c9030e.f37779q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9030e.f37781s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (!AbstractC5444k.m9023c(c9132p2.f38365p, "hentaifox")) {
                        throw new IllegalArgumentException("Not a HentaiFox gallery");
                    }
                    C9347m c9347m2 = C9347m.f39369a;
                    c9030e.f37778p = c9347m2;
                    c9030e.f37781s = 1;
                    Object m15427o = m15427o(this, c9132p2.f38366q, c9030e, 6);
                    if (m15427o == enumC2975a) {
                        return enumC2975a;
                    }
                    obj2 = m15427o;
                    c9347m = c9347m2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9347m = c9030e.f37778p;
                    AbstractC4759u.m7881Y(obj2);
                }
                String str4 = (String) obj2;
                c9347m.getClass();
                AbstractC5444k.m9028h(str4, "html");
                m15546d = C9347m.m15546d(str4, "load_dir");
                if (m15546d != null) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= m15546d.length()) {
                            break;
                        }
                        if (!Character.isDigit(m15546d.charAt(i10))) {
                            m15546d = null;
                            break;
                        }
                        i10++;
                    }
                    if (m15546d != null && (m15546d2 = C9347m.m15546d(str4, "load_id")) != null) {
                        int i11 = 0;
                        while (true) {
                            if (i11 >= m15546d2.length()) {
                                break;
                            }
                            if (!Character.isDigit(m15546d2.charAt(i11))) {
                                m15546d2 = null;
                                break;
                            }
                            i11++;
                        }
                        if (m15546d2 != null && (m15546d3 = C9347m.m15546d(str4, "load_pages")) != null && (m12394L0 = AbstractC7056w.m12394L0(m15546d3)) != null) {
                            c9297h = new C9297h(m15546d, AbstractC3487a.m6301E(m12394L0.intValue(), 1, 2000), m15546d2);
                            if (c9297h == null) {
                                list = C1157z.f3959m;
                            } else {
                                StringBuilder sb = new StringBuilder("/");
                                sb.append(c9297h.f39197a);
                                sb.append("/");
                                String m8448s = AbstractC5147m.m8448s(sb, c9297h.f39198b, "/");
                                C6897h c6897h = new C6897h(AbstractC6904o.m12211x0(C7047n.m12321c(C9347m.f39372d, str4), new C8077d6(13)));
                                while (true) {
                                    if (!c6897h.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    obj = c6897h.next();
                                    URI uri = (URI) obj;
                                    if (AbstractC5444k.m9023c(uri.getScheme(), "https") && (host = uri.getHost()) != null && AbstractC7056w.m12383A0(host, ".hentaifox.com", false)) {
                                        String path = uri.getPath();
                                        AbstractC5444k.m9027g(path, "getPath(...)");
                                        if (AbstractC5444k.m9023c(AbstractC7049p.m12330B1('/', path, path).concat("/"), m8448s)) {
                                            break;
                                        }
                                    }
                                }
                                URI uri2 = (URI) obj;
                                if (uri2 == null || (str = uri2.getHost()) == null) {
                                    str = "i3.hentaifox.com";
                                }
                                C7045l m12323b = C9347m.f39377i.m12323b(str4, 0);
                                if (m12323b == null || (str3 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
                                    jSONObject = null;
                                } else {
                                    try {
                                        m7903z = new JSONObject(str3);
                                    } catch (Throwable th) {
                                        m7903z = AbstractC4759u.m7903z(th);
                                    }
                                    if (m7903z instanceof C0913l) {
                                        m7903z = null;
                                    }
                                    jSONObject = (JSONObject) m7903z;
                                }
                                C6434f c6434f = new C6434f(1, c9297h.f39199c, 1);
                                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c6434f, 10));
                                C6433e it = c6434f.iterator();
                                while (it.f25940o) {
                                    int mo2221a = it.mo2221a();
                                    String m12376y1 = (jSONObject == null || (optString = jSONObject.optString(String.valueOf(mo2221a))) == null) ? null : AbstractC7049p.m12376y1(',', optString, optString);
                                    if (m12376y1 != null) {
                                        int hashCode = m12376y1.hashCode();
                                        if (hashCode != 97) {
                                            if (hashCode != 103) {
                                                if (hashCode != 106) {
                                                    if (hashCode == 112 && m12376y1.equals("p")) {
                                                        str2 = "png";
                                                    }
                                                } else if (m12376y1.equals("j")) {
                                                    str2 = "jpg";
                                                }
                                            } else if (m12376y1.equals("g")) {
                                                str2 = "gif";
                                            }
                                        } else if (m12376y1.equals("a")) {
                                            str2 = "avif";
                                        }
                                        StringBuilder m8450u = AbstractC5147m.m8450u("https://", mo2221a, str, m8448s, ".");
                                        m8450u.append(str2);
                                        arrayList.add(m8450u.toString());
                                    }
                                    str2 = "webp";
                                    StringBuilder m8450u2 = AbstractC5147m.m8450u("https://", mo2221a, str, m8448s, ".");
                                    m8450u2.append(str2);
                                    arrayList.add(m8450u2.toString());
                                }
                                list = arrayList;
                            }
                            if (list.isEmpty()) {
                                throw new IllegalStateException("The gallery did not publish its page list");
                            }
                            return new C9247c(list);
                        }
                    }
                }
                c9297h = null;
                if (c9297h == null) {
                }
                if (list.isEmpty()) {
                }
            }
        }
        c9030e = new C9030E(this, abstractC3097c);
        Object obj22 = c9030e.f37779q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9030e.f37781s;
        if (i8 != 0) {
        }
        String str42 = (String) obj22;
        c9347m.getClass();
        AbstractC5444k.m9028h(str42, "html");
        m15546d = C9347m.m15546d(str42, "load_dir");
        if (m15546d != null) {
        }
        c9297h = null;
        if (c9297h == null) {
        }
        if (list.isEmpty()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009d, code lost:
    
        if (r0 == r3) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0064, code lost:
    
        if (r8.m17199d(r1) == r3) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15444p(String str, boolean z8, AbstractC3097c abstractC3097c) {
        C9039F c9039f;
        EnumC2975a enumC2975a;
        int i8;
        C10725c c10725c;
        String str2;
        boolean z9;
        long j8;
        long j9;
        String str3;
        try {
            if (abstractC3097c instanceof C9039F) {
                c9039f = (C9039F) abstractC3097c;
                int i9 = c9039f.f37824t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9039f.f37824t = i9 - Integer.MIN_VALUE;
                    Object obj = c9039f.f37822r;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c9039f.f37824t;
                    c10725c = f39112c;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        str2 = str;
                        c9039f.f37820p = str2;
                        z9 = z8;
                        c9039f.f37821q = z9;
                        c9039f.f37824t = 1;
                    } else if (i8 == 1) {
                        z9 = c9039f.f37821q;
                        String str4 = c9039f.f37820p;
                        AbstractC4759u.m7881Y(obj);
                        str2 = str4;
                    } else {
                        if (i8 != 2) {
                            if (i8 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            return obj;
                        }
                        z9 = c9039f.f37821q;
                        str3 = c9039f.f37820p;
                        AbstractC4759u.m7881Y(obj);
                        str2 = str3;
                        ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                        C3391h2 c3391h2 = new C3391h2(str2, z9);
                        c9039f.f37820p = null;
                        c9039f.f37824t = 3;
                        obj = AbstractC7635F.m13210B(executorC10362d, c3391h2, c9039f);
                    }
                    long nanoTime = System.nanoTime();
                    j8 = f39113d;
                    j9 = (nanoTime - j8) / 1000000;
                    if (j8 != 0 && j9 < 180) {
                        c9039f.f37820p = str2;
                        c9039f.f37821q = z9;
                        c9039f.f37824t = 2;
                        if (AbstractC7635F.m13231l(180 - j9, c9039f) != enumC2975a) {
                            return enumC2975a;
                        }
                        str3 = str2;
                        str2 = str3;
                    }
                    ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                    C3391h2 c3391h22 = new C3391h2(str2, z9);
                    c9039f.f37820p = null;
                    c9039f.f37824t = 3;
                    obj = AbstractC7635F.m13210B(executorC10362d2, c3391h22, c9039f);
                }
            }
            if (i8 != 0) {
            }
            long nanoTime2 = System.nanoTime();
            j8 = f39113d;
            j9 = (nanoTime2 - j8) / 1000000;
            if (j8 != 0) {
                c9039f.f37820p = str2;
                c9039f.f37821q = z9;
                c9039f.f37824t = 2;
                if (AbstractC7635F.m13231l(180 - j9, c9039f) != enumC2975a) {
                }
            }
            ExecutorC10362d executorC10362d22 = AbstractC7655P.f31476b;
            C3391h2 c3391h222 = new C3391h2(str2, z9);
            c9039f.f37820p = null;
            c9039f.f37824t = 3;
            obj = AbstractC7635F.m13210B(executorC10362d22, c3391h222, c9039f);
        } finally {
            f39113d = System.nanoTime();
            c10725c.m17201f(null);
        }
        c9039f = new C9039F(this, abstractC3097c);
        Object obj2 = c9039f.f37822r;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c9039f.f37824t;
        c10725c = f39112c;
    }
}

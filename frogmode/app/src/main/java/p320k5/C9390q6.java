package p320k5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p050F6.C1144m;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p384s.C10835o;
import p449z7.C12504y;

/* renamed from: k5.q6 */
/* loaded from: classes3.dex */
public final class C9390q6 {

    /* renamed from: h */
    public static C0911j f39633h;

    /* renamed from: a */
    public static final C9390q6 f39626a = new C9390q6();

    /* renamed from: b */
    public static final Object f39627b = AbstractC1125G.m2226e0(new C0911j("Tracks", "EgWKAQIIAWoMEA4QChADEAQQCRAF"), new C0911j("Artists", "EgWKAQIgAWoMEA4QChADEAQQCRAF"), new C0911j("Albums", "EgWKAQIYAWoMEA4QChADEAQQCRAF"), new C0911j("Playlists", "EgeKAQQoAEABagwQDhAKEAMQBBAJEAU="));

    /* renamed from: c */
    public static final Object f39628c = AbstractC1125G.m2226e0(new C0911j("Tracks", "track"), new C0911j("Artists", "artist"), new C0911j("Albums", "album"), new C0911j("Playlists", "playlist"));

    /* renamed from: d */
    public static final C7047n f39629d = new C7047n("[A-Za-z0-9_-]{1,180}");

    /* renamed from: e */
    public static final C7047n f39630e = new C7047n("[A-Za-z0-9_-]{11}");

    /* renamed from: f */
    public static final C7047n f39631f = new C7047n(AbstractC7049p.m12333E1(" \"INNERTUBE_CLIENT_VERSION\"\\s*:\\s*\"([0-9.]+)\" ").toString());

    /* renamed from: g */
    public static final C10725c f39632g = new C10725c();

    /* renamed from: i */
    public static final C10835o f39634i = new C10835o(48);

    /* renamed from: b */
    public static final String m15605b(JSONObject jSONObject) {
        String m2306R0 = jSONObject != null ? AbstractC1147p.m2306R0(m15609f(jSONObject, "runs"), "", null, null, 0, null, new C9124O3(16), 30) : null;
        return m2306R0 == null ? "" : m2306R0;
    }

    /* renamed from: c */
    public static String m15606c(JSONObject jSONObject, String str) {
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        String m2306R0 = optJSONObject != null ? AbstractC1147p.m2306R0(m15609f(optJSONObject, "runs"), "", null, null, 0, null, new C9124O3(14), 30) : null;
        return m2306R0 == null ? "" : m2306R0;
    }

    /* renamed from: d */
    public static C9334k6 m15607d(JSONObject jSONObject, String str) {
        String optString;
        if (jSONObject != null && (optString = jSONObject.optString("browseId")) != null) {
            String str2 = f39629d.m12325e(optString) ? optString : null;
            if (str2 != null) {
                String optString2 = jSONObject.optString("params");
                AbstractC5444k.m9027g(optString2, "optString(...)");
                return new C9334k6("browse", "browseId", str2, optString2, str);
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final void m15608e(String str, C1326d c1326d, Object obj) {
        if (!(obj instanceof JSONObject)) {
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i8 = 0; i8 < length; i8++) {
                    m15608e(str, c1326d, jSONArray.opt(i8));
                }
                return;
            }
            return;
        }
        JSONObject jSONObject = (JSONObject) obj;
        Iterator<String> keys = jSONObject.keys();
        AbstractC5444k.m9027g(keys, "keys(...)");
        while (keys.hasNext()) {
            String next = keys.next();
            if (AbstractC5444k.m9023c(next, str)) {
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                if (optJSONObject != null) {
                    c1326d.add(optJSONObject);
                }
            } else {
                m15608e(str, c1326d, jSONObject.opt(next));
            }
        }
    }

    /* renamed from: f */
    public static ArrayList m15609f(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray != null ? optJSONArray.length() : 0);
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            JSONObject optJSONObject = optJSONArray != null ? optJSONArray.optJSONObject(it.mo2221a()) : null;
            if (optJSONObject != null) {
                arrayList.add(optJSONObject);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static C9324j6 m15610h(JSONObject jSONObject, C9334k6 c9334k6, String str, C9132P2 c9132p2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        JSONObject optJSONObject;
        JSONObject jSONObject2;
        C9334k6 m15607d;
        C9334k6 c9334k62 = c9334k6;
        String str2 = str;
        C9132P2 c9132p22 = c9132p2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (AbstractC5444k.m9023c(c9132p22 != null ? c9132p22.f38354e : null, "ARTIST") && AbstractC5444k.m9023c(str2, "Albums") && AbstractC5444k.m9023c(c9334k62.f39319b, "browseId") && c9334k62.f39322e.length() == 0) {
            C1326d m7859A = AbstractC4759u.m7859A();
            m15608e("musicCarouselShelfRenderer", m7859A, jSONObject);
            ListIterator listIterator = AbstractC4759u.m7898t(m7859A).listIterator(0);
            while (true) {
                C1325c c1325c = (C1325c) listIterator;
                if (!c1325c.hasNext()) {
                    break;
                }
                JSONObject jSONObject3 = (JSONObject) c1325c.next();
                JSONObject optJSONObject2 = jSONObject3.optJSONObject("header");
                if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("musicCarouselShelfBasicHeaderRenderer")) == null) {
                    arrayList = arrayList3;
                    arrayList2 = arrayList4;
                } else {
                    String m15606c = m15606c(optJSONObject, "title");
                    if (AbstractC1130L.m2244W("Albums", "Singles & EPs", "Compilations").contains(m15606c)) {
                        C9334k6 c9334k63 = c9334k62;
                        String str3 = str2;
                        C9132P2 c9132p23 = c9132p22;
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                        m15611i(c9334k63, str3, c9132p23, arrayList, arrayList2, jSONObject3, m15606c);
                        c9334k62 = c9334k63;
                        JSONObject optJSONObject3 = optJSONObject.optJSONObject("moreContentButton");
                        if (optJSONObject3 != null) {
                            C1326d m7859A2 = AbstractC4759u.m7859A();
                            m15608e("browseEndpoint", m7859A2, optJSONObject3);
                            C1326d m7898t = AbstractC4759u.m7898t(m7859A2);
                            if (m7898t != null && (jSONObject2 = (JSONObject) AbstractC1147p.m2301M0(m7898t)) != null && (m15607d = m15607d(jSONObject2, m15606c)) != null) {
                                arrayList2.add(m15607d);
                            }
                        }
                    } else {
                        str2 = str;
                        c9132p22 = c9132p2;
                    }
                }
                str2 = str;
                arrayList4 = arrayList2;
                arrayList3 = arrayList;
                c9132p22 = c9132p2;
            }
        } else {
            ArrayList arrayList5 = arrayList3;
            ArrayList arrayList6 = arrayList4;
            for (String str4 : AbstractC1148q.m2345h0("musicShelfRenderer", "musicPlaylistShelfRenderer", "gridRenderer", "musicShelfContinuation", "musicPlaylistShelfContinuation", "gridContinuation", "appendContinuationItemsAction")) {
                C1326d m7859A3 = AbstractC4759u.m7859A();
                m15608e(str4, m7859A3, jSONObject);
                ListIterator listIterator2 = AbstractC4759u.m7898t(m7859A3).listIterator(0);
                while (true) {
                    C1325c c1325c2 = (C1325c) listIterator2;
                    if (c1325c2.hasNext()) {
                        JSONObject jSONObject4 = (JSONObject) c1325c2.next();
                        ArrayList arrayList7 = arrayList6;
                        ArrayList arrayList8 = arrayList5;
                        m15611i(c9334k62, str, c9132p2, arrayList8, arrayList7, jSONObject4, c9334k62.f39322e);
                        if (AbstractC5444k.m9023c(c9132p2 != null ? c9132p2.f38354e : null, "ARTIST") && AbstractC5444k.m9023c(str, "Tracks")) {
                            String str5 = c9132p2.f38365p;
                            if (AbstractC5444k.m9023c(c9334k62.f39320c, AbstractC7049p.m12375x1(':', str5, str5))) {
                                JSONObject optJSONObject4 = jSONObject4.optJSONObject("bottomEndpoint");
                                C9334k6 m15607d2 = m15607d(optJSONObject4 != null ? optJSONObject4.optJSONObject("browseEndpoint") : null, "");
                                if (m15607d2 != null) {
                                    arrayList7.add(m15607d2);
                                }
                            }
                        }
                        arrayList5 = arrayList8;
                        arrayList6 = arrayList7;
                    }
                }
                arrayList5 = arrayList5;
                arrayList6 = arrayList6;
            }
            arrayList4 = arrayList6;
            arrayList3 = arrayList5;
        }
        return new C9324j6(arrayList3, arrayList4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:201:0x01e6, code lost:
    
        if (r4 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x01e8, code lost:
    
        r4 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0270, code lost:
    
        if (r4 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x00af, code lost:
    
        if (r1.m12325e(r0) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x00ce, code lost:
    
        if (p320k5.C9390q6.f39629d.m12325e(r0) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        if (r0 == null) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36, types: [z7.z] */
    /* JADX WARN: Type inference failed for: r1v37, types: [z7.z] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v41, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v73 */
    /* JADX WARN: Type inference failed for: r43v0 */
    /* JADX WARN: Type inference failed for: r43v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r43v2 */
    /* JADX WARN: Type inference failed for: r43v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.Map] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m15611i(C9334k6 c9334k6, String str, C9132P2 c9132p2, ArrayList arrayList, ArrayList arrayList2, JSONObject jSONObject, String str2) {
        String str3;
        C9334k6 c9334k62;
        JSONObject optJSONObject;
        JSONObject jSONObject2;
        ArrayList arrayList3;
        String str4;
        String str5;
        String optString;
        int i8;
        String str6;
        String str7;
        Object obj;
        String str8;
        Object obj2;
        String str9;
        int i9;
        JSONObject optJSONObject2;
        String optString2;
        Integer num;
        String str10;
        String str11;
        JSONObject optJSONObject3;
        JSONObject jSONObject3;
        C9132P2 c9132p22;
        String str12;
        JSONObject optJSONObject4;
        Iterator it;
        Object next;
        JSONObject jSONObject4;
        String optString3;
        ?? r12;
        String str13;
        String str14;
        String str15;
        ?? r43;
        C9132P2 m15267a;
        String str16;
        String str17 = str;
        String str18 = str2;
        String str19 = "contents";
        String str20 = "items";
        String str21 = "continuationItems";
        ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(m15609f(jSONObject, "contents"), m15609f(jSONObject, "items")), m15609f(jSONObject, "continuationItems"));
        int size = m2317c1.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            JSONObject jSONObject5 = (JSONObject) m2317c1.get(i10);
            JSONObject optJSONObject5 = jSONObject5.optJSONObject("musicResponsiveListItemRenderer");
            if (optJSONObject5 == null && (optJSONObject5 = jSONObject5.optJSONObject("musicTwoRowItemRenderer")) == null) {
                i10 = i11;
            } else {
                AbstractC5444k.m9028h(str17, "scope");
                AbstractC5444k.m9028h(str18, "group");
                String str22 = (String) f39628c.get(str17);
                if (str22 == null) {
                    arrayList3 = m2317c1;
                    str13 = str20;
                    str14 = str21;
                    i8 = size;
                    str15 = str19;
                    m15267a = null;
                } else {
                    JSONObject optJSONObject6 = optJSONObject5.optJSONObject("navigationEndpoint");
                    String str23 = "browseId";
                    if (str22.equals("track")) {
                        arrayList3 = m2317c1;
                        JSONObject optJSONObject7 = optJSONObject5.optJSONObject("playlistItemData");
                        str4 = str20;
                        C7047n c7047n = f39630e;
                        str5 = str21;
                        if (optJSONObject7 != null && (optString = optJSONObject7.optString("videoId")) != null) {
                            if (!c7047n.m12325e(optString)) {
                                optString = null;
                            }
                        }
                        if (optJSONObject6 != null) {
                            JSONObject optJSONObject8 = optJSONObject6.optJSONObject("watchEndpoint");
                            if (optJSONObject8 != null) {
                                optString = optJSONObject8.optString("videoId");
                                if (optString != null) {
                                }
                            }
                        }
                        optString = null;
                        if (optString != null) {
                            i8 = size;
                        } else {
                            ArrayList m15609f = m15609f(optJSONObject5, "flexColumns");
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it2 = m15609f.iterator();
                            while (true) {
                                Iterator it3 = it2;
                                if (!it2.hasNext()) {
                                    break;
                                }
                                int i12 = size;
                                JSONObject optJSONObject9 = ((JSONObject) it3.next()).optJSONObject("musicResponsiveListItemFlexColumnRenderer");
                                JSONObject optJSONObject10 = optJSONObject9 != null ? optJSONObject9.optJSONObject("text") : null;
                                if (optJSONObject10 != null) {
                                    arrayList4.add(optJSONObject10);
                                }
                                it2 = it3;
                                size = i12;
                            }
                            i8 = size;
                            String m15605b = m15605b((JSONObject) AbstractC1147p.m2301M0(arrayList4));
                            if (AbstractC7049p.m12354c1(m15605b)) {
                                m15605b = m15606c(optJSONObject5, "title");
                            }
                            String obj3 = AbstractC7049p.m12333E1(m15605b).toString();
                            if (!AbstractC7049p.m12354c1(obj3)) {
                                JSONObject jSONObject6 = (JSONObject) AbstractC1147p.m2302N0(1, arrayList4);
                                String m15605b2 = m15605b(jSONObject6);
                                if (AbstractC7049p.m12354c1(m15605b2)) {
                                    str6 = obj3;
                                    m15605b2 = m15606c(optJSONObject5, "subtitle");
                                } else {
                                    str6 = obj3;
                                }
                                String str24 = m15605b2;
                                if (str22.equals("artist")) {
                                    str7 = "album";
                                    obj = "track";
                                    str8 = str6;
                                } else {
                                    str7 = "album";
                                    if (str22.equals("album")) {
                                        if (jSONObject6 != null) {
                                            ArrayList m15609f2 = m15609f(jSONObject6, "runs");
                                            int size2 = m15609f2.size();
                                            obj = "track";
                                            int i13 = 0;
                                            while (true) {
                                                if (i13 >= size2) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = m15609f2.get(i13);
                                                ArrayList arrayList5 = m15609f2;
                                                int i14 = i13 + 1;
                                                JSONObject optJSONObject11 = ((JSONObject) obj2).optJSONObject("navigationEndpoint");
                                                if (optJSONObject11 == null || (optJSONObject2 = optJSONObject11.optJSONObject("browseEndpoint")) == null || (optString2 = optJSONObject2.optString(str23)) == null) {
                                                    str9 = str23;
                                                    i9 = i14;
                                                } else {
                                                    str9 = str23;
                                                    i9 = i14;
                                                    if (AbstractC7056w.m12391I0(optString2, "UC", false)) {
                                                        break;
                                                    }
                                                }
                                                m15609f2 = arrayList5;
                                                str23 = str9;
                                                i13 = i9;
                                            }
                                            JSONObject jSONObject7 = (JSONObject) obj2;
                                            if (jSONObject7 != null) {
                                                str8 = jSONObject7.optString("text");
                                                if (str8 == null) {
                                                    str8 = "";
                                                }
                                                if (AbstractC7049p.m12354c1(str8)) {
                                                    str8 = c9132p2 != null ? c9132p2.f38367r : null;
                                                }
                                            }
                                        } else {
                                            obj = "track";
                                        }
                                        str8 = null;
                                        if (str8 == null) {
                                        }
                                        if (AbstractC7049p.m12354c1(str8)) {
                                        }
                                    } else {
                                        obj = "track";
                                        if (jSONObject6 != null) {
                                            ArrayList m15609f3 = m15609f(jSONObject6, "runs");
                                            ArrayList arrayList6 = new ArrayList();
                                            int size3 = m15609f3.size();
                                            int i15 = 0;
                                            while (i15 < size3) {
                                                Object obj4 = m15609f3.get(i15);
                                                i15++;
                                                ArrayList arrayList7 = m15609f3;
                                                int i16 = size3;
                                                Set m2244W = AbstractC1130L.m2244W("•", "·");
                                                String optString4 = ((JSONObject) obj4).optString("text");
                                                AbstractC5444k.m9027g(optString4, "optString(...)");
                                                if (m2244W.contains(AbstractC7049p.m12333E1(optString4).toString())) {
                                                    break;
                                                }
                                                arrayList6.add(obj4);
                                                m15609f3 = arrayList7;
                                                size3 = i16;
                                            }
                                            str8 = AbstractC7049p.m12333E1(AbstractC1147p.m2306R0(arrayList6, "", null, null, 0, null, new C9124O3(15), 30)).toString();
                                        } else {
                                            str8 = null;
                                        }
                                        if (str8 == null) {
                                            str8 = "";
                                        }
                                        if (AbstractC7049p.m12354c1(str8)) {
                                            str8 = c9132p2 != null ? c9132p2.f38367r : null;
                                        }
                                    }
                                }
                                ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(arrayList4, 10));
                                int size4 = arrayList4.size();
                                int i17 = 0;
                                while (i17 < size4) {
                                    Object obj5 = arrayList4.get(i17);
                                    i17++;
                                    arrayList8.add(m15605b((JSONObject) obj5));
                                }
                                ArrayList m15609f4 = m15609f(optJSONObject5, "fixedColumns");
                                ArrayList arrayList9 = new ArrayList(AbstractC1149r.m2354q0(m15609f4, 10));
                                int size5 = m15609f4.size();
                                int i18 = 0;
                                while (i18 < size5) {
                                    Object obj6 = m15609f4.get(i18);
                                    i18++;
                                    ArrayList arrayList10 = m15609f4;
                                    JSONObject optJSONObject12 = ((JSONObject) obj6).optJSONObject("musicResponsiveListItemFixedColumnRenderer");
                                    String m15606c = optJSONObject12 != null ? m15606c(optJSONObject12, "text") : null;
                                    if (m15606c == null) {
                                        m15606c = "";
                                    }
                                    arrayList9.add(m15606c);
                                    m15609f4 = arrayList10;
                                }
                                ArrayList m2317c12 = AbstractC1147p.m2317c1(arrayList8, arrayList9);
                                int size6 = m2317c12.size();
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= size6) {
                                        num = null;
                                        break;
                                    }
                                    Object obj7 = m2317c12.get(i19);
                                    i19++;
                                    int m15612l = m15612l((String) obj7);
                                    num = Integer.valueOf(m15612l);
                                    if (m15612l <= 0) {
                                        num = null;
                                    }
                                    if (num != null) {
                                        break;
                                    }
                                }
                                int intValue = num != null ? num.intValue() : 0;
                                if (!str18.equals("Singles & EPs") && !AbstractC7056w.m12391I0(str24, "Single", false) && !AbstractC7056w.m12391I0(str24, "EP", false)) {
                                    if (str18.equals("Albums") || AbstractC7056w.m12391I0(str24, "Album", false)) {
                                        str11 = str7;
                                    } else if (AbstractC7056w.m12391I0(str24, "Compilation", false)) {
                                        str10 = "compilation";
                                        str11 = str10;
                                    } else {
                                        str11 = "";
                                    }
                                    C9466z1 c9466z1 = C9466z1.f39967a;
                                    String m8444o = AbstractC5147m.m8444o("ytmusic:", str22, ":", optString);
                                    Locale locale = Locale.ROOT;
                                    AbstractC5444k.m9027g(locale, "ROOT");
                                    String upperCase = str22.toUpperCase(locale);
                                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                                    optJSONObject3 = optJSONObject5.optJSONObject("thumbnail");
                                    if (optJSONObject3 == null || (optJSONObject3 = optJSONObject5.optJSONObject("thumbnailRenderer")) != null) {
                                        C1326d m7859A = AbstractC4759u.m7859A();
                                        m15608e("musicThumbnailRenderer", m7859A, optJSONObject3);
                                        jSONObject3 = (JSONObject) AbstractC1147p.m2301M0(AbstractC4759u.m7898t(m7859A));
                                        if (jSONObject3 != null && (optJSONObject4 = jSONObject3.optJSONObject("thumbnail")) != null) {
                                            it = m15609f(optJSONObject4, "thumbnails").iterator();
                                            if (it.hasNext()) {
                                                next = null;
                                            } else {
                                                next = it.next();
                                                if (it.hasNext()) {
                                                    int optInt = ((JSONObject) next).optInt("width");
                                                    do {
                                                        Object next2 = it.next();
                                                        int optInt2 = ((JSONObject) next2).optInt("width");
                                                        if (optInt < optInt2) {
                                                            next = next2;
                                                            optInt = optInt2;
                                                        }
                                                    } while (it.hasNext());
                                                }
                                            }
                                            jSONObject4 = (JSONObject) next;
                                            if (jSONObject4 != null && (optString3 = jSONObject4.optString("url")) != null) {
                                                try {
                                                    C12504y c12504y = new C12504y();
                                                    c9132p22 = null;
                                                } catch (IllegalArgumentException unused) {
                                                    c9132p22 = null;
                                                }
                                                try {
                                                    c12504y.m19782i(null, optString3);
                                                    r12 = c12504y.m19777d();
                                                } catch (IllegalArgumentException unused2) {
                                                    r12 = c9132p22;
                                                    if (r12 != 0) {
                                                    }
                                                    str12 = c9132p22;
                                                    if (str12 == 0) {
                                                    }
                                                    if (AbstractC7049p.m12354c1(str12)) {
                                                    }
                                                    C9132P2 c9132p23 = c9132p22;
                                                    str13 = str4;
                                                    str14 = str5;
                                                    str15 = str19;
                                                    C9132P2 m15708h = C9466z1.m15708h(m8444o, str6, upperCase, str8, str12, "", str, 0, 0, null, 896);
                                                    if (str22.equals(obj)) {
                                                    }
                                                    r43 = "";
                                                    m15267a = C9132P2.m15267a(m15708h, null, null, null, 0, 0, null, null, null, null, null, null, null, intValue, str11, r43, 2097151);
                                                    if (m15267a != null) {
                                                    }
                                                    str17 = str;
                                                    str18 = str2;
                                                    i10 = i11;
                                                    m2317c1 = arrayList3;
                                                    str19 = str15;
                                                    size = i8;
                                                    str20 = str13;
                                                    str21 = str14;
                                                }
                                                if (r12 != 0) {
                                                    boolean z8 = r12.f52741j;
                                                    ?? r13 = r12;
                                                    if (!z8) {
                                                        r13 = c9132p22;
                                                    }
                                                    if (r13 != 0) {
                                                        str12 = r13.f52740i;
                                                        if (str12 == 0) {
                                                            str12 = "";
                                                        }
                                                    }
                                                }
                                                str12 = c9132p22;
                                                if (str12 == 0) {
                                                }
                                            }
                                        }
                                        c9132p22 = null;
                                        str12 = c9132p22;
                                        if (str12 == 0) {
                                        }
                                    } else {
                                        str12 = "";
                                        c9132p22 = null;
                                    }
                                    if (AbstractC7049p.m12354c1(str12)) {
                                        str12 = c9132p2 != null ? c9132p2.f38361l : c9132p22;
                                        if (str12 == 0) {
                                            str12 = "";
                                        }
                                    }
                                    C9132P2 c9132p232 = c9132p22;
                                    str13 = str4;
                                    str14 = str5;
                                    str15 = str19;
                                    C9132P2 m15708h2 = C9466z1.m15708h(m8444o, str6, upperCase, str8, str12, "", str, 0, 0, null, 896);
                                    if (str22.equals(obj)) {
                                        if (c9132p2 != null) {
                                            C9132P2 c9132p24 = AbstractC5444k.m9023c(c9132p2.f38354e, "ALBUM") ? c9132p2 : c9132p232;
                                            if (c9132p24 != null && (str16 = c9132p24.f38352c) != null) {
                                                r43 = str16;
                                                m15267a = C9132P2.m15267a(m15708h2, null, null, null, 0, 0, null, null, null, null, null, null, null, intValue, str11, r43, 2097151);
                                            }
                                        }
                                        ?? r02 = (String) AbstractC1147p.m2302N0(1, AbstractC7049p.m12370s1(str24, new String[]{" • "}, 0, 6));
                                        if (r02 != 0 && m15612l(r02) <= 0) {
                                            c9132p232 = r02;
                                        }
                                        if (c9132p232 != null) {
                                            r43 = c9132p232;
                                            m15267a = C9132P2.m15267a(m15708h2, null, null, null, 0, 0, null, null, null, null, null, null, null, intValue, str11, r43, 2097151);
                                        }
                                    }
                                    r43 = "";
                                    m15267a = C9132P2.m15267a(m15708h2, null, null, null, 0, 0, null, null, null, null, null, null, null, intValue, str11, r43, 2097151);
                                }
                                str10 = "single";
                                str11 = str10;
                                C9466z1 c9466z12 = C9466z1.f39967a;
                                String m8444o2 = AbstractC5147m.m8444o("ytmusic:", str22, ":", optString);
                                Locale locale2 = Locale.ROOT;
                                AbstractC5444k.m9027g(locale2, "ROOT");
                                String upperCase2 = str22.toUpperCase(locale2);
                                AbstractC5444k.m9027g(upperCase2, "toUpperCase(...)");
                                optJSONObject3 = optJSONObject5.optJSONObject("thumbnail");
                                if (optJSONObject3 == null) {
                                }
                                C1326d m7859A2 = AbstractC4759u.m7859A();
                                m15608e("musicThumbnailRenderer", m7859A2, optJSONObject3);
                                jSONObject3 = (JSONObject) AbstractC1147p.m2301M0(AbstractC4759u.m7898t(m7859A2));
                                if (jSONObject3 != null) {
                                    it = m15609f(optJSONObject4, "thumbnails").iterator();
                                    if (it.hasNext()) {
                                    }
                                    jSONObject4 = (JSONObject) next;
                                    if (jSONObject4 != null) {
                                        C12504y c12504y2 = new C12504y();
                                        c9132p22 = null;
                                        c12504y2.m19782i(null, optString3);
                                        r12 = c12504y2.m19777d();
                                        if (r12 != 0) {
                                        }
                                        str12 = c9132p22;
                                        if (str12 == 0) {
                                        }
                                        if (AbstractC7049p.m12354c1(str12)) {
                                        }
                                        C9132P2 c9132p2322 = c9132p22;
                                        str13 = str4;
                                        str14 = str5;
                                        str15 = str19;
                                        C9132P2 m15708h22 = C9466z1.m15708h(m8444o2, str6, upperCase2, str8, str12, "", str, 0, 0, null, 896);
                                        if (str22.equals(obj)) {
                                        }
                                        r43 = "";
                                        m15267a = C9132P2.m15267a(m15708h22, null, null, null, 0, 0, null, null, null, null, null, null, null, intValue, str11, r43, 2097151);
                                    }
                                }
                                c9132p22 = null;
                                str12 = c9132p22;
                                if (str12 == 0) {
                                }
                                if (AbstractC7049p.m12354c1(str12)) {
                                }
                                C9132P2 c9132p23222 = c9132p22;
                                str13 = str4;
                                str14 = str5;
                                str15 = str19;
                                C9132P2 m15708h222 = C9466z1.m15708h(m8444o2, str6, upperCase2, str8, str12, "", str, 0, 0, null, 896);
                                if (str22.equals(obj)) {
                                }
                                r43 = "";
                                m15267a = C9132P2.m15267a(m15708h222, null, null, null, 0, 0, null, null, null, null, null, null, null, intValue, str11, r43, 2097151);
                            }
                        }
                        str13 = str4;
                        str14 = str5;
                        m15267a = null;
                        str15 = str19;
                    } else {
                        arrayList3 = m2317c1;
                        str4 = str20;
                        str5 = str21;
                        if (optJSONObject6 != null) {
                            JSONObject optJSONObject13 = optJSONObject6.optJSONObject("browseEndpoint");
                            if (optJSONObject13 != null) {
                                optString = optJSONObject13.optString("browseId");
                                if (optString != null) {
                                }
                            }
                        }
                        optString = null;
                        if (optString != null) {
                        }
                        str13 = str4;
                        str14 = str5;
                        m15267a = null;
                        str15 = str19;
                    }
                }
                if (m15267a != null) {
                    arrayList.add(m15267a);
                }
                str17 = str;
                str18 = str2;
                i10 = i11;
                m2317c1 = arrayList3;
                str19 = str15;
                size = i8;
                str20 = str13;
                str21 = str14;
            }
        }
        String str25 = str20;
        String str26 = str21;
        String str27 = str19;
        String str28 = c9334k6.f39318a;
        ArrayList m15609f5 = m15609f(jSONObject, "continuations");
        int size7 = m15609f5.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size7) {
                str3 = null;
                break;
            }
            Object obj8 = m15609f5.get(i20);
            i20++;
            JSONObject optJSONObject14 = ((JSONObject) obj8).optJSONObject("nextContinuationData");
            if (optJSONObject14 == null || (str3 = optJSONObject14.optString("continuation")) == null || str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                break;
            }
        }
        if (str3 == null) {
            JSONObject jSONObject8 = (JSONObject) AbstractC1147p.m2308T0(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(m15609f(jSONObject, str27), m15609f(jSONObject, str25)), m15609f(jSONObject, str26)));
            if (jSONObject8 != null && (optJSONObject = jSONObject8.optJSONObject("continuationItemRenderer")) != null) {
                C1326d m7859A3 = AbstractC4759u.m7859A();
                m15608e("continuationCommand", m7859A3, optJSONObject);
                C1326d m7898t = AbstractC4759u.m7898t(m7859A3);
                if (m7898t != null && (jSONObject2 = (JSONObject) AbstractC1147p.m2301M0(m7898t)) != null) {
                    str3 = jSONObject2.optString("token");
                }
            }
            str3 = null;
        }
        if (str3 != null) {
            String str29 = str3.length() > 0 ? str3 : null;
            if (str29 != null) {
                c9334k62 = new C9334k6(8, str28, "continuation", str29, null, str2);
                if (c9334k62 == null) {
                    arrayList2.add(c9334k62);
                    return;
                }
                return;
            }
        }
        c9334k62 = null;
        if (c9334k62 == null) {
        }
    }

    /* renamed from: l */
    public static int m15612l(String str) {
        int i8 = 0;
        Pattern compile = Pattern.compile("(?:^|[\\s•])(\\d{1,3}(?::[0-5]\\d){1,2})$");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String obj = AbstractC7049p.m12333E1(str).toString();
        AbstractC5444k.m9028h(obj, "input");
        Matcher matcher = compile.matcher(obj);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, obj);
        if (m6403k == null) {
            return 0;
        }
        Iterator it = AbstractC7049p.m12369r1((CharSequence) ((C1127I) m6403k.m12317a()).get(1), new char[]{':'}, 0, 6).iterator();
        while (it.hasNext()) {
            i8 = (i8 * 60) + Integer.parseInt((String) it.next());
        }
        return i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00c1, code lost:
    
        if (r1 == r4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00c3, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
    
        if (r1 == r4) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00c1 -> B:11:0x00c4). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15613a(int i8, AbstractC3097c abstractC3097c, String str, String str2, String str3) {
        C9354m6 c9354m6;
        int i9;
        String str4;
        String str5;
        int i10;
        String str6;
        String str7;
        Iterator it;
        String str8;
        String str9;
        Object obj;
        String str10;
        String str11 = str;
        if (abstractC3097c instanceof C9354m6) {
            c9354m6 = (C9354m6) abstractC3097c;
            int i11 = c9354m6.f39446w;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9354m6.f39446w = i11 - Integer.MIN_VALUE;
                Object obj2 = c9354m6.f39444u;
                Object obj3 = EnumC2975a.f10724m;
                i9 = c9354m6.f39446w;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (f39630e.m12325e(str11)) {
                        JSONObject put = new JSONObject().put("videoId", str11);
                        AbstractC5444k.m9027g(put, "put(...)");
                        c9354m6.f39439p = str11;
                        str4 = str2;
                        c9354m6.f39440q = str4;
                        str5 = str3;
                        c9354m6.f39441r = str5;
                        i10 = i8;
                        c9354m6.f39443t = i10;
                        c9354m6.f39446w = 1;
                        obj2 = m15615j("player", put, c9354m6);
                    }
                    return null;
                }
                if (i9 == 1) {
                    int i12 = c9354m6.f39443t;
                    String str12 = (String) c9354m6.f39441r;
                    String str13 = c9354m6.f39440q;
                    String str14 = c9354m6.f39439p;
                    AbstractC4759u.m7881Y(obj2);
                    i10 = i12;
                    str11 = str14;
                    str5 = str12;
                    str4 = str13;
                } else {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj4 = c9354m6.f39442s;
                    it = (Iterator) c9354m6.f39441r;
                    str6 = c9354m6.f39440q;
                    str7 = c9354m6.f39439p;
                    AbstractC4759u.m7881Y(obj2);
                    Object obj5 = obj4;
                    if (((Boolean) obj2).booleanValue()) {
                        String str15 = str7;
                        str8 = str6;
                        str9 = str15;
                        obj = obj5;
                        str10 = (String) obj;
                        if (str10 != null) {
                            return new C9321j3(str9, str8, str10, null, null, null, null, null, 184);
                        }
                        return null;
                    }
                    if (!it.hasNext()) {
                        String str16 = str7;
                        str8 = str6;
                        str9 = str16;
                        obj = null;
                        str10 = (String) obj;
                        if (str10 != null) {
                        }
                        return null;
                    }
                    Object next = it.next();
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    c9354m6.f39439p = str7;
                    c9354m6.f39440q = str6;
                    c9354m6.f39441r = it;
                    c9354m6.f39442s = next;
                    c9354m6.f39446w = 2;
                    obj2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9339l1((String) next, null), c9354m6);
                    obj5 = next;
                }
                C9409s7 c9409s7 = C9409s7.f39740a;
                Iterator it2 = C9409s7.m15648a((JSONObject) obj2, str11, str4, str5, i10).iterator();
                str6 = str5;
                str7 = str4;
                it = it2;
                if (!it.hasNext()) {
                }
            }
        }
        c9354m6 = new C9354m6(this, abstractC3097c);
        Object obj22 = c9354m6.f39444u;
        Object obj32 = EnumC2975a.f10724m;
        i9 = c9354m6.f39446w;
        if (i9 != 0) {
        }
        C9409s7 c9409s72 = C9409s7.f39740a;
        Iterator it22 = C9409s7.m15648a((JSONObject) obj22, str11, str4, str5, i10).iterator();
        str6 = str5;
        str7 = str4;
        it = it22;
        if (!it.hasNext()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x013a A[Catch: all -> 0x0048, TryCatch #1 {all -> 0x0048, blocks: (B:12:0x0042, B:14:0x0119, B:16:0x013a, B:18:0x014b, B:20:0x0153, B:26:0x0159, B:28:0x0162, B:30:0x016e, B:32:0x017e, B:34:0x0198, B:39:0x019e, B:40:0x00c0, B:42:0x00c8, B:44:0x00d0, B:46:0x00ee, B:47:0x00f5, B:52:0x01a8, B:54:0x01b2, B:58:0x01be, B:60:0x01ca, B:62:0x01ce, B:65:0x01e4, B:69:0x01d9), top: B:11:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0162 A[Catch: all -> 0x0048, LOOP:1: B:27:0x0160->B:28:0x0162, LOOP_END, TryCatch #1 {all -> 0x0048, blocks: (B:12:0x0042, B:14:0x0119, B:16:0x013a, B:18:0x014b, B:20:0x0153, B:26:0x0159, B:28:0x0162, B:30:0x016e, B:32:0x017e, B:34:0x0198, B:39:0x019e, B:40:0x00c0, B:42:0x00c8, B:44:0x00d0, B:46:0x00ee, B:47:0x00f5, B:52:0x01a8, B:54:0x01b2, B:58:0x01be, B:60:0x01ca, B:62:0x01ce, B:65:0x01e4, B:69:0x01d9), top: B:11:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017e A[Catch: all -> 0x0048, TryCatch #1 {all -> 0x0048, blocks: (B:12:0x0042, B:14:0x0119, B:16:0x013a, B:18:0x014b, B:20:0x0153, B:26:0x0159, B:28:0x0162, B:30:0x016e, B:32:0x017e, B:34:0x0198, B:39:0x019e, B:40:0x00c0, B:42:0x00c8, B:44:0x00d0, B:46:0x00ee, B:47:0x00f5, B:52:0x01a8, B:54:0x01b2, B:58:0x01be, B:60:0x01ca, B:62:0x01ce, B:65:0x01e4, B:69:0x01d9), top: B:11:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8 A[Catch: all -> 0x0048, TryCatch #1 {all -> 0x0048, blocks: (B:12:0x0042, B:14:0x0119, B:16:0x013a, B:18:0x014b, B:20:0x0153, B:26:0x0159, B:28:0x0162, B:30:0x016e, B:32:0x017e, B:34:0x0198, B:39:0x019e, B:40:0x00c0, B:42:0x00c8, B:44:0x00d0, B:46:0x00ee, B:47:0x00f5, B:52:0x01a8, B:54:0x01b2, B:58:0x01be, B:60:0x01ca, B:62:0x01ce, B:65:0x01e4, B:69:0x01d9), top: B:11:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b2 A[Catch: all -> 0x0048, TryCatch #1 {all -> 0x0048, blocks: (B:12:0x0042, B:14:0x0119, B:16:0x013a, B:18:0x014b, B:20:0x0153, B:26:0x0159, B:28:0x0162, B:30:0x016e, B:32:0x017e, B:34:0x0198, B:39:0x019e, B:40:0x00c0, B:42:0x00c8, B:44:0x00d0, B:46:0x00ee, B:47:0x00f5, B:52:0x01a8, B:54:0x01b2, B:58:0x01be, B:60:0x01ca, B:62:0x01ce, B:65:0x01e4, B:69:0x01d9), top: B:11:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ca A[Catch: all -> 0x0048, TryCatch #1 {all -> 0x0048, blocks: (B:12:0x0042, B:14:0x0119, B:16:0x013a, B:18:0x014b, B:20:0x0153, B:26:0x0159, B:28:0x0162, B:30:0x016e, B:32:0x017e, B:34:0x0198, B:39:0x019e, B:40:0x00c0, B:42:0x00c8, B:44:0x00d0, B:46:0x00ee, B:47:0x00f5, B:52:0x01a8, B:54:0x01b2, B:58:0x01be, B:60:0x01ca, B:62:0x01ce, B:65:0x01e4, B:69:0x01d9), top: B:11:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ce A[Catch: all -> 0x0048, TryCatch #1 {all -> 0x0048, blocks: (B:12:0x0042, B:14:0x0119, B:16:0x013a, B:18:0x014b, B:20:0x0153, B:26:0x0159, B:28:0x0162, B:30:0x016e, B:32:0x017e, B:34:0x0198, B:39:0x019e, B:40:0x00c0, B:42:0x00c8, B:44:0x00d0, B:46:0x00ee, B:47:0x00f5, B:52:0x01a8, B:54:0x01b2, B:58:0x01be, B:60:0x01ca, B:62:0x01ce, B:65:0x01e4, B:69:0x01d9), top: B:11:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d9 A[Catch: all -> 0x0048, TryCatch #1 {all -> 0x0048, blocks: (B:12:0x0042, B:14:0x0119, B:16:0x013a, B:18:0x014b, B:20:0x0153, B:26:0x0159, B:28:0x0162, B:30:0x016e, B:32:0x017e, B:34:0x0198, B:39:0x019e, B:40:0x00c0, B:42:0x00c8, B:44:0x00d0, B:46:0x00ee, B:47:0x00f5, B:52:0x01a8, B:54:0x01b2, B:58:0x01be, B:60:0x01ca, B:62:0x01ce, B:65:0x01e4, B:69:0x01d9), top: B:11:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0114 -> B:14:0x0119). Please report as a decompilation issue!!! */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15614g(String str, C9334k6 c9334k6, String str2, C9132P2 c9132p2, int i8, InterfaceC2717d interfaceC2717d) {
        C9363n6 c9363n6;
        int i9;
        C9344l6 c9344l6;
        InterfaceC10723a interfaceC10723a;
        int i10;
        String str3;
        C9132P2 c9132p22;
        int i11;
        boolean z8;
        List list;
        String str4 = str2;
        C9132P2 c9132p23 = c9132p2;
        if (interfaceC2717d instanceof C9363n6) {
            c9363n6 = (C9363n6) interfaceC2717d;
            int i12 = c9363n6.f39492y;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c9363n6.f39492y = i12 - Integer.MIN_VALUE;
                Object obj = c9363n6.f39490w;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9363n6.f39492y;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (i8 < 0) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    C10835o c10835o = f39634i;
                    synchronized (c10835o) {
                        try {
                            c9344l6 = (C9344l6) c10835o.m17402b(str);
                            if (c9344l6 != null) {
                                if (i8 <= 0 && System.nanoTime() - c9344l6.f39359d >= TimeUnit.MINUTES.toNanos(10L)) {
                                    c9344l6 = null;
                                }
                            }
                            c9344l6 = new C9344l6(c9334k6, str4, c9132p23);
                            c10835o.m17403c(str, c9344l6);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    C10725c c10725c = c9344l6.f39364i;
                    c9363n6.f39483p = str4;
                    c9363n6.f39484q = c9132p23;
                    c9363n6.f39485r = c9344l6;
                    c9363n6.f39486s = c10725c;
                    c9363n6.f39489v = i8;
                    c9363n6.f39492y = 1;
                    if (c10725c.m17199d(c9363n6) != enumC2975a) {
                        interfaceC10723a = c10725c;
                        i10 = i8;
                    }
                    return enumC2975a;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c9363n6.f39489v;
                    C9390q6 c9390q6 = c9363n6.f39488u;
                    C9334k6 c9334k62 = c9363n6.f39487t;
                    interfaceC10723a = c9363n6.f39486s;
                    c9344l6 = c9363n6.f39485r;
                    c9132p22 = c9363n6.f39484q;
                    str3 = c9363n6.f39483p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        c9390q6.getClass();
                        C9324j6 m15610h = m15610h((JSONObject) obj, c9334k62, str3, c9132p22);
                        c9344l6.f39361f.removeFirst();
                        c9344l6.f39362g.add(c9334k62);
                        ArrayList arrayList = m15610h.f39286b;
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i13 = 0;
                        while (i13 < size) {
                            Object obj2 = arrayList.get(i13);
                            i13++;
                            C9334k6 c9334k63 = (C9334k6) obj2;
                            if (!c9344l6.f39362g.contains(c9334k63) && !c9344l6.f39361f.contains(c9334k63)) {
                                arrayList2.add(obj2);
                            }
                        }
                        C1144m c1144m = c9344l6.f39361f;
                        int size2 = arrayList2.size();
                        int i14 = 0;
                        while (i14 < size2) {
                            Object obj3 = arrayList2.get(i14);
                            i14++;
                            c1144m.addLast((C9334k6) obj3);
                        }
                        ArrayList arrayList3 = c9344l6.f39360e;
                        ArrayList arrayList4 = m15610h.f39285a;
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = arrayList4.size();
                        int i15 = 0;
                        while (i15 < size3) {
                            Object obj4 = arrayList4.get(i15);
                            i15++;
                            int i16 = i10;
                            if (c9344l6.f39363h.add(new Integer(((C9132P2) obj4).f38350a))) {
                                arrayList5.add(obj4);
                            }
                            i10 = i16;
                        }
                        arrayList3.add(arrayList5);
                        i10 = i10;
                        if (c9344l6.f39360e.size() <= i10 || c9344l6.f39361f.isEmpty()) {
                            i11 = i10 + 1;
                            if (i11 >= c9344l6.f39360e.size() && c9344l6.f39361f.isEmpty()) {
                                z8 = false;
                                list = (List) AbstractC1147p.m2302N0(i10, c9344l6.f39360e);
                                if (list == null) {
                                    list = C1157z.f3959m;
                                }
                                return new C9264d6(!z8 ? new Integer(i11) : null, !z8 ? null : new Integer(c9344l6.f39363h.size()), list);
                            }
                            z8 = true;
                            list = (List) AbstractC1147p.m2302N0(i10, c9344l6.f39360e);
                            if (list == null) {
                            }
                            return new C9264d6(!z8 ? new Integer(i11) : null, !z8 ? null : new Integer(c9344l6.f39363h.size()), list);
                        }
                        c9334k62 = (C9334k6) c9344l6.f39361f.first();
                        JSONObject put = new JSONObject().put(c9334k62.f39319b, c9334k62.f39320c);
                        if (c9334k62.f39321d.length() > 0) {
                            put.put("params", c9334k62.f39321d);
                        }
                        C9390q6 c9390q62 = f39626a;
                        String str5 = c9334k62.f39318a;
                        AbstractC5444k.m9025e(put);
                        c9363n6.f39483p = str3;
                        c9363n6.f39484q = c9132p22;
                        c9363n6.f39485r = c9344l6;
                        c9363n6.f39486s = interfaceC10723a;
                        c9363n6.f39487t = c9334k62;
                        c9363n6.f39488u = c9390q62;
                        c9363n6.f39489v = i10;
                        c9363n6.f39492y = 2;
                        Object m15615j = c9390q62.m15615j(str5, put, c9363n6);
                        if (m15615j != enumC2975a) {
                            obj = m15615j;
                            c9390q6 = c9390q62;
                            c9390q6.getClass();
                            C9324j6 m15610h2 = m15610h((JSONObject) obj, c9334k62, str3, c9132p22);
                            c9344l6.f39361f.removeFirst();
                            c9344l6.f39362g.add(c9334k62);
                            ArrayList arrayList6 = m15610h2.f39286b;
                            ArrayList arrayList22 = new ArrayList();
                            int size4 = arrayList6.size();
                            int i132 = 0;
                            while (i132 < size4) {
                            }
                            C1144m c1144m2 = c9344l6.f39361f;
                            int size22 = arrayList22.size();
                            int i142 = 0;
                            while (i142 < size22) {
                            }
                            ArrayList arrayList32 = c9344l6.f39360e;
                            ArrayList arrayList42 = m15610h2.f39285a;
                            ArrayList arrayList52 = new ArrayList();
                            int size32 = arrayList42.size();
                            int i152 = 0;
                            while (i152 < size32) {
                            }
                            arrayList32.add(arrayList52);
                            i10 = i10;
                            if (c9344l6.f39360e.size() <= i10) {
                            }
                            i11 = i10 + 1;
                            if (i11 >= c9344l6.f39360e.size()) {
                                z8 = false;
                                list = (List) AbstractC1147p.m2302N0(i10, c9344l6.f39360e);
                                if (list == null) {
                                }
                                return new C9264d6(!z8 ? new Integer(i11) : null, !z8 ? null : new Integer(c9344l6.f39363h.size()), list);
                            }
                            z8 = true;
                            list = (List) AbstractC1147p.m2302N0(i10, c9344l6.f39360e);
                            if (list == null) {
                            }
                            return new C9264d6(!z8 ? new Integer(i11) : null, !z8 ? null : new Integer(c9344l6.f39363h.size()), list);
                        }
                        return enumC2975a;
                    } finally {
                        ((C10725c) interfaceC10723a).m17201f(null);
                    }
                }
                i10 = c9363n6.f39489v;
                InterfaceC10723a interfaceC10723a2 = c9363n6.f39486s;
                C9344l6 c9344l62 = c9363n6.f39485r;
                C9132P2 c9132p24 = c9363n6.f39484q;
                String str6 = c9363n6.f39483p;
                AbstractC4759u.m7881Y(obj);
                interfaceC10723a = interfaceC10723a2;
                str4 = str6;
                c9344l6 = c9344l62;
                c9132p23 = c9132p24;
                str3 = str4;
                c9132p22 = c9132p23;
                if (c9344l6.f39360e.size() <= i10) {
                }
                i11 = i10 + 1;
                if (i11 >= c9344l6.f39360e.size()) {
                }
                z8 = true;
                list = (List) AbstractC1147p.m2302N0(i10, c9344l6.f39360e);
                if (list == null) {
                }
                return new C9264d6(!z8 ? new Integer(i11) : null, !z8 ? null : new Integer(c9344l6.f39363h.size()), list);
            }
        }
        c9363n6 = new C9363n6(this, interfaceC2717d);
        Object obj5 = c9363n6.f39490w;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9363n6.f39492y;
        if (i9 != 0) {
        }
        str3 = str4;
        c9132p22 = c9132p23;
        if (c9344l6.f39360e.size() <= i10) {
        }
        i11 = i10 + 1;
        if (i11 >= c9344l6.f39360e.size()) {
        }
        z8 = true;
        list = (List) AbstractC1147p.m2302N0(i10, c9344l6.f39360e);
        if (list == null) {
        }
        return new C9264d6(!z8 ? new Integer(i11) : null, !z8 ? null : new Integer(c9344l6.f39363h.size()), list);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|(1:(1:(1:(2:11|12)(2:14|15))(14:16|17|18|19|20|21|22|(7:24|(1:26)|27|28|29|30|(1:32)(1:33))|34|27|28|29|30|(0)(0)))(1:42))(1:64)|43|44|(3:46|(1:48)(1:52)|(1:50))|53|54|(12:56|19|20|21|22|(0)|34|27|28|29|30|(0)(0))|32))|66|6|(0)(0)|43|44|(0)|53|54|(0)|32|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009a, code lost:
    
        if (r8 != null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c1, code lost:
    
        r7 = r4;
        r4 = r10;
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c9, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0071, code lost:
    
        if (r10.m17199d(r1) == r3) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d3 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:18:0x0043, B:19:0x00bc, B:61:0x00c9, B:22:0x00ca, B:24:0x00d3, B:28:0x00e8), top: B:17:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x014b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079 A[Catch: all -> 0x009d, TryCatch #5 {all -> 0x009d, blocks: (B:44:0x0075, B:46:0x0079, B:50:0x0096, B:54:0x00a1), top: B:43:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r4v17, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15615j(String str, JSONObject jSONObject, AbstractC3097c abstractC3097c) {
        C9372o6 c9372o6;
        EnumC2975a enumC2975a;
        int i8;
        String str2;
        JSONObject jSONObject2;
        C10725c c10725c;
        ?? r42;
        C0911j c0911j;
        JSONObject jSONObject3;
        String str3;
        Object m15721s;
        String str4;
        C7045l m12323b;
        String str5;
        try {
            if (abstractC3097c instanceof C9372o6) {
                c9372o6 = (C9372o6) abstractC3097c;
                int i9 = c9372o6.f39548u;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9372o6.f39548u = i9 - Integer.MIN_VALUE;
                    Object obj = c9372o6.f39546s;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c9372o6.f39548u;
                    String str6 = "";
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        str2 = str;
                        c9372o6.f39543p = str2;
                        jSONObject2 = jSONObject;
                        c9372o6.f39544q = jSONObject2;
                        c10725c = f39632g;
                        c9372o6.f39545r = c10725c;
                        c9372o6.f39548u = 1;
                    } else if (i8 == 1) {
                        ?? r43 = c9372o6.f39545r;
                        JSONObject jSONObject4 = c9372o6.f39544q;
                        String str7 = c9372o6.f39543p;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = r43;
                        jSONObject2 = jSONObject4;
                        str2 = str7;
                    } else {
                        if (i8 != 2) {
                            if (i8 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            return obj;
                        }
                        r42 = c9372o6.f39545r;
                        jSONObject3 = c9372o6.f39544q;
                        str3 = c9372o6.f39543p;
                        try {
                            try {
                                try {
                                    AbstractC4759u.m7881Y(obj);
                                    r42 = r42;
                                    str6 = (String) obj;
                                } catch (CancellationException e3) {
                                    throw e3;
                                }
                            } catch (Throwable th) {
                                th = th;
                                ((C10725c) r42).m17201f(null);
                                throw th;
                            }
                        } catch (IOException | IllegalStateException unused) {
                        }
                        str2 = str3;
                        m12323b = f39631f.m12323b(str6, 0);
                        if (m12323b != null) {
                            str5 = (String) ((C1127I) m12323b.m12317a()).get(1);
                            if (str5 != null) {
                            }
                            str4 = str5;
                            f39633h = new C0911j(new Long(System.nanoTime()), str4);
                            c10725c = r42;
                            jSONObject2 = jSONObject3;
                            c10725c.m17201f(null);
                            JSONObject put = new JSONObject().put("clientName", "WEB_REMIX").put("clientVersion", str4).put("hl", "en").put("gl", "US");
                            C9466z1 c9466z1 = C9466z1.f39967a;
                            JSONObject put2 = jSONObject2.put("context", new JSONObject().put("client", put));
                            AbstractC5444k.m9027g(put2, "put(...)");
                            c9372o6.f39543p = null;
                            c9372o6.f39544q = null;
                            c9372o6.f39545r = null;
                            c9372o6.f39548u = 3;
                            Object m15718l = c9466z1.m15718l(str2, put2, c9372o6);
                            return m15718l == enumC2975a ? enumC2975a : m15718l;
                        }
                        str5 = "1.20261124.13.00";
                        str4 = str5;
                        f39633h = new C0911j(new Long(System.nanoTime()), str4);
                        c10725c = r42;
                        jSONObject2 = jSONObject3;
                        c10725c.m17201f(null);
                        JSONObject put3 = new JSONObject().put("clientName", "WEB_REMIX").put("clientVersion", str4).put("hl", "en").put("gl", "US");
                        C9466z1 c9466z12 = C9466z1.f39967a;
                        JSONObject put22 = jSONObject2.put("context", new JSONObject().put("client", put3));
                        AbstractC5444k.m9027g(put22, "put(...)");
                        c9372o6.f39543p = null;
                        c9372o6.f39544q = null;
                        c9372o6.f39545r = null;
                        c9372o6.f39548u = 3;
                        Object m15718l2 = c9466z12.m15718l(str2, put22, c9372o6);
                        if (m15718l2 == enumC2975a) {
                        }
                    }
                    c0911j = f39633h;
                    if (c0911j != null) {
                        if (System.nanoTime() - ((Number) c0911j.f3268m).longValue() >= TimeUnit.HOURS.toNanos(4L)) {
                            c0911j = null;
                        }
                        if (c0911j != null) {
                            str4 = (String) c0911j.f3269n;
                        }
                    }
                    C9466z1 c9466z13 = C9466z1.f39967a;
                    c9372o6.f39543p = str2;
                    c9372o6.f39544q = jSONObject2;
                    c9372o6.f39545r = c10725c;
                    c9372o6.f39548u = 2;
                    m15721s = c9466z13.m15721s("https://music.youtube.com/", c9372o6);
                    if (m15721s != enumC2975a) {
                        C10725c c10725c2 = c10725c;
                        str3 = str2;
                        obj = m15721s;
                        jSONObject3 = jSONObject2;
                        r42 = c10725c2;
                        str6 = (String) obj;
                        str2 = str3;
                        m12323b = f39631f.m12323b(str6, 0);
                        if (m12323b != null) {
                        }
                        str5 = "1.20261124.13.00";
                        str4 = str5;
                        f39633h = new C0911j(new Long(System.nanoTime()), str4);
                        c10725c = r42;
                        jSONObject2 = jSONObject3;
                        c10725c.m17201f(null);
                        JSONObject put32 = new JSONObject().put("clientName", "WEB_REMIX").put("clientVersion", str4).put("hl", "en").put("gl", "US");
                        C9466z1 c9466z122 = C9466z1.f39967a;
                        JSONObject put222 = jSONObject2.put("context", new JSONObject().put("client", put32));
                        AbstractC5444k.m9027g(put222, "put(...)");
                        c9372o6.f39543p = null;
                        c9372o6.f39544q = null;
                        c9372o6.f39545r = null;
                        c9372o6.f39548u = 3;
                        Object m15718l22 = c9466z122.m15718l(str2, put222, c9372o6);
                        if (m15718l22 == enumC2975a) {
                        }
                    }
                }
            }
            c0911j = f39633h;
            if (c0911j != null) {
            }
            C9466z1 c9466z132 = C9466z1.f39967a;
            c9372o6.f39543p = str2;
            c9372o6.f39544q = jSONObject2;
            c9372o6.f39545r = c10725c;
            c9372o6.f39548u = 2;
            m15721s = c9466z132.m15721s("https://music.youtube.com/", c9372o6);
            if (m15721s != enumC2975a) {
            }
        } catch (Throwable th2) {
            th = th2;
            r42 = c10725c;
            ((C10725c) r42).m17201f(null);
            throw th;
        }
        c9372o6 = new C9372o6(this, abstractC3097c);
        Object obj2 = c9372o6.f39546s;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c9372o6.f39548u;
        String str62 = "";
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Map] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15616k(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C9381p6 c9381p6;
        C9390q6 c9390q6;
        int i9;
        int i10 = i8;
        if (abstractC3097c instanceof C9381p6) {
            c9381p6 = (C9381p6) abstractC3097c;
            int i11 = c9381p6.f39590s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9381p6.f39590s = i11 - Integer.MIN_VALUE;
                c9390q6 = this;
                C9381p6 c9381p62 = c9381p6;
                Object obj = c9381p62.f39588q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9381p62.f39590s;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9334k6 c9334k6 = new C9334k6(16, "search", "query", str, (String) AbstractC1125G.m2222a0(str2, f39627b), null);
                    c9381p62.f39587p = i10;
                    c9381p62.f39590s = 1;
                    Object m15614g = c9390q6.m15614g(AbstractC5147m.m8444o("search/", str2, "/", str), c9334k6, str2, null, i10 - 1, c9381p62);
                    if (m15614g == enumC2975a) {
                        return enumC2975a;
                    }
                    obj = m15614g;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c9381p62.f39587p;
                    AbstractC4759u.m7881Y(obj);
                }
                int i12 = i10;
                C9264d6 c9264d6 = (C9264d6) obj;
                List list = c9264d6.f39046a;
                Integer num = c9264d6.f39047b;
                return new C9190V7(list, i12, num == null, c9264d6.f39048c, num == null);
            }
        }
        c9390q6 = this;
        c9381p6 = new C9381p6(c9390q6, abstractC3097c);
        C9381p6 c9381p622 = c9381p6;
        Object obj2 = c9381p622.f39588q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9381p622.f39590s;
        if (i9 != 0) {
        }
        int i122 = i10;
        C9264d6 c9264d62 = (C9264d6) obj2;
        List list2 = c9264d62.f39046a;
        Integer num2 = c9264d62.f39047b;
        return new C9190V7(list2, i122, num2 == null, c9264d62.f39048c, num2 == null);
    }
}

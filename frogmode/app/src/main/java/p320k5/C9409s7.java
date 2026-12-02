package p320k5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p041E6.C0911j;
import p041E6.C0917p;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p193W4.C5324a;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p384s.C10835o;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.s7 */
/* loaded from: classes3.dex */
public final class C9409s7 {

    /* renamed from: a */
    public static final C9409s7 f39740a = new C9409s7();

    /* renamed from: b */
    public static final C12505z f39741b;

    /* renamed from: c */
    public static final C10835o f39742c;

    /* renamed from: d */
    public static final C7047n f39743d;

    static {
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, "https://www.youtube.com/");
        f39741b = c12504y.m19777d();
        f39742c = new C10835o(96);
        f39743d = new C7047n("[A-Za-z0-9_-]{11}");
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0151 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m15648a(JSONObject jSONObject, String str, String str2, String str3, int i8) {
        boolean z8;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        C0911j c0911j;
        C12505z c12505z;
        boolean z9;
        AbstractC5444k.m9028h(jSONObject, "response");
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str2, "title");
        AbstractC5444k.m9028h(str3, "artist");
        JSONObject optJSONObject3 = jSONObject.optJSONObject("playabilityStatus");
        boolean m9023c = AbstractC5444k.m9023c(optJSONObject3 != null ? optJSONObject3.optString("status") : null, "OK");
        C1157z c1157z = C1157z.f3959m;
        if (m9023c) {
            List m2345h0 = AbstractC1148q.m2345h0("adPlacements", "adSlots", "playerAds");
            if (!(m2345h0 instanceof Collection) || !m2345h0.isEmpty()) {
                Iterator it = m2345h0.iterator();
                while (it.hasNext()) {
                    JSONArray optJSONArray = jSONObject.optJSONArray((String) it.next());
                    if ((optJSONArray != null ? optJSONArray.length() : 0) > 0) {
                        z8 = true;
                        break;
                    }
                }
            }
            z8 = false;
            if (!z8 && (optJSONObject = jSONObject.optJSONObject("videoDetails")) != null && AbstractC5444k.m9023c(optJSONObject.optString("videoId"), str) && !optJSONObject.optBoolean("isLiveContent") && !optJSONObject.optBoolean("isPrivate")) {
                String optString = optJSONObject.optString("author");
                AbstractC5444k.m9027g(optString, "optString(...)");
                C9042F2 c9042f2 = C9042F2.f37831a;
                if (AbstractC5444k.m9023c(C9042F2.m15150l(AbstractC7049p.m12364m1(optString, " - Topic")), C9042F2.m15150l(str3))) {
                    String optString2 = optJSONObject.optString("title");
                    AbstractC5444k.m9027g(optString2, "optString(...)");
                    if (m15651e(optString2, str3, str2) && optJSONObject.optInt("lengthSeconds") > 0 && ((i8 <= 0 || Math.abs(optJSONObject.optInt("lengthSeconds") - i8) <= Math.max(4, i8 / 50)) && (optJSONObject2 = jSONObject.optJSONObject("streamingData")) != null)) {
                        ArrayList m2276j0 = AbstractC1145n.m2276j0(new JSONArray[]{optJSONObject2.optJSONArray("adaptiveFormats"), optJSONObject2.optJSONArray("formats")});
                        ArrayList arrayList = new ArrayList();
                        int size = m2276j0.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = m2276j0.get(i9);
                            i9++;
                            JSONArray jSONArray = (JSONArray) obj;
                            C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                            ArrayList arrayList2 = new ArrayList();
                            C6433e it2 = m6345m0.iterator();
                            while (it2.f25940o) {
                                JSONObject optJSONObject4 = jSONArray.optJSONObject(it2.mo2221a());
                                if (optJSONObject4 != null) {
                                    arrayList2.add(optJSONObject4);
                                }
                            }
                            AbstractC1154w.m2361v0(arrayList, arrayList2);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size2 = arrayList.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj2 = arrayList.get(i10);
                            i10++;
                            JSONObject jSONObject2 = (JSONObject) obj2;
                            String optString3 = jSONObject2.optString("mimeType");
                            AbstractC5444k.m9027g(optString3, "optString(...)");
                            String m12376y1 = AbstractC7049p.m12376y1(';', optString3, optString3);
                            boolean contains = AbstractC1130L.m2244W("audio/mp4", "audio/webm").contains(m12376y1);
                            boolean z10 = AbstractC1130L.m2244W("video/mp4", "video/webm").contains(m12376y1) && jSONObject2.optInt("audioChannels") > 0;
                            if (!jSONObject2.has("drmFamilies") && !jSONObject2.has("licenseInfos") && !jSONObject2.has("signatureCipher") && !jSONObject2.has("cipher") && (contains || z10)) {
                                String optString4 = jSONObject2.optString("url");
                                AbstractC5444k.m9027g(optString4, "optString(...)");
                                try {
                                    C12504y c12504y = new C12504y();
                                    c12504y.m19782i(null, optString4);
                                    c12505z = c12504y.m19777d();
                                } catch (IllegalArgumentException unused) {
                                    c12505z = null;
                                }
                                if (c12505z != null) {
                                    if (c12505z.f52741j) {
                                        if (c12505z.f52733b.length() == 0) {
                                            if ((c12505z.f52734c.length() == 0) && AbstractC7056w.m12383A0(c12505z.f52735d, ".googlevideo.com", false) && c12505z.m19787b().equals("/videoplayback")) {
                                                z9 = true;
                                                if (!z9) {
                                                    c12505z = null;
                                                }
                                                if (c12505z != null) {
                                                    int optInt = jSONObject2.optInt("bitrate");
                                                    if (!contains) {
                                                        optInt = -optInt;
                                                    }
                                                    c0911j = new C0911j(Integer.valueOf(optInt), c12505z.f52740i);
                                                    if (c0911j == null) {
                                                        arrayList3.add(c0911j);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    z9 = false;
                                    if (!z9) {
                                    }
                                    if (c12505z != null) {
                                    }
                                }
                            }
                            c0911j = null;
                            if (c0911j == null) {
                            }
                        }
                        List m2324j1 = AbstractC1147p.m2324j1(arrayList3, new C9392r(22));
                        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                        Iterator it3 = m2324j1.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add((String) ((C0911j) it3.next()).f3269n);
                        }
                        return AbstractC1147p.m2295G0(arrayList4);
                    }
                }
            }
        }
        return c1157z;
    }

    /* renamed from: b */
    public static JSONObject m15649b(String str, String str2) {
        int length;
        String m8443n = AbstractC5147m.m8443n("var ", str2, " = ");
        int m12352a1 = AbstractC7049p.m12352a1(str, m8443n, 0, false, 6);
        if (m12352a1 < 0 || (length = m8443n.length() + m12352a1) >= str.length() || str.charAt(length) != '{') {
            return null;
        }
        String substring = str.substring(length);
        AbstractC5444k.m9027g(substring, "substring(...)");
        Object nextValue = new JSONTokener(substring).nextValue();
        if (nextValue instanceof JSONObject) {
            return (JSONObject) nextValue;
        }
        return null;
    }

    /* renamed from: d */
    public static String m15650d(JSONObject jSONObject) {
        JSONArray optJSONArray;
        String optString;
        String str = null;
        if (jSONObject != null && (optString = jSONObject.optString("simpleText")) != null) {
            if (AbstractC7049p.m12354c1(optString)) {
                optString = null;
            }
            if (optString != null) {
                return optString;
            }
        }
        if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray("runs")) != null) {
            str = AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, optJSONArray.length()), "", null, null, 0, null, new C5324a(optJSONArray, 3), 30);
        }
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public static boolean m15651e(String str, String str2, String str3) {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        Pattern compile = Pattern.compile("\\s*[\\[(](?:official audio|official music video|official video)[\\])]\\s*$", C2792A.m5099a(2));
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(str).replaceAll("");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        String obj = AbstractC7049p.m12333E1(replaceAll).toString();
        C9042F2 c9042f2 = C9042F2.f37831a;
        String m15150l = C9042F2.m15150l(obj);
        String m15150l2 = C9042F2.m15150l(str3);
        if (AbstractC5444k.m9023c(m15150l, m15150l2)) {
            return true;
        }
        String m15150l3 = C9042F2.m15150l(str2);
        StringBuilder sb = new StringBuilder();
        sb.append(m15150l3);
        sb.append(" ");
        sb.append(m15150l2);
        return AbstractC5444k.m9023c(m15150l, sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011f A[ORIG_RETURN, RETURN] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m15652f(String str, String str2, int i8, LinkedHashSet linkedHashSet, Object obj) {
        boolean z8;
        Iterator it;
        JSONObject optJSONObject;
        int i9 = 0;
        if (!(obj instanceof JSONObject)) {
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                while (i9 < length) {
                    m15652f(str, str2, i8, linkedHashSet, jSONArray.opt(i9));
                    i9++;
                }
                return;
            }
            return;
        }
        JSONObject jSONObject = (JSONObject) obj;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("videoRenderer");
        if (optJSONObject2 == null) {
            Iterator<String> keys = jSONObject.keys();
            AbstractC5444k.m9027g(keys, "keys(...)");
            while (keys.hasNext()) {
                m15652f(str, str2, i8, linkedHashSet, jSONObject.opt(keys.next()));
            }
            return;
        }
        String m15650d = m15650d(optJSONObject2.optJSONObject("ownerText"));
        JSONArray optJSONArray = optJSONObject2.optJSONArray("ownerBadges");
        if (!AbstractC7056w.m12383A0(m15650d, " - Topic", false)) {
            if (optJSONArray != null) {
                Iterable m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                if (!(m6345m0 instanceof Collection) || !((Collection) m6345m0).isEmpty()) {
                    C6433e it2 = m6345m0.iterator();
                    while (it2.f25940o) {
                        JSONObject optJSONObject3 = optJSONArray.optJSONObject(it2.mo2221a());
                        if (AbstractC5444k.m9023c((optJSONObject3 == null || (optJSONObject = optJSONObject3.optJSONObject("metadataBadgeRenderer")) == null) ? null : optJSONObject.optString("style"), "BADGE_STYLE_TYPE_VERIFIED_ARTIST")) {
                        }
                    }
                }
            }
            z8 = false;
            it = AbstractC7049p.m12369r1(m15650d(optJSONObject2.optJSONObject("lengthText")), new char[]{':'}, 0, 6).iterator();
            while (it.hasNext()) {
                int i10 = i9 * 60;
                Integer m12394L0 = AbstractC7056w.m12394L0((String) it.next());
                if (m12394L0 == null) {
                    return;
                } else {
                    i9 = i10 + m12394L0.intValue();
                }
            }
            if (z8) {
                return;
            }
            C9042F2 c9042f2 = C9042F2.f37831a;
            if (AbstractC5444k.m9023c(C9042F2.m15150l(AbstractC7049p.m12364m1(m15650d, " - Topic")), C9042F2.m15150l(str)) && m15651e(m15650d(optJSONObject2.optJSONObject("title")), str, str2) && Math.abs(i9 - i8) <= Math.max(4, i8 / 50)) {
                String optString = optJSONObject2.optString("videoId");
                String str3 = f39743d.m12325e(optString) ? optString : null;
                if (str3 != null) {
                    linkedHashSet.add(str3);
                    return;
                }
                return;
            }
            return;
        }
        z8 = true;
        it = AbstractC7049p.m12369r1(m15650d(optJSONObject2.optJSONObject("lengthText")), new char[]{':'}, 0, 6).iterator();
        while (it.hasNext()) {
        }
        if (z8) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x01be, code lost:
    
        if (((java.lang.Boolean) r2).booleanValue() != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x01b5, code lost:
    
        if (r2 == r6) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0120, code lost:
    
        if (0 != 0) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x01b5 -> B:12:0x01b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0182 -> B:14:0x018d). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15653c(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C9400r7 c9400r7;
        int i9;
        C0917p c0917p;
        List list;
        String str3;
        String str4;
        C9409s7 c9409s7;
        C9409s7 c9409s72;
        Iterator it;
        String str5;
        String str6;
        JSONObject m15649b;
        Iterator it2;
        Object obj;
        Object obj2;
        int i10 = i8;
        if (abstractC3097c instanceof C9400r7) {
            c9400r7 = (C9400r7) abstractC3097c;
            int i11 = c9400r7.f39677x;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9400r7.f39677x = i11 - Integer.MIN_VALUE;
                Object obj3 = c9400r7.f39675v;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9400r7.f39677x;
                C10835o c10835o = f39742c;
                C12505z c12505z = f39741b;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    if (i10 > 0) {
                        c0917p = new C0917p(str, str2, new Integer(i10));
                        list = (List) c10835o.m17402b(c0917p);
                        if (list == null) {
                            C12504y m19791f = c12505z.m19791f();
                            m19791f.m19774a("results");
                            m19791f.m19776c("search_query", str2 + " " + str);
                            C12505z m19777d = m19791f.m19777d();
                            C9466z1 c9466z1 = C9466z1.f39967a;
                            c9400r7.f39669p = str;
                            c9400r7.f39670q = str2;
                            c9400r7.f39671r = c0917p;
                            c9400r7.f39672s = this;
                            c9400r7.f39673t = this;
                            c9400r7.f39674u = i10;
                            c9400r7.f39677x = 1;
                            obj3 = c9466z1.m15719o(m19777d.f52740i, c9400r7);
                            if (obj3 != enumC2975a) {
                                str3 = str;
                                str4 = str2;
                                c9409s7 = this;
                                c9409s72 = c9409s7;
                            }
                            return enumC2975a;
                        }
                        str3 = str;
                        str4 = str2;
                        it = list.iterator();
                        str5 = str4;
                        str6 = str3;
                        if (it.hasNext()) {
                        }
                    }
                    return null;
                }
                if (i9 == 1) {
                    i10 = c9400r7.f39674u;
                    c9409s7 = (C9409s7) c9400r7.f39673t;
                    c9409s72 = (C9409s7) c9400r7.f39672s;
                    c0917p = (C0917p) c9400r7.f39671r;
                    str4 = c9400r7.f39670q;
                    str3 = c9400r7.f39669p;
                    AbstractC4759u.m7881Y(obj3);
                } else {
                    if (i9 == 2) {
                        i10 = c9400r7.f39674u;
                        C9409s7 c9409s73 = (C9409s7) c9400r7.f39673t;
                        String str7 = (String) c9400r7.f39672s;
                        it = (Iterator) c9400r7.f39671r;
                        str5 = c9400r7.f39670q;
                        str6 = c9400r7.f39669p;
                        try {
                            AbstractC4759u.m7881Y(obj3);
                        } catch (IOException | JSONException unused) {
                        }
                        c9409s73.getClass();
                        JSONObject m15649b2 = m15649b((String) obj3, "ytInitialPlayerResponse");
                        if (m15649b2 != null) {
                            JSONObject optJSONObject = m15649b2.optJSONObject("playabilityStatus");
                            if (!AbstractC5444k.m9023c(optJSONObject != null ? optJSONObject.optString("status") : null, "LOGIN_REQUIRED")) {
                                it2 = m15648a(m15649b2, str7, str6, str5, i10).iterator();
                                if (it2.hasNext()) {
                                    Object next = it2.next();
                                    C9466z1 c9466z12 = C9466z1.f39967a;
                                    c9400r7.f39669p = str6;
                                    c9400r7.f39670q = str5;
                                    c9400r7.f39671r = it;
                                    c9400r7.f39672s = it2;
                                    c9400r7.f39673t = next;
                                    c9400r7.f39674u = i10;
                                    c9400r7.f39677x = 3;
                                    obj3 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9339l1((String) next, null), c9400r7);
                                    obj2 = next;
                                } else {
                                    obj = null;
                                    String str8 = str5;
                                    String str9 = str6;
                                    String str10 = (String) obj;
                                    if (str10 != null) {
                                        return new C9321j3(str9, str8, str10, null, null, null, null, null, 184);
                                    }
                                    str6 = str9;
                                    str5 = str8;
                                }
                            }
                            return null;
                        }
                        if (it.hasNext()) {
                            str7 = (String) it.next();
                            C12504y m19791f2 = c12505z.m19791f();
                            m19791f2.m19774a("watch");
                            m19791f2.m19776c("v", str7);
                            C12505z m19777d2 = m19791f2.m19777d();
                            C9466z1 c9466z13 = C9466z1.f39967a;
                            String str11 = m19777d2.f52740i;
                            c9400r7.f39669p = str6;
                            c9400r7.f39670q = str5;
                            c9400r7.f39671r = it;
                            c9400r7.f39672s = str7;
                            c9400r7.f39673t = this;
                            c9400r7.f39674u = i10;
                            c9400r7.f39677x = 2;
                            obj3 = c9466z13.m15719o(str11, c9400r7);
                            if (obj3 == enumC2975a) {
                                return enumC2975a;
                            }
                            c9409s73 = this;
                            c9409s73.getClass();
                            JSONObject m15649b22 = m15649b((String) obj3, "ytInitialPlayerResponse");
                            if (m15649b22 != null) {
                            }
                            if (it.hasNext()) {
                            }
                        }
                        return null;
                    }
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c9400r7.f39674u;
                    Object obj4 = c9400r7.f39673t;
                    it2 = (Iterator) c9400r7.f39672s;
                    it = (Iterator) c9400r7.f39671r;
                    str5 = c9400r7.f39670q;
                    str6 = c9400r7.f39669p;
                    AbstractC4759u.m7881Y(obj3);
                    obj2 = obj4;
                    obj = obj2;
                }
                c9409s7.getClass();
                m15649b = m15649b((String) obj3, "ytInitialData");
                if (m15649b != null) {
                    c9409s72.getClass();
                    AbstractC5444k.m9028h(str3, "title");
                    AbstractC5444k.m9028h(str4, "artist");
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    m15652f(str4, str3, i10, linkedHashSet, m15649b);
                    list = AbstractC1147p.m2332r1(linkedHashSet);
                    if (!list.isEmpty()) {
                        c10835o.m17403c(c0917p, list);
                    }
                    it = list.iterator();
                    str5 = str4;
                    str6 = str3;
                    if (it.hasNext()) {
                    }
                }
                return null;
            }
        }
        c9400r7 = new C9400r7(this, abstractC3097c);
        Object obj32 = c9400r7.f39675v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9400r7.f39677x;
        C10835o c10835o2 = f39742c;
        C12505z c12505z2 = f39741b;
        if (i9 != 0) {
        }
        c9409s7.getClass();
        m15649b = m15649b((String) obj32, "ytInitialData");
        if (m15649b != null) {
        }
        return null;
    }
}

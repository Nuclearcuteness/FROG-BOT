package p320k5;

import com.anilili.data.model.StreamItem;
import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p091K4.C2620t4;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p125O4.AbstractC3268E1;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p384s.C10835o;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.w7 */
/* loaded from: classes3.dex */
public final class C9445w7 {

    /* renamed from: a */
    public static final C9445w7 f39885a = new C9445w7();

    /* renamed from: b */
    public static final C10835o f39886b = new C10835o(160);

    /* renamed from: a */
    public static String m15687a(String str) {
        String normalize = Normalizer.normalize(str, Normalizer.Form.NFKD);
        AbstractC5444k.m9027g(normalize, "normalize(...)");
        Locale locale = Locale.ROOT;
        String m516q = AbstractC0203L.m516q(locale, "ROOT", normalize, locale, "toLowerCase(...)");
        Pattern compile = Pattern.compile("\\p{M}+");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(m516q).replaceAll("");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        Pattern compile2 = Pattern.compile("[^\\p{L}\\p{N}]+");
        AbstractC5444k.m9027g(compile2, "compile(...)");
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
        return AbstractC7049p.m12333E1(replaceAll2).toString();
    }

    /* renamed from: b */
    public static Object m15688b(C12470D c12470d, String str, long j8, AbstractC3097c abstractC3097c) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "FrogMode/1.0 (Android)");
        return AbstractC9053G4.m15176g(c12470d, c12472f.m19712b(), new C2620t4(17, j8), abstractC3097c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b1, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b6, code lost:
    
        if (r8 == false) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15689d(C12470D c12470d, boolean z8, C9132P2 c9132p2, AbstractC3097c abstractC3097c) {
        C9436v7 c9436v7;
        int i8;
        C9132P2 c9132p22;
        boolean z9;
        String str;
        int i9;
        C12505z c12505z;
        String str2;
        C12505z c12505z2;
        if (abstractC3097c instanceof C9436v7) {
            c9436v7 = (C9436v7) abstractC3097c;
            int i10 = c9436v7.f39843s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9436v7.f39843s = i10 - Integer.MIN_VALUE;
                Object obj = c9436v7.f39842r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9436v7.f39843s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12504y c12504y = new C12504y();
                    c12504y.m19782i(null, "https://api.purstream.ad/api/v1/search-bar/search");
                    C12504y m19791f = c12504y.m19777d().m19791f();
                    m19791f.m19774a(c9132p2.f38352c);
                    C12505z m19777d = m19791f.m19777d();
                    c9436v7.f39841q = c9132p2;
                    c9436v7.f39840p = z8;
                    c9436v7.f39843s = 1;
                    obj = m15688b(c12470d, m19777d.f52740i, 1048576L, c9436v7);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    c9132p22 = c9132p2;
                    z9 = z8;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z9 = c9436v7.f39840p;
                    c9132p22 = c9436v7.f39841q;
                    AbstractC4759u.m7881Y(obj);
                }
                JSONArray jSONArray = new JSONObject((String) obj).getJSONObject("data").getJSONObject("items").getJSONObject("movies").getJSONArray("items");
                AbstractC5444k.m9025e(jSONArray);
                AbstractC5444k.m9028h(c9132p22, "item");
                str = c9132p22.f38352c;
                if (AbstractC7049p.m12354c1(str) && (i9 = c9132p22.f38355f) > 0) {
                    String m15687a = m15687a(str);
                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                    ArrayList arrayList = new ArrayList();
                    C6433e it = m6345m0.iterator();
                    while (it.f25940o) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
                        if (optJSONObject != null) {
                            arrayList.add(optJSONObject);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = arrayList.get(i11);
                        i11++;
                        JSONObject jSONObject = (JSONObject) obj2;
                        if (AbstractC5444k.m9023c(jSONObject.optString("type"), z9 ? "movie" : "tv")) {
                            String optString = jSONObject.optString("title");
                            AbstractC5444k.m9027g(optString, "optString(...)");
                            if (AbstractC5444k.m9023c(m15687a(optString), m15687a)) {
                                String optString2 = jSONObject.optString("release_date");
                                AbstractC5444k.m9027g(optString2, "optString(...)");
                                Integer m12394L0 = AbstractC7056w.m12394L0(AbstractC7049p.m12332D1(4, optString2));
                                if (m12394L0 != null && m12394L0.intValue() == i9 && jSONObject.optInt("id") > 0) {
                                    arrayList2.add(obj2);
                                }
                            }
                        }
                    }
                    if (arrayList2.size() == 1) {
                        return Integer.valueOf(((JSONObject) AbstractC1147p.m2321g1(arrayList2)).getInt("id"));
                    }
                    String str3 = c9132p22.f38361l;
                    AbstractC5444k.m9028h(str3, "<this>");
                    try {
                        C12504y c12504y2 = new C12504y();
                        c12504y2.m19782i(null, str3);
                        c12505z = c12504y2.m19777d();
                    } catch (IllegalArgumentException unused) {
                        c12505z = null;
                    }
                    if (c12505z == null || (str2 = (String) AbstractC1147p.m2308T0(c12505z.f52737f)) == null) {
                        return null;
                    }
                    if (AbstractC7049p.m12354c1(str2)) {
                        str2 = null;
                    }
                    if (str2 == null) {
                        return null;
                    }
                    int size2 = arrayList2.size();
                    Object obj3 = null;
                    int i12 = 0;
                    boolean z10 = false;
                    while (true) {
                        if (i12 < size2) {
                            Object obj4 = arrayList2.get(i12);
                            i12++;
                            String optString3 = ((JSONObject) obj4).optString("large_poster_path");
                            AbstractC5444k.m9027g(optString3, "optString(...)");
                            try {
                                C12504y c12504y3 = new C12504y();
                                c12504y3.m19782i(null, optString3);
                                c12505z2 = c12504y3.m19777d();
                            } catch (IllegalArgumentException unused2) {
                                c12505z2 = null;
                            }
                            if (AbstractC5444k.m9023c(c12505z2 != null ? (String) AbstractC1147p.m2308T0(c12505z2.f52737f) : null, str2)) {
                                if (z10) {
                                    break;
                                }
                                obj3 = obj4;
                                z10 = true;
                            }
                        }
                    }
                    JSONObject jSONObject2 = (JSONObject) obj3;
                    if (jSONObject2 != null) {
                        return Integer.valueOf(jSONObject2.getInt("id"));
                    }
                    return null;
                }
            }
        }
        c9436v7 = new C9436v7(abstractC3097c);
        Object obj5 = c9436v7.f39842r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9436v7.f39843s;
        if (i8 != 0) {
        }
        JSONArray jSONArray2 = new JSONObject((String) obj5).getJSONObject("data").getJSONObject("items").getJSONObject("movies").getJSONArray("items");
        AbstractC5444k.m9025e(jSONArray2);
        AbstractC5444k.m9028h(c9132p22, "item");
        str = c9132p22.f38352c;
        return AbstractC7049p.m12354c1(str) ? null : null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x013e, code lost:
    
        if (r4 == r6) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x028d, code lost:
    
        if (r4 == r6) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x028d -> B:17:0x0290). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15690c(C12470D c12470d, EnumC9062H4 enumC9062H4, C9132P2 c9132p2, int i8, C9263d5 c9263d5, Set set, AbstractC3097c abstractC3097c) {
        C9427u7 c9427u7;
        int i9;
        C9263d5 c9263d52;
        Set set2;
        C12470D c12470d2;
        int i10;
        EnumC9062H4 enumC9062H42;
        int i11;
        C9132P2 c9132p22;
        C9445w7 c9445w7;
        int i12;
        Integer num;
        Set set3;
        C9263d5 c9263d53;
        C9132P2 c9132p23;
        Object m15688b;
        int i13;
        int i14;
        int i15;
        C9263d5 c9263d54;
        C12470D c12470d3;
        JSONObject jSONObject;
        C12470D c12470d4;
        C9263d5 c9263d55;
        Set set4;
        JSONArray jSONArray;
        int length;
        int i16;
        String optString;
        if (abstractC3097c instanceof C9427u7) {
            c9427u7 = (C9427u7) abstractC3097c;
            int i17 = c9427u7.f39801A;
            if ((i17 & Integer.MIN_VALUE) != 0) {
                c9427u7.f39801A = i17 - Integer.MIN_VALUE;
                Object obj = c9427u7.f39811y;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9427u7.f39801A;
                C10835o c10835o = f39886b;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ?? r42 = enumC9062H4 == EnumC9062H4.f37939t ? 1 : 0;
                    Integer num2 = (Integer) c10835o.m17402b(new Integer(c9132p2.f38350a));
                    if (num2 == null) {
                        c9427u7.f39802p = c12470d;
                        c9427u7.f39803q = enumC9062H4;
                        c9427u7.f39804r = c9132p2;
                        c9427u7.f39805s = c9263d5;
                        c9427u7.f39806t = set;
                        c9427u7.f39807u = this;
                        c9427u7.f39808v = i8;
                        c9427u7.f39809w = r42;
                        c9427u7.f39801A = 1;
                        Object m15689d = m15689d(c12470d, r42, c9132p2, c9427u7);
                        if (m15689d != enumC2975a) {
                            c9263d52 = c9263d5;
                            set2 = set;
                            c12470d2 = c12470d;
                            i10 = r42;
                            obj = m15689d;
                            enumC9062H42 = enumC9062H4;
                            i11 = i8;
                            c9132p22 = c9132p2;
                            c9445w7 = this;
                        }
                        return enumC2975a;
                    }
                    int intValue = num2.intValue();
                    c9263d52 = c9263d5;
                    set2 = set;
                    c12470d2 = c12470d;
                    i12 = intValue;
                    i10 = r42;
                    i11 = i8;
                    C9443w5 c9443w5 = C9443w5.f39873a;
                    C0911j m15665g = C9443w5.m15665g(i11);
                    int intValue2 = ((Number) m15665g.f3268m).intValue();
                    int intValue3 = ((Number) m15665g.f3269n).intValue();
                    String m513n = AbstractC0203L.m513n("https://api.purstream.ad/api/v1/stream/", i12, i10 == 0 ? "" : AbstractC0203L.m509j(intValue2, intValue3, "/episode?season=", "&episode="));
                    c9427u7.f39802p = c12470d2;
                    c9427u7.f39803q = c9263d52;
                    c9427u7.f39804r = set2;
                    c9427u7.f39805s = null;
                    c9427u7.f39806t = null;
                    c9427u7.f39807u = null;
                    c9427u7.f39808v = i10;
                    c9427u7.f39809w = intValue2;
                    c9427u7.f39810x = intValue3;
                    c9427u7.f39801A = 4;
                    m15688b = m15688b(c12470d2, m513n, 262144L, c9427u7);
                    if (m15688b != enumC2975a) {
                    }
                    return enumC2975a;
                }
                if (i9 == 1) {
                    i10 = c9427u7.f39809w;
                    i11 = c9427u7.f39808v;
                    c9445w7 = c9427u7.f39807u;
                    set2 = (Set) c9427u7.f39806t;
                    c9263d52 = (C9263d5) c9427u7.f39805s;
                    c9132p22 = (C9132P2) c9427u7.f39804r;
                    enumC9062H42 = (EnumC9062H4) c9427u7.f39803q;
                    c12470d2 = c9427u7.f39802p;
                    AbstractC4759u.m7881Y(obj);
                } else if (i9 == 2) {
                    i10 = c9427u7.f39809w;
                    i11 = c9427u7.f39808v;
                    c9445w7 = (C9445w7) c9427u7.f39806t;
                    set2 = (Set) c9427u7.f39805s;
                    c9263d52 = (C9263d5) c9427u7.f39804r;
                    C9132P2 c9132p24 = (C9132P2) c9427u7.f39803q;
                    C12470D c12470d5 = c9427u7.f39802p;
                    AbstractC4759u.m7881Y(obj);
                    c12470d2 = c12470d5;
                    c9132p22 = c9132p24;
                    String str = ((C9132P2) obj).f38352c;
                    c9445w7.getClass();
                    if (AbstractC5444k.m9023c(m15687a(str), m15687a(c9132p22.f38352c))) {
                        obj = null;
                    }
                    C9132P2 c9132p25 = (C9132P2) obj;
                    if (c9132p25 != null) {
                        boolean z8 = i10 != 0;
                        c9427u7.f39802p = c12470d2;
                        c9427u7.f39803q = c9132p22;
                        c9427u7.f39804r = c9263d52;
                        c9427u7.f39805s = set2;
                        c9427u7.f39806t = null;
                        c9427u7.f39808v = i11;
                        c9427u7.f39809w = i10;
                        c9427u7.f39801A = 3;
                        obj = m15689d(c12470d2, z8, c9132p25, c9427u7);
                        if (obj != enumC2975a) {
                            set3 = set2;
                            c9263d53 = c9263d52;
                            c9132p23 = c9132p22;
                            num = (Integer) obj;
                            c9132p22 = c9132p23;
                            c9263d52 = c9263d53;
                            set2 = set3;
                            if (num == null) {
                            }
                        }
                        return enumC2975a;
                    }
                    num = null;
                    if (num == null) {
                    }
                } else {
                    if (i9 == 3) {
                        i10 = c9427u7.f39809w;
                        i11 = c9427u7.f39808v;
                        set3 = (Set) c9427u7.f39805s;
                        c9263d53 = (C9263d5) c9427u7.f39804r;
                        c9132p23 = (C9132P2) c9427u7.f39803q;
                        c12470d2 = c9427u7.f39802p;
                        AbstractC4759u.m7881Y(obj);
                        num = (Integer) obj;
                        c9132p22 = c9132p23;
                        c9263d52 = c9263d53;
                        set2 = set3;
                        if (num == null) {
                            throw new IOException("No matching release");
                        }
                        c10835o.m17403c(new Integer(c9132p22.f38350a), new Integer(num.intValue()));
                        i12 = num.intValue();
                        C9443w5 c9443w52 = C9443w5.f39873a;
                        C0911j m15665g2 = C9443w5.m15665g(i11);
                        int intValue22 = ((Number) m15665g2.f3268m).intValue();
                        int intValue32 = ((Number) m15665g2.f3269n).intValue();
                        String m513n2 = AbstractC0203L.m513n("https://api.purstream.ad/api/v1/stream/", i12, i10 == 0 ? "" : AbstractC0203L.m509j(intValue22, intValue32, "/episode?season=", "&episode="));
                        c9427u7.f39802p = c12470d2;
                        c9427u7.f39803q = c9263d52;
                        c9427u7.f39804r = set2;
                        c9427u7.f39805s = null;
                        c9427u7.f39806t = null;
                        c9427u7.f39807u = null;
                        c9427u7.f39808v = i10;
                        c9427u7.f39809w = intValue22;
                        c9427u7.f39810x = intValue32;
                        c9427u7.f39801A = 4;
                        m15688b = m15688b(c12470d2, m513n2, 262144L, c9427u7);
                        if (m15688b != enumC2975a) {
                            i13 = i10;
                            i14 = intValue32;
                            i15 = intValue22;
                            obj = m15688b;
                            c9263d54 = c9263d52;
                            c12470d3 = c12470d2;
                            jSONObject = new JSONObject((String) obj).getJSONObject("data").getJSONObject("items");
                            if (i13 != 0) {
                            }
                            JSONArray jSONArray2 = jSONObject.getJSONArray("sources");
                            c12470d4 = c12470d3;
                            c9263d55 = c9263d54;
                            set4 = set2;
                            jSONArray = jSONArray2;
                            length = jSONArray2.length();
                            i16 = 0;
                            if (i16 >= length) {
                            }
                        }
                        return enumC2975a;
                    }
                    if (i9 == 4) {
                        i14 = c9427u7.f39810x;
                        i15 = c9427u7.f39809w;
                        i13 = c9427u7.f39808v;
                        set2 = (Set) c9427u7.f39804r;
                        c9263d54 = (C9263d5) c9427u7.f39803q;
                        c12470d3 = c9427u7.f39802p;
                        AbstractC4759u.m7881Y(obj);
                        jSONObject = new JSONObject((String) obj).getJSONObject("data").getJSONObject("items");
                        if (i13 != 0 && (jSONObject.optInt("season", -1) != i15 || jSONObject.optInt("episode", -1) != i14)) {
                            throw new IllegalStateException("Episode does not match");
                        }
                        JSONArray jSONArray22 = jSONObject.getJSONArray("sources");
                        c12470d4 = c12470d3;
                        c9263d55 = c9263d54;
                        set4 = set2;
                        jSONArray = jSONArray22;
                        length = jSONArray22.length();
                        i16 = 0;
                        if (i16 >= length) {
                        }
                    } else {
                        if (i9 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        length = c9427u7.f39809w;
                        i16 = c9427u7.f39808v;
                        C12505z c12505z = (C12505z) c9427u7.f39806t;
                        jSONArray = (JSONArray) c9427u7.f39805s;
                        set4 = (Set) c9427u7.f39804r;
                        c9263d55 = (C9263d5) c9427u7.f39803q;
                        c12470d4 = c9427u7.f39802p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                        } catch (IOException unused) {
                        }
                        String str2 = (String) obj;
                        AbstractC5444k.m9028h(str2, "manifest");
                        if (AbstractC3268E1.m5839a(C9418t7.f39768u, str2)) {
                            return new C9144Q5(c9263d55, AbstractC4759u.m7871M(new StreamItem(c12505z.f52740i, "hls", "Auto", "en", null, true, null, null, null, null, true, 0L, null, null, 15104, null)), (ArrayList) null, 12);
                        }
                        i16++;
                        if (i16 >= length) {
                            throw new IOException("No direct playlist with an English audio track");
                        }
                        JSONObject optJSONObject = jSONArray.optJSONObject(i16);
                        if (optJSONObject != null && (optString = optJSONObject.optString("stream_url")) != null) {
                            try {
                            } catch (IllegalArgumentException unused2) {
                                c12505z = null;
                            }
                            C12504y c12504y = new C12504y();
                            c12504y.m19782i(null, optString);
                            c12505z = c12504y.m19777d();
                            if (c12505z != null && AbstractC9053G4.m15183n(c12505z) && c12505z.f52733b.length() <= 0 && c12505z.f52734c.length() <= 0) {
                                String str3 = c12505z.f52740i;
                                if (!set4.contains(str3)) {
                                    c9427u7.f39802p = c12470d4;
                                    c9427u7.f39803q = c9263d55;
                                    c9427u7.f39804r = set4;
                                    c9427u7.f39805s = jSONArray;
                                    c9427u7.f39806t = c12505z;
                                    c9427u7.f39808v = i16;
                                    c9427u7.f39809w = length;
                                    c9427u7.f39801A = 5;
                                    obj = m15688b(c12470d4, str3, 262144L, c9427u7);
                                }
                            }
                        }
                        i16++;
                        if (i16 >= length) {
                        }
                    }
                }
                num = (Integer) obj;
                if (num == null) {
                    C9443w5 c9443w53 = C9443w5.f39873a;
                    c9427u7.f39802p = c12470d2;
                    c9427u7.f39803q = c9132p22;
                    c9427u7.f39804r = c9263d52;
                    c9427u7.f39805s = set2;
                    c9427u7.f39806t = c9445w7;
                    c9427u7.f39807u = null;
                    c9427u7.f39808v = i11;
                    c9427u7.f39809w = i10;
                    c9427u7.f39801A = 2;
                    obj = c9443w53.m15681m(enumC9062H42, c9132p22, c9427u7);
                }
                if (num == null) {
                }
            }
        }
        c9427u7 = new C9427u7(this, abstractC3097c);
        Object obj2 = c9427u7.f39811y;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9427u7.f39801A;
        C10835o c10835o2 = f39886b;
        if (i9 != 0) {
        }
        num = (Integer) obj2;
        if (num == null) {
        }
        if (num == null) {
        }
    }
}

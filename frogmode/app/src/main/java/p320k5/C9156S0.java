package p320k5;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p041E6.C0911j;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p059G6.C1326d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p187V7.C5056h;
import p187V7.C5060l;
import p195W6.AbstractC5444k;
import p196W7.C5470F;
import p213Y6.AbstractC5779a;
import p222a.AbstractC5852a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p300i5.C7903K8;
import p300i5.C8077d6;
import p304j$.util.Map;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p384s.C10835o;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.S0 */
/* loaded from: classes3.dex */
public final class C9156S0 {

    /* renamed from: a */
    public static final C9156S0 f38488a = new C9156S0();

    /* renamed from: b */
    public static final C10835o f38489b = new C10835o(160);

    /* renamed from: c */
    public static final C10835o f38490c = new C10835o(48);

    /* renamed from: d */
    public static final C10835o f38491d = new C10835o(1200);

    /* renamed from: e */
    public static final C10835o f38492e = new C10835o(6);

    /* renamed from: f */
    public static final C10725c f38493f = new C10725c();

    /* renamed from: g */
    public static long f38494g;

    /* renamed from: h */
    public static final C12505z f38495h;

    /* renamed from: i */
    public static final C7047n f38496i;

    /* renamed from: j */
    public static final C7047n f38497j;

    static {
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, "https://musicbrainz.org/ws/2/artist");
        f38495h = c12504y.m19777d();
        f38496i = new C7047n("[a-fA-F0-9]{8}(?:-[a-fA-F0-9]{4}){3}-[a-fA-F0-9]{12}");
        f38497j = new C7047n("[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?");
    }

    /* renamed from: b */
    public static ArrayList m15289b(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (f38497j.m12325e((CharSequence) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            String str = "https://" + ((String) obj2) + ".bandcamp.com/";
            AbstractC5444k.m9028h(str, "<this>");
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, str);
            arrayList2.add(c12504y.m19777d());
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x028f, code lost:
    
        if (r1 == r4) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x015f, code lost:
    
        if (r0.equals("null") != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ee, code lost:
    
        if (r10.f52734c.length() == 0) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15290d(Set set, String str, String str2, int i8, C12505z c12505z, AbstractC3097c abstractC3097c) {
        C9112N0 c9112n0;
        int i9;
        C9156S0 c9156s0;
        String str3;
        String str4;
        C12505z c12505z2;
        int i10;
        String str5;
        C9321j3 c9321j3;
        Object obj;
        String mo8283h;
        JSONObject jSONObject;
        JSONObject optJSONObject;
        int i11;
        String str6;
        String str7;
        String str8;
        JSONArray jSONArray;
        int i12;
        JSONObject optJSONObject2;
        String optString;
        C12505z c12505z3;
        int i13;
        JSONObject jSONObject2;
        String str9;
        int i14;
        if (abstractC3097c instanceof C9112N0) {
            c9112n0 = (C9112N0) abstractC3097c;
            int i15 = c9112n0.f38257v;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c9112n0.f38257v = i15 - Integer.MIN_VALUE;
                Object obj2 = c9112n0.f38256u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9112n0.f38257v;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (!set.add(c12505z)) {
                        return null;
                    }
                    c9156s0 = f38488a;
                    c9112n0.f38251p = str;
                    c9112n0.f38252q = str2;
                    c9112n0.f38253r = c12505z;
                    c9112n0.f38254s = c9156s0;
                    c9112n0.f38255t = i8;
                    c9112n0.f38257v = 1;
                    Object m15296g = c9156s0.m15296g(c12505z, c9112n0);
                    if (m15296g != enumC2975a) {
                        str3 = str;
                        str4 = str2;
                        obj2 = m15296g;
                        c12505z2 = c12505z;
                        i10 = i8;
                    }
                    return enumC2975a;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9321j3 = (C9321j3) c9112n0.f38251p;
                    AbstractC4759u.m7881Y(obj2);
                    obj = null;
                    return ((Boolean) obj2).booleanValue() ? c9321j3 : obj;
                }
                i10 = c9112n0.f38255t;
                c9156s0 = c9112n0.f38254s;
                c12505z2 = c9112n0.f38253r;
                String str10 = c9112n0.f38252q;
                String str11 = (String) c9112n0.f38251p;
                AbstractC4759u.m7881Y(obj2);
                str4 = str10;
                str3 = str11;
                str5 = (String) obj2;
                if (str5 != null) {
                    return null;
                }
                c9156s0.getClass();
                AbstractC5444k.m9028h(c12505z2, "page");
                String str12 = "title";
                AbstractC5444k.m9028h(str3, "title");
                String str13 = "artist";
                AbstractC5444k.m9028h(str4, "artist");
                C5056h m9043a = C5470F.m9043a(str5, c12505z2.f52740i);
                AbstractC5444k.m9027g(m9043a, "parse(...)");
                C5060l m9658U = AbstractC5852a.m9658U("script[data-tralbum]", m9043a);
                if (m9658U != null && (mo8283h = m9658U.mo8283h("data-tralbum")) != null && (optJSONObject = (jSONObject = new JSONObject(mo8283h)).optJSONObject("current")) != null) {
                    String optString2 = optJSONObject.optString("type");
                    if (!optJSONObject.optBoolean("private") && !optJSONObject.optBoolean("killed") && optJSONObject.optInt("streaming", 1) != 0) {
                        String str14 = "track";
                        if (AbstractC1130L.m2244W("track", "album").contains(optString2)) {
                            long optLong = optJSONObject.optLong("id");
                            JSONArray optJSONArray = jSONObject.optJSONArray("trackinfo");
                            if (optJSONArray != null) {
                                int length = optJSONArray.length();
                                int i16 = 0;
                                C9321j3 c9321j32 = null;
                                while (i16 < length) {
                                    JSONObject optJSONObject3 = optJSONArray.optJSONObject(i16);
                                    if (optJSONObject3 != null && optLong > 0) {
                                        i11 = i10;
                                        if ((!AbstractC5444k.m9023c(optString2, str14) || optJSONObject3.optLong("track_id") == optLong) && !optJSONObject3.optBoolean("is_capped") && !optJSONObject3.optBoolean("is_preview")) {
                                            String optString3 = optJSONObject3.optString(str13);
                                            if (optString3 == null || AbstractC7049p.m12354c1(optString3)) {
                                                str6 = str14;
                                            } else {
                                                str6 = str14;
                                            }
                                            optString3 = null;
                                            if (optString3 == null) {
                                                optString3 = jSONObject.optString(str13);
                                            }
                                            String optString4 = optJSONObject3.optString(str12);
                                            str7 = str12;
                                            str8 = str13;
                                            jSONArray = optJSONArray;
                                            double optDouble = optJSONObject3.optDouble("duration", 0.0d);
                                            Double valueOf = Double.valueOf(optDouble);
                                            if (Math.abs(optDouble) > Double.MAX_VALUE) {
                                                valueOf = null;
                                            }
                                            if (valueOf != null) {
                                                int m9569L = AbstractC5779a.m9569L(valueOf.doubleValue());
                                                AbstractC5444k.m9025e(optString4);
                                                if (!AbstractC7049p.m12354c1(optString4)) {
                                                    AbstractC5444k.m9025e(optString3);
                                                    if (!AbstractC7049p.m12354c1(optString3) && m9569L > 0 && (optJSONObject2 = optJSONObject3.optJSONObject("file")) != null && (optString = optJSONObject2.optString("mp3-128")) != null) {
                                                        try {
                                                            C12504y c12504y = new C12504y();
                                                            c12504y.m19782i(null, optString);
                                                            c12505z3 = c12504y.m19777d();
                                                        } catch (IllegalArgumentException unused) {
                                                            c12505z3 = null;
                                                        }
                                                        if (c12505z3 != null) {
                                                            if (c12505z3.f52741j) {
                                                                i13 = m9569L;
                                                                if (AbstractC7056w.m12383A0(c12505z3.f52735d, ".bcbits.com", false)) {
                                                                    if (c12505z3.f52733b.length() == 0) {
                                                                    }
                                                                }
                                                            } else {
                                                                i13 = m9569L;
                                                            }
                                                            c12505z3 = null;
                                                            if (c12505z3 != null) {
                                                                C10835o c10835o = f38491d;
                                                                C9042F2 c9042f2 = C9042F2.f37831a;
                                                                i12 = i16;
                                                                c10835o.m17403c(new C0911j(C9042F2.m15150l(optString3), C9042F2.m15150l(optString4)), c12505z2);
                                                                if (c9321j32 == null && C9042F2.m15153p(optString4, optString3, str3, str4) && (i11 <= 0 || Math.abs(i13 - i11) <= Math.max(4, i11 / 50))) {
                                                                    jSONObject2 = jSONObject;
                                                                    C5060l m9658U2 = AbstractC5852a.m9658U("meta[property=og:image]", m9043a);
                                                                    String mo8283h2 = m9658U2 != null ? m9658U2.mo8283h("content") : null;
                                                                    if (mo8283h2 == null) {
                                                                        mo8283h2 = "";
                                                                    }
                                                                    int i17 = length;
                                                                    String str15 = mo8283h2;
                                                                    str9 = optString2;
                                                                    i14 = i17;
                                                                    c9321j32 = new C9321j3(str3, str4, c12505z3.f52740i, str15, null, null, null, null, 176);
                                                                    i16 = i12 + 1;
                                                                    str13 = str8;
                                                                    jSONObject = jSONObject2;
                                                                    optString2 = str9;
                                                                    length = i14;
                                                                    optJSONArray = jSONArray;
                                                                    i10 = i11;
                                                                    str14 = str6;
                                                                    str12 = str7;
                                                                }
                                                                jSONObject2 = jSONObject;
                                                                str9 = optString2;
                                                                i14 = length;
                                                                i16 = i12 + 1;
                                                                str13 = str8;
                                                                jSONObject = jSONObject2;
                                                                optString2 = str9;
                                                                length = i14;
                                                                optJSONArray = jSONArray;
                                                                i10 = i11;
                                                                str14 = str6;
                                                                str12 = str7;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i12 = i16;
                                            jSONObject2 = jSONObject;
                                            str9 = optString2;
                                            i14 = length;
                                            i16 = i12 + 1;
                                            str13 = str8;
                                            jSONObject = jSONObject2;
                                            optString2 = str9;
                                            length = i14;
                                            optJSONArray = jSONArray;
                                            i10 = i11;
                                            str14 = str6;
                                            str12 = str7;
                                        }
                                    } else {
                                        i11 = i10;
                                    }
                                    str6 = str14;
                                    str7 = str12;
                                    i12 = i16;
                                    str8 = str13;
                                    jSONArray = optJSONArray;
                                    jSONObject2 = jSONObject;
                                    str9 = optString2;
                                    i14 = length;
                                    i16 = i12 + 1;
                                    str13 = str8;
                                    jSONObject = jSONObject2;
                                    optString2 = str9;
                                    length = i14;
                                    optJSONArray = jSONArray;
                                    i10 = i11;
                                    str14 = str6;
                                    str12 = str7;
                                }
                                c9321j3 = c9321j32;
                                if (c9321j3 != null) {
                                    return null;
                                }
                                obj = null;
                                C9466z1 c9466z1 = C9466z1.f39967a;
                                c9112n0.f38251p = c9321j3;
                                c9112n0.f38252q = null;
                                c9112n0.f38253r = null;
                                c9112n0.f38254s = null;
                                c9112n0.f38257v = 2;
                                obj2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9339l1(c9321j3.f39272c, null), c9112n0);
                            }
                        }
                    }
                }
                c9321j3 = null;
                if (c9321j3 != null) {
                }
            }
        }
        c9112n0 = new C9112N0(abstractC3097c);
        Object obj22 = c9112n0.f38256u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9112n0.f38257v;
        if (i9 != 0) {
        }
        str5 = (String) obj22;
        if (str5 != null) {
        }
    }

    /* renamed from: e */
    public static final String m15291e(String str) {
        C9042F2 c9042f2 = C9042F2.f37831a;
        return AbstractC7056w.m12389G0(C9042F2.m15150l(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str, "'", "", false), "’", "", false)), ' ', '-');
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0386, code lost:
    
        r2.f38317p = r8;
        r2.f38318q = r7;
        r2.f38319r = r6;
        r2.f38320s = r15;
        r2.f38321t = r14;
        r2.f38322u = r10;
        r2.f38323v = null;
        r2.f38324w = null;
        r2.f38325x = null;
        r2.f38326y = r4;
        r2.f38316B = 3;
        r0 = m15290d(r6, r8, r15, r4, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x03ae, code lost:
    
        if (r0 != r3) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0196, code lost:
    
        if (r0 == null) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v26, types: [F6.z] */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x00f2 -> B:100:0x00fc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0149 -> B:96:0x014b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0345 -> B:14:0x0358). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x01cd -> B:16:0x015d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x03ae -> B:12:0x03b1). Please report as a decompilation issue!!! */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15292f(Set set, List list, String str, String str2, Set set2, String str3, int i8, List list2, AbstractC3097c abstractC3097c) {
        C9121O0 c9121o0;
        int i9;
        Set set3;
        String str4;
        int i10;
        Iterator it;
        C9121O0 c9121o02;
        ArrayList arrayList;
        List list3;
        String str5;
        String str6;
        Iterator it2;
        String str7;
        String str8;
        int i11;
        String str9;
        C12505z c12505z;
        C9156S0 c9156s0;
        long j8;
        String str10;
        C9121O0 c9121o03;
        int i12;
        Set set4;
        JSONArray jSONArray;
        int i13;
        Collection arrayList2;
        Set set5;
        List list4;
        long j9;
        if (abstractC3097c instanceof C9121O0) {
            c9121o0 = (C9121O0) abstractC3097c;
            int i14 = c9121o0.f38316B;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c9121o0.f38316B = i14 - Integer.MIN_VALUE;
                Object obj = c9121o0.f38315A;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9121o0.f38316B;
                C10835o c10835o = f38490c;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : list2) {
                        if (set.add((C12505z) obj2)) {
                            arrayList3.add(obj2);
                        }
                    }
                    set3 = set2;
                    str4 = str3;
                    i10 = i8;
                    it = arrayList3.iterator();
                    c9121o02 = c9121o0;
                    arrayList = arrayList3;
                    list3 = list;
                    str5 = str;
                    str6 = str2;
                    if (it.hasNext()) {
                    }
                } else if (i9 == 1) {
                    int i15 = c9121o0.f38326y;
                    Iterator it3 = c9121o0.f38325x;
                    C12505z c12505z2 = c9121o0.f38324w;
                    Iterator it4 = (Iterator) c9121o0.f38323v;
                    ?? r10 = (List) c9121o0.f38322u;
                    String str11 = (String) c9121o0.f38321t;
                    Set set6 = (Set) c9121o0.f38320s;
                    String str12 = (String) c9121o0.f38319r;
                    String str13 = c9121o0.f38318q;
                    List list5 = (List) c9121o0.f38317p;
                    AbstractC4759u.m7881Y(obj);
                    c9121o02 = c9121o0;
                    str5 = str13;
                    Iterator it5 = it3;
                    set3 = set6;
                    arrayList = r10;
                    it = it4;
                    i10 = i15;
                    str6 = str12;
                    C12505z c12505z3 = c12505z2;
                    str4 = str11;
                    C9321j3 c9321j3 = (C9321j3) obj;
                    if (c9321j3 == null) {
                        return c9321j3;
                    }
                    list3 = list5;
                    if (it5.hasNext()) {
                        C0911j c0911j = (C0911j) it5.next();
                        String str14 = (String) c0911j.f3268m;
                        String str15 = (String) c0911j.f3269n;
                        C12504y m19791f = c12505z3.m19791f();
                        m19791f.m19774a(str14);
                        m19791f.m19774a(str15);
                        C12505z m19777d = m19791f.m19777d();
                        c9121o02.f38317p = list3;
                        c9121o02.f38318q = str5;
                        c9121o02.f38319r = str6;
                        c9121o02.f38320s = set3;
                        c9121o02.f38321t = str4;
                        c9121o02.f38322u = arrayList;
                        c9121o02.f38323v = it;
                        c9121o02.f38324w = c12505z3;
                        c9121o02.f38325x = it5;
                        c9121o02.f38326y = i10;
                        c9121o02.f38316B = 1;
                        Object m15290d = m15290d(set3, str5, str4, i10, m19777d, c9121o02);
                        if (m15290d != enumC2975a) {
                            list5 = list3;
                            obj = m15290d;
                            C9321j3 c9321j32 = (C9321j3) obj;
                            if (c9321j32 == null) {
                            }
                        }
                        return enumC2975a;
                    }
                    if (it.hasNext()) {
                        c12505z3 = (C12505z) it.next();
                        it5 = list3.iterator();
                        if (it5.hasNext()) {
                        }
                        if (it.hasNext()) {
                            it2 = arrayList.iterator();
                            str7 = str4;
                            str8 = str6;
                            i11 = i10;
                            str9 = str5;
                            c9121o0 = c9121o02;
                            if (!it2.hasNext()) {
                            }
                        }
                    }
                } else if (i9 == 2) {
                    j8 = c9121o0.f38327z;
                    i11 = c9121o0.f38326y;
                    c9156s0 = (C9156S0) c9121o0.f38323v;
                    c12505z = (C12505z) c9121o0.f38322u;
                    it2 = (Iterator) c9121o0.f38321t;
                    str7 = (String) c9121o0.f38320s;
                    set3 = (Set) c9121o0.f38319r;
                    str8 = c9121o0.f38318q;
                    str9 = (String) c9121o0.f38317p;
                    AbstractC4759u.m7881Y(obj);
                    str10 = (String) obj;
                    if (str10 != null) {
                    }
                    if (!it2.hasNext()) {
                    }
                } else {
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = c9121o0.f38326y;
                    Iterator it6 = (Iterator) c9121o0.f38322u;
                    Iterator it7 = (Iterator) c9121o0.f38321t;
                    String str16 = (String) c9121o0.f38320s;
                    Set set7 = (Set) c9121o0.f38319r;
                    String str17 = c9121o0.f38318q;
                    String str18 = (String) c9121o0.f38317p;
                    AbstractC4759u.m7881Y(obj);
                    set3 = set7;
                    str8 = str17;
                    str9 = str18;
                    it2 = it7;
                    str7 = str16;
                    C9321j3 c9321j33 = (C9321j3) obj;
                    if (c9321j33 != null) {
                        return c9321j33;
                    }
                    while (it6.hasNext()) {
                        C0911j c0911j2 = (C0911j) it6.next();
                        String str19 = (String) c0911j2.f3268m;
                        C12505z c12505z4 = (C12505z) c0911j2.f3269n;
                        if (!AbstractC5444k.m9023c(AbstractC1147p.m2299K0(c12505z4.f52737f), "track")) {
                            break;
                        }
                        C9042F2 c9042f2 = C9042F2.f37831a;
                        if (AbstractC5444k.m9023c(str19, C9042F2.m15150l(str9))) {
                            break;
                        }
                    }
                    if (!it2.hasNext()) {
                        c12505z = (C12505z) it2.next();
                        long nanoTime = System.nanoTime();
                        C0911j c0911j3 = (C0911j) c10835o.m17402b(c12505z);
                        if (c0911j3 != null) {
                            j9 = nanoTime;
                            if (nanoTime - ((Number) c0911j3.f3268m).longValue() >= TimeUnit.HOURS.toNanos(6L)) {
                                c0911j3 = null;
                            }
                            if (c0911j3 != null) {
                                List list6 = (List) c0911j3.f3269n;
                                list4 = list6;
                            }
                        } else {
                            j9 = nanoTime;
                        }
                        c9156s0 = f38488a;
                        C12505z m19796k = c12505z.m19796k("/music");
                        AbstractC5444k.m9025e(m19796k);
                        c9121o0.f38317p = str9;
                        c9121o0.f38318q = str8;
                        c9121o0.f38319r = set3;
                        c9121o0.f38320s = str7;
                        c9121o0.f38321t = it2;
                        c9121o0.f38322u = c12505z;
                        c9121o0.f38323v = c9156s0;
                        c9121o0.f38324w = null;
                        c9121o0.f38325x = null;
                        c9121o0.f38326y = i11;
                        long j10 = j9;
                        c9121o0.f38327z = j10;
                        c9121o0.f38316B = 2;
                        obj = c9156s0.m15296g(m19796k, c9121o0);
                        if (obj != enumC2975a) {
                            j8 = j10;
                            str10 = (String) obj;
                            if (str10 != null) {
                                c9156s0.getClass();
                                AbstractC5444k.m9028h(c12505z, "account");
                                C5056h m9043a = C5470F.m9043a(str10, "");
                                m9043a.getClass();
                                C5060l m9658U = AbstractC5852a.m9658U("#music-grid", m9043a);
                                if (m9658U == null) {
                                    arrayList2 = C1157z.f3959m;
                                    c9121o03 = c9121o0;
                                    i12 = i11;
                                    set4 = set3;
                                } else {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    Iterator it8 = AbstractC5852a.m9657T("a[href]", m9658U).iterator();
                                    c9121o03 = c9121o0;
                                    AbstractC5444k.m9027g(it8, "iterator(...)");
                                    while (true) {
                                        Iterator it9 = it8;
                                        if (!it8.hasNext()) {
                                            break;
                                        }
                                        Object next = it9.next();
                                        int i16 = i11;
                                        AbstractC5444k.m9027g(next, "next(...)");
                                        C5060l c5060l = (C5060l) next;
                                        C5060l m9658U2 = AbstractC5852a.m9658U(".title", c5060l);
                                        String m8266b0 = m9658U2 != null ? m9658U2.m8266b0() : null;
                                        if (m8266b0 == null) {
                                            m8266b0 = "";
                                        }
                                        if (AbstractC7049p.m12354c1(m8266b0)) {
                                            m8266b0 = c5060l.m8266b0();
                                            set5 = set3;
                                            AbstractC5444k.m9027g(m8266b0, "ownText(...)");
                                        } else {
                                            set5 = set3;
                                        }
                                        String mo8283h = c5060l.mo8283h("href");
                                        AbstractC5444k.m9027g(mo8283h, "attr(...)");
                                        m15293i(c12505z, linkedHashMap, m8266b0, mo8283h);
                                        it8 = it9;
                                        i11 = i16;
                                        set3 = set5;
                                    }
                                    i12 = i11;
                                    set4 = set3;
                                    String mo8283h2 = m9658U.mo8283h("data-client-items");
                                    AbstractC5444k.m9027g(mo8283h2, "attr(...)");
                                    if (!AbstractC7049p.m12354c1(mo8283h2)) {
                                        try {
                                        } catch (JSONException unused) {
                                            jSONArray = new JSONArray();
                                        }
                                        jSONArray = new JSONArray(mo8283h2);
                                        int i17 = 0;
                                        for (int length = jSONArray.length(); i17 < length; length = i13) {
                                            JSONObject optJSONObject = jSONArray.optJSONObject(i17);
                                            if (optJSONObject != null) {
                                                String optString = optJSONObject.optString("title");
                                                AbstractC5444k.m9027g(optString, "optString(...)");
                                                i13 = length;
                                                String optString2 = optJSONObject.optString("page_url");
                                                AbstractC5444k.m9027g(optString2, "optString(...)");
                                                m15293i(c12505z, linkedHashMap, optString, optString2);
                                            } else {
                                                i13 = length;
                                            }
                                            i17++;
                                        }
                                    }
                                    arrayList2 = new ArrayList(linkedHashMap.size());
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        arrayList2.add(new C0911j((String) entry.getValue(), (C12505z) entry.getKey()));
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    c10835o.m17403c(c12505z, new C0911j(new Long(j8), arrayList2));
                                }
                                c9121o0 = c9121o03;
                                i11 = i12;
                                set3 = set4;
                                list4 = arrayList2;
                                Set m2244W = AbstractC1130L.m2244W(str9, str8);
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj3 : m2244W) {
                                    if (!AbstractC7049p.m12354c1((String) obj3)) {
                                        arrayList4.add(obj3);
                                    }
                                }
                                C9042F2 c9042f22 = C9042F2.f37831a;
                                ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList4, 10));
                                int size = arrayList4.size();
                                int i18 = 0;
                                while (i18 < size) {
                                    Object obj4 = arrayList4.get(i18);
                                    i18++;
                                    arrayList5.add(C9042F2.m15150l((String) obj4));
                                }
                                it6 = AbstractC1147p.m2324j1(list4, new C7903K8(4, arrayList5)).iterator();
                                while (it6.hasNext()) {
                                }
                            }
                            if (!it2.hasNext()) {
                                return null;
                            }
                        }
                        return enumC2975a;
                    }
                }
            }
        }
        c9121o0 = new C9121O0(abstractC3097c);
        Object obj5 = c9121o0.f38315A;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9121o0.f38316B;
        C10835o c10835o2 = f38490c;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1((java.lang.CharSequence) r3.get(1)) == false) goto L20;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m15293i(C12505z c12505z, LinkedHashMap linkedHashMap, String str, String str2) {
        C12505z m19796k = c12505z.m19796k(str2);
        if (m19796k != null) {
            if (m19796k.f52741j && AbstractC5444k.m9023c(m19796k.f52735d, c12505z.f52735d) && m19796k.f52733b.length() == 0 && m19796k.f52734c.length() == 0) {
                ArrayList arrayList = m19796k.f52737f;
                if (arrayList.size() == 2) {
                    if (AbstractC1130L.m2244W("album", "track").contains(arrayList.get(0))) {
                    }
                }
            }
            m19796k = null;
            if (m19796k == null) {
                return;
            }
            C12504y m19791f = m19796k.m19791f();
            m19791f.f52729g = null;
            m19791f.f52730h = null;
            C12505z m19777d = m19791f.m19777d();
            C9042F2 c9042f2 = C9042F2.f37831a;
            Map.EL.putIfAbsent(linkedHashMap, m19777d, C9042F2.m15150l(str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x013d A[Catch: all -> 0x0126, TryCatch #2 {all -> 0x0126, blocks: (B:92:0x00e6, B:94:0x00fe, B:98:0x0120, B:99:0x012f, B:101:0x013d, B:103:0x0156, B:104:0x0158, B:106:0x015f, B:108:0x017a, B:109:0x0181, B:113:0x018b, B:116:0x01ac), top: B:91:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0156 A[Catch: all -> 0x0126, TryCatch #2 {all -> 0x0126, blocks: (B:92:0x00e6, B:94:0x00fe, B:98:0x0120, B:99:0x012f, B:101:0x013d, B:103:0x0156, B:104:0x0158, B:106:0x015f, B:108:0x017a, B:109:0x0181, B:113:0x018b, B:116:0x01ac), top: B:91:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015f A[Catch: all -> 0x0126, TryCatch #2 {all -> 0x0126, blocks: (B:92:0x00e6, B:94:0x00fe, B:98:0x0120, B:99:0x012f, B:101:0x013d, B:103:0x0156, B:104:0x0158, B:106:0x015f, B:108:0x017a, B:109:0x0181, B:113:0x018b, B:116:0x01ac), top: B:91:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0214 A[Catch: all -> 0x0344, TRY_ENTER, TryCatch #1 {all -> 0x0344, blocks: (B:19:0x02a1, B:25:0x0368, B:27:0x0214, B:29:0x0233, B:34:0x0251, B:40:0x0373, B:42:0x0395, B:47:0x02b6, B:49:0x02bf, B:51:0x02d7, B:53:0x02e5, B:55:0x02ed, B:58:0x02f5, B:60:0x030c, B:63:0x0346, B:64:0x0319, B:66:0x0321, B:68:0x0329), top: B:18:0x02a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0373 A[Catch: all -> 0x0344, TryCatch #1 {all -> 0x0344, blocks: (B:19:0x02a1, B:25:0x0368, B:27:0x0214, B:29:0x0233, B:34:0x0251, B:40:0x0373, B:42:0x0395, B:47:0x02b6, B:49:0x02bf, B:51:0x02d7, B:53:0x02e5, B:55:0x02ed, B:58:0x02f5, B:60:0x030c, B:63:0x0346, B:64:0x0319, B:66:0x0321, B:68:0x0329), top: B:18:0x02a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02b6 A[Catch: all -> 0x0344, TryCatch #1 {all -> 0x0344, blocks: (B:19:0x02a1, B:25:0x0368, B:27:0x0214, B:29:0x0233, B:34:0x0251, B:40:0x0373, B:42:0x0395, B:47:0x02b6, B:49:0x02bf, B:51:0x02d7, B:53:0x02e5, B:55:0x02ed, B:58:0x02f5, B:60:0x030c, B:63:0x0346, B:64:0x0319, B:66:0x0321, B:68:0x0329), top: B:18:0x02a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fe A[Catch: all -> 0x0126, TryCatch #2 {all -> 0x0126, blocks: (B:92:0x00e6, B:94:0x00fe, B:98:0x0120, B:99:0x012f, B:101:0x013d, B:103:0x0156, B:104:0x0158, B:106:0x015f, B:108:0x017a, B:109:0x0181, B:113:0x018b, B:116:0x01ac), top: B:91:0x00e6 }] */
    /* JADX WARN: Type inference failed for: r0v42, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v14, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r21v17, types: [q7.a] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0363 -> B:24:0x035b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0297 -> B:17:0x007d). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15294a(Context context, String str, AbstractC3097c abstractC3097c) {
        C9094L0 c9094l0;
        int i8;
        Context context2;
        String str2;
        C10725c c10725c;
        C10725c c10725c2;
        String str3;
        String str4;
        long nanoTime;
        C0911j c0911j;
        EnumC2975a enumC2975a;
        C12505z c12505z;
        String string;
        String str5;
        C10835o c10835o;
        List list;
        C9156S0 c9156s0;
        Object m15297h;
        EnumC2975a enumC2975a2;
        SharedPreferences sharedPreferences;
        Object obj;
        C10725c c10725c3;
        List list2;
        JSONArray jSONArray;
        C1326d m7859A;
        C10725c c10725c4;
        C1326d c1326d;
        int length;
        C9094L0 c9094l02;
        int i9;
        long j8;
        JSONObject optJSONObject;
        String optString;
        C12505z c12505z2;
        try {
            if (abstractC3097c instanceof C9094L0) {
                c9094l0 = (C9094L0) abstractC3097c;
                int i10 = c9094l0.f38153A;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c9094l0.f38153A = i10 - Integer.MIN_VALUE;
                    Object obj2 = c9094l0.f38163y;
                    EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                    i8 = c9094l0.f38153A;
                    C10835o c10835o2 = f38489b;
                    C9156S0 c9156s02 = f38488a;
                    C12505z c12505z3 = f38495h;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj2);
                        context2 = context;
                        c9094l0.f38154p = context2;
                        str2 = str;
                        c9094l0.f38155q = str2;
                        c10725c = f38493f;
                        c9094l0.f38156r = c10725c;
                        c9094l0.f38153A = 1;
                        if (c10725c.m17199d(c9094l0) == enumC2975a3) {
                            return enumC2975a3;
                        }
                    } else if (i8 != 1) {
                        try {
                            if (i8 == 2) {
                                long j9 = c9094l0.f38160v;
                                sharedPreferences = (SharedPreferences) c9094l0.f38156r;
                                String str6 = c9094l0.f38155q;
                                ?? r21 = (InterfaceC10723a) c9094l0.f38154p;
                                AbstractC4759u.m7881Y(obj2);
                                str5 = str6;
                                str4 = "optString(...)";
                                enumC2975a2 = enumC2975a3;
                                c10835o = c10835o2;
                                str3 = "id";
                                nanoTime = j9;
                                obj = obj2;
                                c10725c3 = r21;
                                c12505z = c12505z3;
                                c9156s0 = c9156s02;
                                try {
                                    jSONArray = ((JSONObject) obj).getJSONArray("artists");
                                    m7859A = AbstractC4759u.m7859A();
                                    c10725c4 = c10725c3;
                                    c1326d = m7859A;
                                    length = jSONArray.length();
                                    c9094l02 = c9094l0;
                                    i9 = 0;
                                    if (i9 < length) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    c10725c2 = c10725c3;
                                    c10725c2.m17201f(null);
                                    throw th;
                                }
                            } else {
                                if (i8 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                length = c9094l0.f38162x;
                                int i11 = c9094l0.f38161w;
                                long j10 = c9094l0.f38160v;
                                List list3 = c9094l0.f38159u;
                                C1326d c1326d2 = c9094l0.f38158t;
                                JSONArray jSONArray2 = c9094l0.f38157s;
                                SharedPreferences sharedPreferences2 = (SharedPreferences) c9094l0.f38156r;
                                String str7 = c9094l0.f38155q;
                                ?? r212 = (InterfaceC10723a) c9094l0.f38154p;
                                AbstractC4759u.m7881Y(obj2);
                                C1326d c1326d3 = list3;
                                c10835o = c10835o2;
                                C9156S0 c9156s03 = c9156s02;
                                Object obj3 = obj2;
                                c10725c4 = r212;
                                String str8 = "optString(...)";
                                c12505z = c12505z3;
                                EnumC2975a enumC2975a4 = enumC2975a3;
                                c9094l02 = c9094l0;
                                i9 = i11;
                                long j11 = j10;
                                String str9 = "id";
                                sharedPreferences = sharedPreferences2;
                                int i12 = length;
                                C1326d c1326d4 = c1326d2;
                                try {
                                    SharedPreferences sharedPreferences3 = sharedPreferences;
                                    JSONArray optJSONArray = ((JSONObject) obj3).optJSONArray("relations");
                                    if (optJSONArray != null) {
                                        str3 = str9;
                                    } else {
                                        int length2 = optJSONArray.length();
                                        str3 = str9;
                                        int i13 = 0;
                                        while (i13 < length2) {
                                            int i14 = length2;
                                            JSONObject jSONObject = optJSONArray.getJSONObject(i13);
                                            JSONArray jSONArray3 = optJSONArray;
                                            int i15 = i13;
                                            if (AbstractC5444k.m9023c(jSONObject.optString("type"), "bandcamp") && !jSONObject.optBoolean("ended") && (optJSONObject = jSONObject.optJSONObject("url")) != null && (optString = optJSONObject.optString("resource")) != null) {
                                                try {
                                                    C12504y c12504y = new C12504y();
                                                    c12504y.m19782i(null, optString);
                                                    c12505z2 = c12504y.m19777d();
                                                } catch (IllegalArgumentException unused) {
                                                    c12505z2 = null;
                                                }
                                                if (c12505z2 != null) {
                                                    j8 = j11;
                                                    if (AbstractC7056w.m12383A0(c12505z2.f52735d, ".bandcamp.com", false) && c12505z2.f52733b.length() == 0 && c12505z2.f52734c.length() == 0) {
                                                        C12504y m19791f = c12505z2.m19791f();
                                                        m19791f.m19785l("https");
                                                        m19791f.m19779f("/");
                                                        m19791f.f52729g = null;
                                                        m19791f.f52730h = null;
                                                        c1326d4.add(m19791f.m19777d());
                                                    }
                                                    i13 = i15 + 1;
                                                    length2 = i14;
                                                    optJSONArray = jSONArray3;
                                                    j11 = j8;
                                                }
                                            }
                                            j8 = j11;
                                            i13 = i15 + 1;
                                            length2 = i14;
                                            optJSONArray = jSONArray3;
                                            j11 = j8;
                                        }
                                    }
                                    C9156S0 c9156s04 = c9156s03;
                                    sharedPreferences = sharedPreferences3;
                                    C1326d c1326d5 = c1326d4;
                                    length = i12;
                                    C1326d c1326d6 = c1326d3;
                                    jSONArray = jSONArray2;
                                    str5 = str7;
                                    nanoTime = j11;
                                    i9++;
                                    m7859A = c1326d5;
                                    str4 = str8;
                                    enumC2975a2 = enumC2975a4;
                                    c9156s0 = c9156s04;
                                    c1326d = c1326d6;
                                    if (i9 < length) {
                                        JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
                                        C9042F2 c9042f2 = C9042F2.f37831a;
                                        c1326d2 = m7859A;
                                        String optString2 = jSONObject2.optString("name");
                                        C1326d c1326d7 = c1326d;
                                        str8 = str4;
                                        AbstractC5444k.m9027g(optString2, str8);
                                        if (AbstractC5444k.m9023c(C9042F2.m15150l(optString2), str5)) {
                                            C7047n c7047n = f38496i;
                                            EnumC2975a enumC2975a5 = enumC2975a2;
                                            C9156S0 c9156s05 = c9156s0;
                                            str9 = str3;
                                            String optString3 = jSONObject2.optString(str9);
                                            AbstractC5444k.m9027g(optString3, str8);
                                            if (c7047n.m12325e(optString3)) {
                                                C12504y m19791f2 = c12505z.m19791f();
                                                String string2 = jSONObject2.getString(str9);
                                                AbstractC5444k.m9027g(string2, "getString(...)");
                                                m19791f2.m19774a(string2);
                                                m19791f2.m19776c("inc", "url-rels");
                                                m19791f2.m19776c("fmt", "json");
                                                C12505z m19777d = m19791f2.m19777d();
                                                c9094l02.f38154p = c10725c4;
                                                c9094l02.f38155q = str5;
                                                c9094l02.f38156r = sharedPreferences;
                                                c9094l02.f38157s = jSONArray;
                                                c9094l02.f38158t = c1326d2;
                                                c9094l02.f38159u = c1326d7;
                                                c9094l02.f38160v = nanoTime;
                                                c9094l02.f38161w = i9;
                                                c9094l02.f38162x = length;
                                                c9094l02.f38153A = 3;
                                                c9156s03 = c9156s05;
                                                Object m15297h2 = c9156s03.m15297h(m19777d, c9094l02);
                                                enumC2975a4 = enumC2975a5;
                                                if (m15297h2 == enumC2975a4) {
                                                    return enumC2975a4;
                                                }
                                                jSONArray2 = jSONArray;
                                                obj3 = m15297h2;
                                                str7 = str5;
                                                c1326d3 = c1326d7;
                                                j11 = nanoTime;
                                                int i122 = length;
                                                C1326d c1326d42 = c1326d2;
                                                SharedPreferences sharedPreferences32 = sharedPreferences;
                                                JSONArray optJSONArray2 = ((JSONObject) obj3).optJSONArray("relations");
                                                if (optJSONArray2 != null) {
                                                }
                                                C9156S0 c9156s042 = c9156s03;
                                                sharedPreferences = sharedPreferences32;
                                                C1326d c1326d52 = c1326d42;
                                                length = i122;
                                                C1326d c1326d62 = c1326d3;
                                                jSONArray = jSONArray2;
                                                str5 = str7;
                                                nanoTime = j11;
                                                i9++;
                                                m7859A = c1326d52;
                                                str4 = str8;
                                                enumC2975a2 = enumC2975a4;
                                                c9156s0 = c9156s042;
                                                c1326d = c1326d62;
                                                if (i9 < length) {
                                                    list2 = AbstractC1147p.m2295G0(AbstractC4759u.m7898t(c1326d));
                                                    c10835o.m17403c(str5, new C0911j(new Long(nanoTime), list2));
                                                    if (!list2.isEmpty()) {
                                                        sharedPreferences.edit().putString(str5, System.currentTimeMillis() + "|" + AbstractC1147p.m2306R0(list2, ",", null, null, 0, null, new C8077d6(25), 30)).apply();
                                                    }
                                                    c10725c = c10725c4;
                                                    c10725c.m17201f(null);
                                                    return list2;
                                                }
                                            } else {
                                                str3 = str9;
                                                c9156s042 = c9156s05;
                                                enumC2975a4 = enumC2975a5;
                                            }
                                        } else {
                                            c9156s042 = c9156s0;
                                            enumC2975a4 = enumC2975a2;
                                        }
                                        c1326d52 = c1326d2;
                                        c1326d62 = c1326d7;
                                        i9++;
                                        m7859A = c1326d52;
                                        str4 = str8;
                                        enumC2975a2 = enumC2975a4;
                                        c9156s0 = c9156s042;
                                        c1326d = c1326d62;
                                        if (i9 < length) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    c10725c2 = c10725c4;
                                    c10725c2.m17201f(null);
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c10725c2.m17201f(null);
                            throw th;
                        }
                    } else {
                        ?? r02 = (InterfaceC10723a) c9094l0.f38156r;
                        str2 = c9094l0.f38155q;
                        Context context3 = (Context) c9094l0.f38154p;
                        AbstractC4759u.m7881Y(obj2);
                        c10725c = r02;
                        context2 = context3;
                    }
                    C9042F2 c9042f22 = C9042F2.f37831a;
                    String m15150l = C9042F2.m15150l(str2);
                    str3 = "id";
                    str4 = "optString(...)";
                    nanoTime = System.nanoTime();
                    c0911j = (C0911j) c10835o2.m17402b(m15150l);
                    if (c0911j == null) {
                        c12505z = c12505z3;
                        enumC2975a = enumC2975a3;
                        C0911j c0911j2 = nanoTime - ((Number) c0911j.f3268m).longValue() < TimeUnit.HOURS.toNanos(6L) ? c0911j : null;
                        if (c0911j2 != null) {
                            list2 = (List) c0911j2.f3269n;
                            c10725c.m17201f(null);
                            return list2;
                        }
                    } else {
                        enumC2975a = enumC2975a3;
                        c12505z = c12505z3;
                    }
                    SharedPreferences sharedPreferences4 = context2.getSharedPreferences("music_artist_accounts", 0);
                    string = sharedPreferences4.getString(m15150l, null);
                    if (string == null) {
                        str5 = m15150l;
                        c10835o = c10835o2;
                        list = AbstractC7049p.m12369r1(string, new char[]{'|'}, 0, 6);
                    } else {
                        str5 = m15150l;
                        c10835o = c10835o2;
                        list = null;
                    }
                    if (list == null) {
                        list = C1157z.f3959m;
                    }
                    if (list.size() != 2) {
                        c9156s0 = c9156s02;
                        long millis = TimeUnit.DAYS.toMillis(14L);
                        long currentTimeMillis = System.currentTimeMillis();
                        Long m12395M0 = AbstractC7056w.m12395M0((String) AbstractC1147p.m2299K0(list));
                        long longValue = currentTimeMillis - (m12395M0 != null ? m12395M0.longValue() : 0L);
                        if (0 <= longValue && longValue <= millis) {
                            ArrayList m15289b = m15289b(AbstractC7049p.m12369r1((CharSequence) AbstractC1147p.m2307S0(list), new char[]{','}, 0, 6));
                            if (!m15289b.isEmpty()) {
                                list2 = m15289b;
                                c10725c.m17201f(null);
                                return list2;
                            }
                        }
                    } else {
                        c9156s0 = c9156s02;
                    }
                    String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str2, "\\", "\\\\", false), "\"", "\\\"", false);
                    C12504y m19791f3 = c12505z.m19791f();
                    m19791f3.m19776c("query", "artist:\"" + m12388F0 + "\"");
                    m19791f3.m19776c("fmt", "json");
                    m19791f3.m19776c("limit", "5");
                    C12505z m19777d2 = m19791f3.m19777d();
                    c9094l0.f38154p = c10725c;
                    c9094l0.f38155q = str5;
                    c9094l0.f38156r = sharedPreferences4;
                    c9094l0.f38160v = nanoTime;
                    c9094l0.f38153A = 2;
                    m15297h = c9156s0.m15297h(m19777d2, c9094l0);
                    enumC2975a2 = enumC2975a;
                    if (m15297h != enumC2975a2) {
                        return enumC2975a2;
                    }
                    C10725c c10725c5 = c10725c;
                    sharedPreferences = sharedPreferences4;
                    obj = m15297h;
                    c10725c3 = c10725c5;
                    jSONArray = ((JSONObject) obj).getJSONArray("artists");
                    m7859A = AbstractC4759u.m7859A();
                    c10725c4 = c10725c3;
                    c1326d = m7859A;
                    length = jSONArray.length();
                    c9094l02 = c9094l0;
                    i9 = 0;
                    if (i9 < length) {
                    }
                }
            }
            C9042F2 c9042f222 = C9042F2.f37831a;
            String m15150l2 = C9042F2.m15150l(str2);
            str3 = "id";
            str4 = "optString(...)";
            nanoTime = System.nanoTime();
            c0911j = (C0911j) c10835o2.m17402b(m15150l2);
            if (c0911j == null) {
            }
            SharedPreferences sharedPreferences42 = context2.getSharedPreferences("music_artist_accounts", 0);
            string = sharedPreferences42.getString(m15150l2, null);
            if (string == null) {
            }
            if (list == null) {
            }
            if (list.size() != 2) {
            }
            String m12388F02 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str2, "\\", "\\\\", false), "\"", "\\\"", false);
            C12504y m19791f32 = c12505z.m19791f();
            m19791f32.m19776c("query", "artist:\"" + m12388F02 + "\"");
            m19791f32.m19776c("fmt", "json");
            m19791f32.m19776c("limit", "5");
            C12505z m19777d22 = m19791f32.m19777d();
            c9094l0.f38154p = c10725c;
            c9094l0.f38155q = str5;
            c9094l0.f38156r = sharedPreferences42;
            c9094l0.f38160v = nanoTime;
            c9094l0.f38153A = 2;
            m15297h = c9156s0.m15297h(m19777d22, c9094l0);
            enumC2975a2 = enumC2975a;
            if (m15297h != enumC2975a2) {
            }
        } catch (Throwable th4) {
            th = th4;
            c10725c2 = c10725c;
            c10725c2.m17201f(null);
            throw th;
        }
        c9094l0 = new C9094L0(this, abstractC3097c);
        Object obj22 = c9094l0.f38163y;
        EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
        i8 = c9094l0.f38153A;
        C10835o c10835o22 = f38489b;
        C9156S0 c9156s022 = f38488a;
        C12505z c12505z32 = f38495h;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0293 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0259 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r20v0, types: [k5.S0] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object, java.lang.String, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.util.List] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15295c(Context context, String str, String str2, int i8, String str3, AbstractC3097c abstractC3097c) {
        C9103M0 c9103m0;
        EnumC2975a enumC2975a;
        int i9;
        ArrayList arrayList;
        String str4;
        String str5;
        String str6;
        LinkedHashSet linkedHashSet;
        Context context2;
        LinkedHashSet linkedHashSet2;
        int i10;
        Object m15290d;
        Object m13216H;
        Object obj;
        LinkedHashSet linkedHashSet3;
        String str7;
        String str8;
        String str9;
        Context context3;
        ArrayList arrayList2;
        String str10;
        int i11;
        int i12;
        LinkedHashSet linkedHashSet4;
        LinkedHashSet linkedHashSet5;
        String str11;
        ArrayList arrayList3;
        String str12;
        C9321j3 c9321j3;
        Set set;
        Object m15292f;
        Set set2;
        String str13;
        Context context4;
        String str14;
        List list;
        Set set3;
        C9321j3 c9321j32;
        int i13;
        ?? r22;
        if (abstractC3097c instanceof C9103M0) {
            c9103m0 = (C9103M0) abstractC3097c;
            int i14 = c9103m0.f38206G;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c9103m0.f38206G = i14 - Integer.MIN_VALUE;
                C9103M0 c9103m02 = c9103m0;
                Object obj2 = c9103m02.f38204E;
                enumC2975a = EnumC2975a.f10724m;
                i9 = c9103m02.f38206G;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    List m2345h0 = AbstractC1148q.m2345h0(new C0911j("track", m15291e(str)), new C0911j("album", m15291e(str3)));
                    arrayList = new ArrayList();
                    for (Object obj3 : m2345h0) {
                        if (((CharSequence) ((C0911j) obj3).f3269n).length() > 0) {
                            arrayList.add(obj3);
                        }
                    }
                    LinkedHashSet linkedHashSet6 = new LinkedHashSet();
                    LinkedHashSet linkedHashSet7 = new LinkedHashSet();
                    C10835o c10835o = f38491d;
                    C9042F2 c9042f2 = C9042F2.f37831a;
                    C12505z c12505z = (C12505z) c10835o.m17402b(new C0911j(C9042F2.m15150l(str2), C9042F2.m15150l(str)));
                    if (c12505z != null) {
                        c9103m02.f38207p = context;
                        c9103m02.f38208q = str;
                        c9103m02.f38209r = str2;
                        str4 = str3;
                        c9103m02.f38210s = str4;
                        c9103m02.f38211t = arrayList;
                        c9103m02.f38212u = linkedHashSet6;
                        c9103m02.f38213v = linkedHashSet7;
                        c9103m02.f38202C = i8;
                        c9103m02.f38206G = 1;
                        m15290d = m15290d(linkedHashSet6, str, str2, i8, c12505z, c9103m02);
                        if (m15290d != enumC2975a) {
                            str5 = str;
                            str6 = str2;
                            linkedHashSet = linkedHashSet6;
                            context2 = context;
                            linkedHashSet2 = linkedHashSet7;
                            i10 = i8;
                        }
                    }
                    str4 = str3;
                    str5 = str;
                    str6 = str2;
                    linkedHashSet = linkedHashSet6;
                    context2 = context;
                    linkedHashSet2 = linkedHashSet7;
                    i10 = i8;
                    C9042F2 c9042f22 = C9042F2.f37831a;
                    String m15150l = C9042F2.m15150l(str6);
                    c9103m02.f38207p = context2;
                    c9103m02.f38208q = str5;
                    c9103m02.f38209r = str6;
                    c9103m02.f38210s = str4;
                    c9103m02.f38211t = arrayList;
                    c9103m02.f38212u = linkedHashSet;
                    LinkedHashSet linkedHashSet8 = linkedHashSet2;
                    c9103m02.f38213v = linkedHashSet8;
                    c9103m02.f38214w = linkedHashSet8;
                    c9103m02.f38215x = arrayList;
                    c9103m02.f38216y = str5;
                    c9103m02.f38217z = str4;
                    c9103m02.f38200A = linkedHashSet;
                    c9103m02.f38201B = str6;
                    c9103m02.f38202C = i10;
                    c9103m02.f38203D = i10;
                    c9103m02.f38206G = 2;
                    m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9130P0(null, context2, m15150l), c9103m02);
                    if (m13216H != enumC2975a) {
                        obj = m13216H;
                        linkedHashSet3 = linkedHashSet2;
                        str7 = str6;
                        str8 = str5;
                        str9 = str8;
                        context3 = context2;
                        arrayList2 = arrayList;
                        str10 = str4;
                        i11 = i10;
                        i12 = i11;
                        linkedHashSet4 = linkedHashSet;
                        linkedHashSet5 = linkedHashSet4;
                        str11 = str7;
                        arrayList3 = arrayList2;
                        str12 = str10;
                        List list2 = (List) obj;
                        c9103m02.f38207p = context3;
                        c9103m02.f38208q = str8;
                        c9103m02.f38209r = str7;
                        c9103m02.f38210s = str10;
                        String str15 = str8;
                        c9103m02.f38211t = arrayList2;
                        c9103m02.f38212u = linkedHashSet4;
                        c9103m02.f38213v = linkedHashSet3;
                        c9103m02.f38214w = null;
                        c9103m02.f38215x = null;
                        c9103m02.f38216y = null;
                        c9103m02.f38217z = null;
                        c9103m02.f38200A = null;
                        c9103m02.f38201B = null;
                        c9103m02.f38202C = i12;
                        c9103m02.f38206G = 3;
                        String str16 = str10;
                        set = null;
                        m15292f = m15292f(linkedHashSet2, arrayList3, str9, str12, linkedHashSet5, str11, i11, list2, c9103m02);
                        if (m15292f != enumC2975a) {
                        }
                    }
                }
                if (i9 != 1) {
                    if (i9 == 2) {
                        int i15 = c9103m02.f38203D;
                        int i16 = c9103m02.f38202C;
                        String str17 = c9103m02.f38201B;
                        Set set4 = c9103m02.f38200A;
                        String str18 = c9103m02.f38217z;
                        String str19 = c9103m02.f38216y;
                        List list3 = c9103m02.f38215x;
                        Set set5 = c9103m02.f38214w;
                        Set set6 = c9103m02.f38213v;
                        ?? r15 = (Set) c9103m02.f38212u;
                        ?? r11 = (List) c9103m02.f38211t;
                        str10 = c9103m02.f38210s;
                        String str20 = c9103m02.f38209r;
                        String str21 = (String) c9103m02.f38208q;
                        Context context5 = (Context) c9103m02.f38207p;
                        AbstractC4759u.m7881Y(obj2);
                        context3 = context5;
                        linkedHashSet4 = r15;
                        str11 = str17;
                        linkedHashSet2 = set5;
                        linkedHashSet5 = set4;
                        arrayList3 = list3;
                        str12 = str18;
                        str9 = str19;
                        linkedHashSet3 = set6;
                        i12 = i16;
                        str7 = str20;
                        obj = obj2;
                        arrayList2 = r11;
                        i11 = i15;
                        str8 = str21;
                        List list22 = (List) obj;
                        c9103m02.f38207p = context3;
                        c9103m02.f38208q = str8;
                        c9103m02.f38209r = str7;
                        c9103m02.f38210s = str10;
                        String str152 = str8;
                        c9103m02.f38211t = arrayList2;
                        c9103m02.f38212u = linkedHashSet4;
                        c9103m02.f38213v = linkedHashSet3;
                        c9103m02.f38214w = null;
                        c9103m02.f38215x = null;
                        c9103m02.f38216y = null;
                        c9103m02.f38217z = null;
                        c9103m02.f38200A = null;
                        c9103m02.f38201B = null;
                        c9103m02.f38202C = i12;
                        c9103m02.f38206G = 3;
                        String str162 = str10;
                        set = null;
                        m15292f = m15292f(linkedHashSet2, arrayList3, str9, str12, linkedHashSet5, str11, i11, list22, c9103m02);
                        if (m15292f != enumC2975a) {
                            set2 = linkedHashSet4;
                            obj2 = m15292f;
                            str13 = str152;
                            context4 = context3;
                            str14 = str162;
                            list = arrayList2;
                            set3 = linkedHashSet3;
                            c9321j32 = (C9321j3) obj2;
                            if (c9321j32 == null) {
                            }
                        }
                    }
                    if (i9 != 3) {
                        if (i9 != 4) {
                            if (i9 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj2);
                            return obj2;
                        }
                        int i17 = c9103m02.f38202C;
                        str7 = (String) c9103m02.f38212u;
                        set2 = (Set) c9103m02.f38211t;
                        str14 = c9103m02.f38210s;
                        str13 = c9103m02.f38209r;
                        list = (List) c9103m02.f38208q;
                        set3 = (Set) c9103m02.f38207p;
                        AbstractC4759u.m7881Y(obj2);
                        i13 = i17;
                        r22 = 0;
                        Set set7 = set3;
                        Set set8 = set2;
                        List list4 = list;
                        String str22 = str14;
                        String str23 = str7;
                        c9103m02.f38207p = r22;
                        c9103m02.f38208q = r22;
                        c9103m02.f38209r = r22;
                        c9103m02.f38210s = r22;
                        c9103m02.f38211t = r22;
                        c9103m02.f38212u = r22;
                        c9103m02.f38206G = 5;
                        Object m15292f2 = m15292f(set7, list4, str13, str22, set8, str23, i13, (List) obj2, c9103m02);
                        return m15292f2 != enumC2975a ? enumC2975a : m15292f2;
                    }
                    int i18 = c9103m02.f38202C;
                    Set set9 = c9103m02.f38213v;
                    set2 = (Set) c9103m02.f38212u;
                    List list5 = (List) c9103m02.f38211t;
                    String str24 = c9103m02.f38210s;
                    String str25 = c9103m02.f38209r;
                    String str26 = (String) c9103m02.f38208q;
                    context4 = (Context) c9103m02.f38207p;
                    AbstractC4759u.m7881Y(obj2);
                    set3 = set9;
                    str7 = str25;
                    list = list5;
                    str14 = str24;
                    str13 = str26;
                    i12 = i18;
                    set = null;
                    c9321j32 = (C9321j3) obj2;
                    if (c9321j32 == null) {
                        return c9321j32;
                    }
                    c9103m02.f38207p = set3;
                    c9103m02.f38208q = list;
                    c9103m02.f38209r = str13;
                    c9103m02.f38210s = str14;
                    c9103m02.f38211t = set2;
                    c9103m02.f38212u = str7;
                    c9103m02.f38213v = set;
                    c9103m02.f38202C = i12;
                    c9103m02.f38206G = 4;
                    obj2 = m15294a(context4, str7, c9103m02);
                    if (obj2 != enumC2975a) {
                        i13 = i12;
                        r22 = set;
                        Set set72 = set3;
                        Set set82 = set2;
                        List list42 = list;
                        String str222 = str14;
                        String str232 = str7;
                        c9103m02.f38207p = r22;
                        c9103m02.f38208q = r22;
                        c9103m02.f38209r = r22;
                        c9103m02.f38210s = r22;
                        c9103m02.f38211t = r22;
                        c9103m02.f38212u = r22;
                        c9103m02.f38206G = 5;
                        Object m15292f22 = m15292f(set72, list42, str13, str222, set82, str232, i13, (List) obj2, c9103m02);
                        if (m15292f22 != enumC2975a) {
                        }
                    }
                }
                i10 = c9103m02.f38202C;
                Set set10 = c9103m02.f38213v;
                ?? r52 = (Set) c9103m02.f38212u;
                ?? r62 = (List) c9103m02.f38211t;
                String str27 = c9103m02.f38210s;
                str6 = c9103m02.f38209r;
                str5 = (String) c9103m02.f38208q;
                context2 = (Context) c9103m02.f38207p;
                AbstractC4759u.m7881Y(obj2);
                arrayList = r62;
                str4 = str27;
                linkedHashSet = r52;
                linkedHashSet2 = set10;
                m15290d = obj2;
                c9321j3 = (C9321j3) m15290d;
                if (c9321j3 != null) {
                    return c9321j3;
                }
                C9042F2 c9042f222 = C9042F2.f37831a;
                String m15150l2 = C9042F2.m15150l(str6);
                c9103m02.f38207p = context2;
                c9103m02.f38208q = str5;
                c9103m02.f38209r = str6;
                c9103m02.f38210s = str4;
                c9103m02.f38211t = arrayList;
                c9103m02.f38212u = linkedHashSet;
                LinkedHashSet linkedHashSet82 = linkedHashSet2;
                c9103m02.f38213v = linkedHashSet82;
                c9103m02.f38214w = linkedHashSet82;
                c9103m02.f38215x = arrayList;
                c9103m02.f38216y = str5;
                c9103m02.f38217z = str4;
                c9103m02.f38200A = linkedHashSet;
                c9103m02.f38201B = str6;
                c9103m02.f38202C = i10;
                c9103m02.f38203D = i10;
                c9103m02.f38206G = 2;
                m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9130P0(null, context2, m15150l2), c9103m02);
                if (m13216H != enumC2975a) {
                }
            }
        }
        c9103m0 = new C9103M0(this, abstractC3097c);
        C9103M0 c9103m022 = c9103m0;
        Object obj22 = c9103m022.f38204E;
        enumC2975a = EnumC2975a.f10724m;
        i9 = c9103m022.f38206G;
        if (i9 != 0) {
        }
        c9321j3 = (C9321j3) m15290d;
        if (c9321j3 != null) {
        }
        C9042F2 c9042f2222 = C9042F2.f37831a;
        String m15150l22 = C9042F2.m15150l(str6);
        c9103m022.f38207p = context2;
        c9103m022.f38208q = str5;
        c9103m022.f38209r = str6;
        c9103m022.f38210s = str4;
        c9103m022.f38211t = arrayList;
        c9103m022.f38212u = linkedHashSet;
        LinkedHashSet linkedHashSet822 = linkedHashSet2;
        c9103m022.f38213v = linkedHashSet822;
        c9103m022.f38214w = linkedHashSet822;
        c9103m022.f38215x = arrayList;
        c9103m022.f38216y = str5;
        c9103m022.f38217z = str4;
        c9103m022.f38200A = linkedHashSet;
        c9103m022.f38201B = str6;
        c9103m022.f38202C = i10;
        c9103m022.f38203D = i10;
        c9103m022.f38206G = 2;
        m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9130P0(null, context2, m15150l22), c9103m022);
        if (m13216H != enumC2975a) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15296g(C12505z c12505z, AbstractC3097c abstractC3097c) {
        C9139Q0 c9139q0;
        int i8;
        try {
            try {
                if (abstractC3097c instanceof C9139Q0) {
                    c9139q0 = (C9139Q0) abstractC3097c;
                    int i9 = c9139q0.f38396r;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c9139q0.f38396r = i9 - Integer.MIN_VALUE;
                        Object obj = c9139q0.f38394p;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c9139q0.f38396r;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj);
                            C9466z1 c9466z1 = C9466z1.f39967a;
                            String str = c12505z.f52740i;
                            c9139q0.f38396r = 1;
                            obj = c9466z1.m15719o(str, c9139q0);
                            if (obj == enumC2975a) {
                                return enumC2975a;
                            }
                        } else {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                        }
                        return (String) obj;
                    }
                }
                if (i8 != 0) {
                }
                return (String) obj;
            } catch (IOException | IllegalStateException unused) {
                return null;
            }
        } catch (CancellationException e3) {
            throw e3;
        }
        c9139q0 = new C9139Q0(this, abstractC3097c);
        Object obj2 = c9139q0.f38394p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9139q0.f38396r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
    
        if (r13 != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0080, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r5, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15297h(C12505z c12505z, AbstractC3097c abstractC3097c) {
        C9147R0 c9147r0;
        int i8;
        if (abstractC3097c instanceof C9147R0) {
            c9147r0 = (C9147R0) abstractC3097c;
            int i9 = c9147r0.f38443s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9147r0.f38443s = i9 - Integer.MIN_VALUE;
                Object obj = c9147r0.f38441q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9147r0.f38443s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    long nanoTime = System.nanoTime();
                    long j8 = f38494g;
                    long j9 = nanoTime - j8;
                    if (j8 != 0) {
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        if (j9 < timeUnit.toNanos(1L)) {
                            long millis = TimeUnit.NANOSECONDS.toMillis(timeUnit.toNanos(1L) - j9) + 1;
                            c9147r0.f38440p = c12505z;
                            c9147r0.f38443s = 1;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return new JSONObject((String) obj);
                    }
                    c12505z = c9147r0.f38440p;
                    AbstractC4759u.m7881Y(obj);
                }
                f38494g = System.nanoTime();
                C9466z1 c9466z1 = C9466z1.f39967a;
                String str = c12505z.f52740i;
                c9147r0.f38440p = null;
                c9147r0.f38443s = 2;
                obj = c9466z1.m15719o(str, c9147r0);
            }
        }
        c9147r0 = new C9147R0(this, abstractC3097c);
        Object obj2 = c9147r0.f38441q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9147r0.f38443s;
        if (i8 != 0) {
        }
        f38494g = System.nanoTime();
        C9466z1 c9466z12 = C9466z1.f39967a;
        String str2 = c12505z.f52740i;
        c9147r0.f38440p = null;
        c9147r0.f38443s = 2;
        obj2 = c9466z12.m15719o(str2, c9147r0);
    }
}

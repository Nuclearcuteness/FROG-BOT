package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p300i5.C8077d6;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.K0 */
/* loaded from: classes3.dex */
public final class C9085K0 {

    /* renamed from: a */
    public static final C9085K0 f38105a = new C9085K0();

    /* renamed from: b */
    public static final C12505z f38106b;

    /* renamed from: c */
    public static final C7047n f38107c;

    /* renamed from: d */
    public static final List f38108d;

    static {
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, "https://archive.org/");
        f38106b = c12504y.m19777d();
        f38107c = new C7047n("[A-Za-z0-9_.-]+");
        f38108d = AbstractC1148q.m2345h0("mp3", "m4a", "ogg", "opus", "flac", "wav");
    }

    /* renamed from: b */
    public static String m15220b(String str) {
        return AbstractC5147m.m8443n("\"", AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str, "\\", "\\\\", false), "\"", "\\\"", false), "\"");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:60|61|62|63|64|65|66|17|(0)(0)|27|(2:107|(1:110)(3:109|12|(0)(0)))(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:42|(1:43)|44|45|46|47|48|49|50|51|52|53|54|55|56|(2:58|59)(11:60|61|62|63|64|65|66|17|(0)(0)|27|(2:107|(1:110)(3:109|12|(0)(0)))(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|(2:58|59)(11:60|61|62|63|64|65|66|17|(0)(0)|27|(2:107|(1:110)(3:109|12|(0)(0)))(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x06a1, code lost:
    
        r1 = p050F6.AbstractC1148q.m2345h0("Internet Archive", r12.optString("licenseurl"));
        r3 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x06c0, code lost:
    
        if (r1.hasNext() == false) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x06c2, code lost:
    
        r4 = r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x06cd, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1((java.lang.String) r4) != false) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x06cf, code lost:
    
        r3.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x06d3, code lost:
    
        r30 = p050F6.AbstractC1147p.m2306R0(r3, " · ", null, null, 0, null, null, 62);
        r4 = r39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x06f1, code lost:
    
        if (r4.optBoolean("is_collection") != false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x06f9, code lost:
    
        if (r12.optBoolean("nodownload") != false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0701, code lost:
    
        if (r12.optBoolean("noindex") == false) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0704, code lost:
    
        r32 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0709, code lost:
    
        r25 = new p320k5.C9321j3(r26, r27, r0, null, r30, null, r32, null, 168);
        r0 = r26;
        r1 = r27;
        r3 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0707, code lost:
    
        r32 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0615, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x07db, code lost:
    
        r35 = r10;
        r40 = r11;
        r17 = r12;
        r36 = r13;
        r13 = r5;
        r1 = r50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x07e6, code lost:
    
        r5 = r6;
        r0 = r9;
        r22 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x081e, code lost:
    
        r21 = r2;
        r8 = r3;
        r6 = r5;
        r7 = r7;
        r3 = r14;
        r5 = r23;
        r9 = r0;
        r2 = r1;
        r1 = r4;
        r0 = r22;
        r4 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x080b, code lost:
    
        r22 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x07f8, code lost:
    
        r35 = r10;
        r40 = r11;
        r17 = r12;
        r36 = r13;
        r13 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0802, code lost:
    
        r0 = r4;
        r4 = r1;
        r1 = r2;
        r2 = r0;
        r14 = r3;
        r5 = r6;
        r3 = r8;
        r0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x080e, code lost:
    
        r35 = r10;
        r40 = r11;
        r17 = r12;
        r36 = r13;
        r13 = r20;
        r4 = r21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x07c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x066b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x068b A[LOOP:4: B:205:0x0685->B:207:0x068b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x06a1 A[EDGE_INSN: B:211:0x06a1->B:212:0x06a1 BREAK  A[LOOP:2: B:145:0x0422->B:159:0x0493], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x085b  */
    /* JADX WARN: Type inference failed for: r0v101, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r14v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x07af -> B:12:0x07bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x02cd -> B:17:0x02dd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0841 -> B:30:0x084b). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15221a(int i8, AbstractC3097c abstractC3097c, String str, String str2, String str3) {
        C9076J0 c9076j0;
        int i9;
        C12505z m19777d;
        LinkedHashSet linkedHashSet;
        int i10;
        String str4;
        String str5;
        int i11;
        Object m15721s;
        String str6;
        int i12;
        String str7;
        JSONObject jSONObject;
        int length;
        int i13;
        EnumC2975a enumC2975a;
        JSONArray jSONArray;
        C12505z c12505z;
        C9076J0 c9076j02;
        LinkedHashSet linkedHashSet2;
        int i14;
        String str8;
        C7047n c7047n;
        String str9;
        String str10;
        String str11;
        LinkedHashSet linkedHashSet3;
        String str12;
        JSONObject jSONObject2;
        EnumC2975a enumC2975a2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        String str13;
        EnumC2975a enumC2975a3;
        Object obj;
        int i20;
        int i21;
        int i22;
        EnumC2975a enumC2975a4;
        Set linkedHashSet4;
        JSONObject jSONObject3;
        String str14;
        String str15;
        LinkedHashSet linkedHashSet5;
        String optString;
        int i23;
        C9076J0 c9076j03;
        JSONArray jSONArray2;
        JSONObject jSONObject4;
        C12505z c12505z2;
        String str16;
        C9321j3 c9321j3;
        ?? m7871M;
        String str17;
        boolean z8;
        Iterator it;
        String str18;
        if (abstractC3097c instanceof C9076J0) {
            c9076j0 = (C9076J0) abstractC3097c;
            int i24 = c9076j0.f38043G;
            if ((i24 & Integer.MIN_VALUE) != 0) {
                c9076j0.f38043G = i24 - Integer.MIN_VALUE;
                Object obj2 = c9076j0.f38041E;
                EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
                i9 = c9076j0.f38043G;
                String str19 = "metadata";
                String str20 = "..";
                String str21 = ".";
                C7047n c7047n2 = f38107c;
                String str22 = "identifier";
                C12505z c12505z3 = f38106b;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (i8 <= 0) {
                        return null;
                    }
                    List m2345h0 = AbstractC1148q.m2345h0(str, str3);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : m2345h0) {
                        if (!AbstractC7049p.m12354c1((String) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2295G0(arrayList), " OR ", null, null, 0, null, new C8077d6(24), 30);
                    String m15220b = m15220b(str2);
                    String m15220b2 = m15220b(str2);
                    String m15220b3 = m15220b(str);
                    StringBuilder m519t = AbstractC0203L.m519t("mediatype:audio AND ((title:", m15220b, " AND (", m2306R0, ")) OR (creator:");
                    AbstractC0203L.m525z(m519t, m15220b2, " AND (", m2306R0, " OR description:");
                    String m8448s = AbstractC5147m.m8448s(m519t, m15220b3, ")))");
                    C12504y m19791f = c12505z3.m19791f();
                    m19791f.m19774a("advancedsearch.php");
                    m19791f.m19776c("q", m8448s);
                    m19791f.m19776c("fl[]", "identifier");
                    m19791f.m19776c("rows", "50");
                    m19791f.m19776c("sort[]", "identifier asc");
                    m19791f.m19776c("output", "json");
                    m19777d = m19791f.m19777d();
                    linkedHashSet = new LinkedHashSet();
                    i10 = 1;
                    str4 = str2;
                    str5 = str;
                    i11 = i8;
                    C12504y m19791f2 = m19777d.m19791f();
                    LinkedHashSet linkedHashSet6 = linkedHashSet;
                    m19791f2.m19776c("page", String.valueOf(i10));
                    C12505z m19777d2 = m19791f2.m19777d();
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    c9076j0.f38044p = str5;
                    c9076j0.f38045q = str4;
                    c9076j0.f38046r = m19777d;
                    c9076j0.f38047s = linkedHashSet6;
                    c9076j0.f38048t = null;
                    c9076j0.f38049u = null;
                    c9076j0.f38050v = null;
                    c9076j0.f38051w = null;
                    c9076j0.f38052x = null;
                    c9076j0.f38053y = null;
                    c9076j0.f38054z = i11;
                    c9076j0.f38037A = i10;
                    c9076j0.f38043G = 1;
                    m15721s = c9466z1.m15721s(m19777d2.f52740i, c9076j0);
                    if (m15721s != enumC2975a5) {
                    }
                } else if (i9 == 1) {
                    int i25 = c9076j0.f38037A;
                    i12 = c9076j0.f38054z;
                    Set set = c9076j0.f38047s;
                    C12505z c12505z4 = c9076j0.f38046r;
                    str7 = c9076j0.f38045q;
                    String str23 = c9076j0.f38044p;
                    AbstractC4759u.m7881Y(obj2);
                    str6 = str23;
                    i10 = i25;
                    JSONObject jSONObject5 = new JSONObject((String) obj2).getJSONObject("response");
                    JSONArray jSONArray3 = jSONObject5.getJSONArray("docs");
                    int size = set.size();
                    jSONObject = jSONObject5;
                    length = jSONArray3.length();
                    i13 = size;
                    enumC2975a = enumC2975a5;
                    jSONArray = jSONArray3;
                    c12505z = c12505z4;
                    c9076j02 = c9076j0;
                    linkedHashSet2 = set;
                    i14 = 0;
                    if (i14 < length) {
                    }
                } else if (i9 == 2) {
                    int i26 = c9076j0.f38040D;
                    i18 = c9076j0.f38039C;
                    i17 = c9076j0.f38038B;
                    i16 = c9076j0.f38037A;
                    i15 = c9076j0.f38054z;
                    str13 = c9076j0.f38050v;
                    JSONArray jSONArray4 = c9076j0.f38049u;
                    JSONObject jSONObject6 = c9076j0.f38048t;
                    i19 = i26;
                    Set set2 = c9076j0.f38047s;
                    C12505z c12505z5 = c9076j0.f38046r;
                    String str24 = c9076j0.f38045q;
                    String str25 = c9076j0.f38044p;
                    try {
                        try {
                            AbstractC4759u.m7881Y(obj2);
                            c9076j02 = c9076j0;
                            enumC2975a3 = enumC2975a5;
                            jSONArray = jSONArray4;
                            str11 = "identifier";
                            jSONObject2 = jSONObject6;
                            c12505z = c12505z5;
                            str10 = str24;
                            linkedHashSet3 = set2;
                            str6 = str25;
                            obj = obj2;
                        } catch (CancellationException e3) {
                            throw e3;
                        }
                    } catch (Exception unused) {
                        str9 = "metadata";
                        str8 = "..";
                        str12 = ".";
                        c7047n = c7047n2;
                        str11 = "identifier";
                        c12505z = c12505z5;
                        enumC2975a2 = enumC2975a5;
                        i13 = i17;
                        i10 = i16;
                        c9076j02 = c9076j0;
                        jSONArray = jSONArray4;
                        jSONObject = jSONObject6;
                        linkedHashSet2 = set2;
                        str6 = str25;
                        i14 = i18;
                        i12 = i15;
                        length = i19;
                        str7 = str24;
                    }
                    int i27 = i18;
                    JSONObject jSONObject7 = new JSONObject((String) obj);
                    i20 = i27;
                    i21 = i17;
                    i22 = i15;
                    enumC2975a4 = enumC2975a3;
                    linkedHashSet4 = new LinkedHashSet();
                    jSONObject3 = jSONObject7;
                    str14 = str10;
                    AbstractC5444k.m9028h(jSONObject3, "data");
                    AbstractC5444k.m9028h(str13, "id");
                    String str26 = "title";
                    AbstractC5444k.m9028h(str6, "title");
                    String str27 = str6;
                    AbstractC5444k.m9028h(str14, "artist");
                    if (c7047n2.m12325e(str13)) {
                    }
                    c9321j3 = null;
                    if (c9321j3 == null) {
                    }
                } else {
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i28 = c9076j0.f38040D;
                    int i29 = c9076j0.f38039C;
                    int i30 = c9076j0.f38038B;
                    i16 = c9076j0.f38037A;
                    i22 = c9076j0.f38054z;
                    C9321j3 c9321j32 = c9076j0.f38053y;
                    Set set3 = c9076j0.f38052x;
                    JSONObject jSONObject8 = c9076j0.f38051w;
                    String str28 = c9076j0.f38050v;
                    JSONArray jSONArray5 = c9076j0.f38049u;
                    JSONObject jSONObject9 = c9076j0.f38048t;
                    Set set4 = c9076j0.f38047s;
                    C12505z c12505z6 = c9076j0.f38046r;
                    String str29 = c9076j0.f38045q;
                    String str30 = c9076j0.f38044p;
                    AbstractC4759u.m7881Y(obj2);
                    String str31 = str30;
                    c9076j02 = c9076j0;
                    str9 = "metadata";
                    str8 = "..";
                    str12 = ".";
                    c7047n = c7047n2;
                    str11 = "identifier";
                    int i31 = i30;
                    Object m13216H = obj2;
                    c12505z = c12505z6;
                    jSONObject2 = jSONObject9;
                    i20 = i29;
                    C9321j3 c9321j33 = c9321j32;
                    EnumC2975a enumC2975a6 = enumC2975a5;
                    str14 = str29;
                    JSONObject jSONObject10 = jSONObject8;
                    jSONArray = jSONArray5;
                    linkedHashSet3 = set4;
                    i19 = i28;
                    str13 = str28;
                    if (!((Boolean) m13216H).booleanValue()) {
                        return c9321j33;
                    }
                    set3.add(c9321j33.f39272c);
                    jSONObject3 = jSONObject10;
                    linkedHashSet4 = set3;
                    i21 = i31;
                    enumC2975a4 = enumC2975a6;
                    str21 = str12;
                    str6 = str31;
                    str19 = str9;
                    c7047n2 = c7047n;
                    str20 = str8;
                    AbstractC5444k.m9028h(jSONObject3, "data");
                    AbstractC5444k.m9028h(str13, "id");
                    String str262 = "title";
                    AbstractC5444k.m9028h(str6, "title");
                    String str272 = str6;
                    AbstractC5444k.m9028h(str14, "artist");
                    if (c7047n2.m12325e(str13)) {
                        String str32 = str14;
                        if (AbstractC1130L.m2244W(str21, str20).contains(str13) || i22 <= 0) {
                            jSONObject10 = jSONObject3;
                            i23 = i16;
                            c9076j03 = c9076j02;
                            jSONArray2 = jSONArray;
                            str9 = str19;
                            str8 = str20;
                            str12 = str21;
                            c7047n = c7047n2;
                        } else {
                            JSONObject optJSONObject = jSONObject3.optJSONObject(str19);
                            if (optJSONObject == null) {
                                jSONObject10 = jSONObject3;
                                i23 = i16;
                                c9076j03 = c9076j02;
                                jSONArray2 = jSONArray;
                                str9 = str19;
                                str8 = str20;
                                str12 = str21;
                                c7047n = c7047n2;
                            } else {
                                str9 = str19;
                                c7047n = c7047n2;
                                if (!AbstractC5444k.m9023c(optJSONObject.optString("mediatype"), "audio") || optJSONObject.optBoolean("access-restricted-item") || optJSONObject.optBoolean("is_dark") || jSONObject3.optBoolean("is_dark")) {
                                    jSONObject10 = jSONObject3;
                                    i23 = i16;
                                    c9076j03 = c9076j02;
                                    jSONArray2 = jSONArray;
                                    str8 = str20;
                                    str12 = str21;
                                } else {
                                    JSONArray optJSONArray = jSONObject3.optJSONArray("files");
                                    if (optJSONArray == null) {
                                        jSONObject10 = jSONObject3;
                                        i23 = i16;
                                        c9076j03 = c9076j02;
                                        jSONArray2 = jSONArray;
                                        str8 = str20;
                                        str12 = str21;
                                    } else {
                                        i23 = i16;
                                        JSONArray optJSONArray2 = optJSONObject.optJSONArray("creator");
                                        if (optJSONArray2 != null) {
                                            jSONArray2 = jSONArray;
                                            jSONObject4 = jSONObject2;
                                            C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray2.length());
                                            c12505z2 = c12505z;
                                            m7871M = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
                                            C6433e it2 = m6345m0.iterator();
                                            while (it2.f25940o) {
                                                m7871M.add(optJSONArray2.optString(it2.mo2221a()));
                                            }
                                        } else {
                                            jSONArray2 = jSONArray;
                                            jSONObject4 = jSONObject2;
                                            c12505z2 = c12505z;
                                            m7871M = AbstractC4759u.m7871M(optJSONObject.optString("creator"));
                                        }
                                        C9042F2 c9042f2 = C9042F2.f37831a;
                                        String m15150l = C9042F2.m15150l(str272);
                                        String m15150l2 = C9042F2.m15150l(str32);
                                        if (AbstractC7049p.m12354c1(m15150l) || AbstractC7049p.m12354c1(m15150l2)) {
                                            jSONObject10 = jSONObject3;
                                            c9076j03 = c9076j02;
                                            str8 = str20;
                                            str12 = str21;
                                        } else {
                                            Iterable iterable = m7871M;
                                            C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                            ArrayList arrayList2 = new ArrayList();
                                            C6433e it3 = m6345m02.iterator();
                                            c9076j03 = c9076j02;
                                            while (it3.f25940o) {
                                                JSONObject optJSONObject2 = optJSONArray.optJSONObject(it3.mo2221a());
                                                if (optJSONObject2 != null) {
                                                    arrayList2.add(optJSONObject2);
                                                }
                                            }
                                            Iterator it4 = AbstractC1147p.m2324j1(arrayList2, new C9392r(2)).iterator();
                                            while (it4.hasNext()) {
                                                JSONObject jSONObject11 = (JSONObject) it4.next();
                                                String optString2 = jSONObject11.optString("name");
                                                AbstractC5444k.m9025e(optString2);
                                                Iterator it5 = it4;
                                                JSONObject jSONObject12 = jSONObject3;
                                                List m12369r1 = AbstractC7049p.m12369r1(optString2, new char[]{'/'}, 0, 6);
                                                if (!jSONObject11.optBoolean("private") && !jSONObject11.optBoolean("restricted")) {
                                                    List<String> list = m12369r1;
                                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                                        for (String str33 : list) {
                                                            if (AbstractC7049p.m12354c1(str33) || str33.equals(str21) || str33.equals(str20)) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    String m12375x1 = AbstractC7049p.m12375x1('.', optString2, optString2);
                                                    Locale locale = Locale.ROOT;
                                                    str8 = str20;
                                                    if (f38108d.contains(AbstractC0203L.m516q(locale, "ROOT", m12375x1, locale, "toLowerCase(...)"))) {
                                                        String optString3 = jSONObject11.optString("length");
                                                        AbstractC5444k.m9027g(optString3, "optString(...)");
                                                        str12 = str21;
                                                        Iterator it6 = AbstractC7049p.m12369r1(optString3, new char[]{':'}, 0, 6).iterator();
                                                        double d8 = 0.0d;
                                                        while (it6.hasNext()) {
                                                            double d9 = d8 * 60;
                                                            Double m12381w0 = AbstractC7055v.m12381w0((String) it6.next());
                                                            d8 = m12381w0 != null ? m12381w0.doubleValue() + d9 : Double.NaN;
                                                        }
                                                        double d10 = d8;
                                                        if (Math.abs(d10) <= Double.MAX_VALUE) {
                                                            double d11 = i22;
                                                            JSONObject jSONObject13 = optJSONObject;
                                                            if (Math.abs(d10 - d11) <= Math.min(6.0d, Math.max(2.0d, d11 * 0.018d))) {
                                                                String m12375x12 = AbstractC7049p.m12375x1('/', optString2, optString2);
                                                                String m12330B1 = AbstractC7049p.m12330B1('.', m12375x12, m12375x12);
                                                                C9042F2 c9042f22 = C9042F2.f37831a;
                                                                String m15150l3 = C9042F2.m15150l(m12330B1);
                                                                Pattern compile = Pattern.compile("^\\s*\\d{1,3}[ ._-]+");
                                                                AbstractC5444k.m9027g(compile, "compile(...)");
                                                                String replaceFirst = compile.matcher(m12330B1).replaceFirst("");
                                                                AbstractC5444k.m9027g(replaceFirst, "replaceFirst(...)");
                                                                String m15150l4 = C9042F2.m15150l(replaceFirst);
                                                                String optString4 = jSONObject11.optString(str262);
                                                                AbstractC5444k.m9027g(optString4, "optString(...)");
                                                                String m15150l5 = C9042F2.m15150l(optString4);
                                                                String optString5 = jSONObject11.optString("artist");
                                                                if (AbstractC7049p.m12354c1(optString5)) {
                                                                    optString5 = jSONObject11.optString("creator");
                                                                }
                                                                AbstractC5444k.m9025e(optString5);
                                                                if ((AbstractC7049p.m12354c1(optString5) || AbstractC5444k.m9023c(C9042F2.m15150l(optString5), m15150l2)) && (AbstractC7049p.m12354c1(m15150l5) || m15150l5.equals(m15150l) || AbstractC1130L.m2244W(AbstractC5147m.m8428G(m15150l2, " ", m15150l), AbstractC5147m.m8428G(m15150l, " ", m15150l2)).contains(m15150l5))) {
                                                                    List<String> m2345h02 = AbstractC1148q.m2345h0(m15150l3, m15150l4);
                                                                    if (!(m2345h02 instanceof Collection) || !m2345h02.isEmpty()) {
                                                                        for (String str34 : m2345h02) {
                                                                            str17 = str262;
                                                                            if (AbstractC5444k.m9023c(str34, m15150l2 + " " + m15150l)) {
                                                                                break;
                                                                            }
                                                                            if (AbstractC5444k.m9023c(str34, m15150l + " " + m15150l2)) {
                                                                                break;
                                                                            }
                                                                            str262 = str17;
                                                                        }
                                                                    }
                                                                    str17 = str262;
                                                                    boolean z9 = false;
                                                                    C9042F2 c9042f23 = C9042F2.f37831a;
                                                                    if (!AbstractC5444k.m9023c(C9042F2.m15150l(optString5), m15150l2)) {
                                                                        Iterable<String> iterable2 = iterable;
                                                                        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                                                                            for (String str35 : iterable2) {
                                                                                C9042F2 c9042f24 = C9042F2.f37831a;
                                                                                AbstractC5444k.m9025e(str35);
                                                                                if (AbstractC5444k.m9023c(C9042F2.m15150l(str35), m15150l2)) {
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                        z8 = false;
                                                                        if (!z9 || z8) {
                                                                            C12504y m19791f3 = c12505z3.m19791f();
                                                                            m19791f3.m19774a("download");
                                                                            m19791f3.m19774a(str13);
                                                                            it = list.iterator();
                                                                            while (it.hasNext()) {
                                                                                m19791f3.m19774a((String) it.next());
                                                                            }
                                                                            str18 = m19791f3.m19777d().f52740i;
                                                                            if (!linkedHashSet4.contains(str18)) {
                                                                                break;
                                                                            }
                                                                        }
                                                                        optJSONObject = jSONObject13;
                                                                        str21 = str12;
                                                                        str262 = str17;
                                                                    }
                                                                    if (m15150l5.equals(m15150l) || AbstractC5444k.m9023c(m15150l3, m15150l) || AbstractC5444k.m9023c(m15150l4, m15150l)) {
                                                                        z8 = true;
                                                                        if (!z9) {
                                                                        }
                                                                        C12504y m19791f32 = c12505z3.m19791f();
                                                                        m19791f32.m19774a("download");
                                                                        m19791f32.m19774a(str13);
                                                                        it = list.iterator();
                                                                        while (it.hasNext()) {
                                                                        }
                                                                        str18 = m19791f32.m19777d().f52740i;
                                                                        if (!linkedHashSet4.contains(str18)) {
                                                                        }
                                                                        optJSONObject = jSONObject13;
                                                                        str21 = str12;
                                                                        str262 = str17;
                                                                    }
                                                                    z8 = false;
                                                                    if (!z9) {
                                                                    }
                                                                    C12504y m19791f322 = c12505z3.m19791f();
                                                                    m19791f322.m19774a("download");
                                                                    m19791f322.m19774a(str13);
                                                                    it = list.iterator();
                                                                    while (it.hasNext()) {
                                                                    }
                                                                    str18 = m19791f322.m19777d().f52740i;
                                                                    if (!linkedHashSet4.contains(str18)) {
                                                                    }
                                                                    optJSONObject = jSONObject13;
                                                                    str21 = str12;
                                                                    str262 = str17;
                                                                }
                                                            }
                                                            optJSONObject = jSONObject13;
                                                        }
                                                        str21 = str12;
                                                    }
                                                    it4 = it5;
                                                    jSONObject3 = jSONObject12;
                                                    str20 = str8;
                                                }
                                                it4 = it5;
                                                jSONObject3 = jSONObject12;
                                            }
                                            jSONObject10 = jSONObject3;
                                            str8 = str20;
                                            str12 = str21;
                                        }
                                        str16 = str272;
                                        str14 = str32;
                                    }
                                }
                            }
                            jSONObject4 = jSONObject2;
                            c12505z2 = c12505z;
                            str16 = str272;
                            str14 = str32;
                        }
                        jSONObject4 = jSONObject2;
                        c12505z2 = c12505z;
                        str16 = str272;
                        str14 = str32;
                    } else {
                        jSONObject10 = jSONObject3;
                        i23 = i16;
                        c9076j03 = c9076j02;
                        jSONArray2 = jSONArray;
                        str9 = str19;
                        str8 = str20;
                        str12 = str21;
                        c7047n = c7047n2;
                        jSONObject4 = jSONObject2;
                        c12505z2 = c12505z;
                        str16 = str272;
                    }
                    c9321j3 = null;
                    if (c9321j3 == null) {
                        i10 = i23;
                        jSONArray = jSONArray2;
                        jSONObject = jSONObject4;
                        str6 = str16;
                        str7 = str14;
                        i12 = i22;
                        enumC2975a2 = enumC2975a4;
                        length = i19;
                        i14 = i20;
                        linkedHashSet2 = linkedHashSet3;
                        c12505z = c12505z2;
                        c9076j02 = c9076j03;
                        i13 = i21;
                        i14++;
                        enumC2975a = enumC2975a2;
                        str21 = str12;
                        str22 = str11;
                        str19 = str9;
                        c7047n2 = c7047n;
                        str20 = str8;
                        if (i14 < length) {
                            int i32 = length;
                            JSONObject optJSONObject3 = jSONArray.optJSONObject(i14);
                            if (optJSONObject3 == null || (optString = optJSONObject3.optString(str22)) == null || !c7047n2.m12325e(optString)) {
                                str15 = str7;
                                linkedHashSet5 = linkedHashSet2;
                                str9 = str19;
                                str8 = str20;
                                str12 = str21;
                                c7047n = c7047n2;
                                str11 = str22;
                            } else {
                                str11 = str22;
                                if (AbstractC1130L.m2244W(str21, str20).contains(optString) || !linkedHashSet2.add(optString)) {
                                    str15 = str7;
                                    linkedHashSet5 = linkedHashSet2;
                                    str9 = str19;
                                    str8 = str20;
                                    str12 = str21;
                                    c7047n = c7047n2;
                                } else {
                                    C12504y m19791f4 = c12505z3.m19791f();
                                    m19791f4.m19774a(str19);
                                    m19791f4.m19774a(optString);
                                    C12505z m19777d3 = m19791f4.m19777d();
                                    linkedHashSet3 = linkedHashSet2;
                                    try {
                                    } catch (Exception unused2) {
                                        str10 = str7;
                                    }
                                    C9466z1 c9466z12 = C9466z1.f39967a;
                                    String str36 = m19777d3.f52740i;
                                    c9076j02.f38044p = str6;
                                    c9076j02.f38045q = str7;
                                    c9076j02.f38046r = c12505z;
                                    str10 = str7;
                                    c9076j02.f38047s = linkedHashSet3;
                                    c9076j02.f38048t = jSONObject;
                                    c9076j02.f38049u = jSONArray;
                                    c9076j02.f38050v = optString;
                                    c9076j02.f38051w = null;
                                    c9076j02.f38052x = null;
                                    c9076j02.f38053y = null;
                                    c9076j02.f38054z = i12;
                                    c9076j02.f38037A = i10;
                                    int i33 = i13;
                                    c9076j02.f38038B = i33;
                                    c9076j02.f38039C = i14;
                                    c9076j02.f38040D = i32;
                                    c9076j02.f38043G = 2;
                                    obj = c9466z12.m15721s(str36, c9076j02);
                                    enumC2975a3 = enumC2975a;
                                    if (obj == enumC2975a3) {
                                        return enumC2975a3;
                                    }
                                    i15 = i12;
                                    i18 = i14;
                                    i17 = i33;
                                    jSONObject2 = jSONObject;
                                    i16 = i10;
                                    i19 = i32;
                                    str13 = optString;
                                    try {
                                    } catch (Exception unused3) {
                                        str9 = str19;
                                        str8 = str20;
                                        str12 = str21;
                                        c7047n = c7047n2;
                                        enumC2975a2 = enumC2975a3;
                                    }
                                    int i272 = i18;
                                    JSONObject jSONObject72 = new JSONObject((String) obj);
                                    i20 = i272;
                                    i21 = i17;
                                    i22 = i15;
                                    enumC2975a4 = enumC2975a3;
                                    linkedHashSet4 = new LinkedHashSet();
                                    jSONObject3 = jSONObject72;
                                    str14 = str10;
                                    AbstractC5444k.m9028h(jSONObject3, "data");
                                    AbstractC5444k.m9028h(str13, "id");
                                    String str2622 = "title";
                                    AbstractC5444k.m9028h(str6, "title");
                                    String str2722 = str6;
                                    AbstractC5444k.m9028h(str14, "artist");
                                    if (c7047n2.m12325e(str13)) {
                                    }
                                    c9321j3 = null;
                                    if (c9321j3 == null) {
                                        C9466z1 c9466z13 = C9466z1.f39967a;
                                        c9076j02 = c9076j03;
                                        c9076j02.f38044p = str16;
                                        c9076j02.f38045q = str14;
                                        c12505z = c12505z2;
                                        c9076j02.f38046r = c12505z;
                                        c9076j02.f38047s = linkedHashSet3;
                                        jSONObject2 = jSONObject4;
                                        c9076j02.f38048t = jSONObject2;
                                        jSONArray = jSONArray2;
                                        c9076j02.f38049u = jSONArray;
                                        c9076j02.f38050v = str13;
                                        c9076j02.f38051w = jSONObject10;
                                        c9076j02.f38052x = linkedHashSet4;
                                        c9076j02.f38053y = c9321j3;
                                        c9076j02.f38054z = i22;
                                        int i34 = i23;
                                        c9076j02.f38037A = i34;
                                        i31 = i21;
                                        c9076j02.f38038B = i31;
                                        int i35 = i20;
                                        c9076j02.f38039C = i35;
                                        int i36 = i19;
                                        c9076j02.f38040D = i36;
                                        c9076j02.f38043G = 3;
                                        str31 = str16;
                                        String str37 = str14;
                                        int i37 = i22;
                                        m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9339l1(c9321j3.f39272c, null), c9076j02);
                                        enumC2975a6 = enumC2975a4;
                                        if (m13216H == enumC2975a6) {
                                            return enumC2975a6;
                                        }
                                        Set set5 = linkedHashSet4;
                                        c9321j33 = c9321j3;
                                        i16 = i34;
                                        set3 = set5;
                                        i22 = i37;
                                        i20 = i35;
                                        i19 = i36;
                                        str14 = str37;
                                        if (!((Boolean) m13216H).booleanValue()) {
                                        }
                                    }
                                }
                            }
                            enumC2975a2 = enumC2975a;
                            i13 = i13;
                            length = i32;
                            linkedHashSet2 = linkedHashSet5;
                            str7 = str15;
                            i14++;
                            enumC2975a = enumC2975a2;
                            str21 = str12;
                            str22 = str11;
                            str19 = str9;
                            c7047n2 = c7047n;
                            str20 = str8;
                            if (i14 < length) {
                                String str38 = str7;
                                LinkedHashSet linkedHashSet7 = linkedHashSet2;
                                String str39 = str19;
                                String str40 = str20;
                                String str41 = str21;
                                C7047n c7047n3 = c7047n2;
                                String str42 = str22;
                                EnumC2975a enumC2975a7 = enumC2975a;
                                if (linkedHashSet7.size() == i13 || jSONArray.length() < 50 || i10 * 50 >= jSONObject.optInt("numFound", Integer.MAX_VALUE)) {
                                    return null;
                                }
                                i10++;
                                i11 = i12;
                                c9076j0 = c9076j02;
                                str5 = str6;
                                enumC2975a5 = enumC2975a7;
                                m19777d = c12505z;
                                str21 = str41;
                                linkedHashSet = linkedHashSet7;
                                str22 = str42;
                                str4 = str38;
                                str19 = str39;
                                c7047n2 = c7047n3;
                                str20 = str40;
                                C12504y m19791f22 = m19777d.m19791f();
                                LinkedHashSet linkedHashSet62 = linkedHashSet;
                                m19791f22.m19776c("page", String.valueOf(i10));
                                C12505z m19777d22 = m19791f22.m19777d();
                                C9466z1 c9466z14 = C9466z1.f39967a;
                                c9076j0.f38044p = str5;
                                c9076j0.f38045q = str4;
                                c9076j0.f38046r = m19777d;
                                c9076j0.f38047s = linkedHashSet62;
                                c9076j0.f38048t = null;
                                c9076j0.f38049u = null;
                                c9076j0.f38050v = null;
                                c9076j0.f38051w = null;
                                c9076j0.f38052x = null;
                                c9076j0.f38053y = null;
                                c9076j0.f38054z = i11;
                                c9076j0.f38037A = i10;
                                c9076j0.f38043G = 1;
                                m15721s = c9466z14.m15721s(m19777d22.f52740i, c9076j0);
                                if (m15721s != enumC2975a5) {
                                    return enumC2975a5;
                                }
                                str6 = str5;
                                i12 = i11;
                                C12505z c12505z7 = m19777d;
                                str7 = str4;
                                JSONObject jSONObject14 = new JSONObject((String) m15721s).getJSONObject("response");
                                JSONArray jSONArray6 = jSONObject14.getJSONArray("docs");
                                int size2 = linkedHashSet62.size();
                                jSONObject = jSONObject14;
                                length = jSONArray6.length();
                                i13 = size2;
                                enumC2975a = enumC2975a5;
                                jSONArray = jSONArray6;
                                c12505z = c12505z7;
                                c9076j02 = c9076j0;
                                linkedHashSet2 = linkedHashSet62;
                                i14 = 0;
                                if (i14 < length) {
                                }
                            }
                        }
                    }
                }
            }
        }
        c9076j0 = new C9076J0(this, abstractC3097c);
        Object obj22 = c9076j0.f38041E;
        EnumC2975a enumC2975a52 = EnumC2975a.f10724m;
        i9 = c9076j0.f38043G;
        String str192 = "metadata";
        String str202 = "..";
        String str212 = ".";
        C7047n c7047n22 = f38107c;
        String str222 = "identifier";
        C12505z c12505z32 = f38106b;
        if (i9 != 0) {
        }
    }
}

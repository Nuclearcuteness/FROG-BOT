package p320k5;

import android.content.Context;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.Serializable;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p020C2.C0444d;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p050F6.C1157z;
import p091K4.C2339Z2;
import p091K4.C2491k1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p384s.C10835o;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.F2 */
/* loaded from: classes3.dex */
public final class C9042F2 {

    /* renamed from: a */
    public static final C9042F2 f37831a = new C9042F2();

    /* renamed from: b */
    public static final C7047n f37832b = new C7047n("[A-Za-z0-9]+");

    /* renamed from: c */
    public static final List f37833c = AbstractC1148q.m2345h0("Tracks", "Albums", "Artists", "Playlists");

    /* renamed from: d */
    public static final List f37834d = AbstractC1147p.m2323i1(AbstractC1148q.m2345h0("Acoustic", "Alternative", "Ambient", "Blues", "Classical", "Country", "Dancehall", "Deep House", "Devotional", "Disco", "Downtempo", "Drum & Bass", "Dubstep", "Electro", "Electronic", "Experimental", "Folk", "Funk", "Future Bass", "Future House", "Glitch Hop", "Hardstyle", "Hip-Hop/Rap", "House", "Hyperpop", "Jazz", "Jersey Club", "Jungle", "Kids", "Latin", "Lo-Fi", "Metal", "Moombahton", "Podcasts", "Pop", "Progressive House", "Punk", "R&B/Soul", "Reggae", "Rock", "Soundtrack", "Spoken Word", "Tech House", "Techno", "Trance", "Trap", "Tropical House", "Vaporwave", "World", "Audiobooks", "Comedy"));

    /* renamed from: e */
    public static final Object f37835e = AbstractC1125G.m2226e0(new C0911j("Tracks", "tracks"), new C0911j("Albums", "albums"), new C0911j("Artists", "users"), new C0911j("Playlists", "playlists"));

    /* renamed from: f */
    public static final C10835o f37836f = new C10835o(45);

    /* renamed from: g */
    public static final ArrayList f37837g;

    /* renamed from: h */
    public static final C7047n f37838h;

    /* renamed from: i */
    public static final C7047n f37839i;

    /* renamed from: j */
    public static final C7047n f37840j;

    static {
        ArrayList arrayList = new ArrayList(12);
        for (int i8 = 0; i8 < 12; i8++) {
            arrayList.add(new C10725c());
        }
        f37837g = arrayList;
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f37838h = new C7047n("\\s*[\\[(]\\s*(?:feat(?:uring)?\\.?|ft\\.?)\\s+([^\\])]+)[\\])]\\s*$", enumC7048o);
        f37839i = new C7047n("\\s*(?:,|&|\\band\\b)\\s*", enumC7048o);
        f37840j = new C7047n("(?:\\s*[, &]+\\s*|\\s+and\\s*)$", enumC7048o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a1 -> B:10:0x00a9). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15144a(int i8, AbstractC3097c abstractC3097c, String str, String str2, String str3) {
        C9413t2 c9413t2;
        int i9;
        String str4;
        String str5;
        LinkedHashSet linkedHashSet;
        C9413t2 c9413t22;
        int i10;
        int i11;
        String str6;
        Object m15721s;
        C9321j3 m15154r;
        char c6 = 0;
        if (abstractC3097c instanceof C9413t2) {
            c9413t2 = (C9413t2) abstractC3097c;
            int i12 = c9413t2.f39756w;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c9413t2.f39756w = i12 - Integer.MIN_VALUE;
                Object obj = c9413t2.f39755v;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9413t2.f39756w;
                if (i9 == 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = c9413t2.f39754u;
                    int i14 = c9413t2.f39753t;
                    Set set = c9413t2.f39752s;
                    String str7 = c9413t2.f39751r;
                    String str8 = c9413t2.f39750q;
                    String str9 = c9413t2.f39749p;
                    AbstractC4759u.m7881Y(obj);
                    C9413t2 c9413t23 = c9413t2;
                    str6 = str9;
                    LinkedHashSet linkedHashSet2 = set;
                    String str10 = str7;
                    i10 = i13;
                    str4 = str8;
                    JSONArray jSONArray = new JSONObject((String) obj).getJSONArray("data");
                    int length = jSONArray.length();
                    boolean z8 = false;
                    for (int i15 = 0; i15 < length; i15++) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i15);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("id");
                            AbstractC5444k.m9027g(optString, "optString(...)");
                            if (!linkedHashSet2.add(optString)) {
                                continue;
                            } else {
                                if ((i14 <= 0 || Math.abs(optJSONObject.optInt("duration") - i14) <= Math.max(6, i14 / 40)) && (m15154r = m15154r(optJSONObject)) != null && m15153p(m15154r.f39270a, m15154r.f39271b, str4, str10)) {
                                    return m15154r;
                                }
                                z8 = true;
                            }
                        }
                    }
                    i10 += jSONArray.length();
                    if (jSONArray.length() != 50 && z8) {
                        i11 = i14;
                        str5 = str10;
                        c9413t22 = c9413t23;
                        linkedHashSet = linkedHashSet2;
                        c6 = 0;
                        C9466z1 c9466z1 = C9466z1.f39967a;
                        C0911j c0911j = new C0911j("query", str6);
                        C0911j c0911j2 = new C0911j("limit", "50");
                        C0911j c0911j3 = new C0911j("offset", String.valueOf(i10));
                        C0911j[] c0911jArr = new C0911j[3];
                        c0911jArr[c6] = c0911j;
                        c0911jArr[1] = c0911j2;
                        c0911jArr[2] = c0911j3;
                        String m15156u = m15156u("tracks/search", c0911jArr);
                        c9413t22.f39749p = str6;
                        c9413t22.f39750q = str4;
                        c9413t22.f39751r = str5;
                        c9413t22.f39752s = linkedHashSet;
                        c9413t22.f39753t = i11;
                        c9413t22.f39754u = i10;
                        c9413t22.f39756w = 1;
                        m15721s = c9466z1.m15721s(m15156u, c9413t22);
                        if (m15721s != enumC2975a) {
                            return enumC2975a;
                        }
                        String str11 = str5;
                        i14 = i11;
                        obj = m15721s;
                        linkedHashSet2 = linkedHashSet;
                        c9413t23 = c9413t22;
                        str10 = str11;
                        JSONArray jSONArray2 = new JSONObject((String) obj).getJSONArray("data");
                        int length2 = jSONArray2.length();
                        boolean z82 = false;
                        while (i15 < length2) {
                        }
                        i10 += jSONArray2.length();
                        return jSONArray2.length() != 50 ? null : null;
                    }
                }
                AbstractC4759u.m7881Y(obj);
                str4 = str2;
                str5 = str3;
                linkedHashSet = new LinkedHashSet();
                c9413t22 = c9413t2;
                i10 = 0;
                i11 = i8;
                str6 = str;
                C9466z1 c9466z12 = C9466z1.f39967a;
                C0911j c0911j4 = new C0911j("query", str6);
                C0911j c0911j22 = new C0911j("limit", "50");
                C0911j c0911j32 = new C0911j("offset", String.valueOf(i10));
                C0911j[] c0911jArr2 = new C0911j[3];
                c0911jArr2[c6] = c0911j4;
                c0911jArr2[1] = c0911j22;
                c0911jArr2[2] = c0911j32;
                String m15156u2 = m15156u("tracks/search", c0911jArr2);
                c9413t22.f39749p = str6;
                c9413t22.f39750q = str4;
                c9413t22.f39751r = str5;
                c9413t22.f39752s = linkedHashSet;
                c9413t22.f39753t = i11;
                c9413t22.f39754u = i10;
                c9413t22.f39756w = 1;
                m15721s = c9466z12.m15721s(m15156u2, c9413t22);
                if (m15721s != enumC2975a) {
                }
            }
        }
        c9413t2 = new C9413t2(abstractC3097c);
        Object obj2 = c9413t2.f39755v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9413t2.f39756w;
        if (i9 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x006f -> B:10:0x0071). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15145b(C9167T2 c9167t2, String str, String str2, AbstractC3097c abstractC3097c) {
        C9431v2 c9431v2;
        int i8;
        String str3;
        C5455v c5455v;
        C9431v2 c9431v22;
        C9167T2 c9167t22;
        String str4;
        Object m13216H;
        Object obj;
        if (abstractC3097c instanceof C9431v2) {
            c9431v2 = (C9431v2) abstractC3097c;
            int i9 = c9431v2.f39830u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9431v2.f39830u = i9 - Integer.MIN_VALUE;
                Object obj2 = c9431v2.f39829t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9431v2.f39830u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    str3 = str;
                    c5455v = new C5455v();
                    c9431v22 = c9431v2;
                    c9167t22 = c9167t2;
                    str4 = str2;
                    C9235a7 c9235a7 = C9235a7.f38924a;
                    String str5 = c9167t22.f38554a;
                    int i10 = c5455v.f22111m;
                    EnumC9062H4 enumC9062H4 = EnumC9062H4.f37943x;
                    c9431v22.f39825p = c9167t22;
                    c9431v22.f39826q = str3;
                    c9431v22.f39827r = str4;
                    c9431v22.f39828s = c5455v;
                    c9431v22.f39830u = 1;
                    m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9198W6(str5, null, str3, i10, enumC9062H4, null), c9431v22);
                    if (m13216H != enumC2975a) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C5455v c5455v2 = c9431v2.f39828s;
                    String str6 = c9431v2.f39827r;
                    String str7 = c9431v2.f39826q;
                    C9167T2 c9167t23 = c9431v2.f39825p;
                    AbstractC4759u.m7881Y(obj2);
                    c5455v = c5455v2;
                    str3 = str7;
                    c9431v22 = c9431v2;
                    str4 = str6;
                    C9158S2 c9158s2 = (C9158S2) obj2;
                    Iterator it = c9158s2.f38503a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = it.next();
                            C9141Q2 c9141q2 = (C9141Q2) obj;
                            if (!c9141q2.f38403d && !AbstractC7049p.m12354c1(c9141q2.f38404e) && m15153p(c9141q2.f38401b, c9141q2.f38402c, str3, str4)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    C9141Q2 c9141q22 = (C9141Q2) obj;
                    if (c9141q22 != null) {
                        Integer num = c9158s2.f38504b;
                        if (num != null) {
                            if (num.intValue() <= c5455v.f22111m) {
                                num = null;
                            }
                            if (num != null) {
                                c5455v.f22111m = num.intValue();
                                c9167t22 = c9167t23;
                                C9235a7 c9235a72 = C9235a7.f38924a;
                                String str52 = c9167t22.f38554a;
                                int i102 = c5455v.f22111m;
                                EnumC9062H4 enumC9062H42 = EnumC9062H4.f37943x;
                                c9431v22.f39825p = c9167t22;
                                c9431v22.f39826q = str3;
                                c9431v22.f39827r = str4;
                                c9431v22.f39828s = c5455v;
                                c9431v22.f39830u = 1;
                                m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9198W6(str52, null, str3, i102, enumC9062H42, null), c9431v22);
                                if (m13216H != enumC2975a) {
                                    return enumC2975a;
                                }
                                c9167t23 = c9167t22;
                                obj2 = m13216H;
                                C9158S2 c9158s22 = (C9158S2) obj2;
                                Iterator it2 = c9158s22.f38503a.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                    }
                                }
                                C9141Q2 c9141q222 = (C9141Q2) obj;
                                if (c9141q222 != null) {
                                    return new C9321j3(c9141q222.f38401b, c9141q222.f38402c, c9141q222.f38404e, c9141q222.f38405f, null, c9167t23.f38554a, null, null, 208);
                                }
                            }
                        }
                        return null;
                    }
                }
            }
        }
        c9431v2 = new C9431v2(abstractC3097c);
        Object obj22 = c9431v2.f39829t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9431v2.f39830u;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m15146c(String str, AbstractC3097c abstractC3097c) {
        C9006B2 c9006b2;
        int i8;
        JSONArray jSONArray;
        if (abstractC3097c instanceof C9006B2) {
            c9006b2 = (C9006B2) abstractC3097c;
            int i9 = c9006b2.f37703q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9006b2.f37703q = i9 - Integer.MIN_VALUE;
                Object obj = c9006b2.f37702p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9006b2.f37703q;
                C9042F2 c9042f2 = f37831a;
                InterfaceC2717d interfaceC2717d = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2491k1 c2491k1 = new C2491k1(str, interfaceC2717d, 9);
                    c9006b2.f37703q = 1;
                    obj = c9042f2.m15158f(c2491k1, c9006b2);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                jSONArray = (JSONArray) obj;
                if (jSONArray != null) {
                    return C1157z.f3959m;
                }
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                ArrayList arrayList = new ArrayList();
                C6433e it = m6345m0.iterator();
                while (it.f25940o) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
                    C9321j3 m15154r = optJSONObject != null ? m15154r(optJSONObject) : null;
                    if (m15154r != null) {
                        arrayList.add(m15154r);
                    }
                }
                return arrayList;
            }
        }
        c9006b2 = new C9006B2(abstractC3097c);
        Object obj2 = c9006b2.f37702p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9006b2.f37703q;
        C9042F2 c9042f22 = f37831a;
        InterfaceC2717d interfaceC2717d2 = null;
        if (i8 != 0) {
        }
        jSONArray = (JSONArray) obj2;
        if (jSONArray != null) {
        }
    }

    /* renamed from: d */
    public static String m15147d(JSONObject jSONObject, String str) {
        String str2;
        C12505z c12505z;
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            return "";
        }
        Iterator it = AbstractC1148q.m2345h0("480x480", "1000x1000", "150x150").iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            String optString = optJSONObject.optString((String) it.next());
            AbstractC5444k.m9027g(optString, "optString(...)");
            try {
                C12504y c12504y = new C12504y();
                c12504y.m19782i(null, optString);
                c12505z = c12504y.m19777d();
            } catch (IllegalArgumentException unused) {
                c12505z = null;
            }
            if (c12505z != null) {
                if (!c12505z.f52741j) {
                    c12505z = null;
                }
                if (c12505z != null) {
                    str2 = c12505z.f52740i;
                }
            }
        } while (str2 == null);
        return str2 == null ? "" : str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0084, code lost:
    
        if (r4 != null) goto L68;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006d  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9132P2 m15148h(JSONObject jSONObject, String str) {
        String str2;
        String optString;
        JSONObject optJSONObject;
        String optString2;
        String obj;
        int i8;
        AbstractC5444k.m9028h(str, "category");
        String optString3 = jSONObject.optString("id");
        if (!f37832b.m12325e(optString3)) {
            optString3 = null;
        }
        if (optString3 != null) {
            switch (str.hashCode()) {
                case -1781848920:
                    if (str.equals("Tracks")) {
                        str2 = "track";
                        JSONObject optJSONObject2 = jSONObject.optJSONObject("user");
                        optString = optJSONObject2 == null ? optJSONObject2.optString("name") : null;
                        if (optString == null) {
                            optString = "";
                        }
                        if (!str.equals("Tracks")) {
                            C9321j3 m15154r = m15154r(jSONObject);
                            if (m15154r != null) {
                                optString2 = m15154r.f39270a;
                                break;
                            }
                        } else if (str.equals("Artists")) {
                            if (!jSONObject.optBoolean("is_deactivated") && jSONObject.optBoolean("is_available", true) && jSONObject.optInt("track_count") > 0) {
                                optString2 = jSONObject.optString("name");
                                AbstractC5444k.m9025e(optString2);
                                obj = AbstractC7049p.m12333E1(optString2).toString();
                                if (obj.length() <= 0) {
                                    obj = null;
                                }
                                if (obj != null) {
                                    C9466z1 c9466z1 = C9466z1.f39967a;
                                    String m8444o = AbstractC5147m.m8444o("audius:", str2, ":", optString3);
                                    Locale locale = Locale.ROOT;
                                    AbstractC5444k.m9027g(locale, "ROOT");
                                    String upperCase = str2.toUpperCase(locale);
                                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                                    C9132P2 m15708h = C9466z1.m15708h(m8444o, obj, upperCase, optString, m15147d(jSONObject, str2.equals("artist") ? "profile_picture" : "artwork"), "", str, jSONObject.optInt("duration") / 60, jSONObject.optInt("track_count", 1), null, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
                                    String optString4 = jSONObject.optString("release_date");
                                    AbstractC5444k.m9027g(optString4, "optString(...)");
                                    Integer m12394L0 = AbstractC7056w.m12394L0(AbstractC7049p.m12332D1(4, optString4));
                                    int intValue = m12394L0 != null ? m12394L0.intValue() : 0;
                                    String str3 = str2.equals("album") ? "album" : "";
                                    if (str2.equals("track")) {
                                        int optInt = jSONObject.optInt("duration");
                                        i8 = optInt >= 0 ? optInt : 0;
                                    } else {
                                        i8 = 0;
                                    }
                                    return C9132P2.m15267a(m15708h, null, null, null, intValue, 0, null, null, null, null, null, null, null, i8, str3, null, 10485727);
                                }
                            }
                        } else if (!jSONObject.optBoolean("is_private") && !jSONObject.optBoolean("is_delete") && !jSONObject.optBoolean("is_stream_gated") && (((optJSONObject = jSONObject.optJSONObject("access")) == null || optJSONObject.optBoolean("stream", true)) && jSONObject.optBoolean("is_album") == str2.equals("album") && jSONObject.optInt("track_count") > 0)) {
                            optString2 = jSONObject.optString("playlist_name");
                            AbstractC5444k.m9025e(optString2);
                            obj = AbstractC7049p.m12333E1(optString2).toString();
                            if (obj.length() <= 0) {
                            }
                            if (obj != null) {
                            }
                        }
                    }
                    break;
                case 138139841:
                    if (str.equals("Playlists")) {
                        str2 = "playlist";
                        JSONObject optJSONObject22 = jSONObject.optJSONObject("user");
                        if (optJSONObject22 == null) {
                        }
                        if (optString == null) {
                        }
                        if (!str.equals("Tracks")) {
                        }
                    }
                    break;
                case 932291052:
                    if (str.equals("Artists")) {
                        str2 = "artist";
                        JSONObject optJSONObject222 = jSONObject.optJSONObject("user");
                        if (optJSONObject222 == null) {
                        }
                        if (optString == null) {
                        }
                        if (!str.equals("Tracks")) {
                        }
                    }
                    break;
                case 1963670532:
                    if (str.equals("Albums")) {
                        str2 = "album";
                        JSONObject optJSONObject2222 = jSONObject.optJSONObject("user");
                        if (optJSONObject2222 == null) {
                        }
                        if (optString == null) {
                        }
                        if (!str.equals("Tracks")) {
                        }
                    }
                    break;
            }
        }
        return null;
    }

    /* renamed from: i */
    public static C9330k2 m15149i(String str, String str2) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str2, "artist");
        C7045l m12323b = f37838h.m12323b(str, 0);
        if (m12323b == null) {
            return new C9330k2(str, str2, C1157z.f3959m);
        }
        CharSequence charSequence = (CharSequence) ((C1127I) m12323b.m12317a()).get(1);
        C7047n c7047n = f37839i;
        List m12328h = c7047n.m12328h(charSequence, 0);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12328h, 10));
        Iterator it = m12328h.iterator();
        while (it.hasNext()) {
            arrayList.add(m15150l((String) it.next()));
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
        List m12328h2 = c7047n.m12328h(str2, 0);
        if (!arrayList2.isEmpty() && m12328h2.size() > arrayList2.size()) {
            List m2327m1 = AbstractC1147p.m2327m1(arrayList2.size(), m12328h2);
            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2327m1, 10));
            Iterator it2 = m2327m1.iterator();
            while (it2.hasNext()) {
                arrayList3.add(m15150l((String) it2.next()));
            }
            if (arrayList3.equals(arrayList2)) {
                String substring = str2.substring(0, AbstractC7049p.m12356e1(0, 2, str2, (String) m12328h2.get(m12328h2.size() - arrayList2.size())));
                AbstractC5444k.m9027g(substring, "substring(...)");
                str2 = AbstractC7049p.m12335G1(f37840j.m12327g(substring, "")).toString();
            }
        }
        String substring2 = str.substring(0, m12323b.m12318b().f25935m);
        AbstractC5444k.m9027g(substring2, "substring(...)");
        return new C9330k2(AbstractC7049p.m12335G1(substring2).toString(), str2, arrayList2);
    }

    /* renamed from: l */
    public static String m15150l(String str) {
        AbstractC5444k.m9028h(str, "value");
        String normalize = Normalizer.normalize(str, Normalizer.Form.NFKC);
        AbstractC5444k.m9027g(normalize, "normalize(...)");
        Locale locale = Locale.ROOT;
        String m516q = AbstractC0203L.m516q(locale, "ROOT", normalize, locale, "toLowerCase(...)");
        Pattern compile = Pattern.compile("[^\\p{L}\\p{N}]+");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(m516q).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        return AbstractC7049p.m12333E1(replaceAll).toString();
    }

    /* renamed from: m */
    public static C9190V7 m15151m(JSONArray jSONArray, String str, int i8, boolean z8) {
        Integer num;
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, Math.min(jSONArray.length(), 18));
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (true) {
            num = null;
            r5 = null;
            C9132P2 c9132p2 = null;
            num = null;
            if (!it.f25940o) {
                break;
            }
            JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
            if (optJSONObject != null && (!z8 || (optJSONObject = optJSONObject.optJSONObject("user")) != null)) {
                c9132p2 = m15148h(optJSONObject, str);
            }
            if (c9132p2 != null) {
                arrayList.add(c9132p2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            if (hashSet.add(Integer.valueOf(((C9132P2) obj).f38350a))) {
                arrayList2.add(obj);
            }
        }
        boolean z9 = jSONArray.length() > 18;
        if (i8 == 1 && !z9) {
            num = Integer.valueOf(arrayList2.size());
        }
        return new C9190V7(arrayList2, i8, z9, num, z9);
    }

    /* renamed from: n */
    public static boolean m15152n(String str) {
        AbstractC5444k.m9028h(str, "value");
        C12505z c12505z = null;
        try {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, str);
            c12505z = c12504y.m19777d();
        } catch (IllegalArgumentException unused) {
        }
        if (c12505z != null) {
            String str2 = c12505z.f52735d;
            if ((AbstractC5444k.m9023c(str2, "dzcdn.net") || AbstractC7056w.m12383A0(str2, ".dzcdn.net", false) || AbstractC7056w.m12383A0(str2, ".deezer.com", false)) && (AbstractC7049p.m12340O0(str2, "preview", false) || AbstractC7049p.m12340O0(c12505z.m19787b(), "preview", true))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.util.List] */
    /* renamed from: p */
    public static boolean m15153p(String str, String str2, String str3, String str4) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str2, "artist");
        AbstractC5444k.m9028h(str3, "wantedTitle");
        AbstractC5444k.m9028h(str4, "wantedArtist");
        if (AbstractC7049p.m12354c1(str2) || AbstractC7049p.m12354c1(str4)) {
            return false;
        }
        if (AbstractC5444k.m9023c(m15150l(str), m15150l(str3)) && AbstractC5444k.m9023c(m15150l(str2), m15150l(str4))) {
            return true;
        }
        C9330k2 m15149i = m15149i(str, str2);
        C9330k2 m15149i2 = m15149i(str3, str4);
        if (!AbstractC5444k.m9023c(m15150l(m15149i.f39305a), m15150l(m15149i2.f39305a)) || !AbstractC5444k.m9023c(m15150l(m15149i.f39306b), m15150l(m15149i2.f39306b))) {
            return false;
        }
        ?? r22 = m15149i.f39307c;
        if (r22.isEmpty()) {
            return true;
        }
        ?? r3 = m15149i2.f39307c;
        return r3.isEmpty() || r22.equals(r3);
    }

    /* renamed from: r */
    public static C9321j3 m15154r(JSONObject jSONObject) {
        String optString = jSONObject.optString("id");
        if (!f37832b.m12325e(optString)) {
            optString = null;
        }
        if (optString != null) {
            String optString2 = jSONObject.optString("title");
            AbstractC5444k.m9027g(optString2, "optString(...)");
            String obj = AbstractC7049p.m12333E1(optString2).toString();
            String str = obj.length() > 0 ? obj : null;
            if (str != null) {
                JSONObject optJSONObject = jSONObject.optJSONObject("access");
                if (jSONObject.optBoolean("is_streamable")) {
                    if (jSONObject.optBoolean("is_available", true) && !jSONObject.optBoolean("is_stream_gated") && !jSONObject.optBoolean("is_delete") && !jSONObject.optBoolean("is_unlisted") && optJSONObject != null && optJSONObject.optBoolean("stream", false) && jSONObject.optInt("duration") > 0) {
                        boolean z8 = jSONObject.optBoolean("is_downloadable") && !jSONObject.optBoolean("is_download_gated") && optJSONObject.optBoolean("download");
                        JSONObject optJSONObject2 = jSONObject.optJSONObject("user");
                        String optString3 = optJSONObject2 != null ? optJSONObject2.optString("name") : null;
                        if (optString3 == null) {
                            optString3 = "";
                        }
                        return new C9321j3(str, optString3, m15156u(AbstractC5147m.m8443n("tracks/", optString, "/stream"), new C0911j[0]), m15147d(jSONObject, "artwork"), null, null, z8 ? m15156u(AbstractC5147m.m8443n("tracks/", optString, "/download"), new C0911j[0]) : null, null, 176);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: s */
    public static C9132P2 m15155s(C9321j3 c9321j3, boolean z8) {
        C12505z c12505z;
        AbstractC5444k.m9028h(c9321j3, "recording");
        String str = c9321j3.f39272c;
        AbstractC5444k.m9028h(str, "<this>");
        try {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, str);
            c12505z = c12504y.m19777d();
        } catch (IllegalArgumentException unused) {
            c12505z = null;
        }
        if (c12505z != null && c12505z.f52741j && AbstractC5444k.m9023c(c12505z.f52735d, "api.audius.co")) {
            ArrayList arrayList = c12505z.f52737f;
            if (arrayList.size() == 4 && AbstractC5444k.m9023c(arrayList.get(0), "v1") && AbstractC5444k.m9023c(arrayList.get(1), "tracks") && AbstractC5444k.m9023c(arrayList.get(3), "stream")) {
                if (f37832b.m12325e((CharSequence) arrayList.get(2))) {
                    String str2 = z8 ? "radio" : "track";
                    String str3 = c9321j3.f39270a;
                    if (z8) {
                        str3 = AbstractC5147m.m8442m(str3, " radio");
                    }
                    String str4 = str3;
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    return C9466z1.m15708h("audius:" + str2 + ":" + arrayList.get(2), str4, z8 ? "SONG RADIO" : "TRACK", c9321j3.f39271b, c9321j3.f39273d, "", z8 ? "Radio" : "Tracks", 0, 0, null, 896);
                }
            }
        }
        return null;
    }

    /* renamed from: u */
    public static String m15156u(String str, C0911j... c0911jArr) {
        String str2 = "https://api.audius.co/v1/" + str;
        AbstractC5444k.m9028h(str2, "<this>");
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, str2);
        C12504y m19791f = c12504y.m19777d().m19791f();
        m19791f.m19776c("app_name", "FrogMode");
        for (C0911j c0911j : c0911jArr) {
            m19791f.m19776c((String) c0911j.f3268m, (String) c0911j.f3269n);
        }
        return m19791f.m19777d().f52740i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d5 A[EDGE_INSN: B:25:0x00d5->B:26:0x00d5 BREAK  A[LOOP:0: B:11:0x00b5->B:23:0x00b5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15157e(C9132P2 c9132p2, boolean z8, int i8, InterfaceC2717d interfaceC2717d) {
        C9340l2 c9340l2;
        int i9;
        int i10;
        JSONArray jSONArray;
        C6433e it;
        if (interfaceC2717d instanceof C9340l2) {
            c9340l2 = (C9340l2) interfaceC2717d;
            int i11 = c9340l2.f39345u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9340l2.f39345u = i11 - Integer.MIN_VALUE;
                Object obj = c9340l2.f39343s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9340l2.f39345u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String m12363l1 = AbstractC7049p.m12363l1(c9132p2.f38365p, "audius:artist:");
                    if (!f37832b.m12325e(m12363l1) || i8 < 0) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String str = z8 ? "albums" : "tracks";
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    String m15156u = m15156u(AbstractC5147m.m8444o("users/", m12363l1, "/", str), new C0911j("offset", String.valueOf(i8)), new C0911j("limit", String.valueOf(26)));
                    c9340l2.f39340p = z8;
                    c9340l2.f39341q = i8;
                    c9340l2.f39342r = 25;
                    c9340l2.f39345u = 1;
                    Object m15721s = c9466z1.m15721s(m15156u, c9340l2);
                    if (m15721s == enumC2975a) {
                        return enumC2975a;
                    }
                    obj = m15721s;
                    i10 = 25;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c9340l2.f39342r;
                    i8 = c9340l2.f39341q;
                    z8 = c9340l2.f39340p;
                    AbstractC4759u.m7881Y(obj);
                }
                jSONArray = new JSONObject((String) obj).getJSONArray("data");
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, Math.min(i10, jSONArray.length()));
                ArrayList arrayList = new ArrayList();
                it = m6345m0.iterator();
                while (true) {
                    C9132P2 c9132p22 = null;
                    if (it.f25940o) {
                        break;
                    }
                    JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
                    if (optJSONObject != null) {
                        c9132p22 = m15148h(optJSONObject, z8 ? "Albums" : "Tracks");
                    }
                    if (c9132p22 != null) {
                        arrayList.add(c9132p22);
                    }
                }
                Integer num = new Integer(i8 + i10);
                if (jSONArray.length() <= i10) {
                    num = null;
                }
                return new C9264d6(num, null, arrayList);
            }
        }
        c9340l2 = new C9340l2(this, interfaceC2717d);
        Object obj2 = c9340l2.f39343s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9340l2.f39345u;
        if (i9 != 0) {
        }
        jSONArray = new JSONObject((String) obj2).getJSONArray("data");
        C6434f m6345m02 = AbstractC3487a.m6345m0(0, Math.min(i10, jSONArray.length()));
        ArrayList arrayList2 = new ArrayList();
        it = m6345m02.iterator();
        while (true) {
            C9132P2 c9132p222 = null;
            if (it.f25940o) {
            }
        }
        Integer num2 = new Integer(i8 + i10);
        if (jSONArray.length() <= i10) {
        }
        return new C9264d6(num2, null, arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15158f(InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C9350m2 c9350m2;
        int i8;
        try {
            if (abstractC3097c instanceof C9350m2) {
                c9350m2 = (C9350m2) abstractC3097c;
                int i9 = c9350m2.f39392r;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9350m2.f39392r = i9 - Integer.MIN_VALUE;
                    Object obj = c9350m2.f39390p;
                    Object obj2 = EnumC2975a.f10724m;
                    i8 = c9350m2.f39392r;
                    if (i8 == 0) {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    AbstractC4759u.m7881Y(obj);
                    c9350m2.f39392r = 1;
                    Object mo350c = interfaceC5042c.mo350c(c9350m2);
                    return mo350c == obj2 ? obj2 : mo350c;
                }
            }
            if (i8 == 0) {
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            return null;
        }
        c9350m2 = new C9350m2(this, abstractC3097c);
        Object obj3 = c9350m2.f39390p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9350m2.f39392r;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(8:(2:3|(12:5|6|7|(1:(2:10|(2:12|(2:14|(2:16|(9:18|19|20|21|22|23|24|25|26)(2:29|30))(10:31|32|33|34|35|36|23|24|25|26))(12:42|43|44|45|(2:48|46)|49|50|22|23|24|25|26))(10:51|52|53|54|55|56|23|24|25|26))(1:60))(5:114|(1:131)(1:118)|(3:120|(1:122)(2:125|(1:129))|123)|130|123)|61|62|63|(3:65|(1:67)(1:110)|(3:69|25|26))(1:111)|70|71|(6:73|(1:75)(1:90)|76|(3:78|(1:80)|81)(2:86|(1:88)(1:89))|82|(7:84|55|56|23|24|25|26))(3:91|92|(2:94|(10:96|45|(1:46)|49|50|22|23|24|25|26))(3:97|98|(2:100|(7:102|35|36|23|24|25|26))(4:103|(1:105)(1:109)|106|(7:108|21|22|23|24|25|26))))|85))|62|63|(0)(0)|70|71|(0)(0)|85)|133|6|7|(0)(0)|61|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x015b, code lost:
    
        if (r3.m17199d(r6) != r8) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0066, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02e3 A[Catch: all -> 0x0066, LOOP:0: B:46:0x02dd->B:48:0x02e3, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0066, blocks: (B:19:0x005b, B:21:0x03df, B:23:0x03ff, B:43:0x009d, B:45:0x02b7, B:46:0x02dd, B:48:0x02e3), top: B:7:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016f A[Catch: all -> 0x0197, TryCatch #1 {all -> 0x0197, blocks: (B:63:0x015f, B:65:0x016f, B:69:0x018d, B:70:0x019f, B:73:0x01ca, B:75:0x01d4, B:76:0x01e3, B:78:0x01e9, B:80:0x01f7, B:82:0x0211, B:86:0x0206, B:92:0x026a, B:94:0x0270, B:98:0x0315, B:100:0x031b, B:103:0x037e, B:106:0x038b), top: B:62:0x015f }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ca A[Catch: all -> 0x0197, TRY_ENTER, TryCatch #1 {all -> 0x0197, blocks: (B:63:0x015f, B:65:0x016f, B:69:0x018d, B:70:0x019f, B:73:0x01ca, B:75:0x01d4, B:76:0x01e3, B:78:0x01e9, B:80:0x01f7, B:82:0x0211, B:86:0x0206, B:92:0x026a, B:94:0x0270, B:98:0x0315, B:100:0x031b, B:103:0x037e, B:106:0x038b), top: B:62:0x015f }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v41, types: [q7.a] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15159g(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C9359n2 c9359n2;
        int i9;
        ?? r42;
        String obj;
        int i10;
        String str3;
        C9320j2 c9320j2;
        String str4;
        Object obj2;
        C10725c c10725c;
        int i11;
        C9310i2 c9310i2;
        String str5;
        C10835o c10835o;
        String str6;
        String str7;
        Object m15721s;
        String str8;
        Object obj3;
        C9320j2 c9320j22;
        long j8;
        Object m15721s2;
        InterfaceC10723a interfaceC10723a;
        long j9;
        C9320j2 c9320j23;
        String str9;
        Object m15721s3;
        Object obj4;
        String str10;
        String str11;
        Object m15721s4;
        InterfaceC10723a interfaceC10723a2;
        C9320j2 c9320j24;
        C9190V7 c9190v7;
        Map m2225d0;
        Object obj5;
        int i12 = i8;
        String str12 = str2;
        try {
            if (abstractC3097c instanceof C9359n2) {
                c9359n2 = (C9359n2) abstractC3097c;
                int i13 = c9359n2.f39473z;
                if ((i13 & Integer.MIN_VALUE) != 0) {
                    c9359n2.f39473z = i13 - Integer.MIN_VALUE;
                    Object obj6 = c9359n2.f39471x;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i9 = c9359n2.f39473z;
                    C10835o c10835o2 = f37836f;
                    List list = f37834d;
                    r42 = "Tracks";
                    if (i9 != 0) {
                        AbstractC4759u.m7881Y(obj6);
                        obj = AbstractC7049p.m12333E1(str).toString();
                        i10 = (AbstractC5444k.m9023c(str12, "New releases") || list.contains(str12)) ? 1 : 0;
                        if (i10 == 0) {
                            if (obj.length() > 0) {
                                str3 = "search";
                            } else if (AbstractC5444k.m9023c(str12, "Artists") || AbstractC5444k.m9023c(str12, "Tracks")) {
                                str3 = "tracks";
                            }
                            c9320j2 = new C9320j2(obj, i12, str3);
                            str4 = "Artists";
                            ArrayList arrayList = f37837g;
                            obj2 = "tracks";
                            InterfaceC10723a interfaceC10723a3 = (InterfaceC10723a) arrayList.get((c9320j2.hashCode() & Integer.MAX_VALUE) % arrayList.size());
                            c9359n2.f39463p = str12;
                            c9359n2.f39464q = obj;
                            c9359n2.f39465r = str3;
                            c9359n2.f39466s = c9320j2;
                            c9359n2.f39467t = interfaceC10723a3;
                            c9359n2.f39468u = i12;
                            c9359n2.f39469v = i10;
                            c9359n2.f39473z = 1;
                            c10725c = (C10725c) interfaceC10723a3;
                        }
                        str3 = str12;
                        c9320j2 = new C9320j2(obj, i12, str3);
                        str4 = "Artists";
                        ArrayList arrayList2 = f37837g;
                        obj2 = "tracks";
                        InterfaceC10723a interfaceC10723a32 = (InterfaceC10723a) arrayList2.get((c9320j2.hashCode() & Integer.MAX_VALUE) % arrayList2.size());
                        c9359n2.f39463p = str12;
                        c9359n2.f39464q = obj;
                        c9359n2.f39465r = str3;
                        c9359n2.f39466s = c9320j2;
                        c9359n2.f39467t = interfaceC10723a32;
                        c9359n2.f39468u = i12;
                        c9359n2.f39469v = i10;
                        c9359n2.f39473z = 1;
                        c10725c = (C10725c) interfaceC10723a32;
                    } else {
                        if (i9 != 1) {
                            if (i9 == 2) {
                                j8 = c9359n2.f39470w;
                                i12 = c9359n2.f39468u;
                                interfaceC10723a2 = (InterfaceC10723a) c9359n2.f39465r;
                                c9320j24 = (C9320j2) c9359n2.f39464q;
                                str8 = c9359n2.f39463p;
                                try {
                                    AbstractC4759u.m7881Y(obj6);
                                    c10835o = c10835o2;
                                    m15721s4 = obj6;
                                    JSONArray jSONArray = new JSONObject((String) m15721s4).getJSONArray("data");
                                    AbstractC5444k.m9025e(jSONArray);
                                    m2225d0 = AbstractC1125G.m2225d0(new C0911j(str8, m15151m(jSONArray, "Tracks", i12, false)));
                                    r42 = interfaceC10723a2;
                                    c10835o.m17403c(c9320j24, new C9310i2(j8, m2225d0));
                                    c9190v7 = (C9190V7) AbstractC1125G.m2222a0(str8, m2225d0);
                                    c10725c = r42;
                                    c10725c.m17201f(null);
                                    return c9190v7;
                                } catch (Throwable th) {
                                    th = th;
                                    r42 = interfaceC10723a2;
                                    ((C10725c) r42).m17201f(null);
                                    throw th;
                                }
                            }
                            if (i9 == 3) {
                                j8 = c9359n2.f39470w;
                                i12 = c9359n2.f39468u;
                                Object obj7 = (InterfaceC10723a) c9359n2.f39465r;
                                c9320j22 = (C9320j2) c9359n2.f39464q;
                                str8 = c9359n2.f39463p;
                                AbstractC4759u.m7881Y(obj6);
                                c10835o = c10835o2;
                                str9 = "data";
                                m15721s3 = obj6;
                                obj4 = obj7;
                                JSONObject jSONObject = new JSONObject((String) m15721s3).getJSONObject(str9);
                                ?? r72 = f37835e;
                                LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(r72.size()));
                                for (Object obj8 : r72.entrySet()) {
                                    Object key = ((Map.Entry) obj8).getKey();
                                    Map.Entry entry = (Map.Entry) obj8;
                                    String str13 = (String) entry.getKey();
                                    JSONArray jSONArray2 = jSONObject.getJSONArray((String) entry.getValue());
                                    AbstractC5444k.m9027g(jSONArray2, "getJSONArray(...)");
                                    linkedHashMap.put(key, m15151m(jSONArray2, str13, i12, false));
                                }
                                m2225d0 = linkedHashMap;
                                obj5 = obj4;
                                c9320j24 = c9320j22;
                                r42 = obj5;
                                c10835o.m17403c(c9320j24, new C9310i2(j8, m2225d0));
                                c9190v7 = (C9190V7) AbstractC1125G.m2222a0(str8, m2225d0);
                                c10725c = r42;
                                c10725c.m17201f(null);
                                return c9190v7;
                            }
                            if (i9 != 4) {
                                if (i9 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                j8 = c9359n2.f39470w;
                                i12 = c9359n2.f39468u;
                                Object obj9 = (InterfaceC10723a) c9359n2.f39465r;
                                c9320j22 = (C9320j2) c9359n2.f39464q;
                                str8 = c9359n2.f39463p;
                                AbstractC4759u.m7881Y(obj6);
                                c10835o = c10835o2;
                                str7 = "data";
                                m15721s = obj6;
                                obj3 = obj9;
                                JSONArray jSONArray3 = new JSONObject((String) m15721s).getJSONArray(str7);
                                AbstractC5444k.m9025e(jSONArray3);
                                m2225d0 = AbstractC1125G.m2225d0(new C0911j(str8, m15151m(jSONArray3, str8, i12, false)));
                                obj5 = obj3;
                                c9320j24 = c9320j22;
                                r42 = obj5;
                                c10835o.m17403c(c9320j24, new C9310i2(j8, m2225d0));
                                c9190v7 = (C9190V7) AbstractC1125G.m2222a0(str8, m2225d0);
                                c10725c = r42;
                                c10725c.m17201f(null);
                                return c9190v7;
                            }
                            j9 = c9359n2.f39470w;
                            i12 = c9359n2.f39468u;
                            interfaceC10723a = (InterfaceC10723a) c9359n2.f39465r;
                            c9320j23 = (C9320j2) c9359n2.f39464q;
                            str8 = c9359n2.f39463p;
                            try {
                                AbstractC4759u.m7881Y(obj6);
                                c10835o = c10835o2;
                                str6 = "data";
                                m15721s2 = obj6;
                                str4 = "Artists";
                                JSONArray jSONArray4 = new JSONObject((String) m15721s2).getJSONArray(str6);
                                AbstractC5444k.m9025e(jSONArray4);
                                String str14 = str4;
                                m2225d0 = AbstractC1125G.m2226e0(new C0911j("Tracks", m15151m(jSONArray4, "Tracks", i12, false)), new C0911j(str14, m15151m(jSONArray4, str14, i12, true)));
                                r42 = interfaceC10723a;
                                j8 = j9;
                                c9320j24 = c9320j23;
                                c10835o.m17403c(c9320j24, new C9310i2(j8, m2225d0));
                                c9190v7 = (C9190V7) AbstractC1125G.m2222a0(str8, m2225d0);
                                c10725c = r42;
                                c10725c.m17201f(null);
                                return c9190v7;
                            } catch (Throwable th2) {
                                th = th2;
                                r42 = interfaceC10723a;
                                ((C10725c) r42).m17201f(null);
                                throw th;
                            }
                        }
                        int i14 = c9359n2.f39469v;
                        int i15 = c9359n2.f39468u;
                        ?? r9 = c9359n2.f39467t;
                        C9320j2 c9320j25 = c9359n2.f39466s;
                        String str15 = (String) c9359n2.f39465r;
                        String str16 = (String) c9359n2.f39464q;
                        String str17 = c9359n2.f39463p;
                        AbstractC4759u.m7881Y(obj6);
                        str12 = str17;
                        i12 = i15;
                        c9320j2 = c9320j25;
                        str4 = "Artists";
                        c10725c = r9;
                        obj2 = "tracks";
                        obj = str16;
                        str3 = str15;
                        i10 = i14;
                    }
                    long nanoTime = System.nanoTime();
                    i11 = i10;
                    c9310i2 = (C9310i2) c10835o2.m17402b(c9320j2);
                    if (c9310i2 == null) {
                        str5 = str3;
                        c10835o = c10835o2;
                        C9310i2 c9310i22 = nanoTime - c9310i2.f39232a < TimeUnit.MINUTES.toNanos(5L) ? c9310i2 : null;
                        if (c9310i22 != null) {
                            c9190v7 = (C9190V7) AbstractC1125G.m2222a0(str12, c9310i22.f39233b);
                            c10725c.m17201f(null);
                            return c9190v7;
                        }
                    } else {
                        str5 = str3;
                        c10835o = c10835o2;
                    }
                    C0911j[] c0911jArr = {new C0911j("offset", String.valueOf((i12 - 1) * 18)), new C0911j("limit", "19")};
                    if (i11 == 0) {
                        ArrayList m2289w0 = AbstractC1145n.m2289w0(c0911jArr);
                        if (list.contains(str12)) {
                            str10 = "tracks/trending";
                            m2289w0.add(new C0911j("genre", str12));
                        } else {
                            str10 = "tracks/trending";
                        }
                        if (obj.length() > 0) {
                            m2289w0.add(new C0911j("query", obj));
                            if (AbstractC5444k.m9023c(str12, "New releases")) {
                                m2289w0.add(new C0911j("sort_method", "recent"));
                            }
                            str11 = "tracks/search";
                        } else {
                            str11 = AbstractC5444k.m9023c(str12, "New releases") ? "tracks/latest" : str10;
                        }
                        C9466z1 c9466z1 = C9466z1.f39967a;
                        C0911j[] c0911jArr2 = (C0911j[]) m2289w0.toArray(new C0911j[0]);
                        String m15156u = m15156u(str11, (C0911j[]) Arrays.copyOf(c0911jArr2, c0911jArr2.length));
                        c9359n2.f39463p = str12;
                        c9359n2.f39464q = c9320j2;
                        c9359n2.f39465r = c10725c;
                        c9359n2.f39466s = null;
                        c9359n2.f39467t = null;
                        c9359n2.f39468u = i12;
                        c9359n2.f39470w = nanoTime;
                        c9359n2.f39473z = 2;
                        m15721s4 = c9466z1.m15721s(m15156u, c9359n2);
                        if (m15721s4 != enumC2975a) {
                            str8 = str12;
                            interfaceC10723a2 = c10725c;
                            c9320j24 = c9320j2;
                            j8 = nanoTime;
                            JSONArray jSONArray5 = new JSONObject((String) m15721s4).getJSONArray("data");
                            AbstractC5444k.m9025e(jSONArray5);
                            m2225d0 = AbstractC1125G.m2225d0(new C0911j(str8, m15151m(jSONArray5, "Tracks", i12, false)));
                            r42 = interfaceC10723a2;
                            c10835o.m17403c(c9320j24, new C9310i2(j8, m2225d0));
                            c9190v7 = (C9190V7) AbstractC1125G.m2222a0(str8, m2225d0);
                            c10725c = r42;
                            c10725c.m17201f(null);
                            return c9190v7;
                        }
                    } else {
                        String str18 = str5;
                        if (AbstractC5444k.m9023c(str18, "search")) {
                            C9466z1 c9466z12 = C9466z1.f39967a;
                            C0444d c0444d = new C0444d(2);
                            ArrayList arrayList3 = c0444d.f1551n;
                            str9 = "data";
                            arrayList3.add(new C0911j("query", obj));
                            c0444d.m1052h(c0911jArr);
                            String m15156u2 = m15156u("search/full", (C0911j[]) arrayList3.toArray(new C0911j[arrayList3.size()]));
                            c9359n2.f39463p = str12;
                            c9359n2.f39464q = c9320j2;
                            c9359n2.f39465r = c10725c;
                            c9359n2.f39466s = null;
                            c9359n2.f39467t = null;
                            c9359n2.f39468u = i12;
                            c9359n2.f39470w = nanoTime;
                            c9359n2.f39473z = 3;
                            m15721s3 = c9466z12.m15721s(m15156u2, c9359n2);
                            if (m15721s3 != enumC2975a) {
                                str8 = str12;
                                obj4 = c10725c;
                                c9320j22 = c9320j2;
                                j8 = nanoTime;
                                JSONObject jSONObject2 = new JSONObject((String) m15721s3).getJSONObject(str9);
                                ?? r722 = f37835e;
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(r722.size()));
                                while (r7.hasNext()) {
                                }
                                m2225d0 = linkedHashMap2;
                                obj5 = obj4;
                                c9320j24 = c9320j22;
                                r42 = obj5;
                                c10835o.m17403c(c9320j24, new C9310i2(j8, m2225d0));
                                c9190v7 = (C9190V7) AbstractC1125G.m2222a0(str8, m2225d0);
                                c10725c = r42;
                                c10725c.m17201f(null);
                                return c9190v7;
                            }
                        } else {
                            str6 = "data";
                            if (AbstractC5444k.m9023c(str18, obj2)) {
                                C9466z1 c9466z13 = C9466z1.f39967a;
                                String m15156u3 = m15156u("tracks/trending", (C0911j[]) Arrays.copyOf(c0911jArr, 2));
                                c9359n2.f39463p = str12;
                                c9359n2.f39464q = c9320j2;
                                c9359n2.f39465r = c10725c;
                                c9359n2.f39466s = null;
                                c9359n2.f39467t = null;
                                c9359n2.f39468u = i12;
                                c9359n2.f39470w = nanoTime;
                                c9359n2.f39473z = 4;
                                m15721s2 = c9466z13.m15721s(m15156u3, c9359n2);
                                if (m15721s2 != enumC2975a) {
                                    str8 = str12;
                                    interfaceC10723a = c10725c;
                                    j9 = nanoTime;
                                    c9320j23 = c9320j2;
                                    JSONArray jSONArray42 = new JSONObject((String) m15721s2).getJSONArray(str6);
                                    AbstractC5444k.m9025e(jSONArray42);
                                    String str142 = str4;
                                    m2225d0 = AbstractC1125G.m2226e0(new C0911j("Tracks", m15151m(jSONArray42, "Tracks", i12, false)), new C0911j(str142, m15151m(jSONArray42, str142, i12, true)));
                                    r42 = interfaceC10723a;
                                    j8 = j9;
                                    c9320j24 = c9320j23;
                                    c10835o.m17403c(c9320j24, new C9310i2(j8, m2225d0));
                                    c9190v7 = (C9190V7) AbstractC1125G.m2222a0(str8, m2225d0);
                                    c10725c = r42;
                                    c10725c.m17201f(null);
                                    return c9190v7;
                                }
                            } else {
                                String str19 = AbstractC5444k.m9023c(str12, "Albums") ? "album" : "playlist";
                                C9466z1 c9466z14 = C9466z1.f39967a;
                                C0444d c0444d2 = new C0444d(3);
                                ArrayList arrayList4 = c0444d2.f1551n;
                                str7 = str6;
                                arrayList4.add(new C0911j("type", str19));
                                arrayList4.add(new C0911j("omit_tracks", "true"));
                                c0444d2.m1052h(c0911jArr);
                                String m15156u4 = m15156u("playlists/trending", (C0911j[]) arrayList4.toArray(new C0911j[arrayList4.size()]));
                                c9359n2.f39463p = str12;
                                c9359n2.f39464q = c9320j2;
                                c9359n2.f39465r = c10725c;
                                c9359n2.f39466s = null;
                                c9359n2.f39467t = null;
                                c9359n2.f39468u = i12;
                                c9359n2.f39470w = nanoTime;
                                c9359n2.f39473z = 5;
                                m15721s = c9466z14.m15721s(m15156u4, c9359n2);
                                if (m15721s != enumC2975a) {
                                    str8 = str12;
                                    obj3 = c10725c;
                                    c9320j22 = c9320j2;
                                    j8 = nanoTime;
                                    JSONArray jSONArray32 = new JSONObject((String) m15721s).getJSONArray(str7);
                                    AbstractC5444k.m9025e(jSONArray32);
                                    m2225d0 = AbstractC1125G.m2225d0(new C0911j(str8, m15151m(jSONArray32, str8, i12, false)));
                                    obj5 = obj3;
                                    c9320j24 = c9320j22;
                                    r42 = obj5;
                                    c10835o.m17403c(c9320j24, new C9310i2(j8, m2225d0));
                                    c9190v7 = (C9190V7) AbstractC1125G.m2222a0(str8, m2225d0);
                                    c10725c = r42;
                                    c10725c.m17201f(null);
                                    return c9190v7;
                                }
                            }
                        }
                    }
                    return enumC2975a;
                }
            }
            long nanoTime2 = System.nanoTime();
            i11 = i10;
            c9310i2 = (C9310i2) c10835o2.m17402b(c9320j2);
            if (c9310i2 == null) {
            }
            C0911j[] c0911jArr3 = {new C0911j("offset", String.valueOf((i12 - 1) * 18)), new C0911j("limit", "19")};
            if (i11 == 0) {
            }
            return enumC2975a;
        } catch (Throwable th3) {
            th = th3;
            r42 = c10725c;
            ((C10725c) r42).m17201f(null);
            throw th;
        }
        c9359n2 = new C9359n2(this, abstractC3097c);
        Object obj62 = c9359n2.f39471x;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9359n2.f39473z;
        C10835o c10835o22 = f37836f;
        List list2 = f37834d;
        r42 = "Tracks";
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15160j(Context context, String str, String str2, int i8, String str3, String str4, AbstractC3097c abstractC3097c) {
        C9368o2 c9368o2;
        int i9;
        String str5;
        String str6;
        String str7;
        String str8;
        Context context2;
        int i10;
        C9330k2 c9330k2;
        C9321j3 c9321j3;
        if (abstractC3097c instanceof C9368o2) {
            c9368o2 = (C9368o2) abstractC3097c;
            int i11 = c9368o2.f39524y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9368o2.f39524y = i11 - Integer.MIN_VALUE;
                Object obj = c9368o2.f39522w;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c9368o2.f39524y;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (AbstractC7049p.m12354c1(str) || AbstractC7049p.m12354c1(str2)) {
                        return null;
                    }
                    C9330k2 m15149i = m15149i(str, str2);
                    str5 = str;
                    str6 = str2;
                    InterfaceC5042c c2339z2 = new C2339Z2(context, str5, str6, i8, null, 1);
                    c9368o2.f39515p = context;
                    c9368o2.f39516q = str5;
                    c9368o2.f39517r = str6;
                    c9368o2.f39518s = str3;
                    c9368o2.f39519t = str4;
                    c9368o2.f39520u = m15149i;
                    c9368o2.f39521v = i8;
                    c9368o2.f39524y = 1;
                    Object m15158f = m15158f(c2339z2, c9368o2);
                    if (m15158f != obj2) {
                        str7 = str3;
                        str8 = str4;
                        context2 = context;
                        i10 = i8;
                        c9330k2 = m15149i;
                        obj = m15158f;
                    }
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                int i12 = c9368o2.f39521v;
                C9330k2 c9330k22 = c9368o2.f39520u;
                String str9 = c9368o2.f39519t;
                String str10 = c9368o2.f39518s;
                String str11 = c9368o2.f39517r;
                String str12 = c9368o2.f39516q;
                context2 = c9368o2.f39515p;
                AbstractC4759u.m7881Y(obj);
                str6 = str11;
                str5 = str12;
                c9330k2 = c9330k22;
                str8 = str9;
                str7 = str10;
                i10 = i12;
                c9321j3 = (C9321j3) obj;
                if (c9321j3 == null) {
                    return c9321j3;
                }
                C9235a7.f38924a.m15391d(context2);
                C9404s2 c9404s2 = new C9404s2(i10, str5, str6, context2, c9330k2, str8, str7, null);
                c9368o2.f39515p = null;
                c9368o2.f39516q = null;
                c9368o2.f39517r = null;
                c9368o2.f39518s = null;
                c9368o2.f39519t = null;
                c9368o2.f39520u = null;
                c9368o2.f39524y = 2;
                Object m13212D = AbstractC7635F.m13212D(c9404s2, c9368o2);
                return m13212D == obj2 ? obj2 : m13212D;
            }
        }
        c9368o2 = new C9368o2(this, abstractC3097c);
        Object obj3 = c9368o2.f39522w;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c9368o2.f39524y;
        if (i9 != 0) {
        }
        c9321j3 = (C9321j3) obj3;
        if (c9321j3 == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0131, code lost:
    
        if (r15 == r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x009d, code lost:
    
        if (r15 != r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e6, code lost:
    
        if (r15 == r0) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x013a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r12v0, types: [k5.F2] */
    /* JADX WARN: Type inference failed for: r13v10, types: [k5.j3] */
    /* JADX WARN: Type inference failed for: r15v17, types: [k5.j3] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15161k(Context context, C9132P2 c9132p2, AbstractC3097c abstractC3097c) {
        C9440w2 c9440w2;
        int i8;
        boolean m9023c;
        C9132P2 c9132p22;
        C9042F2 c9042f2;
        Object obj;
        if (abstractC3097c instanceof C9440w2) {
            c9440w2 = (C9440w2) abstractC3097c;
            int i9 = c9440w2.f39865u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9440w2.f39865u = i9 - Integer.MIN_VALUE;
                C9440w2 c9440w22 = c9440w2;
                Object obj2 = c9440w22.f39863s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9440w22.f39865u;
                C1157z c1157z = C1157z.f3959m;
                List list = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (AbstractC5444k.m9023c(c9132p2.f38354e, "TRACK")) {
                        C2491k1 c2491k1 = new C2491k1(c9132p2, r9, 8);
                        c9440w22.f39860p = context;
                        c9440w22.f39861q = c9132p2;
                        c9440w22.f39865u = 1;
                        obj2 = m15158f(c2491k1, c9440w22);
                        if (obj2 == enumC2975a) {
                        }
                        Context context2 = context;
                        C9132P2 c9132p23 = (C9132P2) obj2;
                        if (c9132p23 != null) {
                        }
                        String str = c9132p22.f38352c;
                        c9440w22.f39860p = c9132p22;
                        c9440w22.f39861q = null;
                        c9440w22.f39865u = 2;
                        obj2 = m15160j(context2, str, c9132p22.f38367r, c9132p22.f38371v, null, c9132p22.f38373x, c9440w22);
                    } else {
                        String str2 = c9132p2.f38354e;
                        if (AbstractC5444k.m9023c(str2, "ALBUM") || AbstractC5444k.m9023c(str2, "ARTIST")) {
                            m9023c = AbstractC5444k.m9023c(str2, "ARTIST");
                            String str3 = m9023c ? "Artists" : "Albums";
                            c9440w22.f39860p = c9132p2;
                            c9440w22.f39862r = m9023c;
                            c9440w22.f39865u = 3;
                            obj2 = m15159g(1, c9440w22, c9132p2.f38352c, str3);
                        }
                    }
                    return enumC2975a;
                }
                if (i8 == 1) {
                    c9132p2 = c9440w22.f39861q;
                    context = (Context) c9440w22.f39860p;
                    AbstractC4759u.m7881Y(obj2);
                    Context context22 = context;
                    C9132P2 c9132p232 = (C9132P2) obj2;
                    c9132p22 = c9132p232 != null ? c9132p2 : c9132p232;
                    String str4 = c9132p22.f38352c;
                    c9440w22.f39860p = c9132p22;
                    c9440w22.f39861q = null;
                    c9440w22.f39865u = 2;
                    obj2 = m15160j(context22, str4, c9132p22.f38367r, c9132p22.f38371v, null, c9132p22.f38373x, c9440w22);
                } else {
                    if (i8 == 2) {
                        c9132p22 = (C9132P2) c9440w22.f39860p;
                        AbstractC4759u.m7881Y(obj2);
                        ?? r15 = (C9321j3) obj2;
                        return AbstractC1148q.m2347j0(r15 != null ? r15.f39273d.length() == 0 ? C9321j3.m15535a(r15, c9132p22.f38361l) : r15 : null);
                    }
                    if (i8 == 3) {
                        m9023c = c9440w22.f39862r;
                        c9132p2 = (C9132P2) c9440w22.f39860p;
                        AbstractC4759u.m7881Y(obj2);
                        Iterator it = ((C9190V7) obj2).f38707a.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            c9042f2 = f37831a;
                            if (!hasNext) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            C9132P2 c9132p24 = (C9132P2) obj;
                            if (m9023c ? AbstractC5444k.m9023c(m15150l(c9132p24.f38352c), m15150l(c9132p2.f38352c)) : m15153p(c9132p24.f38352c, c9132p24.f38367r, c9132p2.f38352c, c9132p2.f38367r)) {
                                break;
                            }
                        }
                        C9132P2 c9132p25 = (C9132P2) obj;
                        if (c9132p25 != null) {
                            c9440w22.f39860p = null;
                            c9440w22.f39865u = 4;
                            obj2 = c9042f2.m15164t(c9132p25, c9440w22);
                        }
                        if (list == null) {
                        }
                    } else {
                        if (i8 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj2);
                        list = (List) obj2;
                        if (list == null) {
                            return list;
                        }
                    }
                }
                return c1157z;
            }
        }
        c9440w2 = new C9440w2(this, abstractC3097c);
        C9440w2 c9440w222 = c9440w2;
        Object obj22 = c9440w222.f39863s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9440w222.f39865u;
        C1157z c1157z2 = C1157z.f3959m;
        List list2 = null;
        if (i8 != 0) {
        }
        return c1157z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x004e, code lost:
    
        if (r8 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15162o(String str, AbstractC3097c abstractC3097c) {
        C9449x2 c9449x2;
        int i8;
        C9321j3 m15154r;
        if (abstractC3097c instanceof C9449x2) {
            c9449x2 = (C9449x2) abstractC3097c;
            int i9 = c9449x2.f39914r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9449x2.f39914r = i9 - Integer.MIN_VALUE;
                Object obj = c9449x2.f39912p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9449x2.f39914r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    String m15156u = m15156u(AbstractC5147m.m8427F("tracks/", str), new C0911j[0]);
                    c9449x2.f39914r = 1;
                    obj = c9466z1.m15721s(m15156u, c9449x2);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                JSONObject jSONObject = new JSONObject((String) obj).getJSONObject("data");
                AbstractC5444k.m9025e(jSONObject);
                m15154r = m15154r(jSONObject);
                if (m15154r != null) {
                    return C1157z.f3959m;
                }
                String optString = jSONObject.optString("genre");
                JSONObject optJSONObject = jSONObject.optJSONObject("user");
                String optString2 = optJSONObject != null ? optJSONObject.optString("id") : null;
                if (optString2 == null) {
                    optString2 = "";
                }
                C8997A2 c8997a2 = new C8997A2(optString, optString2, m15154r, null);
                c9449x2.f39914r = 2;
                Object m13212D = AbstractC7635F.m13212D(c8997a2, c9449x2);
                return m13212D == enumC2975a ? enumC2975a : m13212D;
            }
        }
        c9449x2 = new C9449x2(this, abstractC3097c);
        Object obj2 = c9449x2.f39912p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9449x2.f39914r;
        if (i8 != 0) {
        }
        JSONObject jSONObject2 = new JSONObject((String) obj2).getJSONObject("data");
        AbstractC5444k.m9025e(jSONObject2);
        m15154r = m15154r(jSONObject2);
        if (m15154r != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d2, code lost:
    
        if (r14 != r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d4, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x008c, code lost:
    
        if (r14 == r0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a9, code lost:
    
        if (r14 == r0) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15163q(Context context, C9137P7 c9137p7, AbstractC3097c abstractC3097c) {
        C9015C2 c9015c2;
        int i8;
        C9132P2 c9132p2;
        C9132P2 c9132p22;
        if (abstractC3097c instanceof C9015C2) {
            c9015c2 = (C9015C2) abstractC3097c;
            int i9 = c9015c2.f37744t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9015c2.f37744t = i9 - Integer.MIN_VALUE;
                C9015C2 c9015c22 = c9015c2;
                Object obj = c9015c22.f37742r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c9015c22.f37744t;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (AbstractC5444k.m9023c(c9137p7.f38384a.f38354e, "TRACK")) {
                        C9132P2 c9132p23 = c9137p7.f38384a;
                        if (m15153p(c9132p23.f38352c, c9132p23.f38367r, c9137p7.f38386c, c9137p7.f38387d)) {
                            InterfaceC5042c c9024d2 = new C9024D2(c9137p7, objArr2 == true ? 1 : 0, 0);
                            c9015c22.f37740p = context;
                            c9015c22.f37741q = c9137p7;
                            c9015c22.f37744t = 1;
                            obj = m15158f(c9024d2, c9015c22);
                        }
                    }
                    InterfaceC5042c c9024d22 = new C9024D2(c9137p7, objArr == true ? 1 : 0, 1);
                    c9015c22.f37740p = context;
                    c9015c22.f37741q = c9137p7;
                    c9015c22.f37744t = 2;
                    obj = m15158f(c9024d22, c9015c22);
                } else if (i8 == 1) {
                    c9137p7 = (C9137P7) c9015c22.f37741q;
                    context = (Context) c9015c22.f37740p;
                    AbstractC4759u.m7881Y(obj);
                    c9132p2 = (C9132P2) obj;
                    if (c9132p2 == null) {
                        c9132p2 = c9137p7.f38384a;
                    }
                } else {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c9132p22 = (C9132P2) c9015c22.f37741q;
                        c9137p7 = (C9137P7) c9015c22.f37740p;
                        AbstractC4759u.m7881Y(obj);
                        C9321j3 c9321j3 = (C9321j3) obj;
                        if (c9321j3 == null) {
                            return null;
                        }
                        if (!AbstractC7049p.m12354c1(c9321j3.f39273d)) {
                            return c9321j3;
                        }
                        String str = c9132p22 != null ? c9132p22.f38361l : null;
                        String str2 = str != null ? str : "";
                        if (AbstractC7049p.m12354c1(str2)) {
                            str2 = c9137p7.f38384a.f38361l;
                        }
                        return C9321j3.m15535a(c9321j3, str2);
                    }
                    c9137p7 = (C9137P7) c9015c22.f37741q;
                    context = (Context) c9015c22.f37740p;
                    AbstractC4759u.m7881Y(obj);
                    c9132p2 = (C9132P2) obj;
                }
                Context context2 = context;
                c9132p22 = c9132p2;
                String str3 = c9137p7.f38386c;
                int i10 = c9132p22 == null ? c9132p22.f38371v : 0;
                String str4 = c9132p22 == null ? c9132p22.f38373x : null;
                String str5 = str4 != null ? "" : str4;
                c9015c22.f37740p = c9137p7;
                c9015c22.f37741q = c9132p22;
                c9015c22.f37744t = 3;
                obj = m15160j(context2, str3, c9137p7.f38387d, i10, null, str5, c9015c22);
            }
        }
        c9015c2 = new C9015C2(this, abstractC3097c);
        C9015C2 c9015c222 = c9015c2;
        Object obj3 = c9015c222.f37742r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9015c222.f37744t;
        Object[] objArr3 = 0;
        Object[] objArr22 = 0;
        if (i8 != 0) {
        }
        Context context22 = context;
        c9132p22 = c9132p2;
        String str32 = c9137p7.f38386c;
        if (c9132p22 == null) {
        }
        if (c9132p22 == null) {
        }
        if (str4 != null) {
        }
        c9015c222.f37740p = c9137p7;
        c9015c222.f37741q = c9132p22;
        c9015c222.f37744t = 3;
        obj3 = m15160j(context22, str32, c9137p7.f38387d, i10, null, str5, c9015c222);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x01b7, code lost:
    
        if (r1 != r6) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b2, code lost:
    
        if (r1.equals("playlist") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0114, code lost:
    
        r1 = p320k5.C9466z1.f39967a;
        r2 = m15156u(p188W.AbstractC5147m.m8443n("playlists/", r7, "/tracks"), new p041E6.C0911j[0]);
        r5.f37794v = 3;
        r1 = r1.m15721s(r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0128, code lost:
    
        if (r1 != r6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0111, code lost:
    
        if (r1.equals("album") == false) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x01b7 -> B:13:0x01ba). Please report as a decompilation issue!!! */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15164t(C9132P2 c9132p2, AbstractC3097c abstractC3097c) {
        C9033E2 c9033e2;
        int i8;
        Set linkedHashSet;
        LinkedHashMap linkedHashMap;
        String str;
        int i9;
        C9042F2 c9042f2;
        int i10 = 2;
        if (abstractC3097c instanceof C9033E2) {
            c9033e2 = (C9033E2) abstractC3097c;
            int i11 = c9033e2.f37794v;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9033e2.f37794v = i11 - Integer.MIN_VALUE;
                Object obj = c9033e2.f37792t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9033e2.f37794v;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    List m12369r1 = AbstractC7049p.m12369r1(c9132p2.f38365p, new char[]{':'}, 0, 6);
                    if (m12369r1.size() != 3 || !AbstractC5444k.m9023c(AbstractC1147p.m2299K0(m12369r1), "audius") || !f37832b.m12325e((CharSequence) AbstractC1147p.m2307S0(m12369r1))) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String str2 = (String) AbstractC1147p.m2307S0(m12369r1);
                    String str3 = (String) m12369r1.get(1);
                    switch (str3.hashCode()) {
                        case -1409097913:
                            if (str3.equals("artist")) {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashSet = new LinkedHashSet();
                                linkedHashMap = linkedHashMap2;
                                str = str2;
                                i9 = 0;
                                C9466z1 c9466z1 = C9466z1.f39967a;
                                String m8443n = AbstractC5147m.m8443n("users/", str, "/tracks");
                                C0911j c0911j = new C0911j("limit", "50");
                                C0911j c0911j2 = new C0911j("offset", String.valueOf(i9));
                                C0911j[] c0911jArr = new C0911j[i10];
                                c0911jArr[0] = c0911j;
                                c0911jArr[1] = c0911j2;
                                String m15156u = m15156u(m8443n, c0911jArr);
                                c9033e2.f37788p = str;
                                c9033e2.f37789q = linkedHashMap;
                                c9033e2.f37790r = linkedHashSet;
                                c9033e2.f37791s = i9;
                                c9033e2.f37794v = 4;
                                obj = c9466z1.m15721s(m15156u, c9033e2);
                                break;
                            }
                            return C1157z.f3959m;
                        case 92896879:
                            break;
                        case 108270587:
                            if (str3.equals("radio")) {
                                c9033e2.f37794v = 2;
                                Object m15162o = m15162o(str2, c9033e2);
                                return m15162o == enumC2975a ? enumC2975a : m15162o;
                            }
                            return C1157z.f3959m;
                        case 110621003:
                            if (str3.equals("track")) {
                                C9466z1 c9466z12 = C9466z1.f39967a;
                                String m15156u2 = m15156u(AbstractC5147m.m8427F("tracks/", str2), new C0911j[0]);
                                c9033e2.f37788p = this;
                                c9033e2.f37794v = 1;
                                obj = c9466z12.m15721s(m15156u2, c9033e2);
                                if (obj != enumC2975a) {
                                    c9042f2 = this;
                                    JSONObject jSONObject = new JSONObject((String) obj).getJSONObject("data");
                                    AbstractC5444k.m9027g(jSONObject, "getJSONObject(...)");
                                    c9042f2.getClass();
                                    return AbstractC1148q.m2347j0(m15154r(jSONObject));
                                }
                            }
                            return C1157z.f3959m;
                        case 1879474642:
                            break;
                        default:
                            return C1157z.f3959m;
                    }
                } else {
                    if (i8 == 1) {
                        c9042f2 = (C9042F2) c9033e2.f37788p;
                        AbstractC4759u.m7881Y(obj);
                        JSONObject jSONObject2 = new JSONObject((String) obj).getJSONObject("data");
                        AbstractC5444k.m9027g(jSONObject2, "getJSONObject(...)");
                        c9042f2.getClass();
                        return AbstractC1148q.m2347j0(m15154r(jSONObject2));
                    }
                    if (i8 == 2) {
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    if (i8 == 3) {
                        AbstractC4759u.m7881Y(obj);
                        JSONArray jSONArray = new JSONObject((String) obj).getJSONArray("data");
                        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                        ArrayList arrayList = new ArrayList();
                        C6433e it = m6345m0.iterator();
                        while (it.f25940o) {
                            JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
                            C9321j3 m15154r = optJSONObject != null ? m15154r(optJSONObject) : null;
                            if (m15154r != null) {
                                arrayList.add(m15154r);
                            }
                        }
                        return arrayList;
                    }
                    if (i8 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i9 = c9033e2.f37791s;
                    linkedHashSet = c9033e2.f37790r;
                    linkedHashMap = c9033e2.f37789q;
                    str = (String) c9033e2.f37788p;
                    AbstractC4759u.m7881Y(obj);
                    JSONArray jSONArray2 = new JSONObject((String) obj).getJSONArray("data");
                    int length = jSONArray2.length();
                    boolean z8 = false;
                    for (int i12 = 0; i12 < length; i12++) {
                        JSONObject optJSONObject2 = jSONArray2.optJSONObject(i12);
                        if (optJSONObject2 != null) {
                            String optString = optJSONObject2.optString("id");
                            AbstractC5444k.m9027g(optString, "optString(...)");
                            if (linkedHashSet.add(optString)) {
                                z8 = true;
                            }
                            C9321j3 m15154r2 = m15154r(optJSONObject2);
                            if (m15154r2 != null) {
                                linkedHashMap.put(m15154r2.f39272c, m15154r2);
                            }
                        }
                    }
                    i9 += jSONArray2.length();
                    if (jSONArray2.length() != 50 || !z8) {
                        Collection values = linkedHashMap.values();
                        AbstractC5444k.m9027g(values, "<get-values>(...)");
                        return AbstractC1147p.m2332r1(values);
                    }
                    i10 = 2;
                    C9466z1 c9466z13 = C9466z1.f39967a;
                    String m8443n2 = AbstractC5147m.m8443n("users/", str, "/tracks");
                    C0911j c0911j3 = new C0911j("limit", "50");
                    C0911j c0911j22 = new C0911j("offset", String.valueOf(i9));
                    C0911j[] c0911jArr2 = new C0911j[i10];
                    c0911jArr2[0] = c0911j3;
                    c0911jArr2[1] = c0911j22;
                    String m15156u3 = m15156u(m8443n2, c0911jArr2);
                    c9033e2.f37788p = str;
                    c9033e2.f37789q = linkedHashMap;
                    c9033e2.f37790r = linkedHashSet;
                    c9033e2.f37791s = i9;
                    c9033e2.f37794v = 4;
                    obj = c9466z13.m15721s(m15156u3, c9033e2);
                }
            }
        }
        c9033e2 = new C9033E2(this, abstractC3097c);
        Object obj2 = c9033e2.f37792t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9033e2.f37794v;
        if (i8 != 0) {
        }
    }
}

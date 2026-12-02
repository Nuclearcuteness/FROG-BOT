package p320k5;

import android.os.SystemClock;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p384s.C10835o;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.i6 */
/* loaded from: classes3.dex */
public final class C9314i6 {

    /* renamed from: a */
    public static final C9314i6 f39245a = new C9314i6();

    /* renamed from: b */
    public static final Object f39246b = AbstractC1125G.m2226e0(new C0911j("Tracks", "track"), new C0911j("Artists", "artist"), new C0911j("Albums", "album"), new C0911j("Playlists", "playlist"));

    /* renamed from: c */
    public static final C10835o f39247c = new C10835o(16);

    /* renamed from: a */
    public static void m15525a(C9132P2 c9132p2, List list) {
        AbstractC5444k.m9028h(list, "releases");
        f39247c.m17403c(c9132p2.f38365p, new C9254c6(SystemClock.elapsedRealtime(), list));
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x00fc, code lost:
    
        if (r2.equals("artist") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e9, code lost:
    
        if (r2.equals("playlist") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ff, code lost:
    
        r5 = m15528f(r40, "picture");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0224  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9132P2 m15526c(JSONObject jSONObject, C9132P2 c9132p2) {
        Object obj;
        String str;
        String str2;
        String m15528f;
        int i8;
        String str3;
        String str4;
        String str5;
        C9132P2 c9132p22 = c9132p2;
        String optString = jSONObject.optString("type");
        Iterator it = f39246b.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC5444k.m9023c(((Map.Entry) obj).getValue(), optString)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null || (str = (String) entry.getKey()) == null) {
            return null;
        }
        long optLong = jSONObject.optLong("id");
        Long valueOf = Long.valueOf(optLong);
        if (optLong <= 0) {
            valueOf = null;
        }
        if (valueOf == null) {
            return null;
        }
        long longValue = valueOf.longValue();
        String optString2 = jSONObject.optString(AbstractC5444k.m9023c(optString, "artist") ? "name" : "title");
        AbstractC5444k.m9027g(optString2, "optString(...)");
        String obj2 = AbstractC7049p.m12333E1(optString2).toString();
        if (obj2.length() <= 0) {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("artist");
        String optString3 = optJSONObject != null ? optJSONObject.optString("name") : null;
        if (optString3 == null) {
            optString3 = "";
        }
        if (AbstractC7049p.m12354c1(optString3)) {
            if (AbstractC5444k.m9023c(optString, "artist")) {
                optString3 = obj2;
            } else {
                if (AbstractC5444k.m9023c(c9132p22 != null ? c9132p22.f38354e : null, "ARTIST")) {
                    optString3 = c9132p22.f38352c;
                } else {
                    optString3 = AbstractC5444k.m9023c(c9132p22 != null ? c9132p22.f38354e : null, "ALBUM") ? c9132p22.f38367r : "";
                }
            }
        }
        if (optString != null) {
            int hashCode = optString.hashCode();
            str2 = null;
            if (hashCode != -1409097913) {
                if (hashCode != 92896879) {
                    if (hashCode == 1879474642) {
                    }
                } else if (optString.equals("album")) {
                    m15528f = m15528f(jSONObject, "cover");
                }
            }
            if (AbstractC7049p.m12354c1(m15528f)) {
                m15528f = c9132p22 != null ? c9132p22.f38361l : str2;
                if (m15528f == null) {
                    m15528f = "";
                }
            }
            C9466z1 c9466z1 = C9466z1.f39967a;
            AbstractC5444k.m9025e(optString);
            Locale locale = Locale.ROOT;
            AbstractC5444k.m9027g(locale, "ROOT");
            String upperCase = optString.toUpperCase(locale);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            C9132P2 m15708h = C9466z1.m15708h("deezer:" + optString + ":" + longValue, obj2, upperCase, optString3, m15528f, "https://www.deezer.com/" + optString + "/" + longValue, str, jSONObject.optInt("duration") / 60, jSONObject.optInt("nb_tracks", 1), null, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
            if (optString.equals("track")) {
                i8 = 0;
            } else {
                int optInt = jSONObject.optInt("duration");
                if (optInt < 0) {
                    optInt = 0;
                }
                i8 = optInt;
            }
            if (optString.equals("track")) {
                str3 = "";
            } else {
                JSONObject optJSONObject2 = jSONObject.optJSONObject("album");
                String optString4 = optJSONObject2 != null ? optJSONObject2.optString("title") : str2;
                if (optString4 == null) {
                    optString4 = "";
                }
                if (AbstractC7049p.m12354c1(optString4)) {
                    if (c9132p22 != null) {
                        boolean m9023c = AbstractC5444k.m9023c(c9132p22.f38354e, "ALBUM");
                        C9132P2 c9132p23 = c9132p22;
                        if (!m9023c) {
                            c9132p23 = str2;
                        }
                        if (c9132p23 != 0) {
                            str5 = c9132p23.f38352c;
                            optString4 = str5 != null ? "" : str5;
                        }
                    }
                    str5 = str2;
                    if (str5 != null) {
                    }
                }
                str3 = optString4;
            }
            String optString5 = jSONObject.optString("release_date");
            AbstractC5444k.m9027g(optString5, "optString(...)");
            Integer m12394L0 = AbstractC7056w.m12394L0(AbstractC7049p.m12332D1(4, optString5));
            int intValue = m12394L0 == null ? m12394L0.intValue() : 0;
            if (optString.equals("album")) {
                str4 = "";
            } else {
                String optString6 = jSONObject.optString("record_type");
                AbstractC5444k.m9027g(optString6, "optString(...)");
                String lowerCase = optString6.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                str4 = lowerCase;
            }
            return C9132P2.m15267a(m15708h, null, null, null, intValue, 0, null, null, null, null, null, null, null, i8, str4, str3, 2097119);
        }
        str2 = null;
        m15528f = m15528f(jSONObject.optJSONObject("album"), "cover");
        if (AbstractC7049p.m12354c1(m15528f)) {
        }
        C9466z1 c9466z12 = C9466z1.f39967a;
        AbstractC5444k.m9025e(optString);
        Locale locale2 = Locale.ROOT;
        AbstractC5444k.m9027g(locale2, "ROOT");
        String upperCase2 = optString.toUpperCase(locale2);
        AbstractC5444k.m9027g(upperCase2, "toUpperCase(...)");
        C9132P2 m15708h2 = C9466z1.m15708h("deezer:" + optString + ":" + longValue, obj2, upperCase2, optString3, m15528f, "https://www.deezer.com/" + optString + "/" + longValue, str, jSONObject.optInt("duration") / 60, jSONObject.optInt("nb_tracks", 1), null, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
        if (optString.equals("track")) {
        }
        if (optString.equals("track")) {
        }
        String optString52 = jSONObject.optString("release_date");
        AbstractC5444k.m9027g(optString52, "optString(...)");
        Integer m12394L02 = AbstractC7056w.m12394L0(AbstractC7049p.m12332D1(4, optString52));
        if (m12394L02 == null) {
        }
        if (optString.equals("album")) {
        }
        return C9132P2.m15267a(m15708h2, null, null, null, intValue, 0, null, null, null, null, null, null, null, i8, str4, str3, 2097119);
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, java.util.Map] */
    /* renamed from: e */
    public static C0911j m15527e(C9132P2 c9132p2) {
        Long m12395M0;
        AbstractC5444k.m9028h(c9132p2, "item");
        String str = c9132p2.f38365p;
        if (!AbstractC7056w.m12391I0(str, "deezer:", false)) {
            return null;
        }
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{':'}, 0, 6);
        Locale locale = Locale.ROOT;
        AbstractC5444k.m9027g(locale, "ROOT");
        String lowerCase = c9132p2.f38354e.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String str2 = (String) AbstractC1147p.m2308T0(m12369r1);
        if (str2 == null || (m12395M0 = AbstractC7056w.m12395M0(str2)) == null || m12395M0.longValue() <= 0 || !f39246b.values().contains(lowerCase) || m12369r1.size() != 3 || !AbstractC7056w.m12384B0((String) m12369r1.get(1), lowerCase, true)) {
            return null;
        }
        return new C0911j(lowerCase, m12395M0);
    }

    /* renamed from: f */
    public static String m15528f(JSONObject jSONObject, String str) {
        String str2;
        C12505z c12505z;
        Iterator it = AbstractC1148q.m2345h0("big", "medium", "xl", "small").iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            if (jSONObject != null) {
                String optString = jSONObject.optString(str + "_" + str3);
                if (optString != null) {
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
                }
            }
        } while (str2 == null);
        return str2 == null ? "" : str2;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m15529h(C9314i6 c9314i6, String str, int i8, String str2, C9132P2 c9132p2, InterfaceC2717d interfaceC2717d, int i9) {
        if ((i9 & 4) != 0) {
            str2 = null;
        }
        if ((i9 & 8) != 0) {
            c9132p2 = null;
        }
        return c9314i6.m15532g(str, i8, str2, c9132p2, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0093, code lost:
    
        r0 = "tracks";
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15530b(C9132P2 c9132p2, boolean z8, int i8, InterfaceC2717d interfaceC2717d) {
        boolean m12391I0 = AbstractC7056w.m12391I0(c9132p2.f38365p, "ytmusic:", false);
        String str = c9132p2.f38365p;
        if (m12391I0) {
            C9390q6 c9390q6 = C9390q6.f39626a;
            String str2 = (AbstractC5444k.m9023c(c9132p2.f38354e, "ARTIST") && z8) ? "Albums" : "Tracks";
            return c9390q6.m15614g(AbstractC5147m.m8428G(str, "/", str2), new C9334k6(24, "browse", "browseId", AbstractC7049p.m12375x1(':', str, str), null, null), str2, c9132p2, i8, interfaceC2717d);
        }
        if (AbstractC7056w.m12391I0(str, "audius:artist:", false)) {
            return C9042F2.f37831a.m15157e(c9132p2, z8, i8, interfaceC2717d);
        }
        C0911j m15527e = m15527e(c9132p2);
        if (m15527e == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String str3 = (String) m15527e.f3268m;
        long longValue = ((Number) m15527e.f3269n).longValue();
        int hashCode = str3.hashCode();
        if (hashCode != -1409097913) {
            if (hashCode != 92896879) {
                throw new IllegalStateException("A track has no collection");
            }
            throw new IllegalStateException("A track has no collection");
            return m15529h(this, str3 + "/" + longValue + "/" + r0, i8, null, c9132p2, interfaceC2717d, 4);
        }
        if (str3.equals("artist")) {
            String str4 = z8 ? "albums" : "top";
            return m15529h(this, str3 + "/" + longValue + "/" + str4, i8, null, c9132p2, interfaceC2717d, 4);
        }
        throw new IllegalStateException("A track has no collection");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0062 -> B:10:0x0065). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15531d(String str, String str2, AbstractC3097c abstractC3097c) {
        C9274e6 c9274e6;
        int i8;
        String str3;
        C5455v c5455v;
        String str4;
        C9274e6 c9274e62;
        Object m15529h;
        Object obj;
        if (abstractC3097c instanceof C9274e6) {
            c9274e6 = (C9274e6) abstractC3097c;
            int i9 = c9274e6.f39099u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9274e6.f39099u = i9 - Integer.MIN_VALUE;
                Object obj2 = c9274e6.f39097s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9274e6.f39099u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    str3 = str;
                    c5455v = new C5455v();
                    str4 = str2;
                    c9274e62 = c9274e6;
                    int i10 = c5455v.f22111m;
                    String m8428G = AbstractC5147m.m8428G(str4, " ", str3);
                    c9274e62.f39094p = str3;
                    c9274e62.f39095q = str4;
                    c9274e62.f39096r = c5455v;
                    c9274e62.f39099u = 1;
                    m15529h = m15529h(this, "search/track", i10, m8428G, null, c9274e62, 8);
                    if (m15529h != enumC2975a) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5455v = c9274e6.f39096r;
                    String str5 = c9274e6.f39095q;
                    String str6 = c9274e6.f39094p;
                    AbstractC4759u.m7881Y(obj2);
                    c9274e62 = c9274e6;
                    String str7 = str5;
                    str3 = str6;
                    C9264d6 c9264d6 = (C9264d6) obj2;
                    Iterator it = c9264d6.f39046a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        C9132P2 c9132p2 = (C9132P2) obj;
                        C9042F2 c9042f2 = C9042F2.f37831a;
                        if (C9042F2.m15153p(c9132p2.f38352c, c9132p2.f38367r, str3, str7)) {
                            break;
                        }
                    }
                    C9132P2 c9132p22 = (C9132P2) obj;
                    if (c9132p22 != null) {
                        Integer num = c9264d6.f39047b;
                        if (num != null) {
                            if (num.intValue() <= c5455v.f22111m) {
                                num = null;
                            }
                            if (num != null) {
                                c5455v.f22111m = num.intValue();
                                str4 = str7;
                                int i102 = c5455v.f22111m;
                                String m8428G2 = AbstractC5147m.m8428G(str4, " ", str3);
                                c9274e62.f39094p = str3;
                                c9274e62.f39095q = str4;
                                c9274e62.f39096r = c5455v;
                                c9274e62.f39099u = 1;
                                m15529h = m15529h(this, "search/track", i102, m8428G2, null, c9274e62, 8);
                                if (m15529h != enumC2975a) {
                                    return enumC2975a;
                                }
                                str7 = str4;
                                obj2 = m15529h;
                                C9264d6 c9264d62 = (C9264d6) obj2;
                                Iterator it2 = c9264d62.f39046a.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                    }
                                }
                                C9132P2 c9132p222 = (C9132P2) obj;
                                if (c9132p222 != null) {
                                    return c9132p222;
                                }
                            }
                        }
                        return null;
                    }
                }
            }
        }
        c9274e6 = new C9274e6(this, abstractC3097c);
        Object obj22 = c9274e6.f39097s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9274e6.f39099u;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15532g(String str, int i8, String str2, C9132P2 c9132p2, InterfaceC2717d interfaceC2717d) {
        C9284f6 c9284f6;
        int i9;
        JSONArray jSONArray;
        C6433e it;
        Integer num;
        if (interfaceC2717d instanceof C9284f6) {
            c9284f6 = (C9284f6) interfaceC2717d;
            int i10 = c9284f6.f39140t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9284f6.f39140t = i10 - Integer.MIN_VALUE;
                Object obj = c9284f6.f39138r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9284f6.f39140t;
                Integer num2 = null;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str3 = "https://api.deezer.com/" + str;
                    AbstractC5444k.m9028h(str3, "<this>");
                    C12504y c12504y = new C12504y();
                    c12504y.m19782i(null, str3);
                    C12504y m19791f = c12504y.m19777d().m19791f();
                    m19791f.m19776c("limit", "25");
                    m19791f.m19776c("index", String.valueOf(i8));
                    if (str2 != null) {
                        m19791f.m19776c("q", str2);
                    }
                    C12505z m19777d = m19791f.m19777d();
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    c9284f6.f39137q = c9132p2;
                    c9284f6.f39136p = i8;
                    c9284f6.f39140t = 1;
                    obj = c9466z1.m15721s(m19777d.f52740i, c9284f6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c9284f6.f39136p;
                    c9132p2 = c9284f6.f39137q;
                    AbstractC4759u.m7881Y(obj);
                }
                JSONObject jSONObject = new JSONObject((String) obj);
                jSONArray = jSONObject.getJSONArray("data");
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                ArrayList arrayList = new ArrayList();
                it = m6345m0.iterator();
                while (it.f25940o) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
                    C9132P2 m15526c = optJSONObject != null ? m15526c(optJSONObject, c9132p2) : null;
                    if (m15526c != null) {
                        arrayList.add(m15526c);
                    }
                }
                num = new Integer(jSONObject.optInt("total", -1));
                if (num.intValue() < 0) {
                    num = null;
                }
                Integer num3 = new Integer(jSONArray.length() + i8);
                int intValue = num3.intValue();
                if (jSONArray.length() > 0) {
                    String optString = jSONObject.optString("next");
                    AbstractC5444k.m9027g(optString, "optString(...)");
                    if (!AbstractC7049p.m12354c1(optString) || (num != null && intValue < num.intValue())) {
                        num2 = num3;
                    }
                }
                return new C9264d6(num2, num, arrayList);
            }
        }
        c9284f6 = new C9284f6(this, interfaceC2717d);
        Object obj2 = c9284f6.f39138r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9284f6.f39140t;
        Integer num22 = null;
        if (i9 != 0) {
        }
        JSONObject jSONObject2 = new JSONObject((String) obj2);
        jSONArray = jSONObject2.getJSONArray("data");
        C6434f m6345m02 = AbstractC3487a.m6345m0(0, jSONArray.length());
        ArrayList arrayList2 = new ArrayList();
        it = m6345m02.iterator();
        while (it.f25940o) {
        }
        num = new Integer(jSONObject2.optInt("total", -1));
        if (num.intValue() < 0) {
        }
        Integer num32 = new Integer(jSONArray.length() + i8);
        int intValue2 = num32.intValue();
        if (jSONArray.length() > 0) {
        }
        return new C9264d6(num22, num, arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008f A[PHI: r9
      0x008f: PHI (r9v2 k5.P2) = (r9v0 k5.P2), (r9v0 k5.P2), (r9v0 k5.P2), (r9v5 k5.P2) binds: [B:18:0x003a, B:20:0x004f, B:22:0x0053, B:11:0x008c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15533i(C9132P2 c9132p2, AbstractC3097c abstractC3097c) {
        C9294g6 c9294g6;
        int i8;
        C9132P2 c9132p22;
        C9314i6 c9314i6;
        if (abstractC3097c instanceof C9294g6) {
            c9294g6 = (C9294g6) abstractC3097c;
            int i9 = c9294g6.f39191t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9294g6.f39191t = i9 - Integer.MIN_VALUE;
                Object obj = c9294g6.f39189r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9294g6.f39191t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0911j m15527e = m15527e(c9132p2);
                    if (m15527e != null) {
                        String str = (String) m15527e.f3268m;
                        long longValue = ((Number) m15527e.f3269n).longValue();
                        if (AbstractC5444k.m9023c(str, "track") && c9132p2.f38371v <= 0) {
                            c9294g6.f39187p = c9132p2;
                            c9294g6.f39188q = this;
                            c9294g6.f39191t = 1;
                            obj = C9466z1.f39967a.m15721s("https://api.deezer.com/" + str + "/" + longValue, c9294g6);
                            if (obj == enumC2975a) {
                                return enumC2975a;
                            }
                            c9132p22 = c9132p2;
                            c9314i6 = this;
                        }
                    }
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c9314i6 = c9294g6.f39188q;
                c9132p22 = c9294g6.f39187p;
                AbstractC4759u.m7881Y(obj);
                JSONObject jSONObject = new JSONObject((String) obj);
                c9314i6.getClass();
                c9132p2 = m15526c(jSONObject, null);
                return c9132p2 != null ? c9132p22 : c9132p2;
            }
        }
        c9294g6 = new C9294g6(this, abstractC3097c);
        Object obj2 = c9294g6.f39189r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9294g6.f39191t;
        if (i8 != 0) {
        }
        JSONObject jSONObject2 = new JSONObject((String) obj2);
        c9314i6.getClass();
        c9132p2 = m15526c(jSONObject2, null);
        if (c9132p2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, java.util.Map] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15534j(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C9304h6 c9304h6;
        int i9;
        if (abstractC3097c instanceof C9304h6) {
            c9304h6 = (C9304h6) abstractC3097c;
            int i10 = c9304h6.f39215s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9304h6.f39215s = i10 - Integer.MIN_VALUE;
                C9304h6 c9304h62 = c9304h6;
                Object obj = c9304h62.f39213q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9304h62.f39215s;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9304h62.f39212p = i8;
                    c9304h62.f39215s = 1;
                    obj = m15529h(this, AbstractC5147m.m8427F("search/", (String) AbstractC1125G.m2222a0(str2, f39246b)), (i8 - 1) * 25, str, null, c9304h62, 8);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c9304h62.f39212p;
                    AbstractC4759u.m7881Y(obj);
                }
                C9264d6 c9264d6 = (C9264d6) obj;
                return new C9190V7(c9264d6.f39046a, i8, c9264d6.f39047b == null, c9264d6.f39048c, 16);
            }
        }
        c9304h6 = new C9304h6(this, abstractC3097c);
        C9304h6 c9304h622 = c9304h6;
        Object obj2 = c9304h622.f39213q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9304h622.f39215s;
        if (i9 != 0) {
        }
        C9264d6 c9264d62 = (C9264d6) obj2;
        return new C9190V7(c9264d62.f39046a, i8, c9264d62.f39047b == null, c9264d62.f39048c, 16);
    }
}

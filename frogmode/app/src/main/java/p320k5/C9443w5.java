package p320k5;

import android.os.SystemClock;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p013B4.C0340b;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p050F6.C1157z;
import p059G6.C1329g;
import p068H7.C1497g;
import p091K4.C2081G3;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p159S4.AbstractC4069E1;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p213Y6.AbstractC5779a;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p259d7.C6898i;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p304j$.time.LocalDate;
import p304j$.time.YearMonth;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;
import p329l5.C9602B4;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p384s.C10835o;
import p442z0.AbstractC12295c;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.w5 */
/* loaded from: classes3.dex */
public final class C9443w5 {

    /* renamed from: a */
    public static final C9443w5 f39873a = new C9443w5();

    /* renamed from: b */
    public static final ConcurrentHashMap f39874b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f39875c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final C10835o f39876d = new C10835o(180);

    /* renamed from: e */
    public static final C10835o f39877e = new C10835o(120);

    /* renamed from: f */
    public static final C10835o f39878f = new C10835o(128);

    /* renamed from: g */
    public static final C10835o f39879g = new C10835o(32);

    /* renamed from: h */
    public static final C10835o f39880h = new C10835o(24);

    /* renamed from: i */
    public static final InterfaceC10723a[] f39881i;

    /* renamed from: j */
    public static final C7047n f39882j;

    /* renamed from: k */
    public static final Object f39883k;

    /* renamed from: l */
    public static final Object f39884l;

    static {
        InterfaceC10723a[] interfaceC10723aArr = new InterfaceC10723a[32];
        for (int i8 = 0; i8 < 32; i8++) {
            interfaceC10723aArr[i8] = new C10725c();
        }
        f39881i = interfaceC10723aArr;
        f39882j = new C7047n("tt[0-9]{5,10}");
        f39883k = AbstractC1125G.m2226e0(new C0911j(28, "Action"), new C0911j(12, "Adventure"), new C0911j(16, "Animation"), new C0911j(35, "Comedy"), new C0911j(80, "Crime"), new C0911j(99, "Documentary"), new C0911j(18, "Drama"), new C0911j(10751, "Family"), new C0911j(14, "Fantasy"), new C0911j(36, "History"), new C0911j(27, "Horror"), new C0911j(10402, "Music"), new C0911j(9648, "Mystery"), new C0911j(10749, "Romance"), new C0911j(878, "Science Fiction"), new C0911j(10770, "TV Movie"), new C0911j(53, "Thriller"), new C0911j(10752, "War"), new C0911j(37, "Western"));
        f39884l = AbstractC1125G.m2226e0(new C0911j(10759, "Action & Adventure"), new C0911j(16, "Animation"), new C0911j(35, "Comedy"), new C0911j(80, "Crime"), new C0911j(99, "Documentary"), new C0911j(18, "Drama"), new C0911j(10751, "Family"), new C0911j(10762, "Kids"), new C0911j(9648, "Mystery"), new C0911j(10763, "News"), new C0911j(10764, "Reality"), new C0911j(10765, "Sci-Fi & Fantasy"), new C0911j(10766, "Soap"), new C0911j(10767, "Talk"), new C0911j(10768, "War & Politics"), new C0911j(37, "Western"));
    }

    /* renamed from: a */
    public static InterfaceC10723a m15661a(C9124O3 c9124o3, Object obj) {
        return (InterfaceC10723a) c9124o3.mo350c(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.Map] */
    /* renamed from: b */
    public static C9132P2 m15662b(JSONObject jSONObject, EnumC9062H4 enumC9062H4, int i8) {
        ArrayList arrayList;
        Object m7903z;
        int optInt;
        int i9;
        Object obj;
        LocalDate localDate;
        boolean z8;
        LocalDate localDate2;
        EnumC9146Q7 m15194y;
        int i10;
        LocalDate localDate3;
        boolean z9 = enumC9062H4 == EnumC9062H4.f37940u;
        int i11 = jSONObject.getInt("id");
        String optString = jSONObject.optString(z9 ? "name" : "title");
        if (AbstractC7049p.m12354c1(optString)) {
            optString = jSONObject.optString(z9 ? "original_name" : "original_title");
        }
        String str = optString;
        if (jSONObject.has("genres")) {
            List m15670q = m15670q(jSONObject.optJSONArray("genres"));
            arrayList = new ArrayList();
            Iterator it = m15670q.iterator();
            while (it.hasNext()) {
                String optString2 = ((JSONObject) it.next()).optString("name");
                if (AbstractC7049p.m12354c1(optString2)) {
                    optString2 = null;
                }
                if (optString2 != null) {
                    arrayList.add(optString2);
                }
            }
        } else {
            List m15668o = m15668o(jSONObject.optJSONArray("genre_ids"));
            arrayList = new ArrayList();
            Iterator it2 = m15668o.iterator();
            while (it2.hasNext()) {
                String str2 = (String) (enumC9062H4 == EnumC9062H4.f37939t ? f39883k : f39884l).get(Integer.valueOf(((Number) it2.next()).intValue()));
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        String optString3 = jSONObject.optString(z9 ? "first_air_date" : "release_date");
        try {
            m7903z = Integer.valueOf(LocalDate.parse(optString3).getYear());
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = 0;
        }
        int intValue = ((Number) m7903z).intValue();
        List m15668o2 = m15668o(jSONObject.optJSONArray("episode_run_time"));
        if (z9) {
            Integer num = (Integer) AbstractC1147p.m2301M0(m15668o2);
            optInt = num != null ? num.intValue() : 45;
        } else {
            optInt = jSONObject.optInt("runtime", 0);
        }
        String optString4 = jSONObject.optString("status");
        AbstractC5444k.m9025e(optString3);
        AbstractC5444k.m9025e(optString4);
        LocalDate m15191v = AbstractC9053G4.m15191v(optString3);
        LocalDate now = LocalDate.now();
        if (enumC9062H4 == EnumC9062H4.f37940u) {
            JSONObject optJSONObject = jSONObject.optJSONObject("last_episode_to_air");
            if (optJSONObject != null) {
                if (optJSONObject.optInt("season_number") < 1) {
                    optJSONObject = null;
                }
                if (optJSONObject != null) {
                    String optString5 = optJSONObject.optString("air_date");
                    AbstractC5444k.m9027g(optString5, "optString(...)");
                    localDate3 = AbstractC9053G4.m15191v(optString5);
                    AbstractC5444k.m9025e(now);
                    m15194y = AbstractC9053G4.m15194y(m15191v, optString4, now, m15191v, localDate3);
                    i9 = optInt;
                    z8 = z9;
                }
            }
            localDate3 = null;
            AbstractC5444k.m9025e(now);
            m15194y = AbstractC9053G4.m15194y(m15191v, optString4, now, m15191v, localDate3);
            i9 = optInt;
            z8 = z9;
        } else {
            JSONObject optJSONObject2 = jSONObject.optJSONObject("release_dates");
            List m15670q2 = m15670q(optJSONObject2 != null ? optJSONObject2.optJSONArray("results") : null);
            String country = Locale.getDefault().getCountry();
            if (AbstractC7049p.m12354c1(country)) {
                country = "US";
            }
            Iterator it3 = m15670q2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    i9 = optInt;
                    obj = null;
                    break;
                }
                obj = it3.next();
                i9 = optInt;
                if (AbstractC5444k.m9023c(((JSONObject) obj).optString("iso_3166_1"), country)) {
                    break;
                }
                optInt = i9;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            List<JSONObject> m15670q3 = m15670q(jSONObject2 != null ? jSONObject2.optJSONArray("release_dates") : null);
            ArrayList arrayList3 = new ArrayList();
            for (JSONObject jSONObject3 : m15670q3) {
                String optString6 = jSONObject3.optString("release_date");
                AbstractC5444k.m9027g(optString6, "optString(...)");
                LocalDate m15191v2 = AbstractC9053G4.m15191v(optString6);
                C0911j c0911j = m15191v2 != null ? new C0911j(Integer.valueOf(jSONObject3.optInt("type")), m15191v2) : null;
                if (c0911j != null) {
                    arrayList3.add(c0911j);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList3.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj2 = arrayList3.get(i12);
                i12++;
                int i13 = size;
                if (((Number) ((C0911j) obj2).f3268m).intValue() == 3) {
                    arrayList4.add(obj2);
                }
                size = i13;
            }
            Iterator it4 = arrayList4.iterator();
            if (it4.hasNext()) {
                localDate = (LocalDate) ((C0911j) it4.next()).f3269n;
                while (it4.hasNext()) {
                    LocalDate localDate4 = (LocalDate) ((C0911j) it4.next()).f3269n;
                    if (localDate.compareTo((ChronoLocalDate) localDate4) > 0) {
                        localDate = localDate4;
                    }
                }
            } else {
                localDate = null;
            }
            if (localDate == null) {
                localDate = m15191v;
            }
            ArrayList arrayList5 = new ArrayList();
            int size2 = arrayList3.size();
            int i14 = 0;
            while (i14 < size2) {
                Object obj3 = arrayList3.get(i14);
                i14++;
                ArrayList arrayList6 = arrayList3;
                C0911j c0911j2 = (C0911j) obj3;
                boolean z10 = z9;
                int i15 = size2;
                if (((Number) c0911j2.f3268m).intValue() == 2 || ((Number) c0911j2.f3268m).intValue() == 4) {
                    arrayList5.add(obj3);
                }
                arrayList3 = arrayList6;
                z9 = z10;
                size2 = i15;
            }
            z8 = z9;
            Iterator it5 = arrayList5.iterator();
            if (it5.hasNext()) {
                LocalDate localDate5 = (LocalDate) ((C0911j) it5.next()).f3269n;
                loop5: while (true) {
                    localDate2 = localDate5;
                    while (it5.hasNext()) {
                        localDate5 = (LocalDate) ((C0911j) it5.next()).f3269n;
                        if (localDate2.compareTo((ChronoLocalDate) localDate5) > 0) {
                            break;
                        }
                    }
                }
            } else {
                localDate2 = null;
            }
            AbstractC5444k.m9025e(now);
            m15194y = AbstractC9053G4.m15194y(m15191v, optString4, now, localDate, localDate2);
        }
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        int i16 = enumC9062H4.f37946m;
        int i17 = (10000000 * i16) + i11;
        AbstractC5444k.m9025e(str);
        String str3 = (String) AbstractC1147p.m2301M0(arrayList2);
        if (str3 == null) {
            str3 = z8 ? "TV" : "Movie";
        }
        String str4 = str3;
        String str5 = z8 ? "TV SERIES" : "MOVIE";
        int m6301E = AbstractC3487a.m6301E(AbstractC5779a.m9569L(jSONObject.optDouble("vote_average", 0.0d) * 10.0d), 0, 100);
        if (z8) {
            int optInt2 = jSONObject.optInt("number_of_episodes", 1);
            if (optInt2 < 1) {
                optInt2 = 1;
            }
            i10 = optInt2;
        } else {
            i10 = 1;
        }
        int i18 = i9 < 0 ? 0 : i9;
        boolean z11 = optString4.equalsIgnoreCase("Ended") || optString4.equalsIgnoreCase("Released") || optString4.equalsIgnoreCase("Canceled");
        int m15186q = AbstractC9053G4.m15186q(i11, i16);
        String optString7 = jSONObject.optString("poster_path");
        AbstractC5444k.m9027g(optString7, "optString(...)");
        String m15667n = m15667n(optString7);
        String optString8 = jSONObject.optString("backdrop_path");
        AbstractC5444k.m9027g(optString8, "optString(...)");
        String m15663c = m15663c(optString8);
        String optString9 = jSONObject.optString("overview");
        AbstractC5444k.m9027g(optString9, "optString(...)");
        boolean z12 = m15194y == EnumC9146Q7.f38437n;
        boolean z13 = m15194y == EnumC9146Q7.f38438o;
        String optString10 = jSONObject.optString("original_language");
        AbstractC5444k.m9027g(optString10, "optString(...)");
        return new C9132P2(i17, i8, str, str4, str5, intValue, m6301E, i10, i18, z11, m15186q, m15667n, m15663c, optString9, arrayList2, null, null, null, z12, z13, optString10, 14909440);
    }

    /* renamed from: c */
    public static String m15663c(String str) {
        String str2 = null;
        if (!AbstractC7049p.m12371t1(str, '/')) {
            str = null;
        }
        if (str != null) {
            str2 = "https://image.tmdb.org/t/p/w1280" + ((Object) str);
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: f */
    public static ArrayList m15664f(JSONObject jSONObject, EnumC9062H4 enumC9062H4, int i8) {
        Object m7903z;
        JSONArray optJSONArray = jSONObject.optJSONArray("results");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        List m15670q = m15670q(optJSONArray);
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        int i10 = 0;
        for (Object obj : m15670q) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            try {
                m7903z = m15662b((JSONObject) obj, enumC9062H4, ((i8 - 1) * 20) + i10 + 1);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            C9132P2 c9132p2 = (C9132P2) (m7903z instanceof C0913l ? null : m7903z);
            if (c9132p2 != null) {
                arrayList.add(c9132p2);
            }
            i10 = i11;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            if (!AbstractC7049p.m12354c1(((C9132P2) obj2).f38352c)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* renamed from: g */
    public static C0911j m15665g(int i8) {
        if (i8 < 10000) {
            if (i8 < 1) {
                i8 = 1;
            }
            return new C0911j(1, Integer.valueOf(i8));
        }
        int i9 = i8 / 10000;
        if (i9 < 1) {
            i9 = 1;
        }
        int i10 = i8 % 10000;
        return new C0911j(Integer.valueOf(i9), Integer.valueOf(i10 >= 1 ? i10 : 1));
    }

    /* renamed from: i */
    public static int m15666i(int i8, int i9) {
        if (i8 < 1) {
            i8 = 1;
        }
        int i10 = i8 * 10000;
        if (i9 < 1) {
            i9 = 1;
        }
        return i10 + i9;
    }

    /* renamed from: n */
    public static String m15667n(String str) {
        String str2 = null;
        if (!AbstractC7049p.m12371t1(str, '/')) {
            str = null;
        }
        if (str != null) {
            str2 = "https://image.tmdb.org/t/p/w500" + ((Object) str);
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: o */
    public static List m15668o(JSONArray jSONArray) {
        if (jSONArray == null) {
            return C1157z.f3959m;
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            int optInt = jSONArray.optInt(it.mo2221a());
            Integer valueOf = Integer.valueOf(optInt);
            if (optInt <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                arrayList.add(valueOf);
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public static Object m15669p(C9443w5 c9443w5, String str, Map map, AbstractC3097c abstractC3097c, int i8) {
        if ((i8 & 2) != 0) {
            map = C1119A.f3913m;
        }
        String str2 = (i8 & 4) != 0 ? "en-US" : "fr-FR";
        c9443w5.getClass();
        if (AbstractC10102f.f43269a == null) {
            throw new IllegalStateException("Media engine is not initialized");
        }
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, "https://api.themoviedb.org/3");
        C12504y m19791f = c12504y.m19777d().m19791f();
        m19791f.m19775b(AbstractC7049p.m12334F1(str, '/'));
        m19791f.m19776c("language", str2);
        for (Map.Entry entry : map.entrySet()) {
            m19791f.m19776c((String) entry.getKey(), (String) entry.getValue());
        }
        if (AbstractC7049p.m12354c1("")) {
            m19791f.m19776c("api_key", "2f3cb5763db1117fcba3948632f8aad9");
        }
        C12505z m19777d = m19791f.m19777d();
        C12472F c12472f = new C12472F();
        c12472f.f52579a = m19777d;
        c12472f.m19715e("Accept", "application/json");
        if (!AbstractC7049p.m12354c1("")) {
            c12472f.m19715e("Authorization", "Bearer ");
        }
        C1497g m19712b = c12472f.m19712b();
        C12470D c12470d = AbstractC10102f.f43270b;
        if (c12470d != null) {
            return AbstractC9053G4.m15176g(c12470d, m19712b, new C9124O3(9), abstractC3097c);
        }
        AbstractC5444k.m9032l("httpClient");
        throw null;
    }

    /* renamed from: q */
    public static List m15670q(JSONArray jSONArray) {
        if (jSONArray == null) {
            return C1157z.f3959m;
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
            if (optJSONObject != null) {
                arrayList.add(optJSONObject);
            }
        }
        return arrayList;
    }

    /* renamed from: s */
    public static C9253c5 m15671s(JSONObject jSONObject) {
        AbstractC5444k.m9028h(jSONObject, "row");
        JSONObject optJSONObject = jSONObject.optJSONObject("combined_credits");
        ArrayList m2317c1 = AbstractC1147p.m2317c1(m15670q(optJSONObject != null ? optJSONObject.optJSONArray("cast") : null), m15670q(optJSONObject != null ? optJSONObject.optJSONArray("crew") : null));
        ArrayList arrayList = new ArrayList();
        int size = m2317c1.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m2317c1.get(i9);
            i9++;
            if (!((JSONObject) obj).optBoolean("adult", false)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            JSONObject jSONObject2 = (JSONObject) obj2;
            if (AbstractC1130L.m2244W("movie", "tv").contains(jSONObject2.optString("media_type")) && jSONObject2.optInt("id", 0) > 0) {
                arrayList2.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        while (i8 < size3) {
            Object obj3 = arrayList2.get(i8);
            i8++;
            JSONObject jSONObject3 = (JSONObject) obj3;
            if (hashSet.add(new C0911j(jSONObject3.optString("media_type"), Integer.valueOf(jSONObject3.optInt("id"))))) {
                arrayList3.add(obj3);
            }
        }
        List m2324j1 = AbstractC1147p.m2324j1(arrayList3, new C9392r(18));
        String optString = jSONObject.optString("name");
        if (AbstractC5444k.m9023c(optString, "null")) {
            optString = null;
        }
        String str = optString == null ? "" : optString;
        String optString2 = jSONObject.optString("biography");
        String str2 = AbstractC5444k.m9023c(optString2, "null") ? null : optString2;
        String str3 = str2 == null ? "" : str2;
        String optString3 = jSONObject.optString("profile_path");
        AbstractC5444k.m9027g(optString3, "optString(...)");
        return new C9253c5(str, str3, m15667n(optString3), m15672t(m2324j1, EnumC9062H4.f37939t, "movie"), m15672t(m2324j1, EnumC9062H4.f37940u, "tv"));
    }

    /* renamed from: t */
    public static final ArrayList m15672t(List list, EnumC9062H4 enumC9062H4, String str) {
        Object m7903z;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (AbstractC5444k.m9023c(((JSONObject) obj).optString("media_type"), str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            int i11 = i9 + 1;
            if (i9 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            try {
                m7903z = m15662b((JSONObject) obj2, enumC9062H4, i11);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            C9132P2 c9132p2 = (C9132P2) (m7903z instanceof C0913l ? null : m7903z);
            if (c9132p2 != null) {
                arrayList2.add(c9132p2);
            }
            i9 = i11;
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i8 < size2) {
            Object obj3 = arrayList2.get(i8);
            i8++;
            C9132P2 c9132p22 = (C9132P2) obj3;
            if (!AbstractC7049p.m12354c1(c9132p22.f38352c) && !AbstractC5444k.m9023c(c9132p22.f38352c, "null")) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x021b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x020f  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m15673v(EnumC9062H4 enumC9062H4, int i8, int i9) {
        char c6;
        String str;
        ArrayList arrayList;
        String m15540e;
        String str2;
        C9263d5 c9263d5;
        int i10 = 1;
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        if (enumC9062H4 != EnumC9062H4.f37939t && enumC9062H4 != EnumC9062H4.f37940u) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i11 = i8 % 10000000;
        C9117N5 c9117n5 = C9117N5.f38291a;
        ArrayList m15260d = C9117N5.m15260d(enumC9062H4);
        ArrayList arrayList2 = new ArrayList();
        int size = m15260d.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = m15260d.get(i12);
            i12 += i10;
            C9099L5 c9099l5 = (C9099L5) obj;
            C9117N5 c9117n52 = C9117N5.f38291a;
            AbstractC5444k.m9028h(c9099l5, "definition");
            C0911j m15665g = m15665g(i9);
            int intValue = ((Number) m15665g.f3268m).intValue();
            int intValue2 = ((Number) m15665g.f3269n).intValue();
            EnumC9062H4 enumC9062H42 = EnumC9062H4.f37939t;
            String str3 = enumC9062H4 == enumC9062H42 ? "movie" : "tv";
            if (enumC9062H4 == enumC9062H42) {
                str = String.valueOf(i11);
                c6 = 0;
            } else {
                C0911j m15665g2 = m15665g(i9);
                c6 = 0;
                str = i11 + "/" + ((Number) m15665g2.f3268m).intValue() + "/" + ((Number) m15665g2.f3269n).intValue();
            }
            String m8428G = AbstractC5147m.m8428G(str3, "/", str);
            boolean m15227a = c9099l5.m15227a();
            String str4 = c9099l5.f38183a;
            if (m15227a) {
                String str5 = c9099l5.f38185c;
                boolean equals = str5.equals("downloads");
                String str6 = c9099l5.f38186d;
                if (equals) {
                    m15540e = AbstractC5147m.m8428G(str6, "/", m8428G);
                    arrayList = m15260d;
                } else {
                    arrayList = m15260d;
                    if (str5.equals("catalogue")) {
                        m15540e = str6 + "/stream/" + (enumC9062H4 == enumC9062H42 ? "movie/{imdb}" : AbstractC0203L.m509j(intValue, intValue2, "series/{imdb}:", ":")) + ".json";
                    } else if (AbstractC5444k.m9023c(str4, "1tube-hosted")) {
                        char[] cArr = new char[1];
                        cArr[c6] = '/';
                        String m8442m = AbstractC5147m.m8442m(AbstractC7049p.m12336H1("https://frogmode.finalant8.chatgpt.site", cArr), "/api/playback");
                        if (enumC9062H4 == enumC9062H42) {
                            m15540e = AbstractC5147m.m8442m(m8442m, "/movie/{imdb}");
                        } else {
                            m15540e = m8442m + "/series/{imdb}/" + intValue + "/" + intValue2;
                        }
                    } else {
                        if (str5.equals("purstream")) {
                            str2 = "https://api.purstream.ad/api/v1#/";
                        } else if (str5.equals("vidrock")) {
                            str2 = "https://vidrock.net/";
                        } else {
                            if (str5.equals("vidbolt")) {
                                m15540e = "https://vidbolt.xyz/api/resolve?type=" + str3 + "&id=" + i11 + (enumC9062H4 == EnumC9062H4.f37940u ? AbstractC0203L.m509j(intValue, intValue2, "&season=", "&episode=") : "");
                            } else if (str5.equals("willow")) {
                                m15540e = "https://willowmovies.com/api/stream?id=" + i11 + "&type=" + str3 + (enumC9062H4 == EnumC9062H4.f37940u ? AbstractC0203L.m509j(intValue, intValue2, "&s=", "&e=") : "");
                            } else if (AbstractC7056w.m12391I0(str5, "vidnest:", false)) {
                                m15540e = AbstractC5147m.m8444o("https://vidnest.fun/", AbstractC7049p.m12373v1(':', str5, str5), "/", m8428G);
                            } else if (str5.equals("template")) {
                                m15540e = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str6, "{tmdb}", String.valueOf(i11), false), "{season}", String.valueOf(intValue), false), "{episode}", String.valueOf(intValue2), false), "{type}", str3, false);
                                c9263d5 = m15540e != null ? null : new C9263d5(str4, c9099l5.f38184b, m15540e, m15540e);
                                if (c9263d5 == null) {
                                    arrayList2.add(c9263d5);
                                }
                                m15260d = arrayList;
                                i10 = 1;
                            } else {
                                if (!str5.equals("stremio")) {
                                    throw new IllegalStateException("Unsupported source engine");
                                }
                                m15540e = AbstractC9326j8.m15540e(i9, str6, "stream", enumC9062H4);
                                if (m15540e != null) {
                                }
                                if (c9263d5 == null) {
                                }
                                m15260d = arrayList;
                                i10 = 1;
                            }
                        }
                        m15540e = AbstractC5147m.m8427F(str2, m8428G);
                    }
                    if (m15540e != null) {
                    }
                    if (c9263d5 == null) {
                    }
                    m15260d = arrayList;
                    i10 = 1;
                }
            } else {
                arrayList = m15260d;
                m15540e = null;
            }
            if (m15540e != null) {
            }
            if (c9263d5 == null) {
            }
            m15260d = arrayList;
            i10 = 1;
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x00f1, code lost:
    
        if (r4 == r7) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r16v0, types: [k5.w5] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.Map] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15675d(EnumC9062H4 enumC9062H4, String str, String str2, int i8, AbstractC3097c abstractC3097c) {
        C9283f5 c9283f5;
        int i9;
        Integer num;
        EnumC9062H4 enumC9062H42;
        int i10;
        Object m15669p;
        Object obj;
        int size;
        int i11;
        String str3 = str2;
        if (abstractC3097c instanceof C9283f5) {
            c9283f5 = (C9283f5) abstractC3097c;
            int i12 = c9283f5.f39135u;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c9283f5.f39135u = i12 - Integer.MIN_VALUE;
                C9283f5 c9283f52 = c9283f5;
                Object obj2 = c9283f52.f39133s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9283f52.f39135u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    EnumC9062H4 enumC9062H43 = EnumC9062H4.f37939t;
                    if (enumC9062H4 != enumC9062H43 && enumC9062H4 != EnumC9062H4.f37940u) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String str4 = enumC9062H4 == enumC9062H43 ? "movie" : "tv";
                    if (str3 != null) {
                        Iterator it = (enumC9062H4 == enumC9062H43 ? f39883k : f39884l).entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj).getValue(), str3, true)) {
                                break;
                            }
                        }
                        Map.Entry entry = (Map.Entry) obj;
                        if (entry != null) {
                            num = (Integer) entry.getKey();
                            if (AbstractC7049p.m12354c1(str)) {
                                enumC9062H42 = enumC9062H4;
                                i10 = i8;
                                C1329g c1329g = new C1329g();
                                c1329g.put("page", String.valueOf(i10 < 1 ? 1 : i10));
                                c1329g.put("include_adult", "false");
                                c1329g.put("query", str);
                                C1329g m2804c = c1329g.m2804c();
                                String concat = "search/".concat(str4);
                                c9283f52.f39130p = enumC9062H42;
                                c9283f52.f39131q = str3;
                                c9283f52.f39132r = i10;
                                c9283f52.f39135u = 2;
                                m15669p = m15669p(this, concat, m2804c, c9283f52, 4);
                            } else {
                                c9283f52.f39135u = 1;
                                Object m15676e = m15676e(enumC9062H4, str4, str3, num, i8, c9283f52);
                                if (m15676e != enumC2975a) {
                                    return m15676e;
                                }
                            }
                            return enumC2975a;
                        }
                    }
                    num = null;
                    if (AbstractC7049p.m12354c1(str)) {
                    }
                    return enumC2975a;
                }
                if (i9 == 1) {
                    AbstractC4759u.m7881Y(obj2);
                    return obj2;
                }
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = c9283f52.f39132r;
                str3 = c9283f52.f39131q;
                EnumC9062H4 enumC9062H44 = c9283f52.f39130p;
                AbstractC4759u.m7881Y(obj2);
                m15669p = obj2;
                enumC9062H42 = enumC9062H44;
                int i13 = i10;
                JSONObject jSONObject = (JSONObject) m15669p;
                ArrayList m15664f = m15664f(jSONObject, enumC9062H42, i13);
                ArrayList arrayList = new ArrayList();
                size = m15664f.size();
                i11 = 0;
                while (i11 < size) {
                    Object obj3 = m15664f.get(i11);
                    i11++;
                    C9132P2 c9132p2 = (C9132P2) obj3;
                    if (!AbstractC7049p.m12354c1(c9132p2.f38352c) && (str3 == null || AbstractC9202X1.m15360a(str3, c9132p2))) {
                        arrayList.add(obj3);
                    }
                }
                boolean z8 = i13 >= AbstractC3487a.m6301E(jSONObject.optInt("total_pages"), 0, 500);
                Integer num2 = new Integer(jSONObject.optInt("total_results"));
                return new C9190V7(arrayList, i13, z8, (num2.intValue() > 0 || str3 != null) ? null : num2, str3 != null && jSONObject.optInt("total_results") >= 20001);
            }
        }
        c9283f5 = new C9283f5(this, abstractC3097c);
        C9283f5 c9283f522 = c9283f5;
        Object obj22 = c9283f522.f39133s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9283f522.f39135u;
        if (i9 != 0) {
        }
        int i132 = i10;
        JSONObject jSONObject2 = (JSONObject) m15669p;
        ArrayList m15664f2 = m15664f(jSONObject2, enumC9062H42, i132);
        ArrayList arrayList2 = new ArrayList();
        size = m15664f2.size();
        i11 = 0;
        while (i11 < size) {
        }
        if (i132 >= AbstractC3487a.m6301E(jSONObject2.optInt("total_pages"), 0, 500)) {
        }
        Integer num22 = new Integer(jSONObject2.optInt("total_results"));
        return new C9190V7(arrayList2, i132, z8, (num22.intValue() > 0 || str3 != null) ? null : num22, str3 != null && jSONObject2.optInt("total_results") >= 20001);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(36:0|1|(27:(2:3|(58:5|6|(2:8|(3:10|11|(2:13|(25:15|16|17|18|19|(5:86|(1:(2:105|(1:107)(3:108|90|(6:92|(4:97|98|99|100)|102|98|99|100)))(1:104))(1:88)|89|90|(0))(1:24)|25|26|27|28|(3:74|75|(3:77|78|79))|30|31|32|33|34|(2:59|(10:66|(1:68)(1:70)|69|(1:43)|44|45|46|47|48|(1:51)(20:50|18|19|(0)|86|(0)(0)|89|90|(0)|25|26|27|28|(0)|30|31|32|33|34|(0)(4:36|(1:38)(1:58)|39|40)))(3:61|(1:63)(1:65)|64))(0)|41|(0)|44|45|46|47|48|(0)(0))(2:111|112))(34:113|114|115|116|117|118|119|120|121|122|123|124|(1:126)(1:134)|127|(1:129)(1:133)|130|131|27|28|(0)|30|31|32|33|34|(0)(0)|41|(0)|44|45|46|47|48|(0)(0)))(1:144))(7:201|(1:203)|204|(1:206)(1:213)|207|208|(2:210|211)(1:212))|145|146|147|148|149|150|(3:152|(1:196)(3:156|(1:158)|(2:160|161))|162)(1:197)|(18:168|27|28|(0)|30|31|32|33|34|(0)(0)|41|(0)|44|45|46|47|48|(0)(0))|169|170|171|172|(1:174)(1:195)|175|(1:177)|178|179|180|181|182|183|184|185|(2:187|188)|116|117|118|119|120|121|122|123|124|(0)(0)|127|(0)(0)|130|131|27|28|(0)|30|31|32|33|34|(0)(0)|41|(0)|44|45|46|47|48|(0)(0)))|(19:165|168|27|28|(0)|30|31|32|33|34|(0)(0)|41|(0)|44|45|46|47|48|(0)(0))|122|123|124|(0)(0)|127|(0)(0)|130|131|27|28|(0)|30|31|32|33|34|(0)(0)|41|(0)|44|45|46|47|48|(0)(0))|214|6|(0)(0)|145|146|147|148|149|150|(0)(0)|169|170|171|172|(0)(0)|175|(0)|178|179|180|181|182|183|184|185|(0)|116|117|118|119|120|121|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x050a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0511, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0512, code lost:
    
        r36 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0515, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0199, code lost:
    
        r20 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0519, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x01a1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x017f A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:146:0x016d, B:150:0x0174, B:152:0x017f, B:154:0x0185, B:156:0x0189, B:165:0x01a9, B:169:0x01bf, B:172:0x01d2, B:175:0x01e3, B:177:0x01e8, B:179:0x01fd, B:181:0x0203), top: B:145:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01e8 A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #0 {all -> 0x01a1, blocks: (B:146:0x016d, B:150:0x0174, B:152:0x017f, B:154:0x0185, B:156:0x0189, B:165:0x01a9, B:169:0x01bf, B:172:0x01d2, B:175:0x01e3, B:177:0x01e8, B:179:0x01fd, B:181:0x0203), top: B:145:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02f4 A[Catch: all -> 0x034c, TRY_ENTER, TryCatch #8 {all -> 0x034c, blocks: (B:33:0x02b5, B:36:0x02f4, B:40:0x0300, B:43:0x03be, B:44:0x03c9, B:61:0x0359, B:64:0x0362, B:66:0x036d, B:69:0x037a), top: B:32:0x02b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x03be A[Catch: all -> 0x034c, TryCatch #8 {all -> 0x034c, blocks: (B:33:0x02b5, B:36:0x02f4, B:40:0x0300, B:43:0x03be, B:44:0x03c9, B:61:0x0359, B:64:0x0362, B:66:0x036d, B:69:0x037a), top: B:32:0x02b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0261 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0446 A[Catch: all -> 0x043d, TryCatch #9 {all -> 0x043d, blocks: (B:19:0x0407, B:22:0x0420, B:24:0x0426, B:86:0x0440, B:88:0x0446, B:90:0x04a3, B:92:0x04a9, B:94:0x04b4, B:98:0x04c3, B:104:0x0457, B:107:0x047c, B:108:0x048d), top: B:18:0x0407 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04a9 A[Catch: all -> 0x043d, TryCatch #9 {all -> 0x043d, blocks: (B:19:0x0407, B:22:0x0420, B:24:0x0426, B:86:0x0440, B:88:0x0446, B:90:0x04a3, B:92:0x04a9, B:94:0x04b4, B:98:0x04c3, B:104:0x0457, B:107:0x047c, B:108:0x048d), top: B:18:0x0407 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x03f9 -> B:18:0x0407). Please report as a decompilation issue!!! */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15676e(EnumC9062H4 enumC9062H4, String str, String str2, Integer num, int i8, AbstractC3097c abstractC3097c) {
        C9293g5 c9293g5;
        EnumC2975a enumC2975a;
        int i9;
        int i10;
        String str3;
        String str4;
        String str5;
        String str6;
        InterfaceC10723a interfaceC10723a;
        String str7;
        Integer num2;
        String str8;
        InterfaceC10723a interfaceC10723a2;
        C5457x c5457x;
        int i11;
        ConcurrentHashMap concurrentHashMap;
        String str9;
        C9443w5 c9443w5;
        EnumC9062H4 enumC9062H42;
        Object m15669p;
        EnumC2975a enumC2975a2;
        int i12;
        C5457x c5457x2;
        InterfaceC10723a interfaceC10723a3;
        EnumC9062H4 enumC9062H43;
        C9190V7 c9190v7;
        InterfaceC10723a interfaceC10723a4;
        Integer num3;
        Object obj;
        boolean z8;
        String str10;
        String str11;
        boolean z9;
        C9443w5 c9443w52;
        Object m15669p2;
        EnumC2975a enumC2975a3;
        ArrayList m15664f;
        boolean z10;
        EnumC9062H4 enumC9062H44 = enumC9062H4;
        try {
            try {
                try {
                    try {
                        if (abstractC3097c instanceof C9293g5) {
                            c9293g5 = (C9293g5) abstractC3097c;
                            int i13 = c9293g5.f39175B;
                            if ((i13 & Integer.MIN_VALUE) != 0) {
                                c9293g5.f39175B = i13 - Integer.MIN_VALUE;
                                Object obj2 = c9293g5.f39186z;
                                enumC2975a = EnumC2975a.f10724m;
                                i9 = c9293g5.f39175B;
                                ConcurrentHashMap concurrentHashMap2 = f39875c;
                                String str12 = "sort_by";
                                String str13 = "include_adult";
                                String str14 = "page";
                                if (i9 != 0) {
                                    AbstractC4759u.m7881Y(obj2);
                                    i10 = i8;
                                    if (i10 < 1) {
                                        i10 = 1;
                                    }
                                    int i14 = enumC9062H44.f37946m;
                                    if (str2 == null) {
                                        str3 = "total_pages";
                                        str4 = "";
                                    } else {
                                        str3 = "total_pages";
                                        str4 = str2;
                                    }
                                    str5 = "toString(...)";
                                    String lowerCase = str4.toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                                    String str15 = i14 + "|" + lowerCase;
                                    str6 = "total_results";
                                    Object computeIfAbsent = ConcurrentMap$EL.computeIfAbsent(f39874b, str15, new C2081G3(5, new C9124O3(10)));
                                    AbstractC5444k.m9027g(computeIfAbsent, "computeIfAbsent(...)");
                                    interfaceC10723a = (InterfaceC10723a) computeIfAbsent;
                                    c9293g5.f39176p = enumC9062H44;
                                    str7 = str;
                                    c9293g5.f39177q = str7;
                                    num2 = num;
                                    c9293g5.f39178r = num2;
                                    c9293g5.f39179s = str15;
                                    c9293g5.f39180t = interfaceC10723a;
                                    c9293g5.f39182v = i10;
                                    c9293g5.f39175B = 1;
                                    if (((C10725c) interfaceC10723a).m17199d(c9293g5) == enumC2975a) {
                                        return enumC2975a;
                                    }
                                    str8 = str15;
                                } else if (i9 != 1) {
                                    try {
                                        if (i9 == 2) {
                                            int i15 = c9293g5.f39182v;
                                            C5457x c5457x3 = c9293g5.f39181u;
                                            InterfaceC10723a interfaceC10723a5 = (InterfaceC10723a) c9293g5.f39180t;
                                            str8 = (String) c9293g5.f39179s;
                                            Integer num4 = c9293g5.f39178r;
                                            String str16 = c9293g5.f39177q;
                                            EnumC9062H4 enumC9062H45 = c9293g5.f39176p;
                                            AbstractC4759u.m7881Y(obj2);
                                            enumC9062H42 = enumC9062H45;
                                            enumC2975a2 = enumC2975a;
                                            m15669p = obj2;
                                            str3 = "total_pages";
                                            c5457x = c5457x3;
                                            i10 = i15;
                                            str6 = "total_results";
                                            concurrentHashMap = concurrentHashMap2;
                                            str9 = "discover/";
                                            num2 = num4;
                                            c9443w5 = this;
                                            interfaceC10723a = interfaceC10723a5;
                                            str5 = "toString(...)";
                                            str7 = str16;
                                            JSONObject jSONObject = (JSONObject) m15669p;
                                            interfaceC10723a4 = interfaceC10723a;
                                            String str17 = str6;
                                            int i16 = i10;
                                            num3 = new Integer(jSONObject.optInt(str17));
                                            if (num3.intValue() <= 0) {
                                                num3 = null;
                                            }
                                            C9233a5 c9233a5 = new C9233a5(LocalDate.now().getYear(), num3, jSONObject.optInt(str17) >= 20001);
                                            c5457x.f22113m = c9233a5;
                                            concurrentHashMap.put(str8, c9233a5);
                                            interfaceC10723a3 = interfaceC10723a4;
                                            i12 = i16;
                                            c5457x2 = c5457x;
                                            enumC9062H43 = enumC9062H42;
                                            obj = c5457x2.f22113m;
                                            if (!((C9233a5) obj).f38915e) {
                                            }
                                            int i17 = i12;
                                            int i18 = ((C9233a5) obj).f38914d;
                                            int i19 = ((C9233a5) obj).f38916f;
                                            EnumC2975a enumC2975a4 = enumC2975a2;
                                            z8 = ((C9233a5) obj).f38915e;
                                            int i20 = ((C9233a5) obj).f38917g;
                                            StringBuilder sb = new StringBuilder();
                                            String str18 = str9;
                                            sb.append(str18);
                                            sb.append(str7);
                                            String sb2 = sb.toString();
                                            str9 = str18;
                                            C1329g c1329g = new C1329g();
                                            c1329g.put(str14, String.valueOf(i20));
                                            c1329g.put(str13, "false");
                                            c1329g.put(str12, "popularity.desc");
                                            str10 = str14;
                                            if (z8) {
                                            }
                                            str11 = str5;
                                            if (num2 != null) {
                                            }
                                            C1329g m2804c = c1329g.m2804c();
                                            c9293g5.f39176p = enumC9062H43;
                                            c9293g5.f39177q = str7;
                                            c9293g5.f39178r = num2;
                                            c9293g5.f39179s = interfaceC10723a3;
                                            c9293g5.f39180t = c5457x2;
                                            c9293g5.f39181u = null;
                                            c9293g5.f39182v = i17;
                                            c9293g5.f39183w = i19;
                                            z9 = z8;
                                            c9293g5.f39185y = z9;
                                            c9293g5.f39184x = i20;
                                            c9293g5.f39175B = 3;
                                            c9443w52 = this;
                                            EnumC9062H4 enumC9062H46 = enumC9062H43;
                                            m15669p2 = m15669p(c9443w52, sb2, m2804c, c9293g5, 4);
                                            enumC2975a3 = enumC2975a4;
                                            if (m15669p2 == enumC2975a3) {
                                            }
                                        } else {
                                            if (i9 != 3) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            int i21 = c9293g5.f39184x;
                                            boolean z11 = c9293g5.f39185y;
                                            int i22 = c9293g5.f39183w;
                                            int i23 = c9293g5.f39182v;
                                            C5457x c5457x4 = (C5457x) c9293g5.f39180t;
                                            interfaceC10723a2 = (InterfaceC10723a) c9293g5.f39179s;
                                            Integer num5 = c9293g5.f39178r;
                                            String str19 = c9293g5.f39177q;
                                            EnumC9062H4 enumC9062H47 = c9293g5.f39176p;
                                            AbstractC4759u.m7881Y(obj2);
                                            str3 = "total_pages";
                                            Object obj3 = obj2;
                                            str10 = "page";
                                            str9 = "discover/";
                                            String str20 = "include_adult";
                                            String str21 = "sort_by";
                                            c9443w52 = this;
                                            z9 = z11;
                                            enumC2975a3 = enumC2975a;
                                            C5457x c5457x5 = c5457x4;
                                            EnumC9062H4 enumC9062H48 = enumC9062H47;
                                            str11 = "toString(...)";
                                            int i24 = i23;
                                            int i25 = i21;
                                            str7 = str19;
                                            C9293g5 c9293g52 = c9293g5;
                                            Integer num6 = num5;
                                            try {
                                                JSONObject jSONObject2 = (JSONObject) obj3;
                                                EnumC2975a enumC2975a5 = enumC2975a3;
                                                String str22 = str3;
                                                String str23 = str7;
                                                Integer num7 = num6;
                                                int m6301E = AbstractC3487a.m6301E(jSONObject2.optInt(str22), 0, 500);
                                                if (z9 && i22 == 0 && jSONObject2.optInt(str22) > 500) {
                                                    Object obj4 = c5457x5.f22113m;
                                                    ((C9233a5) obj4).f38916f = 12;
                                                    ((C9233a5) obj4).f38917g = 1;
                                                } else {
                                                    m15664f = m15664f(jSONObject2, enumC9062H48, i24);
                                                    if (i25 < m6301E) {
                                                        C9233a5 c9233a52 = (C9233a5) c5457x5.f22113m;
                                                        int i26 = c9233a52.f38917g;
                                                        c9233a52.f38917g = i26 + 1;
                                                        AbstractC12295c.m19530g(i26);
                                                    } else if (z9) {
                                                        Object obj5 = c5457x5.f22113m;
                                                        ((C9233a5) obj5).f38915e = false;
                                                        ((C9233a5) obj5).f38914d = LocalDate.now().getYear();
                                                        Object obj6 = c5457x5.f22113m;
                                                        ((C9233a5) obj6).f38916f = 0;
                                                        ((C9233a5) obj6).f38917g = 1;
                                                    } else if (i22 > 1) {
                                                        Object obj7 = c5457x5.f22113m;
                                                        C9233a5 c9233a53 = (C9233a5) obj7;
                                                        c9233a53.f38916f--;
                                                        ((C9233a5) obj7).f38917g = 1;
                                                    } else {
                                                        Object obj8 = c5457x5.f22113m;
                                                        C9233a5 c9233a54 = (C9233a5) obj8;
                                                        c9233a54.f38914d--;
                                                        ((C9233a5) obj8).f38916f = 0;
                                                        ((C9233a5) obj8).f38917g = 1;
                                                        if (!m15664f.isEmpty()) {
                                                            Object obj9 = c5457x5.f22113m;
                                                            if (!((C9233a5) obj9).f38915e && ((C9233a5) obj9).f38914d < 1870) {
                                                                z10 = false;
                                                                int i27 = i24;
                                                                C9190V7 c9190v72 = new C9190V7(m15664f, i27, z10, ((C9233a5) obj9).f38911a, ((C9233a5) obj9).f38912b);
                                                                ((C9233a5) obj9).f38918h = c9190v72;
                                                                ((C9233a5) obj9).f38913c = i27 + 1;
                                                                ((C10725c) interfaceC10723a2).m17201f(null);
                                                                return c9190v72;
                                                            }
                                                            z10 = true;
                                                            int i272 = i24;
                                                            C9190V7 c9190v722 = new C9190V7(m15664f, i272, z10, ((C9233a5) obj9).f38911a, ((C9233a5) obj9).f38912b);
                                                            ((C9233a5) obj9).f38918h = c9190v722;
                                                            ((C9233a5) obj9).f38913c = i272 + 1;
                                                            ((C10725c) interfaceC10723a2).m17201f(null);
                                                            return c9190v722;
                                                        }
                                                    }
                                                    if (!m15664f.isEmpty()) {
                                                    }
                                                }
                                                int i28 = i24;
                                                str7 = str23;
                                                num2 = num7;
                                                enumC9062H43 = enumC9062H48;
                                                c9293g5 = c9293g52;
                                                c9443w5 = c9443w52;
                                                c5457x2 = c5457x5;
                                                str3 = str22;
                                                interfaceC10723a3 = interfaceC10723a2;
                                                enumC2975a2 = enumC2975a5;
                                                str14 = str10;
                                                str13 = str20;
                                                str12 = str21;
                                                i12 = i28;
                                                str5 = str11;
                                                obj = c5457x2.f22113m;
                                                if (!((C9233a5) obj).f38915e) {
                                                    try {
                                                        if (((C9233a5) obj).f38914d < 1870) {
                                                            C9190V7 c9190v73 = new C9190V7((List) C1157z.f3959m, i12, false, ((C9233a5) obj).f38911a, ((C9233a5) obj).f38912b);
                                                            ((C9233a5) obj).f38918h = c9190v73;
                                                            ((C9233a5) obj).f38913c = i12 + 1;
                                                            ((C10725c) interfaceC10723a3).m17201f(null);
                                                            return c9190v73;
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        interfaceC10723a2 = interfaceC10723a3;
                                                        ((C10725c) interfaceC10723a2).m17201f(null);
                                                        throw th;
                                                    }
                                                }
                                                int i172 = i12;
                                                int i182 = ((C9233a5) obj).f38914d;
                                                int i192 = ((C9233a5) obj).f38916f;
                                                EnumC2975a enumC2975a42 = enumC2975a2;
                                                z8 = ((C9233a5) obj).f38915e;
                                                int i202 = ((C9233a5) obj).f38917g;
                                                StringBuilder sb3 = new StringBuilder();
                                                String str182 = str9;
                                                sb3.append(str182);
                                                sb3.append(str7);
                                                String sb22 = sb3.toString();
                                                str9 = str182;
                                                C1329g c1329g2 = new C1329g();
                                                c1329g2.put(str14, String.valueOf(i202));
                                                c1329g2.put(str13, "false");
                                                c1329g2.put(str12, "popularity.desc");
                                                str10 = str14;
                                                if (z8) {
                                                    str20 = str13;
                                                    str21 = str12;
                                                    if (i192 != 0) {
                                                        YearMonth m14168of = YearMonth.m14168of(i182, i192);
                                                        String str24 = enumC9062H43 == EnumC9062H4.f37939t ? "primary_release_date" : "first_air_date";
                                                        String localDate = m14168of.atDay(1).toString();
                                                        str11 = str5;
                                                        AbstractC5444k.m9027g(localDate, str11);
                                                        c1329g2.put(str24 + ".gte", localDate);
                                                        String localDate2 = m14168of.atEndOfMonth().toString();
                                                        AbstractC5444k.m9027g(localDate2, str11);
                                                        if (num2 != null) {
                                                            c1329g2.put("with_genres", String.valueOf(num2.intValue()));
                                                        }
                                                        C1329g m2804c2 = c1329g2.m2804c();
                                                        c9293g5.f39176p = enumC9062H43;
                                                        c9293g5.f39177q = str7;
                                                        c9293g5.f39178r = num2;
                                                        c9293g5.f39179s = interfaceC10723a3;
                                                        c9293g5.f39180t = c5457x2;
                                                        c9293g5.f39181u = null;
                                                        c9293g5.f39182v = i172;
                                                        c9293g5.f39183w = i192;
                                                        z9 = z8;
                                                        c9293g5.f39185y = z9;
                                                        c9293g5.f39184x = i202;
                                                        c9293g5.f39175B = 3;
                                                        c9443w52 = this;
                                                        EnumC9062H4 enumC9062H462 = enumC9062H43;
                                                        m15669p2 = m15669p(c9443w52, sb22, m2804c2, c9293g5, 4);
                                                        enumC2975a3 = enumC2975a42;
                                                        if (m15669p2 == enumC2975a3) {
                                                            return enumC2975a3;
                                                        }
                                                        obj3 = m15669p2;
                                                        i25 = i202;
                                                        c5457x5 = c5457x2;
                                                        i24 = i172;
                                                        c9293g52 = c9293g5;
                                                        num6 = num2;
                                                        i22 = i192;
                                                        interfaceC10723a2 = interfaceC10723a3;
                                                        enumC9062H48 = enumC9062H462;
                                                        JSONObject jSONObject22 = (JSONObject) obj3;
                                                        EnumC2975a enumC2975a52 = enumC2975a3;
                                                        String str222 = str3;
                                                        String str232 = str7;
                                                        Integer num72 = num6;
                                                        int m6301E2 = AbstractC3487a.m6301E(jSONObject22.optInt(str222), 0, 500);
                                                        if (z9) {
                                                        }
                                                        m15664f = m15664f(jSONObject22, enumC9062H48, i24);
                                                        if (i25 < m6301E2) {
                                                        }
                                                        if (!m15664f.isEmpty()) {
                                                        }
                                                        int i282 = i24;
                                                        str7 = str232;
                                                        num2 = num72;
                                                        enumC9062H43 = enumC9062H48;
                                                        c9293g5 = c9293g52;
                                                        c9443w5 = c9443w52;
                                                        c5457x2 = c5457x5;
                                                        str3 = str222;
                                                        interfaceC10723a3 = interfaceC10723a2;
                                                        enumC2975a2 = enumC2975a52;
                                                        str14 = str10;
                                                        str13 = str20;
                                                        str12 = str21;
                                                        i12 = i282;
                                                        str5 = str11;
                                                        obj = c5457x2.f22113m;
                                                        if (!((C9233a5) obj).f38915e) {
                                                        }
                                                        int i1722 = i12;
                                                        int i1822 = ((C9233a5) obj).f38914d;
                                                        int i1922 = ((C9233a5) obj).f38916f;
                                                        EnumC2975a enumC2975a422 = enumC2975a2;
                                                        z8 = ((C9233a5) obj).f38915e;
                                                        int i2022 = ((C9233a5) obj).f38917g;
                                                        StringBuilder sb32 = new StringBuilder();
                                                        String str1822 = str9;
                                                        sb32.append(str1822);
                                                        sb32.append(str7);
                                                        String sb222 = sb32.toString();
                                                        str9 = str1822;
                                                        C1329g c1329g22 = new C1329g();
                                                        c1329g22.put(str14, String.valueOf(i2022));
                                                        c1329g22.put(str13, "false");
                                                        c1329g22.put(str12, "popularity.desc");
                                                        str10 = str14;
                                                        if (z8) {
                                                            String str25 = enumC9062H43 == EnumC9062H4.f37939t ? "primary_release_date" : "first_air_date";
                                                            str20 = str13;
                                                            str21 = str12;
                                                            c1329g22.put(str25 + ".gte", (LocalDate.now().getYear() + 1) + "-01-01");
                                                        }
                                                    }
                                                }
                                                str11 = str5;
                                                if (num2 != null) {
                                                }
                                                C1329g m2804c22 = c1329g22.m2804c();
                                                c9293g5.f39176p = enumC9062H43;
                                                c9293g5.f39177q = str7;
                                                c9293g5.f39178r = num2;
                                                c9293g5.f39179s = interfaceC10723a3;
                                                c9293g5.f39180t = c5457x2;
                                                c9293g5.f39181u = null;
                                                c9293g5.f39182v = i1722;
                                                c9293g5.f39183w = i1922;
                                                z9 = z8;
                                                c9293g5.f39185y = z9;
                                                c9293g5.f39184x = i2022;
                                                c9293g5.f39175B = 3;
                                                c9443w52 = this;
                                                EnumC9062H4 enumC9062H4622 = enumC9062H43;
                                                m15669p2 = m15669p(c9443w52, sb222, m2804c22, c9293g5, 4);
                                                enumC2975a3 = enumC2975a422;
                                                if (m15669p2 == enumC2975a3) {
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                ((C10725c) interfaceC10723a2).m17201f(null);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        ((C10725c) interfaceC10723a2).m17201f(null);
                                        throw th;
                                    }
                                } else {
                                    int i29 = c9293g5.f39182v;
                                    InterfaceC10723a interfaceC10723a6 = (InterfaceC10723a) c9293g5.f39180t;
                                    str8 = (String) c9293g5.f39179s;
                                    Integer num8 = c9293g5.f39178r;
                                    String str26 = c9293g5.f39177q;
                                    enumC9062H44 = c9293g5.f39176p;
                                    AbstractC4759u.m7881Y(obj2);
                                    interfaceC10723a = interfaceC10723a6;
                                    str3 = "total_pages";
                                    str6 = "total_results";
                                    i10 = i29;
                                    num2 = num8;
                                    str5 = "toString(...)";
                                    str7 = str26;
                                }
                                c5457x = new C5457x();
                                Object obj10 = concurrentHashMap2.get(str8);
                                c5457x.f22113m = obj10;
                                i11 = 1;
                                if (i10 <= 1) {
                                    C9233a5 c9233a55 = (C9233a5) obj10;
                                    if (c9233a55 == null || (c9190v7 = c9233a55.f38918h) == null) {
                                        concurrentHashMap = concurrentHashMap2;
                                    } else {
                                        concurrentHashMap = concurrentHashMap2;
                                        if (c9190v7.f38708b != i10) {
                                            c9190v7 = null;
                                        }
                                        if (c9190v7 != null) {
                                            ((C10725c) interfaceC10723a).m17201f(null);
                                            return c9190v7;
                                        }
                                    }
                                    i11 = 1;
                                } else {
                                    concurrentHashMap = concurrentHashMap2;
                                }
                                if (i10 != i11 && obj10 != null && ((C9233a5) obj10).f38913c == i10) {
                                    i12 = i10;
                                    c5457x2 = c5457x;
                                    str9 = "discover/";
                                    c9443w5 = this;
                                    interfaceC10723a3 = interfaceC10723a;
                                    enumC9062H43 = enumC9062H44;
                                    enumC2975a2 = enumC2975a;
                                    obj = c5457x2.f22113m;
                                    if (!((C9233a5) obj).f38915e) {
                                    }
                                    int i17222 = i12;
                                    int i18222 = ((C9233a5) obj).f38914d;
                                    int i19222 = ((C9233a5) obj).f38916f;
                                    EnumC2975a enumC2975a4222 = enumC2975a2;
                                    z8 = ((C9233a5) obj).f38915e;
                                    int i20222 = ((C9233a5) obj).f38917g;
                                    StringBuilder sb322 = new StringBuilder();
                                    String str18222 = str9;
                                    sb322.append(str18222);
                                    sb322.append(str7);
                                    String sb2222 = sb322.toString();
                                    str9 = str18222;
                                    C1329g c1329g222 = new C1329g();
                                    c1329g222.put(str14, String.valueOf(i20222));
                                    c1329g222.put(str13, "false");
                                    c1329g222.put(str12, "popularity.desc");
                                    str10 = str14;
                                    if (z8) {
                                    }
                                    str11 = str5;
                                    if (num2 != null) {
                                    }
                                    C1329g m2804c222 = c1329g222.m2804c();
                                    c9293g5.f39176p = enumC9062H43;
                                    c9293g5.f39177q = str7;
                                    c9293g5.f39178r = num2;
                                    c9293g5.f39179s = interfaceC10723a3;
                                    c9293g5.f39180t = c5457x2;
                                    c9293g5.f39181u = null;
                                    c9293g5.f39182v = i17222;
                                    c9293g5.f39183w = i19222;
                                    z9 = z8;
                                    c9293g5.f39185y = z9;
                                    c9293g5.f39184x = i20222;
                                    c9293g5.f39175B = 3;
                                    c9443w52 = this;
                                    EnumC9062H4 enumC9062H46222 = enumC9062H43;
                                    m15669p2 = m15669p(c9443w52, sb2222, m2804c222, c9293g5, 4);
                                    enumC2975a3 = enumC2975a4222;
                                    if (m15669p2 == enumC2975a3) {
                                    }
                                }
                                String str27 = "discover/" + str7;
                                C1329g c1329g3 = new C1329g();
                                str9 = "discover/";
                                c1329g3.put("page", "1");
                                c1329g3.put("include_adult", "false");
                                c1329g3.put("sort_by", enumC9062H44 != EnumC9062H4.f37939t ? "primary_release_date.desc" : "first_air_date.desc");
                                if (num2 != null) {
                                    c1329g3.put("with_genres", String.valueOf(num2.intValue()));
                                }
                                C1329g m2804c3 = c1329g3.m2804c();
                                c9293g5.f39176p = enumC9062H44;
                                c9293g5.f39177q = str7;
                                c9293g5.f39178r = num2;
                                c9293g5.f39179s = str8;
                                c9293g5.f39180t = interfaceC10723a;
                                c9293g5.f39181u = c5457x;
                                c9293g5.f39182v = i10;
                                c9293g5.f39175B = 2;
                                c9443w5 = this;
                                enumC9062H42 = enumC9062H44;
                                m15669p = m15669p(c9443w5, str27, m2804c3, c9293g5, 4);
                                enumC2975a2 = enumC2975a;
                                if (m15669p == enumC2975a2) {
                                    return enumC2975a2;
                                }
                                JSONObject jSONObject3 = (JSONObject) m15669p;
                                interfaceC10723a4 = interfaceC10723a;
                                String str172 = str6;
                                int i162 = i10;
                                num3 = new Integer(jSONObject3.optInt(str172));
                                if (num3.intValue() <= 0) {
                                }
                                C9233a5 c9233a56 = new C9233a5(LocalDate.now().getYear(), num3, jSONObject3.optInt(str172) >= 20001);
                                c5457x.f22113m = c9233a56;
                                concurrentHashMap.put(str8, c9233a56);
                                interfaceC10723a3 = interfaceC10723a4;
                                i12 = i162;
                                c5457x2 = c5457x;
                                enumC9062H43 = enumC9062H42;
                                obj = c5457x2.f22113m;
                                if (!((C9233a5) obj).f38915e) {
                                }
                                int i172222 = i12;
                                int i182222 = ((C9233a5) obj).f38914d;
                                int i192222 = ((C9233a5) obj).f38916f;
                                EnumC2975a enumC2975a42222 = enumC2975a2;
                                z8 = ((C9233a5) obj).f38915e;
                                int i202222 = ((C9233a5) obj).f38917g;
                                StringBuilder sb3222 = new StringBuilder();
                                String str182222 = str9;
                                sb3222.append(str182222);
                                sb3222.append(str7);
                                String sb22222 = sb3222.toString();
                                str9 = str182222;
                                C1329g c1329g2222 = new C1329g();
                                c1329g2222.put(str14, String.valueOf(i202222));
                                c1329g2222.put(str13, "false");
                                c1329g2222.put(str12, "popularity.desc");
                                str10 = str14;
                                if (z8) {
                                }
                                str11 = str5;
                                if (num2 != null) {
                                }
                                C1329g m2804c2222 = c1329g2222.m2804c();
                                c9293g5.f39176p = enumC9062H43;
                                c9293g5.f39177q = str7;
                                c9293g5.f39178r = num2;
                                c9293g5.f39179s = interfaceC10723a3;
                                c9293g5.f39180t = c5457x2;
                                c9293g5.f39181u = null;
                                c9293g5.f39182v = i172222;
                                c9293g5.f39183w = i192222;
                                z9 = z8;
                                c9293g5.f39185y = z9;
                                c9293g5.f39184x = i202222;
                                c9293g5.f39175B = 3;
                                c9443w52 = this;
                                EnumC9062H4 enumC9062H462222 = enumC9062H43;
                                m15669p2 = m15669p(c9443w52, sb22222, m2804c2222, c9293g5, 4);
                                enumC2975a3 = enumC2975a42222;
                                if (m15669p2 == enumC2975a3) {
                                }
                            }
                        }
                        if (i10 != i11) {
                            i12 = i10;
                            c5457x2 = c5457x;
                            str9 = "discover/";
                            c9443w5 = this;
                            interfaceC10723a3 = interfaceC10723a;
                            enumC9062H43 = enumC9062H44;
                            enumC2975a2 = enumC2975a;
                            obj = c5457x2.f22113m;
                            if (!((C9233a5) obj).f38915e) {
                            }
                            int i1722222 = i12;
                            int i1822222 = ((C9233a5) obj).f38914d;
                            int i1922222 = ((C9233a5) obj).f38916f;
                            EnumC2975a enumC2975a422222 = enumC2975a2;
                            z8 = ((C9233a5) obj).f38915e;
                            int i2022222 = ((C9233a5) obj).f38917g;
                            StringBuilder sb32222 = new StringBuilder();
                            String str1822222 = str9;
                            sb32222.append(str1822222);
                            sb32222.append(str7);
                            String sb222222 = sb32222.toString();
                            str9 = str1822222;
                            C1329g c1329g22222 = new C1329g();
                            c1329g22222.put(str14, String.valueOf(i2022222));
                            c1329g22222.put(str13, "false");
                            c1329g22222.put(str12, "popularity.desc");
                            str10 = str14;
                            if (z8) {
                            }
                            str11 = str5;
                            if (num2 != null) {
                            }
                            C1329g m2804c22222 = c1329g22222.m2804c();
                            c9293g5.f39176p = enumC9062H43;
                            c9293g5.f39177q = str7;
                            c9293g5.f39178r = num2;
                            c9293g5.f39179s = interfaceC10723a3;
                            c9293g5.f39180t = c5457x2;
                            c9293g5.f39181u = null;
                            c9293g5.f39182v = i1722222;
                            c9293g5.f39183w = i1922222;
                            z9 = z8;
                            c9293g5.f39185y = z9;
                            c9293g5.f39184x = i2022222;
                            c9293g5.f39175B = 3;
                            c9443w52 = this;
                            EnumC9062H4 enumC9062H4622222 = enumC9062H43;
                            m15669p2 = m15669p(c9443w52, sb222222, m2804c22222, c9293g5, 4);
                            enumC2975a3 = enumC2975a422222;
                            if (m15669p2 == enumC2975a3) {
                            }
                        }
                        obj = c5457x2.f22113m;
                        if (!((C9233a5) obj).f38915e) {
                        }
                        int i17222222 = i12;
                        int i20222222 = ((C9233a5) obj).f38917g;
                        StringBuilder sb322222 = new StringBuilder();
                        String str18222222 = str9;
                        sb322222.append(str18222222);
                        sb322222.append(str7);
                        String sb2222222 = sb322222.toString();
                        str9 = str18222222;
                        C1329g c1329g222222 = new C1329g();
                        c1329g222222.put(str14, String.valueOf(i20222222));
                        c1329g222222.put(str13, "false");
                        c1329g222222.put(str12, "popularity.desc");
                        str10 = str14;
                        if (z8) {
                        }
                        str11 = str5;
                        if (num2 != null) {
                        }
                        C1329g m2804c222222 = c1329g222222.m2804c();
                        c9293g5.f39176p = enumC9062H43;
                        c9293g5.f39177q = str7;
                        c9293g5.f39178r = num2;
                        c9293g5.f39179s = interfaceC10723a3;
                        c9293g5.f39180t = c5457x2;
                        c9293g5.f39181u = null;
                        c9293g5.f39182v = i17222222;
                        c9293g5.f39183w = i1922222;
                        z9 = z8;
                        c9293g5.f39185y = z9;
                        c9293g5.f39184x = i20222222;
                        c9293g5.f39175B = 3;
                        m15669p2 = m15669p(c9443w52, sb2222222, m2804c222222, c9293g5, 4);
                        enumC2975a3 = enumC2975a422222;
                        if (m15669p2 == enumC2975a3) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        interfaceC10723a2 = interfaceC10723a3;
                        ((C10725c) interfaceC10723a2).m17201f(null);
                        throw th;
                    }
                    c9443w52 = this;
                    EnumC9062H4 enumC9062H46222222 = enumC9062H43;
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            num3 = new Integer(jSONObject3.optInt(str172));
            if (num3.intValue() <= 0) {
            }
            C9233a5 c9233a562 = new C9233a5(LocalDate.now().getYear(), num3, jSONObject3.optInt(str172) >= 20001);
            c5457x.f22113m = c9233a562;
            concurrentHashMap.put(str8, c9233a562);
            interfaceC10723a3 = interfaceC10723a4;
            i12 = i162;
            c5457x2 = c5457x;
            enumC9062H43 = enumC9062H42;
            int i18222222 = ((C9233a5) obj).f38914d;
            int i19222222 = ((C9233a5) obj).f38916f;
            EnumC2975a enumC2975a4222222 = enumC2975a2;
            z8 = ((C9233a5) obj).f38915e;
        } catch (Throwable th7) {
            th = th7;
            interfaceC10723a2 = interfaceC10723a4;
            ((C10725c) interfaceC10723a2).m17201f(null);
            throw th;
        }
        c9293g5 = new C9293g5(this, abstractC3097c);
        Object obj22 = c9293g5.f39186z;
        enumC2975a = EnumC2975a.f10724m;
        i9 = c9293g5.f39175B;
        ConcurrentHashMap concurrentHashMap22 = f39875c;
        String str122 = "sort_by";
        String str132 = "include_adult";
        String str142 = "page";
        if (i9 != 0) {
        }
        c5457x = new C5457x();
        Object obj102 = concurrentHashMap22.get(str8);
        c5457x.f22113m = obj102;
        i11 = 1;
        if (i10 <= 1) {
        }
        String str272 = "discover/" + str7;
        C1329g c1329g32 = new C1329g();
        str9 = "discover/";
        c1329g32.put("page", "1");
        c1329g32.put("include_adult", "false");
        c1329g32.put("sort_by", enumC9062H44 != EnumC9062H4.f37939t ? "primary_release_date.desc" : "first_air_date.desc");
        if (num2 != null) {
        }
        C1329g m2804c32 = c1329g32.m2804c();
        c9293g5.f39176p = enumC9062H44;
        c9293g5.f39177q = str7;
        c9293g5.f39178r = num2;
        c9293g5.f39179s = str8;
        c9293g5.f39180t = interfaceC10723a;
        c9293g5.f39181u = c5457x;
        c9293g5.f39182v = i10;
        c9293g5.f39175B = 2;
        c9443w5 = this;
        enumC9062H42 = enumC9062H44;
        m15669p = m15669p(c9443w5, str272, m2804c32, c9293g5, 4);
        enumC2975a2 = enumC2975a;
        if (m15669p == enumC2975a2) {
        }
        JSONObject jSONObject32 = (JSONObject) m15669p;
        interfaceC10723a4 = interfaceC10723a;
        String str1722 = str6;
        int i1622 = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x003f  */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v8, types: [F6.z] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15677h(EnumC9062H4 enumC9062H4, C9132P2 c9132p2, AbstractC3097c abstractC3097c) {
        C9303h5 c9303h5;
        int i8;
        int i9;
        List list;
        C6897h c6897h;
        Object obj;
        String str;
        int size;
        int i10;
        C9214Y4 c9214y4;
        C9273e5 c9273e5;
        EnumC9062H4 enumC9062H42 = enumC9062H4;
        C9132P2 c9132p22 = c9132p2;
        if (abstractC3097c instanceof C9303h5) {
            c9303h5 = (C9303h5) abstractC3097c;
            int i11 = c9303h5.f39211u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9303h5.f39211u = i11 - Integer.MIN_VALUE;
                Object obj2 = c9303h5.f39209s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9303h5.f39211u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    EnumC9062H4 enumC9062H43 = EnumC9062H4.f37939t;
                    if (enumC9062H42 != enumC9062H43 && enumC9062H42 != EnumC9062H4.f37940u) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String str2 = enumC9062H42 == enumC9062H43 ? "movie" : "tv";
                    int i12 = c9132p22.f38350a % 10000000;
                    String str3 = enumC9062H42 == enumC9062H43 ? "external_ids,release_dates,credits" : "external_ids,credits";
                    String m7231q = AbstractC4069E1.m7231q(str2, i12, "/");
                    Map m16471y = AbstractC10303E.m16471y("append_to_response", str3);
                    c9303h5.f39206p = enumC9062H42;
                    c9303h5.f39207q = c9132p22;
                    c9303h5.f39208r = i12;
                    c9303h5.f39211u = 1;
                    obj2 = m15669p(this, m7231q, m16471y, c9303h5, 4);
                    if (obj2 == enumC2975a) {
                        return enumC2975a;
                    }
                    i9 = i12;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = c9303h5.f39208r;
                    c9132p22 = c9303h5.f39207q;
                    EnumC9062H4 enumC9062H44 = c9303h5.f39206p;
                    AbstractC4759u.m7881Y(obj2);
                    i9 = i13;
                    enumC9062H42 = enumC9062H44;
                }
                JSONObject jSONObject = (JSONObject) obj2;
                C9132P2 m15662b = m15662b(jSONObject, enumC9062H42, c9132p22.f38351b);
                C10835o c10835o = f39876d;
                int i14 = c9132p22.f38350a;
                c10835o.m17403c(new Integer(i14), m15662b);
                int i15 = 0;
                if (enumC9062H42 != EnumC9062H4.f37940u) {
                    List<JSONObject> m15670q = m15670q(jSONObject.optJSONArray("seasons"));
                    list = new ArrayList();
                    for (JSONObject jSONObject2 : m15670q) {
                        int optInt = jSONObject2.optInt("season_number", -1);
                        if (optInt <= 0) {
                            c9273e5 = null;
                        } else {
                            String optString = jSONObject2.optString("name");
                            if (AbstractC7049p.m12354c1(optString)) {
                                optString = AbstractC10303E.m16467u(optInt, "Season ");
                            }
                            AbstractC5444k.m9027g(optString, "ifBlank(...)");
                            int optInt2 = jSONObject2.optInt("episode_count");
                            int i16 = optInt2 < 0 ? 0 : optInt2;
                            String optString2 = jSONObject2.optString("air_date");
                            AbstractC5444k.m9027g(optString2, "optString(...)");
                            String optString3 = jSONObject2.optString("poster_path");
                            AbstractC5444k.m9027g(optString3, "optString(...)");
                            c9273e5 = new C9273e5(optInt, i16, optString, optString2, m15667n(optString3));
                        }
                        if (c9273e5 != null) {
                            list.add(c9273e5);
                        }
                    }
                } else {
                    list = C1157z.f3959m;
                }
                String optString4 = jSONObject.optString("imdb_id");
                JSONObject optJSONObject = jSONObject.optJSONObject("external_ids");
                c6897h = new C6897h(new C6898i(AbstractC6904o.m12213z0(optString4, optJSONObject == null ? optJSONObject.optString("imdb_id") : null), false, new C0340b(21)));
                while (true) {
                    if (c6897h.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = c6897h.next();
                    if (f39882j.m12325e((CharSequence) obj)) {
                        break;
                    }
                }
                str = (String) obj;
                if (str != null) {
                    f39878f.m17403c(new Integer(i14), str);
                }
                if (str == null) {
                    str = "";
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject("credits");
                List<JSONObject> m15670q2 = m15670q(optJSONObject2 == null ? optJSONObject2.optJSONArray("cast") : null);
                ArrayList arrayList = new ArrayList();
                for (JSONObject jSONObject3 : m15670q2) {
                    int optInt3 = jSONObject3.optInt("id", i15);
                    String optString5 = jSONObject3.optString("name");
                    AbstractC5444k.m9027g(optString5, "optString(...)");
                    String obj3 = AbstractC7049p.m12333E1(optString5).toString();
                    if (optInt3 <= 0 || AbstractC7049p.m12354c1(obj3) || obj3.equals("null")) {
                        c9214y4 = null;
                    } else {
                        String optString6 = jSONObject3.optString("character");
                        if (AbstractC5444k.m9023c(optString6, "null")) {
                            optString6 = null;
                        }
                        if (optString6 == null) {
                            optString6 = "";
                        }
                        String optString7 = jSONObject3.optString("profile_path");
                        AbstractC5444k.m9027g(optString7, "optString(...)");
                        c9214y4 = new C9214Y4(optInt3, obj3, optString6, m15667n(optString7));
                    }
                    if (c9214y4 != null) {
                        arrayList.add(c9214y4);
                    }
                    i15 = 0;
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                size = arrayList.size();
                i10 = 0;
                while (i10 < size) {
                    Object obj4 = arrayList.get(i10);
                    i10++;
                    if (hashSet.add(Integer.valueOf(((C9214Y4) obj4).f38837a))) {
                        arrayList2.add(obj4);
                    }
                }
                return new C9223Z4(m15662b, i9, str, list, AbstractC1147p.m2326l1(arrayList2, 40));
            }
        }
        c9303h5 = new C9303h5(this, abstractC3097c);
        Object obj22 = c9303h5.f39209s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9303h5.f39211u;
        if (i8 != 0) {
        }
        JSONObject jSONObject4 = (JSONObject) obj22;
        C9132P2 m15662b2 = m15662b(jSONObject4, enumC9062H42, c9132p22.f38351b);
        C10835o c10835o2 = f39876d;
        int i142 = c9132p22.f38350a;
        c10835o2.m17403c(new Integer(i142), m15662b2);
        int i152 = 0;
        if (enumC9062H42 != EnumC9062H4.f37940u) {
        }
        String optString42 = jSONObject4.optString("imdb_id");
        JSONObject optJSONObject3 = jSONObject4.optJSONObject("external_ids");
        c6897h = new C6897h(new C6898i(AbstractC6904o.m12213z0(optString42, optJSONObject3 == null ? optJSONObject3.optString("imdb_id") : null), false, new C0340b(21)));
        while (true) {
            if (c6897h.hasNext()) {
            }
        }
        str = (String) obj;
        if (str != null) {
        }
        if (str == null) {
        }
        JSONObject optJSONObject22 = jSONObject4.optJSONObject("credits");
        List<JSONObject> m15670q22 = m15670q(optJSONObject22 == null ? optJSONObject22.optJSONArray("cast") : null);
        ArrayList arrayList3 = new ArrayList();
        while (r3.hasNext()) {
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList22 = new ArrayList();
        size = arrayList3.size();
        i10 = 0;
        while (i10 < size) {
        }
        return new C9223Z4(m15662b2, i9, str, list, AbstractC1147p.m2326l1(arrayList22, 40));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c6 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:12:0x0039, B:13:0x00ba, B:15:0x00c6, B:16:0x00ce), top: B:11:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [q7.a] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15678j(int i8, int i9, AbstractC3097c abstractC3097c) {
        C9313i5 c9313i5;
        EnumC2975a enumC2975a;
        int i10;
        C10725c c10725c;
        C0911j c0911j;
        ?? r52;
        long elapsedRealtime;
        C9205X4 c9205x4;
        Serializable m15680l;
        C0911j c0911j2;
        long j8;
        List list;
        List list2;
        int i11 = i8;
        int i12 = i9;
        try {
            if (abstractC3097c instanceof C9313i5) {
                c9313i5 = (C9313i5) abstractC3097c;
                int i13 = c9313i5.f39244w;
                if ((i13 & Integer.MIN_VALUE) != 0) {
                    c9313i5.f39244w = i13 - Integer.MIN_VALUE;
                    Object obj = c9313i5.f39242u;
                    enumC2975a = EnumC2975a.f10724m;
                    i10 = c9313i5.f39244w;
                    C10835o c10835o = f39880h;
                    if (i10 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C0911j c0911j3 = new C0911j(new Integer(i11), new Integer(i12));
                        InterfaceC10723a interfaceC10723a = f39881i[c0911j3.hashCode() & 31];
                        c9313i5.f39239r = c0911j3;
                        c9313i5.f39240s = interfaceC10723a;
                        c9313i5.f39237p = i11;
                        c9313i5.f39238q = i12;
                        c9313i5.f39244w = 1;
                        c10725c = (C10725c) interfaceC10723a;
                        if (c10725c.m17199d(c9313i5) != enumC2975a) {
                            c0911j = c0911j3;
                        }
                        return enumC2975a;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j8 = c9313i5.f39241t;
                        r52 = c9313i5.f39240s;
                        c0911j2 = c9313i5.f39239r;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            r52 = r52;
                            list2 = (List) obj;
                            if (!list2.isEmpty()) {
                                c10835o.m17403c(c0911j2, new C9205X4(j8, list2));
                            }
                            list = (List) obj;
                            c10725c = r52;
                            c10725c.m17201f(null);
                            return list;
                        } catch (Throwable th) {
                            th = th;
                            ((C10725c) r52).m17201f(null);
                            throw th;
                        }
                    }
                    int i14 = c9313i5.f39238q;
                    int i15 = c9313i5.f39237p;
                    ?? r62 = c9313i5.f39240s;
                    c0911j = c9313i5.f39239r;
                    AbstractC4759u.m7881Y(obj);
                    i12 = i14;
                    i11 = i15;
                    c10725c = r62;
                    elapsedRealtime = SystemClock.elapsedRealtime();
                    c9205x4 = (C9205X4) c10835o.m17402b(c0911j);
                    if (c9205x4 == null && elapsedRealtime - c9205x4.f38799a < 120000) {
                        list = c9205x4.f38800b;
                        c10725c.m17201f(null);
                        return list;
                    }
                    C9443w5 c9443w5 = f39873a;
                    c9313i5.f39239r = c0911j;
                    c9313i5.f39240s = c10725c;
                    c9313i5.f39241t = elapsedRealtime;
                    c9313i5.f39244w = 2;
                    m15680l = c9443w5.m15680l(i11, i12, c9313i5);
                    if (m15680l != enumC2975a) {
                        r52 = c10725c;
                        c0911j2 = c0911j;
                        obj = m15680l;
                        j8 = elapsedRealtime;
                        list2 = (List) obj;
                        if (!list2.isEmpty()) {
                        }
                        list = (List) obj;
                        c10725c = r52;
                        c10725c.m17201f(null);
                        return list;
                    }
                    return enumC2975a;
                }
            }
            elapsedRealtime = SystemClock.elapsedRealtime();
            c9205x4 = (C9205X4) c10835o.m17402b(c0911j);
            if (c9205x4 == null) {
            }
            C9443w5 c9443w52 = f39873a;
            c9313i5.f39239r = c0911j;
            c9313i5.f39240s = c10725c;
            c9313i5.f39241t = elapsedRealtime;
            c9313i5.f39244w = 2;
            m15680l = c9443w52.m15680l(i11, i12, c9313i5);
            if (m15680l != enumC2975a) {
            }
            return enumC2975a;
        } catch (Throwable th2) {
            th = th2;
            r52 = c10725c;
            ((C10725c) r52).m17201f(null);
            throw th;
        }
        c9313i5 = new C9313i5(this, abstractC3097c);
        Object obj2 = c9313i5.f39242u;
        enumC2975a = EnumC2975a.f10724m;
        i10 = c9313i5.f39244w;
        C10835o c10835o2 = f39880h;
        if (i10 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0072, code lost:
    
        if (r12.m17199d(r0) == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d9 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002f, B:13:0x00c4, B:17:0x00d9), top: B:11:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0084 A[Catch: all -> 0x008b, TryCatch #1 {all -> 0x008b, blocks: (B:32:0x0075, B:35:0x0084, B:38:0x0090), top: B:31:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r10v14, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r11v11, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15679k(EnumC9062H4 enumC9062H4, int i8, AbstractC3097c abstractC3097c) {
        C9323j5 c9323j5;
        int i9;
        C10725c c10725c;
        ?? r11;
        String str;
        int i10;
        try {
            if (abstractC3097c instanceof C9323j5) {
                c9323j5 = (C9323j5) abstractC3097c;
                int i11 = c9323j5.f39284u;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c9323j5.f39284u = i11 - Integer.MIN_VALUE;
                    Object obj = c9323j5.f39282s;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i9 = c9323j5.f39284u;
                    C10835o c10835o = f39878f;
                    if (i9 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        String str2 = (String) c10835o.m17402b(new Integer(i8));
                        if (str2 != null) {
                            return str2;
                        }
                        InterfaceC10723a interfaceC10723a = f39881i[i8 & 31];
                        c9323j5.f39279p = enumC9062H4;
                        c9323j5.f39280q = interfaceC10723a;
                        c9323j5.f39281r = i8;
                        c9323j5.f39284u = 1;
                        c10725c = (C10725c) interfaceC10723a;
                    } else {
                        if (i9 != 1) {
                            if (i9 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i10 = c9323j5.f39281r;
                            r11 = (InterfaceC10723a) c9323j5.f39279p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                r11 = r11;
                                String optString = ((JSONObject) obj).optString("imdb_id");
                                str = !f39882j.m12325e(optString) ? optString : null;
                                if (str == null) {
                                    c10835o.m17403c(new Integer(i10), str);
                                    c10725c = r11;
                                } else {
                                    c10725c = r11;
                                    str = null;
                                }
                                c10725c.m17201f(null);
                                return str;
                            } catch (Throwable th) {
                                th = th;
                                ((C10725c) r11).m17201f(null);
                                throw th;
                            }
                        }
                        i8 = c9323j5.f39281r;
                        ?? r10 = c9323j5.f39280q;
                        EnumC9062H4 enumC9062H42 = (EnumC9062H4) c9323j5.f39279p;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = r10;
                        enumC9062H4 = enumC9062H42;
                    }
                    str = (String) c10835o.m17402b(new Integer(i8));
                    if (str != null) {
                        c10725c.m17201f(null);
                        return str;
                    }
                    String str3 = enumC9062H4 == EnumC9062H4.f37939t ? "movie" : "tv";
                    c9323j5.f39279p = c10725c;
                    c9323j5.f39280q = null;
                    c9323j5.f39281r = i8;
                    c9323j5.f39284u = 2;
                    Object m15669p = m15669p(f39873a, str3 + "/" + (i8 % 10000000) + "/external_ids", null, c9323j5, 6);
                    if (m15669p != enumC2975a) {
                        C10725c c10725c2 = c10725c;
                        obj = m15669p;
                        i10 = i8;
                        r11 = c10725c2;
                        String optString2 = ((JSONObject) obj).optString("imdb_id");
                        if (!f39882j.m12325e(optString2)) {
                        }
                        if (str == null) {
                        }
                        c10725c.m17201f(null);
                        return str;
                    }
                    return enumC2975a;
                }
            }
            str = (String) c10835o.m17402b(new Integer(i8));
            if (str != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            r11 = c10725c;
            ((C10725c) r11).m17201f(null);
            throw th;
        }
        c9323j5 = new C9323j5(this, abstractC3097c);
        Object obj2 = c9323j5.f39282s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9323j5.f39284u;
        C10835o c10835o2 = f39878f;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m15680l(int i8, int i9, AbstractC3097c abstractC3097c) {
        C9333k5 c9333k5;
        int i10;
        C9243b5 c9243b5;
        if (abstractC3097c instanceof C9333k5) {
            c9333k5 = (C9333k5) abstractC3097c;
            int i11 = c9333k5.f39317r;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9333k5.f39317r = i11 - Integer.MIN_VALUE;
                Object obj = c9333k5.f39315p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c9333k5.f39317r;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9333k5.f39317r = 1;
                    obj = m15669p(this, "tv/" + i8 + "/season/" + i9, null, c9333k5, 6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                List<JSONObject> m15670q = m15670q(((JSONObject) obj).optJSONArray("episodes"));
                ArrayList arrayList = new ArrayList();
                for (JSONObject jSONObject : m15670q) {
                    int optInt = jSONObject.optInt("episode_number", -1);
                    if (optInt <= 0) {
                        c9243b5 = null;
                    } else {
                        String optString = jSONObject.optString("name");
                        if (AbstractC7049p.m12354c1(optString)) {
                            optString = AbstractC10303E.m16467u(optInt, "Episode ");
                        }
                        String str = optString;
                        AbstractC5444k.m9027g(str, "ifBlank(...)");
                        String optString2 = jSONObject.optString("overview");
                        AbstractC5444k.m9027g(optString2, "optString(...)");
                        String optString3 = jSONObject.optString("air_date");
                        AbstractC5444k.m9027g(optString3, "optString(...)");
                        String optString4 = jSONObject.optString("still_path");
                        AbstractC5444k.m9027g(optString4, "optString(...)");
                        String m15667n = m15667n(optString4);
                        int optInt2 = jSONObject.optInt("runtime");
                        c9243b5 = new C9243b5(optInt, optInt2 < 0 ? 0 : optInt2, str, optString2, optString3, m15667n);
                    }
                    if (c9243b5 != null) {
                        arrayList.add(c9243b5);
                    }
                }
                return arrayList;
            }
        }
        c9333k5 = new C9333k5(this, abstractC3097c);
        Object obj2 = c9333k5.f39315p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c9333k5.f39317r;
        if (i10 != 0) {
        }
        List<JSONObject> m15670q2 = m15670q(((JSONObject) obj2).optJSONArray("episodes"));
        ArrayList arrayList2 = new ArrayList();
        while (r12.hasNext()) {
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15681m(EnumC9062H4 enumC9062H4, C9132P2 c9132p2, AbstractC3097c abstractC3097c) {
        C9343l5 c9343l5;
        int i8;
        EnumC9062H4 enumC9062H42;
        C9443w5 c9443w5;
        int i9;
        int i10;
        if (abstractC3097c instanceof C9343l5) {
            c9343l5 = (C9343l5) abstractC3097c;
            int i11 = c9343l5.f39355u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9343l5.f39355u = i11 - Integer.MIN_VALUE;
                Object obj = c9343l5.f39353s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9343l5.f39355u;
                C10835o c10835o = f39877e;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9132P2 c9132p22 = (C9132P2) c10835o.m17402b(new Integer(c9132p2.f38350a));
                    if (c9132p22 != null) {
                        return c9132p22;
                    }
                    String m7231q = AbstractC4069E1.m7231q(enumC9062H4 == EnumC9062H4.f37939t ? "movie" : "tv", c9132p2.f38350a % 10000000, "/");
                    c9343l5.f39350p = enumC9062H4;
                    c9343l5.f39351q = c9132p2;
                    c9343l5.f39352r = this;
                    c9343l5.f39355u = 1;
                    obj = m15669p(this, m7231q, null, c9343l5, 2);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    enumC9062H42 = enumC9062H4;
                    c9443w5 = this;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9443w5 = c9343l5.f39352r;
                    c9132p2 = c9343l5.f39351q;
                    enumC9062H42 = c9343l5.f39350p;
                    AbstractC4759u.m7881Y(obj);
                }
                int i12 = c9132p2.f38351b;
                c9443w5.getClass();
                C9132P2 m15662b = m15662b((JSONObject) obj, enumC9062H42, i12);
                i9 = m15662b.f38350a;
                i10 = c9132p2.f38350a;
                if (i9 == i10) {
                    throw new IllegalStateException("Title identity changed");
                }
                c10835o.m17403c(new Integer(i10), m15662b);
                return m15662b;
            }
        }
        c9343l5 = new C9343l5(this, abstractC3097c);
        Object obj2 = c9343l5.f39353s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9343l5.f39355u;
        C10835o c10835o2 = f39877e;
        if (i8 != 0) {
        }
        int i122 = c9132p2.f38351b;
        c9443w5.getClass();
        C9132P2 m15662b2 = m15662b((JSONObject) obj2, enumC9062H42, i122);
        i9 = m15662b2.f38350a;
        i10 = c9132p2.f38350a;
        if (i9 == i10) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m15682r(EnumC9062H4 enumC9062H4, String str, Map map, AbstractC3097c abstractC3097c) {
        C9407s5 c9407s5;
        int i8;
        JSONArray optJSONArray;
        int i9;
        int size;
        Object m7903z;
        if (abstractC3097c instanceof C9407s5) {
            c9407s5 = (C9407s5) abstractC3097c;
            int i10 = c9407s5.f39739s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9407s5.f39739s = i10 - Integer.MIN_VALUE;
                Object obj = c9407s5.f39737q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9407s5.f39739s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9407s5.f39736p = enumC9062H4;
                    c9407s5.f39739s = 1;
                    obj = m15669p(this, str, map, c9407s5, 4);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    enumC9062H4 = c9407s5.f39736p;
                    AbstractC4759u.m7881Y(obj);
                }
                optJSONArray = ((JSONObject) obj).optJSONArray("results");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                List m15670q = m15670q(optJSONArray);
                ArrayList arrayList = new ArrayList();
                i9 = 0;
                int i11 = 0;
                for (Object obj2 : m15670q) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    try {
                        m7903z = m15662b((JSONObject) obj2, enumC9062H4, i12);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    C9132P2 c9132p2 = (C9132P2) (m7903z instanceof C0913l ? null : m7903z);
                    if (c9132p2 != null) {
                        arrayList.add(c9132p2);
                    }
                    i11 = i12;
                }
                ArrayList arrayList2 = new ArrayList();
                size = arrayList.size();
                while (i9 < size) {
                    Object obj3 = arrayList.get(i9);
                    i9++;
                    C9132P2 c9132p22 = (C9132P2) obj3;
                    if (!AbstractC7049p.m12354c1(c9132p22.f38352c) && !AbstractC7049p.m12354c1(c9132p22.f38361l)) {
                        arrayList2.add(obj3);
                    }
                }
                return arrayList2;
            }
        }
        c9407s5 = new C9407s5(this, abstractC3097c);
        Object obj4 = c9407s5.f39737q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9407s5.f39739s;
        if (i8 != 0) {
        }
        optJSONArray = ((JSONObject) obj4).optJSONArray("results");
        if (optJSONArray == null) {
        }
        List m15670q2 = m15670q(optJSONArray);
        ArrayList arrayList3 = new ArrayList();
        i9 = 0;
        int i112 = 0;
        while (r6.hasNext()) {
        }
        ArrayList arrayList22 = new ArrayList();
        size = arrayList3.size();
        while (i9 < size) {
        }
        return arrayList22;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x006f, code lost:
    
        if (r12.m17199d(r1) == r2) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080 A[Catch: all -> 0x00c8, TRY_LEAVE, TryCatch #1 {all -> 0x00c8, blocks: (B:26:0x0072, B:29:0x0080), top: B:25:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r3v9, types: [q7.a] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15683u(int i8, AbstractC3097c abstractC3097c) {
        C9416t5 c9416t5;
        int i9;
        C10725c c10725c;
        ?? r12;
        C9253c5 c9253c5;
        C9443w5 c9443w5;
        try {
            if (abstractC3097c instanceof C9416t5) {
                c9416t5 = (C9416t5) abstractC3097c;
                int i10 = c9416t5.f39767u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c9416t5.f39767u = i10 - Integer.MIN_VALUE;
                    Object obj = c9416t5.f39765s;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i9 = c9416t5.f39767u;
                    C10835o c10835o = f39879g;
                    if (i9 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (i8 <= 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        C9253c5 c9253c52 = (C9253c5) c10835o.m17402b(new Integer(i8));
                        if (c9253c52 != null) {
                            return c9253c52;
                        }
                        InterfaceC10723a interfaceC10723a = f39881i[i8 & 31];
                        c9416t5.f39763q = interfaceC10723a;
                        c9416t5.f39762p = i8;
                        c9416t5.f39767u = 1;
                        c10725c = (C10725c) interfaceC10723a;
                    } else {
                        if (i9 != 1) {
                            if (i9 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i8 = c9416t5.f39762p;
                            c9443w5 = c9416t5.f39764r;
                            r12 = c9416t5.f39763q;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                r12 = r12;
                                c9443w5.getClass();
                                c9253c5 = m15671s((JSONObject) obj);
                                c10835o.m17403c(new Integer(i8), c9253c5);
                                c10725c = r12;
                                c10725c.m17201f(null);
                                return c9253c5;
                            } catch (Throwable th) {
                                th = th;
                                ((C10725c) r12).m17201f(null);
                                throw th;
                            }
                        }
                        i8 = c9416t5.f39762p;
                        ?? r3 = c9416t5.f39763q;
                        AbstractC4759u.m7881Y(obj);
                        c10725c = r3;
                    }
                    c9253c5 = (C9253c5) c10835o.m17402b(new Integer(i8));
                    if (c9253c5 == null) {
                        c10725c.m17201f(null);
                        return c9253c5;
                    }
                    C9443w5 c9443w52 = f39873a;
                    Map m2225d0 = AbstractC1125G.m2225d0(new C0911j("append_to_response", "combined_credits"));
                    c9416t5.f39763q = c10725c;
                    c9416t5.f39764r = c9443w52;
                    c9416t5.f39762p = i8;
                    c9416t5.f39767u = 2;
                    Object m15669p = m15669p(c9443w52, "person/" + i8, m2225d0, c9416t5, 4);
                    if (m15669p != enumC2975a) {
                        r12 = c10725c;
                        obj = m15669p;
                        c9443w5 = c9443w52;
                        c9443w5.getClass();
                        c9253c5 = m15671s((JSONObject) obj);
                        c10835o.m17403c(new Integer(i8), c9253c5);
                        c10725c = r12;
                        c10725c.m17201f(null);
                        return c9253c5;
                    }
                    return enumC2975a;
                }
            }
            c9253c5 = (C9253c5) c10835o.m17402b(new Integer(i8));
            if (c9253c5 == null) {
            }
        } catch (Throwable th2) {
            th = th2;
            r12 = c10725c;
            ((C10725c) r12).m17201f(null);
            throw th;
        }
        c9416t5 = new C9416t5(this, abstractC3097c);
        Object obj2 = c9416t5.f39765s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9416t5.f39767u;
        C10835o c10835o2 = f39879g;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15684w(EnumC9062H4 enumC9062H4, int i8, AbstractC3097c abstractC3097c) {
        C9425u5 c9425u5;
        int i9;
        EnumC9062H4 enumC9062H42;
        C9443w5 c9443w5;
        if (abstractC3097c instanceof C9425u5) {
            c9425u5 = (C9425u5) abstractC3097c;
            int i10 = c9425u5.f39798u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9425u5.f39798u = i10 - Integer.MIN_VALUE;
                Object obj = c9425u5.f39796s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9425u5.f39798u;
                C10835o c10835o = f39876d;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9132P2 c9132p2 = (C9132P2) c10835o.m17402b(new Integer(i8));
                    if (c9132p2 != null) {
                        return c9132p2;
                    }
                    String m7231q = AbstractC4069E1.m7231q(enumC9062H4 == EnumC9062H4.f37939t ? "movie" : "tv", i8 % 10000000, "/");
                    c9425u5.f39793p = enumC9062H4;
                    c9425u5.f39794q = this;
                    c9425u5.f39795r = i8;
                    c9425u5.f39798u = 1;
                    obj = m15669p(this, m7231q, null, c9425u5, 6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    enumC9062H42 = enumC9062H4;
                    c9443w5 = this;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c9425u5.f39795r;
                    c9443w5 = c9425u5.f39794q;
                    enumC9062H42 = c9425u5.f39793p;
                    AbstractC4759u.m7881Y(obj);
                }
                c9443w5.getClass();
                C9132P2 m15662b = m15662b((JSONObject) obj, enumC9062H42, 0);
                c10835o.m17403c(new Integer(i8), m15662b);
                return m15662b;
            }
        }
        c9425u5 = new C9425u5(this, abstractC3097c);
        Object obj2 = c9425u5.f39796s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9425u5.f39798u;
        C10835o c10835o2 = f39876d;
        if (i9 != 0) {
        }
        c9443w5.getClass();
        C9132P2 m15662b2 = m15662b((JSONObject) obj2, enumC9062H42, 0);
        c10835o2.m17403c(new Integer(i8), m15662b2);
        return m15662b2;
    }

    /* renamed from: x */
    public final Serializable m15685x(EnumC9062H4 enumC9062H4, LocalDate localDate, C9602B4 c9602b4) {
        EnumC9062H4 enumC9062H42 = EnumC9062H4.f37939t;
        if (enumC9062H4 != enumC9062H42 && enumC9062H4 != EnumC9062H4.f37940u) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        String localDate2 = localDate.toString();
        AbstractC5444k.m9027g(localDate2, "toString(...)");
        return m15682r(enumC9062H4, enumC9062H4 == enumC9062H42 ? "discover/movie" : "discover/tv", enumC9062H4 == enumC9062H42 ? AbstractC1125G.m2226e0(new C0911j("primary_release_date.gte", localDate2), new C0911j("primary_release_date.lte", localDate2), new C0911j("sort_by", "popularity.desc"), new C0911j("include_adult", "false")) : AbstractC1125G.m2226e0(new C0911j("air_date.gte", localDate2), new C0911j("air_date.lte", localDate2), new C0911j("sort_by", "popularity.desc"), new C0911j("include_adult", "false")), c9602b4);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:19|20))(3:21|22|(1:24))|11|12|(2:14|15)(1:17)))|27|6|7|(0)(0)|11|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0027, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        r8 = p174U3.AbstractC4759u.m7903z(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15686y(EnumC9062H4 enumC9062H4, String str, Map map, AbstractC3097c abstractC3097c) {
        C9434v5 c9434v5;
        int i8;
        if (abstractC3097c instanceof C9434v5) {
            c9434v5 = (C9434v5) abstractC3097c;
            int i9 = c9434v5.f39836r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9434v5.f39836r = i9 - Integer.MIN_VALUE;
                Object obj = c9434v5.f39834p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9434v5.f39836r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9434v5.f39836r = 1;
                    obj = m15682r(enumC9062H4, str, map, c9434v5);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                Object m7903z = (List) obj;
                return !(m7903z instanceof C0913l) ? C1157z.f3959m : m7903z;
            }
        }
        c9434v5 = new C9434v5(this, abstractC3097c);
        Object obj2 = c9434v5.f39834p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9434v5.f39836r;
        if (i8 != 0) {
        }
        Object m7903z2 = (List) obj2;
        if (!(m7903z2 instanceof C0913l)) {
        }
    }
}

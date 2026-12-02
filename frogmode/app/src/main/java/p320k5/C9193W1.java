package p320k5;

import android.content.Context;
import android.os.SystemClock;
import android.support.v4.media.session.C6062z;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p188W.C5112U;
import p188W.C5136g0;
import p193W4.C5257D0;
import p193W4.C5379n2;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p277g0.C7368u;
import p288h2.C7541b;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p300i5.C8077d6;
import p304j$.time.LocalDate;
import p304j$.util.Map;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p357o7.C10363e;
import p357o7.ExecutorC10362d;
import p423w7.C11862s;

/* renamed from: k5.W1 */
/* loaded from: classes3.dex */
public final class C9193W1 {

    /* renamed from: A */
    public final C5136g0 f38716A;

    /* renamed from: B */
    public final C5136g0 f38717B;

    /* renamed from: C */
    public final List f38718C;

    /* renamed from: D */
    public final C5136g0 f38719D;

    /* renamed from: E */
    public LinkedHashMap f38720E;

    /* renamed from: F */
    public final C5083F f38721F;

    /* renamed from: G */
    public final C5083F f38722G;

    /* renamed from: H */
    public final C5083F f38723H;

    /* renamed from: I */
    public final C5083F f38724I;

    /* renamed from: J */
    public final C5136g0 f38725J;

    /* renamed from: K */
    public final C5083F f38726K;

    /* renamed from: a */
    public final EnumC9062H4 f38727a;

    /* renamed from: b */
    public final Context f38728b;

    /* renamed from: c */
    public final C10207e f38729c;

    /* renamed from: d */
    public final C5136g0 f38730d;

    /* renamed from: e */
    public final C5136g0 f38731e;

    /* renamed from: f */
    public final C6062z f38732f;

    /* renamed from: g */
    public InterfaceC5042c f38733g;

    /* renamed from: h */
    public C7636F0 f38734h;

    /* renamed from: i */
    public final C7636F0 f38735i;

    /* renamed from: j */
    public C7636F0 f38736j;

    /* renamed from: k */
    public long f38737k;

    /* renamed from: l */
    public int f38738l;

    /* renamed from: m */
    public final C5136g0 f38739m;

    /* renamed from: n */
    public int f38740n;

    /* renamed from: o */
    public final C5136g0 f38741o;

    /* renamed from: p */
    public C7541b f38742p;

    /* renamed from: q */
    public int f38743q;

    /* renamed from: r */
    public final LinkedHashMap f38744r;

    /* renamed from: s */
    public final C5136g0 f38745s;

    /* renamed from: t */
    public final C5136g0 f38746t;

    /* renamed from: u */
    public final C5136g0 f38747u;

    /* renamed from: v */
    public final C5136g0 f38748v;

    /* renamed from: w */
    public final C5136g0 f38749w;

    /* renamed from: x */
    public final C5136g0 f38750x;

    /* renamed from: y */
    public final C5136g0 f38751y;

    /* renamed from: z */
    public final C5136g0 f38752z;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x045f A[LOOP:0: B:11:0x0459->B:13:0x045f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0411 A[Catch: all -> 0x0346, TRY_LEAVE, TryCatch #1 {all -> 0x0346, blocks: (B:146:0x02a1, B:149:0x02c3, B:150:0x02d8, B:152:0x02dc, B:156:0x0411, B:160:0x02f2, B:164:0x0301, B:169:0x031a, B:171:0x0320, B:172:0x0334, B:174:0x0338, B:177:0x0342, B:182:0x0349, B:184:0x0355, B:186:0x0369, B:195:0x0381, B:198:0x038d, B:202:0x03ab, B:204:0x03b7, B:207:0x03d0, B:227:0x0420, B:228:0x0423, B:148:0x02ba, B:224:0x041e), top: B:145:0x02a1, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0414 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018b A[Catch: all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:64:0x0118, B:65:0x0120, B:67:0x0132, B:71:0x0123, B:73:0x013e, B:75:0x014d, B:77:0x0160, B:81:0x016b, B:85:0x0179, B:87:0x018b, B:88:0x0194, B:91:0x01aa, B:93:0x01dc, B:97:0x01ec, B:105:0x0219, B:106:0x021e, B:122:0x0228, B:123:0x022b, B:39:0x007a, B:119:0x0226), top: B:38:0x007a, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x044e  */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v1, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v29, types: [java.lang.Object, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C9193W1(Context context, EnumC9062H4 enumC9062H4) {
        C1157z c1157z;
        C1157z m7903z;
        C1157z c1157z2;
        C6433e c6433e;
        ?? r12;
        String str;
        String str2;
        C9132P2 c9132p2;
        Object obj;
        String str3;
        C1157z c1157z3;
        Object obj2;
        List m2345h0;
        EnumC9062H4 enumC9062H42;
        EnumC9062H4 enumC9062H43;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        this.f38727a = enumC9062H4;
        Context applicationContext = context.getApplicationContext();
        this.f38728b = applicationContext;
        this.f38729c = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));
        int ordinal = enumC9062H4.ordinal();
        C1157z c1157z4 = C1157z.f3959m;
        String str4 = "score";
        String str5 = "genres";
        switch (ordinal) {
            case 0:
                c1157z = c1157z4;
                String str6 = "score";
                C9256c8 c9256c8 = C9256c8.f39014a;
                AbstractC5444k.m9027g(applicationContext, "appContext");
                try {
                    InputStream open = applicationContext.getAssets().open("skeleton_anime_seed.json");
                    AbstractC5444k.m9027g(open, "open(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open, AbstractC7034a.f28352a), 8192);
                    try {
                        JSONArray jSONArray = new JSONArray(AbstractC3487a.m6318Y(bufferedReader));
                        bufferedReader.close();
                        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                        m7903z = new ArrayList();
                        C6433e it = m6345m0.iterator();
                        while (it.f25940o) {
                            int mo2221a = it.mo2221a();
                            JSONObject optJSONObject = jSONArray.optJSONObject(mo2221a);
                            if (optJSONObject != null) {
                                int optInt = optJSONObject.optInt("id");
                                Integer valueOf = Integer.valueOf(optInt);
                                if (optInt <= 0) {
                                    valueOf = null;
                                }
                                if (valueOf != null) {
                                    int intValue = valueOf.intValue();
                                    String optString = optJSONObject.optString("title");
                                    AbstractC5444k.m9025e(optString);
                                    String str7 = !AbstractC7049p.m12354c1(optString) ? optString : null;
                                    if (str7 != null) {
                                        JSONArray optJSONArray = optJSONObject.optJSONArray(str5);
                                        if (optJSONArray != null) {
                                            C6434f m6345m02 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                                            ArrayList arrayList = new ArrayList();
                                            C6433e it2 = m6345m02.iterator();
                                            c6433e = it;
                                            while (it2.f25940o) {
                                                String optString2 = optJSONArray.optString(it2.mo2221a());
                                                if (optString2 != null) {
                                                    arrayList.add(optString2);
                                                }
                                            }
                                            r12 = new ArrayList();
                                            int size = arrayList.size();
                                            int i8 = 0;
                                            while (i8 < size) {
                                                String str8 = str5;
                                                Object obj3 = arrayList.get(i8);
                                                i8++;
                                                if (!AbstractC7049p.m12354c1((String) obj3)) {
                                                    r12.add(obj3);
                                                }
                                                str5 = str8;
                                            }
                                        } else {
                                            c6433e = it;
                                            r12 = 0;
                                        }
                                        str = str5;
                                        C1157z c1157z5 = r12 == 0 ? c1157z : r12;
                                        int i9 = mo2221a + 1;
                                        String str9 = (String) AbstractC1147p.m2301M0(c1157z5);
                                        String str10 = str9 == null ? "Other" : str9;
                                        String optString3 = optJSONObject.optString("format", "TV");
                                        AbstractC5444k.m9027g(optString3, "optString(...)");
                                        int optInt2 = optJSONObject.optInt("year");
                                        Integer valueOf2 = Integer.valueOf(optInt2);
                                        if (optInt2 <= 1900) {
                                            valueOf2 = null;
                                        }
                                        int intValue2 = valueOf2 != null ? valueOf2.intValue() : 0;
                                        str2 = str6;
                                        int m6301E = AbstractC3487a.m6301E(optJSONObject.optInt(str2), 0, 100);
                                        int optInt3 = optJSONObject.optInt("episodes");
                                        int i10 = optInt3 < 1 ? 1 : optInt3;
                                        boolean m9023c = AbstractC5444k.m9023c(optJSONObject.optString("status"), "FINISHED");
                                        int m15186q = AbstractC9053G4.m15186q(intValue, 1);
                                        String optString4 = optJSONObject.optString("poster");
                                        AbstractC5444k.m9027g(optString4, "optString(...)");
                                        c9132p2 = new C9132P2(intValue, i9, str7, str10, optString3, intValue2, m6301E, i10, 24, m9023c, m15186q, optString4, null, null, c1157z5, null, null, null, AbstractC5444k.m9023c(optJSONObject.optString("status"), "NOT_YET_RELEASED"), false, null, 16494592);
                                        if (c9132p2 == null) {
                                            m7903z.add(c9132p2);
                                        }
                                        it = c6433e;
                                        str6 = str2;
                                        str5 = str;
                                    }
                                }
                            }
                            c6433e = it;
                            str = str5;
                            str2 = str6;
                            c9132p2 = null;
                            if (c9132p2 == null) {
                            }
                            it = c6433e;
                            str6 = str2;
                            str5 = str;
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                c1157z2 = m7903z instanceof C0913l ? c1157z : m7903z;
                C5112U c5112u = C5112U.f20651r;
                this.f38730d = AbstractC5157r.m8564S(c1157z2, c5112u);
                List m15346n = m15346n();
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m15346n, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0 < 16 ? 16 : m2224c0);
                for (Object obj4 : m15346n) {
                    linkedHashMap.put(Integer.valueOf(((C9132P2) obj4).f38350a), obj4);
                }
                this.f38731e = AbstractC5157r.m8564S(linkedHashMap, c5112u);
                this.f38732f = new C6062z(28);
                this.f38733g = C9166T1.f38551n;
                Boolean bool = Boolean.FALSE;
                this.f38739m = AbstractC5157r.m8564S(bool, c5112u);
                this.f38741o = AbstractC5157r.m8564S(null, c5112u);
                this.f38744r = new LinkedHashMap();
                C1157z c1157z6 = c1157z;
                this.f38745s = AbstractC5157r.m8564S(c1157z6, c5112u);
                this.f38746t = AbstractC5157r.m8564S("", c5112u);
                this.f38747u = AbstractC5157r.m8564S(bool, c5112u);
                this.f38748v = AbstractC5157r.m8564S(bool, c5112u);
                this.f38749w = AbstractC5157r.m8564S(bool, c5112u);
                this.f38750x = AbstractC5157r.m8564S(null, c5112u);
                this.f38751y = AbstractC5157r.m8564S(bool, c5112u);
                this.f38752z = AbstractC5157r.m8564S(null, c5112u);
                this.f38716A = AbstractC5157r.m8564S(null, c5112u);
                this.f38717B = AbstractC5157r.m8564S(null, c5112u);
                switch (this.f38727a.ordinal()) {
                    case 0:
                    case 1:
                        m2345h0 = AbstractC1148q.m2345h0("Action", "Adventure", "Comedy", "Drama", "Ecchi", "Fantasy", "Horror", "Mahou Shoujo", "Mecha", "Music", "Mystery", "Psychological", "Romance", "Sci-Fi", "Slice of Life", "Sports", "Supernatural", "Thriller");
                        break;
                    case 2:
                        m2345h0 = AbstractC1148q.m2345h0("Action", "Adventure", "Animation", "Comedy", "Crime", "Documentary", "Drama", "Family", "Fantasy", "History", "Horror", "Music", "Mystery", "Romance", "Science Fiction", "TV Movie", "Thriller", "War", "Western");
                        break;
                    case 3:
                        m2345h0 = AbstractC1148q.m2345h0("Action & Adventure", "Animation", "Comedy", "Crime", "Documentary", "Drama", "Family", "Kids", "Mystery", "News", "Reality", "Sci-Fi & Fantasy", "Soap", "Talk", "War & Politics", "Western");
                        break;
                    case 4:
                        m2345h0 = AbstractC1148q.m2345h0("General", "News", "Sports", "Entertainment", "Movies", "Kids", "Music", "Documentary", "Lifestyle", "Business", "Education", "Religious");
                        break;
                    case 5:
                        m2345h0 = AbstractC1148q.m2345h0("Reality", "Hentai", "Models");
                        break;
                    case 6:
                        m2345h0 = C9466z1.f39970d;
                        break;
                    case 7:
                        m2345h0 = C9466z1.f39972f;
                        break;
                    default:
                        throw new C0907f();
                }
                this.f38718C = m2345h0;
                this.f38719D = AbstractC5157r.m8564S(m15344k(m15346n()), c5112u);
                this.f38720E = m15337l(m15346n());
                enumC9062H42 = this.f38727a;
                enumC9062H43 = EnumC9062H4.f37942w;
                if (enumC9062H42 == enumC9062H43) {
                    this.f38735i = AbstractC7635F.m13243x(this.f38729c, null, null, new C9041F1(this, null), 3);
                }
                int i11 = 0;
                if (this.f38727a != enumC9062H43) {
                    m15353w(false);
                }
                this.f38721F = AbstractC5157r.m8552G(new C9014C1(this, i11));
                this.f38722G = AbstractC5157r.m8552G(new C9014C1(this, 1));
                this.f38723H = AbstractC5157r.m8552G(new C9014C1(this, 2));
                this.f38724I = AbstractC5157r.m8552G(new C9014C1(this, 3));
                this.f38725J = AbstractC5157r.m8564S(c1157z6, c5112u);
                this.f38726K = AbstractC5157r.m8552G(new C9014C1(this, 4));
                return;
            case 1:
                c1157z = c1157z4;
                C9256c8 c9256c82 = C9256c8.f39014a;
                AbstractC5444k.m9027g(applicationContext, "appContext");
                C5257D0 c5257d0 = C5257D0.f21180a;
                List<C5379n2> m8768p = C5257D0.m8768p(applicationContext);
                for (C5379n2 c5379n2 : m8768p) {
                    C9256c8.f39016c.put(Integer.valueOf(c5379n2.f21844a), c5379n2);
                }
                c1157z2 = new ArrayList(AbstractC1149r.m2354q0(m8768p, 10));
                int i12 = 0;
                for (Object obj5 : m8768p) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C9256c8 c9256c83 = C9256c8.f39014a;
                    c1157z2.add(C9256c8.m15397d((C5379n2) obj5, i13));
                    i12 = i13;
                }
                C5112U c5112u2 = C5112U.f20651r;
                this.f38730d = AbstractC5157r.m8564S(c1157z2, c5112u2);
                List m15346n2 = m15346n();
                int m2224c02 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m15346n2, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c02 < 16 ? 16 : m2224c02);
                while (r1.hasNext()) {
                }
                this.f38731e = AbstractC5157r.m8564S(linkedHashMap2, c5112u2);
                this.f38732f = new C6062z(28);
                this.f38733g = C9166T1.f38551n;
                Boolean bool2 = Boolean.FALSE;
                this.f38739m = AbstractC5157r.m8564S(bool2, c5112u2);
                this.f38741o = AbstractC5157r.m8564S(null, c5112u2);
                this.f38744r = new LinkedHashMap();
                C1157z c1157z62 = c1157z;
                this.f38745s = AbstractC5157r.m8564S(c1157z62, c5112u2);
                this.f38746t = AbstractC5157r.m8564S("", c5112u2);
                this.f38747u = AbstractC5157r.m8564S(bool2, c5112u2);
                this.f38748v = AbstractC5157r.m8564S(bool2, c5112u2);
                this.f38749w = AbstractC5157r.m8564S(bool2, c5112u2);
                this.f38750x = AbstractC5157r.m8564S(null, c5112u2);
                this.f38751y = AbstractC5157r.m8564S(bool2, c5112u2);
                this.f38752z = AbstractC5157r.m8564S(null, c5112u2);
                this.f38716A = AbstractC5157r.m8564S(null, c5112u2);
                this.f38717B = AbstractC5157r.m8564S(null, c5112u2);
                switch (this.f38727a.ordinal()) {
                }
                this.f38718C = m2345h0;
                this.f38719D = AbstractC5157r.m8564S(m15344k(m15346n()), c5112u2);
                this.f38720E = m15337l(m15346n());
                enumC9062H42 = this.f38727a;
                enumC9062H43 = EnumC9062H4.f37942w;
                if (enumC9062H42 == enumC9062H43) {
                }
                int i112 = 0;
                if (this.f38727a != enumC9062H43) {
                }
                this.f38721F = AbstractC5157r.m8552G(new C9014C1(this, i112));
                this.f38722G = AbstractC5157r.m8552G(new C9014C1(this, 1));
                this.f38723H = AbstractC5157r.m8552G(new C9014C1(this, 2));
                this.f38724I = AbstractC5157r.m8552G(new C9014C1(this, 3));
                this.f38725J = AbstractC5157r.m8564S(c1157z62, c5112u2);
                this.f38726K = AbstractC5157r.m8552G(new C9014C1(this, 4));
                return;
            case 2:
            case 3:
                C9443w5 c9443w5 = C9443w5.f39873a;
                AbstractC5444k.m9027g(applicationContext, "appContext");
                try {
                    InputStream open2 = applicationContext.getAssets().open("skeleton_movie_tv_seed.json");
                    AbstractC5444k.m9027g(open2, "open(...)");
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(open2, AbstractC7034a.f28352a), 8192);
                    try {
                        try {
                            JSONArray jSONArray2 = new JSONArray(AbstractC3487a.m6318Y(bufferedReader2));
                            bufferedReader2.close();
                            String str11 = enumC9062H4 == EnumC9062H4.f37939t ? "movie" : "tv";
                            List m15670q = C9443w5.m15670q(jSONArray2);
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it3 = m15670q.iterator();
                            while (it3.hasNext()) {
                                Object next = it3.next();
                                Iterator it4 = it3;
                                if (AbstractC5444k.m9023c(((JSONObject) next).optString("mode"), str11)) {
                                    arrayList2.add(next);
                                }
                                it3 = it4;
                            }
                            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                            int size2 = arrayList2.size();
                            int i14 = 0;
                            int i15 = 0;
                            while (i15 < size2) {
                                Object obj6 = arrayList2.get(i15);
                                int i16 = i15 + 1;
                                int i17 = i14 + 1;
                                if (i14 < 0) {
                                    AbstractC1148q.m2353p0();
                                    throw null;
                                }
                                JSONObject jSONObject = (JSONObject) obj6;
                                int i18 = size2;
                                int i19 = jSONObject.getInt("id");
                                List m15668o = C9443w5.m15668o(jSONObject.optJSONArray("genres"));
                                ArrayList arrayList4 = arrayList2;
                                ArrayList arrayList5 = new ArrayList();
                                Iterator it5 = m15668o.iterator();
                                while (it5.hasNext()) {
                                    int intValue3 = ((Number) it5.next()).intValue();
                                    int i20 = i16;
                                    if (enumC9062H4 == EnumC9062H4.f37939t) {
                                        c1157z3 = c1157z4;
                                        obj2 = C9443w5.f39883k.get(Integer.valueOf(intValue3));
                                    } else {
                                        c1157z3 = c1157z4;
                                        obj2 = C9443w5.f39884l.get(Integer.valueOf(intValue3));
                                    }
                                    String str12 = (String) obj2;
                                    if (str12 != null) {
                                        arrayList5.add(str12);
                                    }
                                    i16 = i20;
                                    c1157z4 = c1157z3;
                                }
                                int i21 = i16;
                                C1157z c1157z7 = c1157z4;
                                int i22 = enumC9062H4.f37946m;
                                int i23 = (10000000 * i22) + i19;
                                String string = jSONObject.getString("title");
                                AbstractC5444k.m9027g(string, "getString(...)");
                                String str13 = (String) AbstractC1147p.m2301M0(arrayList5);
                                if (str13 == null) {
                                    if (enumC9062H4 == EnumC9062H4.f37939t) {
                                        str13 = "Movie";
                                    } else {
                                        str3 = "TV";
                                        EnumC9062H4 enumC9062H44 = EnumC9062H4.f37939t;
                                        String str14 = enumC9062H4 != enumC9062H44 ? "MOVIE" : "TV SERIES";
                                        String optString5 = jSONObject.optString("date");
                                        AbstractC5444k.m9027g(optString5, "optString(...)");
                                        Integer m12394L0 = AbstractC7056w.m12394L0(AbstractC7049p.m12332D1(4, optString5));
                                        int intValue4 = m12394L0 == null ? m12394L0.intValue() : 0;
                                        String str15 = str4;
                                        int m6301E2 = AbstractC3487a.m6301E(jSONObject.optInt(str4), 0, 100);
                                        int i24 = enumC9062H4 != enumC9062H44 ? 0 : 45;
                                        int m15186q2 = AbstractC9053G4.m15186q(i19, i22);
                                        String optString6 = jSONObject.optString("poster");
                                        AbstractC5444k.m9027g(optString6, "optString(...)");
                                        String m15667n = C9443w5.m15667n(optString6);
                                        String optString7 = jSONObject.optString("backdrop");
                                        AbstractC5444k.m9027g(optString7, "optString(...)");
                                        String m15663c = C9443w5.m15663c(optString7);
                                        String optString8 = jSONObject.optString("overview");
                                        AbstractC5444k.m9027g(optString8, "optString(...)");
                                        String optString9 = jSONObject.optString("date");
                                        AbstractC5444k.m9027g(optString9, "optString(...)");
                                        LocalDate m15191v = AbstractC9053G4.m15191v(optString9);
                                        arrayList3.add(new C9132P2(i23, i17, string, str3, str14, intValue4, m6301E2, 1, i24, false, m15186q2, m15667n, m15663c, optString8, arrayList5, null, null, null, m15191v == null && m15191v.isAfter(LocalDate.now()), false, null, 16482304));
                                        size2 = i18;
                                        i14 = i17;
                                        arrayList2 = arrayList4;
                                        i15 = i21;
                                        c1157z4 = c1157z7;
                                        str4 = str15;
                                    }
                                }
                                str3 = str13;
                                EnumC9062H4 enumC9062H442 = EnumC9062H4.f37939t;
                                String str142 = enumC9062H4 != enumC9062H442 ? "MOVIE" : "TV SERIES";
                                String optString52 = jSONObject.optString("date");
                                AbstractC5444k.m9027g(optString52, "optString(...)");
                                Integer m12394L02 = AbstractC7056w.m12394L0(AbstractC7049p.m12332D1(4, optString52));
                                if (m12394L02 == null) {
                                }
                                String str152 = str4;
                                int m6301E22 = AbstractC3487a.m6301E(jSONObject.optInt(str4), 0, 100);
                                if (enumC9062H4 != enumC9062H442) {
                                }
                                int m15186q22 = AbstractC9053G4.m15186q(i19, i22);
                                String optString62 = jSONObject.optString("poster");
                                AbstractC5444k.m9027g(optString62, "optString(...)");
                                String m15667n2 = C9443w5.m15667n(optString62);
                                String optString72 = jSONObject.optString("backdrop");
                                AbstractC5444k.m9027g(optString72, "optString(...)");
                                String m15663c2 = C9443w5.m15663c(optString72);
                                String optString82 = jSONObject.optString("overview");
                                AbstractC5444k.m9027g(optString82, "optString(...)");
                                String optString92 = jSONObject.optString("date");
                                AbstractC5444k.m9027g(optString92, "optString(...)");
                                LocalDate m15191v2 = AbstractC9053G4.m15191v(optString92);
                                arrayList3.add(new C9132P2(i23, i17, string, str3, str142, intValue4, m6301E22, 1, i24, false, m15186q22, m15667n2, m15663c2, optString82, arrayList5, null, null, null, m15191v2 == null && m15191v2.isAfter(LocalDate.now()), false, null, 16482304));
                                size2 = i18;
                                i14 = i17;
                                arrayList2 = arrayList4;
                                i15 = i21;
                                c1157z4 = c1157z7;
                                str4 = str152;
                            }
                            c1157z = c1157z4;
                            obj = arrayList3;
                        } catch (Throwable th2) {
                            c1157z = c1157z4;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = AbstractC4759u.m7903z(th);
                        c1157z2 = (List) (obj instanceof C0913l ? c1157z : obj);
                        C5112U c5112u22 = C5112U.f20651r;
                        this.f38730d = AbstractC5157r.m8564S(c1157z2, c5112u22);
                        List m15346n22 = m15346n();
                        int m2224c022 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m15346n22, 10));
                        LinkedHashMap linkedHashMap22 = new LinkedHashMap(m2224c022 < 16 ? 16 : m2224c022);
                        while (r1.hasNext()) {
                        }
                        this.f38731e = AbstractC5157r.m8564S(linkedHashMap22, c5112u22);
                        this.f38732f = new C6062z(28);
                        this.f38733g = C9166T1.f38551n;
                        Boolean bool22 = Boolean.FALSE;
                        this.f38739m = AbstractC5157r.m8564S(bool22, c5112u22);
                        this.f38741o = AbstractC5157r.m8564S(null, c5112u22);
                        this.f38744r = new LinkedHashMap();
                        C1157z c1157z622 = c1157z;
                        this.f38745s = AbstractC5157r.m8564S(c1157z622, c5112u22);
                        this.f38746t = AbstractC5157r.m8564S("", c5112u22);
                        this.f38747u = AbstractC5157r.m8564S(bool22, c5112u22);
                        this.f38748v = AbstractC5157r.m8564S(bool22, c5112u22);
                        this.f38749w = AbstractC5157r.m8564S(bool22, c5112u22);
                        this.f38750x = AbstractC5157r.m8564S(null, c5112u22);
                        this.f38751y = AbstractC5157r.m8564S(bool22, c5112u22);
                        this.f38752z = AbstractC5157r.m8564S(null, c5112u22);
                        this.f38716A = AbstractC5157r.m8564S(null, c5112u22);
                        this.f38717B = AbstractC5157r.m8564S(null, c5112u22);
                        switch (this.f38727a.ordinal()) {
                        }
                        this.f38718C = m2345h0;
                        this.f38719D = AbstractC5157r.m8564S(m15344k(m15346n()), c5112u22);
                        this.f38720E = m15337l(m15346n());
                        enumC9062H42 = this.f38727a;
                        enumC9062H43 = EnumC9062H4.f37942w;
                        if (enumC9062H42 == enumC9062H43) {
                        }
                        int i1122 = 0;
                        if (this.f38727a != enumC9062H43) {
                        }
                        this.f38721F = AbstractC5157r.m8552G(new C9014C1(this, i1122));
                        this.f38722G = AbstractC5157r.m8552G(new C9014C1(this, 1));
                        this.f38723H = AbstractC5157r.m8552G(new C9014C1(this, 2));
                        this.f38724I = AbstractC5157r.m8552G(new C9014C1(this, 3));
                        this.f38725J = AbstractC5157r.m8564S(c1157z622, c5112u22);
                        this.f38726K = AbstractC5157r.m8552G(new C9014C1(this, 4));
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    c1157z = c1157z4;
                }
                c1157z2 = (List) (obj instanceof C0913l ? c1157z : obj);
                C5112U c5112u222 = C5112U.f20651r;
                this.f38730d = AbstractC5157r.m8564S(c1157z2, c5112u222);
                List m15346n222 = m15346n();
                int m2224c0222 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m15346n222, 10));
                LinkedHashMap linkedHashMap222 = new LinkedHashMap(m2224c0222 < 16 ? 16 : m2224c0222);
                while (r1.hasNext()) {
                }
                this.f38731e = AbstractC5157r.m8564S(linkedHashMap222, c5112u222);
                this.f38732f = new C6062z(28);
                this.f38733g = C9166T1.f38551n;
                Boolean bool222 = Boolean.FALSE;
                this.f38739m = AbstractC5157r.m8564S(bool222, c5112u222);
                this.f38741o = AbstractC5157r.m8564S(null, c5112u222);
                this.f38744r = new LinkedHashMap();
                C1157z c1157z6222 = c1157z;
                this.f38745s = AbstractC5157r.m8564S(c1157z6222, c5112u222);
                this.f38746t = AbstractC5157r.m8564S("", c5112u222);
                this.f38747u = AbstractC5157r.m8564S(bool222, c5112u222);
                this.f38748v = AbstractC5157r.m8564S(bool222, c5112u222);
                this.f38749w = AbstractC5157r.m8564S(bool222, c5112u222);
                this.f38750x = AbstractC5157r.m8564S(null, c5112u222);
                this.f38751y = AbstractC5157r.m8564S(bool222, c5112u222);
                this.f38752z = AbstractC5157r.m8564S(null, c5112u222);
                this.f38716A = AbstractC5157r.m8564S(null, c5112u222);
                this.f38717B = AbstractC5157r.m8564S(null, c5112u222);
                switch (this.f38727a.ordinal()) {
                }
                this.f38718C = m2345h0;
                this.f38719D = AbstractC5157r.m8564S(m15344k(m15346n()), c5112u222);
                this.f38720E = m15337l(m15346n());
                enumC9062H42 = this.f38727a;
                enumC9062H43 = EnumC9062H4.f37942w;
                if (enumC9062H42 == enumC9062H43) {
                }
                int i11222 = 0;
                if (this.f38727a != enumC9062H43) {
                }
                this.f38721F = AbstractC5157r.m8552G(new C9014C1(this, i11222));
                this.f38722G = AbstractC5157r.m8552G(new C9014C1(this, 1));
                this.f38723H = AbstractC5157r.m8552G(new C9014C1(this, 2));
                this.f38724I = AbstractC5157r.m8552G(new C9014C1(this, 3));
                this.f38725J = AbstractC5157r.m8564S(c1157z6222, c5112u222);
                this.f38726K = AbstractC5157r.m8552G(new C9014C1(this, 4));
                return;
            case 4:
                C9352m4 c9352m4 = C9352m4.f39410a;
            case 5:
            case 6:
            case 7:
                c1157z2 = c1157z4;
                c1157z = c1157z2;
                C5112U c5112u2222 = C5112U.f20651r;
                this.f38730d = AbstractC5157r.m8564S(c1157z2, c5112u2222);
                List m15346n2222 = m15346n();
                int m2224c02222 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m15346n2222, 10));
                LinkedHashMap linkedHashMap2222 = new LinkedHashMap(m2224c02222 < 16 ? 16 : m2224c02222);
                while (r1.hasNext()) {
                }
                this.f38731e = AbstractC5157r.m8564S(linkedHashMap2222, c5112u2222);
                this.f38732f = new C6062z(28);
                this.f38733g = C9166T1.f38551n;
                Boolean bool2222 = Boolean.FALSE;
                this.f38739m = AbstractC5157r.m8564S(bool2222, c5112u2222);
                this.f38741o = AbstractC5157r.m8564S(null, c5112u2222);
                this.f38744r = new LinkedHashMap();
                C1157z c1157z62222 = c1157z;
                this.f38745s = AbstractC5157r.m8564S(c1157z62222, c5112u2222);
                this.f38746t = AbstractC5157r.m8564S("", c5112u2222);
                this.f38747u = AbstractC5157r.m8564S(bool2222, c5112u2222);
                this.f38748v = AbstractC5157r.m8564S(bool2222, c5112u2222);
                this.f38749w = AbstractC5157r.m8564S(bool2222, c5112u2222);
                this.f38750x = AbstractC5157r.m8564S(null, c5112u2222);
                this.f38751y = AbstractC5157r.m8564S(bool2222, c5112u2222);
                this.f38752z = AbstractC5157r.m8564S(null, c5112u2222);
                this.f38716A = AbstractC5157r.m8564S(null, c5112u2222);
                this.f38717B = AbstractC5157r.m8564S(null, c5112u2222);
                switch (this.f38727a.ordinal()) {
                }
                this.f38718C = m2345h0;
                this.f38719D = AbstractC5157r.m8564S(m15344k(m15346n()), c5112u2222);
                this.f38720E = m15337l(m15346n());
                enumC9062H42 = this.f38727a;
                enumC9062H43 = EnumC9062H4.f37942w;
                if (enumC9062H42 == enumC9062H43) {
                }
                int i112222 = 0;
                if (this.f38727a != enumC9062H43) {
                }
                this.f38721F = AbstractC5157r.m8552G(new C9014C1(this, i112222));
                this.f38722G = AbstractC5157r.m8552G(new C9014C1(this, 1));
                this.f38723H = AbstractC5157r.m8552G(new C9014C1(this, 2));
                this.f38724I = AbstractC5157r.m8552G(new C9014C1(this, 3));
                this.f38725J = AbstractC5157r.m8564S(c1157z62222, c5112u2222);
                this.f38726K = AbstractC5157r.m8552G(new C9014C1(this, 4));
                return;
            default:
                throw new C0907f();
        }
    }

    /* renamed from: a */
    public static final void m15330a(C9193W1 c9193w1, List list) {
        c9193w1.getClass();
        if (list.isEmpty()) {
            return;
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(list, c9193w1.m15346n());
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size = m2317c1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2317c1.get(i8);
            i8++;
            if (hashSet.add(Integer.valueOf(((C9132P2) obj).f38350a))) {
                arrayList.add(obj);
            }
        }
        c9193w1.f38730d.setValue(AbstractC1147p.m2326l1(arrayList, c9193w1.f38727a == EnumC9062H4.f37941v ? 1200 : 600));
        List m15346n = c9193w1.m15346n();
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m15346n, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj2 : m15346n) {
            linkedHashMap.put(Integer.valueOf(((C9132P2) obj2).f38350a), obj2);
        }
        c9193w1.f38731e.setValue(linkedHashMap);
        c9193w1.f38719D.setValue(c9193w1.m15344k(c9193w1.m15346n()));
        c9193w1.f38720E = m15337l(c9193w1.m15346n());
    }

    /* renamed from: b */
    public static final List m15331b(C9193W1 c9193w1, List list, List list2) {
        c9193w1.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Integer valueOf = Integer.valueOf(m15338s((C9132P2) obj));
            Object obj2 = linkedHashMap.get(valueOf);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(valueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj3 : list2) {
            Integer valueOf2 = Integer.valueOf(m15338s((C9132P2) obj3));
            Object obj4 = linkedHashMap2.get(valueOf2);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap2.put(valueOf2, obj4);
            }
            ((List) obj4).add(obj3);
        }
        C1326d m7859A = AbstractC4759u.m7859A();
        for (int i8 = 0; i8 < 4; i8++) {
            Object obj5 = linkedHashMap2.get(Integer.valueOf(i8));
            List list3 = (List) obj5;
            if (list3 == null || list3.isEmpty()) {
                obj5 = null;
            }
            Collection collection = (List) obj5;
            if (collection == null && (collection = (List) linkedHashMap.get(Integer.valueOf(i8))) == null) {
                collection = C1157z.f3959m;
            }
            m7859A.addAll(collection);
        }
        C1326d m7898t = AbstractC4759u.m7898t(m7859A);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = m7898t.listIterator(0);
        while (true) {
            C1325c c1325c = (C1325c) listIterator;
            if (!c1325c.hasNext()) {
                return AbstractC1147p.m2326l1(arrayList, 600);
            }
            Object next = c1325c.next();
            if (hashSet.add(Integer.valueOf(((C9132P2) next).f38350a))) {
                arrayList.add(next);
            }
        }
    }

    /* renamed from: c */
    public static final Object m15332c(C9193W1 c9193w1, List list, AbstractC3103i abstractC3103i) {
        c9193w1.getClass();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (AbstractC10303E.m16444H(((C9132P2) obj).f38350a, hashSet)) {
                arrayList.add(obj);
            }
        }
        List m2326l1 = AbstractC1147p.m2326l1(arrayList, 600);
        List list2 = m2326l1;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list2, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj2 : list2) {
            linkedHashMap.put(new Integer(((C9132P2) obj2).f38350a), obj2);
        }
        LinkedHashMap m15344k = c9193w1.m15344k(m2326l1);
        LinkedHashMap m15337l = m15337l(m2326l1);
        C10363e c10363e = AbstractC7655P.f31475a;
        Object m13216H = AbstractC7635F.m13216H(AbstractC10217o.f43607a, new C9157S1(c9193w1, m2326l1, linkedHashMap, m15344k, m15337l, null), abstractC3103i);
        return m13216H == EnumC2975a.f10724m ? m13216H : C0900B.f3255a;
    }

    /* renamed from: d */
    public static final void m15333d(C9193W1 c9193w1, List list) {
        if (c9193w1.f38727a != EnumC9062H4.f37942w) {
            return;
        }
        C7636F0 c7636f0 = c9193w1.f38736j;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        c9193w1.f38736j = AbstractC7635F.m13243x(c9193w1.f38729c, null, null, new C9175U1(AbstractC1147p.m2332r1(list), c9193w1, null), 3);
    }

    /* renamed from: e */
    public static final void m15334e(C9193W1 c9193w1, List list) {
        Object m7903z;
        c9193w1.getClass();
        try {
            File m15343h = c9193w1.m15343h();
            File parentFile = m15343h.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            C11862s c11862s = AbstractC9220Z1.f38865a;
            AbstractC4000l.m7140B0(m15343h, AbstractC9220Z1.m15383b(AbstractC1147p.m2326l1(list, 600)), AbstractC7034a.f28352a);
            m7903z = c9193w1.m15340A(list);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
    }

    /* renamed from: i */
    public static ArrayList m15335i(List list) {
        C1326d m7859A = AbstractC4759u.m7859A();
        List list2 = list;
        AbstractC1154w.m2360u0(m7859A, AbstractC6904o.m12198A0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(list2), new C8077d6(28)), 9));
        AbstractC1154w.m2360u0(m7859A, AbstractC6904o.m12198A0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(list2), new C8077d6(29)), 9));
        AbstractC1154w.m2360u0(m7859A, AbstractC6904o.m12198A0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(list2), new C9023D1(0)), 9));
        AbstractC1154w.m2360u0(m7859A, AbstractC6904o.m12198A0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(list2), new C9023D1(1)), 18));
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
            if (hashSet.add(Integer.valueOf(((C9132P2) next).f38350a))) {
                arrayList.add(next);
            }
        }
    }

    /* renamed from: j */
    public static int m15336j(List list) {
        int i8;
        int i9;
        List list2 = list;
        boolean z8 = list2 instanceof Collection;
        int i10 = 1;
        if (!z8 || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (AbstractC5444k.m9023c(((C9132P2) it.next()).f38354e, "ADULT_VIDEO")) {
                    i8 = 1;
                    break;
                }
            }
        }
        i8 = 0;
        if (!z8 || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (AbstractC7056w.m12391I0(((C9132P2) it2.next()).f38354e, "HENTAI_", false)) {
                    i9 = 1;
                    break;
                }
            }
        }
        i9 = 0;
        int i11 = i8 + i9;
        if (!z8 || !list2.isEmpty()) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                if (AbstractC5444k.m9023c(((C9132P2) it3.next()).f38354e, "MODEL_POST")) {
                    break;
                }
            }
        }
        i10 = 0;
        return i11 + i10;
    }

    /* renamed from: l */
    public static LinkedHashMap m15337l(List list) {
        List<C9132P2> list2 = list;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list2, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (C9132P2 c9132p2 : list2) {
            linkedHashMap.put(Integer.valueOf(c9132p2.f38350a), new C9211Y1(c9132p2));
        }
        return linkedHashMap;
    }

    /* renamed from: s */
    public static final int m15338s(C9132P2 c9132p2) {
        if (AbstractC5444k.m9023c(c9132p2.f38354e, "ADULT_VIDEO")) {
            return 0;
        }
        String str = c9132p2.f38354e;
        if (AbstractC7056w.m12391I0(str, "HENTAI_", false)) {
            return 1;
        }
        return str.equals("MODEL_POST") ? 2 : 3;
    }

    /* renamed from: t */
    public static C9132P2 m15339t(C9132P2 c9132p2) {
        String m15171b = AbstractC9053G4.m15171b(c9132p2.f38352c);
        String m15171b2 = AbstractC9053G4.m15171b(c9132p2.f38353d);
        String m15171b3 = AbstractC9053G4.m15171b(c9132p2.f38363n);
        List list = c9132p2.f38364o;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC9053G4.m15171b((String) it.next()));
        }
        return C9132P2.m15267a(c9132p2, m15171b, m15171b2, null, 0, 0, AbstractC9053G4.m15170a(c9132p2.f38361l), AbstractC9053G4.m15170a(c9132p2.f38362m), m15171b3, arrayList, null, AbstractC9053G4.m15170a(c9132p2.f38366q), AbstractC9053G4.m15171b(c9132p2.f38367r), 0, null, null, 16549875);
    }

    /* renamed from: A */
    public final C0900B m15340A(List list) {
        Object m7903z;
        try {
            ArrayList m15335i = m15335i(list);
            if (m15336j(m15335i) >= 3) {
                File file = new File(this.f38728b.getFilesDir(), "frogmode/adult-first-paint-v1.json");
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                AbstractC4000l.m7140B0(file, AbstractC9220Z1.m15383b(m15335i), AbstractC7034a.f28352a);
            }
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        return (C0900B) m7903z;
    }

    /* renamed from: f */
    public final void m15341f(C9132P2 c9132p2) {
        AbstractC5444k.m9028h(c9132p2, "item");
        this.f38732f.m10086V(AbstractC4759u.m7871M(c9132p2));
    }

    /* renamed from: g */
    public final void m15342g(List list) {
        AbstractC5444k.m9028h(list, "items");
        this.f38732f.m10086V(list);
    }

    /* renamed from: h */
    public final File m15343h() {
        return new File(this.f38728b.getFilesDir(), "frogmode/adult-catalog-v5.json");
    }

    /* renamed from: k */
    public final LinkedHashMap m15344k(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9132P2 c9132p2 = (C9132P2) it.next();
            ArrayList m2318d1 = AbstractC1147p.m2318d1(c9132p2.f38364o, c9132p2.f38353d);
            ArrayList arrayList = new ArrayList();
            int size = m2318d1.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = m2318d1.get(i8);
                i8++;
                if (!AbstractC7049p.m12354c1((String) obj)) {
                    arrayList.add(obj);
                }
            }
            List m2295G0 = AbstractC1147p.m2295G0(arrayList);
            for (String str : this.f38718C) {
                List list2 = m2295G0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (AbstractC7056w.m12384B0((String) it2.next(), str, true)) {
                            Object obj2 = linkedHashMap.get(str);
                            if (obj2 == null) {
                                obj2 = AbstractC5147m.m8453x(str, linkedHashMap);
                            }
                            ((List) obj2).add(c9132p2);
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: m */
    public final C9132P2 m15345m(int i8) {
        Integer valueOf = Integer.valueOf(i8);
        C6062z c6062z = this.f38732f;
        C9132P2 c9132p2 = (C9132P2) ((C7368u) c6062z.f24121n).get(valueOf);
        if (c9132p2 != null) {
            LinkedHashSet linkedHashSet = (LinkedHashSet) c6062z.f24122o;
            linkedHashSet.remove(Integer.valueOf(i8));
            linkedHashSet.add(Integer.valueOf(i8));
        } else {
            c9132p2 = null;
        }
        return (c9132p2 == null && (c9132p2 = (C9132P2) ((Map) this.f38731e.getValue()).get(Integer.valueOf(i8))) == null && (c9132p2 = (C9132P2) this.f38744r.get(Integer.valueOf(i8))) == null) ? (C9132P2) this.f38733g.mo350c(Integer.valueOf(i8)) : c9132p2;
    }

    /* renamed from: n */
    public final List m15346n() {
        return (List) this.f38730d.getValue();
    }

    /* renamed from: o */
    public final C9199W7 m15347o() {
        return (C9199W7) this.f38717B.getValue();
    }

    /* renamed from: p */
    public final String m15348p() {
        return (String) this.f38716A.getValue();
    }

    /* renamed from: q */
    public final boolean m15349q() {
        return ((Boolean) this.f38739m.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e8 A[Catch: all -> 0x0108, Exception -> 0x010b, CancellationException -> 0x010e, TRY_ENTER, TryCatch #9 {CancellationException -> 0x010e, Exception -> 0x010b, all -> 0x0108, blocks: (B:15:0x00dc, B:22:0x00e8, B:24:0x00f7), top: B:14:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0141 A[Catch: all -> 0x004a, TryCatch #5 {all -> 0x004a, blocks: (B:12:0x003a, B:48:0x013d, B:50:0x0141, B:53:0x0149, B:84:0x0154), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d8 -> B:14:0x00dc). Please report as a decompilation issue!!! */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15350r(AbstractC3097c abstractC3097c) {
        C9077J1 c9077j1;
        int i8;
        int i9;
        int i10;
        C9077J1 c9077j12;
        int i11;
        int i12;
        C9059H1 c9059h1;
        Exception e3;
        int i13;
        int i14;
        int i15;
        try {
            if (abstractC3097c instanceof C9077J1) {
                c9077j1 = (C9077J1) abstractC3097c;
                int i16 = c9077j1.f38062w;
                if ((i16 & Integer.MIN_VALUE) != 0) {
                    c9077j1.f38062w = i16 - Integer.MIN_VALUE;
                    Object obj = c9077j1.f38060u;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c9077j1.f38062w;
                    C0900B c0900b = C0900B.f3255a;
                    C5136g0 c5136g0 = this.f38745s;
                    C5136g0 c5136g02 = this.f38752z;
                    C5136g0 c5136g03 = this.f38749w;
                    int i17 = 1;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C9059H1 c9059h12 = (C9059H1) this.f38741o.getValue();
                        if (c9059h12 != null && ((Boolean) c5136g03.getValue()).booleanValue() && !((Boolean) this.f38747u.getValue()).booleanValue() && !((Boolean) this.f38748v.getValue()).booleanValue()) {
                            i10 = this.f38740n;
                            m15356z(true);
                            c5136g02.setValue(null);
                            c9077j12 = c9077j1;
                            i11 = 0;
                            i12 = 4;
                            c9059h1 = c9059h12;
                            if (i11 >= i12) {
                            }
                        }
                        return c0900b;
                    }
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i18 = c9077j1.f38059t;
                    int i19 = c9077j1.f38058s;
                    int i20 = c9077j1.f38057r;
                    int i21 = c9077j1.f38056q;
                    C9059H1 c9059h13 = c9077j1.f38055p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        c9077j12 = c9077j1;
                        c9059h1 = c9059h13;
                        i11 = i19;
                        i15 = i18;
                        i10 = i21;
                        i12 = i20;
                    } catch (CancellationException e8) {
                        throw e8;
                    } catch (Exception e9) {
                        e3 = e9;
                        if (this.f38740n == i21) {
                            String message = e3.getMessage();
                            if (message == null) {
                                message = "Browse source unavailable";
                            }
                            c5136g02.setValue(message);
                        }
                        if (this.f38740n == i21) {
                            m15356z(false);
                        }
                        return c0900b;
                    }
                    try {
                        C9190V7 c9190v7 = (C9190V7) obj;
                        int i22 = this.f38740n;
                        if (i22 != i10) {
                            m15352v(c9190v7, false);
                            if (((Boolean) c5136g03.getValue()).booleanValue() && ((List) c5136g0.getValue()).size() <= i15) {
                                i11++;
                                i17 = 1;
                                if (i11 >= i12) {
                                    try {
                                        try {
                                            try {
                                                int size = ((List) c5136g0.getValue()).size();
                                                int i23 = this.f38743q + i17;
                                                c9077j12.f38055p = c9059h1;
                                                c9077j12.f38056q = i10;
                                                c9077j12.f38057r = i12;
                                                c9077j12.f38058s = i11;
                                                c9077j12.f38059t = size;
                                                c9077j12.f38062w = i17;
                                                C7541b c7541b = this.f38742p;
                                                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9068I1(this, c9059h1, i23, c7541b, null), c9077j12);
                                                if (obj == enumC2975a) {
                                                    return enumC2975a;
                                                }
                                                i15 = size;
                                                i10 = i13;
                                                C9190V7 c9190v72 = (C9190V7) obj;
                                                int i222 = this.f38740n;
                                                if (i222 != i10) {
                                                }
                                            } catch (CancellationException e10) {
                                                e = e10;
                                                i13 = i10;
                                            } catch (Exception e11) {
                                                e3 = e11;
                                                i13 = i10;
                                            } catch (Throwable th) {
                                                th = th;
                                                i13 = i10;
                                            }
                                        } catch (CancellationException e12) {
                                            e = e12;
                                            throw e;
                                        } catch (Exception e13) {
                                            e3 = e13;
                                            i21 = i13;
                                            if (this.f38740n == i21) {
                                            }
                                            if (this.f38740n == i21) {
                                            }
                                            return c0900b;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i9 = i13;
                                            if (this.f38740n == i9) {
                                            }
                                            throw th;
                                        }
                                        i13 = i14;
                                    } catch (CancellationException e14) {
                                        e = e14;
                                        i13 = i14;
                                    } catch (Exception e15) {
                                        e3 = e15;
                                        i13 = i14;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i13 = i14;
                                    }
                                    i14 = i10;
                                } else {
                                    if (this.f38740n == i10) {
                                        m15356z(false);
                                    }
                                }
                            } else if (this.f38740n == i10) {
                                m15356z(false);
                                return c0900b;
                            }
                        } else if (i222 == i10) {
                            m15356z(false);
                            return c0900b;
                        }
                    } catch (CancellationException e16) {
                        throw e16;
                    } catch (Exception e17) {
                        e3 = e17;
                        i21 = i10;
                        if (this.f38740n == i21) {
                        }
                        if (this.f38740n == i21) {
                        }
                        return c0900b;
                    } catch (Throwable th4) {
                        th = th4;
                        i9 = i10;
                        if (this.f38740n == i9) {
                            m15356z(false);
                        }
                        throw th;
                    }
                    return c0900b;
                }
            }
            if (i8 != 0) {
            }
        } catch (Throwable th5) {
            th = th5;
        }
        c9077j1 = new C9077J1(this, abstractC3097c);
        Object obj2 = c9077j1.f38060u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9077j1.f38062w;
        C0900B c0900b2 = C0900B.f3255a;
        C5136g0 c5136g04 = this.f38745s;
        C5136g0 c5136g022 = this.f38752z;
        C5136g0 c5136g032 = this.f38749w;
        int i172 = 1;
    }

    /* renamed from: u */
    public final void m15351u(List list) {
        AbstractC5444k.m9028h(list, "routes");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC9110M7 interfaceC9110M7 = (InterfaceC9110M7) it.next();
            Integer valueOf = interfaceC9110M7 instanceof C9002A7 ? Integer.valueOf(((C9002A7) interfaceC9110M7).f37690a) : interfaceC9110M7 instanceof C9101L7 ? Integer.valueOf(((C9101L7) interfaceC9110M7).f38193a) : null;
            if (valueOf != null) {
                arrayList.add(valueOf);
            }
        }
        Set m2337w1 = AbstractC1147p.m2337w1(arrayList);
        C6062z c6062z = this.f38732f;
        c6062z.getClass();
        c6062z.f24123p = m2337w1;
        c6062z.m10093c0();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = m2337w1.iterator();
        while (it2.hasNext()) {
            C9132P2 m15345m = m15345m(((Number) it2.next()).intValue());
            if (m15345m != null) {
                arrayList2.add(m15345m);
            }
        }
        c6062z.m10086V(arrayList2);
    }

    /* renamed from: v */
    public final void m15352v(C9190V7 c9190v7, boolean z8) {
        int i8 = this.f38743q;
        List list = c9190v7.f38707a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C9132P2 c9132p2 = (C9132P2) obj;
            if (Map.EL.putIfAbsent(this.f38744r, Integer.valueOf(c9132p2.f38350a), c9132p2) == null) {
                arrayList.add(obj);
            }
        }
        C5136g0 c5136g0 = this.f38745s;
        if (z8) {
            c5136g0.setValue(arrayList);
        } else if (!arrayList.isEmpty()) {
            c5136g0.setValue(AbstractC1147p.m2317c1((List) c5136g0.getValue(), arrayList));
        }
        int i9 = c9190v7.f38708b;
        this.f38743q = i9;
        C5136g0 c5136g02 = this.f38750x;
        Integer num = c9190v7.f38710d;
        if (num == null) {
            num = (Integer) c5136g02.getValue();
        }
        c5136g02.setValue(num);
        this.f38751y.setValue(Boolean.valueOf(c9190v7.f38711e));
        this.f38749w.setValue(Boolean.valueOf(c9190v7.f38709c && i9 > i8));
    }

    /* renamed from: w */
    public final void m15353w(boolean z8) {
        C7636F0 c7636f0 = this.f38734h;
        if (c7636f0 != null && c7636f0.mo13202b()) {
            if (!z8) {
                return;
            } else {
                c7636f0.mo13203c(null);
            }
        }
        if (z8 || this.f38727a != EnumC9062H4.f37942w || m15346n().isEmpty() || this.f38737k <= 0 || SystemClock.elapsedRealtime() - this.f38737k >= 900000) {
            int i8 = this.f38738l + 1;
            this.f38738l = i8;
            this.f38739m.setValue(Boolean.TRUE);
            this.f38734h = AbstractC7635F.m13243x(this.f38729c, null, null, new C9148R1(this, z8, i8, null), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f6 A[Catch: all -> 0x00fa, Exception -> 0x00fe, CancellationException -> 0x0102, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x0102, Exception -> 0x00fe, all -> 0x00fa, blocks: (B:14:0x00f0, B:16:0x00f6, B:74:0x00d1), top: B:73:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x011e A[Catch: all -> 0x0127, TryCatch #4 {all -> 0x0127, blocks: (B:26:0x011a, B:28:0x011e, B:31:0x0129, B:50:0x0134), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r12v20, types: [int] */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15354x(String str, String str2, EnumC9348m0 enumC9348m0, EnumC9257d enumC9257d, boolean z8, AbstractC3097c abstractC3097c) {
        C9184V1 c9184v1;
        int i8;
        String str3;
        String str4;
        ?? r9;
        C7541b c7541b;
        Exception e3;
        CancellationException e8;
        boolean z9;
        int i9;
        try {
            if (abstractC3097c instanceof C9184V1) {
                c9184v1 = (C9184V1) abstractC3097c;
                int i10 = c9184v1.f38674s;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c9184v1.f38674s = i10 - Integer.MIN_VALUE;
                    Object obj = c9184v1.f38672q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c9184v1.f38674s;
                    C0900B c0900b = C0900B.f3255a;
                    C5136g0 c5136g0 = this.f38752z;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        String obj2 = AbstractC7049p.m12333E1(str).toString();
                        if (str2 == null || (str4 = AbstractC7049p.m12333E1(str2).toString()) == null || AbstractC7049p.m12354c1(str4)) {
                            str4 = null;
                        }
                        C9059H1 c9059h1 = new C9059H1(obj2, str4, enumC9348m0, enumC9257d);
                        C5136g0 c5136g02 = this.f38741o;
                        if (z8 || !c9059h1.equals((C9059H1) c5136g02.getValue()) || this.f38743q <= 0) {
                            r9 = this.f38740n + 1;
                            this.f38740n = r9;
                            c5136g02.setValue(c9059h1);
                            EnumC9062H4 enumC9062H4 = this.f38727a;
                            if (enumC9062H4.m15199b()) {
                                C9466z1 c9466z1 = C9466z1.f39967a;
                                c7541b = new C7541b(obj2, C9466z1.m15707f(enumC9062H4, obj2, str4));
                            } else {
                                c7541b = null;
                            }
                            this.f38742p = c7541b;
                            this.f38745s.setValue(C1157z.f3959m);
                            this.f38744r.clear();
                            this.f38743q = 0;
                            c5136g0.setValue(null);
                            m15355y(false);
                            m15356z(false);
                            Boolean bool = Boolean.FALSE;
                            this.f38749w.setValue(bool);
                            this.f38750x.setValue(null);
                            this.f38751y.setValue(bool);
                            this.f38746t.setValue(obj2);
                            m15355y(true);
                            try {
                                c9184v1.f38671p = r9;
                                c9184v1.f38674s = 1;
                            } catch (CancellationException e9) {
                                e8 = e9;
                            } catch (Exception e10) {
                                e3 = e10;
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                C7541b c7541b2 = this.f38742p;
                                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                                C9068I1 c9068i1 = new C9068I1(this, c9059h1, 1, c7541b2, null);
                                z9 = true;
                                obj = AbstractC7635F.m13216H(executorC10362d, c9068i1, c9184v1);
                                if (obj == enumC2975a) {
                                    return enumC2975a;
                                }
                            } catch (CancellationException e11) {
                                e8 = e11;
                                throw e8;
                            } catch (Exception e12) {
                                e3 = e12;
                                i9 = r9;
                                if (this.f38740n == i9) {
                                }
                                if (this.f38740n == i9) {
                                }
                                return c0900b;
                            } catch (Throwable th2) {
                                th = th2;
                                str3 = r9;
                                if (this.f38740n == str3) {
                                }
                                throw th;
                            }
                        }
                        return c0900b;
                    }
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ?? r12 = c9184v1.f38671p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        r9 = r12;
                        z9 = true;
                    } catch (CancellationException e13) {
                        throw e13;
                    } catch (Exception e14) {
                        e3 = e14;
                        i9 = r12;
                        if (this.f38740n == i9) {
                            String message = e3.getMessage();
                            if (message == null) {
                                message = "Search source unavailable";
                            }
                            c5136g0.setValue(message);
                        }
                        if (this.f38740n == i9) {
                            m15355y(false);
                        }
                        return c0900b;
                    } catch (Throwable th3) {
                        th = th3;
                        str3 = r12;
                        if (this.f38740n == str3) {
                            m15355y(false);
                        }
                        throw th;
                    }
                    C9190V7 c9190v7 = (C9190V7) obj;
                    if (this.f38740n == r9) {
                        m15352v(c9190v7, z9);
                    }
                    if (this.f38740n == r9) {
                        m15355y(false);
                        return c0900b;
                    }
                    return c0900b;
                }
            }
            if (i8 != 0) {
            }
            C9190V7 c9190v72 = (C9190V7) obj;
            if (this.f38740n == r9) {
            }
            if (this.f38740n == r9) {
            }
            return c0900b;
        } catch (Throwable th4) {
            th = th4;
            str3 = str;
        }
        c9184v1 = new C9184V1(this, abstractC3097c);
        Object obj3 = c9184v1.f38672q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9184v1.f38674s;
        C0900B c0900b2 = C0900B.f3255a;
        C5136g0 c5136g03 = this.f38752z;
    }

    /* renamed from: y */
    public final void m15355y(boolean z8) {
        this.f38747u.setValue(Boolean.valueOf(z8));
    }

    /* renamed from: z */
    public final void m15356z(boolean z8) {
        this.f38748v.setValue(Boolean.valueOf(z8));
    }
}

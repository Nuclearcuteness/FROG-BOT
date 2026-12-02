package p193W4;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p042E7.C0937j;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12481b;

/* renamed from: W4.e0 */
/* loaded from: classes3.dex */
public final class C5341e0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public int f21642A;

    /* renamed from: B */
    public int f21643B;

    /* renamed from: C */
    public int f21644C;

    /* renamed from: D */
    public final /* synthetic */ Set f21645D;

    /* renamed from: E */
    public final /* synthetic */ String f21646E;

    /* renamed from: F */
    public final /* synthetic */ Set f21647F;

    /* renamed from: G */
    public final /* synthetic */ int f21648G;

    /* renamed from: H */
    public final /* synthetic */ String f21649H;

    /* renamed from: I */
    public final /* synthetic */ Integer f21650I;

    /* renamed from: J */
    public final /* synthetic */ String f21651J;

    /* renamed from: K */
    public final /* synthetic */ Integer f21652K;

    /* renamed from: L */
    public final /* synthetic */ Integer f21653L;

    /* renamed from: M */
    public final /* synthetic */ String f21654M;

    /* renamed from: q */
    public Object f21655q;

    /* renamed from: r */
    public Object f21656r;

    /* renamed from: s */
    public Object f21657s;

    /* renamed from: t */
    public C10725c f21658t;

    /* renamed from: u */
    public String f21659u;

    /* renamed from: v */
    public Integer f21660v;

    /* renamed from: w */
    public String f21661w;

    /* renamed from: x */
    public Integer f21662x;

    /* renamed from: y */
    public Integer f21663y;

    /* renamed from: z */
    public String f21664z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5341e0(Set set, String str, Set set2, int i8, String str2, Integer num, String str3, Integer num2, Integer num3, String str4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21645D = set;
        this.f21646E = str;
        this.f21647F = set2;
        this.f21648G = i8;
        this.f21649H = str2;
        this.f21650I = num;
        this.f21651J = str3;
        this.f21652K = num2;
        this.f21653L = num3;
        this.f21654M = str4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5341e0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5341e0(this.f21645D, this.f21646E, this.f21647F, this.f21648G, this.f21649H, this.f21650I, this.f21651J, this.f21652K, this.f21653L, this.f21654M, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x027e A[Catch: all -> 0x0299, TryCatch #1 {all -> 0x0299, blocks: (B:12:0x0275, B:14:0x027e, B:16:0x0286, B:18:0x028c, B:19:0x029f, B:27:0x02be, B:28:0x02c3, B:30:0x02c4, B:35:0x02d2, B:36:0x02ee, B:37:0x02ef, B:39:0x02f3, B:82:0x03c1, B:83:0x03c8), top: B:11:0x0275 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02c4 A[Catch: all -> 0x0299, TRY_LEAVE, TryCatch #1 {all -> 0x0299, blocks: (B:12:0x0275, B:14:0x027e, B:16:0x0286, B:18:0x028c, B:19:0x029f, B:27:0x02be, B:28:0x02c3, B:30:0x02c4, B:35:0x02d2, B:36:0x02ee, B:37:0x02ef, B:39:0x02f3, B:82:0x03c1, B:83:0x03c8), top: B:11:0x0275 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03da A[Catch: all -> 0x002d, TRY_ENTER, TryCatch #6 {all -> 0x002d, blocks: (B:8:0x0024, B:98:0x03da, B:155:0x03db), top: B:2:0x000e }] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v27, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        List list;
        List list2;
        C10725c c10725c;
        String str;
        Integer num;
        String str2;
        Integer num2;
        Integer num3;
        int i8;
        String str3;
        C5333c0 c5333c0;
        Integer num4;
        Integer num5;
        List list3;
        Integer num6;
        List list4;
        ?? r8;
        Object m8755b;
        int i9;
        List list5;
        Closeable closeable;
        C12476J c12476j;
        C5379n2 c5379n2;
        String str4;
        Long m12395M0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f21644C;
        ?? r82 = 1;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i10 == 0) {
                AbstractC4759u.m7881Y(obj);
                Set set = this.f21645D;
                String str5 = this.f21646E;
                if (AbstractC7049p.m12354c1(str5)) {
                    str5 = null;
                }
                if (str5 == null) {
                    str5 = "";
                }
                LinkedHashSet m2243V = AbstractC1130L.m2243V(set, str5);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : m2243V) {
                    if (!AbstractC7049p.m12354c1((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                List m2323i1 = AbstractC1147p.m2323i1(arrayList);
                List m2323i12 = AbstractC1147p.m2323i1(this.f21647F);
                C5333c0 c5333c02 = new C5333c0(this.f21648G, AbstractC7049p.m12333E1(this.f21649H).toString(), m2323i1, m2323i12, this.f21650I, this.f21651J, this.f21652K, this.f21653L, this.f21654M);
                list = m2323i1;
                list2 = m2323i12;
                c10725c = C5257D0.f21182c;
                int i11 = this.f21648G;
                str = this.f21649H;
                num = this.f21650I;
                str2 = this.f21651J;
                num2 = this.f21652K;
                num3 = this.f21653L;
                String str6 = this.f21654M;
                this.f21655q = list;
                this.f21656r = list2;
                this.f21657s = c5333c02;
                this.f21658t = c10725c;
                this.f21659u = str;
                this.f21660v = num;
                this.f21661w = str2;
                this.f21662x = num2;
                this.f21663y = num3;
                this.f21664z = str6;
                this.f21642A = i11;
                this.f21644C = 1;
                if (c10725c.m17199d(this) != enumC2975a) {
                    i8 = i11;
                    str3 = str6;
                    c5333c0 = c5333c02;
                }
                return enumC2975a;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i9 = this.f21643B;
                i8 = this.f21642A;
                list4 = (List) this.f21657s;
                r8 = (InterfaceC10723a) this.f21656r;
                c5333c0 = (C5333c0) this.f21655q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    c10725c = r8;
                    list3 = list4;
                    m8755b = obj;
                    closeable = (Closeable) m8755b;
                    try {
                        c12476j = (C12476J) closeable;
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC3488b.m6408s(closeable, th);
                        }
                    }
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e8) {
                    e = e8;
                    if (list4 != null) {
                        throw e;
                    }
                    list5 = list4;
                    c10725c = r8;
                    c10725c.m17201f(null);
                    return list5;
                }
                if (c12476j.f52603p != 429) {
                    String m19737c = C12476J.m19737c("Retry-After", c12476j);
                    long m6303G = (m19737c == null || (m12395M0 = AbstractC7056w.m12395M0(m19737c)) == null) ? 60L : AbstractC3487a.m6303G(m12395M0.longValue(), 1L, 120L);
                    C5257D0 c5257d0 = C5257D0.f21180a;
                    C5257D0.f21186g = (m6303G * 1000) + SystemClock.elapsedRealtime();
                    if (list3 == null) {
                        throw new IllegalStateException("Manga catalog is temporarily rate limited. Try again shortly.");
                    }
                    AbstractC3488b.m6408s(closeable, null);
                } else if (c12476j.m19739e()) {
                    AbstractC12477K abstractC12477K = c12476j.f52606s;
                    if (abstractC12477K != null) {
                        String m19744m = abstractC12477K.m19744m();
                        AbstractC3488b.m6408s(closeable, null);
                        JSONObject jSONObject = new JSONObject(m19744m);
                        if (!jSONObject.has("errors")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("data").getJSONObject("Page");
                            JSONObject optJSONObject = jSONObject2.optJSONObject("pageInfo");
                            if (optJSONObject != null) {
                                C5257D0.f21185f.put(c5333c0, new C5337d0(optJSONObject.optInt("total"), optJSONObject.optInt("currentPage", i8), optJSONObject.optBoolean("hasNextPage")));
                            }
                            JSONArray jSONArray = jSONObject2.getJSONArray("media");
                            C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                            ArrayList arrayList2 = new ArrayList();
                            C6433e it = m6345m0.iterator();
                            while (it.f25940o) {
                                JSONObject optJSONObject2 = jSONArray.optJSONObject(it.mo2221a());
                                if (optJSONObject2 != null) {
                                    C5257D0 c5257d02 = C5257D0.f21180a;
                                    c5379n2 = C5257D0.m8770r(optJSONObject2);
                                } else {
                                    c5379n2 = null;
                                }
                                if (c5379n2 != null) {
                                    arrayList2.add(c5379n2);
                                }
                            }
                            C5257D0.f21184e.put(c5333c0, new C5329b0(SystemClock.elapsedRealtime(), arrayList2));
                            if (i9 != 0 && !arrayList2.isEmpty()) {
                                C5257D0.f21193n = arrayList2;
                            }
                            list5 = arrayList2;
                            c10725c.m17201f(null);
                            return list5;
                        }
                        JSONObject optJSONObject3 = jSONObject.getJSONArray("errors").optJSONObject(0);
                        if (optJSONObject3 != null && optJSONObject3.optInt("status") == 429) {
                            C5257D0 c5257d03 = C5257D0.f21180a;
                            C5257D0.f21186g = SystemClock.elapsedRealtime() + 60000;
                        }
                        if (list3 == null) {
                            if (optJSONObject3 == null || (str4 = optJSONObject3.optString("message")) == null) {
                                str4 = "Manga catalog unavailable";
                            }
                            throw new IllegalStateException(str4.toString());
                        }
                    } else {
                        if (list3 == null) {
                            throw new IllegalStateException("Manga catalog sent an empty response");
                        }
                        AbstractC3488b.m6408s(closeable, null);
                    }
                } else {
                    if (list3 == null) {
                        throw new IllegalStateException(("Manga catalog returned HTTP " + c12476j.f52603p).toString());
                    }
                    AbstractC3488b.m6408s(closeable, null);
                }
                list5 = list3;
                c10725c.m17201f(null);
                return list5;
            }
            i8 = this.f21642A;
            String str7 = this.f21664z;
            num3 = this.f21663y;
            num2 = this.f21662x;
            str2 = this.f21661w;
            num = this.f21660v;
            str = this.f21659u;
            c10725c = this.f21658t;
            C5333c0 c5333c03 = (C5333c0) this.f21657s;
            list2 = (List) this.f21656r;
            list = (List) this.f21655q;
            AbstractC4759u.m7881Y(obj);
            c5333c0 = c5333c03;
            str3 = str7;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            List list6 = list;
            C5329b0 c5329b0 = (C5329b0) C5257D0.f21184e.get(c5333c0);
            if (c5329b0 != null) {
                num4 = num3;
                num5 = num2;
                if (elapsedRealtime - c5329b0.f21584a < 600000) {
                    list5 = c5329b0.f21585b;
                    c10725c.m17201f(null);
                    return list5;
                }
            } else {
                num4 = num3;
                num5 = num2;
            }
            int i12 = (i8 == 1 && AbstractC7049p.m12354c1(str) && list6.isEmpty() && list2.isEmpty() && num == null && AbstractC5444k.m9023c(str2, "TRENDING_DESC") && num5 == null && num4 == null && str3 == null) ? 1 : 0;
            list3 = c5329b0 != null ? c5329b0.f21585b : i12 != 0 ? C5257D0.f21193n : null;
            if (elapsedRealtime < C5257D0.f21186g) {
                if (list3 == null) {
                    throw new IllegalStateException("Manga catalog is temporarily rate limited. Try again shortly.");
                }
                list5 = list3;
                c10725c.m17201f(null);
                return list5;
            }
            StringBuilder sb = new StringBuilder();
            List list7 = list2;
            sb.append("query ($page: Int, $search: String, $genres: [String], $excluded: [String], $score: Int, $from: FuzzyDateInt, $to: FuzzyDateInt, $status: MediaStatus) { Page(page: $page, perPage: 24) { pageInfo { total currentPage hasNextPage } media(type: MANGA, format_not: NOVEL, isAdult: false, sort: ");
            sb.append(str2);
            sb.append(", search: $search, genre_in: $genres, genre_not_in: $excluded, averageScore_greater: $score, startDate_greater: $from, startDate_lesser: $to, status: $status) { id title { english romaji } coverImage { extraLarge large } bannerImage startDate { year } description(asHtml:false) genres averageScore chapters status updatedAt externalLinks { site url type } } } }");
            String sb2 = sb.toString();
            JSONObject put = new JSONObject().put("page", i8);
            if (!AbstractC7049p.m12354c1(str)) {
                put.put("search", str);
            }
            if (list6.isEmpty()) {
                num6 = num;
            } else {
                num6 = num;
                put.put("genres", new JSONArray((Collection) list6));
            }
            if (!list7.isEmpty()) {
                put.put("excluded", new JSONArray((Collection) list7));
            }
            if (num6 != null) {
                put.put("score", num6.intValue() - 1);
            }
            if (num5 != null) {
                put.put("from", (num5.intValue() * 10000) - 1);
            }
            if (num4 != null) {
                put.put("to", (num4.intValue() + 1) * 10000);
            }
            if (str3 != null) {
                put.put("status", str3);
            }
            String jSONObject3 = new JSONObject().put("query", sb2).put("variables", put).toString();
            AbstractC5444k.m9027g(jSONObject3, "toString(...)");
            C12473G m19748d = C12481b.m19748d(jSONObject3, C5257D0.f21189j);
            C12472F c12472f = new C12472F();
            c12472f.m19719i("https://graphql.anilist.co");
            c12472f.m19717g("POST", m19748d);
            try {
                C0937j m19710b = C5257D0.f21188i.m19710b(c12472f.m19712b());
                this.f21655q = c5333c0;
                this.f21656r = c10725c;
                this.f21657s = list3;
                this.f21658t = null;
                this.f21659u = null;
                this.f21660v = null;
                this.f21661w = null;
                this.f21662x = null;
                this.f21663y = null;
                this.f21664z = null;
                this.f21642A = i8;
                this.f21643B = i12;
                this.f21644C = 2;
                m8755b = C5257D0.m8755b(m19710b, this);
            } catch (CancellationException e9) {
                throw e9;
            } catch (Exception e10) {
                e = e10;
                list4 = list3;
                r8 = c10725c;
                if (list4 != null) {
                }
            }
            if (m8755b != enumC2975a) {
                i9 = i12;
                closeable = (Closeable) m8755b;
                c12476j = (C12476J) closeable;
                if (c12476j.f52603p != 429) {
                }
                list5 = list3;
                c10725c.m17201f(null);
                return list5;
            }
            return enumC2975a;
        } catch (Throwable th3) {
            th = th3;
            r82 = c10725c;
            ((C10725c) r82).m17201f(null);
            throw th;
        }
    }
}

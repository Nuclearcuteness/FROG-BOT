package p193W4;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p042E7.C0937j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12481b;

/* renamed from: W4.i0 */
/* loaded from: classes3.dex */
public final class C5357i0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21734q;

    /* renamed from: r */
    public /* synthetic */ Object f21735r;

    /* renamed from: s */
    public final /* synthetic */ long f21736s;

    /* renamed from: t */
    public final /* synthetic */ C0911j f21737t;

    /* renamed from: u */
    public final /* synthetic */ List f21738u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5357i0(long j8, C0911j c0911j, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21736s = j8;
        this.f21737t = c0911j;
        this.f21738u = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5357i0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5357i0 c5357i0 = new C5357i0(this.f21736s, this.f21737t, this.f21738u, interfaceC2717d);
        c5357i0.f21735r = obj;
        return c5357i0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Map map;
        Object m8755b;
        Object m7903z;
        C0911j c0911j;
        JSONArray optJSONArray;
        Object m7903z2;
        C5379n2 c5379n2;
        JSONObject optJSONObject;
        Long m12395M0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21734q;
        List list = this.f21738u;
        C1119A c1119a = C1119A.f3913m;
        int i9 = 0;
        C0911j c0911j2 = this.f21737t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f21735r;
                if (this.f21736s < C5257D0.f21186g) {
                    map = c0911j2 != null ? (Map) c0911j2.f3269n : null;
                    return map == null ? c1119a : map;
                }
                List list2 = list;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                int i10 = 0;
                for (Object obj2 : list2) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    arrayList.add("rail" + i10 + ": Page(page: 1, perPage: 12) { media(type: MANGA, format_not: NOVEL, isAdult: false, sort: " + ((String) ((C0911j) obj2).f3269n) + ") { ...MangaRailTitle } }");
                    i10 = i11;
                }
                String m8443n = AbstractC5147m.m8443n("query { ", AbstractC1147p.m2306R0(arrayList, " ", null, null, 0, null, null, 62), " } fragment MangaRailTitle on Media { id title { english romaji } coverImage { extraLarge large } bannerImage startDate { year } description(asHtml: false) genres averageScore chapters status updatedAt externalLinks { site url type } }");
                C12472F c12472f = new C12472F();
                c12472f.m19719i("https://graphql.anilist.co");
                String jSONObject = new JSONObject().put("query", m8443n).toString();
                AbstractC5444k.m9027g(jSONObject, "toString(...)");
                c12472f.m19717g("POST", C12481b.m19748d(jSONObject, C5257D0.f21189j));
                C0937j m19710b = C5257D0.f21188i.m19710b(c12472f.m19712b());
                this.f21735r = interfaceC7631D;
                this.f21734q = 1;
                m8755b = C5257D0.m8755b(m19710b, this);
                if (m8755b == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m8755b = obj;
            }
            Closeable closeable = (Closeable) m8755b;
            try {
                C12476J c12476j = (C12476J) closeable;
                if (c12476j.f52603p == 429) {
                    String m19737c = C12476J.m19737c("Retry-After", c12476j);
                    long m6303G = (m19737c == null || (m12395M0 = AbstractC7056w.m12395M0(m19737c)) == null) ? 60L : AbstractC3487a.m6303G(m12395M0.longValue(), 1L, 120L);
                    C5257D0 c5257d0 = C5257D0.f21180a;
                    C5257D0.f21186g = (m6303G * 1000) + SystemClock.elapsedRealtime();
                    Map map2 = c0911j2 != null ? (Map) c0911j2.f3269n : null;
                    if (map2 == null) {
                        map2 = c1119a;
                    }
                    AbstractC3488b.m6408s(closeable, null);
                    return map2;
                }
                if (!c12476j.m19739e()) {
                    Map map3 = c0911j2 != null ? (Map) c0911j2.f3269n : null;
                    if (map3 == null) {
                        map3 = c1119a;
                    }
                    AbstractC3488b.m6408s(closeable, null);
                    return map3;
                }
                AbstractC12477K abstractC12477K = c12476j.f52606s;
                if (abstractC12477K == null) {
                    Map map4 = c0911j2 != null ? (Map) c0911j2.f3269n : null;
                    if (map4 == null) {
                        map4 = c1119a;
                    }
                    AbstractC3488b.m6408s(closeable, null);
                    return map4;
                }
                String m19744m = abstractC12477K.m19744m();
                AbstractC3488b.m6408s(closeable, null);
                try {
                    m7903z = new JSONObject(m19744m);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                JSONObject jSONObject2 = (JSONObject) m7903z;
                if (jSONObject2 == null) {
                    map = c0911j2 != null ? (Map) c0911j2.f3269n : null;
                    return map == null ? c1119a : map;
                }
                if (jSONObject2.has("errors")) {
                    JSONArray optJSONArray2 = jSONObject2.optJSONArray("errors");
                    if (optJSONArray2 != null && (optJSONObject = optJSONArray2.optJSONObject(0)) != null && optJSONObject.optInt("status") == 429) {
                        C5257D0 c5257d02 = C5257D0.f21180a;
                        C5257D0.f21186g = SystemClock.elapsedRealtime() + 60000;
                    }
                    map = c0911j2 != null ? (Map) c0911j2.f3269n : null;
                    return map == null ? c1119a : map;
                }
                JSONObject optJSONObject2 = jSONObject2.optJSONObject("data");
                if (optJSONObject2 == null) {
                    map = c0911j2 != null ? (Map) c0911j2.f3269n : null;
                    return map == null ? c1119a : map;
                }
                ArrayList arrayList2 = new ArrayList();
                int i12 = 0;
                for (Object obj3 : list) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    String str = (String) ((C0911j) obj3).f3268m;
                    JSONObject optJSONObject3 = optJSONObject2.optJSONObject("rail" + i12);
                    if (optJSONObject3 == null || (optJSONArray = optJSONObject3.optJSONArray("media")) == null) {
                        c0911j = null;
                    } else {
                        C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                        ArrayList arrayList3 = new ArrayList();
                        C6433e it = m6345m0.iterator();
                        while (it.f25940o) {
                            JSONObject optJSONObject4 = optJSONArray.optJSONObject(it.mo2221a());
                            if (optJSONObject4 != null) {
                                try {
                                    C5257D0 c5257d03 = C5257D0.f21180a;
                                    m7903z2 = C5257D0.m8770r(optJSONObject4);
                                } catch (Throwable th2) {
                                    m7903z2 = AbstractC4759u.m7903z(th2);
                                }
                                if (m7903z2 instanceof C0913l) {
                                    m7903z2 = null;
                                }
                                c5379n2 = (C5379n2) m7903z2;
                            } else {
                                c5379n2 = null;
                            }
                            if (c5379n2 != null) {
                                arrayList3.add(c5379n2);
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            arrayList3 = null;
                        }
                        c0911j = new C0911j(str, arrayList3);
                    }
                    if (c0911j != null) {
                        arrayList2.add(c0911j);
                    }
                    i12 = i13;
                }
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                while (i9 < size) {
                    Object obj4 = arrayList2.get(i9);
                    i9++;
                    C0911j c0911j3 = (C0911j) obj4;
                    String str2 = (String) c0911j3.f3268m;
                    List list3 = (List) c0911j3.f3269n;
                    C0911j c0911j4 = list3 != null ? new C0911j(str2, list3) : null;
                    if (c0911j4 != null) {
                        arrayList4.add(c0911j4);
                    }
                }
                return AbstractC1125G.m2232k0(arrayList4);
            } finally {
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            map = c0911j2 != null ? (Map) c0911j2.f3269n : null;
            return map == null ? c1119a : map;
        }
    }
}

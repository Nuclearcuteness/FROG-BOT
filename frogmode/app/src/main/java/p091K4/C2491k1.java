package p091K4;

import android.os.SystemClock;
import android.webkit.WebView;
import com.anilili.data.model.EpisodesResult;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlinx.serialization.KSerializer;
import org.json.JSONObject;
import p015B6.C0374l;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p187V7.C5056h;
import p187V7.C5060l;
import p188W.AbstractC5147m;
import p193W4.C5257D0;
import p193W4.C5359i2;
import p193W4.C5379n2;
import p193W4.C5407u2;
import p195W6.AbstractC5444k;
import p196W7.C5470F;
import p205X7.C5682e;
import p222a.AbstractC5852a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p300i5.AbstractC7913L8;
import p300i5.C7893J8;
import p320k5.C9132P2;
import p320k5.C9314i6;
import p320k5.C9466z1;
import p333m0.AbstractC10102f;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p423w7.C11862s;
import p443z1.C12301D;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: K4.k1 */
/* loaded from: classes3.dex */
public final class C2491k1 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f8995q;

    /* renamed from: r */
    public int f8996r;

    /* renamed from: s */
    public Object f8997s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2491k1(int i8, InterfaceC2717d interfaceC2717d) {
        super(i8, interfaceC2717d);
        this.f8995q = 4;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f8995q) {
            case 0:
                return new C2491k1((C2519m1) this.f8997s, this.f8996r, interfaceC2717d).mo5p(C0900B.f3255a);
            case 1:
                return new C2491k1((C2316X5) this.f8997s, interfaceC2717d, 1).mo5p(C0900B.f3255a);
            case 2:
                return new C2491k1((C2454h6) this.f8997s, interfaceC2717d, 2).mo5p(C0900B.f3255a);
            case 3:
                return new C2491k1((C2519m1) this.f8997s, interfaceC2717d, 3).mo5p(C0900B.f3255a);
            case 4:
                return new C2491k1(1, interfaceC2717d).mo5p(C0900B.f3255a);
            case 5:
                return new C2491k1((C5379n2) this.f8997s, interfaceC2717d, 5).mo5p(C0900B.f3255a);
            case 6:
                return new C2491k1((C7893J8) this.f8997s, interfaceC2717d, 6).mo5p(C0900B.f3255a);
            case 7:
                return new C2491k1((InterfaceC5042c) this.f8997s, interfaceC2717d, 7).mo5p(C0900B.f3255a);
            case 8:
                return new C2491k1((C9132P2) this.f8997s, interfaceC2717d, 8).mo5p(C0900B.f3255a);
            case 9:
                return new C2491k1((String) this.f8997s, interfaceC2717d, 9).mo5p(C0900B.f3255a);
            default:
                return new C2491k1((C12301D) this.f8997s, interfaceC2717d, 10).mo5p(C0900B.f3255a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x027c A[Catch: all -> 0x0215, TryCatch #1 {all -> 0x0215, blocks: (B:125:0x0211, B:126:0x0272, B:129:0x0288, B:133:0x027c, B:137:0x0223, B:138:0x0254, B:140:0x0258, B:141:0x0260, B:144:0x0267, B:148:0x0240, B:151:0x0249), top: B:119:0x0204 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0258 A[Catch: all -> 0x0215, TryCatch #1 {all -> 0x0215, blocks: (B:125:0x0211, B:126:0x0272, B:129:0x0288, B:133:0x027c, B:137:0x0223, B:138:0x0254, B:140:0x0258, B:141:0x0260, B:144:0x0267, B:148:0x0240, B:151:0x0249), top: B:119:0x0204 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0260 A[Catch: all -> 0x0215, TryCatch #1 {all -> 0x0215, blocks: (B:125:0x0211, B:126:0x0272, B:129:0x0288, B:133:0x027c, B:137:0x0223, B:138:0x0254, B:140:0x0258, B:141:0x0260, B:144:0x0267, B:148:0x0240, B:151:0x0249), top: B:119:0x0204 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014e A[SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m2295G0;
        Object obj2;
        Object obj3;
        WebView webView;
        Object obj4;
        Object obj5;
        C0911j c0911j;
        String str = "";
        int i8 = 0;
        int i9 = 0;
        r2 = false;
        boolean z8 = false;
        Object obj6 = "call to 'resume' before 'invoke' with coroutine";
        switch (this.f8995q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                C2519m1 c2519m1 = (C2519m1) this.f8997s;
                c2519m1.getClass();
                C12472F c12472f = new C12472F();
                c12472f.m19719i("https://api.ani.zip/mappings?anilist_id=" + this.f8996r);
                c12472f.m19715e("Accept", "application/json");
                C12476J m2010f = c2519m1.f9091a.m19710b(c12472f.m19712b()).m2010f();
                int i10 = m2010f.f52603p;
                try {
                    if (i10 == 404) {
                        m2295G0 = C1157z.f3959m;
                    } else {
                        if (!m2010f.m19739e()) {
                            throw new IllegalStateException(("AniZip HTTP " + i10).toString());
                        }
                        C11862s c11862s = c2519m1.f9092b;
                        KSerializer serializer = C2603s1.Companion.serializer();
                        AbstractC12477K abstractC12477K = m2010f.f52606s;
                        String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                        if (m19744m != null) {
                            str = m19744m;
                        }
                        List list = ((C2603s1) c11862s.m19038b(str, serializer)).f9355a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj7 : list) {
                            if (AbstractC7056w.m12384B0(((C2561p1) obj7).f9229a, "Fanart", true)) {
                                arrayList.add(obj7);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        while (i8 < size) {
                            Object obj8 = arrayList.get(i8);
                            i8++;
                            String str2 = ((C2561p1) obj8).f9230b;
                            if (str2 == null || AbstractC7049p.m12354c1(str2)) {
                                str2 = null;
                            }
                            if (str2 != null) {
                                arrayList2.add(str2);
                            }
                        }
                        m2295G0 = AbstractC1147p.m2295G0(arrayList2);
                    }
                    m2010f.close();
                    return m2295G0;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC3488b.m6408s(m2010f, th);
                        throw th2;
                    }
                }
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i11 = this.f8996r;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                this.f8996r = 1;
                Object m4449a = C2316X5.m4449a((C2316X5) this.f8997s, this);
                return m4449a == enumC2975a2 ? enumC2975a2 : m4449a;
            case 2:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                int i12 = this.f8996r;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                this.f8996r = 1;
                Object m4663a = C2454h6.m4663a((C2454h6) this.f8997s, this);
                return m4663a == enumC2975a3 ? enumC2975a3 : m4663a;
            case 3:
                EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                int i13 = this.f8996r;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C0374l c0374l = new C0374l(4, (C2519m1) this.f8997s);
                this.f8996r = 1;
                Object m13210B = AbstractC7635F.m13210B(executorC10362d, c0374l, this);
                return m13210B == enumC2975a4 ? enumC2975a4 : m13210B;
            case 4:
                Object obj9 = EnumC2975a.f10724m;
                int i14 = this.f8996r;
                try {
                    if (i14 == 0) {
                        AbstractC4759u.m7881Y(obj);
                        C10725c c10725c = C2542na.f9172g;
                        this.f8997s = c10725c;
                        this.f8996r = 1;
                        if (c10725c.m17199d(this) != obj9) {
                            obj2 = c10725c;
                        }
                        return obj9;
                    }
                    if (i14 != 1) {
                        if (i14 != 2) {
                            if (i14 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Object obj10 = (InterfaceC10723a) this.f8997s;
                            AbstractC4759u.m7881Y(obj);
                            obj4 = obj10;
                            if (((Boolean) obj).booleanValue()) {
                                C2542na c2542na = C2542na.f9166a;
                                C2542na.f9177l = SystemClock.elapsedRealtime() + 300000;
                                obj6 = obj4;
                            } else {
                                z8 = true;
                                obj6 = obj4;
                            }
                            obj9 = Boolean.valueOf(z8);
                            ((C10725c) obj6).m17201f(null);
                            return obj9;
                        }
                        Object obj11 = (InterfaceC10723a) this.f8997s;
                        AbstractC4759u.m7881Y(obj);
                        obj3 = obj11;
                        webView = (WebView) obj;
                        if (webView != null) {
                            C3057n0.f11008a.m5415e("PaheBridge clearance found no engine");
                            obj6 = obj3;
                            obj9 = Boolean.valueOf(z8);
                            ((C10725c) obj6).m17201f(null);
                            return obj9;
                        }
                        C2542na c2542na2 = C2542na.f9166a;
                        long j8 = AbstractC10102f.f43275g ? 20000L : 45000L;
                        this.f8997s = obj3;
                        this.f8996r = 3;
                        obj = c2542na2.m4771j(webView, j8, this);
                        obj4 = obj3;
                        if (obj == obj9) {
                            return obj9;
                        }
                        if (((Boolean) obj).booleanValue()) {
                        }
                        obj9 = Boolean.valueOf(z8);
                        ((C10725c) obj6).m17201f(null);
                        return obj9;
                    }
                    Object obj12 = (InterfaceC10723a) this.f8997s;
                    AbstractC4759u.m7881Y(obj);
                    obj2 = obj12;
                    C2542na c2542na3 = C2542na.f9166a;
                    long j9 = AbstractC10102f.f43275g ? 20000L : 45000L;
                    this.f8997s = obj2;
                    this.f8996r = 2;
                    obj = c2542na3.m4766c(j9, this);
                    obj3 = obj2;
                    if (obj == obj9) {
                        return obj9;
                    }
                    webView = (WebView) obj;
                    if (webView != null) {
                    }
                } catch (Throwable th3) {
                    ((C10725c) obj6).m17201f(null);
                    throw th3;
                }
            case 5:
                EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
                int i15 = this.f8996r;
                C5379n2 c5379n2 = (C5379n2) this.f8997s;
                if (i15 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    String encode = URLEncoder.encode(c5379n2.f21845b, "UTF-8");
                    C5257D0 c5257d0 = C5257D0.f21180a;
                    String m8443n = AbstractC5147m.m8443n("https://weebcentral.com/search/data?text=", encode, "&display_mode=Full+Display");
                    this.f8996r = 1;
                    obj = C5257D0.m8756c(m8443n, this);
                    if (obj == enumC2975a5) {
                        return enumC2975a5;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                String str3 = (String) obj;
                C5407u2 c5407u2 = C5407u2.f22003a;
                AbstractC5444k.m9028h(str3, "html");
                C5056h m9043a = C5470F.m9043a(str3, "");
                m9043a.getClass();
                C5682e m9657T = AbstractC5852a.m9657T("article a[href], a.line-clamp-1[href]", m9043a);
                AbstractC5444k.m9027g(m9657T, "select(...)");
                ArrayList arrayList3 = new ArrayList();
                int size2 = m9657T.size();
                int i16 = 0;
                while (i16 < size2) {
                    Object obj13 = m9657T.get(i16);
                    i16++;
                    C5060l c5060l = (C5060l) obj13;
                    C5407u2 c5407u22 = C5407u2.f22003a;
                    String mo8283h = c5060l.mo8283h("href");
                    AbstractC5444k.m9027g(mo8283h, "attr(...)");
                    C12505z m8875a = C5407u2.m8875a(mo8283h, "series");
                    if (m8875a != null) {
                        String m8267c0 = c5060l.m8267c0();
                        AbstractC5444k.m9027g(m8267c0, "text(...)");
                        String obj14 = AbstractC7049p.m12333E1(m8267c0).toString();
                        if (AbstractC7049p.m12354c1(obj14)) {
                            obj14 = null;
                        }
                        if (obj14 != null) {
                            c0911j = new C0911j(obj14, m8875a.f52740i);
                            if (c0911j == null) {
                                arrayList3.add(c0911j);
                            }
                        }
                    }
                    c0911j = null;
                    if (c0911j == null) {
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                int size3 = arrayList3.size();
                int i17 = 0;
                while (i17 < size3) {
                    Object obj15 = arrayList3.get(i17);
                    i17++;
                    if (hashSet.add((String) ((C0911j) obj15).f3269n)) {
                        arrayList4.add(obj15);
                    }
                }
                int size4 = arrayList4.size();
                while (true) {
                    if (i9 < size4) {
                        obj5 = arrayList4.get(i9);
                        i9++;
                        C0911j c0911j2 = (C0911j) obj5;
                        C5257D0 c5257d02 = C5257D0.f21180a;
                        if (!C5257D0.m8772u((String) c0911j2.f3268m, c5379n2.f21845b) && !C5257D0.m8772u((String) c0911j2.f3268m, c5379n2.f21846c)) {
                        }
                    } else {
                        obj5 = null;
                    }
                }
                C0911j c0911j3 = (C0911j) obj5;
                if (c0911j3 != null) {
                    return new C5359i2("Weeb Central", (String) c0911j3.f3269n, "weeb");
                }
                return null;
            case 6:
                EnumC2975a enumC2975a6 = EnumC2975a.f10724m;
                int i18 = this.f8996r;
                C7893J8 c7893j8 = (C7893J8) this.f8997s;
                if (i18 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    int i19 = c7893j8.f32595g;
                    EpisodesResult episodesResult = c7893j8.f32610n0;
                    Double d8 = new Double(c7893j8.f32561D);
                    this.f8996r = 1;
                    obj = C7893J8.m13488e(c7893j8, i19, episodesResult, d8, this);
                    if (obj == enumC2975a6) {
                        return enumC2975a6;
                    }
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                EpisodesResult episodesResult2 = (EpisodesResult) obj;
                if (episodesResult2 != c7893j8.f32610n0) {
                    c7893j8.f32610n0 = episodesResult2;
                    c7893j8.f32613p = AbstractC7913L8.m13542n(c7893j8.f32613p, c7893j8.m13518T(episodesResult2, Double.valueOf(c7893j8.f32561D)));
                }
                return C0900B.f3255a;
            case 7:
                EnumC2975a enumC2975a7 = EnumC2975a.f10724m;
                int i20 = this.f8996r;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                this.f8996r = 1;
                Object mo350c = ((InterfaceC5042c) this.f8997s).mo350c(this);
                return mo350c == enumC2975a7 ? enumC2975a7 : mo350c;
            case 8:
                EnumC2975a enumC2975a8 = EnumC2975a.f10724m;
                int i21 = this.f8996r;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9314i6 c9314i6 = C9314i6.f39245a;
                this.f8996r = 1;
                Object m15533i = c9314i6.m15533i((C9132P2) this.f8997s, this);
                return m15533i == enumC2975a8 ? enumC2975a8 : m15533i;
            case 9:
                EnumC2975a enumC2975a9 = EnumC2975a.f10724m;
                int i22 = this.f8996r;
                if (i22 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    this.f8996r = 1;
                    obj = c9466z1.m15721s((String) this.f8997s, this);
                    if (obj == enumC2975a9) {
                        return enumC2975a9;
                    }
                } else {
                    if (i22 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return new JSONObject((String) obj).getJSONArray("data");
            default:
                EnumC2975a enumC2975a10 = EnumC2975a.f10724m;
                int i23 = this.f8996r;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                this.f8996r = 1;
                Object mo350c2 = ((C12301D) this.f8997s).mo350c(this);
                return mo350c2 == enumC2975a10 ? enumC2975a10 : mo350c2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2491k1(C2519m1 c2519m1, int i8, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f8995q = 0;
        this.f8997s = c2519m1;
        this.f8996r = i8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2491k1(Object obj, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f8995q = i8;
        this.f8997s = obj;
    }
}

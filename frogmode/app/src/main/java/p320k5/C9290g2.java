package p320k5;

import android.os.SystemClock;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0916o;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1148q;
import p050F6.C1120B;
import p059G6.C1332j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p125O4.EnumC3464x1;
import p174U3.AbstractC4759u;
import p239b5.C6365P;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p304j$.util.concurrent.ConcurrentHashMap;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p442z0.AbstractC12295c;

/* renamed from: k5.g2 */
/* loaded from: classes3.dex */
public final class C9290g2 {

    /* renamed from: a */
    public static final C9290g2 f39159a = new C9290g2();

    /* renamed from: b */
    public static final Object f39160b = AbstractC1125G.m2226e0(new C0911j("General", AbstractC1148q.m2345h0("general", "legislative", "public", "interactive", "shop")), new C0911j("News", AbstractC1148q.m2345h0("news", "weather", "top-news")), new C0911j("Sports", AbstractC4759u.m7871M("sports")), new C0911j("Entertainment", AbstractC1148q.m2345h0("entertainment", "comedy", "series", "classic", "culture", "show")), new C0911j("Movies", AbstractC4759u.m7871M("movies")), new C0911j("Kids", AbstractC1148q.m2345h0("kids", "family", "animation")), new C0911j("Music", AbstractC4759u.m7871M("music")), new C0911j("Documentary", AbstractC1148q.m2345h0("documentary", "science")), new C0911j("Lifestyle", AbstractC1148q.m2345h0("lifestyle", "cooking", "travel", "outdoor", "auto", "relax")), new C0911j("Business", AbstractC4759u.m7871M("business")), new C0911j("Education", AbstractC4759u.m7871M("education")), new C0911j("Religious", AbstractC4759u.m7871M("religious")));

    /* renamed from: c */
    public static final ConcurrentHashMap f39161c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final ConcurrentHashMap f39162d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final C0916o f39163e = AbstractC12295c.m19507B(new C6365P(25));

    /* renamed from: f */
    public static final Set f39164f = AbstractC1130L.m2244W(EnumC3464x1.f12516o, EnumC3464x1.f12517p, EnumC3464x1.f12520s, EnumC3464x1.f12523v);

    /* renamed from: g */
    public static final ConcurrentHashMap f39165g = new ConcurrentHashMap();

    /* renamed from: h */
    public static final ConcurrentHashMap f39166h = new ConcurrentHashMap();

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(9:(2:3|(11:5|6|7|(1:(1:(14:11|12|13|14|15|(1:17)(1:37)|(2:(2:20|(1:22)(1:34))|35)(1:36)|24|25|(1:27)(1:33)|28|29|30|31)(2:43|44))(1:45))(5:91|(1:95)|96|(1:98)|31)|46|47|(3:49|(1:51)(1:54)|(3:53|30|31))|55|(5:77|78|79|(1:81)|82)(1:57)|(1:76)(1:62)|(8:(1:66)|65|25|(0)(0)|28|29|30|31)(4:67|68|(11:70|14|15|(0)(0)|(0)(0)|24|25|(0)(0)|28|29|30)|31)))|46|47|(0)|55|(0)(0)|(1:59)|76|(0)(0))|100|6|7|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0148, code lost:
    
        if (r0 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0042, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0095 A[Catch: all -> 0x00ec, TryCatch #5 {all -> 0x00ec, blocks: (B:47:0x0089, B:49:0x0095, B:53:0x009f, B:55:0x00a7, B:79:0x00e4, B:82:0x00e9, B:59:0x00f1, B:68:0x0103, B:85:0x00e0, B:78:0x00d8), top: B:46:0x0089, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v38, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.Set] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15447a(String str, AbstractC3097c abstractC3097c) {
        C9270e2 c9270e2;
        Object obj;
        int i8;
        InterfaceC10723a interfaceC10723a;
        String str2;
        Object putIfAbsent;
        long elapsedRealtime;
        C9240b2 c9240b2;
        C9361n4 m15599b;
        Object m7903z;
        C1120B c1120b;
        boolean z8;
        InterfaceC10723a interfaceC10723a2;
        String str3;
        long j8;
        Object m13218J;
        C1120B c1120b2;
        C1120B c1120b3;
        Set set;
        C1120B c1120b4;
        try {
            if (abstractC3097c instanceof C9270e2) {
                c9270e2 = (C9270e2) abstractC3097c;
                int i9 = c9270e2.f39080u;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9270e2.f39080u = i9 - Integer.MIN_VALUE;
                    Object obj2 = c9270e2.f39079t;
                    obj = EnumC2975a.f10724m;
                    i8 = c9270e2.f39080u;
                    C1120B c1120b5 = C1120B.f3914m;
                    ConcurrentHashMap concurrentHashMap = f39165g;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj2);
                        ConcurrentHashMap concurrentHashMap2 = f39166h;
                        Object obj3 = concurrentHashMap2.get(str);
                        if (obj3 == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(str, (obj3 = new C10725c()))) != null) {
                            obj3 = putIfAbsent;
                        }
                        InterfaceC10723a interfaceC10723a3 = (InterfaceC10723a) obj3;
                        c9270e2.f39075p = str;
                        c9270e2.f39076q = interfaceC10723a3;
                        c9270e2.f39080u = 1;
                        if (((C10725c) interfaceC10723a3).m17199d(c9270e2) != obj) {
                            interfaceC10723a = interfaceC10723a3;
                            str2 = str;
                        }
                        return obj;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j8 = c9270e2.f39078s;
                        set = c9270e2.f39077r;
                        interfaceC10723a2 = c9270e2.f39076q;
                        str3 = c9270e2.f39075p;
                        try {
                            AbstractC4759u.m7881Y(obj2);
                            set = set;
                            c1120b4 = set;
                            c1120b3 = (Set) obj2;
                        } catch (CancellationException e3) {
                            throw e3;
                        } catch (Exception unused) {
                            c1120b2 = set;
                            c1120b3 = null;
                            c1120b4 = c1120b2;
                            elapsedRealtime = j8;
                            str2 = str3;
                            if (c1120b3 == null) {
                            }
                            if (c1120b3 != null) {
                            }
                            z8 = r10;
                            concurrentHashMap.put(str2, new C9240b2(c1120b5, elapsedRealtime + (z8 ? 3600000L : 30000L)));
                            interfaceC10723a = interfaceC10723a2;
                            obj = c1120b5;
                            ((C10725c) interfaceC10723a).m17201f(null);
                            return obj;
                        }
                        elapsedRealtime = j8;
                        str2 = str3;
                        boolean z9 = c1120b3 == null;
                        if (c1120b3 != null) {
                            if (c1120b4 == null) {
                                C9240b2 c9240b22 = (C9240b2) concurrentHashMap.get(str2);
                                c1120b4 = c9240b22 != null ? c9240b22.f38955a : null;
                            }
                            c1120b5 = c1120b4;
                        } else {
                            c1120b5 = c1120b3;
                        }
                        z8 = z9;
                        concurrentHashMap.put(str2, new C9240b2(c1120b5, elapsedRealtime + (z8 ? 3600000L : 30000L)));
                        interfaceC10723a = interfaceC10723a2;
                        obj = c1120b5;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return obj;
                    }
                    InterfaceC10723a interfaceC10723a4 = c9270e2.f39076q;
                    str2 = c9270e2.f39075p;
                    AbstractC4759u.m7881Y(obj2);
                    interfaceC10723a = interfaceC10723a4;
                    elapsedRealtime = SystemClock.elapsedRealtime();
                    c9240b2 = (C9240b2) concurrentHashMap.get(str2);
                    if (c9240b2 != null) {
                        if (c9240b2.f38956b <= elapsedRealtime) {
                            c9240b2 = null;
                        }
                        if (c9240b2 != null) {
                            obj = c9240b2.f38955a;
                            ((C10725c) interfaceC10723a).m17201f(null);
                            return obj;
                        }
                    }
                    C9370o4 c9370o4 = new C9370o4("famelack-genre-" + str2, 56, "Famelack", "https://raw.githubusercontent.com/famelack/famelack-data/main/tv/categories/" + str2 + ".json", null);
                    C9379p4 c9379p4 = C9379p4.f39575a;
                    m15599b = C9379p4.m15599b(c9370o4);
                    if (m15599b == null) {
                        try {
                            m7903z = m15448b(m15599b.f39478a);
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        c1120b = (Set) m7903z;
                    } else {
                        c1120b = null;
                    }
                    z8 = m15599b == null && m15599b.f39479b && c1120b != null;
                    if (!z8) {
                        if (c1120b != null) {
                            c1120b5 = c1120b;
                        }
                        interfaceC10723a2 = interfaceC10723a;
                        concurrentHashMap.put(str2, new C9240b2(c1120b5, elapsedRealtime + (z8 ? 3600000L : 30000L)));
                        interfaceC10723a = interfaceC10723a2;
                        obj = c1120b5;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return obj;
                    }
                    try {
                        C9280f2 c9280f2 = new C9280f2(c9370o4, null);
                        c9270e2.f39075p = str2;
                        c9270e2.f39076q = interfaceC10723a;
                        c9270e2.f39077r = c1120b;
                        c9270e2.f39078s = elapsedRealtime;
                        c9270e2.f39080u = 2;
                        m13218J = AbstractC7635F.m13218J(3000L, c9280f2, c9270e2);
                    } catch (CancellationException e8) {
                        throw e8;
                    } catch (Exception unused2) {
                        interfaceC10723a2 = interfaceC10723a;
                        str3 = str2;
                        j8 = elapsedRealtime;
                        c1120b2 = c1120b;
                        c1120b3 = null;
                        c1120b4 = c1120b2;
                        elapsedRealtime = j8;
                        str2 = str3;
                        if (c1120b3 == null) {
                        }
                        if (c1120b3 != null) {
                        }
                        z8 = z9;
                        concurrentHashMap.put(str2, new C9240b2(c1120b5, elapsedRealtime + (z8 ? 3600000L : 30000L)));
                        interfaceC10723a = interfaceC10723a2;
                        obj = c1120b5;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return obj;
                    }
                    if (m13218J != obj) {
                        interfaceC10723a2 = interfaceC10723a;
                        obj2 = m13218J;
                        str3 = str2;
                        j8 = elapsedRealtime;
                        set = c1120b;
                        c1120b4 = set;
                        c1120b3 = (Set) obj2;
                        elapsedRealtime = j8;
                        str2 = str3;
                        if (c1120b3 == null) {
                        }
                        if (c1120b3 != null) {
                        }
                        z8 = z9;
                        concurrentHashMap.put(str2, new C9240b2(c1120b5, elapsedRealtime + (z8 ? 3600000L : 30000L)));
                        interfaceC10723a = interfaceC10723a2;
                        obj = c1120b5;
                        ((C10725c) interfaceC10723a).m17201f(null);
                    }
                    return obj;
                }
            }
            elapsedRealtime = SystemClock.elapsedRealtime();
            c9240b2 = (C9240b2) concurrentHashMap.get(str2);
            if (c9240b2 != null) {
            }
            C9370o4 c9370o42 = new C9370o4("famelack-genre-" + str2, 56, "Famelack", "https://raw.githubusercontent.com/famelack/famelack-data/main/tv/categories/" + str2 + ".json", null);
            C9379p4 c9379p42 = C9379p4.f39575a;
            m15599b = C9379p4.m15599b(c9370o42);
            if (m15599b == null) {
            }
            if (m15599b == null) {
            }
            if (!z8) {
            }
        } catch (Throwable th2) {
            th = th2;
            obj = interfaceC10723a;
            ((C10725c) obj).m17201f(null);
            throw th;
        }
        c9270e2 = new C9270e2(abstractC3097c);
        Object obj22 = c9270e2.f39079t;
        obj = EnumC2975a.f10724m;
        i8 = c9270e2.f39080u;
        C1120B c1120b52 = C1120B.f3914m;
        ConcurrentHashMap concurrentHashMap3 = f39165g;
        if (i8 != 0) {
        }
    }

    /* renamed from: b */
    public static C1332j m15448b(String str) {
        JSONArray jSONArray = new JSONArray(str);
        C1332j c1332j = new C1332j();
        int length = jSONArray.length();
        for (int i8 = 0; i8 < length; i8++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i8);
            if (optJSONObject != null && !optJSONObject.isNull("nanoid")) {
                String optString = optJSONObject.optString("nanoid");
                if (AbstractC7049p.m12354c1(optString)) {
                    optString = null;
                }
                if (optString != null) {
                    c1332j.add(optString);
                }
            }
        }
        return AbstractC12295c.m19531h(c1332j);
    }
}

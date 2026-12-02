package p437y4;

import android.os.SystemClock;
import com.anilili.data.model.AiringDayCount;
import com.anilili.data.model.AiringSchedule;
import com.anilili.data.model.AnimeStat;
import com.anilili.data.model.Category;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadata;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.HomeCollections;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListCollection;
import com.anilili.data.model.MediaPage;
import com.anilili.data.model.ProviderData;
import com.anilili.data.model.ScheduleDayCount;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.UserAvatar;
import com.anilili.data.model.Viewer;
import com.anilili.data.model.ViewerStatistics;
import com.anilili.data.model.WatchedFilter;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlinx.serialization.KSerializer;
import p008B.AbstractC0203L;
import p012B3.C0331a;
import p013B4.C0340b;
import p013B4.C0358t;
import p039E4.C0800C;
import p039E4.C0848m0;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1153v;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1122D;
import p050F6.C1123E;
import p050F6.C1134c;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p059G6.C1325c;
import p059G6.C1326d;
import p085J7.AbstractC1957d;
import p091K4.AbstractC2209P5;
import p091K4.AbstractC2217Q;
import p091K4.C2002A8;
import p091K4.C2008B0;
import p091K4.C2019Bb;
import p091K4.C2043D7;
import p091K4.C2058E8;
import p091K4.C2072F8;
import p091K4.C2074Fa;
import p091K4.C2075Fb;
import p091K4.C2100H8;
import p091K4.C2120J0;
import p091K4.C2156L8;
import p091K4.C2170M8;
import p091K4.C2183N7;
import p091K4.C2197O7;
import p091K4.C2211P7;
import p091K4.C2245S0;
import p091K4.C2252S7;
import p091K4.C2259T0;
import p091K4.C2292V7;
import p091K4.C2293V8;
import p091K4.C2298W0;
import p091K4.C2311X0;
import p091K4.C2321Xa;
import p091K4.C2324Y0;
import p091K4.C2339Z2;
import p091K4.C2345Z8;
import p091K4.C2349a;
import p091K4.C2359a9;
import p091K4.C2372b8;
import p091K4.C2375bb;
import p091K4.C2379c1;
import p091K4.C2382c4;
import p091K4.C2421f1;
import p091K4.C2424f4;
import p091K4.C2429f9;
import p091K4.C2435g1;
import p091K4.C2443g9;
import p091K4.C2457h9;
import p091K4.C2477j1;
import p091K4.C2498k8;
import p091K4.C2516lc;
import p091K4.C2519m1;
import p091K4.C2623t7;
import p091K4.C2708z8;
import p091K4.C2711zb;
import p091K4.EnumC2387c9;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p125O4.AbstractC3369d0;
import p125O4.C3284I1;
import p129P.AbstractC3487a;
import p140Q3.AbstractC3656a;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p184V4.C4948U0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p193W4.C5370l1;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p222a.AbstractC5852a;
import p241b7.AbstractC6437i;
import p241b7.C6431c;
import p241b7.C6433e;
import p241b7.C6434f;
import p241b7.C6438j;
import p247c4.C6491A;
import p247c4.C6494c;
import p247c4.C6507p;
import p259d7.AbstractC6904o;
import p259d7.C6892c;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7643J;
import p293h7.C7716x0;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7641I;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.OffsetDateTime;
import p304j$.time.YearMonth;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;
import p320k5.C9395r2;
import p322k7.C9528m0;
import p329l5.C10004t7;
import p329l5.C9743R2;
import p329l5.C9907j0;
import p329l5.C9912j5;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p357o7.ExecutorC10362d;
import p375q7.AbstractC10731i;
import p375q7.C10730h;
import p413v6.C11553f;
import p414v7.C11561E;
import p414v7.C11588d;
import p420w4.C11826u;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11846c;
import p423w7.C11849f;
import p442z0.AbstractC12295c;
import p445z3.C12387i;
import p446z4.AbstractC12440f;
import p446z4.C12438e;
import p446z4.EnumC12436d;

/* renamed from: y4.l1 */
/* loaded from: classes.dex */
public final class C12221l1 {

    /* renamed from: q */
    public static final Set f51585q = AbstractC1130L.m2244W("CURRENT", "REPEATING", "PLANNING", "PAUSED", "COMPLETED", "DROPPED");

    /* renamed from: r */
    public static final Set f51586r = AbstractC1130L.m2244W("FINISHED", "CANCELLED");

    /* renamed from: s */
    public static final Set f51587s = AbstractC12295c.m19518M("allanime");

    /* renamed from: a */
    public final C2379c1 f51588a;

    /* renamed from: b */
    public final C2074Fa f51589b;

    /* renamed from: c */
    public final C2382c4 f51590c;

    /* renamed from: d */
    public final C6494c f51591d;

    /* renamed from: e */
    public final C2435g1 f51592e;

    /* renamed from: f */
    public final C6507p f51593f;

    /* renamed from: g */
    public final C2211P7 f51594g;

    /* renamed from: h */
    public final C2075Fb f51595h;

    /* renamed from: i */
    public final C0358t f51596i;

    /* renamed from: j */
    public final C12234q f51597j;

    /* renamed from: k */
    public final C2519m1 f51598k;

    /* renamed from: l */
    public final C10730h f51599l;

    /* renamed from: m */
    public final C6491A f51600m;

    /* renamed from: n */
    public final C10207e f51601n;

    /* renamed from: o */
    public final ConcurrentHashMap f51602o;

    /* renamed from: p */
    public final ConcurrentHashMap f51603p;

    public C12221l1(C2379c1 c2379c1, C2074Fa c2074Fa, C2382c4 c2382c4, C6494c c6494c, C2435g1 c2435g1, C6507p c6507p, C2211P7 c2211p7, C2075Fb c2075Fb, C0358t c0358t, C12234q c12234q, C2519m1 c2519m1) {
        this.f51588a = c2379c1;
        this.f51589b = c2074Fa;
        this.f51590c = c2382c4;
        this.f51591d = c6494c;
        this.f51592e = c2435g1;
        this.f51593f = c6507p;
        this.f51594g = c2211p7;
        this.f51595h = c2075Fb;
        this.f51596i = c0358t;
        this.f51597j = c12234q;
        this.f51598k = c2519m1;
        int i8 = AbstractC10731i.f45674a;
        this.f51599l = new C10730h(2);
        this.f51600m = new C6491A(22);
        this.f51601n = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));
        this.f51602o = new ConcurrentHashMap();
        this.f51603p = new ConcurrentHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    public static EpisodesResult m19385E(EpisodesResult episodesResult, EpisodesResult episodesResult2) {
        AbstractC5444k.m9028h(episodesResult, "a");
        AbstractC5444k.m9028h(episodesResult2, "b");
        Set m2337w1 = AbstractC1147p.m2337w1(episodesResult2.getProviderNames());
        List<ProviderData> providers = episodesResult.getProviders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : providers) {
            if (!m2337w1.contains(((ProviderData) obj).getName())) {
                arrayList.add(obj);
            }
        }
        return new EpisodesResult(AbstractC1147p.m2324j1(AbstractC1147p.m2317c1(arrayList, episodesResult2.getProviders()), new C0331a(21)), null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: G */
    public static Object m19386G(C12221l1 c12221l1, int i8, C4948U0 c4948u0) {
        c12221l1.getClass();
        return c12221l1.m19406D("movies:" + i8, 14400000L, false, new C12220l0(c12221l1, i8, null, 2), c4948u0);
    }

    /* renamed from: I */
    public static Object m19387I(C12221l1 c12221l1, int i8, C4948U0 c4948u0) {
        c12221l1.getClass();
        C2349a m7646h = AbstractC4587d.m7646h();
        StringBuilder m8450u = AbstractC5147m.m8450u("popular:", m7646h.m4493b(), m7646h.m4492a(), "-", ":");
        m8450u.append(i8);
        return c12221l1.m19406D(m8450u.toString(), 14400000L, false, new C9395r2(c12221l1, m7646h, i8, (InterfaceC2717d) null), c4948u0);
    }

    /* renamed from: M */
    public static Object m19388M(C12221l1 c12221l1, int i8, C4948U0 c4948u0) {
        c12221l1.getClass();
        return c12221l1.m19406D("recent:" + i8, 1800000L, false, new C12220l0(c12221l1, i8, null, 4), c4948u0);
    }

    /* renamed from: O */
    public static final long m19389O(String str, String str2) {
        if (AbstractC5444k.m9023c(str2, str)) {
            return 120000L;
        }
        C12263z1 c12263z1 = C12263z1.f51811a;
        EnumC12257x1 m19482j = C12263z1.m19482j(str2);
        EnumC12257x1 enumC12257x1 = EnumC12257x1.f51789m;
        if (m19482j == enumC12257x1) {
            return 45000L;
        }
        return (C12263z1.m19482j(str2) == enumC12257x1 || C12263z1.f51820j.contains(str2)) ? 25000L : 8000L;
    }

    /* renamed from: P */
    public static /* synthetic */ Object m19390P(C12221l1 c12221l1, int i8, double d8, String str, Category category, SourceVariant sourceVariant, EpisodesResult episodesResult, Set set, Set set2, int i9, boolean z8, String str2, AbstractC3097c abstractC3097c, int i10) {
        int i11 = i10 & 64;
        C1120B c1120b = C1120B.f3914m;
        return c12221l1.m19412N(i8, d8, str, category, sourceVariant, episodesResult, i11 != 0 ? c1120b : set, (i10 & 128) != 0 ? c1120b : set2, (i10 & 256) != 0 ? 5 : i9, (i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0, (i10 & 1024) != 0, (i10 & 2048) != 0 ? false : z8, (i10 & 4096) != 0 ? null : str2, abstractC3097c);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19392a(C12221l1 c12221l1, int i8, int i9, int i10, double d8, AbstractC3097c abstractC3097c) {
        C12253w0 c12253w0;
        int i11;
        int i12;
        Object obj;
        int i13;
        double d9;
        C2498k8 c2498k8;
        Object m7903z;
        c12221l1.getClass();
        if (abstractC3097c instanceof C12253w0) {
            c12253w0 = (C12253w0) abstractC3097c;
            int i14 = c12253w0.f51773u;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c12253w0.f51773u = i14 - Integer.MIN_VALUE;
                Object obj2 = c12253w0.f51771s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i11 = c12253w0.f51773u;
                if (i11 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    i12 = i9;
                    c12253w0.f51768p = i12;
                    c12253w0.f51769q = i10;
                    c12253w0.f51770r = d8;
                    c12253w0.f51773u = 1;
                    Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2197O7(i8, c12221l1.f51594g, null), c12253w0);
                    if (m13216H == enumC2975a) {
                        return enumC2975a;
                    }
                    obj = m13216H;
                    i13 = i10;
                    d9 = d8;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d9 = c12253w0.f51770r;
                    i13 = c12253w0.f51769q;
                    int i15 = c12253w0.f51768p;
                    AbstractC4759u.m7881Y(obj2);
                    obj = obj2;
                    i12 = i15;
                }
                c2498k8 = (C2498k8) obj;
                if (c2498k8 != null) {
                    return null;
                }
                Integer m4719b = c2498k8.m4719b();
                if (m4719b == null || m4719b.intValue() != i12) {
                    c2498k8 = null;
                }
                if (c2498k8 == null) {
                    return null;
                }
                Iterable<C11849f> iterable = (List) c2498k8.m4718a().get(String.valueOf(i13));
                if (iterable == null) {
                    iterable = C1157z.f3959m;
                }
                ArrayList arrayList = new ArrayList();
                for (C11849f c11849f : iterable) {
                    try {
                        String mo19035a = AbstractC11858o.m19054k(c11849f.get(0)).mo19035a();
                        double parseDouble = Double.parseDouble(AbstractC11858o.m19054k(c11849f.get(1)).mo19035a());
                        double parseDouble2 = Double.parseDouble(AbstractC11858o.m19054k(c11849f.get(2)).mo19035a());
                        Double m12381w0 = AbstractC7055v.m12381w0(AbstractC11858o.m19054k(c11849f.get(3)).mo19035a());
                        Double d10 = (m12381w0 == null || m12381w0.doubleValue() <= 0.0d) ? null : m12381w0;
                        AbstractC11857n abstractC11857n = (AbstractC11857n) AbstractC1147p.m2302N0(4, c11849f);
                        m7903z = new C2421f1(mo19035a, parseDouble, parseDouble2, d10, abstractC11857n != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n)) : null);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    C2421f1 c2421f1 = (C2421f1) m7903z;
                    if (c2421f1 != null) {
                        arrayList.add(c2421f1);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return C2435g1.m4643d(arrayList, d9);
            }
        }
        c12253w0 = new C12253w0(c12221l1, abstractC3097c);
        Object obj22 = c12253w0.f51771s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i11 = c12253w0.f51773u;
        if (i11 != 0) {
        }
        c2498k8 = (C2498k8) obj;
        if (c2498k8 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19393b(C12221l1 c12221l1, int i8, int i9, double d8, AbstractC3097c abstractC3097c) {
        C12125D0 c12125d0;
        int i10;
        int i11;
        Object obj;
        Object m857f;
        Object obj2;
        double d9;
        C0911j m9652O;
        int i12 = i8;
        c12221l1.getClass();
        if (abstractC3097c instanceof C12125D0) {
            c12125d0 = (C12125D0) abstractC3097c;
            int i13 = c12125d0.f51162u;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c12125d0.f51162u = i13 - Integer.MIN_VALUE;
                C12125D0 c12125d02 = c12125d0;
                Object obj3 = c12125d02.f51160s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c12125d02.f51162u;
                InterfaceC2717d interfaceC2717d = null;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    c12125d02.f51157p = i12;
                    i11 = i9;
                    c12125d02.f51158q = i11;
                    c12125d02.f51159r = d8;
                    c12125d02.f51162u = 1;
                    obj = null;
                    m857f = c12221l1.f51596i.m857f(AbstractC10303E.m16467u(i12, "aniskip-rules:v1:"), AbstractC10108l.m16108K(C2477j1.Companion.serializer()), 604800000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, new C12220l0(c12221l1, i12, interfaceC2717d, 5), c12125d02);
                    if (m857f == enumC2975a) {
                        return enumC2975a;
                    }
                    obj2 = m857f;
                    d9 = d8;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d9 = c12125d02.f51159r;
                    int i14 = c12125d02.f51158q;
                    int i15 = c12125d02.f51157p;
                    AbstractC4759u.m7881Y(obj3);
                    obj = null;
                    obj2 = obj3;
                    i11 = i14;
                    i12 = i15;
                }
                m9652O = AbstractC5852a.m9652O(i12, i11, (List) obj2);
                if (m9652O != null) {
                    return obj;
                }
                int intValue = ((Number) m9652O.f3268m).intValue();
                int intValue2 = ((Number) m9652O.f3269n).intValue();
                C3057n0 c3057n0 = C3057n0.f11008a;
                StringBuilder m517r = AbstractC0203L.m517r(i12, i11, "AniSkip redirect malId=", " episode=", " -> malId=");
                m517r.append(intValue);
                m517r.append(" episode=");
                m517r.append(intValue2);
                c3057n0.m5415e(m517r.toString());
                return c12221l1.f51592e.m4645c(d9, intValue, intValue2);
            }
        }
        c12125d0 = new C12125D0(c12221l1, abstractC3097c);
        C12125D0 c12125d022 = c12125d0;
        Object obj32 = c12125d022.f51160s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c12125d022.f51162u;
        InterfaceC2717d interfaceC2717d2 = null;
        if (i10 != 0) {
        }
        m9652O = AbstractC5852a.m9652O(i12, i11, (List) obj2);
        if (m9652O != null) {
        }
    }

    /* renamed from: e0 */
    public static Object m19394e0(C12221l1 c12221l1, int i8, C4948U0 c4948u0) {
        c12221l1.getClass();
        return c12221l1.m19406D("top:" + i8, 14400000L, false, new C12220l0(c12221l1, i8, null, 6), c4948u0);
    }

    /* renamed from: f */
    public static /* synthetic */ Object m19395f(C12221l1 c12221l1, int i8, boolean z8, Long l8, InterfaceC2717d interfaceC2717d, int i9) {
        if ((i9 & 2) != 0) {
            z8 = false;
        }
        if ((i9 & 4) != 0) {
            l8 = null;
        }
        return c12221l1.m19428e(i8, z8, l8, interfaceC2717d);
    }

    /* renamed from: f0 */
    public static Object m19396f0(C12221l1 c12221l1, int i8, AbstractC3103i abstractC3103i) {
        c12221l1.getClass();
        return c12221l1.m19406D("trending:" + i8, 14400000L, false, new C12220l0(c12221l1, i8, null, 7), abstractC3103i);
    }

    /* renamed from: g0 */
    public static Object m19397g0(C12221l1 c12221l1, int i8, C4948U0 c4948u0) {
        c12221l1.getClass();
        return c12221l1.m19406D("upcoming:" + i8, 14400000L, false, new C12220l0(c12221l1, i8, null, 8), c4948u0);
    }

    /* renamed from: l */
    public static C6438j m19398l(LocalDate localDate) {
        ZoneId systemDefault = ZoneId.systemDefault();
        long epochSecond = localDate.atStartOfDay(systemDefault).toEpochSecond();
        long epochSecond2 = localDate.plusDays(1L).atStartOfDay(systemDefault).toEpochSecond();
        if (epochSecond2 > Long.MIN_VALUE) {
            return new C6438j(epochSecond, epochSecond2 - 1);
        }
        C6438j c6438j = C6438j.f25963p;
        return AbstractC6437i.m11016F();
    }

    /* renamed from: l0 */
    public static final ArrayList m19399l0(List list, Set set) {
        List<EpisodeItem> list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        for (EpisodeItem episodeItem : list2) {
            if (episodeItem.getNumber() % 1.0d == 0.0d && set.contains(Integer.valueOf((int) episodeItem.getNumber())) && !episodeItem.getFiller()) {
                episodeItem = EpisodeItem.copy$default(episodeItem, null, 0.0d, null, null, true, null, null, null, null, false, null, 2031, null);
            }
            arrayList.add(episodeItem);
        }
        return arrayList;
    }

    /* renamed from: q */
    public static /* synthetic */ Object m19400q(C12221l1 c12221l1, int i8, Set set, C5370l1 c5370l1, AbstractC3103i abstractC3103i, int i9) {
        boolean z8 = (i9 & 4) == 0;
        if ((i9 & 8) != 0) {
            c5370l1 = null;
        }
        return c12221l1.m19444p(i8, set, z8, c5370l1, abstractC3103i);
    }

    /* renamed from: s */
    public static boolean m19401s() {
        return ((Boolean) ((C9528m0) C2880c2.f10135L.f40064m).getValue()).booleanValue();
    }

    /* renamed from: v */
    public static /* synthetic */ Object m19402v(C12221l1 c12221l1, boolean z8, Long l8, AbstractC3097c abstractC3097c, int i8) {
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        if ((i8 & 2) != 0) {
            l8 = null;
        }
        return c12221l1.m19447u(z8, l8, abstractC3097c);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:42|43|44|45|46|47|48|(9:50|14|15|16|17|(0)|20|21|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x017b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x017c, code lost:
    
        r2 = r21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0106 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:13:0x003c, B:14:0x0157, B:31:0x00f5, B:33:0x00fb, B:37:0x0106, B:72:0x0058), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0124 A[Catch: all -> 0x017f, TRY_ENTER, TryCatch #4 {all -> 0x017f, blocks: (B:29:0x00f1, B:40:0x0124, B:42:0x012a, B:45:0x0139), top: B:28:0x00f1 }] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0187 -> B:15:0x0189). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0155 -> B:14:0x0157). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0193 -> B:16:0x018a). Please report as a decompilation issue!!! */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19403A(Collection collection, AbstractC3097c abstractC3097c) {
        C12241s0 c12241s0;
        ?? r52;
        Set set;
        Object m7903z;
        C12221l1 c12221l1;
        Integer num;
        C12241s0 c12241s02;
        Integer idMal;
        Set set2;
        Iterator it;
        C12241s0 c12241s03;
        Iterator it2;
        Throwable m1988a;
        Iterator it3;
        Collection collection2;
        int i8;
        C12221l1 c12221l12 = this;
        if (!(abstractC3097c instanceof C12241s0) || (r52 = (i8 = (c12241s0 = (C12241s0) abstractC3097c).f51723v) & Integer.MIN_VALUE) == 0) {
            c12241s0 = new C12241s0(c12221l12, abstractC3097c);
        } else {
            c12241s0.f51723v = i8 - Integer.MIN_VALUE;
        }
        Object obj = c12241s0.f51721t;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = c12241s0.f51723v;
        C0900B c0900b = C0900B.f3255a;
        try {
        } catch (Throwable th) {
            th = th;
            m7903z = AbstractC4759u.m7903z(th);
            it2 = r52;
            it = it2;
            set2 = set;
            c12241s03 = c12241s0;
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
            }
            c12221l12 = this;
            if (it.hasNext()) {
            }
            return c0900b;
        }
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!collection.isEmpty()) {
                c12241s0.f51717p = collection;
                c12241s0.f51723v = 1;
                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2058E8(c12221l12.f51593f, null), c12241s0);
                if (obj != enumC2975a) {
                    collection2 = collection;
                }
                return enumC2975a;
            }
            return c0900b;
        }
        if (i9 != 1) {
            if (i9 == 2) {
                i9 = c12241s0.f51720s;
                C12221l1 c12221l13 = (C12221l1) c12241s0.f51719r;
                Iterator it4 = c12241s0.f51718q;
                set = (Set) c12241s0.f51717p;
                AbstractC4759u.m7881Y(obj);
                c12221l1 = c12221l13;
                r52 = it4;
                Media media = (Media) obj;
                if (media != null) {
                }
                if (num == null) {
                }
                c12241s0 = c12241s0;
                it3 = r52;
                m7903z = c0900b;
                it2 = it3;
                it = it2;
                set2 = set;
                c12241s03 = c12241s0;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                c12221l12 = this;
                if (it.hasNext()) {
                }
                return c0900b;
            }
            if (i9 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i9 = c12241s0.f51720s;
            num = (Integer) c12241s0.f51719r;
            Iterator it5 = c12241s0.f51718q;
            set = (Set) c12241s0.f51717p;
            AbstractC4759u.m7881Y(obj);
            r52 = it5;
            C3057n0.f11008a.m5415e("MAL saved sync added malId=" + num + " (id=" + i9 + ")");
            it3 = r52;
            m7903z = c0900b;
            it2 = it3;
            it = it2;
            set2 = set;
            c12241s03 = c12241s0;
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                AbstractC10303E.m16440D("MAL saved sync failed id=", i9, C3057n0.f11008a, m1988a);
            }
            c12221l12 = this;
            if (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                try {
                } catch (Throwable th2) {
                    th = th2;
                    i9 = intValue;
                    c12241s0 = c12241s03;
                    r52 = it;
                    set = set2;
                    m7903z = AbstractC4759u.m7903z(th);
                    it2 = r52;
                    it = it2;
                    set2 = set;
                    c12241s03 = c12241s0;
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    c12221l12 = this;
                    if (it.hasNext()) {
                    }
                    return c0900b;
                }
                c12241s03.f51717p = set2;
                c12241s03.f51718q = it;
                c12241s03.f51719r = c12221l12;
                c12241s03.f51720s = intValue;
                c12241s03.f51723v = 2;
                obj = m19395f(c12221l12, intValue, false, null, c12241s03, 6);
                if (obj != enumC2975a) {
                    c12221l1 = this;
                    i9 = intValue;
                    c12241s0 = c12241s03;
                    r52 = it;
                    set = set2;
                    try {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    Media media2 = (Media) obj;
                    num = (media2 != null || (idMal = media2.getIdMal()) == null || idMal.intValue() <= 0) ? null : idMal;
                    if (num == null) {
                        C3057n0.f11008a.m5415e("MAL saved sync skipped id=" + i9 + ": no MAL id on AniList");
                    } else if (!set.contains(num)) {
                        C6507p c6507p = c12221l1.f51593f;
                        int intValue2 = num.intValue();
                        try {
                        } catch (Throwable th4) {
                            th = th4;
                            c12241s02 = c12241s0;
                        }
                        c12241s0.f51717p = set;
                        c12241s0.f51718q = r52;
                        c12241s0.f51719r = num;
                        c12241s0.f51720s = i9;
                        c12241s0.f51723v = 3;
                        c12241s02 = c12241s0;
                        if (C6507p.m11369w(c6507p, intValue2, null, "plan_to_watch", null, null, null, null, false, c12241s02, 250) != enumC2975a) {
                            c12241s0 = c12241s02;
                            r52 = r52;
                            C3057n0.f11008a.m5415e("MAL saved sync added malId=" + num + " (id=" + i9 + ")");
                            it3 = r52;
                            m7903z = c0900b;
                            it2 = it3;
                            it = it2;
                            set2 = set;
                            c12241s03 = c12241s0;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                            }
                            c12221l12 = this;
                            if (it.hasNext()) {
                            }
                        }
                    }
                    c12241s0 = c12241s0;
                    it3 = r52;
                    m7903z = c0900b;
                    it2 = it3;
                    it = it2;
                    set2 = set;
                    c12241s03 = c12241s0;
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    c12221l12 = this;
                    if (it.hasNext()) {
                    }
                }
                return enumC2975a;
            }
            return c0900b;
        }
        collection2 = c12241s0.f51717p;
        AbstractC4759u.m7881Y(obj);
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
        Iterator it6 = iterable.iterator();
        while (it6.hasNext()) {
            arrayList.add(new Integer(((C2170M8) it6.next()).m4315a()));
        }
        set2 = AbstractC1147p.m2337w1(arrayList);
        c12241s03 = c12241s0;
        it = collection2.iterator();
        if (it.hasNext()) {
        }
        return c0900b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r0v8, types: [E6.l] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19404B(AbstractC3097c abstractC3097c) {
        C12244t0 c12244t0;
        int i8;
        String m4618c;
        Long l8;
        if (abstractC3097c instanceof C12244t0) {
            c12244t0 = (C12244t0) abstractC3097c;
            int i9 = c12244t0.f51742r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12244t0.f51742r = i9 - Integer.MIN_VALUE;
                Object obj = c12244t0.f51740p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12244t0.f51742r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12244t0.f51742r = 1;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2156L8(this.f51593f, null), c12244t0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C2429f9 c2429f9 = (C2429f9) obj;
                C2708z8 m4616a = c2429f9.m4616a();
                int m4617b = c2429f9.m4617b();
                String m4619d = c2429f9.m4619d();
                UserAvatar userAvatar = new UserAvatar(c2429f9.m4620e());
                m4618c = c2429f9.m4618c();
                if (m4618c != null) {
                    try {
                        l8 = new Long(OffsetDateTime.parse(m4618c).toEpochSecond());
                    } catch (Throwable th) {
                        l8 = AbstractC4759u.m7903z(th);
                    }
                    r6 = l8 instanceof C0913l ? null : l8;
                }
                return new Viewer(m4617b, m4619d, userAvatar, null, r6, new ViewerStatistics(new AnimeStat(m4616a == null ? m4616a.m4907c() : 0, 0, (long) ((m4616a == null ? m4616a.m4906b() : 0.0d) * 1440), m4616a == null ? m4616a.m4905a() : 0.0d, 2, (AbstractC5439f) null)));
            }
        }
        c12244t0 = new C12244t0(this, abstractC3097c);
        Object obj2 = c12244t0.f51740p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12244t0.f51742r;
        if (i8 != 0) {
        }
        C2429f9 c2429f92 = (C2429f9) obj2;
        C2708z8 m4616a2 = c2429f92.m4616a();
        int m4617b2 = c2429f92.m4617b();
        String m4619d2 = c2429f92.m4619d();
        UserAvatar userAvatar2 = new UserAvatar(c2429f92.m4620e());
        m4618c = c2429f92.m4618c();
        if (m4618c != null) {
        }
        return new Viewer(m4617b2, m4619d2, userAvatar2, null, r6, new ViewerStatistics(new AnimeStat(m4616a2 == null ? m4616a2.m4907c() : 0, 0, (long) ((m4616a2 == null ? m4616a2.m4906b() : 0.0d) * 1440), m4616a2 == null ? m4616a2.m4905a() : 0.0d, 2, (AbstractC5439f) null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00c5 -> B:10:0x00cc). Please report as a decompilation issue!!! */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19405C(Collection collection, AbstractC3097c abstractC3097c) {
        C12247u0 c12247u0;
        int i8;
        Collection arrayList;
        Iterator m7884b0;
        Object m857f;
        if (abstractC3097c instanceof C12247u0) {
            c12247u0 = (C12247u0) abstractC3097c;
            int i9 = c12247u0.f51751u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12247u0.f51751u = i9 - Integer.MIN_VALUE;
                Object obj = c12247u0.f51749s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12247u0.f51751u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    arrayList = new ArrayList();
                    C6892c m12204q0 = AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(collection), new C11553f(16)), new C0340b(22));
                    AbstractC4759u.m7900v(50, 50);
                    ArrayList m12200C0 = AbstractC6904o.m12200C0(m12204q0);
                    AbstractC1153v.m2356s0(m12200C0);
                    m7884b0 = AbstractC4759u.m7884b0(m12200C0.iterator(), 50, 50);
                    if (m7884b0.hasNext()) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Collection collection2 = c12247u0.f51748r;
                    Iterator it = c12247u0.f51747q;
                    Collection collection3 = (List) c12247u0.f51746p;
                    AbstractC4759u.m7881Y(obj);
                    AbstractC1154w.m2361v0(collection2, (Iterable) obj);
                    m7884b0 = it;
                    arrayList = collection3;
                    if (m7884b0.hasNext()) {
                        List list = (List) m7884b0.next();
                        Collection collection4 = arrayList;
                        String m19461a = AbstractC12248u1.m19461a("anilist_batch:v2:", list);
                        C11588d m16108K = AbstractC10108l.m16108K(Media.Companion.serializer());
                        C12142J c12142j = new C12142J(this, list, null, 3);
                        c12247u0.f51746p = (List) arrayList;
                        c12247u0.f51747q = m7884b0;
                        c12247u0.f51748r = collection4;
                        c12247u0.f51751u = 1;
                        C12247u0 c12247u02 = c12247u0;
                        m857f = this.f51596i.m857f(m19461a, m16108K, 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12142j, c12247u02);
                        if (m857f == enumC2975a) {
                            return enumC2975a;
                        }
                        collection3 = arrayList;
                        obj = m857f;
                        it = m7884b0;
                        c12247u0 = c12247u02;
                        collection2 = collection4;
                        AbstractC1154w.m2361v0(collection2, (Iterable) obj);
                        m7884b0 = it;
                        arrayList = collection3;
                        if (m7884b0.hasNext()) {
                            return arrayList;
                        }
                    }
                }
            }
        }
        c12247u0 = new C12247u0(this, abstractC3097c);
        Object obj2 = c12247u0.f51749s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12247u0.f51751u;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19406D(String str, long j8, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        C12250v0 c12250v0;
        int i8;
        Object m857f;
        boolean z9;
        if (interfaceC2717d instanceof C12250v0) {
            c12250v0 = (C12250v0) interfaceC2717d;
            int i9 = c12250v0.f51761s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12250v0.f51761s = i9 - Integer.MIN_VALUE;
                C12250v0 c12250v02 = c12250v0;
                Object obj = c12250v02.f51759q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12250v02.f51761s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    boolean m19401s = m19401s();
                    String m8444o = AbstractC5147m.m8444o("media:v2:", str, ":", m19401s ? "sfw" : "all");
                    KSerializer serializer = MediaPage.Companion.serializer();
                    C11826u c11826u = new C11826u(11);
                    c12250v02.f51758p = m19401s;
                    c12250v02.f51761s = 1;
                    m857f = this.f51596i.m857f(m8444o, serializer, j8, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z8, (r29 & 32) != 0 ? new C0340b(0) : c11826u, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, interfaceC5042c, c12250v02);
                    if (m857f == enumC2975a) {
                        return enumC2975a;
                    }
                    z9 = m19401s;
                    obj = m857f;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z9 = c12250v02.f51758p;
                    AbstractC4759u.m7881Y(obj);
                }
                MediaPage mediaPage = (MediaPage) obj;
                if (z9) {
                    return mediaPage;
                }
                List<Media> items = mediaPage.getItems();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : items) {
                    if (!((Media) obj2).isAdult()) {
                        arrayList.add(obj2);
                    }
                }
                return MediaPage.copy$default(mediaPage, arrayList, false, 0, 0, 14, null);
            }
        }
        c12250v0 = new C12250v0(this, interfaceC2717d);
        C12250v0 c12250v022 = c12250v0;
        Object obj3 = c12250v022.f51759q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12250v022.f51761s;
        if (i8 != 0) {
        }
        MediaPage mediaPage2 = (MediaPage) obj3;
        if (z9) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [W6.f, java.util.List, y4.l1] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19407F(int i8, boolean z8, AbstractC3097c abstractC3097c) {
        C12256x0 c12256x0;
        int i9;
        ?? r02;
        int i10;
        Object m857f;
        C12221l1 c12221l1;
        C12221l1 c12221l12;
        Set set;
        int i11 = i8;
        if (abstractC3097c instanceof C12256x0) {
            c12256x0 = (C12256x0) abstractC3097c;
            int i12 = c12256x0.f51788u;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c12256x0.f51788u = i12 - Integer.MIN_VALUE;
                C12256x0 c12256x02 = c12256x0;
                Object obj = c12256x02.f51786s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12256x02.f51788u;
                int i13 = 2;
                List list = null;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (AbstractC1957d.m4043D(i11)) {
                        return new EpisodesResult(C1157z.f3959m, list, i13, objArr2 == true ? 1 : 0);
                    }
                    String m16467u = AbstractC10303E.m16467u(i11, "episodes:v5:miruro:");
                    KSerializer serializer = EpisodesResult.Companion.serializer();
                    C12220l0 c12220l0 = new C12220l0(this, i11, objArr == true ? 1 : 0, 1);
                    c12256x02.f51784q = this;
                    c12256x02.f51785r = this;
                    c12256x02.f51783p = i11;
                    c12256x02.f51788u = 1;
                    r02 = 0;
                    i10 = 2;
                    m857f = this.f51596i.m857f(m16467u, serializer, 7200000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z8, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12220l0, c12256x02);
                    if (m857f != enumC2975a) {
                        c12221l1 = this;
                        c12221l12 = c12221l1;
                    }
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                i11 = c12256x02.f51783p;
                C12221l1 c12221l13 = c12256x02.f51785r;
                C12221l1 c12221l14 = c12256x02.f51784q;
                AbstractC4759u.m7881Y(obj);
                c12221l12 = c12221l14;
                r02 = 0;
                c12221l1 = c12221l13;
                m857f = obj;
                i10 = 2;
                EpisodesResult episodesResult = (EpisodesResult) m857f;
                c12221l1.getClass();
                set = (Set) ((C9528m0) C2880c2.f10225c2.f40064m).getValue();
                if (!set.isEmpty()) {
                    List<ProviderData> providers = episodesResult.getProviders();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : providers) {
                        String lowerCase = ((ProviderData) obj2).getName().toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        if (!set.contains(lowerCase)) {
                            arrayList.add(obj2);
                        }
                    }
                    episodesResult = new EpisodesResult(arrayList, r02, i10, r02);
                }
                c12256x02.f51784q = r02;
                c12256x02.f51785r = r02;
                c12256x02.f51788u = i10;
                Object m19437k0 = c12221l12.m19437k0(episodesResult, i11, c12256x02);
                return m19437k0 != enumC2975a ? enumC2975a : m19437k0;
            }
        }
        c12256x0 = new C12256x0(this, abstractC3097c);
        C12256x0 c12256x022 = c12256x0;
        Object obj3 = c12256x022.f51786s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12256x022.f51788u;
        int i132 = 2;
        List list2 = null;
        Object[] objArr3 = 0;
        Object[] objArr22 = 0;
        if (i9 != 0) {
        }
        EpisodesResult episodesResult2 = (EpisodesResult) m857f;
        c12221l1.getClass();
        set = (Set) ((C9528m0) C2880c2.f10225c2.f40064m).getValue();
        if (!set.isEmpty()) {
        }
        c12256x022.f51784q = r02;
        c12256x022.f51785r = r02;
        c12256x022.f51788u = i10;
        Object m19437k02 = c12221l12.m19437k0(episodesResult2, i11, c12256x022);
        if (m19437k02 != enumC2975a2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19408H(AbstractC3097c abstractC3097c) {
        C12259y0 c12259y0;
        int i8;
        HomeCollections homeCollections;
        if (abstractC3097c instanceof C12259y0) {
            c12259y0 = (C12259y0) abstractC3097c;
            int i9 = c12259y0.f51800r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12259y0.f51800r = i9 - Integer.MIN_VALUE;
                Object obj = c12259y0.f51798p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12259y0.f51800r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12259y0.f51800r = 1;
                    obj = this.f51597j.m19453b(c12259y0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                homeCollections = (HomeCollections) obj;
                if (!homeCollections.getPopular().isEmpty()) {
                    return null;
                }
                if (!m19401s()) {
                    return homeCollections;
                }
                List<Media> spotlight = homeCollections.getSpotlight();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : spotlight) {
                    if (!((Media) obj2).isAdult()) {
                        arrayList.add(obj2);
                    }
                }
                List<Media> newest = homeCollections.getNewest();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : newest) {
                    if (!((Media) obj3).isAdult()) {
                        arrayList2.add(obj3);
                    }
                }
                List<Media> popular = homeCollections.getPopular();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : popular) {
                    if (!((Media) obj4).isAdult()) {
                        arrayList3.add(obj4);
                    }
                }
                List<Media> movies = homeCollections.getMovies();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj5 : movies) {
                    if (!((Media) obj5).isAdult()) {
                        arrayList4.add(obj5);
                    }
                }
                List<Media> topRated = homeCollections.getTopRated();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj6 : topRated) {
                    if (!((Media) obj6).isAdult()) {
                        arrayList5.add(obj6);
                    }
                }
                List<Media> upcoming = homeCollections.getUpcoming();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj7 : upcoming) {
                    if (!((Media) obj7).isAdult()) {
                        arrayList6.add(obj7);
                    }
                }
                return homeCollections.copy(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6);
            }
        }
        c12259y0 = new C12259y0(this, abstractC3097c);
        Object obj8 = c12259y0.f51798p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12259y0.f51800r;
        if (i8 != 0) {
        }
        homeCollections = (HomeCollections) obj8;
        if (!homeCollections.getPopular().isEmpty()) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(2:3|(10:5|6|7|8|(1:(4:11|12|13|14)(2:33|34))(3:35|(4:39|(2:40|(2:42|(1:44)(1:94))(2:95|96))|45|(5:47|(1:49)|(1:51)|52|(2:54|(13:56|(4:58|(1:60)(2:64|(2:66|(3:67|(1:69)|70)))|61|(1:63))|74|75|76|77|78|79|80|81|82|83|(1:85)(1:86)))))|97)|15|16|17|18|(2:25|26)(2:22|23)))|8|(0)(0)|15|16|17|18|(1:20)|25|26) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0166, code lost:
    
        r12 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0051  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19409J(int i8, double d8, String str, Category category, SourceVariant sourceVariant, EpisodesResult episodesResult, AbstractC3097c abstractC3097c) {
        C12262z0 c12262z0;
        int i9;
        C0900B c0900b;
        ProviderData provider;
        Object obj;
        C12127E c12127e;
        double d9;
        String str2;
        long j8;
        int i10;
        C12116A0 c12116a0;
        String str3;
        long j9;
        Object next;
        SourcesResult sourcesResult;
        try {
            if (abstractC3097c instanceof C12262z0) {
                c12262z0 = (C12262z0) abstractC3097c;
                int i11 = c12262z0.f51810w;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c12262z0.f51810w = i11 - Integer.MIN_VALUE;
                    C12262z0 c12262z02 = c12262z0;
                    Object obj2 = c12262z02.f51808u;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i9 = c12262z02.f51810w;
                    ConcurrentHashMap concurrentHashMap = this.f51603p;
                    c0900b = C0900B.f3255a;
                    if (i9 != 0) {
                        AbstractC4759u.m7881Y(obj2);
                        C12263z1 c12263z1 = C12263z1.f51811a;
                        Set set = C12263z1.f51820j;
                        String lowerCase = str.toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        if (!set.contains(lowerCase) && (provider = episodesResult.provider(str)) != null) {
                            Iterator<T> it = provider.episodes(C12263z1.m19474b(str, category)).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it.next();
                                if (((EpisodeItem) obj).getNumber() == d8) {
                                    break;
                                }
                            }
                            EpisodeItem episodeItem = (EpisodeItem) obj;
                            if (episodeItem != null) {
                                C12263z1 c12263z12 = C12263z1.f51811a;
                                List m19483k = C12263z1.m19483k(str, category);
                                SourceVariant sourceVariant2 = sourceVariant;
                                if (!m19483k.contains(sourceVariant2)) {
                                    sourceVariant2 = null;
                                }
                                if (sourceVariant2 == null) {
                                    sourceVariant2 = (SourceVariant) AbstractC1147p.m2301M0(m19483k);
                                }
                                SourceVariant sourceVariant3 = sourceVariant2;
                                if (sourceVariant3 != null) {
                                    c12127e = new C12127E(d8, i8, sourceVariant3, str);
                                    d9 = d8;
                                    if (!concurrentHashMap.containsKey(c12127e)) {
                                        if (concurrentHashMap.size() >= 4) {
                                            Set entrySet = concurrentHashMap.entrySet();
                                            AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
                                            Iterator it2 = entrySet.iterator();
                                            if (it2.hasNext()) {
                                                next = it2.next();
                                                if (it2.hasNext()) {
                                                    long m19362a = ((C12124D) ((Map.Entry) next).getValue()).m19362a();
                                                    do {
                                                        Object next2 = it2.next();
                                                        long m19362a2 = ((C12124D) ((Map.Entry) next2).getValue()).m19362a();
                                                        if (m19362a > m19362a2) {
                                                            next = next2;
                                                            m19362a = m19362a2;
                                                        }
                                                    } while (it2.hasNext());
                                                }
                                            } else {
                                                next = null;
                                            }
                                            Map.Entry entry = (Map.Entry) next;
                                            if (entry != null) {
                                            }
                                        }
                                        long currentTimeMillis = System.currentTimeMillis();
                                        try {
                                            i10 = i8;
                                            str2 = str;
                                            j8 = currentTimeMillis;
                                            try {
                                                c12116a0 = new C12116A0(this, episodeItem, str2, sourceVariant3, i10, null);
                                            } catch (Exception unused) {
                                                InterfaceC2723j interfaceC2723j = c12262z02.f11112n;
                                                AbstractC5444k.m9025e(interfaceC2723j);
                                                AbstractC7635F.m13232m(interfaceC2723j);
                                                str3 = str2;
                                                j9 = j8;
                                                sourcesResult = null;
                                                if (sourcesResult != null) {
                                                }
                                                C3057n0 c3057n0 = C3057n0.f11008a;
                                                StringBuilder m8450u = AbstractC5147m.m8450u("Source preheat empty provider=", i10, str3, " id=", " episode=");
                                                m8450u.append(d9);
                                                c3057n0.m5415e(m8450u.toString());
                                                return c0900b;
                                            }
                                        } catch (Exception unused2) {
                                            str2 = str;
                                            j8 = currentTimeMillis;
                                        }
                                        try {
                                            c12262z02.f51805r = str2;
                                            c12262z02.f51806s = c12127e;
                                            i10 = i8;
                                            c12262z02.f51803p = i10;
                                            c12262z02.f51804q = d9;
                                            c12262z02.f51807t = j8;
                                            c12262z02.f51810w = 1;
                                            obj2 = AbstractC7635F.m13218J(12000L, c12116a0, c12262z02);
                                            if (obj2 == enumC2975a) {
                                                return enumC2975a;
                                            }
                                            str3 = str2;
                                            j9 = j8;
                                        } catch (Exception unused3) {
                                            i10 = i8;
                                            InterfaceC2723j interfaceC2723j2 = c12262z02.f11112n;
                                            AbstractC5444k.m9025e(interfaceC2723j2);
                                            AbstractC7635F.m13232m(interfaceC2723j2);
                                            str3 = str2;
                                            j9 = j8;
                                            sourcesResult = null;
                                            if (sourcesResult != null) {
                                            }
                                            C3057n0 c3057n02 = C3057n0.f11008a;
                                            StringBuilder m8450u2 = AbstractC5147m.m8450u("Source preheat empty provider=", i10, str3, " id=", " episode=");
                                            m8450u2.append(d9);
                                            c3057n02.m5415e(m8450u2.toString());
                                            return c0900b;
                                        }
                                    }
                                }
                            }
                        }
                        return c0900b;
                    }
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j9 = c12262z02.f51807t;
                    double d10 = c12262z02.f51804q;
                    int i12 = c12262z02.f51803p;
                    c12127e = c12262z02.f51806s;
                    str3 = c12262z02.f51805r;
                    try {
                        AbstractC4759u.m7881Y(obj2);
                        d9 = d10;
                        i10 = i12;
                    } catch (Exception unused4) {
                        j8 = j9;
                        d9 = d10;
                        i10 = i12;
                        str2 = str3;
                        InterfaceC2723j interfaceC2723j22 = c12262z02.f11112n;
                        AbstractC5444k.m9025e(interfaceC2723j22);
                        AbstractC7635F.m13232m(interfaceC2723j22);
                        str3 = str2;
                        j9 = j8;
                        sourcesResult = null;
                        if (sourcesResult != null) {
                        }
                        C3057n0 c3057n022 = C3057n0.f11008a;
                        StringBuilder m8450u22 = AbstractC5147m.m8450u("Source preheat empty provider=", i10, str3, " id=", " episode=");
                        m8450u22.append(d9);
                        c3057n022.m5415e(m8450u22.toString());
                        return c0900b;
                    }
                    sourcesResult = (SourcesResult) obj2;
                    if (sourcesResult != null || sourcesResult.getStreams().isEmpty()) {
                        C3057n0 c3057n0222 = C3057n0.f11008a;
                        StringBuilder m8450u222 = AbstractC5147m.m8450u("Source preheat empty provider=", i10, str3, " id=", " episode=");
                        m8450u222.append(d9);
                        c3057n0222.m5415e(m8450u222.toString());
                        return c0900b;
                    }
                    long j10 = j9;
                    concurrentHashMap.put(c12127e, new C12124D(sourcesResult, System.currentTimeMillis()));
                    C3057n0 c3057n03 = C3057n0.f11008a;
                    int size = sourcesResult.getStreams().size();
                    long currentTimeMillis2 = System.currentTimeMillis() - j10;
                    StringBuilder m8450u3 = AbstractC5147m.m8450u("Source preheat stored provider=", i10, str3, " id=", " episode=");
                    m8450u3.append(d9);
                    m8450u3.append(" streams=");
                    m8450u3.append(size);
                    m8450u3.append(" tookMs=");
                    m8450u3.append(currentTimeMillis2);
                    c3057n03.m5415e(m8450u3.toString());
                    return c0900b;
                }
            }
            if (i9 != 0) {
            }
            sourcesResult = (SourcesResult) obj2;
            if (sourcesResult != null) {
            }
            C3057n0 c3057n02222 = C3057n0.f11008a;
            StringBuilder m8450u2222 = AbstractC5147m.m8450u("Source preheat empty provider=", i10, str3, " id=", " episode=");
            m8450u2222.append(d9);
            c3057n02222.m5415e(m8450u2222.toString());
            return c0900b;
        } catch (CancellationException e3) {
            throw e3;
        }
        c12262z0 = new C12262z0(this, abstractC3097c);
        C12262z0 c12262z022 = c12262z0;
        Object obj22 = c12262z022.f51808u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12262z022.f51810w;
        ConcurrentHashMap concurrentHashMap2 = this.f51603p;
        c0900b = C0900B.f3255a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(11:5|6|7|(1:(1:10)(2:28|29))(3:30|31|(1:33))|11|12|(1:14)|15|(1:17)|18|(1:25)(2:22|23)))|36|6|7|(0)(0)|11|12|(0)|15|(0)|18|(2:20|25)(1:26)) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0057, code lost:
    
        r8 = p174U3.AbstractC4759u.m7903z(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19410K(LocalDate localDate, boolean z8, AbstractC3097c abstractC3097c) {
        C12119B0 c12119b0;
        int i8;
        Object m7903z;
        Throwable m1988a;
        List list;
        if (abstractC3097c instanceof C12119B0) {
            c12119b0 = (C12119B0) abstractC3097c;
            int i9 = c12119b0.f51140r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12119b0.f51140r = i9 - Integer.MIN_VALUE;
                Object obj = c12119b0.f51138p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12119b0.f51140r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2211P7 c2211p7 = this.f51594g;
                    String yearMonth = YearMonth.from(localDate).toString();
                    AbstractC5444k.m9027g(yearMonth, "toString(...)");
                    c12119b0.f51140r = 1;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2183N7(c2211p7, yearMonth, z8, null), c12119b0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                m7903z = (List) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("Published schedule unavailable, falling back to AniList", m1988a);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                list = (List) m7903z;
                if (list == null && !list.isEmpty()) {
                    return list;
                }
            }
        }
        c12119b0 = new C12119B0(this, abstractC3097c);
        Object obj2 = c12119b0.f51138p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12119b0.f51140r;
        if (i8 != 0) {
        }
        m7903z = (List) obj2;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
        if (m7903z instanceof C0913l) {
        }
        list = (List) m7903z;
        return list == null ? null : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m19411L(int i8, long j8, AbstractC3097c abstractC3097c) {
        C12122C0 c12122c0;
        int i9;
        C6438j c6438j;
        List list;
        if (abstractC3097c instanceof C12122C0) {
            c12122c0 = (C12122C0) abstractC3097c;
            int i10 = c12122c0.f51151t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12122c0.f51151t = i10 - Integer.MIN_VALUE;
                Object obj = c12122c0.f51149r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12122c0.f51151t;
                int i11 = 0;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C6438j c6438j2 = new C6438j(j8 - EpisodeMetadataKt.EPISODE_WATCHABLE_AFTER_SEC, j8);
                    LocalDate mo14199c = Instant.ofEpochSecond(j8).atZone(ZoneOffset.UTC).mo14199c();
                    AbstractC5444k.m9025e(mo14199c);
                    c12122c0.f51148q = c6438j2;
                    c12122c0.f51147p = i8;
                    c12122c0.f51151t = 1;
                    Object m19410K = m19410K(mo14199c, false, c12122c0);
                    if (m19410K == enumC2975a) {
                        return enumC2975a;
                    }
                    obj = m19410K;
                    c6438j = c6438j2;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c12122c0.f51147p;
                    c6438j = c12122c0.f51148q;
                    AbstractC4759u.m7881Y(obj);
                }
                list = (List) obj;
                if (list != null) {
                    return C1119A.f3913m;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    C2623t7 c2623t7 = (C2623t7) obj2;
                    if (c2623t7.m4872d() == i8) {
                        long m11009a = c6438j.m11009a();
                        long m11010h = c6438j.m11010h();
                        long m4870b = c2623t7.m4870b();
                        if (m11009a <= m4870b && m4870b <= m11010h) {
                            arrayList.add(obj2);
                        }
                    }
                }
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                int size = arrayList.size();
                while (i11 < size) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    C2623t7 c2623t72 = (C2623t7) obj3;
                    linkedHashMap.put(new Integer(c2623t72.m4871c()), new Long(c2623t72.m4870b()));
                }
                return linkedHashMap;
            }
        }
        c12122c0 = new C12122C0(this, abstractC3097c);
        Object obj4 = c12122c0.f51149r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12122c0.f51151t;
        int i112 = 0;
        if (i9 != 0) {
        }
        list = (List) obj4;
        if (list != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:219:0x03f5, code lost:
    
        if (r2.equalsIgnoreCase(r8) != false) goto L143;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x084b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x09c9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19412N(int i8, double d8, String str, Category category, SourceVariant sourceVariant, EpisodesResult episodesResult, Set set, Set set2, int i9, boolean z8, boolean z9, boolean z10, String str2, AbstractC3097c abstractC3097c) {
        C12131F0 c12131f0;
        int i10;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        ArrayList arrayList;
        double d9;
        String str3;
        char c6;
        EnumC2975a enumC2975a;
        C6491A c6491a;
        long j8;
        ArrayList arrayList2;
        int i11;
        ArrayList arrayList3;
        long j9;
        Object obj;
        SourceVariant sourceVariant2;
        String str4;
        C12254w1 c12254w1;
        C12123C1 m19471a;
        long j10;
        C12254w1 c12254w12;
        Category category2;
        C12123C1 m19471a2;
        SourcesResult m19360b;
        List<StreamItem> streams;
        String str5 = str;
        Category category3 = category;
        SourceVariant sourceVariant3 = sourceVariant;
        if (abstractC3097c instanceof C12131F0) {
            c12131f0 = (C12131F0) abstractC3097c;
            int i12 = c12131f0.f51172A;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c12131f0.f51172A = i12 - Integer.MIN_VALUE;
                Object obj2 = c12131f0.f51182y;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i10 = c12131f0.f51172A;
                C6491A c6491a2 = this.f51600m;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    String lowerCase = str5.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    String str6 = (z8 && f51587s.contains(lowerCase)) ? lowerCase : null;
                    boolean equalsIgnoreCase = str5.equalsIgnoreCase("auto");
                    List m2296H0 = AbstractC1147p.m2296H0((Iterable) ((C9528m0) C2880c2.f10213a2.f40064m).getValue(), 1);
                    C12131F0 c12131f02 = c12131f0;
                    ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(m2296H0, 10));
                    Iterator it = m2296H0.iterator();
                    while (it.hasNext()) {
                        String lowerCase2 = AbstractC7049p.m12333E1((String) it.next()).toString().toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                        arrayList4.add(lowerCase2);
                    }
                    ArrayList arrayList5 = new ArrayList();
                    int size = arrayList4.size();
                    int i13 = 0;
                    while (i13 < size) {
                        int i14 = size;
                        Object obj3 = arrayList4.get(i13);
                        i13++;
                        ArrayList arrayList6 = arrayList4;
                        String str7 = (String) obj3;
                        if (!AbstractC7049p.m12354c1(str7) && !str7.equals("auto")) {
                            arrayList5.add(obj3);
                        }
                        size = i14;
                        arrayList4 = arrayList6;
                    }
                    List<String> providerNames = episodesResult.getProviderNames();
                    List m2296H02 = AbstractC1147p.m2296H0((Iterable) ((C9528m0) C2880c2.f10213a2.f40064m).getValue(), 1);
                    C7047n c7047n = AbstractC12248u1.f51752a;
                    AbstractC5444k.m9028h(providerNames, "providerNames");
                    C1326d m7859A = AbstractC4759u.m7859A();
                    m7859A.add(str5);
                    Iterator it2 = m2296H02.iterator();
                    while (it2.hasNext()) {
                        List<String> list = providerNames;
                        Iterator it3 = it2;
                        String lowerCase3 = AbstractC7049p.m12333E1((String) it2.next()).toString().toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                        if (!AbstractC7049p.m12354c1(lowerCase3) && !lowerCase3.equals("auto") && !m7859A.contains(lowerCase3)) {
                            m7859A.add(lowerCase3);
                        }
                        providerNames = list;
                        it2 = it3;
                    }
                    List<String> list2 = providerNames;
                    C1326d m7898t = AbstractC4759u.m7898t(m7859A);
                    String str8 = str6;
                    List m2295G0 = AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(m7898t, AbstractC1147p.m2324j1(list2, new C0331a(22))));
                    C12263z1 c12263z1 = C12263z1.f51811a;
                    EnumC12257x1 m19482j = C12263z1.m19482j(str5);
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it4 = m2295G0.iterator();
                    while (it4.hasNext()) {
                        Iterator it5 = it4;
                        Object next = it5.next();
                        if (!m7898t.contains((String) next)) {
                            arrayList7.add(next);
                        }
                        it4 = it5;
                    }
                    ArrayList arrayList8 = new ArrayList();
                    int size2 = arrayList7.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        Object obj4 = arrayList7.get(i15);
                        int i16 = i15 + 1;
                        C12263z1 c12263z12 = C12263z1.f51811a;
                        if (C12263z1.m19482j((String) obj4) == m19482j) {
                            arrayList8.add(obj4);
                        }
                        i15 = i16;
                    }
                    ArrayList arrayList9 = new ArrayList();
                    int size3 = arrayList7.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        int i18 = size3;
                        Object obj5 = arrayList7.get(i17);
                        int i19 = i17 + 1;
                        C12263z1 c12263z13 = C12263z1.f51811a;
                        if (C12263z1.m19482j((String) obj5) != m19482j) {
                            arrayList9.add(obj5);
                        }
                        size3 = i18;
                        i17 = i19;
                    }
                    C1326d m7859A2 = AbstractC4759u.m7859A();
                    m7859A2.addAll(m7898t);
                    int max = Math.max(arrayList8.size(), arrayList9.size());
                    for (int i20 = 0; i20 < max; i20++) {
                        String str9 = (String) AbstractC1147p.m2302N0(i20, arrayList9);
                        if (str9 != null) {
                            m7859A2.add(str9);
                        }
                        String str10 = (String) AbstractC1147p.m2302N0(i20, arrayList8);
                        if (str10 != null) {
                            m7859A2.add(str10);
                        }
                    }
                    C1326d m7898t2 = AbstractC4759u.m7898t(m7859A2);
                    AbstractCollection abstractCollection = m7898t2;
                    if (equalsIgnoreCase) {
                        ArrayList arrayList10 = new ArrayList();
                        int size4 = arrayList5.size();
                        int i21 = 0;
                        while (i21 < size4) {
                            Object obj6 = arrayList5.get(i21);
                            i21++;
                            if (m7898t2.contains((String) obj6)) {
                                arrayList10.add(obj6);
                            }
                        }
                        List list3 = C12263z1.f51825o;
                        ArrayList arrayList11 = new ArrayList();
                        for (Object obj7 : list3) {
                            String str11 = (String) obj7;
                            if (m7898t2.contains(str11) && !arrayList10.contains(str11)) {
                                arrayList11.add(obj7);
                            }
                        }
                        ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList10, arrayList11);
                        C12144J1 c12144j1 = C12144J1.f51226a;
                        ArrayList arrayList12 = new ArrayList();
                        ListIterator listIterator = m7898t2.listIterator(0);
                        while (true) {
                            C1325c c1325c = (C1325c) listIterator;
                            if (!c1325c.hasNext()) {
                                break;
                            }
                            Object next2 = c1325c.next();
                            String str12 = (String) next2;
                            if (!arrayList10.contains(str12) && !arrayList11.contains(str12)) {
                                arrayList12.add(next2);
                            }
                        }
                        abstractCollection = AbstractC1147p.m2317c1(m2317c1, C12144J1.m19371d(arrayList12));
                    }
                    String m19463c = AbstractC12248u1.m19463c(category3, z10);
                    C12263z1 c12263z14 = C12263z1.f51811a;
                    C9743R2 c9743r2 = new C9743R2();
                    AbstractC5444k.m9028h(abstractCollection, "ordered");
                    ArrayList m2318d1 = AbstractC1147p.m2318d1(arrayList5, str5);
                    ArrayList arrayList13 = new ArrayList(AbstractC1149r.m2354q0(m2318d1, 10));
                    int size5 = m2318d1.size();
                    int i22 = 0;
                    AbstractCollection abstractCollection2 = abstractCollection;
                    while (i22 < size5) {
                        Object obj8 = m2318d1.get(i22);
                        i22++;
                        AbstractCollection abstractCollection3 = abstractCollection2;
                        String lowerCase4 = AbstractC7049p.m12333E1((String) obj8).toString().toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase4, "toLowerCase(...)");
                        arrayList13.add(lowerCase4);
                        abstractCollection2 = abstractCollection3;
                    }
                    AbstractCollection abstractCollection4 = abstractCollection2;
                    ArrayList arrayList14 = new ArrayList();
                    int size6 = arrayList13.size();
                    int i23 = 0;
                    while (i23 < size6) {
                        Object obj9 = arrayList13.get(i23);
                        i23++;
                        String str13 = (String) obj9;
                        if (!AbstractC7049p.m12354c1(str13) && !str13.equals("auto")) {
                            arrayList14.add(obj9);
                        }
                    }
                    Set m2337w1 = AbstractC1147p.m2337w1(arrayList14);
                    ArrayList arrayList15 = new ArrayList();
                    for (Object obj10 : abstractCollection4) {
                        String str14 = (String) obj10;
                        if (c9743r2.mo350c(str14) != null) {
                            String lowerCase5 = str14.toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase5, "toLowerCase(...)");
                            if (!m2337w1.contains(lowerCase5)) {
                                String str15 = (String) c9743r2.mo350c(str14);
                                if (str15 != null && str15.equalsIgnoreCase(m19463c)) {
                                }
                            }
                        }
                        arrayList15.add(obj10);
                    }
                    ArrayList arrayList16 = new ArrayList();
                    int size7 = arrayList15.size();
                    int i24 = 0;
                    while (i24 < size7) {
                        Object obj11 = arrayList15.get(i24);
                        i24++;
                        String str16 = (String) c9743r2.mo350c((String) obj11);
                        if (str16 != null) {
                            str4 = m19463c;
                            if (str16.equalsIgnoreCase(m19463c)) {
                                arrayList16.add(obj11);
                            }
                        } else {
                            str4 = m19463c;
                        }
                        m19463c = str4;
                    }
                    List<String> list4 = arrayList15;
                    if (!arrayList16.isEmpty()) {
                        String str17 = (String) AbstractC1147p.m2301M0(arrayList15);
                        if (str17 != null) {
                            String lowerCase6 = str17.toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase6, "toLowerCase(...)");
                            if (m2337w1.contains(lowerCase6)) {
                            }
                        }
                        str17 = null;
                        List m2347j0 = AbstractC1148q.m2347j0(str17);
                        ArrayList arrayList17 = new ArrayList();
                        int size8 = arrayList16.size();
                        int i25 = 0;
                        while (i25 < size8) {
                            Object obj12 = arrayList16.get(i25);
                            i25++;
                            if (!AbstractC5444k.m9023c((String) obj12, str17)) {
                                arrayList17.add(obj12);
                            }
                        }
                        ArrayList m2317c12 = AbstractC1147p.m2317c1(m2347j0, arrayList17);
                        ArrayList arrayList18 = new ArrayList();
                        int size9 = arrayList15.size();
                        int i26 = 0;
                        while (i26 < size9) {
                            Object obj13 = arrayList15.get(i26);
                            i26++;
                            String str18 = (String) obj13;
                            if (!AbstractC5444k.m9023c(str18, str17) && !arrayList16.contains(str18)) {
                                arrayList18.add(obj13);
                            }
                        }
                        list4 = AbstractC1147p.m2317c1(m2317c12, arrayList18);
                    }
                    if (equalsIgnoreCase && str2 != null && list4.contains(str2)) {
                        list4 = AbstractC1147p.m2324j1(list4, new C2321Xa(str2, 2));
                    }
                    ArrayList arrayList19 = new ArrayList();
                    for (String str19 : list4) {
                        C1157z c1157z = C1157z.f3959m;
                        if (z10) {
                            C12263z1 c12263z15 = C12263z1.f51811a;
                            if (!AbstractC3369d0.m6023f(C12263z1.m19473a(str19))) {
                                AbstractC1154w.m2361v0(arrayList19, c1157z);
                            }
                        }
                        ProviderData provider = episodesResult.provider(str19);
                        if (provider != null) {
                            C12263z1 c12263z16 = C12263z1.f51811a;
                            Iterator<T> it6 = provider.episodes(C12263z1.m19474b(str19, category3)).iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it6.next();
                                if (((EpisodeItem) obj).getNumber() == d8) {
                                    break;
                                }
                            }
                            EpisodeItem episodeItem = (EpisodeItem) obj;
                            if (episodeItem != null) {
                                C12263z1 c12263z17 = C12263z1.f51811a;
                                List m19483k = C12263z1.m19483k(str19, category3);
                                if (str19.equals(str5) && m19483k.contains(sourceVariant3)) {
                                    List m7871M = AbstractC4759u.m7871M(sourceVariant3);
                                    ArrayList arrayList20 = new ArrayList();
                                    for (Object obj14 : m19483k) {
                                        if (((SourceVariant) obj14) != sourceVariant3) {
                                            arrayList20.add(obj14);
                                        }
                                    }
                                    m19483k = AbstractC1147p.m2317c1(m7871M, arrayList20);
                                }
                                if (str19.equalsIgnoreCase(str5)) {
                                    List list5 = m19483k;
                                    C12263z1 c12263z18 = C12263z1.f51811a;
                                    if (category3 != Category.DUB && C12263z1.m19482j(str19) == EnumC12257x1.f51789m) {
                                        SourceVariant sourceVariant4 = (SourceVariant) AbstractC1147p.m2322h1(C12263z1.m19483k(str19, category3));
                                        int i27 = sourceVariant4 == null ? -1 : AbstractC12260y1.f51801a[sourceVariant4.ordinal()];
                                        if (i27 == 1) {
                                            sourceVariant2 = SourceVariant.SOFT_SUB;
                                        } else if (i27 == 2) {
                                            sourceVariant2 = SourceVariant.HARD_SUB;
                                        }
                                        m19483k = AbstractC1147p.m2317c1(list5, AbstractC1148q.m2347j0(sourceVariant2));
                                    }
                                    sourceVariant2 = null;
                                    m19483k = AbstractC1147p.m2317c1(list5, AbstractC1148q.m2347j0(sourceVariant2));
                                }
                                List list6 = m19483k;
                                ArrayList arrayList21 = new ArrayList(AbstractC1149r.m2354q0(list6, 10));
                                Iterator it7 = list6.iterator();
                                while (it7.hasNext()) {
                                    arrayList21.add(new C12117A1(str19, episodeItem.getPipeId(), (SourceVariant) it7.next()));
                                }
                                c1157z = arrayList21;
                            }
                        }
                        AbstractC1154w.m2361v0(arrayList19, c1157z);
                    }
                    ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(arrayList19, 10));
                    int size10 = arrayList19.size();
                    int i28 = 0;
                    while (i28 < size10) {
                        Object obj15 = arrayList19.get(i28);
                        i28++;
                        C12117A1 c12117a1 = (C12117A1) obj15;
                        arrayList22.add(new C12120B1(c12117a1.m19355a(), c12117a1.m19356b()));
                    }
                    c6491a2.getClass();
                    long longValue = ((Number) ((InterfaceC5040a) c6491a2.f26214n).mo15a()).longValue();
                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                    int size11 = arrayList22.size();
                    int i29 = 0;
                    while (i29 < size11) {
                        Object obj16 = arrayList22.get(i29);
                        int i30 = i29 + 1;
                        C12120B1 c12120b1 = (C12120B1) obj16;
                        ArrayList arrayList23 = arrayList22;
                        long j11 = longValue;
                        int i31 = size11;
                        String m11259H = C6491A.m11259H(d8, i8, c12120b1.m19358b(), c12120b1.m19357a());
                        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c6491a2.f26215o;
                        C12156N1 c12156n1 = (C12156N1) concurrentHashMap.get(m11259H);
                        if (c12156n1 != null) {
                            if (c12156n1.m19374a() <= j11) {
                                concurrentHashMap.remove(m11259H, c12156n1);
                            }
                            linkedHashSet3.add(obj16);
                            arrayList22 = arrayList23;
                            size11 = i31;
                            longValue = j11;
                            i29 = i30;
                        }
                        String lowerCase7 = c12120b1.m19357a().toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase7, "toLowerCase(...)");
                        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) c6491a2.f26216p;
                        C12159O1 c12159o1 = (C12159O1) concurrentHashMap2.get(lowerCase7);
                        if (c12159o1 != null) {
                            if (c12159o1.m19375a() <= j11) {
                                if (j11 - c12159o1.m19376b() > 120000) {
                                    concurrentHashMap2.remove(lowerCase7, c12159o1);
                                }
                            }
                            linkedHashSet3.add(obj16);
                        }
                        arrayList22 = arrayList23;
                        size11 = i31;
                        longValue = j11;
                        i29 = i30;
                    }
                    AbstractC5444k.m9028h(sourceVariant3, "preferredVariant");
                    if (z9) {
                        linkedHashSet = linkedHashSet3;
                    } else {
                        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                        for (Object obj17 : linkedHashSet3) {
                            C12120B1 c12120b12 = (C12120B1) obj17;
                            if (c12120b12.m19358b() != sourceVariant3 || !AbstractC7056w.m12384B0(c12120b12.m19357a(), str5, true)) {
                                linkedHashSet4.add(obj17);
                            }
                        }
                        linkedHashSet = linkedHashSet4;
                    }
                    if (linkedHashSet.isEmpty()) {
                        linkedHashSet2 = linkedHashSet;
                    } else {
                        linkedHashSet2 = linkedHashSet;
                        C3057n0.f11008a.m5415e("Source resolve cooldown id=" + i8 + " episode=" + d8 + " sources=" + AbstractC1147p.m2306R0(linkedHashSet, ",", null, null, 0, null, new C11826u(12), 30));
                    }
                    arrayList = new ArrayList();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C9907j0 c9907j0 = new C9907j0(1, arrayList);
                    C12115A c12115a = new C12115A(i8, d8, str8);
                    C12118B c12118b = new C12118B(z10, this, i8, d8);
                    d9 = d8;
                    C12121C c12121c = new C12121C(this, i8, d9, str8);
                    C12115A c12115a2 = new C12115A(this, i8, d9);
                    str3 = "toLowerCase(...)";
                    C12134G0 c12134g0 = new C12134G0(this, i8, d9, str8, z10, null);
                    LinkedHashSet m2242U = AbstractC1130L.m2242U(set2, linkedHashSet2);
                    if (equalsIgnoreCase) {
                        C12137H0 c12137h0 = new C12137H0(str8, 0);
                        C11826u c11826u = new C11826u(13);
                        c12131f02.f51175r = str5;
                        c12131f02.f51176s = category3;
                        c12131f02.f51177t = sourceVariant3;
                        c12131f02.f51178u = arrayList19;
                        c12131f02.f51179v = linkedHashSet2;
                        c12131f02.f51180w = arrayList;
                        c12131f02.f51173p = i8;
                        c12131f02.f51174q = d9;
                        ArrayList arrayList24 = arrayList19;
                        long j12 = elapsedRealtime;
                        c6 = 0;
                        c12131f02.f51181x = j12;
                        c12131f02.f51172A = 1;
                        if (i9 < 0) {
                            throw new IllegalArgumentException("maxAttempts must not be negative");
                        }
                        ArrayList arrayList25 = new ArrayList();
                        int size12 = arrayList24.size();
                        int i32 = 0;
                        while (i32 < size12) {
                            int i33 = size12;
                            C6491A c6491a3 = c6491a2;
                            ArrayList arrayList26 = arrayList24;
                            Object obj18 = arrayList26.get(i32);
                            int i34 = i32 + 1;
                            C12117A1 c12117a12 = (C12117A1) obj18;
                            long j13 = j12;
                            if (!set.contains(c12117a12.m19355a()) && !m2242U.contains(new C12120B1(c12117a12.m19355a(), c12117a12.m19356b()))) {
                                arrayList25.add(obj18);
                            }
                            size12 = i33;
                            i32 = i34;
                            j12 = j13;
                            arrayList24 = arrayList26;
                            c6491a2 = c6491a3;
                        }
                        long j14 = j12;
                        c6491a = c6491a2;
                        arrayList3 = arrayList24;
                        obj2 = AbstractC7635F.m13230k(new C12239r1(arrayList25, i9, new LinkedHashSet(), c9907j0, c12118b, c12121c, c12115a2, c11826u, c12115a, c12137h0, c12134g0, null), c12131f02);
                        enumC2975a = enumC2975a2;
                        if (obj2 != enumC2975a) {
                            i11 = i8;
                            j9 = j14;
                            c12254w1 = (C12254w1) obj2;
                        }
                    } else {
                        c6 = 0;
                        enumC2975a = enumC2975a2;
                        c6491a = c6491a2;
                        C12137H0 c12137h02 = new C12137H0(str8, 1);
                        c12131f02.f51175r = str5;
                        c12131f02.f51176s = category3;
                        c12131f02.f51177t = sourceVariant3;
                        c12131f02.f51178u = arrayList19;
                        c12131f02.f51179v = linkedHashSet2;
                        c12131f02.f51180w = arrayList;
                        c12131f02.f51173p = i8;
                        c12131f02.f51174q = d9;
                        j8 = elapsedRealtime;
                        c12131f02.f51181x = j8;
                        c12131f02.f51172A = 2;
                        arrayList2 = arrayList19;
                        obj2 = AbstractC12248u1.m19465e(arrayList2, set, m2242U, i9, 8000L, c12137h02, c12115a, new C9912j5(6), new C11826u(16), new C11826u(17), new C2424f4(2), c12118b, c12121c, c12115a2, c9907j0, c12134g0, c12131f02);
                        if (obj2 != enumC2975a) {
                            i11 = i8;
                            c12254w1 = (C12254w1) obj2;
                            j9 = j8;
                            arrayList3 = arrayList2;
                        }
                    }
                    return enumC2975a;
                }
                if (i10 == 1) {
                    long j15 = c12131f0.f51181x;
                    double d10 = c12131f0.f51174q;
                    i11 = c12131f0.f51173p;
                    ArrayList arrayList27 = c12131f0.f51180w;
                    LinkedHashSet linkedHashSet5 = c12131f0.f51179v;
                    ArrayList arrayList28 = c12131f0.f51178u;
                    sourceVariant3 = c12131f0.f51177t;
                    Category category4 = c12131f0.f51176s;
                    String str20 = c12131f0.f51175r;
                    AbstractC4759u.m7881Y(obj2);
                    linkedHashSet2 = linkedHashSet5;
                    str5 = str20;
                    j9 = j15;
                    str3 = "toLowerCase(...)";
                    c6491a = c6491a2;
                    c6 = 0;
                    arrayList3 = arrayList28;
                    category3 = category4;
                    arrayList = arrayList27;
                    d9 = d10;
                    c12254w1 = (C12254w1) obj2;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j16 = c12131f0.f51181x;
                    double d11 = c12131f0.f51174q;
                    i11 = c12131f0.f51173p;
                    ArrayList arrayList29 = c12131f0.f51180w;
                    LinkedHashSet linkedHashSet6 = c12131f0.f51179v;
                    ArrayList arrayList30 = c12131f0.f51178u;
                    sourceVariant3 = c12131f0.f51177t;
                    Category category5 = c12131f0.f51176s;
                    String str21 = c12131f0.f51175r;
                    AbstractC4759u.m7881Y(obj2);
                    linkedHashSet2 = linkedHashSet6;
                    str5 = str21;
                    arrayList2 = arrayList30;
                    str3 = "toLowerCase(...)";
                    category3 = category5;
                    c6491a = c6491a2;
                    c6 = 0;
                    j8 = j16;
                    arrayList = arrayList29;
                    d9 = d11;
                    c12254w1 = (C12254w1) obj2;
                    j9 = j8;
                    arrayList3 = arrayList2;
                }
                m19471a = c12254w1.m19471a();
                if (m19471a == null) {
                    String m19359a = m19471a.m19359a();
                    SourceVariant m19361c = m19471a.m19361c();
                    c6491a.getClass();
                    AbstractC5444k.m9028h(m19359a, "provider");
                    AbstractC5444k.m9028h(m19361c, "variant");
                    j10 = j9;
                    C6491A c6491a4 = c6491a;
                    c12254w12 = c12254w1;
                    category2 = category3;
                    ConcurrentMap$EL.computeIfPresent((ConcurrentHashMap) c6491a4.f26215o, C6491A.m11259H(d9, i11, m19361c, m19359a), new C3284I1(new C9912j5(7), 2));
                    ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) c6491a4.f26216p;
                    String lowerCase8 = m19359a.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase8, str3);
                    concurrentHashMap3.remove(lowerCase8);
                } else {
                    j10 = j9;
                    c12254w12 = c12254w1;
                    category2 = category3;
                }
                C3057n0 c3057n0 = C3057n0.f11008a;
                C0911j c0911j = new C0911j("anilistId", new Integer(i11));
                C0911j c0911j2 = new C0911j("episode", new Double(d9));
                C0911j c0911j3 = new C0911j("category", category2.getApi());
                C0911j c0911j4 = new C0911j("variant", sourceVariant3.getRoute());
                C0911j c0911j5 = new C0911j("preferred", str5);
                m19471a2 = c12254w12.m19471a();
                if (m19471a2 != null || (r6 = m19471a2.m19359a()) == null) {
                    String str22 = "none";
                }
                C0911j c0911j6 = new C0911j("chosen", str22);
                C12123C1 m19471a3 = c12254w12.m19471a();
                C0911j c0911j7 = new C0911j("streams", new Integer((m19471a3 != null || (m19360b = m19471a3.m19360b()) == null || (streams = m19360b.getStreams()) == null) ? 0 : streams.size()));
                C0911j c0911j8 = new C0911j("totalMs", new Long(SystemClock.elapsedRealtime() - j10));
                C0911j c0911j9 = new C0911j("attempts", new Integer(arrayList.size()));
                C0911j c0911j10 = new C0911j("outcomes", AbstractC1147p.m2306R0(arrayList, ",", null, null, 0, null, null, 62));
                C0911j c0911j11 = new C0911j("cooling", AbstractC1147p.m2306R0(linkedHashSet2, ",", null, null, 0, null, new C11826u(14), 30));
                C0911j c0911j12 = new C0911j("candidates", new Integer(arrayList3.size()));
                C0911j[] c0911jArr = new C0911j[12];
                c0911jArr[c6] = c0911j;
                c0911jArr[1] = c0911j2;
                c0911jArr[2] = c0911j3;
                c0911jArr[3] = c0911j4;
                c0911jArr[4] = c0911j5;
                c0911jArr[5] = c0911j6;
                c0911jArr[6] = c0911j7;
                c0911jArr[7] = c0911j8;
                c0911jArr[8] = c0911j9;
                c0911jArr[9] = c0911j10;
                c0911jArr[10] = c0911j11;
                c0911jArr[11] = c0911j12;
                C3057n0.m5402f(c3057n0, "source", "resolve.summary", AbstractC1125G.m2226e0(c0911jArr), 8);
                C12123C1 m19471a4 = c12254w12.m19471a();
                return new C12133G(m19471a4 == null ? new C12130F(m19471a4.m19361c(), m19471a4.m19360b(), m19471a4.m19359a()) : null, AbstractC1130L.m2242U(c12254w12.m19472b(), linkedHashSet2));
            }
        }
        c12131f0 = new C12131F0(this, abstractC3097c);
        Object obj22 = c12131f0.f51182y;
        EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
        i10 = c12131f0.f51172A;
        C6491A c6491a22 = this.f51600m;
        if (i10 != 0) {
        }
        m19471a = c12254w1.m19471a();
        if (m19471a == null) {
        }
        C3057n0 c3057n02 = C3057n0.f11008a;
        C0911j c0911j13 = new C0911j("anilistId", new Integer(i11));
        C0911j c0911j22 = new C0911j("episode", new Double(d9));
        C0911j c0911j32 = new C0911j("category", category2.getApi());
        C0911j c0911j42 = new C0911j("variant", sourceVariant3.getRoute());
        C0911j c0911j52 = new C0911j("preferred", str5);
        m19471a2 = c12254w12.m19471a();
        if (m19471a2 != null) {
        }
        String str222 = "none";
        C0911j c0911j62 = new C0911j("chosen", str222);
        C12123C1 m19471a32 = c12254w12.m19471a();
        C0911j c0911j72 = new C0911j("streams", new Integer((m19471a32 != null || (m19360b = m19471a32.m19360b()) == null || (streams = m19360b.getStreams()) == null) ? 0 : streams.size()));
        C0911j c0911j82 = new C0911j("totalMs", new Long(SystemClock.elapsedRealtime() - j10));
        C0911j c0911j92 = new C0911j("attempts", new Integer(arrayList.size()));
        C0911j c0911j102 = new C0911j("outcomes", AbstractC1147p.m2306R0(arrayList, ",", null, null, 0, null, null, 62));
        C0911j c0911j112 = new C0911j("cooling", AbstractC1147p.m2306R0(linkedHashSet2, ",", null, null, 0, null, new C11826u(14), 30));
        C0911j c0911j122 = new C0911j("candidates", new Integer(arrayList3.size()));
        C0911j[] c0911jArr2 = new C0911j[12];
        c0911jArr2[c6] = c0911j13;
        c0911jArr2[1] = c0911j22;
        c0911jArr2[2] = c0911j32;
        c0911jArr2[3] = c0911j42;
        c0911jArr2[4] = c0911j52;
        c0911jArr2[5] = c0911j62;
        c0911jArr2[6] = c0911j72;
        c0911jArr2[7] = c0911j82;
        c0911jArr2[8] = c0911j92;
        c0911jArr2[9] = c0911j102;
        c0911jArr2[10] = c0911j112;
        c0911jArr2[11] = c0911j122;
        C3057n0.m5402f(c3057n02, "source", "resolve.summary", AbstractC1125G.m2226e0(c0911jArr2), 8);
        C12123C1 m19471a42 = c12254w12.m19471a();
        return new C12133G(m19471a42 == null ? new C12130F(m19471a42.m19361c(), m19471a42.m19360b(), m19471a42.m19359a()) : null, AbstractC1130L.m2242U(c12254w12.m19472b(), linkedHashSet2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0214, code lost:
    
        if (r7.equals("REPEATING") == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0228, code lost:
    
        r12 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0225, code lost:
    
        if (r7.equals("COMPLETED") == false) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19413Q(int i8, int i9, Integer num, AbstractC3097c abstractC3097c) {
        C12140I0 c12140i0;
        int i10;
        Integer num2;
        int i11;
        int i12;
        Media media;
        Integer idMal;
        int i13;
        Media media2;
        int i14;
        Integer num3;
        int i15;
        C2293V8 m4155a;
        String str;
        C6507p c6507p;
        String str2;
        EnumC2975a enumC2975a;
        C2443g9 c2443g9;
        int min;
        C2293V8 c2293v8;
        String str3;
        String str4;
        Integer m4156b;
        C2457h9 m4385c;
        String str5;
        Integer num4;
        int i16;
        int i17;
        C2293V8 c2293v82;
        C2457h9 c2457h9;
        String str6;
        String str7;
        if (abstractC3097c instanceof C12140I0) {
            c12140i0 = (C12140I0) abstractC3097c;
            int i18 = c12140i0.f51212w;
            if ((i18 & Integer.MIN_VALUE) != 0) {
                c12140i0.f51212w = i18 - Integer.MIN_VALUE;
                C12140I0 c12140i02 = c12140i0;
                Object obj = c12140i02.f51210u;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i10 = c12140i02.f51212w;
                C6507p c6507p2 = this.f51593f;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (i9 < 1) {
                        return new C2345Z8(i8, i9, EnumC2387c9.f8652m);
                    }
                    num2 = num;
                    c12140i02.f51208s = num2;
                    c12140i02.f51205p = i8;
                    c12140i02.f51206q = i9;
                    c12140i02.f51212w = 1;
                    obj = m19395f(this, i8, false, null, c12140i02, 6);
                    if (obj != enumC2975a2) {
                        i11 = i8;
                        i12 = i9;
                    }
                    return enumC2975a2;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i19 = c12140i02.f51207r;
                        i15 = c12140i02.f51206q;
                        int i20 = c12140i02.f51205p;
                        c2457h9 = (C2457h9) c12140i02.f51209t;
                        c2293v82 = (C2293V8) c12140i02.f51208s;
                        AbstractC4759u.m7881Y(obj);
                        i17 = i19;
                        num4 = null;
                        i16 = i20;
                        C2293V8 c2293v83 = (C2293V8) obj;
                        return new C2359a9(i16, i15, i17, c2293v82 == null ? new Integer(c2293v82.m4434a()) : num4, c2293v83.m4434a(), c2457h9.m4669c(), c2293v83.m4436c());
                    }
                    int i21 = c12140i02.f51207r;
                    i15 = c12140i02.f51206q;
                    i14 = c12140i02.f51205p;
                    Media media3 = (Media) c12140i02.f51209t;
                    num3 = (Integer) c12140i02.f51208s;
                    AbstractC4759u.m7881Y(obj);
                    media2 = media3;
                    i13 = i21;
                    C2002A8 c2002a8 = (C2002A8) obj;
                    m4155a = c2002a8.m4155a();
                    Media media4 = media2;
                    Integer num5 = num3;
                    if (m4155a == null) {
                        c6507p = c6507p2;
                        if (m4155a.m4437d()) {
                            str = "watching";
                            enumC2975a = enumC2975a2;
                            str7 = "REPEATING";
                        } else {
                            enumC2975a = enumC2975a2;
                            if (AbstractC5444k.m9023c(m4155a.m4436c(), "watching")) {
                                str7 = "CURRENT";
                            } else if (AbstractC5444k.m9023c(m4155a.m4436c(), "completed")) {
                                str = "watching";
                                str7 = "COMPLETED";
                            } else if (AbstractC5444k.m9023c(m4155a.m4436c(), "on_hold")) {
                                str = "watching";
                                str7 = "PAUSED";
                            } else if (AbstractC5444k.m9023c(m4155a.m4436c(), "dropped")) {
                                str = "watching";
                                str7 = "DROPPED";
                            } else {
                                str7 = "PLANNING";
                            }
                            str = "watching";
                        }
                        str2 = "on_hold";
                        c2443g9 = new C2443g9(i13, m4155a.m4434a(), m4155a.m4435b(), str7);
                    } else {
                        str = "watching";
                        c6507p = c6507p2;
                        str2 = "on_hold";
                        enumC2975a = enumC2975a2;
                        c2443g9 = null;
                    }
                    Integer m4156b2 = c2002a8.m4156b();
                    min = m4156b2 == null ? Math.min(i15, m4156b2.intValue()) : i15;
                    if (min == i15) {
                        C3057n0 c3057n0 = C3057n0.f11008a;
                        Integer m4156b3 = c2002a8.m4156b();
                        str3 = "completed";
                        str4 = "dropped";
                        c2293v8 = m4155a;
                        StringBuilder m517r = AbstractC0203L.m517r(i14, i13, "MAL progress clamped id=", " malId=", " requested=");
                        m517r.append(i15);
                        m517r.append(" malEpisodes=");
                        m517r.append(m4156b3);
                        c3057n0.m5415e(m517r.toString());
                    } else {
                        c2293v8 = m4155a;
                        str3 = "completed";
                        str4 = "dropped";
                    }
                    m4156b = c2002a8.m4156b();
                    if (m4156b == null) {
                        m4156b = num5 == null ? media4.getEpisodes() : num5;
                    }
                    m4385c = AbstractC2217Q.m4385c(c2443g9, min, m4156b);
                    if (m4385c != null) {
                        return new C2345Z8(i14, i15, AbstractC5427e.m8894G(min, c2443g9 != null ? new Integer(c2443g9.m4651b()) : null, c2443g9 != null ? c2443g9.m4654e() : null), new Integer(i13), c2443g9 != null ? new Integer(c2443g9.m4651b()) : null);
                    }
                    int i22 = i14;
                    boolean m9023c = AbstractC5444k.m9023c(c2443g9 != null ? c2443g9.m4654e() : null, "REPEATING");
                    Integer num6 = new Integer(m4385c.m4667a());
                    String m4669c = m4385c.m4669c();
                    if (m4669c != null) {
                        switch (m4669c.hashCode()) {
                            case -1941992146:
                                if (m4669c.equals("PAUSED")) {
                                    str6 = str2;
                                    break;
                                }
                                str6 = "plan_to_watch";
                                break;
                            case -1651248224:
                                if (m4669c.equals("DROPPED")) {
                                    str6 = str4;
                                    break;
                                }
                                str6 = "plan_to_watch";
                                break;
                            case 1383663147:
                                break;
                            case 1844922713:
                                if (m4669c.equals("CURRENT")) {
                                    str6 = str;
                                    break;
                                }
                                str6 = "plan_to_watch";
                                break;
                            case 2131284039:
                                break;
                            default:
                                str6 = "plan_to_watch";
                                break;
                        }
                        str5 = str6;
                    } else {
                        str5 = null;
                    }
                    Boolean bool = Boolean.FALSE;
                    if (m4385c.m4668b() == null) {
                        bool = null;
                    }
                    Integer m4668b = m4385c.m4668b();
                    boolean z8 = (m9023c && m4385c.m4668b() == null) ? false : true;
                    C2293V8 c2293v84 = c2293v8;
                    c12140i02.f51208s = c2293v84;
                    c12140i02.f51209t = m4385c;
                    c12140i02.f51205p = i22;
                    c12140i02.f51206q = i15;
                    c12140i02.f51207r = i13;
                    c12140i02.f51212w = 3;
                    Boolean bool2 = bool;
                    num4 = null;
                    Object m11369w = C6507p.m11369w(c6507p, i13, num6, str5, bool2, null, null, m4668b, z8, c12140i02, 48);
                    EnumC2975a enumC2975a3 = enumC2975a;
                    if (m11369w == enumC2975a3) {
                        return enumC2975a3;
                    }
                    i16 = i22;
                    obj = m11369w;
                    i17 = i13;
                    c2293v82 = c2293v84;
                    c2457h9 = m4385c;
                    C2293V8 c2293v832 = (C2293V8) obj;
                    return new C2359a9(i16, i15, i17, c2293v82 == null ? new Integer(c2293v82.m4434a()) : num4, c2293v832.m4434a(), c2457h9.m4669c(), c2293v832.m4436c());
                }
                i12 = c12140i02.f51206q;
                i11 = c12140i02.f51205p;
                Integer num7 = (Integer) c12140i02.f51208s;
                AbstractC4759u.m7881Y(obj);
                num2 = num7;
                media = (Media) obj;
                if (media != null && (idMal = media.getIdMal()) != null) {
                    if (idMal.intValue() <= 0) {
                        idMal = null;
                    }
                    if (idMal != null) {
                        int intValue = idMal.intValue();
                        c12140i02.f51208s = num2;
                        c12140i02.f51209t = media;
                        c12140i02.f51205p = i11;
                        c12140i02.f51206q = i12;
                        c12140i02.f51207r = intValue;
                        c12140i02.f51212w = 2;
                        obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2072F8(c6507p2, intValue, null), c12140i02);
                        if (obj != enumC2975a2) {
                            i13 = intValue;
                            media2 = media;
                            i14 = i11;
                            num3 = num2;
                            i15 = i12;
                            C2002A8 c2002a82 = (C2002A8) obj;
                            m4155a = c2002a82.m4155a();
                            Media media42 = media2;
                            Integer num52 = num3;
                            if (m4155a == null) {
                            }
                            Integer m4156b22 = c2002a82.m4156b();
                            if (m4156b22 == null) {
                            }
                            if (min == i15) {
                            }
                            m4156b = c2002a82.m4156b();
                            if (m4156b == null) {
                            }
                            m4385c = AbstractC2217Q.m4385c(c2443g9, min, m4156b);
                            if (m4385c != null) {
                            }
                        }
                        return enumC2975a2;
                    }
                }
                return new C2345Z8(i11, i12, EnumC2387c9.f8653n);
            }
        }
        c12140i0 = new C12140I0(this, abstractC3097c);
        C12140I0 c12140i022 = c12140i0;
        Object obj2 = c12140i022.f51210u;
        EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
        i10 = c12140i022.f51212w;
        C6507p c6507p22 = this.f51593f;
        if (i10 != 0) {
        }
        media = (Media) obj2;
        if (media != null) {
            if (idMal.intValue() <= 0) {
            }
            if (idMal != null) {
            }
        }
        return new C2345Z8(i11, i12, EnumC2387c9.f8653n);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19414R(LocalDate localDate, boolean z8, AbstractC3097c abstractC3097c) {
        C12143J0 c12143j0;
        int i8;
        boolean z9;
        C6438j c6438j;
        List list;
        boolean z10;
        Collection collection;
        LocalDate localDate2 = localDate;
        if (abstractC3097c instanceof C12143J0) {
            c12143j0 = (C12143J0) abstractC3097c;
            int i9 = c12143j0.f51225u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12143j0.f51225u = i9 - Integer.MIN_VALUE;
                Object obj = c12143j0.f51223s;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c12143j0.f51225u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C6438j m19398l = m19398l(localDate2);
                    c12143j0.f51220p = localDate2;
                    c12143j0.f51221q = m19398l;
                    c12143j0.f51222r = z8;
                    c12143j0.f51225u = 1;
                    Object m19410K = m19410K(localDate2, z8, c12143j0);
                    if (m19410K == obj2) {
                        return obj2;
                    }
                    z9 = z8;
                    c6438j = m19398l;
                    obj = m19410K;
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        z10 = true;
                        collection = (List) obj;
                        if (!m19401s()) {
                            return collection;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : collection) {
                            Media media = ((AiringSchedule) obj3).getMedia();
                            if (media == null || media.isAdult() != z10) {
                                arrayList.add(obj3);
                            }
                        }
                        return arrayList;
                    }
                    boolean z11 = c12143j0.f51222r;
                    c6438j = c12143j0.f51221q;
                    LocalDate localDate3 = c12143j0.f51220p;
                    AbstractC4759u.m7881Y(obj);
                    z9 = z11;
                    localDate2 = localDate3;
                }
                list = (List) obj;
                if (list == null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : list) {
                        long m11009a = c6438j.m11009a();
                        long m11010h = c6438j.m11010h();
                        long m4870b = ((C2623t7) obj4).m4870b();
                        if (m11009a <= m4870b && m4870b <= m11010h) {
                            arrayList2.add(obj4);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                    int size = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj5 = arrayList2.get(i10);
                        i10++;
                        arrayList3.add(AbstractC4802a.m7927I((C2623t7) obj5));
                    }
                    z10 = true;
                    collection = arrayList3;
                    if (!m19401s()) {
                    }
                } else {
                    String str = "schedule:" + localDate2;
                    C11588d m16108K = AbstractC10108l.m16108K(AiringSchedule.Companion.serializer());
                    C12146K0 c12146k0 = new C12146K0(this, c6438j, null, 0);
                    c12143j0.f51220p = null;
                    c12143j0.f51221q = null;
                    c12143j0.f51225u = 2;
                    z10 = true;
                    obj = this.f51596i.m857f(str, m16108K, 900000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z9, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12146k0, c12143j0);
                    if (obj == obj2) {
                        return obj2;
                    }
                    collection = (List) obj;
                    if (!m19401s()) {
                    }
                }
            }
        }
        c12143j0 = new C12143J0(this, abstractC3097c);
        Object obj6 = c12143j0.f51223s;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c12143j0.f51225u;
        if (i8 != 0) {
        }
        list = (List) obj6;
        if (list == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0075, code lost:
    
        if (r6 == r5) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r18v0, types: [y4.l1] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.LinkedHashMap, java.util.Map] */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m19415T(List list, boolean z8, AbstractC3097c abstractC3097c) {
        C12149L0 c12149l0;
        int i8;
        LocalDate localDate;
        Object m19410K;
        List list2;
        Iterable arrayList;
        List list3;
        ?? linkedHashMap;
        int size;
        List m2316b1;
        Map map;
        List list4 = list;
        boolean z9 = z8;
        if (abstractC3097c instanceof C12149L0) {
            c12149l0 = (C12149L0) abstractC3097c;
            int i9 = c12149l0.f51253u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12149l0.f51253u = i9 - Integer.MIN_VALUE;
                Object obj = c12149l0.f51251s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12149l0.f51253u;
                C1119A c1119a = C1119A.f3913m;
                int i10 = 1;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (list4.isEmpty()) {
                        return c1119a;
                    }
                    localDate = (LocalDate) list4.get(list4.size() / 2);
                    c12149l0.f51248p = list4;
                    c12149l0.f51249q = localDate;
                    c12149l0.f51250r = z9;
                    c12149l0.f51253u = 1;
                    m19410K = m19410K(localDate, z9, c12149l0);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        map = (Map) c12149l0.f51248p;
                        AbstractC4759u.m7881Y(obj);
                        return AbstractC1125G.m2229h0(map, (Map) obj);
                    }
                    boolean z10 = c12149l0.f51250r;
                    LocalDate localDate2 = c12149l0.f51249q;
                    List list5 = (List) c12149l0.f51248p;
                    AbstractC4759u.m7881Y(obj);
                    z9 = z10;
                    list4 = list5;
                    m19410K = obj;
                    localDate = localDate2;
                }
                list2 = (List) m19410K;
                C1157z c1157z = C1157z.f3959m;
                if (list2 != null) {
                    arrayList = c1157z;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj2 : list4) {
                        YearMonth from = YearMonth.from(localDate);
                        List list6 = list2;
                        C1119A c1119a2 = c1119a;
                        LocalDate minusDays = from.atDay(i10).minusDays(7L);
                        AbstractC5444k.m9027g(minusDays, "minusDays(...)");
                        LocalDate plusDays = from.atEndOfMonth().plusDays(7L);
                        AbstractC5444k.m9027g(plusDays, "plusDays(...)");
                        if (new C6431c(minusDays, plusDays).m11005a((LocalDate) obj2)) {
                            arrayList.add(obj2);
                        }
                        list2 = list6;
                        c1119a = c1119a2;
                        i10 = 1;
                    }
                }
                list3 = list2;
                C1119A c1119a3 = c1119a;
                if (list3 != null) {
                    linkedHashMap = c1119a3;
                } else {
                    ZoneId systemDefault = ZoneId.systemDefault();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj3 : list3) {
                        LocalDate mo14199c = Instant.ofEpochSecond(((C2623t7) obj3).m4870b()).atZone(systemDefault).mo14199c();
                        AbstractC5444k.m9027g(mo14199c, "toLocalDate(...)");
                        Object obj4 = linkedHashMap2.get(mo14199c);
                        if (obj4 == null) {
                            obj4 = new ArrayList();
                            linkedHashMap2.put(mo14199c, obj4);
                        }
                        ((List) obj4).add(obj3);
                    }
                    Iterable iterable = arrayList;
                    int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(iterable, 10));
                    if (m2224c0 < 16) {
                        m2224c0 = 16;
                    }
                    linkedHashMap = new LinkedHashMap(m2224c0);
                    for (Object obj5 : iterable) {
                        List list7 = (List) linkedHashMap2.get((LocalDate) obj5);
                        if (list7 == null) {
                            list7 = c1157z;
                        }
                        if (m19401s()) {
                            List list8 = list7;
                            if ((list8 instanceof Collection) && list8.isEmpty()) {
                                size = 0;
                            } else {
                                Iterator it = list8.iterator();
                                size = 0;
                                while (it.hasNext()) {
                                    if (!((C2623t7) it.next()).m4869a() && (size = size + 1) < 0) {
                                        AbstractC1148q.m2352o0();
                                        throw null;
                                    }
                                }
                            }
                        } else {
                            size = list7.size();
                        }
                        linkedHashMap.put(obj5, new ScheduleDayCount(size, false, 2, null));
                    }
                }
                m2316b1 = AbstractC1147p.m2316b1(list4, AbstractC1147p.m2337w1(arrayList));
                if (!m2316b1.isEmpty()) {
                    return linkedHashMap;
                }
                c12149l0.f51248p = linkedHashMap;
                c12149l0.f51249q = null;
                c12149l0.f51253u = 2;
                obj = m19426d(m2316b1, z9, c12149l0);
                if (obj != enumC2975a) {
                    map = linkedHashMap;
                    return AbstractC1125G.m2229h0(map, (Map) obj);
                }
                return enumC2975a;
            }
        }
        c12149l0 = new C12149L0(this, abstractC3097c);
        Object obj6 = c12149l0.f51251s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12149l0.f51253u;
        C1119A c1119a4 = C1119A.f3913m;
        int i102 = 1;
        if (i8 != 0) {
        }
        list2 = (List) m19410K;
        C1157z c1157z2 = C1157z.f3959m;
        if (list2 != null) {
        }
        list3 = list2;
        C1119A c1119a32 = c1119a4;
        if (list3 != null) {
        }
        m2316b1 = AbstractC1147p.m2316b1(list4, AbstractC1147p.m2337w1(arrayList));
        if (!m2316b1.isEmpty()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        if (r1 == r3) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19416U(LocalDate localDate, boolean z8, AbstractC3097c abstractC3097c) {
        C12152M0 c12152m0;
        Object obj;
        int i8;
        boolean z9;
        boolean z10;
        Object m857f;
        LocalDate localDate2 = localDate;
        if (abstractC3097c instanceof C12152M0) {
            c12152m0 = (C12152M0) abstractC3097c;
            int i9 = c12152m0.f51265t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12152m0.f51265t = i9 - Integer.MIN_VALUE;
                C12152M0 c12152m02 = c12152m0;
                obj = c12152m02.f51263r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c12152m02.f51265t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12152m02.f51261p = localDate2;
                    c12152m02.f51262q = z8;
                    c12152m02.f51265t = 1;
                    Object m19410K = m19410K(localDate2, false, c12152m02);
                    if (m19410K != obj2) {
                        z9 = z8;
                        obj = m19410K;
                    }
                    return obj2;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    m857f = obj;
                    z10 = true;
                    List list = (List) m857f;
                    if (!m19401s()) {
                        return list;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        Media media = ((AiringSchedule) obj3).getMedia();
                        if (media == null || media.isAdult() != z10) {
                            arrayList.add(obj3);
                        }
                    }
                    return arrayList;
                }
                boolean z11 = c12152m02.f51262q;
                LocalDate localDate3 = c12152m02.f51261p;
                AbstractC4759u.m7881Y(obj);
                z9 = z11;
                localDate2 = localDate3;
                InterfaceC2717d interfaceC2717d = null;
                if (obj != null) {
                    return null;
                }
                C6438j m19398l = m19398l(localDate2);
                C11588d m16108K = AbstractC10108l.m16108K(AiringSchedule.Companion.serializer());
                C12146K0 c12146k0 = new C12146K0(this, m19398l, interfaceC2717d, 1);
                c12152m02.f51261p = null;
                c12152m02.f51265t = 2;
                z10 = true;
                m857f = this.f51596i.m857f("schedule:" + localDate2, m16108K, 900000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z9, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12146k0, c12152m02);
            }
        }
        c12152m0 = new C12152M0(this, abstractC3097c);
        C12152M0 c12152m022 = c12152m0;
        obj = c12152m022.f51263r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c12152m022.f51265t;
        if (i8 != 0) {
        }
        InterfaceC2717d interfaceC2717d2 = null;
        if (obj != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(11:5|6|7|(1:(1:10)(2:30|31))(2:32|(1:34)(2:35|(1:37)))|11|(1:17)|29|19|(1:21)|22|(1:27)(2:24|25)))|40|6|7|(0)(0)|11|(3:13|15|17)|29|19|(0)|22|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r7 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0058, code lost:
    
        r6 = p174U3.AbstractC4759u.m7903z(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.CharSequence, java.lang.String] */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m19417V(int i8, AbstractC3097c abstractC3097c) {
        C12155N0 c12155n0;
        int i9;
        C0913l c0913l;
        Throwable m1988a;
        C2252S7 c2252s7;
        C2372b8 c2372b8;
        ?? r62;
        if (abstractC3097c instanceof C12155N0) {
            c12155n0 = (C12155N0) abstractC3097c;
            int i10 = c12155n0.f51275r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12155n0.f51275r = i10 - Integer.MIN_VALUE;
                Object obj = c12155n0.f51273p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12155n0.f51275r;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (i8 < 0) {
                        return null;
                    }
                    C2211P7 c2211p7 = this.f51594g;
                    c12155n0.f51275r = 1;
                    obj = c2211p7.m4373a(i8, c12155n0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c2252s7 = (C2252S7) obj;
                if (c2252s7 != null && (c2372b8 = c2252s7.f8173m) != null && (r62 = c2372b8.f8554d) != 0) {
                    boolean m12354c1 = AbstractC7049p.m12354c1(r62);
                    c0913l = r62;
                }
                c0913l = null;
                m1988a = C0914m.m1988a(c0913l);
                if (m1988a != null) {
                    AbstractC1302e.m2715Y(m1988a);
                }
                if (c0913l instanceof C0913l) {
                    return c0913l;
                }
                return null;
            }
        }
        c12155n0 = new C12155N0(this, abstractC3097c);
        Object obj2 = c12155n0.f51273p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12155n0.f51275r;
        if (i9 != 0) {
        }
        c2252s7 = (C2252S7) obj2;
        if (c2252s7 != null) {
            boolean m12354c12 = AbstractC7049p.m12354c1(r62);
            c0913l = r62;
        }
        c0913l = null;
        m1988a = C0914m.m1988a(c0913l);
        if (m1988a != null) {
        }
        if (c0913l instanceof C0913l) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19418W(int i8, int i9, AbstractC3097c abstractC3097c) {
        C12158O0 c12158o0;
        int i10;
        EnumC12436d enumC12436d;
        Object obj;
        int i11;
        EnumC12436d enumC12436d2;
        int i12;
        int i13;
        Media media;
        Integer idMal;
        Integer num;
        int i14 = i8;
        int i15 = i9;
        if (abstractC3097c instanceof C12158O0) {
            c12158o0 = (C12158O0) abstractC3097c;
            int i16 = c12158o0.f51287u;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                c12158o0.f51287u = i16 - Integer.MIN_VALUE;
                C12158O0 c12158o02 = c12158o0;
                Object obj2 = c12158o02.f51285s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c12158o02.f51287u;
                C0900B c0900b = C0900B.f3255a;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (i15 < 0) {
                        throw new IllegalArgumentException(AbstractC10303E.m16467u(i15, "Unsupported episode count: ").toString());
                    }
                    EnumC12436d.f52427n.getClass();
                    EnumC12436d m19628b = C12387i.m19628b();
                    if (m19628b == null) {
                        AbstractC3656a.m6785J(EnumC3170a.f11433u0, new Object[0], null, null, null, 14);
                        throw null;
                    }
                    int ordinal = m19628b.ordinal();
                    if (ordinal == 0) {
                        c12158o02.f51284r = m19628b;
                        c12158o02.f51282p = i14;
                        c12158o02.f51283q = i15;
                        c12158o02.f51287u = 1;
                        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2245S0(this.f51588a, i15, i14, null), c12158o02);
                        if (m13216H != enumC2975a) {
                            m13216H = c0900b;
                        }
                        if (m13216H != enumC2975a) {
                            enumC12436d = m19628b;
                            i12 = i14;
                            i13 = i15;
                            C3057n0.f11008a.m5415e(enumC12436d.f52431m + " episode count set id=" + i12 + " progress=" + i13);
                            return c0900b;
                        }
                    } else {
                        if (ordinal != 1) {
                            throw new C0907f();
                        }
                        c12158o02.f51284r = m19628b;
                        c12158o02.f51282p = i14;
                        c12158o02.f51283q = i15;
                        c12158o02.f51287u = 2;
                        Object m19395f = m19395f(this, i14, false, null, c12158o02, 6);
                        if (m19395f != enumC2975a) {
                            obj = m19395f;
                            i11 = i15;
                            enumC12436d2 = m19628b;
                            media = (Media) obj;
                            if (media != null) {
                                if (idMal.intValue() > 0) {
                                }
                                if (num != null) {
                                }
                            }
                            throw new IllegalStateException("This anime could not be matched to MyAnimeList");
                        }
                    }
                    return enumC2975a;
                }
                if (i10 == 1) {
                    int i17 = c12158o02.f51283q;
                    int i18 = c12158o02.f51282p;
                    enumC12436d = c12158o02.f51284r;
                    AbstractC4759u.m7881Y(obj2);
                    i15 = i17;
                    i14 = i18;
                    i12 = i14;
                    i13 = i15;
                    C3057n0.f11008a.m5415e(enumC12436d.f52431m + " episode count set id=" + i12 + " progress=" + i13);
                    return c0900b;
                }
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i13 = c12158o02.f51283q;
                    i12 = c12158o02.f51282p;
                    enumC12436d = c12158o02.f51284r;
                    AbstractC4759u.m7881Y(obj2);
                    C3057n0.f11008a.m5415e(enumC12436d.f52431m + " episode count set id=" + i12 + " progress=" + i13);
                    return c0900b;
                }
                int i19 = c12158o02.f51283q;
                int i20 = c12158o02.f51282p;
                enumC12436d2 = c12158o02.f51284r;
                AbstractC4759u.m7881Y(obj2);
                i11 = i19;
                i14 = i20;
                obj = obj2;
                media = (Media) obj;
                if (media != null && (idMal = media.getIdMal()) != null) {
                    num = idMal.intValue() > 0 ? idMal : null;
                    if (num != null) {
                        int intValue = num.intValue();
                        Integer num2 = new Integer(i11);
                        c12158o02.f51284r = enumC12436d2;
                        c12158o02.f51282p = i14;
                        c12158o02.f51283q = i11;
                        c12158o02.f51287u = 3;
                        EnumC12436d enumC12436d3 = enumC12436d2;
                        if (C6507p.m11369w(this.f51593f, intValue, num2, null, null, null, null, null, false, c12158o02, 252) != enumC2975a) {
                            enumC12436d = enumC12436d3;
                            i12 = i14;
                            i13 = i11;
                            C3057n0.f11008a.m5415e(enumC12436d.f52431m + " episode count set id=" + i12 + " progress=" + i13);
                            return c0900b;
                        }
                        return enumC2975a;
                    }
                }
                throw new IllegalStateException("This anime could not be matched to MyAnimeList");
            }
        }
        c12158o0 = new C12158O0(this, abstractC3097c);
        C12158O0 c12158o022 = c12158o0;
        Object obj22 = c12158o022.f51285s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c12158o022.f51287u;
        C0900B c0900b2 = C0900B.f3255a;
        if (i10 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19419X(int i8, boolean z8, Integer num, AbstractC3097c abstractC3097c) {
        C12161P0 c12161p0;
        int i9;
        EnumC12436d enumC12436d;
        String str;
        Integer num2;
        int i10;
        Integer num3;
        EnumC12436d enumC12436d2;
        Object obj;
        EnumC12436d enumC12436d3;
        Media media;
        Integer idMal;
        Integer num4;
        int i11;
        int i12;
        Object m13216H;
        Object m7903z;
        int i13;
        C2002A8 c2002a8;
        C2375bb c2375bb;
        Integer num5;
        Boolean bool;
        Integer m4503a;
        C2293V8 m4155a;
        int i14 = i8;
        if (abstractC3097c instanceof C12161P0) {
            c12161p0 = (C12161P0) abstractC3097c;
            int i15 = c12161p0.f51302v;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c12161p0.f51302v = i15 - Integer.MIN_VALUE;
                C12161P0 c12161p02 = c12161p0;
                Object obj2 = c12161p02.f51300t;
                Object obj3 = EnumC2975a.f10724m;
                i9 = c12161p02.f51302v;
                C0900B c0900b = C0900B.f3255a;
                C6507p c6507p = this.f51593f;
                String str2 = "CURRENT";
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    EnumC12436d.f52427n.getClass();
                    EnumC12436d m19628b = C12387i.m19628b();
                    if (m19628b == null) {
                        AbstractC3656a.m6785J(EnumC3170a.f11433u0, new Object[0], null, null, null, 14);
                        throw null;
                    }
                    if (z8) {
                        int ordinal = m19628b.ordinal();
                        if (ordinal == 0) {
                            enumC12436d = m19628b;
                            str = "COMPLETED";
                            c12161p02.f51298r = num;
                            c12161p02.f51299s = enumC12436d;
                            c12161p02.f51296p = i14;
                            c12161p02.f51302v = 2;
                            if (AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2259T0(this.f51588a, i14, num, null), c12161p02) == obj3) {
                                return obj3;
                            }
                            num2 = num;
                            i10 = i14;
                            obj = num2;
                            enumC12436d3 = enumC12436d;
                        } else {
                            if (ordinal != 1) {
                                throw new C0907f();
                            }
                            c12161p02.f51298r = num;
                            c12161p02.f51299s = m19628b;
                            c12161p02.f51296p = i14;
                            c12161p02.f51302v = 3;
                            obj2 = m19395f(this, i14, false, null, c12161p02, 6);
                            if (obj2 != obj3) {
                                num3 = num;
                                enumC12436d2 = m19628b;
                                media = (Media) obj2;
                                if (media != null) {
                                    if (idMal.intValue() <= 0) {
                                    }
                                    if (idMal != null) {
                                    }
                                }
                                throw new IllegalStateException("This anime could not be matched to MyAnimeList");
                            }
                        }
                    } else {
                        c12161p02.f51302v = 1;
                        if (m19435j0(i14, c12161p02, "CURRENT") != obj3) {
                            return c0900b;
                        }
                    }
                    return obj3;
                }
                if (i9 == 1) {
                    AbstractC4759u.m7881Y(obj2);
                    return c0900b;
                }
                if (i9 == 2) {
                    i10 = c12161p02.f51296p;
                    EnumC12436d enumC12436d4 = c12161p02.f51299s;
                    Integer num6 = c12161p02.f51298r;
                    AbstractC4759u.m7881Y(obj2);
                    enumC12436d = enumC12436d4;
                    num2 = num6;
                    str = "COMPLETED";
                    obj = num2;
                    enumC12436d3 = enumC12436d;
                } else {
                    if (i9 == 3) {
                        int i16 = c12161p02.f51296p;
                        EnumC12436d enumC12436d5 = c12161p02.f51299s;
                        num3 = c12161p02.f51298r;
                        AbstractC4759u.m7881Y(obj2);
                        enumC12436d2 = enumC12436d5;
                        i14 = i16;
                        media = (Media) obj2;
                        if (media != null && (idMal = media.getIdMal()) != null) {
                            if (idMal.intValue() <= 0) {
                                idMal = null;
                            }
                            if (idMal != null) {
                                int intValue = idMal.intValue();
                                try {
                                    c12161p02.f51298r = num3;
                                    c12161p02.f51299s = enumC12436d2;
                                    c12161p02.f51296p = i14;
                                    c12161p02.f51297q = intValue;
                                    c12161p02.f51302v = 4;
                                    m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2072F8(c6507p, intValue, null), c12161p02);
                                } catch (Throwable th) {
                                    th = th;
                                    num4 = num3;
                                    i11 = i14;
                                    i12 = intValue;
                                    m7903z = AbstractC4759u.m7903z(th);
                                    i10 = i11;
                                    Integer num7 = num4;
                                    i13 = i12;
                                    enumC12436d3 = enumC12436d2;
                                    if (m7903z instanceof C0913l) {
                                    }
                                    c2002a8 = (C2002A8) m7903z;
                                    if (c2002a8 != null) {
                                    }
                                    c2375bb = null;
                                    if (c2002a8 != null) {
                                    }
                                    num5 = num7;
                                    C2375bb c2375bb2 = c2375bb;
                                    bool = Boolean.FALSE;
                                    if (c2375bb2 == null) {
                                    }
                                    c12161p02.f51298r = num7;
                                    c12161p02.f51299s = enumC12436d3;
                                    c12161p02.f51296p = i10;
                                    c12161p02.f51302v = 5;
                                    obj = num7;
                                    str = "COMPLETED";
                                    if (C6507p.m11369w(c6507p, i13, num5, "completed", bool, null, null, m4503a, false, c12161p02, 176) == obj3) {
                                    }
                                    C3057n0 c3057n0 = C3057n0.f11008a;
                                    String str3 = enumC12436d3.f52431m;
                                    if (obj == null) {
                                    }
                                    c3057n0.m5415e(str3 + " marked watched id=" + i10 + " episodes=" + obj);
                                    AbstractC4802a.m7926H(i10, str);
                                    return c0900b;
                                }
                                if (m13216H != obj3) {
                                    num4 = num3;
                                    i11 = i14;
                                    i12 = intValue;
                                    obj2 = m13216H;
                                    m7903z = (C2002A8) obj2;
                                    i10 = i11;
                                    Integer num72 = num4;
                                    i13 = i12;
                                    enumC12436d3 = enumC12436d2;
                                    if (m7903z instanceof C0913l) {
                                    }
                                    c2002a8 = (C2002A8) m7903z;
                                    if (c2002a8 != null) {
                                    }
                                    c2375bb = null;
                                    if (c2002a8 != null) {
                                    }
                                    num5 = num72;
                                    C2375bb c2375bb22 = c2375bb;
                                    bool = Boolean.FALSE;
                                    if (c2375bb22 == null) {
                                    }
                                    c12161p02.f51298r = num72;
                                    c12161p02.f51299s = enumC12436d3;
                                    c12161p02.f51296p = i10;
                                    c12161p02.f51302v = 5;
                                    obj = num72;
                                    str = "COMPLETED";
                                    if (C6507p.m11369w(c6507p, i13, num5, "completed", bool, null, null, m4503a, false, c12161p02, 176) == obj3) {
                                    }
                                }
                                return obj3;
                            }
                        }
                        throw new IllegalStateException("This anime could not be matched to MyAnimeList");
                    }
                    if (i9 == 4) {
                        i12 = c12161p02.f51297q;
                        i11 = c12161p02.f51296p;
                        enumC12436d2 = c12161p02.f51299s;
                        num4 = c12161p02.f51298r;
                        try {
                            AbstractC4759u.m7881Y(obj2);
                            m7903z = (C2002A8) obj2;
                        } catch (Throwable th2) {
                            th = th2;
                            m7903z = AbstractC4759u.m7903z(th);
                            i10 = i11;
                            Integer num722 = num4;
                            i13 = i12;
                            enumC12436d3 = enumC12436d2;
                            if (m7903z instanceof C0913l) {
                            }
                            c2002a8 = (C2002A8) m7903z;
                            if (c2002a8 != null) {
                            }
                            c2375bb = null;
                            if (c2002a8 != null) {
                            }
                            num5 = num722;
                            C2375bb c2375bb222 = c2375bb;
                            bool = Boolean.FALSE;
                            if (c2375bb222 == null) {
                            }
                            c12161p02.f51298r = num722;
                            c12161p02.f51299s = enumC12436d3;
                            c12161p02.f51296p = i10;
                            c12161p02.f51302v = 5;
                            obj = num722;
                            str = "COMPLETED";
                            if (C6507p.m11369w(c6507p, i13, num5, "completed", bool, null, null, m4503a, false, c12161p02, 176) == obj3) {
                            }
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            String str32 = enumC12436d3.f52431m;
                            if (obj == null) {
                            }
                            c3057n02.m5415e(str32 + " marked watched id=" + i10 + " episodes=" + obj);
                            AbstractC4802a.m7926H(i10, str);
                            return c0900b;
                        }
                        i10 = i11;
                        Integer num7222 = num4;
                        i13 = i12;
                        enumC12436d3 = enumC12436d2;
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        c2002a8 = (C2002A8) m7903z;
                        if (c2002a8 != null || (m4155a = c2002a8.m4155a()) == null) {
                            c2375bb = null;
                        } else {
                            if (m4155a.m4437d()) {
                                str2 = "REPEATING";
                            } else if (!AbstractC5444k.m9023c(m4155a.m4436c(), "watching")) {
                                str2 = AbstractC5444k.m9023c(m4155a.m4436c(), "completed") ? "COMPLETED" : AbstractC5444k.m9023c(m4155a.m4436c(), "on_hold") ? "PAUSED" : AbstractC5444k.m9023c(m4155a.m4436c(), "dropped") ? "DROPPED" : "PLANNING";
                            }
                            c2375bb = AbstractC2217Q.m4386d(str2, m4155a.m4435b(), "COMPLETED");
                        }
                        if (c2002a8 != null || (num5 = c2002a8.m4156b()) == null) {
                            num5 = num7222;
                        }
                        C2375bb c2375bb2222 = c2375bb;
                        bool = Boolean.FALSE;
                        m4503a = c2375bb2222 == null ? c2375bb2222.m4503a() : null;
                        c12161p02.f51298r = num7222;
                        c12161p02.f51299s = enumC12436d3;
                        c12161p02.f51296p = i10;
                        c12161p02.f51302v = 5;
                        obj = num7222;
                        str = "COMPLETED";
                        if (C6507p.m11369w(c6507p, i13, num5, "completed", bool, null, null, m4503a, false, c12161p02, 176) == obj3) {
                            return obj3;
                        }
                    } else {
                        if (i9 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i10 = c12161p02.f51296p;
                        enumC12436d3 = c12161p02.f51299s;
                        Integer num8 = c12161p02.f51298r;
                        AbstractC4759u.m7881Y(obj2);
                        obj = num8;
                        str = "COMPLETED";
                    }
                }
                C3057n0 c3057n022 = C3057n0.f11008a;
                String str322 = enumC12436d3.f52431m;
                if (obj == null) {
                    obj = "unknown";
                }
                c3057n022.m5415e(str322 + " marked watched id=" + i10 + " episodes=" + obj);
                AbstractC4802a.m7926H(i10, str);
                return c0900b;
            }
        }
        c12161p0 = new C12161P0(this, abstractC3097c);
        C12161P0 c12161p022 = c12161p0;
        Object obj22 = c12161p022.f51300t;
        Object obj32 = EnumC2975a.f10724m;
        i9 = c12161p022.f51302v;
        C0900B c0900b2 = C0900B.f3255a;
        C6507p c6507p2 = this.f51593f;
        String str22 = "CURRENT";
        if (i9 != 0) {
        }
        C3057n0 c3057n0222 = C3057n0.f11008a;
        String str3222 = enumC12436d3.f52431m;
        if (obj == null) {
        }
        c3057n0222.m5415e(str3222 + " marked watched id=" + i10 + " episodes=" + obj);
        AbstractC4802a.m7926H(i10, str);
        return c0900b2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19420Y(int i8, AbstractC3097c abstractC3097c) {
        C12164Q0 c12164q0;
        int i9;
        C2252S7 c2252s7;
        Media media;
        if (abstractC3097c instanceof C12164Q0) {
            c12164q0 = (C12164Q0) abstractC3097c;
            int i10 = c12164q0.f51315s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12164q0.f51315s = i10 - Integer.MIN_VALUE;
                Object obj = c12164q0.f51313q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12164q0.f51315s;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12164q0.f51312p = i8;
                    c12164q0.f51315s = 1;
                    obj = this.f51594g.m4373a(i8, c12164q0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c12164q0.f51312p;
                    AbstractC4759u.m7881Y(obj);
                }
                c2252s7 = (C2252S7) obj;
                if (c2252s7 == null && (media = c2252s7.f8175o) != null && media.getId() == i8 && AbstractC1147p.m2294F0(f51586r, media.getStatus())) {
                    return media;
                }
                return null;
            }
        }
        c12164q0 = new C12164Q0(this, abstractC3097c);
        Object obj2 = c12164q0.f51313q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12164q0.f51315s;
        if (i9 != 0) {
        }
        c2252s7 = (C2252S7) obj2;
        return c2252s7 == null ? null : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19421Z(int i8, double d8, double d9, AbstractC3097c abstractC3097c) {
        C12166R0 c12166r0;
        int i9;
        int i10;
        Object obj;
        double d10;
        double d11;
        Media media;
        Integer idMal;
        Object m857f;
        if (abstractC3097c instanceof C12166R0) {
            c12166r0 = (C12166R0) abstractC3097c;
            int i11 = c12166r0.f51324u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12166r0.f51324u = i11 - Integer.MIN_VALUE;
                C12166R0 c12166r02 = c12166r0;
                Object obj2 = c12166r02.f51322s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12166r02.f51324u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (d8 % 1.0d == 0.0d && d8 >= 1.0d && Math.abs(d9) <= Double.MAX_VALUE && d9 >= 0.0d) {
                        c12166r02.f51319p = i8;
                        c12166r02.f51320q = d8;
                        c12166r02.f51321r = d9;
                        c12166r02.f51324u = 1;
                        Object m19395f = m19395f(this, i8, false, null, c12166r02, 6);
                        if (m19395f == enumC2975a) {
                            return enumC2975a;
                        }
                        i10 = i8;
                        obj = m19395f;
                        d10 = d8;
                        d11 = d9;
                    }
                    return null;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj2);
                    return obj2;
                }
                double d12 = c12166r02.f51321r;
                double d13 = c12166r02.f51320q;
                int i12 = c12166r02.f51319p;
                AbstractC4759u.m7881Y(obj2);
                obj = obj2;
                i10 = i12;
                d11 = d12;
                d10 = d13;
                media = (Media) obj;
                if (media != null && (idMal = media.getIdMal()) != null) {
                    if (idMal.intValue() <= 0) {
                        idMal = null;
                    }
                    if (idMal != null) {
                        int intValue = idMal.intValue();
                        long m9571N = AbstractC5779a.m9571N(1000.0d * d11);
                        StringBuilder m517r = AbstractC0203L.m517r(intValue, (int) d10, "aniskip:v3:", ":", ":");
                        m517r.append(m9571N);
                        String sb = m517r.toString();
                        KSerializer m16126e0 = AbstractC10108l.m16126e0(SkipTimes.Companion.serializer());
                        C11826u c11826u = new C11826u(15);
                        C12172T0 c12172t0 = new C12172T0(d10, this, i10, intValue, d11, null);
                        c12166r02.f51324u = 2;
                        m857f = this.f51596i.m857f(sb, m16126e0, 604800000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : c11826u, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12172t0, c12166r02);
                        return m857f == enumC2975a ? enumC2975a : m857f;
                    }
                }
                return null;
            }
        }
        c12166r0 = new C12166R0(this, abstractC3097c);
        C12166R0 c12166r022 = c12166r0;
        Object obj22 = c12166r022.f51322s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12166r022.f51324u;
        if (i9 != 0) {
        }
        media = (Media) obj;
        if (media != null) {
            if (idMal.intValue() <= 0) {
            }
            if (idMal != null) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if (r14 == r0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19422a0(String str, String str2, SourceVariant sourceVariant, int i8, boolean z8, AbstractC3097c abstractC3097c) {
        C12175U0 c12175u0;
        int i9;
        C2382c4 c2382c4;
        if (abstractC3097c instanceof C12175U0) {
            c12175u0 = (C12175U0) abstractC3097c;
            int i10 = c12175u0.f51372u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12175u0.f51372u = i10 - Integer.MIN_VALUE;
                C12175U0 c12175u02 = c12175u0;
                Object obj = c12175u02.f51370s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12175u02.f51372u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12263z1 c12263z1 = C12263z1.f51811a;
                    int ordinal = C12263z1.m19482j(str2).ordinal();
                    if (ordinal == 0) {
                        c12175u02.f51372u = 3;
                        Object m4235c = this.f51589b.m4235c(str, str2, sourceVariant, c12175u02);
                        if (m4235c != enumC2975a) {
                            return m4235c;
                        }
                    } else {
                        if (ordinal != 1) {
                            throw new C0907f();
                        }
                        c2382c4 = this.f51590c;
                        c12175u02.f51368q = c2382c4;
                        c12175u02.f51369r = str;
                        c12175u02.f51367p = z8;
                        c12175u02.f51372u = 1;
                        obj = m19395f(this, i8, false, null, c12175u02, 6);
                    }
                }
                if (i9 != 1) {
                    if (i9 == 2) {
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                z8 = c12175u02.f51367p;
                str = c12175u02.f51369r;
                c2382c4 = c12175u02.f51368q;
                AbstractC4759u.m7881Y(obj);
                c12175u02.f51368q = null;
                c12175u02.f51369r = null;
                c12175u02.f51372u = 2;
                Object m4552E = c2382c4.m4552E(str, (Media) obj, z8, c12175u02);
                return m4552E != enumC2975a ? enumC2975a : m4552E;
            }
        }
        c12175u0 = new C12175U0(this, abstractC3097c);
        C12175U0 c12175u022 = c12175u0;
        Object obj2 = c12175u022.f51370s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12175u022.f51372u;
        if (i9 != 0) {
        }
        c12175u022.f51368q = null;
        c12175u022.f51369r = null;
        c12175u022.f51372u = 2;
        Object m4552E2 = c2382c4.m4552E(str, (Media) obj2, z8, c12175u022);
        if (m4552E2 != enumC2975a2) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(1:10)(2:23|24))(3:25|26|(1:28))|11|(1:13)(1:22)|14|(2:16|17)(2:19|20)))|31|6|7|(0)(0)|11|(0)(0)|14|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0028, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
    
        r6 = p174U3.AbstractC4759u.m7903z(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004c A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #0 {all -> 0x0028, blocks: (B:10:0x0024, B:11:0x0048, B:13:0x004c, B:26:0x0035), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m19423b0(String str, AbstractC3097c abstractC3097c) {
        C12177V0 c12177v0;
        int i8;
        Throwable m1988a;
        if (abstractC3097c instanceof C12177V0) {
            c12177v0 = (C12177V0) abstractC3097c;
            int i9 = c12177v0.f51380r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12177v0.f51380r = i9 - Integer.MIN_VALUE;
                Object obj = c12177v0.f51378p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12177v0.f51380r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12234q c12234q = this.f51597j;
                    boolean m19401s = m19401s();
                    c12177v0.f51380r = 1;
                    Set set = C12234q.f51674g;
                    obj = c12234q.m19455d(str, m19401s, 8, c12177v0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C12170S1 c12170s1 = (C12170S1) obj;
                Serializable m7903z = c12170s1 == null ? c12170s1.m19378a() : null;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    return m7903z;
                }
                AbstractC1302e.m2715Y(m1988a);
                C3057n0.f11008a.m5419t("Spelling suggestion failed", m1988a);
                return null;
            }
        }
        c12177v0 = new C12177V0(this, abstractC3097c);
        Object obj2 = c12177v0.f51378p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12177v0.f51380r;
        if (i8 != 0) {
        }
        C12170S1 c12170s12 = (C12170S1) obj2;
        if (c12170s12 == null) {
        }
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r8 != r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0057, code lost:
    
        if (r8 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19424c(AbstractC3097c abstractC3097c) {
        C12136H c12136h;
        int i8;
        int intValue;
        Integer num;
        if (abstractC3097c instanceof C12136H) {
            c12136h = (C12136H) abstractC3097c;
            int i9 = c12136h.f51198r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12136h.f51198r = i9 - Integer.MIN_VALUE;
                Object obj = c12136h.f51196p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12136h.f51198r;
                C2379c1 c2379c1 = this.f51588a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12438e c12438e = C12438e.f52436a;
                    String m19668c = C12438e.m19668c();
                    Integer m19676c = m19668c != null ? AbstractC12440f.m19676c(m19668c) : null;
                    if (m19676c != null) {
                        intValue = m19676c.intValue();
                        c12136h.f51198r = 2;
                        obj = c2379c1.m4517l(intValue, c12136h);
                    } else {
                        c12136h.f51198r = 1;
                        obj = c2379c1.m4518m(c12136h);
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        MediaListCollection mediaListCollection = (MediaListCollection) obj;
                        if (mediaListCollection != null) {
                            return mediaListCollection;
                        }
                        throw new IllegalStateException("Couldn't load your AniList library");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                Viewer viewer = (Viewer) obj;
                num = viewer != null ? new Integer(viewer.getId()) : null;
                if (num != null) {
                    throw new IllegalStateException("Couldn't load your AniList account");
                }
                intValue = num.intValue();
                c12136h.f51198r = 2;
                obj = c2379c1.m4517l(intValue, c12136h);
            }
        }
        c12136h = new C12136H(this, abstractC3097c);
        Object obj2 = c12136h.f51196p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12136h.f51198r;
        C2379c1 c2379c12 = this.f51588a;
        if (i8 != 0) {
        }
        Viewer viewer2 = (Viewer) obj2;
        if (viewer2 != null) {
        }
        if (num != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
    
        if (r10 == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19425c0(Collection collection, AbstractC3097c abstractC3097c) {
        C12179W0 c12179w0;
        int i8;
        int intValue;
        Object m13216H;
        Integer num;
        if (abstractC3097c instanceof C12179W0) {
            c12179w0 = (C12179W0) abstractC3097c;
            int i9 = c12179w0.f51390s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12179w0.f51390s = i9 - Integer.MIN_VALUE;
                Object obj = c12179w0.f51388q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12179w0.f51390s;
                C2379c1 c2379c1 = this.f51588a;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12438e c12438e = C12438e.f52436a;
                    String m19668c = C12438e.m19668c();
                    Integer m19676c = m19668c != null ? AbstractC12440f.m19676c(m19668c) : null;
                    if (m19676c != null) {
                        intValue = m19676c.intValue();
                        c12179w0.f51387p = null;
                        c12179w0.f51390s = 2;
                        m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2298W0(collection, c2379c1, intValue, null), c12179w0);
                        if (m13216H != enumC2975a) {
                            m13216H = c0900b;
                        }
                        return m13216H != enumC2975a ? enumC2975a : c0900b;
                    }
                    c12179w0.f51387p = collection;
                    c12179w0.f51390s = 1;
                    obj = c2379c1.m4518m(c12179w0);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return c0900b;
                    }
                    collection = c12179w0.f51387p;
                    AbstractC4759u.m7881Y(obj);
                }
                Viewer viewer = (Viewer) obj;
                num = viewer == null ? new Integer(viewer.getId()) : null;
                if (num != null) {
                    intValue = num.intValue();
                    c12179w0.f51387p = null;
                    c12179w0.f51390s = 2;
                    m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2298W0(collection, c2379c1, intValue, null), c12179w0);
                    if (m13216H != enumC2975a) {
                    }
                    if (m13216H != enumC2975a) {
                    }
                }
            }
        }
        c12179w0 = new C12179W0(this, abstractC3097c);
        Object obj2 = c12179w0.f51388q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12179w0.f51390s;
        C2379c1 c2379c12 = this.f51588a;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        Viewer viewer2 = (Viewer) obj2;
        if (viewer2 == null) {
        }
        if (num != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19426d(List list, boolean z8, AbstractC3097c abstractC3097c) {
        C12139I c12139i;
        int i8;
        C0911j c0911j;
        Object m857f;
        Iterator it;
        C1134c c1134c;
        C0911j c0911j2;
        List list2 = list;
        if (abstractC3097c instanceof C12139I) {
            c12139i = (C12139I) abstractC3097c;
            int i9 = c12139i.f51204s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12139i.f51204s = i9 - Integer.MIN_VALUE;
                C12139I c12139i2 = c12139i;
                Object obj = c12139i2.f51202q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12139i2.f51204s;
                InterfaceC2717d interfaceC2717d = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str = "schedule-counts:" + AbstractC1147p.m2299K0(list2) + ":" + AbstractC1147p.m2307S0(list2) + ":" + list2.size();
                    C11588d m16108K = AbstractC10108l.m16108K(AbstractC10108l.m16126e0(AiringDayCount.Companion.serializer()));
                    C12142J c12142j = new C12142J(this, list2, interfaceC2717d, 0);
                    c12139i2.f51201p = list2;
                    c12139i2.f51204s = 1;
                    c0911j = null;
                    m857f = this.f51596i.m857f(str, m16108K, 900000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z8, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12142j, c12139i2);
                    if (m857f == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = c12139i2.f51201p;
                    AbstractC4759u.m7881Y(obj);
                    m857f = obj;
                    c0911j = null;
                }
                List list3 = (List) m857f;
                C1123E m2338x1 = AbstractC1147p.m2338x1(list2);
                ArrayList arrayList = new ArrayList();
                it = m2338x1.iterator();
                while (true) {
                    c1134c = (C1134c) it;
                    if (((Iterator) c1134c.f3941o).hasNext()) {
                        return AbstractC1125G.m2232k0(arrayList);
                    }
                    C1122D c1122d = (C1122D) c1134c.next();
                    int i10 = c1122d.f3915a;
                    LocalDate localDate = (LocalDate) c1122d.f3916b;
                    AiringDayCount airingDayCount = (AiringDayCount) AbstractC1147p.m2302N0(i10, list3);
                    if (airingDayCount == null) {
                        c0911j2 = c0911j;
                    } else {
                        c0911j2 = new C0911j(localDate, new ScheduleDayCount(m19401s() ? airingDayCount.getNonAdult() : airingDayCount.getTotal(), airingDayCount.getTruncated()));
                    }
                    if (c0911j2 != null) {
                        arrayList.add(c0911j2);
                    }
                }
            }
        }
        c12139i = new C12139I(this, abstractC3097c);
        C12139I c12139i22 = c12139i;
        Object obj2 = c12139i22.f51202q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12139i22.f51204s;
        InterfaceC2717d interfaceC2717d2 = null;
        if (i8 != 0) {
        }
        List list32 = (List) m857f;
        C1123E m2338x12 = AbstractC1147p.m2338x1(list2);
        ArrayList arrayList2 = new ArrayList();
        it = m2338x12.iterator();
        while (true) {
            c1134c = (C1134c) it;
            if (((Iterator) c1134c.f3941o).hasNext()) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19427d0(String str, AbstractC3097c abstractC3097c) {
        C12181X0 c12181x0;
        Object obj;
        EnumC2975a enumC2975a;
        int i8;
        C12221l1 c12221l1;
        String str2;
        String str3;
        if (abstractC3097c instanceof C12181X0) {
            c12181x0 = (C12181X0) abstractC3097c;
            int i9 = c12181x0.f51404u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12181x0.f51404u = i9 - Integer.MIN_VALUE;
                obj = c12181x0.f51402s;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c12181x0.f51404u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    boolean m19401s = m19401s();
                    c12181x0.f51399p = str;
                    c12181x0.f51400q = this;
                    c12181x0.f51401r = str;
                    c12181x0.f51404u = 1;
                    Set set = C12234q.f51674g;
                    obj = this.f51597j.m19456e(str, m19401s, 8, c12181x0);
                    if (obj != enumC2975a) {
                        c12221l1 = this;
                        str2 = str;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = c12181x0.f51399p;
                    AbstractC4759u.m7881Y(obj);
                    List list = (List) obj;
                    if (AbstractC1957d.m4045F(str3)) {
                        List list2 = list;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (AbstractC1957d.m4043D(((C12173T1) it.next()).m19380a())) {
                                }
                            }
                        }
                        return AbstractC1147p.m2317c1(AbstractC4759u.m7871M(new C12173T1(-1000000000, "One Pace")), list2);
                    }
                    return list;
                }
                str = c12181x0.f51401r;
                c12221l1 = c12181x0.f51400q;
                str2 = c12181x0.f51399p;
                AbstractC4759u.m7881Y(obj);
                c12181x0.f51399p = str2;
                c12181x0.f51400q = null;
                c12181x0.f51401r = null;
                c12181x0.f51404u = 2;
                obj = c12221l1.m19443o0(str, (List) obj, c12181x0);
                if (obj != enumC2975a) {
                    str3 = str2;
                    List list3 = (List) obj;
                    if (AbstractC1957d.m4045F(str3)) {
                    }
                    return list3;
                }
                return enumC2975a;
            }
        }
        c12181x0 = new C12181X0(this, abstractC3097c);
        obj = c12181x0.f51402s;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c12181x0.f51404u;
        if (i8 != 0) {
        }
        c12181x0.f51399p = str2;
        c12181x0.f51400q = null;
        c12181x0.f51401r = null;
        c12181x0.f51404u = 2;
        obj = c12221l1.m19443o0(str, (List) obj, c12181x0);
        if (obj != enumC2975a) {
        }
        return enumC2975a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        if (r11 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0073, code lost:
    
        if (r11 == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19428e(int i8, boolean z8, Long l8, InterfaceC2717d interfaceC2717d) {
        C12154N c12154n;
        int i9;
        if (interfaceC2717d instanceof C12154N) {
            c12154n = (C12154N) interfaceC2717d;
            int i10 = c12154n.f51272u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12154n.f51272u = i10 - Integer.MIN_VALUE;
                Object obj = c12154n.f51270s;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c12154n.f51272u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (AbstractC1957d.m4043D(i8)) {
                        c12154n.f51272u = 1;
                        obj = this.f51590c.f8615H.m4749e(c12154n);
                    } else if (z8 || i8 <= 0) {
                        c12154n.f51272u = 4;
                        Object m19448w = m19448w(i8, z8, l8, c12154n);
                        if (m19448w != obj2) {
                            return m19448w;
                        }
                    } else {
                        c12154n.f51269r = l8;
                        c12154n.f51267p = i8;
                        c12154n.f51268q = z8;
                        c12154n.f51272u = 2;
                        obj = m19420Y(i8, c12154n);
                    }
                } else {
                    if (i9 == 1) {
                        AbstractC4759u.m7881Y(obj);
                        return (Media) obj;
                    }
                    if (i9 != 2) {
                        if (i9 == 3) {
                            AbstractC4759u.m7881Y(obj);
                            return obj;
                        }
                        if (i9 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    z8 = c12154n.f51268q;
                    i8 = c12154n.f51267p;
                    l8 = c12154n.f51269r;
                    AbstractC4759u.m7881Y(obj);
                    Media media = (Media) obj;
                    if (media != null) {
                        return media;
                    }
                    c12154n.f51269r = null;
                    c12154n.f51272u = 3;
                    Object m19448w2 = m19448w(i8, z8, l8, c12154n);
                    if (m19448w2 != obj2) {
                        return m19448w2;
                    }
                }
                return obj2;
            }
        }
        c12154n = new C12154N(this, interfaceC2717d);
        Object obj3 = c12154n.f51270s;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c12154n.f51272u;
        if (i9 != 0) {
        }
        return obj22;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009e, code lost:
    
        if (r11 == r0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ef, code lost:
    
        if (r11 == r0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0073, code lost:
    
        if (r11 == r0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d9, code lost:
    
        if (r11 == r0) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19429g(int i8, AbstractC3097c abstractC3097c) {
        C12157O c12157o;
        int i9;
        C12221l1 c12221l1;
        int i10;
        C12221l1 c12221l12;
        int intValue;
        Integer episodes;
        Integer idMal;
        if (abstractC3097c instanceof C12157O) {
            c12157o = (C12157O) abstractC3097c;
            int i11 = c12157o.f51281s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12157o.f51281s = i11 - Integer.MIN_VALUE;
                C12157O c12157o2 = c12157o;
                Object obj = c12157o2.f51279q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12157o2.f51281s;
                Integer num = null;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    EnumC12436d.f52427n.getClass();
                    EnumC12436d m19628b = C12387i.m19628b();
                    if (m19628b == null) {
                        AbstractC3656a.m6785J(EnumC3170a.f11433u0, new Object[0], null, null, null, 14);
                        throw null;
                    }
                    int ordinal = m19628b.ordinal();
                    if (ordinal == 0) {
                        c12221l1 = this;
                        i10 = i8;
                        c12157o2.f51278p = i10;
                        c12157o2.f51281s = 1;
                        obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2120J0(c12221l1.f51588a, i10, null), c12157o2);
                    } else {
                        if (ordinal != 1) {
                            throw new C0907f();
                        }
                        c12157o2.f51281s = 3;
                        c12221l12 = this;
                        obj = m19395f(c12221l12, i8, false, null, c12157o2, 6);
                    }
                    return enumC2975a;
                }
                if (i9 == 1) {
                    int i12 = c12157o2.f51278p;
                    AbstractC4759u.m7881Y(obj);
                    c12221l1 = this;
                    i10 = i12;
                    Integer num2 = (Integer) obj;
                    if (num2 != null) {
                        intValue = num2.intValue();
                        c12157o2.f51278p = intValue;
                        c12157o2.f51281s = 2;
                        obj = m19395f(c12221l1, i10, false, null, c12157o2, 6);
                    }
                    return null;
                }
                if (i9 == 2) {
                    intValue = c12157o2.f51278p;
                    AbstractC4759u.m7881Y(obj);
                    Media media = (Media) obj;
                    if (media != null && (episodes = media.getEpisodes()) != null && episodes.intValue() > 0) {
                        num = episodes;
                    }
                    return new C12189b(intValue, num);
                }
                if (i9 != 3) {
                    if (i9 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    C2002A8 c2002a8 = (C2002A8) obj;
                    C2293V8 m4155a = c2002a8.m4155a();
                    if (m4155a != null) {
                        return new C12189b(m4155a.m4434a(), c2002a8.m4156b());
                    }
                    return null;
                }
                AbstractC4759u.m7881Y(obj);
                c12221l12 = this;
                Media media2 = (Media) obj;
                if (media2 != null && (idMal = media2.getIdMal()) != null) {
                    if (idMal.intValue() <= 0) {
                        idMal = null;
                    }
                    if (idMal != null) {
                        int intValue2 = idMal.intValue();
                        c12157o2.f51281s = 4;
                        obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2072F8(c12221l12.f51593f, intValue2, null), c12157o2);
                    }
                }
                throw new IllegalStateException("This anime could not be matched to MyAnimeList");
            }
        }
        c12157o = new C12157O(this, abstractC3097c);
        C12157O c12157o22 = c12157o;
        Object obj2 = c12157o22.f51279q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12157o22.f51281s;
        Integer num3 = null;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|1|(2:3|(19:5|6|(1:(1:(10:10|11|12|13|14|(1:16)|17|(1:19)|20|(5:22|(4:25|(3:27|28|29)(1:31)|30|23)|32|33|34)(1:36))(2:40|41))(4:42|43|44|45))(2:100|(1:102)(4:103|104|105|(2:107|108)))|46|(1:48)(1:96)|49|50|(1:52)|53|(3:55|(1:57)|(1:(5:60|(4:63|(3:65|66|67)(1:69)|68|61)|70|71|72)(1:73)))|74|75|76|(1:78)(1:90)|79|80|81|82|(1:85)(8:84|13|14|(0)|17|(0)|20|(0)(0))))|109|6|(0)(0)|46|(0)(0)|49|50|(0)|53|(0)|74|75|76|(0)(0)|79|80|81|82|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x011f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0120, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0122, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0123, code lost:
    
        r4 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0078 A[Catch: all -> 0x0082, TRY_LEAVE, TryCatch #1 {all -> 0x0082, blocks: (B:46:0x0074, B:48:0x0078, B:105:0x0063), top: B:104:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x007b  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19430h(int i8, AbstractC3097c abstractC3097c) {
        C12160P c12160p;
        Object obj;
        EnumC2975a enumC2975a;
        int i9;
        boolean m19401s;
        Throwable th;
        Object m7903z;
        boolean z8;
        List list;
        int i10;
        Object m7903z2;
        Throwable m1988a;
        int i11 = i8;
        if (abstractC3097c instanceof C12160P) {
            c12160p = (C12160P) abstractC3097c;
            int i12 = c12160p.f51295t;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c12160p.f51295t = i12 - Integer.MIN_VALUE;
                obj = c12160p.f51293r;
                enumC2975a = EnumC2975a.f10724m;
                i9 = c12160p.f51295t;
                Object obj2 = C1157z.f3959m;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (i11 < 0) {
                        return obj2;
                    }
                    m19401s = m19401s();
                    try {
                        C2211P7 c2211p7 = this.f51594g;
                        c12160p.f51291p = i11;
                        c12160p.f51292q = m19401s;
                        c12160p.f51295t = 1;
                        obj = c2211p7.m4373a(i11, c12160p);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        m7903z = AbstractC4759u.m7903z(th);
                        boolean z9 = m19401s;
                        int i13 = i11;
                        z8 = z9;
                        if (m7903z instanceof C0913l) {
                        }
                        list = (List) m7903z;
                        if (list != null) {
                        }
                        C0358t c0358t = this.f51596i;
                        if (!z8) {
                        }
                        String str = "recommendations:v1:" + i13 + ":" + (!z8 ? "sfw" : "all");
                        C11588d m16108K = AbstractC10108l.m16108K(Media.Companion.serializer());
                        C11553f c11553f = new C11553f(17);
                        C12163Q c12163q = new C12163Q(this, i13, z8, null);
                        c12160p.f51291p = i13;
                        c12160p.f51292q = z8;
                        c12160p.f51295t = 2;
                        C12160P c12160p2 = c12160p;
                        int i14 = i13;
                        obj = c0358t.m857f(str, m16108K, 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : c11553f, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12163q, c12160p2);
                        if (obj != enumC2975a) {
                        }
                    }
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z8 = c12160p.f51292q;
                        i10 = c12160p.f51291p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            m7903z2 = (List) obj;
                        } catch (Throwable th3) {
                            th = th3;
                            m7903z2 = AbstractC4759u.m7903z(th);
                            m1988a = C0914m.m1988a(m7903z2);
                            if (m1988a != null) {
                            }
                            if (!(m7903z2 instanceof C0913l)) {
                            }
                            C1157z c1157z = (List) obj2;
                            if (z8) {
                            }
                        }
                        m1988a = C0914m.m1988a(m7903z2);
                        if (m1988a != null) {
                            AbstractC1302e.m2715Y(m1988a);
                            AbstractC10303E.m16440D("Recommendations failed id=", i10, C3057n0.f11008a, m1988a);
                        }
                        if (!(m7903z2 instanceof C0913l)) {
                            obj2 = m7903z2;
                        }
                        C1157z c1157z2 = (List) obj2;
                        if (z8) {
                            return c1157z2;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : c1157z2) {
                            if (!((Media) obj3).isAdult()) {
                                arrayList.add(obj3);
                            }
                        }
                        return arrayList;
                    }
                    boolean z10 = c12160p.f51292q;
                    int i15 = c12160p.f51291p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        m19401s = z10;
                        i11 = i15;
                    } catch (Throwable th4) {
                        th = th4;
                        m19401s = z10;
                        i11 = i15;
                        m7903z = AbstractC4759u.m7903z(th);
                        boolean z92 = m19401s;
                        int i132 = i11;
                        z8 = z92;
                        if (m7903z instanceof C0913l) {
                        }
                        list = (List) m7903z;
                        if (list != null) {
                        }
                        C0358t c0358t2 = this.f51596i;
                        if (!z8) {
                        }
                        String str2 = "recommendations:v1:" + i132 + ":" + (!z8 ? "sfw" : "all");
                        C11588d m16108K2 = AbstractC10108l.m16108K(Media.Companion.serializer());
                        C11553f c11553f2 = new C11553f(17);
                        C12163Q c12163q2 = new C12163Q(this, i132, z8, null);
                        c12160p.f51291p = i132;
                        c12160p.f51292q = z8;
                        c12160p.f51295t = 2;
                        C12160P c12160p22 = c12160p;
                        int i142 = i132;
                        obj = c0358t2.m857f(str2, m16108K2, 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : c11553f2, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12163q2, c12160p22);
                        if (obj != enumC2975a) {
                        }
                    }
                }
                C2252S7 c2252s7 = (C2252S7) obj;
                m7903z = c2252s7 == null ? c2252s7.f8177q : null;
                boolean z922 = m19401s;
                int i1322 = i11;
                z8 = z922;
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                list = (List) m7903z;
                if (list != null) {
                    if (list.isEmpty()) {
                        list = null;
                    }
                    if (list != null) {
                        if (!z8) {
                            return list;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj4 : list) {
                            if (!((Media) obj4).isAdult()) {
                                arrayList2.add(obj4);
                            }
                        }
                        return arrayList2;
                    }
                }
                C0358t c0358t22 = this.f51596i;
                String str22 = "recommendations:v1:" + i1322 + ":" + (!z8 ? "sfw" : "all");
                C11588d m16108K22 = AbstractC10108l.m16108K(Media.Companion.serializer());
                C11553f c11553f22 = new C11553f(17);
                C12163Q c12163q22 = new C12163Q(this, i1322, z8, null);
                c12160p.f51291p = i1322;
                c12160p.f51292q = z8;
                c12160p.f51295t = 2;
                C12160P c12160p222 = c12160p;
                int i1422 = i1322;
                obj = c0358t22.m857f(str22, m16108K22, 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : c11553f22, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12163q22, c12160p222);
                if (obj != enumC2975a) {
                    return enumC2975a;
                }
                i10 = i1422;
                m7903z2 = (List) obj;
                m1988a = C0914m.m1988a(m7903z2);
                if (m1988a != null) {
                }
                if (!(m7903z2 instanceof C0913l)) {
                }
                C1157z c1157z22 = (List) obj2;
                if (z8) {
                }
            }
        }
        c12160p = new C12160P(this, abstractC3097c);
        obj = c12160p.f51293r;
        enumC2975a = EnumC2975a.f10724m;
        i9 = c12160p.f51295t;
        Object obj22 = C1157z.f3959m;
        if (i9 != 0) {
        }
        C2252S7 c2252s72 = (C2252S7) obj;
        if (c2252s72 == null) {
        }
        boolean z9222 = m19401s;
        int i13222 = i11;
        z8 = z9222;
        if (m7903z instanceof C0913l) {
        }
        list = (List) m7903z;
        if (list != null) {
        }
        C0358t c0358t222 = this.f51596i;
        if (!z8) {
        }
        String str222 = "recommendations:v1:" + i13222 + ":" + (!z8 ? "sfw" : "all");
        C11588d m16108K222 = AbstractC10108l.m16108K(Media.Companion.serializer());
        C11553f c11553f222 = new C11553f(17);
        C12163Q c12163q222 = new C12163Q(this, i13222, z8, null);
        c12160p.f51291p = i13222;
        c12160p.f51292q = z8;
        c12160p.f51295t = 2;
        C12160P c12160p2222 = c12160p;
        int i14222 = i13222;
        obj = c0358t222.m857f(str222, m16108K222, 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : c11553f222, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12163q222, c12160p2222);
        if (obj != enumC2975a) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x023c, code lost:
    
        if (r0 == r3) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r20v0, types: [y4.l1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x023c -> B:14:0x023f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x010c -> B:49:0x0110). Please report as a decompilation issue!!! */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m19431h0(LocalDate localDate, int i8, boolean z8, AbstractC3097c abstractC3097c) {
        C12188a1 c12188a1;
        int i9;
        Iterator it;
        List list;
        LinkedHashMap linkedHashMap;
        boolean z9;
        List list2;
        Collection arrayList;
        Iterator it2;
        boolean z10;
        List list3;
        if (abstractC3097c instanceof C12188a1) {
            c12188a1 = (C12188a1) abstractC3097c;
            int i10 = c12188a1.f51442x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12188a1.f51442x = i10 - Integer.MIN_VALUE;
                Object obj = c12188a1.f51440v;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12188a1.f51442x;
                C1157z c1157z = C1157z.f3959m;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, i8);
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
                    C6433e it3 = m6345m0.iterator();
                    while (it3.f25940o) {
                        arrayList2.add(localDate.plusDays(it3.mo2221a()));
                    }
                    if (arrayList2.isEmpty()) {
                        return c1157z;
                    }
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                    int size = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = arrayList2.get(i11);
                        i11++;
                        arrayList3.add(YearMonth.from((TemporalAccessor) obj2));
                    }
                    List m2295G0 = AbstractC1147p.m2295G0(arrayList3);
                    int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m2295G0, 10));
                    if (m2224c0 < 16) {
                        m2224c0 = 16;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
                    it = m2295G0.iterator();
                    list = arrayList2;
                    linkedHashMap = linkedHashMap2;
                    z9 = z8;
                    if (it.hasNext()) {
                    }
                } else if (i9 == 1) {
                    boolean z11 = c12188a1.f51434p;
                    Object next = c12188a1.f51439u;
                    ?? r11 = (Map) c12188a1.f51438t;
                    it = c12188a1.f51437s;
                    LinkedHashMap linkedHashMap3 = (LinkedHashMap) c12188a1.f51436r;
                    list = c12188a1.f51435q;
                    AbstractC4759u.m7881Y(obj);
                    LinkedHashMap linkedHashMap4 = r11;
                    linkedHashMap4.put(next, (List) obj);
                    z9 = z11;
                    linkedHashMap = linkedHashMap3;
                    if (it.hasNext()) {
                        next = it.next();
                        LocalDate atDay = ((YearMonth) next).atDay(1);
                        AbstractC5444k.m9027g(atDay, "atDay(...)");
                        c12188a1.f51435q = list;
                        c12188a1.f51436r = linkedHashMap;
                        c12188a1.f51437s = it;
                        c12188a1.f51438t = linkedHashMap;
                        c12188a1.f51439u = next;
                        c12188a1.f51434p = z9;
                        c12188a1.f51442x = 1;
                        Object m19410K = m19410K(atDay, z9, c12188a1);
                        if (m19410K != enumC2975a) {
                            z11 = z9;
                            obj = m19410K;
                            linkedHashMap3 = linkedHashMap;
                            linkedHashMap4 = linkedHashMap;
                            linkedHashMap4.put(next, (List) obj);
                            z9 = z11;
                            linkedHashMap = linkedHashMap3;
                            if (it.hasNext()) {
                                Object m2299K0 = AbstractC1147p.m2299K0(list);
                                AbstractC5444k.m9027g(m2299K0, "first(...)");
                                long m11009a = m19398l((LocalDate) m2299K0).m11009a();
                                Object m2307S0 = AbstractC1147p.m2307S0(list);
                                AbstractC5444k.m9027g(m2307S0, "last(...)");
                                long m11010h = m19398l((LocalDate) m2307S0).m11010h();
                                ArrayList m2355r0 = AbstractC1149r.m2355r0(AbstractC1147p.m2297I0(linkedHashMap.values()));
                                ArrayList arrayList4 = new ArrayList();
                                int size2 = m2355r0.size();
                                int i12 = 0;
                                while (i12 < size2) {
                                    Object obj3 = m2355r0.get(i12);
                                    i12++;
                                    long m4870b = ((C2623t7) obj3).m4870b();
                                    if (m11009a <= m4870b && m4870b <= m11010h) {
                                        arrayList4.add(obj3);
                                    }
                                }
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList5 = new ArrayList();
                                int size3 = arrayList4.size();
                                int i13 = 0;
                                while (i13 < size3) {
                                    Object obj4 = arrayList4.get(i13);
                                    i13++;
                                    C2623t7 c2623t7 = (C2623t7) obj4;
                                    if (hashSet.add(new C0911j(new Integer(c2623t7.m4872d()), new Integer(c2623t7.m4871c())))) {
                                        arrayList5.add(obj4);
                                    }
                                }
                                ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
                                int size4 = arrayList5.size();
                                int i14 = 0;
                                while (i14 < size4) {
                                    Object obj5 = arrayList5.get(i14);
                                    i14++;
                                    arrayList6.add(AbstractC4802a.m7927I((C2623t7) obj5));
                                }
                                LocalDate plusDays = LocalDate.now().plusDays(1L);
                                ArrayList arrayList7 = new ArrayList();
                                for (Object obj6 : list) {
                                    LocalDate localDate2 = (LocalDate) obj6;
                                    if (linkedHashMap.get(YearMonth.from(localDate2)) == null && localDate2.compareTo((ChronoLocalDate) plusDays) <= 0) {
                                        arrayList7.add(obj6);
                                    }
                                }
                                list2 = arrayList6;
                                arrayList = new ArrayList();
                                it2 = arrayList7.iterator();
                                z10 = z9;
                                if (it2.hasNext()) {
                                }
                            }
                        }
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = c12188a1.f51434p;
                    LocalDate localDate3 = (LocalDate) c12188a1.f51438t;
                    it2 = c12188a1.f51437s;
                    arrayList = (Collection) c12188a1.f51436r;
                    list2 = c12188a1.f51435q;
                    try {
                        try {
                            AbstractC4759u.m7881Y(obj);
                        } catch (CancellationException e3) {
                            throw e3;
                        }
                    } catch (Exception e8) {
                        C3057n0.f11008a.m5419t("Upcoming airings unavailable for " + localDate3, e8);
                        list3 = c1157z;
                    }
                    try {
                    } catch (Exception e9) {
                        C3057n0.f11008a.m5419t("Upcoming airings unavailable for " + localDate3, e9);
                        list3 = c1157z;
                    }
                    list3 = (List) obj;
                    AbstractC1154w.m2361v0(arrayList, list3);
                    if (it2.hasNext()) {
                        ArrayList m2317c1 = AbstractC1147p.m2317c1(list2, (List) arrayList);
                        if (!m19401s()) {
                            return m2317c1;
                        }
                        ArrayList arrayList8 = new ArrayList();
                        int size5 = m2317c1.size();
                        int i15 = 0;
                        while (i15 < size5) {
                            Object obj7 = m2317c1.get(i15);
                            i15++;
                            Media media = ((AiringSchedule) obj7).getMedia();
                            if (media != null && media.isAdult()) {
                            }
                            arrayList8.add(obj7);
                        }
                        return arrayList8;
                    }
                    localDate3 = (LocalDate) it2.next();
                    AbstractC5444k.m9025e(localDate3);
                    c12188a1.f51435q = list2;
                    c12188a1.f51436r = arrayList;
                    c12188a1.f51437s = it2;
                    c12188a1.f51438t = localDate3;
                    c12188a1.f51439u = null;
                    c12188a1.f51434p = z10;
                    c12188a1.f51442x = 2;
                    obj = m19414R(localDate3, z10, c12188a1);
                }
            }
        }
        c12188a1 = new C12188a1(this, abstractC3097c);
        Object obj8 = c12188a1.f51440v;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12188a1.f51442x;
        C1157z c1157z2 = C1157z.f3959m;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(1:71)|72|73|74|75|(11:77|56|57|58|(0)|61|62|(0)|65|66|(0)(0))|46) */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01bb, code lost:
    
        if (r0 == r7) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01d2, code lost:
    
        if (r0 == r7) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0105, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0106, code lost:
    
        r6 = r19;
        r2 = r5;
        r3 = r15;
        r4 = r16;
        r5 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0113, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x021e A[LOOP:1: B:32:0x0218->B:34:0x021e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0252 A[LOOP:2: B:40:0x024c->B:42:0x0252, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x027b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x027c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x00ce -> B:55:0x00cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x00f3 -> B:49:0x00fb). Please report as a decompilation issue!!! */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19432i(Media media, AbstractC3097c abstractC3097c) {
        C12168S c12168s;
        int i8;
        KSerializer m16108K;
        Media media2;
        List list;
        Iterator it;
        KSerializer kSerializer;
        ArrayList arrayList;
        C12168S c12168s2;
        Media media3;
        Object m7903z;
        Media media4;
        List list2;
        Iterator it2;
        int m2224c0;
        Iterator it3;
        if (abstractC3097c instanceof C12168S) {
            c12168s = (C12168S) abstractC3097c;
            int i9 = c12168s.f51338v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12168s.f51338v = i9 - Integer.MIN_VALUE;
                Object obj = c12168s.f51336t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12168s.f51338v;
                C0358t c0358t = this.f51596i;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    m16108K = AbstractC10108l.m16108K(C11561E.f49173a);
                    String m16467u = AbstractC10303E.m16467u(media.getId(), "series:v1:");
                    c12168s.f51332p = media;
                    c12168s.f51333q = m16108K;
                    c12168s.f51338v = 1;
                    obj = c0358t.m856e(m16467u, m16108K, c12168s);
                    if (obj != enumC2975a) {
                        media2 = media;
                    }
                }
                if (i8 == 1) {
                    m16108K = c12168s.f51333q;
                    media2 = (Media) c12168s.f51332p;
                    AbstractC4759u.m7881Y(obj);
                } else if (i8 == 2) {
                    Iterator it4 = c12168s.f51335s;
                    Collection collection = c12168s.f51334r;
                    KSerializer kSerializer2 = c12168s.f51333q;
                    Media media5 = (Media) c12168s.f51332p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        collection = collection;
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    m7903z = (Media) obj;
                    it = it4;
                    arrayList = collection;
                    kSerializer = kSerializer2;
                    C12168S c12168s3 = c12168s;
                    Media media6 = media5;
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    media3 = (Media) m7903z;
                    Media media7 = media6;
                    c12168s2 = c12168s3;
                    ArrayList arrayList2 = arrayList;
                    if (media3 != null) {
                        arrayList2.add(media3);
                    }
                    media3 = media7;
                    arrayList = arrayList2;
                    if (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        if (intValue != media3.getId()) {
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                                media4 = media3;
                            }
                            c12168s2.f51332p = media3;
                            c12168s2.f51333q = kSerializer;
                            c12168s2.f51334r = arrayList;
                            c12168s2.f51335s = it;
                            c12168s2.f51338v = 2;
                            media4 = media3;
                            obj = m19395f(this, intValue, false, null, c12168s2, 6);
                            if (obj != enumC2975a) {
                                media5 = media4;
                                c12168s = c12168s2;
                                it4 = it;
                                collection = arrayList;
                                kSerializer2 = kSerializer;
                                m7903z = (Media) obj;
                                it = it4;
                                arrayList = collection;
                                kSerializer = kSerializer2;
                                C12168S c12168s32 = c12168s;
                                Media media62 = media5;
                                if (m7903z instanceof C0913l) {
                                }
                                media3 = (Media) m7903z;
                                Media media72 = media62;
                                c12168s2 = c12168s32;
                                ArrayList arrayList22 = arrayList;
                                if (media3 != null) {
                                }
                                media3 = media72;
                                arrayList = arrayList22;
                                if (it.hasNext()) {
                                }
                            }
                        }
                        media72 = media3;
                        ArrayList arrayList222 = arrayList;
                        if (media3 != null) {
                        }
                        media3 = media72;
                        arrayList = arrayList222;
                        if (it.hasNext()) {
                        }
                    } else {
                        Media media8 = media3;
                        ArrayList arrayList3 = arrayList;
                        ArrayList arrayList4 = arrayList3;
                        if (!arrayList4.isEmpty()) {
                            ArrayList arrayList5 = arrayList3;
                            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                                Iterator it5 = arrayList5.iterator();
                                while (it5.hasNext()) {
                                    if (((Media) it5.next()).getId() == media8.getId()) {
                                        break;
                                    }
                                }
                            }
                            arrayList3 = AbstractC1147p.m2318d1(arrayList4, media8);
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj2 : arrayList3) {
                                if (AbstractC10303E.m16444H(((Media) obj2).getId(), hashSet)) {
                                    arrayList6.add(obj2);
                                }
                            }
                            return AbstractC1147p.m2324j1(arrayList6, AbstractC12248u1.f51755d);
                        }
                        media2 = media8;
                        c12168s = c12168s2;
                        m16108K = kSerializer;
                        c12168s.f51332p = media2;
                        c12168s.f51333q = m16108K;
                        c12168s.f51334r = null;
                        c12168s.f51335s = null;
                        c12168s.f51338v = 3;
                        obj = AbstractC7635F.m13230k(new C12185Z0(null, media2, this), c12168s);
                    }
                } else {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            if (i8 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            List list3 = (List) c12168s.f51332p;
                            AbstractC4759u.m7881Y(obj);
                            return list3;
                        }
                        m16108K = (KSerializer) c12168s.f51332p;
                        AbstractC4759u.m7881Y(obj);
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj3 : (Iterable) obj) {
                            if (AbstractC10303E.m16444H(((Media) obj3).getId(), hashSet2)) {
                                arrayList7.add(obj3);
                            }
                        }
                        list2 = arrayList7;
                        C11846c c11846c = AbstractC11847d.f50142d;
                        KSerializer kSerializer3 = m16108K;
                        List list4 = list2;
                        ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
                        it2 = list4.iterator();
                        while (it2.hasNext()) {
                            arrayList8.add(new Integer(((Media) it2.next()).getId()));
                        }
                        String m19039c = c11846c.m19039c(kSerializer3, arrayList8);
                        m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list4, 10));
                        if (m2224c0 < 16) {
                            m2224c0 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                        it3 = list4.iterator();
                        while (it3.hasNext()) {
                            linkedHashMap.put("series:v1:" + ((Media) it3.next()).getId(), m19039c);
                        }
                        c12168s.f51332p = list2;
                        c12168s.f51333q = null;
                        c12168s.f51338v = 5;
                        return c0358t.m859i(linkedHashMap, 86400000L, c12168s) != enumC2975a ? enumC2975a : list2;
                    }
                    m16108K = c12168s.f51333q;
                    media2 = (Media) c12168s.f51332p;
                    AbstractC4759u.m7881Y(obj);
                    list2 = (List) obj;
                    if (list2 == null) {
                        c12168s.f51332p = m16108K;
                        c12168s.f51333q = null;
                        c12168s.f51338v = 4;
                        obj = AbstractC7635F.m13230k(new C12203f1(null, media2, this), c12168s);
                    }
                    C11846c c11846c2 = AbstractC11847d.f50142d;
                    KSerializer kSerializer32 = m16108K;
                    List list42 = list2;
                    ArrayList arrayList82 = new ArrayList(AbstractC1149r.m2354q0(list42, 10));
                    it2 = list42.iterator();
                    while (it2.hasNext()) {
                    }
                    String m19039c2 = c11846c2.m19039c(kSerializer32, arrayList82);
                    m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list42, 10));
                    if (m2224c0 < 16) {
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
                    it3 = list42.iterator();
                    while (it3.hasNext()) {
                    }
                    c12168s.f51332p = list2;
                    c12168s.f51333q = null;
                    c12168s.f51338v = 5;
                    if (c0358t.m859i(linkedHashMap2, 86400000L, c12168s) != enumC2975a) {
                    }
                }
                list = (List) obj;
                if (list != null) {
                    ArrayList arrayList9 = new ArrayList();
                    it = list.iterator();
                    kSerializer = m16108K;
                    arrayList = arrayList9;
                    c12168s2 = c12168s;
                    media3 = media2;
                    if (it.hasNext()) {
                    }
                }
                c12168s.f51332p = media2;
                c12168s.f51333q = m16108K;
                c12168s.f51334r = null;
                c12168s.f51335s = null;
                c12168s.f51338v = 3;
                obj = AbstractC7635F.m13230k(new C12185Z0(null, media2, this), c12168s);
            }
        }
        c12168s = new C12168S(this, abstractC3097c);
        Object obj4 = c12168s.f51336t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12168s.f51338v;
        C0358t c0358t2 = this.f51596i;
        if (i8 != 0) {
        }
        list = (List) obj4;
        if (list != null) {
        }
        c12168s.f51332p = media2;
        c12168s.f51333q = m16108K;
        c12168s.f51334r = null;
        c12168s.f51335s = null;
        c12168s.f51338v = 3;
        obj4 = AbstractC7635F.m13230k(new C12185Z0(null, media2, this), c12168s);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19433i0(int i8, int i9, AbstractC3097c abstractC3097c) {
        C12191b1 c12191b1;
        int i10;
        EnumC12436d enumC12436d;
        Object obj;
        int i11;
        EnumC12436d enumC12436d2;
        int i12;
        int i13;
        Media media;
        Integer idMal;
        Integer num;
        int i14 = i8;
        int i15 = i9;
        if (abstractC3097c instanceof C12191b1) {
            c12191b1 = (C12191b1) abstractC3097c;
            int i16 = c12191b1.f51454u;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                c12191b1.f51454u = i16 - Integer.MIN_VALUE;
                C12191b1 c12191b12 = c12191b1;
                Object obj2 = c12191b12.f51452s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c12191b12.f51454u;
                C0900B c0900b = C0900B.f3255a;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (i15 < 0 || i15 >= 11) {
                        throw new IllegalArgumentException(AbstractC10303E.m16467u(i15, "Unsupported anime list score: ").toString());
                    }
                    EnumC12436d.f52427n.getClass();
                    EnumC12436d m19628b = C12387i.m19628b();
                    if (m19628b == null) {
                        AbstractC3656a.m6785J(EnumC3170a.f11433u0, new Object[0], null, null, null, 14);
                        throw null;
                    }
                    int ordinal = m19628b.ordinal();
                    if (ordinal == 0) {
                        c12191b12.f51451r = m19628b;
                        c12191b12.f51449p = i14;
                        c12191b12.f51450q = i15;
                        c12191b12.f51454u = 1;
                        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2311X0(this.f51588a, i15, i14, null), c12191b12);
                        if (m13216H != enumC2975a) {
                            m13216H = c0900b;
                        }
                        if (m13216H != enumC2975a) {
                            enumC12436d = m19628b;
                            i12 = i14;
                            i13 = i15;
                            C3057n0.f11008a.m5415e(enumC12436d.f52431m + " score set id=" + i12 + " score=" + i13);
                            return c0900b;
                        }
                    } else {
                        if (ordinal != 1) {
                            throw new C0907f();
                        }
                        c12191b12.f51451r = m19628b;
                        c12191b12.f51449p = i14;
                        c12191b12.f51450q = i15;
                        c12191b12.f51454u = 2;
                        Object m19395f = m19395f(this, i14, false, null, c12191b12, 6);
                        if (m19395f != enumC2975a) {
                            obj = m19395f;
                            i11 = i15;
                            enumC12436d2 = m19628b;
                            media = (Media) obj;
                            if (media != null) {
                                if (idMal.intValue() > 0) {
                                }
                                if (num != null) {
                                }
                            }
                            throw new IllegalStateException("This anime could not be matched to MyAnimeList");
                        }
                    }
                    return enumC2975a;
                }
                if (i10 == 1) {
                    int i17 = c12191b12.f51450q;
                    int i18 = c12191b12.f51449p;
                    enumC12436d = c12191b12.f51451r;
                    AbstractC4759u.m7881Y(obj2);
                    i15 = i17;
                    i14 = i18;
                    i12 = i14;
                    i13 = i15;
                    C3057n0.f11008a.m5415e(enumC12436d.f52431m + " score set id=" + i12 + " score=" + i13);
                    return c0900b;
                }
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i13 = c12191b12.f51450q;
                    i12 = c12191b12.f51449p;
                    enumC12436d = c12191b12.f51451r;
                    AbstractC4759u.m7881Y(obj2);
                    C3057n0.f11008a.m5415e(enumC12436d.f52431m + " score set id=" + i12 + " score=" + i13);
                    return c0900b;
                }
                int i19 = c12191b12.f51450q;
                int i20 = c12191b12.f51449p;
                enumC12436d2 = c12191b12.f51451r;
                AbstractC4759u.m7881Y(obj2);
                i11 = i19;
                i14 = i20;
                obj = obj2;
                media = (Media) obj;
                if (media != null && (idMal = media.getIdMal()) != null) {
                    num = idMal.intValue() > 0 ? idMal : null;
                    if (num != null) {
                        int intValue = num.intValue();
                        Integer num2 = new Integer(i11);
                        c12191b12.f51451r = enumC12436d2;
                        c12191b12.f51449p = i14;
                        c12191b12.f51450q = i11;
                        c12191b12.f51454u = 3;
                        EnumC12436d enumC12436d3 = enumC12436d2;
                        if (C6507p.m11369w(this.f51593f, intValue, null, null, null, null, num2, null, false, c12191b12, 222) != enumC2975a) {
                            enumC12436d = enumC12436d3;
                            i12 = i14;
                            i13 = i11;
                            C3057n0.f11008a.m5415e(enumC12436d.f52431m + " score set id=" + i12 + " score=" + i13);
                            return c0900b;
                        }
                        return enumC2975a;
                    }
                }
                throw new IllegalStateException("This anime could not be matched to MyAnimeList");
            }
        }
        c12191b1 = new C12191b1(this, abstractC3097c);
        C12191b1 c12191b122 = c12191b1;
        Object obj22 = c12191b122.f51452s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c12191b122.f51454u;
        C0900B c0900b2 = C0900B.f3255a;
        if (i10 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0184 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19434j(int i8, AbstractC3097c abstractC3097c) {
        C12171T c12171t;
        int i9;
        int i10;
        Object obj;
        boolean z8;
        boolean m19401s;
        List m19479g;
        EnumC2975a enumC2975a;
        C12221l1 c12221l1;
        Object m857f;
        int i11;
        C12221l1 c12221l12;
        if (abstractC3097c instanceof C12171T) {
            c12171t = (C12171T) abstractC3097c;
            int i12 = c12171t.f51352t;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c12171t.f51352t = i12 - Integer.MIN_VALUE;
                C12171T c12171t2 = c12171t;
                Object obj2 = c12171t2.f51350r;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i9 = c12171t2.f51352t;
                int i13 = 2;
                List list = null;
                boolean z9 = false;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (AbstractC1957d.m4043D(i8)) {
                        c12171t2.f51352t = 1;
                        Object m4747b = this.f51590c.f8615H.m4747b(c12171t2);
                        if (m4747b != enumC2975a2) {
                            return m4747b;
                        }
                    } else {
                        try {
                            c12171t2.f51348p = i8;
                            c12171t2.f51352t = 2;
                            try {
                                obj2 = m19395f(this, i8, false, null, c12171t2, 6);
                                if (obj2 != enumC2975a2) {
                                    i10 = i8;
                                }
                            } catch (Throwable th) {
                                th = th;
                                c12171t2 = c12171t2;
                                i10 = i8;
                                obj = AbstractC4759u.m7903z(th);
                                z8 = obj instanceof C0913l;
                                Object obj3 = obj;
                                if (z8) {
                                }
                                Media media = (Media) obj3;
                                C12263z1 c12263z1 = C12263z1.f51811a;
                                m19401s = m19401s();
                                List list2 = C12263z1.f51815e;
                                if (m19401s) {
                                }
                                m19479g = C12263z1.m19479g(media == null ? media.getCountryOfOrigin() : null, C12263z1.m19475c(list2, (Set) ((C9528m0) C2880c2.f10225c2.f40064m).getValue()));
                                if (!m19479g.isEmpty()) {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    return enumC2975a2;
                }
                if (i9 == 1) {
                    AbstractC4759u.m7881Y(obj2);
                    return obj2;
                }
                if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj2);
                        return obj2;
                    }
                    int i14 = c12171t2.f51348p;
                    c12221l12 = c12171t2.f51349q;
                    AbstractC4759u.m7881Y(obj2);
                    i11 = i14;
                    enumC2975a = enumC2975a2;
                    c12221l1 = null;
                    c12171t2.f51349q = c12221l1;
                    c12171t2.f51352t = 4;
                    Object m19437k0 = c12221l12.m19437k0((EpisodesResult) obj2, i11, c12171t2);
                    return m19437k0 != enumC2975a ? enumC2975a : m19437k0;
                }
                i10 = c12171t2.f51348p;
                try {
                    AbstractC4759u.m7881Y(obj2);
                } catch (Throwable th3) {
                    th = th3;
                    obj = AbstractC4759u.m7903z(th);
                    z8 = obj instanceof C0913l;
                    Object obj32 = obj;
                    if (z8) {
                    }
                    Media media2 = (Media) obj32;
                    C12263z1 c12263z12 = C12263z1.f51811a;
                    m19401s = m19401s();
                    List list22 = C12263z1.f51815e;
                    if (m19401s) {
                    }
                    m19479g = C12263z1.m19479g(media2 == null ? media2.getCountryOfOrigin() : null, C12263z1.m19475c(list22, (Set) ((C9528m0) C2880c2.f10225c2.f40064m).getValue()));
                    if (!m19479g.isEmpty()) {
                    }
                }
                obj = (Media) obj2;
                z8 = obj instanceof C0913l;
                Object obj322 = obj;
                if (z8) {
                    obj322 = null;
                }
                Media media22 = (Media) obj322;
                C12263z1 c12263z122 = C12263z1.f51811a;
                m19401s = m19401s();
                List list222 = C12263z1.f51815e;
                if (m19401s) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list222) {
                        if (!C12263z1.m19476d((String) obj4)) {
                            arrayList.add(obj4);
                        }
                    }
                    list222 = arrayList;
                }
                m19479g = C12263z1.m19479g(media22 == null ? media22.getCountryOfOrigin() : null, C12263z1.m19475c(list222, (Set) ((C9528m0) C2880c2.f10225c2.f40064m).getValue()));
                if (!m19479g.isEmpty()) {
                    return new EpisodesResult(C1157z.f3959m, list, i13, z9 ? 1 : 0);
                }
                int size = m19479g.size();
                String str = "episodes:v5:anivexa:" + AbstractC3487a.m6337i0(AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(m19479g), ",", null, null, 0, null, null, 62).hashCode(), 36) + ":" + i10;
                KSerializer serializer = EpisodesResult.Companion.serializer();
                C0800C c0800c = new C0800C(size, 8);
                C11826u c11826u = new C11826u(10);
                C12174U c12174u = new C12174U(this, i10, media22, m19479g, false, null);
                c12171t2.f51349q = this;
                c12171t2.f51348p = i10;
                c12171t2.f51352t = 3;
                enumC2975a = enumC2975a2;
                int i15 = i10;
                c12221l1 = null;
                m857f = this.f51596i.m857f(str, serializer, 7200000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : c0800c, (r29 & 64) != 0 ? null : c11826u, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12174u, c12171t2);
                if (m857f == enumC2975a) {
                    return enumC2975a;
                }
                i11 = i15;
                obj2 = m857f;
                c12221l12 = this;
                c12171t2.f51349q = c12221l1;
                c12171t2.f51352t = 4;
                Object m19437k02 = c12221l12.m19437k0((EpisodesResult) obj2, i11, c12171t2);
                if (m19437k02 != enumC2975a) {
                }
            }
        }
        c12171t = new C12171T(this, abstractC3097c);
        C12171T c12171t22 = c12171t;
        Object obj22 = c12171t22.f51350r;
        EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
        i9 = c12171t22.f51352t;
        int i132 = 2;
        List list3 = null;
        boolean z92 = false;
        if (i9 != 0) {
        }
        obj = (Media) obj22;
        z8 = obj instanceof C0913l;
        Object obj3222 = obj;
        if (z8) {
        }
        Media media222 = (Media) obj3222;
        C12263z1 c12263z1222 = C12263z1.f51811a;
        m19401s = m19401s();
        List list2222 = C12263z1.f51815e;
        if (m19401s) {
        }
        m19479g = C12263z1.m19479g(media222 == null ? media222.getCountryOfOrigin() : null, C12263z1.m19475c(list2222, (Set) ((C9528m0) C2880c2.f10225c2.f40064m).getValue()));
        if (!m19479g.isEmpty()) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x01b7, code lost:
    
        if (r3.equals(r11) == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01cc, code lost:
    
        r10 = "completed";
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x020a, code lost:
    
        if (p247c4.C6507p.m11369w(r7, r5, r6, r10, r8, null, null, r11, r12, r4, 48) == r15) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01c9, code lost:
    
        if (r3.equals(r18) == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01d4, code lost:
    
        if (r3.equals(r17) == false) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0049  */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19435j0(int i8, AbstractC3097c abstractC3097c, String str) {
        C12194c1 c12194c1;
        int i9;
        EnumC12436d enumC12436d;
        String str2;
        String str3;
        String str4;
        C12194c1 c12194c12;
        String str5;
        String str6;
        String str7;
        String str8;
        int i10;
        Object obj;
        EnumC12436d enumC12436d2;
        String str9;
        Media media;
        Integer idMal;
        String str10;
        Object obj2;
        String str11;
        int i11;
        int i12;
        EnumC12436d enumC12436d3;
        C2375bb c2375bb;
        int i13;
        C2293V8 c2293v8;
        C2375bb c2375bb2;
        int i14 = i8;
        if (abstractC3097c instanceof C12194c1) {
            c12194c1 = (C12194c1) abstractC3097c;
            int i15 = c12194c1.f51471v;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c12194c1.f51471v = i15 - Integer.MIN_VALUE;
                C12194c1 c12194c13 = c12194c1;
                Object obj3 = c12194c13.f51469t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12194c13.f51471v;
                C6507p c6507p = this.f51593f;
                String str12 = "dropped";
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    if (!f51585q.contains(str)) {
                        throw new IllegalArgumentException(AbstractC5147m.m8427F("Unsupported anime list status: ", str).toString());
                    }
                    EnumC12436d.f52427n.getClass();
                    EnumC12436d m19628b = C12387i.m19628b();
                    if (m19628b == null) {
                        AbstractC3656a.m6785J(EnumC3170a.f11433u0, new Object[0], null, null, null, 14);
                        throw null;
                    }
                    int ordinal = m19628b.ordinal();
                    if (ordinal == 0) {
                        c12194c13.f51467r = str;
                        enumC12436d = m19628b;
                        c12194c13.f51468s = enumC12436d;
                        c12194c13.f51465p = i14;
                        c12194c13.f51471v = 1;
                        if (AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2324Y0(str, this.f51588a, i14, null), c12194c13) != enumC2975a) {
                            str2 = str;
                        }
                        return enumC2975a;
                    }
                    if (ordinal != 1) {
                        throw new C0907f();
                    }
                    c12194c13.f51467r = str;
                    c12194c13.f51468s = m19628b;
                    c12194c13.f51465p = i14;
                    c12194c13.f51471v = 2;
                    str3 = "CURRENT";
                    str4 = "PAUSED";
                    c12194c12 = c12194c13;
                    str5 = "COMPLETED";
                    str6 = "REPEATING";
                    str7 = "watching";
                    str8 = "DROPPED";
                    i10 = 3;
                    Object m19395f = m19395f(this, i14, false, null, c12194c12, 6);
                    if (m19395f != enumC2975a) {
                        obj = m19395f;
                        enumC12436d2 = m19628b;
                        str9 = str;
                        media = (Media) obj;
                        if (media != null) {
                            if (idMal.intValue() <= 0) {
                            }
                            if (idMal != null) {
                            }
                        }
                        throw new IllegalStateException("This anime could not be matched to MyAnimeList");
                    }
                    return enumC2975a;
                }
                if (i9 == 1) {
                    i14 = c12194c13.f51465p;
                    enumC12436d = c12194c13.f51468s;
                    str2 = c12194c13.f51467r;
                    AbstractC4759u.m7881Y(obj3);
                } else {
                    if (i9 == 2) {
                        i14 = c12194c13.f51465p;
                        EnumC12436d enumC12436d4 = c12194c13.f51468s;
                        String str13 = c12194c13.f51467r;
                        AbstractC4759u.m7881Y(obj3);
                        enumC12436d2 = enumC12436d4;
                        str3 = "CURRENT";
                        str9 = str13;
                        c12194c12 = c12194c13;
                        obj = obj3;
                        str5 = "COMPLETED";
                        str7 = "watching";
                        str8 = "DROPPED";
                        str4 = "PAUSED";
                        str6 = "REPEATING";
                        i10 = 3;
                        media = (Media) obj;
                        if (media != null && (idMal = media.getIdMal()) != null) {
                            if (idMal.intValue() <= 0) {
                                idMal = null;
                            }
                            if (idMal != null) {
                                int intValue = idMal.intValue();
                                if (AbstractC5444k.m9023c(str9, str6) || AbstractC5444k.m9023c(str9, str5)) {
                                    str10 = str5;
                                    c12194c12.f51467r = str9;
                                    c12194c12.f51468s = enumC12436d2;
                                    c12194c12.f51465p = i14;
                                    c12194c12.f51466q = intValue;
                                    c12194c12.f51471v = i10;
                                    Object m11384p = c6507p.m11384p(intValue, c12194c12);
                                    if (m11384p != enumC2975a) {
                                        String str14 = str9;
                                        obj2 = m11384p;
                                        str11 = str14;
                                        i11 = i14;
                                        i12 = intValue;
                                        enumC12436d3 = enumC12436d2;
                                        c2293v8 = (C2293V8) obj2;
                                        if (c2293v8 == null) {
                                        }
                                        i13 = i12;
                                        i14 = i11;
                                        str2 = str11;
                                        c2375bb = c2375bb2;
                                        enumC12436d = enumC12436d3;
                                        Integer num = new Integer(0);
                                        if (!c2375bb.m4504b()) {
                                        }
                                        AbstractC5444k.m9028h(str2, "anilistStatus");
                                        switch (str2.hashCode()) {
                                            case -1941992146:
                                                break;
                                            case -1651248224:
                                                break;
                                            case 1383663147:
                                                break;
                                            case 1844922713:
                                                break;
                                            case 2131284039:
                                                break;
                                        }
                                        Boolean valueOf = Boolean.valueOf(str2.equals(str6));
                                        Integer m4503a = c2375bb.m4503a();
                                        boolean z8 = !c2375bb.m4504b();
                                        c12194c12.f51467r = str2;
                                        c12194c12.f51468s = enumC12436d;
                                        c12194c12.f51465p = i14;
                                        c12194c12.f51471v = 4;
                                    }
                                    return enumC2975a;
                                }
                                str10 = str5;
                                c2375bb = new C2375bb(i10, null);
                                str2 = str9;
                                enumC12436d = enumC12436d2;
                                i13 = intValue;
                                Integer num2 = new Integer(0);
                                if (!c2375bb.m4504b()) {
                                }
                                AbstractC5444k.m9028h(str2, "anilistStatus");
                                switch (str2.hashCode()) {
                                    case -1941992146:
                                        break;
                                    case -1651248224:
                                        break;
                                    case 1383663147:
                                        break;
                                    case 1844922713:
                                        break;
                                    case 2131284039:
                                        break;
                                }
                                Boolean valueOf2 = Boolean.valueOf(str2.equals(str6));
                                Integer m4503a2 = c2375bb.m4503a();
                                boolean z82 = !c2375bb.m4504b();
                                c12194c12.f51467r = str2;
                                c12194c12.f51468s = enumC12436d;
                                c12194c12.f51465p = i14;
                                c12194c12.f51471v = 4;
                            }
                        }
                        throw new IllegalStateException("This anime could not be matched to MyAnimeList");
                    }
                    if (i9 == 3) {
                        i12 = c12194c13.f51466q;
                        i11 = c12194c13.f51465p;
                        enumC12436d3 = c12194c13.f51468s;
                        String str15 = c12194c13.f51467r;
                        AbstractC4759u.m7881Y(obj3);
                        str11 = str15;
                        obj2 = obj3;
                        str3 = "CURRENT";
                        str4 = "PAUSED";
                        c12194c12 = c12194c13;
                        str6 = "REPEATING";
                        str7 = "watching";
                        str10 = "COMPLETED";
                        str8 = "DROPPED";
                        i10 = 3;
                        c2293v8 = (C2293V8) obj2;
                        if (c2293v8 == null) {
                            c2375bb2 = AbstractC2217Q.m4386d(c2293v8.m4437d() ? str6 : AbstractC5444k.m9023c(c2293v8.m4436c(), str7) ? str3 : AbstractC5444k.m9023c(c2293v8.m4436c(), "completed") ? str10 : AbstractC5444k.m9023c(c2293v8.m4436c(), "on_hold") ? str4 : AbstractC5444k.m9023c(c2293v8.m4436c(), "dropped") ? str8 : "PLANNING", c2293v8.m4435b(), str11);
                        } else {
                            c2375bb2 = new C2375bb(i10, null);
                        }
                        i13 = i12;
                        i14 = i11;
                        str2 = str11;
                        c2375bb = c2375bb2;
                        enumC12436d = enumC12436d3;
                        Integer num22 = new Integer(0);
                        if (!c2375bb.m4504b()) {
                            num22 = null;
                        }
                        AbstractC5444k.m9028h(str2, "anilistStatus");
                        switch (str2.hashCode()) {
                            case -1941992146:
                                if (str2.equals(str4)) {
                                    str12 = "on_hold";
                                    break;
                                }
                                str12 = "plan_to_watch";
                                break;
                            case -1651248224:
                                break;
                            case 1383663147:
                                break;
                            case 1844922713:
                                if (str2.equals(str3)) {
                                    str12 = str7;
                                    break;
                                }
                                str12 = "plan_to_watch";
                                break;
                            case 2131284039:
                                break;
                            default:
                                str12 = "plan_to_watch";
                                break;
                        }
                        Boolean valueOf22 = Boolean.valueOf(str2.equals(str6));
                        Integer m4503a22 = c2375bb.m4503a();
                        boolean z822 = !c2375bb.m4504b();
                        c12194c12.f51467r = str2;
                        c12194c12.f51468s = enumC12436d;
                        c12194c12.f51465p = i14;
                        c12194c12.f51471v = 4;
                    } else {
                        if (i9 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i14 = c12194c13.f51465p;
                        enumC12436d = c12194c13.f51468s;
                        str2 = c12194c13.f51467r;
                        AbstractC4759u.m7881Y(obj3);
                    }
                }
                C3057n0.f11008a.m5415e(enumC12436d.f52431m + " status moved id=" + i14 + " status=" + str2);
                AbstractC4802a.m7926H(i14, str2);
                return C0900B.f3255a;
            }
        }
        c12194c1 = new C12194c1(this, abstractC3097c);
        C12194c1 c12194c132 = c12194c1;
        Object obj32 = c12194c132.f51469t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12194c132.f51471v;
        C6507p c6507p2 = this.f51593f;
        String str122 = "dropped";
        if (i9 != 0) {
        }
        C3057n0.f11008a.m5415e(enumC12436d.f52431m + " status moved id=" + i14 + " status=" + str2);
        AbstractC4802a.m7926H(i14, str2);
        return C0900B.f3255a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|8|(1:(1:(4:12|13|14|(1:19)(2:16|17))(2:21|22))(2:23|24))(3:31|32|(2:34|30)(1:35))|25|(1:27)(1:28)))|39|6|7|8|(0)(0)|25|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        if (r12 == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x002e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
    
        r12 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:12:0x002a, B:13:0x006a, B:24:0x003d, B:25:0x0057, B:28:0x005c, B:32:0x0044), top: B:8:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0041  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19436k(int i8, int i9, AbstractC3097c abstractC3097c) {
        C12176V c12176v;
        int i10;
        C12221l1 c12221l1;
        Media media;
        if (abstractC3097c instanceof C12176V) {
            c12176v = (C12176V) abstractC3097c;
            int i11 = c12176v.f51377t;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12176v.f51377t = i11 - Integer.MIN_VALUE;
                C12176V c12176v2 = c12176v;
                Object obj = c12176v2.f51375r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c12176v2.f51377t;
                C1157z c1157z = C1157z.f3959m;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12176v2.f51374q = this;
                    c12176v2.f51373p = i9;
                    c12176v2.f51377t = 1;
                    obj = m19395f(this, i8, false, null, c12176v2, 6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    c12221l1 = this;
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        Object m7903z = (List) obj;
                        return m7903z instanceof C0913l ? c1157z : m7903z;
                    }
                    i9 = c12176v2.f51373p;
                    c12221l1 = c12176v2.f51374q;
                    AbstractC4759u.m7881Y(obj);
                }
                media = (Media) obj;
                if (media != null) {
                    return c1157z;
                }
                C2382c4 c2382c4 = c12221l1.f51590c;
                c12176v2.f51374q = null;
                c12176v2.f51377t = 2;
                obj = c2382c4.m4577x(media, i9, c12176v2);
            }
        }
        c12176v = new C12176V(this, abstractC3097c);
        C12176V c12176v22 = c12176v;
        Object obj2 = c12176v22.f51375r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c12176v22.f51377t;
        C1157z c1157z2 = C1157z.f3959m;
        if (i10 != 0) {
        }
        media = (Media) obj2;
        if (media != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:15:0x006f->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19437k0(EpisodesResult episodesResult, int i8, AbstractC3097c abstractC3097c) {
        C12206g1 c12206g1;
        int i9;
        List list;
        Set set;
        Object[] objArr;
        if (abstractC3097c instanceof C12206g1) {
            c12206g1 = (C12206g1) abstractC3097c;
            int i10 = c12206g1.f51529s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12206g1.f51529s = i10 - Integer.MIN_VALUE;
                Object obj = c12206g1.f51527q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12206g1.f51529s;
                list = null;
                objArr = 0;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (episodesResult.isEmpty()) {
                        return episodesResult;
                    }
                    C12209h1 c12209h1 = new C12209h1(this, i8, null);
                    c12206g1.f51526p = episodesResult;
                    c12206g1.f51529s = 1;
                    obj = AbstractC7635F.m13218J(3500L, c12209h1, c12206g1);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    episodesResult = c12206g1.f51526p;
                    AbstractC4759u.m7881Y(obj);
                }
                set = (Set) obj;
                if (set == null || set.isEmpty()) {
                    return episodesResult;
                }
                List<ProviderData> providers = episodesResult.getProviders();
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(providers, 10));
                for (ProviderData providerData : providers) {
                    arrayList.add(ProviderData.copy$default(providerData, null, m19399l0(providerData.getSub(), set), m19399l0(providerData.getDub(), set), 1, null));
                }
                return new EpisodesResult(arrayList, list, 2, objArr == true ? 1 : 0);
            }
        }
        c12206g1 = new C12206g1(this, abstractC3097c);
        Object obj2 = c12206g1.f51527q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12206g1.f51529s;
        list = null;
        objArr = 0;
        if (i9 != 0) {
        }
        set = (Set) obj2;
        if (set == null) {
            List<ProviderData> providers2 = episodesResult.getProviders();
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(providers2, 10));
            while (r12.hasNext()) {
            }
            return new EpisodesResult(arrayList2, list, 2, objArr == true ? 1 : 0);
        }
        return episodesResult;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x008d, code lost:
    
        if (r2 == r6) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f9, code lost:
    
        if (r2 == r6) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19438m(int i8, AbstractC3097c abstractC3097c) {
        C12178W c12178w;
        int i9;
        EnumC12436d m19628b;
        Object m13216H;
        Object m19395f;
        Integer idMal;
        Object m11384p;
        int i10;
        int i11;
        EnumC12436d enumC12436d;
        int i12 = i8;
        if (abstractC3097c instanceof C12178W) {
            c12178w = (C12178W) abstractC3097c;
            int i13 = c12178w.f51386u;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c12178w.f51386u = i13 - Integer.MIN_VALUE;
                C12178W c12178w2 = c12178w;
                Object obj = c12178w2.f51384s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12178w2.f51386u;
                C6507p c6507p = this.f51593f;
                boolean z8 = false;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    EnumC12436d.f52427n.getClass();
                    m19628b = C12387i.m19628b();
                    if (m19628b == null) {
                        AbstractC3656a.m6785J(EnumC3170a.f11433u0, new Object[0], null, null, null, 14);
                        throw null;
                    }
                    int ordinal = m19628b.ordinal();
                    if (ordinal == 0) {
                        c12178w2.f51383r = m19628b;
                        c12178w2.f51381p = i12;
                        c12178w2.f51386u = 1;
                        m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2008B0(this.f51588a, i12, null), c12178w2);
                    } else {
                        if (ordinal != 1) {
                            throw new C0907f();
                        }
                        c12178w2.f51383r = m19628b;
                        c12178w2.f51381p = i12;
                        c12178w2.f51386u = 2;
                        m19395f = m19395f(this, i12, false, null, c12178w2, 6);
                    }
                    return enumC2975a;
                }
                if (i9 == 1) {
                    i12 = c12178w2.f51381p;
                    EnumC12436d enumC12436d2 = c12178w2.f51383r;
                    AbstractC4759u.m7881Y(obj);
                    m19628b = enumC12436d2;
                    m13216H = obj;
                    z8 = ((Boolean) m13216H).booleanValue();
                } else {
                    if (i9 == 2) {
                        i12 = c12178w2.f51381p;
                        EnumC12436d enumC12436d3 = c12178w2.f51383r;
                        AbstractC4759u.m7881Y(obj);
                        m19628b = enumC12436d3;
                        m19395f = obj;
                        Media media = (Media) m19395f;
                        if (media != null && (idMal = media.getIdMal()) != null) {
                            if (idMal.intValue() <= 0) {
                                idMal = null;
                            }
                            if (idMal != null) {
                                int intValue = idMal.intValue();
                                c12178w2.f51383r = m19628b;
                                c12178w2.f51381p = i12;
                                c12178w2.f51382q = intValue;
                                c12178w2.f51386u = 3;
                                m11384p = c6507p.m11384p(intValue, c12178w2);
                                if (m11384p != enumC2975a) {
                                    i10 = i12;
                                    i11 = intValue;
                                    if (m11384p != null) {
                                    }
                                    C3057n0.f11008a.m5415e(m19628b.f52431m + " entry removed id=" + i10 + " deleted=" + z8);
                                    AbstractC4802a.m7920B(i10);
                                    return Boolean.valueOf(z8);
                                }
                                return enumC2975a;
                            }
                        }
                        throw new IllegalStateException("This anime could not be matched to MyAnimeList");
                    }
                    if (i9 == 3) {
                        i11 = c12178w2.f51382q;
                        i10 = c12178w2.f51381p;
                        EnumC12436d enumC12436d4 = c12178w2.f51383r;
                        AbstractC4759u.m7881Y(obj);
                        m19628b = enumC12436d4;
                        m11384p = obj;
                        if (m11384p != null) {
                            c12178w2.f51383r = m19628b;
                            c12178w2.f51381p = i10;
                            c12178w2.f51386u = 4;
                            if (AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2100H8(c6507p, i11, null), c12178w2) != enumC2975a) {
                                i12 = i10;
                                enumC12436d = m19628b;
                                m19628b = enumC12436d;
                                z8 = true;
                            }
                            return enumC2975a;
                        }
                        C3057n0.f11008a.m5415e(m19628b.f52431m + " entry removed id=" + i10 + " deleted=" + z8);
                        AbstractC4802a.m7920B(i10);
                        return Boolean.valueOf(z8);
                    }
                    if (i9 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i12 = c12178w2.f51381p;
                    enumC12436d = c12178w2.f51383r;
                    AbstractC4759u.m7881Y(obj);
                    m19628b = enumC12436d;
                    z8 = true;
                }
                i10 = i12;
                C3057n0.f11008a.m5415e(m19628b.f52431m + " entry removed id=" + i10 + " deleted=" + z8);
                AbstractC4802a.m7920B(i10);
                return Boolean.valueOf(z8);
            }
        }
        c12178w = new C12178W(this, abstractC3097c);
        C12178W c12178w22 = c12178w;
        Object obj2 = c12178w22.f51384s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12178w22.f51386u;
        C6507p c6507p2 = this.f51593f;
        boolean z82 = false;
        if (i9 != 0) {
        }
        i10 = i12;
        C3057n0.f11008a.m5415e(m19628b.f52431m + " entry removed id=" + i10 + " deleted=" + z82);
        AbstractC4802a.m7920B(i10);
        return Boolean.valueOf(z82);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:33|34))(3:35|(2:40|(1:42))|31)|12|13|(2:15|(1:17)(4:19|(3:21|(3:23|24|25)(1:27)|26)|28|29))(2:30|31)))|45|6|7|(0)(0)|12|13|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x002e, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0062, code lost:
    
        r8 = p174U3.AbstractC4759u.m7903z(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19439m0(String str, List list, int i8, AbstractC3097c abstractC3097c) {
        C12212i1 c12212i1;
        int i9;
        Throwable m1988a;
        if (abstractC3097c instanceof C12212i1) {
            c12212i1 = (C12212i1) abstractC3097c;
            int i10 = c12212i1.f51554t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12212i1.f51554t = i10 - Integer.MIN_VALUE;
                Object obj = c12212i1.f51552r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12212i1.f51554t;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (!m19401s() && i8 == 1 && !AbstractC7049p.m12354c1(str)) {
                        C2382c4 c2382c4 = this.f51590c;
                        c12212i1.f51550p = str;
                        c12212i1.f51551q = list;
                        c12212i1.f51554t = 1;
                        obj = c2382c4.f8612E.m4450b(c12212i1);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    return list;
                }
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = c12212i1.f51551q;
                str = c12212i1.f51550p;
                AbstractC4759u.m7881Y(obj);
                Object m7903z = (List) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                    C3057n0.f11008a.m5419t("Hanime catalogue unavailable for search", m1988a);
                    return list;
                }
                List m4370l = AbstractC2209P5.m4370l(str, (List) m7903z);
                if (m4370l.isEmpty()) {
                    return list;
                }
                C3057n0.f11008a.m5415e("Hanime search hits=" + m4370l.size() + " query=" + AbstractC7049p.m12332D1(40, str));
                ArrayList m2317c1 = AbstractC1147p.m2317c1(list, m4370l);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                int size = m2317c1.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = m2317c1.get(i11);
                    i11++;
                    if (AbstractC10303E.m16444H(((Media) obj2).getId(), hashSet)) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            }
        }
        c12212i1 = new C12212i1(this, abstractC3097c);
        Object obj3 = c12212i1.f51552r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12212i1.f51554t;
        if (i9 != 0) {
        }
        Object m7903z2 = (List) obj3;
        m1988a = C0914m.m1988a(m7903z2);
        if (m1988a == null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(9:5|6|7|(1:(1:(1:(1:(8:13|14|(4:18|(3:30|(3:33|(1:35)(1:36)|31)|37)|22|(1:29)(1:28))(0)|38|39|40|41|(1:43)(5:45|(4:48|(3:50|51|52)(1:54)|53|46)|55|56|57))(2:58|59))(7:60|61|62|(3:64|(5:67|14|(9:16|18|(1:20)|30|(1:31)|37|22|(1:24)|29)(0)|38|39)|66)|40|41|(0)(0)))(3:68|69|(5:71|(1:73)|74|75|76)(1:78)))(4:79|80|81|82))(12:94|(1:96)(1:117)|97|98|99|100|101|102|103|104|(1:106)|66)|83|84|85|75|76))|118|6|7|(0)(0)|83|84|85|75|76|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0172, code lost:
    
        if (r0 == r13) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x010a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0137, code lost:
    
        if (r0 != r13) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0289 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19440n(DiscoverFilters discoverFilters, int i8, boolean z8, AbstractC3097c abstractC3097c) {
        C12180X c12180x;
        int i9;
        DiscoverFilters discoverFilters2;
        int i10;
        Exception exc;
        int i11;
        DiscoverFilters discoverFilters3;
        int i12;
        int i13;
        int i14;
        MediaPage mediaPage;
        MediaPage mediaPage2;
        MediaPage copy$default;
        DiscoverFilters discoverFilters4;
        MediaPage mediaPage3;
        String str;
        C12221l1 c12221l1;
        DiscoverFilters discoverFilters5;
        List list;
        List list2;
        Iterator it;
        Media m4046G;
        String m12388F0;
        C12221l1 c12221l12 = this;
        if (abstractC3097c instanceof C12180X) {
            c12180x = (C12180X) abstractC3097c;
            int i15 = c12180x.f51398w;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c12180x.f51398w = i15 - Integer.MIN_VALUE;
                C12180X c12180x2 = c12180x;
                Object obj = c12180x2.f51396u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12180x2.f51398w;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Set set = C0848m0.f3025a;
                    Set m1902b = C0848m0.m1902b(discoverFilters.getHideWatched());
                    try {
                        String str2 = "discover:" + AbstractC12248u1.m19462b(discoverFilters, m19401s()) + ":" + (m1902b.isEmpty() ? "" : discoverFilters.getHideWatched().getStoredValue() + m1902b.hashCode()) + ":" + i8;
                        C2339Z2 c2339z2 = new C2339Z2(c12221l12, discoverFilters, i8, m1902b, (InterfaceC2717d) null);
                        discoverFilters2 = discoverFilters;
                        try {
                            c12180x2.f51391p = discoverFilters2;
                            c12180x2.f51395t = i8;
                            c12180x2.f51398w = 1;
                            c12221l12 = this;
                            try {
                                obj = c12221l12.m19406D(str2, 14400000L, z8, c2339z2, c12180x2);
                                if (obj != enumC2975a) {
                                    i10 = i8;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                c12180x2 = c12180x2;
                                i10 = i8;
                                exc = e;
                                AbstractC1302e.m2715Y(exc);
                                i11 = 1;
                                boolean m19401s = m19401s();
                                c12180x2.f51391p = discoverFilters2;
                                c12180x2.f51392q = exc;
                                c12180x2.f51395t = i10;
                                c12180x2.f51398w = 2;
                                C12234q c12234q = c12221l12.f51597j;
                                Set set2 = C12234q.f51674g;
                                discoverFilters3 = discoverFilters2;
                                i12 = 3;
                                i13 = i10;
                                i14 = 2;
                                obj = c12234q.m19452a(discoverFilters3, i13, m19401s, 30, c12180x2);
                            }
                        } catch (Exception e8) {
                            e = e8;
                            c12221l12 = this;
                        }
                    } catch (Exception e9) {
                        e = e9;
                        discoverFilters2 = discoverFilters;
                    }
                    return enumC2975a;
                }
                if (i9 == 1) {
                    i10 = c12180x2.f51395t;
                    DiscoverFilters discoverFilters6 = c12180x2.f51391p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        discoverFilters2 = discoverFilters6;
                    } catch (Exception e10) {
                        e = e10;
                        discoverFilters2 = discoverFilters6;
                        exc = e;
                        AbstractC1302e.m2715Y(exc);
                        i11 = 1;
                        boolean m19401s2 = m19401s();
                        c12180x2.f51391p = discoverFilters2;
                        c12180x2.f51392q = exc;
                        c12180x2.f51395t = i10;
                        c12180x2.f51398w = 2;
                        C12234q c12234q2 = c12221l12.f51597j;
                        Set set22 = C12234q.f51674g;
                        discoverFilters3 = discoverFilters2;
                        i12 = 3;
                        i13 = i10;
                        i14 = 2;
                        obj = c12234q2.m19452a(discoverFilters3, i13, m19401s2, 30, c12180x2);
                    }
                } else if (i9 == 2) {
                    int i16 = c12180x2.f51395t;
                    exc = (Exception) c12180x2.f51392q;
                    DiscoverFilters discoverFilters7 = c12180x2.f51391p;
                    AbstractC4759u.m7881Y(obj);
                    i13 = i16;
                    discoverFilters3 = discoverFilters7;
                    i14 = 2;
                    i11 = 1;
                    i12 = 3;
                    mediaPage = (MediaPage) obj;
                    if (mediaPage.getItems().isEmpty()) {
                        throw exc;
                    }
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    String message = exc.getMessage();
                    if (message == null) {
                        message = exc.getClass().getSimpleName();
                    }
                    c3057n0.m5415e("Browse falling back to bundled catalogue: ".concat(message));
                    discoverFilters2 = discoverFilters3;
                    mediaPage2 = mediaPage;
                    List<Media> items = mediaPage2.getItems();
                    c12180x2.f51391p = discoverFilters2;
                    c12180x2.f51392q = mediaPage2;
                    c12180x2.f51395t = i13;
                    c12180x2.f51398w = i12;
                    obj = c12221l12.m19441n0(discoverFilters2, items, i13, c12180x2);
                } else {
                    if (i9 != 3) {
                        if (i9 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i17 = c12180x2.f51395t;
                        String str3 = c12180x2.f51394s;
                        C12221l1 c12221l13 = c12180x2.f51393r;
                        MediaPage mediaPage4 = (MediaPage) c12180x2.f51392q;
                        discoverFilters4 = c12180x2.f51391p;
                        AbstractC4759u.m7881Y(obj);
                        i13 = i17;
                        mediaPage3 = mediaPage4;
                        i14 = 2;
                        str = str3;
                        c12221l1 = c12221l13;
                        i11 = 1;
                        list = (List) obj;
                        c12221l1.getClass();
                        if (i13 == i11 && AbstractC1957d.m4045F(str)) {
                            list2 = list;
                            if ((list2 instanceof Collection) || !list2.isEmpty()) {
                                it = list2.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC1957d.m4043D(((Media) it.next()).getId())) {
                                        break;
                                    }
                                }
                            }
                            m4046G = AbstractC1957d.m4046G(null);
                            m12388F0 = AbstractC7056w.m12388F0(AbstractC2209P5.m4368j(str), " ", "", false);
                            if (!AbstractC7056w.m12391I0("onepace", m12388F0, false) || AbstractC7049p.m12340O0(m12388F0, "onepace", false) || list.isEmpty()) {
                                list = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(m4046G), list2);
                            } else {
                                Media[] mediaArr = new Media[i14];
                                mediaArr[0] = AbstractC1147p.m2299K0(list);
                                mediaArr[i11] = m4046G;
                                list = AbstractC1147p.m2317c1(AbstractC1148q.m2345h0(mediaArr), AbstractC1147p.m2296H0(list, i11));
                            }
                        }
                        copy$default = MediaPage.copy$default(mediaPage3, list, false, 0, 0, 14, null);
                        MediaPage mediaPage5 = copy$default;
                        discoverFilters5 = discoverFilters4;
                        if (discoverFilters5.getHideWatched() != WatchedFilter.OFF) {
                            return mediaPage5;
                        }
                        List<Media> items2 = mediaPage5.getItems();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : items2) {
                            Set set3 = C0848m0.f3025a;
                            if (!C0848m0.m1903c((Media) obj2, discoverFilters5.getHideWatched())) {
                                arrayList.add(obj2);
                            }
                        }
                        return MediaPage.copy$default(mediaPage5, arrayList, false, 0, 0, 14, null);
                    }
                    int i18 = c12180x2.f51395t;
                    mediaPage2 = (MediaPage) c12180x2.f51392q;
                    DiscoverFilters discoverFilters8 = c12180x2.f51391p;
                    AbstractC4759u.m7881Y(obj);
                    i13 = i18;
                    discoverFilters2 = discoverFilters8;
                    i14 = 2;
                    i11 = 1;
                    copy$default = MediaPage.copy$default(mediaPage2, (List) obj, false, 0, 0, 14, null);
                    DiscoverFilters discoverFilters9 = discoverFilters2;
                    discoverFilters4 = discoverFilters9;
                    if (DiscoverFilters.copy$default(discoverFilters9, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, WatchedFilter.OFF, null, 1572863, null).getActiveCount() <= 0) {
                        String query = discoverFilters4.getQuery();
                        String query2 = discoverFilters4.getQuery();
                        List<Media> items3 = copy$default.getItems();
                        c12180x2.f51391p = discoverFilters4;
                        c12180x2.f51392q = copy$default;
                        c12180x2.f51393r = c12221l12;
                        c12180x2.f51394s = query;
                        c12180x2.f51395t = i13;
                        c12180x2.f51398w = 4;
                        obj = c12221l12.m19439m0(query2, items3, i13, c12180x2);
                        if (obj != enumC2975a) {
                            mediaPage3 = copy$default;
                            str = query;
                            c12221l1 = c12221l12;
                            list = (List) obj;
                            c12221l1.getClass();
                            if (i13 == i11) {
                                list2 = list;
                                if (list2 instanceof Collection) {
                                }
                                it = list2.iterator();
                                while (it.hasNext()) {
                                }
                                m4046G = AbstractC1957d.m4046G(null);
                                m12388F0 = AbstractC7056w.m12388F0(AbstractC2209P5.m4368j(str), " ", "", false);
                                if (AbstractC7056w.m12391I0("onepace", m12388F0, false)) {
                                }
                                list = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(m4046G), list2);
                            }
                            copy$default = MediaPage.copy$default(mediaPage3, list, false, 0, 0, 14, null);
                        }
                        return enumC2975a;
                    }
                    MediaPage mediaPage52 = copy$default;
                    discoverFilters5 = discoverFilters4;
                    if (discoverFilters5.getHideWatched() != WatchedFilter.OFF) {
                    }
                }
                mediaPage = (MediaPage) obj;
                i13 = i10;
                i14 = 2;
                i11 = 1;
                i12 = 3;
                mediaPage2 = mediaPage;
                List<Media> items4 = mediaPage2.getItems();
                c12180x2.f51391p = discoverFilters2;
                c12180x2.f51392q = mediaPage2;
                c12180x2.f51395t = i13;
                c12180x2.f51398w = i12;
                obj = c12221l12.m19441n0(discoverFilters2, items4, i13, c12180x2);
            }
        }
        c12180x = new C12180X(c12221l12, abstractC3097c);
        C12180X c12180x22 = c12180x;
        Object obj3 = c12180x22.f51396u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12180x22.f51398w;
        if (i9 != 0) {
        }
        mediaPage = (MediaPage) obj3;
        i13 = i10;
        i14 = 2;
        i11 = 1;
        i12 = 3;
        mediaPage2 = mediaPage;
        List<Media> items42 = mediaPage2.getItems();
        c12180x22.f51391p = discoverFilters2;
        c12180x22.f51392q = mediaPage2;
        c12180x22.f51395t = i13;
        c12180x22.f51398w = i12;
        obj3 = c12221l12.m19441n0(discoverFilters2, items42, i13, c12180x22);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: n0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19441n0(DiscoverFilters discoverFilters, List list, int i8, AbstractC3097c abstractC3097c) {
        C12215j1 c12215j1;
        int i9;
        DiscoverFilters discoverFilters2;
        Throwable th;
        Throwable th2;
        Object m7903z;
        Throwable m1988a;
        if (abstractC3097c instanceof C12215j1) {
            c12215j1 = (C12215j1) abstractC3097c;
            int i10 = c12215j1.f51567t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12215j1.f51567t = i10 - Integer.MIN_VALUE;
                C12215j1 c12215j12 = c12215j1;
                Object obj = c12215j12.f51565r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12215j12.f51567t;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String query = discoverFilters.getQuery();
                    int size = list.size();
                    C7047n c7047n = AbstractC12248u1.f51752a;
                    AbstractC5444k.m9028h(query, "query");
                    if (!AbstractC7049p.m12354c1(query) && i8 == 1 && size < 10) {
                        try {
                            C12234q c12234q = this.f51597j;
                            boolean m19401s = m19401s();
                            try {
                                c12215j12.f51563p = discoverFilters;
                                try {
                                    c12215j12.f51564q = list;
                                    c12215j12.f51567t = 1;
                                    try {
                                        Set set = C12234q.f51674g;
                                        discoverFilters2 = discoverFilters;
                                        try {
                                            obj = c12234q.m19452a(discoverFilters2, i8, m19401s, 30, c12215j12);
                                            if (obj == enumC2975a) {
                                                return enumC2975a;
                                            }
                                            discoverFilters = discoverFilters2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            th2 = th;
                                            th = th2;
                                            discoverFilters = discoverFilters2;
                                            m7903z = AbstractC4759u.m7903z(th);
                                            m1988a = C0914m.m1988a(m7903z);
                                            if (m1988a != null) {
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        discoverFilters2 = discoverFilters;
                                    }
                                } catch (Throwable th5) {
                                    discoverFilters2 = discoverFilters;
                                    th2 = th5;
                                }
                            } catch (Throwable th6) {
                                discoverFilters2 = discoverFilters;
                                th = th6;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            th = th;
                            m7903z = AbstractC4759u.m7903z(th);
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                            }
                        }
                    }
                    return list;
                }
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = c12215j12.f51564q;
                discoverFilters = c12215j12.f51563p;
                try {
                    AbstractC4759u.m7881Y(obj);
                } catch (Throwable th8) {
                    th = th8;
                    th = th;
                    m7903z = AbstractC4759u.m7903z(th);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                }
                m7903z = (MediaPage) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    AbstractC1302e.m2715Y(m1988a);
                    C3057n0.f11008a.m5419t("Local title padding failed", m1988a);
                    return list;
                }
                MediaPage mediaPage = (MediaPage) m7903z;
                if (mediaPage.getItems().isEmpty()) {
                    return list;
                }
                C3057n0 c3057n0 = C3057n0.f11008a;
                int size2 = list.size();
                int size3 = mediaPage.getItems().size();
                AbstractC10303E.m16442F(AbstractC0203L.m517r(size2, size3, "Local title padding remote=", " local=", " query="), AbstractC7049p.m12332D1(40, discoverFilters.getQuery()), c3057n0);
                ArrayList m2317c1 = AbstractC1147p.m2317c1(list, mediaPage.getItems());
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                int size4 = m2317c1.size();
                int i11 = 0;
                while (i11 < size4) {
                    Object obj2 = m2317c1.get(i11);
                    i11++;
                    if (AbstractC10303E.m16444H(((Media) obj2).getId(), hashSet)) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            }
        }
        c12215j1 = new C12215j1(this, abstractC3097c);
        C12215j1 c12215j122 = c12215j1;
        Object obj3 = c12215j122.f51565r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12215j122.f51567t;
        if (i9 != 0) {
        }
        m7903z = (MediaPage) obj3;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|1|(2:3|(16:5|6|7|8|(1:(1:(1:(1:(12:14|15|16|(1:18)|19|(3:21|(3:27|(3:30|(1:35)|28)|37)|25)|38|(1:40)|41|(1:43)(2:46|(1:48))|44|45)(2:49|50))(12:51|52|53|54|55|(1:57)|58|(1:60)|61|(5:64|(5:66|(1:83)(1:70)|71|(1:82)(1:75)|76)(1:84)|(2:78|79)(1:81)|80|62)|85|(1:87)(6:88|(1:90)|91|(3:93|(3:98|(3:101|(1:106)|99)|108)|97)|109|(4:111|(1:113)(1:117)|(12:116|15|16|(0)|19|(0)|38|(0)|41|(0)(0)|44|45)|115)(11:118|16|(0)|19|(0)|38|(0)|41|(0)(0)|44|45))))(8:120|121|122|123|124|(1:126)|127|(12:133|(2:135|115)|53|54|55|(0)|58|(0)|61|(1:62)|85|(0)(0))(2:131|132)))(6:139|140|141|(1:143)|144|(1:148)(2:146|147)))(3:150|(7:152|(1:154)|140|141|(0)|144|(0)(0))(1:(1:156)(3:157|158|(18:160|123|124|(0)|127|(1:129)|133|(0)|53|54|55|(0)|58|(0)|61|(1:62)|85|(0)(0))))|115)|166|167|54|55|(0)|58|(0)|61|(1:62)|85|(0)(0)))|168|6|7|8|(0)(0)|166|167|54|55|(0)|58|(0)|61|(1:62)|85|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x006a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0086, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0178 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0179  */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r3v42, types: [com.anilili.data.model.Media] */
    /* JADX WARN: Type inference failed for: r3v45, types: [com.anilili.data.model.Media] */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19442o(int i8, AbstractC3097c abstractC3097c) {
        C12184Z c12184z;
        int i9;
        Object m7903z;
        Throwable m1988a;
        ?? r3;
        Media media;
        Throwable m1988a2;
        List<EpisodeMetadata> list;
        List list2;
        EpisodeMetadata episodeMetadata;
        List<EpisodeMetadata> mergeEpisodeMetadataSources;
        List streamingEpisodeMetadata;
        Object m7903z2;
        ?? r32;
        int i10 = i8;
        if (abstractC3097c instanceof C12184Z) {
            c12184z = (C12184Z) abstractC3097c;
            int i11 = c12184z.f51421u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12184z.f51421u = i11 - Integer.MIN_VALUE;
                C12184Z c12184z2 = c12184z;
                Object obj = c12184z2.f51419s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12184z2.f51421u;
                C2211P7 c2211p7 = this.f51594g;
                List list3 = C1157z.f3959m;
                Integer num = null;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (AbstractC1957d.m4043D(i10)) {
                        C2382c4 c2382c4 = this.f51590c;
                        c12184z2.f51421u = 1;
                        obj = c2382c4.f8615H.m4750f(c12184z2);
                        if (obj == enumC2975a) {
                        }
                        Object m7903z3 = (List) obj;
                        m1988a = C0914m.m1988a(m7903z3);
                        if (m1988a != null) {
                        }
                        if (!(m7903z3 instanceof C0913l)) {
                        }
                    } else {
                        if (i10 < 0) {
                            return list3;
                        }
                        try {
                            c12184z2.f51416p = i10;
                            c12184z2.f51421u = 2;
                            obj = m19395f(this, i10, false, null, c12184z2, 6);
                        } catch (Throwable th) {
                            th = th;
                            i10 = i8;
                            m7903z2 = AbstractC4759u.m7903z(th);
                            if (m7903z2 instanceof C0913l) {
                            }
                            r32 = (Media) m7903z2;
                            if (r32 == 0) {
                            }
                            c12184z2.f51417q = r32;
                            c12184z2.f51416p = i10;
                            c12184z2.f51421u = 3;
                            obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2043D7(i10, c2211p7, null), c12184z2);
                            i9 = r32;
                            if (obj == enumC2975a) {
                            }
                            m7903z = (List) obj;
                            r3 = i9;
                            media = r3;
                            m1988a2 = C0914m.m1988a(m7903z);
                            if (m1988a2 != null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            ArrayList arrayList = new ArrayList();
                            while (r0.hasNext()) {
                            }
                            if (media == null) {
                            }
                        }
                        if (obj != enumC2975a) {
                            i10 = i8;
                            m7903z2 = (Media) obj;
                            if (m7903z2 instanceof C0913l) {
                            }
                            r32 = (Media) m7903z2;
                            if (r32 == 0) {
                            }
                            c12184z2.f51417q = r32;
                            c12184z2.f51416p = i10;
                            c12184z2.f51421u = 3;
                            obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2043D7(i10, c2211p7, null), c12184z2);
                            i9 = r32;
                            if (obj == enumC2975a) {
                            }
                            m7903z = (List) obj;
                            r3 = i9;
                            media = r3;
                            m1988a2 = C0914m.m1988a(m7903z);
                            if (m1988a2 != null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            ArrayList arrayList2 = new ArrayList();
                            while (r0.hasNext()) {
                            }
                            if (media == null) {
                            }
                        }
                    }
                    return enumC2975a;
                }
                if (i9 == 1) {
                    AbstractC4759u.m7881Y(obj);
                    Object m7903z32 = (List) obj;
                    m1988a = C0914m.m1988a(m7903z32);
                    if (m1988a != null) {
                        C3057n0.f11008a.m5419t("One Pace episode metadata failed", m1988a);
                    }
                    return !(m7903z32 instanceof C0913l) ? list3 : m7903z32;
                }
                if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i10 = c12184z2.f51416p;
                        list = c12184z2.f51418r;
                        media = c12184z2.f51417q;
                        AbstractC4759u.m7881Y(obj);
                        list2 = (List) obj;
                        if (!list2.isEmpty()) {
                            AbstractC10303E.m16441E(AbstractC0203L.m517r(i10, list.size(), "Episode metadata filled from TMDB id=", " konoha=", " tmdb="), list2.size(), C3057n0.f11008a);
                        }
                        mergeEpisodeMetadataSources = EpisodeMetadataKt.mergeEpisodeMetadataSources(list, list2);
                        if (!mergeEpisodeMetadataSources.isEmpty()) {
                            List<EpisodeMetadata> list4 = mergeEpisodeMetadataSources;
                            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                Iterator it = list4.iterator();
                                while (it.hasNext()) {
                                    String still = ((EpisodeMetadata) it.next()).getStill();
                                    if (still != null && !AbstractC7049p.m12354c1(still)) {
                                    }
                                }
                            }
                            return mergeEpisodeMetadataSources;
                        }
                        streamingEpisodeMetadata = EpisodeMetadataKt.streamingEpisodeMetadata(media.getStreamingEpisodes());
                        if (EpisodeMetadataKt.streamingRowsFitSeason(media, streamingEpisodeMetadata, mergeEpisodeMetadataSources)) {
                            list3 = streamingEpisodeMetadata;
                        }
                        if (!list3.isEmpty()) {
                            AbstractC10303E.m16441E(AbstractC0203L.m517r(i10, mergeEpisodeMetadataSources.size(), "Episode metadata filled from AniList id=", " merged=", " anilist="), list3.size(), C3057n0.f11008a);
                        } else if (!streamingEpisodeMetadata.isEmpty()) {
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            int size = streamingEpisodeMetadata.size();
                            double number = ((EpisodeMetadata) AbstractC1147p.m2299K0(streamingEpisodeMetadata)).getNumber();
                            double number2 = ((EpisodeMetadata) AbstractC1147p.m2307S0(streamingEpisodeMetadata)).getNumber();
                            Integer episodes = media.getEpisodes();
                            StringBuilder m517r = AbstractC0203L.m517r(i10, size, "Episode metadata from AniList refused id=", " rows=", " numbered ");
                            m517r.append(number);
                            m517r.append("..");
                            m517r.append(number2);
                            m517r.append(" season=");
                            m517r.append(episodes);
                            m517r.append(" (not this season's numbering)");
                            c3057n0.m5415e(m517r.toString());
                        }
                        return EpisodeMetadataKt.mergeEpisodeMetadataSources(mergeEpisodeMetadataSources, list3);
                    }
                    i10 = c12184z2.f51416p;
                    ?? r33 = c12184z2.f51417q;
                    AbstractC4759u.m7881Y(obj);
                    i9 = r33;
                    m7903z = (List) obj;
                    r3 = i9;
                    media = r3;
                    m1988a2 = C0914m.m1988a(m7903z);
                    if (m1988a2 != null) {
                        AbstractC10303E.m16440D("Konoha episodes failed id=", i10, C3057n0.f11008a, m1988a2);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = list3;
                    }
                    ArrayList arrayList22 = new ArrayList();
                    for (C2292V7 c2292v7 : (Iterable) m7903z) {
                        Double d8 = c2292v7.f8291a;
                        if (d8 != null) {
                            double doubleValue = d8.doubleValue();
                            Integer num2 = c2292v7.f8296f;
                            Integer num3 = (num2 == null || num2.intValue() <= 0) ? num : num2;
                            Double d9 = c2292v7.f8297g;
                            episodeMetadata = new EpisodeMetadata(doubleValue, c2292v7.f8292b, c2292v7.f8295e, c2292v7.f8294d, c2292v7.f8293c, num3, (d9 == null || d9.doubleValue() <= 0.0d) ? num : d9);
                        } else {
                            episodeMetadata = null;
                        }
                        if (episodeMetadata != null) {
                            arrayList22.add(episodeMetadata);
                        }
                        num = null;
                    }
                    if (media == null) {
                        return arrayList22;
                    }
                    List<EpisodeMetadata> alignMetadataToSeason = EpisodeMetadataKt.alignMetadataToSeason(arrayList22, media);
                    if (alignMetadataToSeason.size() != arrayList22.size()) {
                        AbstractC10303E.m16441E(AbstractC0203L.m517r(i10, arrayList22.size(), "Episode metadata cut to season id=", " konoha=", " season="), alignMetadataToSeason.size(), C3057n0.f11008a);
                    }
                    if (!alignMetadataToSeason.isEmpty()) {
                        List<EpisodeMetadata> list5 = alignMetadataToSeason;
                        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                            Iterator it2 = list5.iterator();
                            while (it2.hasNext()) {
                                String still2 = ((EpisodeMetadata) it2.next()).getStill();
                                if (still2 != null && !AbstractC7049p.m12354c1(still2)) {
                                }
                            }
                        }
                        return alignMetadataToSeason;
                    }
                    C2075Fb c2075Fb = this.f51595h;
                    if (AbstractC7049p.m12354c1("")) {
                        list = alignMetadataToSeason;
                        list2 = list3;
                        if (!list2.isEmpty()) {
                        }
                        mergeEpisodeMetadataSources = EpisodeMetadataKt.mergeEpisodeMetadataSources(list, list2);
                        if (!mergeEpisodeMetadataSources.isEmpty()) {
                        }
                        streamingEpisodeMetadata = EpisodeMetadataKt.streamingEpisodeMetadata(media.getStreamingEpisodes());
                        if (EpisodeMetadataKt.streamingRowsFitSeason(media, streamingEpisodeMetadata, mergeEpisodeMetadataSources)) {
                        }
                        if (!list3.isEmpty()) {
                        }
                        return EpisodeMetadataKt.mergeEpisodeMetadataSources(mergeEpisodeMetadataSources, list3);
                    }
                    C2516lc m4377e = c2211p7.m4377e(i10);
                    c12184z2.f51417q = media;
                    c12184z2.f51418r = alignMetadataToSeason;
                    c12184z2.f51416p = i10;
                    c12184z2.f51421u = 4;
                    Object m13216H = AbstractC7049p.m12354c1("") ? list3 : AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2019Bb(c2075Fb, media, m4377e, null), c12184z2);
                    if (m13216H != enumC2975a) {
                        Object obj2 = m13216H;
                        list = alignMetadataToSeason;
                        obj = obj2;
                        list2 = (List) obj;
                        if (!list2.isEmpty()) {
                        }
                        mergeEpisodeMetadataSources = EpisodeMetadataKt.mergeEpisodeMetadataSources(list, list2);
                        if (!mergeEpisodeMetadataSources.isEmpty()) {
                        }
                        streamingEpisodeMetadata = EpisodeMetadataKt.streamingEpisodeMetadata(media.getStreamingEpisodes());
                        if (EpisodeMetadataKt.streamingRowsFitSeason(media, streamingEpisodeMetadata, mergeEpisodeMetadataSources)) {
                        }
                        if (!list3.isEmpty()) {
                        }
                        return EpisodeMetadataKt.mergeEpisodeMetadataSources(mergeEpisodeMetadataSources, list3);
                    }
                    return enumC2975a;
                }
                i10 = c12184z2.f51416p;
                try {
                    AbstractC4759u.m7881Y(obj);
                    m7903z2 = (Media) obj;
                } catch (Throwable th2) {
                    th = th2;
                    m7903z2 = AbstractC4759u.m7903z(th);
                    if (m7903z2 instanceof C0913l) {
                    }
                    r32 = (Media) m7903z2;
                    if (r32 == 0) {
                    }
                    c12184z2.f51417q = r32;
                    c12184z2.f51416p = i10;
                    c12184z2.f51421u = 3;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2043D7(i10, c2211p7, null), c12184z2);
                    i9 = r32;
                    if (obj == enumC2975a) {
                    }
                    m7903z = (List) obj;
                    r3 = i9;
                    media = r3;
                    m1988a2 = C0914m.m1988a(m7903z);
                    if (m1988a2 != null) {
                    }
                    if (m7903z instanceof C0913l) {
                    }
                    ArrayList arrayList222 = new ArrayList();
                    while (r0.hasNext()) {
                    }
                    if (media == null) {
                    }
                }
                if (m7903z2 instanceof C0913l) {
                    m7903z2 = null;
                }
                r32 = (Media) m7903z2;
                if (r32 == 0 && r32.isAdult()) {
                    C3057n0.f11008a.m5415e("Episode metadata skipped for adult title id=" + i10 + " (TMDB has no hentai)");
                    return list3;
                }
                c12184z2.f51417q = r32;
                c12184z2.f51416p = i10;
                c12184z2.f51421u = 3;
                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2043D7(i10, c2211p7, null), c12184z2);
                i9 = r32;
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                m7903z = (List) obj;
                r3 = i9;
                media = r3;
                m1988a2 = C0914m.m1988a(m7903z);
                if (m1988a2 != null) {
                }
                if (m7903z instanceof C0913l) {
                }
                ArrayList arrayList2222 = new ArrayList();
                while (r0.hasNext()) {
                }
                if (media == null) {
                }
                m7903z = AbstractC4759u.m7903z(th);
                r3 = i9;
                media = r3;
                m1988a2 = C0914m.m1988a(m7903z);
                if (m1988a2 != null) {
                }
                if (m7903z instanceof C0913l) {
                }
                ArrayList arrayList22222 = new ArrayList();
                while (r0.hasNext()) {
                }
                if (media == null) {
                }
            }
        }
        c12184z = new C12184Z(this, abstractC3097c);
        C12184Z c12184z22 = c12184z;
        Object obj3 = c12184z22.f51419s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12184z22.f51421u;
        C2211P7 c2211p72 = this.f51594g;
        List list32 = C1157z.f3959m;
        Integer num4 = null;
        if (i9 != 0) {
        }
        m7903z = AbstractC4759u.m7903z(th);
        r3 = i9;
        media = r3;
        m1988a2 = C0914m.m1988a(m7903z);
        if (m1988a2 != null) {
        }
        if (m7903z instanceof C0913l) {
        }
        ArrayList arrayList222222 = new ArrayList();
        while (r0.hasNext()) {
        }
        if (media == null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|7|(1:(2:10|11)(2:33|34))(2:35|(1:42)(2:39|(1:41)))|12|13|(1:15)|16|(1:18)(5:20|(3:22|(3:24|25|26)(1:28)|27)|29|30|31)))|45|6|7|(0)(0)|12|13|(0)|16|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x002e, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x006a, code lost:
    
        r9 = p174U3.AbstractC4759u.m7903z(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: o0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19443o0(String str, List list, AbstractC3097c abstractC3097c) {
        C12218k1 c12218k1;
        int i8;
        Throwable m1988a;
        C12170S1 c12170s1;
        if (abstractC3097c instanceof C12218k1) {
            c12218k1 = (C12218k1) abstractC3097c;
            int i9 = c12218k1.f51578s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12218k1.f51578s = i9 - Integer.MIN_VALUE;
                Object obj = c12218k1.f51576q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12218k1.f51578s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (list.size() >= 8 || AbstractC7049p.m12333E1(str).toString().length() < 2) {
                        return list;
                    }
                    C12234q c12234q = this.f51597j;
                    boolean m19401s = m19401s();
                    c12218k1.f51575p = list;
                    c12218k1.f51578s = 1;
                    Set set = C12234q.f51674g;
                    obj = c12234q.m19455d(str, m19401s, 8, c12218k1);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = c12218k1.f51575p;
                    AbstractC4759u.m7881Y(obj);
                }
                Object m7903z = (C12170S1) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    AbstractC1302e.m2715Y(m1988a);
                    m7903z = null;
                }
                c12170s1 = (C12170S1) m7903z;
                if (c12170s1 != null) {
                    return list;
                }
                ArrayList m2317c1 = AbstractC1147p.m2317c1(list, c12170s1.m19379b());
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                int size = m2317c1.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = m2317c1.get(i10);
                    i10++;
                    if (AbstractC10303E.m16444H(((C12173T1) obj2).m19380a(), hashSet)) {
                        arrayList.add(obj2);
                    }
                }
                return AbstractC1147p.m2326l1(arrayList, 8);
            }
        }
        c12218k1 = new C12218k1(this, abstractC3097c);
        Object obj3 = c12218k1.f51576q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12218k1.f51578s;
        if (i8 != 0) {
        }
        Object m7903z2 = (C12170S1) obj3;
        m1988a = C0914m.m1988a(m7903z2);
        if (m1988a != null) {
        }
        c12170s1 = (C12170S1) m7903z2;
        if (c12170s1 != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(11:5|6|7|(1:(1:(1:(1:(2:13|14)(2:16|17))(3:18|19|(1:22)(1:21)))(4:23|24|25|26))(2:43|44))(4:45|(2:47|(1:51))(5:52|(4:55|(3:57|58|59)(1:61)|60|53)|62|63|(2:65|66)(10:67|68|69|70|71|72|73|74|75|(1:77)))|49|50)|27|28|29|30|(1:32)|33|(1:36)(3:35|19|(0)(0))))|87|6|7|(0)(0)|27|28|29|30|(0)|33|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x018f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19444p(int i8, Set set, boolean z8, InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C12196d0 c12196d0;
        int i9;
        InterfaceC5042c interfaceC5042c2;
        boolean z9;
        int i10;
        List list;
        Object obj;
        boolean z10;
        EnumC2975a enumC2975a;
        Object obj2;
        Object m857f;
        int i11;
        C12221l1 c12221l1;
        if (abstractC3097c instanceof C12196d0) {
            c12196d0 = (C12196d0) abstractC3097c;
            int i12 = c12196d0.f51481v;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c12196d0.f51481v = i12 - Integer.MIN_VALUE;
                C12196d0 c12196d02 = c12196d0;
                Object obj3 = c12196d02.f51479t;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i9 = c12196d02.f51481v;
                int i13 = 2;
                List list2 = null;
                boolean z11 = false;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    if (AbstractC1957d.m4043D(i8)) {
                        c12196d02.f51481v = 1;
                        Object m4747b = this.f51590c.f8615H.m4747b(c12196d02);
                        if (m4747b != enumC2975a2) {
                            return m4747b;
                        }
                    } else {
                        C12263z1 c12263z1 = C12263z1.f51811a;
                        List list3 = C12263z1.f51823m;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : set) {
                            if (C12263z1.f51815e.contains((String) obj4)) {
                                arrayList.add(obj4);
                            }
                        }
                        List m19475c = C12263z1.m19475c(AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(list3, arrayList)), (Set) ((C9528m0) C2880c2.f10225c2.f40064m).getValue());
                        if (m19475c.isEmpty()) {
                            return new EpisodesResult(C1157z.f3959m, list2, i13, z11 ? 1 : 0);
                        }
                        interfaceC5042c2 = interfaceC5042c;
                        try {
                            c12196d02.f51477r = interfaceC5042c2;
                            c12196d02.f51478s = m19475c;
                            c12196d02.f51475p = i8;
                            z9 = z8;
                            try {
                                c12196d02.f51476q = z9;
                                c12196d02.f51481v = 2;
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z9 = z8;
                        }
                        try {
                            obj3 = m19395f(this, i8, false, null, c12196d02, 6);
                            if (obj3 != enumC2975a2) {
                                i10 = i8;
                                list = m19475c;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c12196d02 = c12196d02;
                            i10 = i8;
                            list = m19475c;
                            obj = AbstractC4759u.m7903z(th);
                            int i14 = i10;
                            InterfaceC5042c interfaceC5042c3 = interfaceC5042c2;
                            z10 = obj instanceof C0913l;
                            Object obj5 = obj;
                            if (z10) {
                            }
                            Media media = (Media) obj5;
                            String str = "episodes:v4:anivexa-fast:" + AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(list), ",", null, null, 0, null, null, 62) + ":" + i14;
                            KSerializer serializer = EpisodesResult.Companion.serializer();
                            C12199e0 c12199e0 = new C12199e0(this, i14, media, list, interfaceC5042c3, null);
                            c12196d02.f51477r = this;
                            c12196d02.f51478s = null;
                            c12196d02.f51475p = i14;
                            c12196d02.f51481v = 3;
                            enumC2975a = enumC2975a2;
                            obj2 = null;
                            m857f = this.f51596i.m857f(str, serializer, 7200000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z9, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12199e0, c12196d02);
                            if (m857f == enumC2975a) {
                            }
                        }
                    }
                    return enumC2975a2;
                }
                if (i9 == 1) {
                    AbstractC4759u.m7881Y(obj3);
                    return obj3;
                }
                if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj3);
                        return obj3;
                    }
                    int i15 = c12196d02.f51475p;
                    c12221l1 = (C12221l1) c12196d02.f51477r;
                    AbstractC4759u.m7881Y(obj3);
                    i11 = i15;
                    enumC2975a = enumC2975a2;
                    obj2 = null;
                    c12196d02.f51477r = obj2;
                    c12196d02.f51481v = 4;
                    Object m19437k0 = c12221l1.m19437k0((EpisodesResult) obj3, i11, c12196d02);
                    return m19437k0 != enumC2975a ? enumC2975a : m19437k0;
                }
                boolean z12 = c12196d02.f51476q;
                i10 = c12196d02.f51475p;
                list = c12196d02.f51478s;
                InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) c12196d02.f51477r;
                try {
                    AbstractC4759u.m7881Y(obj3);
                    z9 = z12;
                    interfaceC5042c2 = interfaceC5042c4;
                } catch (Throwable th4) {
                    th = th4;
                    z9 = z12;
                    interfaceC5042c2 = interfaceC5042c4;
                    obj = AbstractC4759u.m7903z(th);
                    int i142 = i10;
                    InterfaceC5042c interfaceC5042c32 = interfaceC5042c2;
                    z10 = obj instanceof C0913l;
                    Object obj52 = obj;
                    if (z10) {
                    }
                    Media media2 = (Media) obj52;
                    String str2 = "episodes:v4:anivexa-fast:" + AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(list), ",", null, null, 0, null, null, 62) + ":" + i142;
                    KSerializer serializer2 = EpisodesResult.Companion.serializer();
                    C12199e0 c12199e02 = new C12199e0(this, i142, media2, list, interfaceC5042c32, null);
                    c12196d02.f51477r = this;
                    c12196d02.f51478s = null;
                    c12196d02.f51475p = i142;
                    c12196d02.f51481v = 3;
                    enumC2975a = enumC2975a2;
                    obj2 = null;
                    m857f = this.f51596i.m857f(str2, serializer2, 7200000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z9, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12199e02, c12196d02);
                    if (m857f == enumC2975a) {
                    }
                }
                obj = (Media) obj3;
                int i1422 = i10;
                InterfaceC5042c interfaceC5042c322 = interfaceC5042c2;
                z10 = obj instanceof C0913l;
                Object obj522 = obj;
                if (z10) {
                    obj522 = null;
                }
                Media media22 = (Media) obj522;
                String str22 = "episodes:v4:anivexa-fast:" + AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(list), ",", null, null, 0, null, null, 62) + ":" + i1422;
                KSerializer serializer22 = EpisodesResult.Companion.serializer();
                C12199e0 c12199e022 = new C12199e0(this, i1422, media22, list, interfaceC5042c322, null);
                c12196d02.f51477r = this;
                c12196d02.f51478s = null;
                c12196d02.f51475p = i1422;
                c12196d02.f51481v = 3;
                enumC2975a = enumC2975a2;
                obj2 = null;
                m857f = this.f51596i.m857f(str22, serializer22, 7200000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z9, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12199e022, c12196d02);
                if (m857f == enumC2975a) {
                    return enumC2975a;
                }
                i11 = i1422;
                obj3 = m857f;
                c12221l1 = this;
                c12196d02.f51477r = obj2;
                c12196d02.f51481v = 4;
                Object m19437k02 = c12221l1.m19437k0((EpisodesResult) obj3, i11, c12196d02);
                if (m19437k02 != enumC2975a) {
                }
            }
        }
        c12196d0 = new C12196d0(this, abstractC3097c);
        C12196d0 c12196d022 = c12196d0;
        Object obj32 = c12196d022.f51479t;
        EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
        i9 = c12196d022.f51481v;
        int i132 = 2;
        List list22 = null;
        boolean z112 = false;
        if (i9 != 0) {
        }
        obj = (Media) obj32;
        int i14222 = i10;
        InterfaceC5042c interfaceC5042c3222 = interfaceC5042c2;
        z10 = obj instanceof C0913l;
        Object obj5222 = obj;
        if (z10) {
        }
        Media media222 = (Media) obj5222;
        String str222 = "episodes:v4:anivexa-fast:" + AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(list), ",", null, null, 0, null, null, 62) + ":" + i14222;
        KSerializer serializer222 = EpisodesResult.Companion.serializer();
        C12199e0 c12199e0222 = new C12199e0(this, i14222, media222, list, interfaceC5042c3222, null);
        c12196d022.f51477r = this;
        c12196d022.f51478s = null;
        c12196d022.f51475p = i14222;
        c12196d022.f51481v = 3;
        enumC2975a = enumC2975a22;
        obj2 = null;
        m857f = this.f51596i.m857f(str222, serializer222, 7200000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z9, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c12199e0222, c12196d022);
        if (m857f == enumC2975a) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:0|1|(2:3|(15:5|6|7|(1:(1:(2:11|12)(2:14|15))(2:16|17))(5:45|(2:49|(2:51|41))|30|(1:43)(3:34|(2:36|(1:38))|39)|(1:41)(1:42))|18|19|(1:21)|22|(1:24)|25|(1:29)|30|(1:32)|43|(0)(0)))|54|6|7|(0)(0)|18|19|(0)|22|(0)|25|(2:27|29)|30|(0)|43|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x003b, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005b, code lost:
    
        r11 = p174U3.AbstractC4759u.m7903z(r11);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19445r(Integer num, Integer num2, AbstractC3097c abstractC3097c) {
        C12202f0 c12202f0;
        EnumC2975a enumC2975a;
        int i8;
        Object m7903z;
        Object obj;
        Throwable m1988a;
        Map map;
        Set set;
        if (abstractC3097c instanceof C12202f0) {
            c12202f0 = (C12202f0) abstractC3097c;
            int i9 = c12202f0.f51512t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12202f0.f51512t = i9 - Integer.MIN_VALUE;
                Object obj2 = c12202f0.f51510r;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c12202f0.f51512t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (num != null && num.intValue() > 0) {
                        C2211P7 c2211p7 = this.f51594g;
                        c12202f0.f51508p = num;
                        c12202f0.f51509q = num2;
                        c12202f0.f51512t = 1;
                        obj2 = c2211p7.m4374b(c12202f0);
                        if (obj2 == enumC2975a) {
                        }
                    }
                    c12202f0.f51508p = null;
                    c12202f0.f51509q = null;
                    c12202f0.f51512t = 2;
                    if (num2 != null || num2.intValue() <= 0) {
                        obj = C1120B.f3914m;
                    } else {
                        ConcurrentHashMap concurrentHashMap = this.f51602o;
                        Object obj3 = concurrentHashMap.get(num2);
                        Object obj4 = obj3;
                        if (obj3 == null) {
                            C7643J m13224e = AbstractC7635F.m13224e(this.f51601n, null, EnumC7633E.f31444n, new C12229o0(this, num2, null), 1);
                            m13224e.mo13205q(new C10004t7(this, num2, m13224e, 3));
                            Object putIfAbsent = concurrentHashMap.putIfAbsent(num2, m13224e);
                            obj4 = m13224e;
                            if (putIfAbsent != null) {
                                obj4 = putIfAbsent;
                            }
                        }
                        InterfaceC7641I interfaceC7641I = (InterfaceC7641I) obj4;
                        ((C7716x0) interfaceC7641I).start();
                        obj = interfaceC7641I.mo13253A(c12202f0);
                    }
                    return obj == enumC2975a ? enumC2975a : obj;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj2);
                    return obj2;
                }
                num2 = c12202f0.f51509q;
                num = c12202f0.f51508p;
                AbstractC4759u.m7881Y(obj2);
                m7903z = (Map) obj2;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    AbstractC1302e.m2715Y(m1988a);
                    C3057n0.f11008a.m5419t("Filler index failed", m1988a);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                map = (Map) m7903z;
                if (map != null && (set = (Set) map.get(num)) != null) {
                    return set;
                }
                c12202f0.f51508p = null;
                c12202f0.f51509q = null;
                c12202f0.f51512t = 2;
                if (num2 != null) {
                }
                obj = C1120B.f3914m;
                if (obj == enumC2975a) {
                }
            }
        }
        c12202f0 = new C12202f0(this, abstractC3097c);
        Object obj22 = c12202f0.f51510r;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c12202f0.f51512t;
        if (i8 != 0) {
        }
        m7903z = (Map) obj22;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
        if (m7903z instanceof C0913l) {
        }
        map = (Map) m7903z;
        if (map != null) {
            return set;
        }
        c12202f0.f51508p = null;
        c12202f0.f51509q = null;
        c12202f0.f51512t = 2;
        if (num2 != null) {
        }
        obj = C1120B.f3914m;
        if (obj == enumC2975a) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(1:(1:(3:13|14|15)(2:17|18))(4:19|20|(1:22)(1:26)|23))(3:27|28|(1:30)(1:31)))(2:33|34))(2:41|(1:43)(2:44|(2:46|25)))|35|(1:37)(1:38)))|51|6|7|(0)(0)|35|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d5, code lost:
    
        if (r10 == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b2, code lost:
    
        if (r10 == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
    
        if (r10 == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x004f, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00df, code lost:
    
        throw r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x004d, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007c, code lost:
    
        p109M4.C3057n0.f11008a.m5419t("Hero backdrops index failed", r10);
        r10 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19446t(Media media, AbstractC3097c abstractC3097c) {
        C12205g0 c12205g0;
        int i8;
        String str;
        if (abstractC3097c instanceof C12205g0) {
            c12205g0 = (C12205g0) abstractC3097c;
            int i9 = c12205g0.f51525s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12205g0.f51525s = i9 - Integer.MIN_VALUE;
                Object obj = c12205g0.f51523q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12205g0.f51525s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String bannerImage = media.getBannerImage();
                    if (bannerImage != null) {
                        return bannerImage;
                    }
                    C2211P7 c2211p7 = this.f51594g;
                    c12205g0.f51522p = media;
                    c12205g0.f51525s = 1;
                    obj = c2211p7.m4375c(c12205g0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else if (i8 == 1) {
                    media = c12205g0.f51522p;
                    AbstractC4759u.m7881Y(obj);
                } else if (i8 == 2) {
                    media = c12205g0.f51522p;
                    AbstractC4759u.m7881Y(obj);
                    String str2 = (String) AbstractC1147p.m2301M0((List) obj);
                    if (str2 != null) {
                        return str2;
                    }
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C12208h0 c12208h0 = new C12208h0(null, media, this);
                    c12205g0.f51522p = media;
                    c12205g0.f51525s = 3;
                    obj = AbstractC7635F.m13216H(executorC10362d, c12208h0, c12205g0);
                } else {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return AbstractC1147p.m2301M0((List) obj);
                    }
                    media = c12205g0.f51522p;
                    AbstractC4759u.m7881Y(obj);
                    C2516lc c2516lc = (C2516lc) obj;
                    c12205g0.f51522p = null;
                    c12205g0.f51525s = 4;
                    obj = AbstractC7049p.m12354c1("") ? C1157z.f3959m : AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2711zb(this.f51595h, media, c2516lc, null), c12205g0);
                }
                str = (String) ((Map) obj).get(new Integer(media.getId()));
                if (str == null) {
                    return str;
                }
                int id = media.getId();
                c12205g0.f51522p = media;
                c12205g0.f51525s = 2;
                obj = this.f51598k.m4748d(id, c12205g0);
            }
        }
        c12205g0 = new C12205g0(this, abstractC3097c);
        Object obj2 = c12205g0.f51523q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12205g0.f51525s;
        if (i8 != 0) {
        }
        str = (String) ((Map) obj2).get(new Integer(media.getId()));
        if (str == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x003d  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19447u(boolean z8, Long l8, AbstractC3097c abstractC3097c) {
        C12211i0 c12211i0;
        int i8;
        Object m857f;
        boolean z9;
        try {
            if (abstractC3097c instanceof C12211i0) {
                c12211i0 = (C12211i0) abstractC3097c;
                int i9 = c12211i0.f51549s;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12211i0.f51549s = i9 - Integer.MIN_VALUE;
                    C12211i0 c12211i02 = c12211i0;
                    Object obj = c12211i02.f51547q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c12211i02.f51549s;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        boolean m19401s = m19401s();
                        C2349a m7646h = AbstractC4587d.m7646h();
                        C0358t c0358t = this.f51596i;
                        String str = "home:v4:" + m7646h.m4492a() + "-" + m7646h.m4493b() + ":" + (m19401s ? "sfw" : "all");
                        KSerializer serializer = HomeCollections.Companion.serializer();
                        C12214j0 c12214j0 = new C12214j0(this, m7646h, m19401s, null);
                        c12211i02.f51546p = m19401s;
                        c12211i02.f51549s = 1;
                        m857f = c0358t.m857f(str, serializer, 1800000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z8, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : l8, c12214j0, c12211i02);
                        if (m857f == enumC2975a) {
                            return enumC2975a;
                        }
                        z9 = m19401s;
                        obj = m857f;
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z9 = c12211i02.f51546p;
                        AbstractC4759u.m7881Y(obj);
                    }
                    HomeCollections homeCollections = (HomeCollections) obj;
                    if (z9) {
                        return homeCollections;
                    }
                    List<Media> spotlight = homeCollections.getSpotlight();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : spotlight) {
                        if (!((Media) obj2).isAdult()) {
                            arrayList.add(obj2);
                        }
                    }
                    List<Media> newest = homeCollections.getNewest();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : newest) {
                        if (!((Media) obj3).isAdult()) {
                            arrayList2.add(obj3);
                        }
                    }
                    List<Media> popular = homeCollections.getPopular();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : popular) {
                        if (!((Media) obj4).isAdult()) {
                            arrayList3.add(obj4);
                        }
                    }
                    List<Media> movies = homeCollections.getMovies();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj5 : movies) {
                        if (!((Media) obj5).isAdult()) {
                            arrayList4.add(obj5);
                        }
                    }
                    List<Media> topRated = homeCollections.getTopRated();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj6 : topRated) {
                        if (!((Media) obj6).isAdult()) {
                            arrayList5.add(obj6);
                        }
                    }
                    List<Media> upcoming = homeCollections.getUpcoming();
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj7 : upcoming) {
                        if (!((Media) obj7).isAdult()) {
                            arrayList6.add(obj7);
                        }
                    }
                    return homeCollections.copy(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6);
                }
            }
            if (i8 != 0) {
            }
            HomeCollections homeCollections2 = (HomeCollections) obj;
            if (z9) {
            }
        } catch (Exception e3) {
            AbstractC1302e.m2715Y(e3);
            throw e3;
        }
        c12211i0 = new C12211i0(this, abstractC3097c);
        C12211i0 c12211i022 = c12211i0;
        Object obj8 = c12211i022.f51547q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12211i022.f51549s;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|(1:(1:(1:(7:11|12|(1:21)|14|(1:16)(1:20)|17|18)(2:22|23))(3:24|25|(5:27|14|(0)(0)|17|18)(3:28|(7:31|12|(0)|14|(0)(0)|17|18)|30)))(4:32|33|34|35))(7:48|49|50|51|52|53|54)|36|37|38))|62|6|(0)(0)|36|37|38|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00aa, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a4, code lost:
    
        if (r0 == r3) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19448w(int i8, boolean z8, Long l8, AbstractC3097c abstractC3097c) {
        C12217k0 c12217k0;
        int i9;
        C12217k0 c12217k02;
        EnumC2975a enumC2975a;
        C0358t c0358t;
        String str;
        KSerializer m16126e0;
        C9912j5 c9912j5;
        C12220l0 c12220l0;
        C12217k0 c12217k03;
        int i10;
        Object m4373a;
        Exception exc;
        C2252S7 c2252s7;
        Exception exc2;
        Media m7928J;
        int i11 = i8;
        if (abstractC3097c instanceof C12217k0) {
            c12217k0 = (C12217k0) abstractC3097c;
            int i12 = c12217k0.f51574t;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c12217k0.f51574t = i12 - Integer.MIN_VALUE;
                Object obj = c12217k0.f51572r;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i9 = c12217k0.f51574t;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    try {
                        c0358t = this.f51596i;
                        str = "anime:v4:" + i11;
                        m16126e0 = AbstractC10108l.m16126e0(Media.Companion.serializer());
                        c9912j5 = new C9912j5(5);
                        c12220l0 = new C12220l0(this, i11, null, 0);
                        c12217k0.f51570p = i11;
                        c12217k0.f51574t = 1;
                        c12217k03 = c12217k0;
                        enumC2975a = enumC2975a2;
                        i10 = 2;
                    } catch (Exception e3) {
                        e = e3;
                        c12217k02 = c12217k0;
                        enumC2975a = enumC2975a2;
                        i10 = 2;
                        AbstractC1302e.m2715Y(e);
                        c12217k02.f51571q = e;
                        c12217k02.f51570p = i11;
                        c12217k02.f51574t = i10;
                        m4373a = this.f51594g.m4373a(i11, c12217k02);
                        if (m4373a != enumC2975a) {
                            exc = e;
                            obj = m4373a;
                            c2252s7 = (C2252S7) obj;
                            if (c2252s7 == null) {
                            }
                        }
                        return enumC2975a;
                    }
                    try {
                        obj = c0358t.m857f(str, m16126e0, 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : z8, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : c9912j5, (r29 & 256) != 0 ? null : l8, c12220l0, c12217k03);
                        c12217k02 = c12217k03;
                    } catch (Exception e8) {
                        e = e8;
                        c12217k02 = c12217k03;
                        AbstractC1302e.m2715Y(e);
                        c12217k02.f51571q = e;
                        c12217k02.f51570p = i11;
                        c12217k02.f51574t = i10;
                        m4373a = this.f51594g.m4373a(i11, c12217k02);
                        if (m4373a != enumC2975a) {
                        }
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i11 = c12217k0.f51570p;
                            exc2 = c12217k0.f51571q;
                            AbstractC4759u.m7881Y(obj);
                            m7928J = (Media) obj;
                            if (m7928J == null) {
                                throw exc2;
                            }
                            C3057n0.f11008a.m5415e("Anime info fallback id=" + i11 + " source=" + (m7928J.getDescription() != null ? "konoha" : "bundled"));
                            return m7928J;
                        }
                        i11 = c12217k0.f51570p;
                        Exception exc3 = c12217k0.f51571q;
                        AbstractC4759u.m7881Y(obj);
                        C12217k0 c12217k04 = c12217k0;
                        exc = exc3;
                        enumC2975a = enumC2975a2;
                        c12217k02 = c12217k04;
                        c2252s7 = (C2252S7) obj;
                        if (c2252s7 == null) {
                            m7928J = AbstractC4802a.m7928J(c2252s7, i11);
                            if (m7928J.getDescription() != null) {
                            }
                            C3057n0.f11008a.m5415e("Anime info fallback id=" + i11 + " source=" + (m7928J.getDescription() != null ? "konoha" : "bundled"));
                            return m7928J;
                        }
                        c12217k02.f51571q = exc;
                        c12217k02.f51570p = i11;
                        c12217k02.f51574t = 3;
                        obj = this.f51597j.m19454c(i11, c12217k02);
                        if (obj != enumC2975a) {
                            exc2 = exc;
                            m7928J = (Media) obj;
                            if (m7928J == null) {
                            }
                            if (m7928J.getDescription() != null) {
                            }
                            C3057n0.f11008a.m5415e("Anime info fallback id=" + i11 + " source=" + (m7928J.getDescription() != null ? "konoha" : "bundled"));
                            return m7928J;
                        }
                        return enumC2975a;
                    }
                    i11 = c12217k0.f51570p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        enumC2975a = enumC2975a2;
                        c12217k02 = c12217k0;
                        i10 = 2;
                    } catch (Exception e9) {
                        e = e9;
                        enumC2975a = enumC2975a2;
                        c12217k02 = c12217k0;
                        i10 = 2;
                        AbstractC1302e.m2715Y(e);
                        c12217k02.f51571q = e;
                        c12217k02.f51570p = i11;
                        c12217k02.f51574t = i10;
                        m4373a = this.f51594g.m4373a(i11, c12217k02);
                        if (m4373a != enumC2975a) {
                        }
                        return enumC2975a;
                    }
                }
                return (Media) obj;
            }
        }
        c12217k0 = new C12217k0(this, abstractC3097c);
        Object obj2 = c12217k0.f51572r;
        EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
        i9 = c12217k0.f51574t;
        if (i9 != 0) {
        }
        return (Media) obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19449x(int i8, AbstractC3097c abstractC3097c) {
        C12232p0 c12232p0;
        int i9;
        Media media;
        Integer idMal;
        if (abstractC3097c instanceof C12232p0) {
            c12232p0 = (C12232p0) abstractC3097c;
            int i10 = c12232p0.f51670r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12232p0.f51670r = i10 - Integer.MIN_VALUE;
                C12232p0 c12232p02 = c12232p0;
                Object obj = c12232p02.f51668p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12232p02.f51670r;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12232p02.f51670r = 1;
                    obj = m19395f(this, i8, false, null, c12232p02, 6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                media = (Media) obj;
                if (media != null || (idMal = media.getIdMal()) == null || idMal.intValue() <= 0) {
                    return null;
                }
                return idMal;
            }
        }
        c12232p0 = new C12232p0(this, abstractC3097c);
        C12232p0 c12232p022 = c12232p0;
        Object obj2 = c12232p022.f51668p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12232p022.f51670r;
        if (i9 != 0) {
        }
        media = (Media) obj2;
        return media != null ? null : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19450y(int i8, ArrayList arrayList, boolean z8, AbstractC3097c abstractC3097c) {
        C12235q0 c12235q0;
        int i9;
        int i10;
        List list;
        boolean z9 = z8;
        if (abstractC3097c instanceof C12235q0) {
            c12235q0 = (C12235q0) abstractC3097c;
            int i11 = c12235q0.f51686u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12235q0.f51686u = i11 - Integer.MIN_VALUE;
                C12235q0 c12235q02 = c12235q0;
                Object obj = c12235q02.f51684s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12235q02.f51686u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str = z9 ? "plan_to_watch" : null;
                    c12235q02.f51682q = arrayList;
                    c12235q02.f51681p = i8;
                    c12235q02.f51683r = z9;
                    c12235q02.f51686u = 1;
                    if (C6507p.m11369w(this.f51593f, i8, null, str, null, arrayList, null, null, false, c12235q02, 234) == enumC2975a) {
                        return enumC2975a;
                    }
                    i10 = i8;
                    list = arrayList;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z9 = c12235q02.f51683r;
                    i10 = c12235q02.f51681p;
                    list = c12235q02.f51682q;
                    AbstractC4759u.m7881Y(obj);
                }
                C3057n0 c3057n0 = C3057n0.f11008a;
                StringBuilder m517r = AbstractC0203L.m517r(i10, list.size(), "MAL tags written malId=", " tags=", " created=");
                m517r.append(z9);
                c3057n0.m5415e(m517r.toString());
                return C0900B.f3255a;
            }
        }
        c12235q0 = new C12235q0(this, abstractC3097c);
        C12235q0 c12235q022 = c12235q0;
        Object obj2 = c12235q022.f51684s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12235q022.f51686u;
        if (i9 != 0) {
        }
        C3057n0 c3057n02 = C3057n0.f11008a;
        StringBuilder m517r2 = AbstractC0203L.m517r(i10, list.size(), "MAL tags written malId=", " tags=", " created=");
        m517r2.append(z9);
        c3057n02.m5415e(m517r2.toString());
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19451z(int i8, boolean z8, AbstractC3097c abstractC3097c) {
        C12238r0 c12238r0;
        int i9;
        int i10;
        boolean z9;
        Media media;
        Integer num;
        Integer num2;
        int i11;
        C2293V8 c2293v8;
        String str;
        String str2;
        int i12;
        Integer num3;
        String str3;
        String str4;
        Integer num4;
        if (abstractC3097c instanceof C12238r0) {
            c12238r0 = (C12238r0) abstractC3097c;
            int i13 = c12238r0.f51699u;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c12238r0.f51699u = i13 - Integer.MIN_VALUE;
                C12238r0 c12238r02 = c12238r0;
                Object obj = c12238r02.f51697s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c12238r02.f51699u;
                C6507p c6507p = this.f51593f;
                C0900B c0900b = C0900B.f3255a;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12238r02.f51694p = i8;
                    c12238r02.f51695q = z8;
                    c12238r02.f51699u = 1;
                    Object m19395f = m19395f(this, i8, false, null, c12238r02, 6);
                    if (m19395f != enumC2975a) {
                        i10 = i8;
                        obj = m19395f;
                        z9 = z8;
                    }
                    return enumC2975a;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 == 3) {
                            int i14 = c12238r02.f51694p;
                            num4 = c12238r02.f51696r;
                            AbstractC4759u.m7881Y(obj);
                            i11 = i14;
                            str4 = ")";
                            str3 = " (id=";
                            C3057n0.f11008a.m5415e("MAL saved sync added malId=" + num4 + str3 + i11 + str4);
                            return c0900b;
                        }
                        if (i9 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i12 = c12238r02.f51694p;
                        num3 = c12238r02.f51696r;
                        AbstractC4759u.m7881Y(obj);
                        str = ")";
                        str2 = " (id=";
                        C3057n0.f11008a.m5415e("MAL saved sync removed malId=" + num3 + str2 + i12 + str);
                        return c0900b;
                    }
                    z9 = c12238r02.f51695q;
                    int i15 = c12238r02.f51694p;
                    Integer num5 = c12238r02.f51696r;
                    AbstractC4759u.m7881Y(obj);
                    i11 = i15;
                    num2 = num5;
                    c2293v8 = (C2293V8) obj;
                    if (z9 || c2293v8 != null) {
                        Integer num6 = num2;
                        str = ")";
                        str2 = " (id=";
                        if (!z9) {
                            if (AbstractC5444k.m9023c(c2293v8 != null ? c2293v8.m4436c() : null, "plan_to_watch")) {
                                int intValue = num6.intValue();
                                c12238r02.f51696r = num6;
                                c12238r02.f51694p = i11;
                                c12238r02.f51699u = 4;
                                if (AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2100H8(c6507p, intValue, null), c12238r02) != enumC2975a) {
                                    i12 = i11;
                                    num3 = num6;
                                    C3057n0.f11008a.m5415e("MAL saved sync removed malId=" + num3 + str2 + i12 + str);
                                    return c0900b;
                                }
                            }
                        }
                        C3057n0.f11008a.m5415e("MAL saved sync no-op malId=" + num6 + str2 + i11 + ") saved=" + z9 + " currentStatus=" + (c2293v8 != null ? c2293v8.m4436c() : null));
                        return c0900b;
                    }
                    int intValue2 = num2.intValue();
                    c12238r02.f51696r = num2;
                    c12238r02.f51694p = i11;
                    c12238r02.f51699u = 3;
                    Integer num7 = num2;
                    str3 = " (id=";
                    str4 = ")";
                    if (C6507p.m11369w(c6507p, intValue2, null, "plan_to_watch", null, null, null, null, false, c12238r02, 250) != enumC2975a) {
                        num4 = num7;
                        C3057n0.f11008a.m5415e("MAL saved sync added malId=" + num4 + str3 + i11 + str4);
                        return c0900b;
                    }
                    return enumC2975a;
                }
                z9 = c12238r02.f51695q;
                i10 = c12238r02.f51694p;
                AbstractC4759u.m7881Y(obj);
                media = (Media) obj;
                if (media != null || (num = media.getIdMal()) == null || num.intValue() <= 0) {
                    num = null;
                }
                if (num != null) {
                    C3057n0.f11008a.m5415e("MAL saved sync skipped id=" + i10 + ": no MAL id on AniList");
                    return c0900b;
                }
                int intValue3 = num.intValue();
                c12238r02.f51696r = num;
                c12238r02.f51694p = i10;
                c12238r02.f51695q = z9;
                c12238r02.f51699u = 2;
                obj = c6507p.m11384p(intValue3, c12238r02);
                if (obj != enumC2975a) {
                    int i16 = i10;
                    num2 = num;
                    i11 = i16;
                    c2293v8 = (C2293V8) obj;
                    if (z9) {
                    }
                    Integer num62 = num2;
                    str = ")";
                    str2 = " (id=";
                    if (!z9) {
                    }
                    if (c2293v8 != null) {
                    }
                    C3057n0.f11008a.m5415e("MAL saved sync no-op malId=" + num62 + str2 + i11 + ") saved=" + z9 + " currentStatus=" + (c2293v8 != null ? c2293v8.m4436c() : null));
                    return c0900b;
                }
                return enumC2975a;
            }
        }
        c12238r0 = new C12238r0(this, abstractC3097c);
        C12238r0 c12238r022 = c12238r0;
        Object obj2 = c12238r022.f51697s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c12238r022.f51699u;
        C6507p c6507p2 = this.f51593f;
        C0900B c0900b2 = C0900B.f3255a;
        if (i9 != 0) {
        }
        media = (Media) obj2;
        if (media != null) {
        }
        num = null;
        if (num != null) {
        }
    }
}

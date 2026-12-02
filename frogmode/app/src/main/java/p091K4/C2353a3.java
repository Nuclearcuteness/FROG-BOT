package p091K4;

import android.os.SystemClock;
import com.anilili.data.model.Media;
import com.anilili.data.model.ProviderData;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;

/* renamed from: K4.a3 */
/* loaded from: classes3.dex */
public final class C2353a3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ ConcurrentHashMap f8463A;

    /* renamed from: B */
    public final /* synthetic */ ConcurrentHashMap f8464B;

    /* renamed from: C */
    public final /* synthetic */ Set f8465C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5042c f8466D;

    /* renamed from: E */
    public final /* synthetic */ Media f8467E;

    /* renamed from: F */
    public final /* synthetic */ int f8468F;

    /* renamed from: G */
    public final /* synthetic */ ConcurrentHashMap f8469G;

    /* renamed from: q */
    public C2660w2 f8470q;

    /* renamed from: r */
    public long f8471r;

    /* renamed from: s */
    public int f8472s;

    /* renamed from: t */
    public /* synthetic */ Object f8473t;

    /* renamed from: u */
    public final /* synthetic */ boolean f8474u;

    /* renamed from: v */
    public final /* synthetic */ C2382c4 f8475v;

    /* renamed from: w */
    public final /* synthetic */ String f8476w;

    /* renamed from: x */
    public final /* synthetic */ int f8477x;

    /* renamed from: y */
    public final /* synthetic */ Map f8478y;

    /* renamed from: z */
    public final /* synthetic */ long f8479z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2353a3(boolean z8, C2382c4 c2382c4, String str, int i8, Map map, long j8, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, Set set, InterfaceC5042c interfaceC5042c, Media media, int i9, ConcurrentHashMap concurrentHashMap3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8474u = z8;
        this.f8475v = c2382c4;
        this.f8476w = str;
        this.f8477x = i8;
        this.f8478y = map;
        this.f8479z = j8;
        this.f8463A = concurrentHashMap;
        this.f8464B = concurrentHashMap2;
        this.f8465C = set;
        this.f8466D = interfaceC5042c;
        this.f8467E = media;
        this.f8468F = i9;
        this.f8469G = concurrentHashMap3;
    }

    /* renamed from: s */
    public static Integer m4494s(Object obj, Object obj2) {
        return (Integer) C2326Y2.f8398u.mo3i(obj, obj2);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2353a3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2353a3 c2353a3 = new C2353a3(this.f8474u, this.f8475v, this.f8476w, this.f8477x, this.f8478y, this.f8479z, this.f8463A, this.f8464B, this.f8465C, this.f8466D, this.f8467E, this.f8468F, this.f8469G, interfaceC2717d);
        c2353a3.f8473t = obj;
        return c2353a3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00bd A[Catch: CancellationException -> 0x0039, Exception -> 0x00a9, TRY_ENTER, TryCatch #1 {Exception -> 0x00a9, blocks: (B:8:0x009e, B:10:0x00a2, B:11:0x00b0, B:14:0x00bd, B:16:0x00e0, B:17:0x00e7, B:20:0x0121, B:79:0x0088), top: B:78:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0121 A[Catch: CancellationException -> 0x0039, Exception -> 0x00a9, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a9, blocks: (B:8:0x009e, B:10:0x00a2, B:11:0x00b0, B:14:0x00bd, B:16:0x00e0, B:17:0x00e7, B:20:0x0121, B:79:0x0088), top: B:78:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01c8 A[Catch: CancellationException -> 0x0039, Exception -> 0x014f, TRY_LEAVE, TryCatch #0 {Exception -> 0x014f, blocks: (B:22:0x013a, B:24:0x0194, B:26:0x0198, B:32:0x01c2, B:34:0x01c8, B:41:0x01be, B:53:0x0158, B:56:0x0174), top: B:18:0x011f }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0119  */
    /* JADX WARN: Type inference failed for: r13v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v9, types: [int] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        ?? r62;
        String str2;
        char c6;
        String str3;
        long elapsedRealtime;
        C2660w2 m4542e;
        String str4;
        Object m4544g;
        C2328Y4 c2328y4;
        C2328Y4 c2328y42;
        C2382c4 c2382c4;
        long j8;
        C2328Y4 c2328y43;
        InterfaceC5042c interfaceC5042c;
        Object m7903z;
        Throwable m1988a;
        String str5 = "Native episode catalog timeout provider=";
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8472s;
        C2382c4 c2382c42 = this.f8475v;
        long j9 = this.f8479z;
        ?? r13 = this.f8477x;
        String str6 = this.f8476w;
        try {
            try {
                try {
                    if (i8 == 0) {
                        c6 = 2;
                        AbstractC4759u.m7881Y(obj);
                        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f8473t;
                        str3 = "Catalog partial delivery failed provider=";
                        elapsedRealtime = SystemClock.elapsedRealtime();
                        m4542e = this.f8474u ? null : C2382c4.m4542e(c2382c42, str6, r13, this.f8478y);
                        if (m4542e != null) {
                            c2328y4 = m4542e.f9522a;
                            str = " id=";
                            str4 = r13;
                            str2 = str6;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            if (m4542e == null) {
                                String str7 = m4542e.f9523b;
                                ConcurrentHashMap concurrentHashMap = this.f8463A;
                                c2382c4 = c2382c42;
                                c2328y42 = c2328y4;
                                Integer num = new Integer(1);
                                C2326Y2 c2326y2 = C2326Y2.f8398u;
                                j8 = j9;
                                ConcurrentMap$EL.merge(concurrentHashMap, str7, num, new C2313X2(0));
                                if (str7.equals("seed")) {
                                    this.f8464B.put(str2, m4542e.f9522a);
                                }
                                C3057n0 c3057n0 = C3057n0.f11008a;
                                C0911j c0911j = new C0911j("provider", str2);
                                C0911j c0911j2 = new C0911j("tookMs", new Long(elapsedRealtime2));
                                C0911j c0911j3 = new C0911j("tier", str7);
                                C0911j[] c0911jArr = new C0911j[3];
                                c0911jArr[0] = c0911j;
                                c0911jArr[1] = c0911j2;
                                c0911jArr[c6] = c0911j3;
                                C3057n0.m5402f(c3057n0, "catalog", "catalog.availability.hit", AbstractC1125G.m2226e0(c0911jArr), 8);
                            } else {
                                c2328y42 = c2328y4;
                                c2382c4 = c2382c42;
                                j8 = j9;
                            }
                            if (c2328y42 != null) {
                                Set set = this.f8465C;
                                AbstractC5444k.m9025e(set);
                                set.add(str2);
                                C3057n0 c3057n02 = C3057n0.f11008a;
                                ?? sb = new StringBuilder("Native episode catalog timeout provider=");
                                sb.append(str2);
                                sb.append(str);
                                ?? r63 = str4;
                                sb.append(r63);
                                sb.append(" afterMs=");
                                sb.append(j8);
                                c3057n02.m5415e(sb.toString());
                                str5 = r63;
                            } else {
                                long j10 = j8;
                                String str8 = str4;
                                str5 = str8;
                                if (m4542e == null) {
                                    C3057n0 c3057n03 = C3057n0.f11008a;
                                    C0911j c0911j4 = new C0911j("provider", str2);
                                    C0911j c0911j5 = new C0911j("tookMs", new Long(elapsedRealtime2));
                                    C0911j c0911j6 = new C0911j("waitedForLane", Boolean.valueOf(elapsedRealtime2 >= j10));
                                    C0911j[] c0911jArr2 = new C0911j[3];
                                    c0911jArr2[0] = c0911j4;
                                    c0911jArr2[1] = c0911j5;
                                    c0911jArr2[c6] = c0911j6;
                                    C3057n0.m5402f(c3057n03, "catalog", "catalog.provider", AbstractC1125G.m2226e0(c0911jArr2), 8);
                                    str5 = str8;
                                }
                            }
                            if (c2328y42 != null || (interfaceC5042c = this.f8466D) == null) {
                                c2328y43 = c2328y42;
                            } else {
                                Media media = this.f8467E;
                                try {
                                    c2328y43 = c2328y42;
                                    try {
                                        C2382c4 c2382c43 = c2382c4;
                                        interfaceC5042c.mo350c(new ProviderData(str2, C2382c4.m4537a(c2382c43, str2, media, "sub", c2328y43.f8404a), C2382c4.m4537a(c2382c43, str2, media, "dub", c2328y43.f8405b)));
                                        m7903z = C0900B.f3255a;
                                    } catch (Throwable th) {
                                        th = th;
                                        m7903z = AbstractC4759u.m7903z(th);
                                        m1988a = C0914m.m1988a(m7903z);
                                        if (m1988a != null) {
                                        }
                                        return c2328y43;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    c2328y43 = c2328y42;
                                }
                                m1988a = C0914m.m1988a(m7903z);
                                if (m1988a != null) {
                                    C3057n0.f11008a.m5419t(str3 + str2, m1988a);
                                }
                            }
                            return c2328y43;
                        }
                        try {
                        } catch (Exception e3) {
                            e = e3;
                            r62 = r13;
                            str2 = str6;
                            str = " id=";
                        }
                        try {
                            C2660w2 c2660w2 = m4542e;
                            str = " id=";
                            str4 = r13;
                            str2 = str6;
                            try {
                                C2339Z2 c2339z2 = new C2339Z2(c2382c42, this.f8476w, this.f8467E, this.f8468F, null, 0);
                                this.f8473t = interfaceC7631D;
                                this.f8470q = c2660w2;
                                this.f8471r = elapsedRealtime;
                                this.f8472s = 1;
                                j9 = j9;
                                m4544g = C2382c4.m4544g(c2382c42, j9, c2339z2, this);
                                if (m4544g == enumC2975a) {
                                    return enumC2975a;
                                }
                                m4542e = c2660w2;
                            } catch (Exception e8) {
                                e = e8;
                                r62 = str4;
                                C3057n0.f11008a.m5419t("Native episode catalog failed provider=" + str2 + str + r62, e);
                                return null;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            str2 = str6;
                            str = " id=";
                            r62 = r13;
                            C3057n0.f11008a.m5419t("Native episode catalog failed provider=" + str2 + str + r62, e);
                            return null;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        long j11 = this.f8471r;
                        m4542e = this.f8470q;
                        c6 = 2;
                        AbstractC4759u.m7881Y(obj);
                        m4544g = obj;
                        str3 = "Catalog partial delivery failed provider=";
                        elapsedRealtime = j11;
                        str = " id=";
                        str4 = r13;
                        str2 = str6;
                    }
                    if (c2328y42 != null) {
                    }
                    if (c2328y42 != null) {
                    }
                    c2328y43 = c2328y42;
                    return c2328y43;
                } catch (Exception e10) {
                    e = e10;
                    r62 = str5;
                    C3057n0.f11008a.m5419t("Native episode catalog failed provider=" + str2 + str + r62, e);
                    return null;
                }
                C2328Y4 c2328y44 = (C2328Y4) m4544g;
                if (c2328y44 != null) {
                    this.f8469G.put(str2, c2328y44);
                    c2328y4 = c2328y44;
                } else {
                    c2328y4 = null;
                }
                long elapsedRealtime22 = SystemClock.elapsedRealtime() - elapsedRealtime;
                if (m4542e == null) {
                }
            } catch (CancellationException e11) {
                throw e11;
            }
        } catch (Exception e12) {
            e = e12;
            str = " id=";
            r62 = r13;
            str2 = str6;
        }
    }
}

package p031D4;

import android.os.SystemClock;
import com.anilili.MiruroApp;
import com.frogmode.skeleton.R;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import p005A4.C0158f;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p085J7.AbstractC1957d;
import p100L4.C2880c2;
import p100L4.EnumC2929q;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p375q7.C10725c;
import p449z7.C12470D;

/* renamed from: D4.L */
/* loaded from: classes.dex */
public final class C0598L {

    /* renamed from: a */
    public static final C0598L f2128a = new C0598L();

    /* renamed from: b */
    public static final C10207e f2129b = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: c */
    public static final C10725c f2130c = new C10725c();

    /* renamed from: d */
    public static String f2131d;

    /* renamed from: e */
    public static volatile boolean f2132e;

    /* renamed from: f */
    public static volatile C0610Y f2133f;

    /* renamed from: g */
    public static volatile long f2134g;

    /* renamed from: h */
    public static volatile C0633v f2135h;

    /* renamed from: i */
    public static volatile String f2136i;

    /* renamed from: j */
    public static volatile long f2137j;

    /* renamed from: k */
    public static volatile long f2138k;

    /* renamed from: l */
    public static int f2139l;

    /* renamed from: m */
    public static long f2140m;

    /* renamed from: n */
    public static C7636F0 f2141n;

    /* renamed from: o */
    public static C7636F0 f2142o;

    /* renamed from: p */
    public static boolean f2143p;

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d0, code lost:
    
        if (r0 == r7) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x008b, code lost:
    
        if (r0 == r7) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x011e -> B:13:0x011f). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1449a(C0610Y c0610y, AbstractC3097c abstractC3097c) {
        C0595I c0595i;
        int i8;
        char c6;
        C0610Y c0610y2;
        String str;
        String str2;
        C0610Y c0610y3;
        String str3;
        C12470D c12470d;
        JSONObject m4077l;
        String str4;
        C0610Y c0610y4;
        String str5;
        int i9;
        int i10;
        if (abstractC3097c instanceof C0595I) {
            c0595i = (C0595I) abstractC3097c;
            int i11 = c0595i.f2121x;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0595i.f2121x = i11 - Integer.MIN_VALUE;
                Object obj = c0595i.f2120w;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0595i.f2121x;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    c6 = 0;
                    AbstractC4759u.m7881Y(obj);
                    C0624m c0624m = C0624m.f2214a;
                    c0610y2 = c0610y;
                    c0595i.f2113p = c0610y2;
                    c0595i.f2121x = 1;
                    obj = c0624m.m1481e(c0595i);
                } else if (i8 == 1) {
                    c6 = 0;
                    c0610y2 = c0595i.f2113p;
                    AbstractC4759u.m7881Y(obj);
                } else if (i8 == 2) {
                    c6 = 0;
                    String str6 = c0595i.f2114q;
                    C0610Y c0610y5 = c0595i.f2113p;
                    AbstractC4759u.m7881Y(obj);
                    c0610y3 = c0610y5;
                    str2 = str6;
                    str3 = (String) obj;
                    String str7 = !c0610y3.m1466e() ? "paused" : "icon";
                    C0617f c0617f = C0617f.f2191a;
                    c12470d = AbstractC10102f.f43270b;
                    if (c12470d != null) {
                        AbstractC5444k.m9032l("httpClient");
                        throw null;
                    }
                    c0595i.f2113p = c0610y3;
                    c0595i.f2114q = str2;
                    c0595i.f2115r = str3;
                    c0595i.f2121x = 3;
                    obj = c0617f.m1469a(str7, c12470d, c0595i);
                } else {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i9 = c0595i.f2119v;
                        int i12 = c0595i.f2118u;
                        i10 = c0595i.f2117t;
                        m4077l = c0595i.f2116s;
                        c6 = 0;
                        str5 = c0595i.f2115r;
                        str4 = c0595i.f2114q;
                        c0610y4 = c0595i.f2113p;
                        AbstractC4759u.m7881Y(obj);
                        char c8 = 1;
                        C0633v c0633v = (C0633v) obj;
                        if (c0633v != null) {
                            if (c0633v.m1492g(m4077l)) {
                                f2136i = c0610y4.m1464c();
                                f2137j = c0610y4.m1467f();
                                f2138k = SystemClock.elapsedRealtime();
                                C3057n0 c3057n0 = C3057n0.f11008a;
                                C0911j c0911j = new C0911j("paused", Boolean.valueOf(c0610y4.m1466e()));
                                String m1465d = c0610y4.m1465d();
                                if (m1465d == null) {
                                    m1465d = "none";
                                }
                                C0911j c0911j2 = new C0911j("episode", m1465d);
                                C0911j c0911j3 = new C0911j("hasCover", Boolean.valueOf(str5 != null));
                                C0911j c0911j4 = new C0911j("retried", Boolean.valueOf(i9 > 0));
                                C0911j[] c0911jArr = new C0911j[4];
                                c0911jArr[c6] = c0911j;
                                c0911jArr[c8] = c0911j2;
                                c0911jArr[2] = c0911j3;
                                c0911jArr[3] = c0911j4;
                                C3057n0.m5402f(c3057n0, "discord", "presence.published", AbstractC1125G.m2226e0(c0911jArr), 8);
                                return c0900b;
                            }
                            i9 = i12 + 1;
                            if (i9 < i10) {
                                C3057n0.m5402f(C3057n0.f11008a, "discord", "presence.publish_failed", null, 12);
                                return c0900b;
                            }
                            C0598L c0598l = f2128a;
                            boolean z8 = i9 > 0;
                            c0595i.f2113p = c0610y4;
                            c0595i.f2114q = str4;
                            c0595i.f2115r = str5;
                            c0595i.f2116s = m4077l;
                            c0595i.f2117t = i10;
                            c0595i.f2118u = i9;
                            c0595i.f2119v = i9;
                            c8 = 1;
                            c0595i.f2121x = 4;
                            obj = c0598l.m1451b(str4, z8, c0595i);
                            if (obj != enumC2975a) {
                                i12 = i9;
                                C0633v c0633v2 = (C0633v) obj;
                                if (c0633v2 != null) {
                                }
                            }
                            return enumC2975a;
                        }
                        return c0900b;
                    }
                    c6 = 0;
                    str3 = c0595i.f2115r;
                    str2 = c0595i.f2114q;
                    c0610y3 = c0595i.f2113p;
                    AbstractC4759u.m7881Y(obj);
                    String str8 = str3;
                    C0610Y c0610y6 = c0610y3;
                    String str9 = (String) obj;
                    String m5220b = ((EnumC2929q) ((C9528m0) C2880c2.f10340x0.f40064m).getValue()).m5220b();
                    long currentTimeMillis = System.currentTimeMillis();
                    String str10 = f2131d;
                    if (str10 == null) {
                        AbstractC5444k.m9032l("appName");
                        throw null;
                    }
                    m4077l = AbstractC1957d.m4077l(c0610y6, str10, str8, str9, m5220b, currentTimeMillis);
                    str4 = str2;
                    c0610y4 = c0610y6;
                    str5 = str8;
                    i9 = 0;
                    i10 = 2;
                    if (i9 < i10) {
                    }
                }
                str = (String) obj;
                if (str != null) {
                    C0617f c0617f2 = C0617f.f2191a;
                    String m1463b = c0610y2.m1463b();
                    C12470D c12470d2 = AbstractC10102f.f43270b;
                    if (c12470d2 == null) {
                        AbstractC5444k.m9032l("httpClient");
                        throw null;
                    }
                    c0595i.f2113p = c0610y2;
                    c0595i.f2114q = str;
                    c0595i.f2121x = 2;
                    Object m1470b = c0617f2.m1470b(str, m1463b, c12470d2, c0595i);
                    if (m1470b != enumC2975a) {
                        str2 = str;
                        obj = m1470b;
                        c0610y3 = c0610y2;
                        str3 = (String) obj;
                        if (!c0610y3.m1466e()) {
                        }
                        C0617f c0617f3 = C0617f.f2191a;
                        c12470d = AbstractC10102f.f43270b;
                        if (c12470d != null) {
                        }
                    }
                    return enumC2975a;
                }
                return c0900b;
            }
        }
        c0595i = new C0595I(abstractC3097c);
        Object obj2 = c0595i.f2120w;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0595i.f2121x;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        str = (String) obj2;
        if (str != null) {
        }
        return c0900b2;
    }

    /* renamed from: c */
    public static void m1450c(MiruroApp miruroApp) {
        f2131d = miruroApp.getString(R.string.brand_name);
        C0590D c0590d = new C0590D(2, null);
        C10207e c10207e = f2129b;
        AbstractC7635F.m13243x(c10207e, null, null, c0590d, 3);
        AbstractC7635F.m13243x(c10207e, null, null, new C0592F(2, null), 3);
        AbstractC7635F.m13243x(c10207e, null, null, new C0594H(), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r10v6, types: [E6.l] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1451b(String str, boolean z8, AbstractC3097c abstractC3097c) {
        C0587A c0587a;
        int i8;
        Throwable th;
        C0633v c0633v;
        C0633v c0633v2;
        Throwable m1988a;
        if (abstractC3097c instanceof C0587A) {
            c0587a = (C0587A) abstractC3097c;
            int i9 = c0587a.f2105s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0587a.f2105s = i9 - Integer.MIN_VALUE;
                Object obj = c0587a.f2103q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0587a.f2105s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0633v c0633v3 = f2135h;
                    if (c0633v3 != null) {
                        if (!z8 && c0633v3.m1489d()) {
                            return c0633v3;
                        }
                        c0633v3.m1487b();
                        f2135h = null;
                    }
                    if (SystemClock.elapsedRealtime() < f2140m) {
                        return null;
                    }
                    C12470D c12470d = AbstractC10102f.f43270b;
                    if (c12470d == null) {
                        AbstractC5444k.m9032l("httpClient");
                        throw null;
                    }
                    C0633v c0633v4 = new C0633v(c12470d);
                    c0633v4.m1493h(new C0158f(1, c0633v4));
                    try {
                        c0587a.f2102p = c0633v4;
                        c0587a.f2105s = 1;
                        if (c0633v4.m1488c(str, c0587a) == enumC2975a) {
                            return enumC2975a;
                        }
                        c0633v = c0633v4;
                    } catch (Throwable th2) {
                        th = th2;
                        c0633v = c0633v4;
                        ?? m7903z = AbstractC4759u.m7903z(th);
                        c0633v2 = c0633v;
                        c0633v = m7903z;
                        m1988a = C0914m.m1988a(c0633v);
                        if (m1988a != null) {
                        }
                        if (c0633v instanceof C0913l) {
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0633v = c0587a.f2102p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        ?? m7903z2 = AbstractC4759u.m7903z(th);
                        c0633v2 = c0633v;
                        c0633v = m7903z2;
                        m1988a = C0914m.m1988a(c0633v);
                        if (m1988a != null) {
                        }
                        if (c0633v instanceof C0913l) {
                        }
                    }
                }
                f2135h = c0633v;
                f2139l = 0;
                f2140m = 0L;
                c0633v2 = c0633v;
                m1988a = C0914m.m1988a(c0633v);
                if (m1988a != null) {
                    if (m1988a instanceof CancellationException) {
                        throw m1988a;
                    }
                    try {
                        c0633v2.m1487b();
                    } catch (Throwable th4) {
                        AbstractC4759u.m7903z(th4);
                    }
                    int i10 = f2139l;
                    f2139l = i10 + 1;
                    if (i10 > 6) {
                        i10 = 6;
                    }
                    long j8 = 5000 << i10;
                    if (j8 > 300000) {
                        j8 = 300000;
                    }
                    f2140m = SystemClock.elapsedRealtime() + j8;
                    C3057n0.f11008a.m5419t("Discord gateway connection failed attempt=" + f2139l + " retryInMs=" + j8, m1988a);
                }
                if (c0633v instanceof C0913l) {
                    return c0633v;
                }
                return null;
            }
        }
        c0587a = new C0587A(this, abstractC3097c);
        Object obj2 = c0587a.f2103q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0587a.f2105s;
        if (i8 != 0) {
        }
        f2135h = c0633v;
        f2139l = 0;
        f2140m = 0L;
        c0633v2 = c0633v;
        m1988a = C0914m.m1988a(c0633v);
        if (m1988a != null) {
        }
        if (c0633v instanceof C0913l) {
        }
    }

    /* renamed from: d */
    public final void m1452d() {
        long elapsedRealtime = SystemClock.elapsedRealtime() - f2138k;
        long j8 = 0;
        if (f2138k != 0) {
            long j9 = 5000 - elapsedRealtime;
            if (j9 >= 0) {
                j8 = j9;
            }
        }
        synchronized (this) {
            if (f2143p) {
                return;
            }
            C7636F0 c7636f0 = f2142o;
            if (c7636f0 != null) {
                c7636f0.mo13203c(null);
            }
            f2142o = AbstractC7635F.m13243x(f2129b, null, null, new C0596J(j8, null), 3);
        }
    }

    /* renamed from: e */
    public final void m1453e() {
        synchronized (this) {
            C7636F0 c7636f0 = f2141n;
            if (c7636f0 != null) {
                c7636f0.mo13203c(null);
            }
            f2141n = null;
            C7636F0 c7636f02 = f2142o;
            if (c7636f02 != null) {
                c7636f02.mo13203c(null);
            }
            f2142o = null;
        }
        f2133f = null;
        f2136i = null;
        f2138k = 0L;
        AbstractC7635F.m13243x(f2129b, null, null, new C0597K(2, null), 3);
    }
}

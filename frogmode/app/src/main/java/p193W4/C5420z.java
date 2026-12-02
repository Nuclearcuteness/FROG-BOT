package p193W4;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import p016B7.AbstractC0387c;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p050F6.C1119A;
import p050F6.C1157z;
import p068H7.C1497g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.format.DateTimeFormatter;
import p333m0.AbstractC10108l;
import p423w7.C11837A;
import p423w7.C11869z;
import p449z7.AbstractC12474H;
import p449z7.C12468B;
import p449z7.C12472F;
import p449z7.C12473G;
import p449z7.C12481b;
import p449z7.C12503x;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: W4.z */
/* loaded from: classes3.dex */
public final class C5420z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f22043q;

    /* renamed from: r */
    public Object f22044r;

    /* renamed from: s */
    public String f22045s;

    /* renamed from: t */
    public int f22046t;

    /* renamed from: u */
    public /* synthetic */ Object f22047u;

    /* renamed from: v */
    public final /* synthetic */ String f22048v;

    /* renamed from: w */
    public final /* synthetic */ long f22049w;

    /* renamed from: x */
    public final /* synthetic */ SharedPreferences f22050x;

    /* renamed from: y */
    public final /* synthetic */ LocalDate f22051y;

    /* renamed from: z */
    public final /* synthetic */ Context f22052z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5420z(String str, long j8, SharedPreferences sharedPreferences, LocalDate localDate, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22048v = str;
        this.f22049w = j8;
        this.f22050x = sharedPreferences;
        this.f22051y = localDate;
        this.f22052z = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5420z) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5420z c5420z = new C5420z(this.f22048v, this.f22049w, this.f22050x, this.f22051y, this.f22052z, interfaceC2717d);
        c5420z.f22047u = obj;
        return c5420z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0265 A[Catch: all -> 0x0283, TryCatch #0 {all -> 0x0283, blocks: (B:36:0x025e, B:39:0x026b, B:40:0x0272, B:41:0x0265, B:44:0x0288, B:48:0x0259), top: B:47:0x0259 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.Object, java.util.Map] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        ?? r3;
        String str;
        LocalDate localDate;
        Context context;
        String str2;
        C1119A c1119a;
        String str3;
        C1119A c1119a2;
        Object m8742a;
        String str4;
        String str5;
        LocalDate localDate2;
        Object obj2;
        String str6;
        Object m8742a2;
        String str7;
        List m8747a;
        C11869z c11869z;
        C1119A c1119a3;
        Object m8742a3;
        C11869z c11869z2;
        C1119A c1119a4;
        Object m7903z;
        Throwable m1988a;
        Throwable m1988a2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22046t;
        C1119A c1119a5 = C1119A.f3913m;
        String str8 = this.f22048v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            r3 = this.f22050x;
            try {
                try {
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                r3 = str8;
            }
            if (this.f22049w < r3.getLong("retry:" + str8, 0L)) {
                throw new IllegalStateException((str8 + " is cooling down").toString());
            }
            boolean m9023c = AbstractC5444k.m9023c(str8, "MangaDex");
            localDate = this.f22051y;
            context = this.f22052z;
            if (m9023c) {
                try {
                    Instant instant = localDate.atStartOfDay(ZoneId.systemDefault()).toInstant();
                    boolean equals = localDate.equals(LocalDate.now());
                    boolean z8 = localDate.compareTo((ChronoLocalDate) LocalDate.now()) > 0;
                    c1119a = c1119a5;
                    C12504y c12504y = new C12504y();
                    boolean z9 = z8;
                    c12504y.m19782i(null, "https://api.mangadex.org/chapter");
                    C12504y m19791f = c12504y.m19777d().m19791f();
                    m19791f.m19776c("limit", "40");
                    m19791f.m19776c("translatedLanguage[]", "en");
                    m19791f.m19776c("contentRating[]", "safe");
                    str3 = "includes[]";
                    m19791f.m19776c(str3, "manga");
                    m19791f.m19776c(str3, "scanlation_group");
                    m19791f.m19776c("order[publishAt]", equals ? "desc" : "asc");
                    m19791f.m19776c("includeFutureUpdates", z9 ? "1" : "0");
                    m19791f.m19776c("includeFuturePublishAt", z9 ? "1" : "0");
                    m19791f.m19776c("publishAtSince", DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ss").withZone(ZoneOffset.UTC).format(instant));
                    C12505z m19777d = m19791f.m19777d();
                    C5253C c5253c = C5253C.f21161a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C12503x c12503x = new C12503x((String[]) new ArrayList(20).toArray(new String[0]));
                    byte[] bArr = AbstractC0387c.f1313a;
                    if (linkedHashMap.isEmpty()) {
                        c1119a2 = c1119a;
                    } else {
                        ?? unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
                        AbstractC5444k.m9027g(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
                        c1119a2 = unmodifiableMap;
                    }
                    C1497g c1497g = new C1497g(m19777d, "GET", c12503x, null, c1119a2);
                    this.f22047u = str8;
                    this.f22043q = localDate;
                    this.f22044r = context;
                    this.f22045s = str8;
                    this.f22046t = 1;
                    m8742a = C5253C.m8742a(context, str8, c1497g, this);
                    if (m8742a != enumC2975a) {
                        str4 = str8;
                        str5 = str4;
                        localDate2 = localDate;
                        C11869z c11869z3 = (C11869z) m8742a;
                        m8747a = AbstractC5256D.m8747a(c11869z3);
                        if (m8747a.isEmpty()) {
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str2 = str8;
                    str = str2;
                    r3 = str;
                    obj2 = AbstractC4759u.m7903z(th);
                    str6 = r3;
                    m1988a2 = C0914m.m1988a(obj2);
                    if (m1988a2 != null) {
                    }
                    return new C0911j(str, new C0914m(obj2));
                }
            } else {
                str2 = str8;
                try {
                } catch (Throwable th4) {
                    th = th4;
                    r3 = str2;
                    str = r3;
                    obj2 = AbstractC4759u.m7903z(th);
                    str6 = r3;
                    m1988a2 = C0914m.m1988a(obj2);
                    if (m1988a2 != null) {
                    }
                    return new C0911j(str, new C0914m(obj2));
                }
                if (localDate.compareTo((ChronoLocalDate) LocalDate.now(AbstractC5275J0.f21304a)) > 0) {
                    try {
                        obj2 = C1157z.f3959m;
                        str = str2;
                        str6 = str;
                    } catch (Throwable th5) {
                        th = th5;
                        str = str2;
                        r3 = str;
                        obj2 = AbstractC4759u.m7903z(th);
                        str6 = r3;
                        m1988a2 = C0914m.m1988a(obj2);
                        if (m1988a2 != null) {
                        }
                        return new C0911j(str, new C0914m(obj2));
                    }
                    m1988a2 = C0914m.m1988a(obj2);
                    if (m1988a2 != null) {
                    }
                    return new C0911j(str, new C0914m(obj2));
                }
                C11837A c11837a = new C11837A();
                AbstractC10108l.m16139r0(c11837a, "start_date", localDate.toString());
                AbstractC10108l.m16139r0(c11837a, "end_date", localDate.toString());
                AbstractC10108l.m16138q0(c11837a, "page", new Integer(1));
                AbstractC10108l.m16138q0(c11837a, "perpage", new Integer(40));
                AbstractC10108l.m16139r0(c11837a, "orderby", "date");
                AbstractC10108l.m16139r0(c11837a, "asc", "desc");
                AbstractC10108l.m16137p0(c11837a, "include_metadata", Boolean.TRUE);
                String c11869z4 = c11837a.m19033a().toString();
                Pattern pattern = C12468B.f52508d;
                C12473G m19748d = C12481b.m19748d(c11869z4, AbstractC12474H.m19727g("application/json"));
                C5253C c5253c2 = C5253C.f21161a;
                C12472F c12472f = new C12472F();
                c12472f.m19719i("https://api.mangaupdates.com/v1/releases/search");
                c12472f.m19717g("POST", m19748d);
                C1497g m19712b = c12472f.m19712b();
                this.f22047u = localDate;
                String str9 = str2;
                this.f22043q = str9;
                this.f22046t = 3;
                m8742a2 = C5253C.m8742a(context, str9, m19712b, this);
                if (m8742a2 != enumC2975a) {
                    str = str9;
                    r3 = str9;
                    obj2 = AbstractC5256D.m8751e((C11869z) m8742a2, localDate);
                    str6 = r3;
                    m1988a2 = C0914m.m1988a(obj2);
                    if (m1988a2 != null) {
                    }
                    return new C0911j(str, new C0914m(obj2));
                }
            }
            return enumC2975a;
        }
        if (i8 == 1) {
            str4 = this.f22045s;
            Context context2 = (Context) this.f22044r;
            localDate2 = (LocalDate) this.f22043q;
            str5 = (String) this.f22047u;
            try {
                AbstractC4759u.m7881Y(obj);
                c1119a = c1119a5;
                str3 = "includes[]";
                context = context2;
                m8742a = obj;
                try {
                    C11869z c11869z32 = (C11869z) m8742a;
                    m8747a = AbstractC5256D.m8747a(c11869z32);
                    if (m8747a.isEmpty()) {
                        try {
                            C12504y c12504y2 = new C12504y();
                            str7 = str8;
                            try {
                                c12504y2.m19782i(null, "https://api.mangadex.org/manga");
                                C12504y m19791f2 = c12504y2.m19777d().m19791f();
                                m19791f2.m19776c("limit", "40");
                                m19791f2.m19776c("contentRating[]", "safe");
                                m19791f2.m19776c(str3, "cover_art");
                                Iterator it = m8747a.iterator();
                                while (it.hasNext()) {
                                    m19791f2.m19776c("ids[]", (String) it.next());
                                }
                                C5253C c5253c3 = C5253C.f21161a;
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                ArrayList arrayList = new ArrayList(20);
                                C12505z m19777d2 = m19791f2.m19777d();
                                C12503x c12503x2 = new C12503x((String[]) arrayList.toArray(new String[0]));
                                byte[] bArr2 = AbstractC0387c.f1313a;
                                if (linkedHashMap2.isEmpty()) {
                                    c1119a3 = c1119a;
                                } else {
                                    ?? unmodifiableMap2 = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap2));
                                    AbstractC5444k.m9027g(unmodifiableMap2, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
                                    c1119a3 = unmodifiableMap2;
                                }
                                C1497g c1497g2 = new C1497g(m19777d2, "GET", c12503x2, null, c1119a3);
                                this.f22047u = localDate2;
                                this.f22043q = c11869z32;
                                this.f22044r = str4;
                                this.f22045s = null;
                                this.f22046t = 2;
                                m8742a3 = C5253C.m8742a(context, str5, c1497g2, this);
                            } catch (Throwable th6) {
                                th = th6;
                                str = str4;
                                c11869z = c11869z32;
                                m7903z = AbstractC4759u.m7903z(th);
                                C11869z c11869z5 = c11869z;
                                m1988a = C0914m.m1988a(m7903z);
                                if (m1988a != null) {
                                }
                                c1119a4 = (Map) m7903z;
                                c11869z2 = c11869z5;
                                Instant now = Instant.now();
                                AbstractC5444k.m9027g(now, "now(...)");
                                obj2 = AbstractC5256D.m8749c(c11869z2, localDate2, now, c1119a4);
                                str6 = str7;
                                m1988a2 = C0914m.m1988a(obj2);
                                if (m1988a2 != null) {
                                }
                                return new C0911j(str, new C0914m(obj2));
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            str7 = str8;
                        }
                        if (m8742a3 != enumC2975a) {
                            str = str4;
                            c11869z = c11869z32;
                            m7903z = AbstractC5256D.m8750d((C11869z) m8742a3);
                            C11869z c11869z52 = c11869z;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                            }
                            c1119a4 = (Map) m7903z;
                            c11869z2 = c11869z52;
                        }
                        return enumC2975a;
                    }
                    str = str4;
                    c11869z2 = c11869z32;
                    str7 = str8;
                    c1119a4 = c1119a;
                } catch (Throwable th8) {
                    th = th8;
                    str7 = str8;
                    str = str4;
                    r3 = str7;
                    obj2 = AbstractC4759u.m7903z(th);
                    str6 = r3;
                    m1988a2 = C0914m.m1988a(obj2);
                    if (m1988a2 != null) {
                    }
                    return new C0911j(str, new C0914m(obj2));
                }
            } catch (Throwable th9) {
                th = th9;
                str = str4;
            }
        } else {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.f22043q;
                LocalDate localDate3 = (LocalDate) this.f22047u;
                try {
                    AbstractC4759u.m7881Y(obj);
                    localDate = localDate3;
                    r3 = str8;
                    m8742a2 = obj;
                    try {
                        obj2 = AbstractC5256D.m8751e((C11869z) m8742a2, localDate);
                        str6 = r3;
                    } catch (Throwable th10) {
                        th = th10;
                    }
                } catch (Throwable th11) {
                    th = th11;
                }
                m1988a2 = C0914m.m1988a(obj2);
                if (m1988a2 != null) {
                    if (m1988a2 instanceof CancellationException) {
                        throw m1988a2;
                    }
                    Log.w("MangaCommunity", str6 + ": " + m1988a2.getClass().getSimpleName() + ": " + m1988a2.getMessage());
                }
                return new C0911j(str, new C0914m(obj2));
            }
            str = (String) this.f22044r;
            c11869z = (C11869z) this.f22043q;
            localDate2 = (LocalDate) this.f22047u;
            try {
                AbstractC4759u.m7881Y(obj);
                m8742a3 = obj;
                c1119a = c1119a5;
                str7 = str8;
                try {
                    m7903z = AbstractC5256D.m8750d((C11869z) m8742a3);
                } catch (Throwable th12) {
                    th = th12;
                    try {
                        m7903z = AbstractC4759u.m7903z(th);
                        C11869z c11869z522 = c11869z;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        c1119a4 = (Map) m7903z;
                        c11869z2 = c11869z522;
                        Instant now2 = Instant.now();
                        AbstractC5444k.m9027g(now2, "now(...)");
                        obj2 = AbstractC5256D.m8749c(c11869z2, localDate2, now2, c1119a4);
                        str6 = str7;
                    } catch (Throwable th13) {
                        th = th13;
                        r3 = str7;
                        obj2 = AbstractC4759u.m7903z(th);
                        str6 = r3;
                        m1988a2 = C0914m.m1988a(obj2);
                        if (m1988a2 != null) {
                        }
                        return new C0911j(str, new C0914m(obj2));
                    }
                    m1988a2 = C0914m.m1988a(obj2);
                    if (m1988a2 != null) {
                    }
                    return new C0911j(str, new C0914m(obj2));
                }
            } catch (Throwable th14) {
                th = th14;
                c1119a = c1119a5;
                str7 = str8;
                m7903z = AbstractC4759u.m7903z(th);
                C11869z c11869z5222 = c11869z;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                c1119a4 = (Map) m7903z;
                c11869z2 = c11869z5222;
                Instant now22 = Instant.now();
                AbstractC5444k.m9027g(now22, "now(...)");
                obj2 = AbstractC5256D.m8749c(c11869z2, localDate2, now22, c1119a4);
                str6 = str7;
                m1988a2 = C0914m.m1988a(obj2);
                if (m1988a2 != null) {
                }
                return new C0911j(str, new C0914m(obj2));
            }
            C11869z c11869z52222 = c11869z;
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                if (m1988a instanceof CancellationException) {
                    throw m1988a;
                }
                m7903z = c1119a;
            }
            c1119a4 = (Map) m7903z;
            c11869z2 = c11869z52222;
        }
        r3 = str8;
        obj2 = AbstractC4759u.m7903z(th);
        str6 = r3;
        m1988a2 = C0914m.m1988a(obj2);
        if (m1988a2 != null) {
        }
        return new C0911j(str, new C0914m(obj2));
        Instant now222 = Instant.now();
        AbstractC5444k.m9027g(now222, "now(...)");
        obj2 = AbstractC5256D.m8749c(c11869z2, localDate2, now222, c1119a4);
        str6 = str7;
        m1988a2 = C0914m.m1988a(obj2);
        if (m1988a2 != null) {
        }
        return new C0911j(str, new C0914m(obj2));
    }
}

package p091K4;

import java.util.Collection;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlinx.serialization.KSerializer;
import p015B6.C0374l;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p333m0.AbstractC10102f;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11866w;
import p423w7.C11869z;
import p446z4.C12414J;
import p446z4.C12443g0;
import p449z7.AbstractC12474H;
import p449z7.C12468B;
import p449z7.C12472F;
import p449z7.C12481b;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: K4.sb */
/* loaded from: classes3.dex */
public final class C2613sb {

    /* renamed from: a */
    public static final C2613sb f9380a = new C2613sb();

    /* renamed from: b */
    public static final C11862s f9381b = AbstractC10102f.m16041H(new C2171M9(11));

    /* renamed from: c */
    public static final C12468B f9382c;

    /* renamed from: d */
    public static final C10725c f9383d;

    /* renamed from: e */
    public static long f9384e;

    static {
        Pattern pattern = C12468B.f52508d;
        f9382c = AbstractC12474H.m19727g("application/json");
        f9383d = new C10725c();
    }

    /* renamed from: b */
    public static AbstractC11857n m4853b(C0911j c0911j) {
        int intValue = ((Number) c0911j.f3268m).intValue();
        String str = (String) c0911j.f3269n;
        if (200 > intValue || intValue >= 300) {
            throw new C2627tb(intValue, str);
        }
        if (AbstractC7049p.m12354c1(str) || str.equals("null")) {
            return null;
        }
        return f9381b.m19040d(str);
    }

    /* renamed from: e */
    public static String m4854e(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            if (abstractC11841E instanceof C11866w) {
                abstractC11841E = null;
            }
            if (abstractC11841E != null) {
                return AbstractC11858o.m19048e(abstractC11841E);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4855a(AbstractC3097c abstractC3097c) {
        C2515lb c2515lb;
        int i8;
        C11869z c11869z;
        String m4854e;
        if (abstractC3097c instanceof C2515lb) {
            c2515lb = (C2515lb) abstractC3097c;
            int i9 = c2515lb.f9083r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2515lb.f9083r = i9 - Integer.MIN_VALUE;
                Object obj = c2515lb.f9081p;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2515lb.f9083r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2515lb.f9083r = 1;
                    obj = m4856c("GET", "/users/settings", null, c2515lb);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c11869z = !(obj instanceof C11869z) ? (C11869z) obj : null;
                if (c11869z != null) {
                    Object obj3 = c11869z.get("user");
                    C11869z c11869z2 = obj3 instanceof C11869z ? (C11869z) obj3 : null;
                    if (c11869z2 != null && (m4854e = m4854e("name", c11869z2)) != null && !AbstractC7049p.m12354c1(m4854e)) {
                        return m4854e;
                    }
                }
                return null;
            }
        }
        c2515lb = new C2515lb(this, abstractC3097c);
        Object obj4 = c2515lb.f9081p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2515lb.f9083r;
        if (i8 != 0) {
        }
        if (!(obj4 instanceof C11869z)) {
        }
        if (c11869z != null) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4856c(String str, String str2, AbstractC11857n abstractC11857n, AbstractC3097c abstractC3097c) {
        C2529mb c2529mb;
        int i8;
        AbstractC11857n abstractC11857n2;
        Object m19662i;
        Object obj;
        String str3;
        String str4;
        String str5;
        AbstractC11857n abstractC11857n3;
        String str6;
        String str7;
        String str8;
        C0911j c0911j;
        String str9;
        String str10;
        String str11;
        C2613sb c2613sb;
        if (abstractC3097c instanceof C2529mb) {
            c2529mb = (C2529mb) abstractC3097c;
            int i9 = c2529mb.f9129v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2529mb.f9129v = i9 - Integer.MIN_VALUE;
                C2529mb c2529mb2 = c2529mb;
                Object obj2 = c2529mb2.f9127t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2529mb2.f9129v;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    C12414J c12414j = C12414J.f52388a;
                    c2529mb2.f9123p = str;
                    c2529mb2.f9124q = str2;
                    abstractC11857n2 = abstractC11857n;
                    c2529mb2.f9125r = abstractC11857n2;
                    c2529mb2.f9129v = 1;
                    C12443g0 c12443g0 = (C12443g0) C12414J.f52395h.getValue();
                    if (c12443g0 == null) {
                        m19662i = null;
                    } else {
                        long currentTimeMillis = System.currentTimeMillis();
                        long j8 = c12443g0.f52448c - 600000;
                        String str12 = c12443g0.f52446a;
                        m19662i = currentTimeMillis < j8 ? str12 : c12414j.m19662i(str12, c2529mb2);
                    }
                    if (m19662i != enumC2975a) {
                        obj = m19662i;
                        str3 = str;
                        str4 = str2;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 == 2) {
                        str8 = c2529mb2.f9126s;
                        abstractC11857n3 = c2529mb2.f9125r;
                        str7 = c2529mb2.f9124q;
                        str6 = (String) c2529mb2.f9123p;
                        AbstractC4759u.m7881Y(obj2);
                        c0911j = (C0911j) obj2;
                        if (((Number) c0911j.f3268m).intValue() == 401) {
                            return m4853b(c0911j);
                        }
                        C12414J c12414j2 = C12414J.f52388a;
                        c2529mb2.f9123p = str6;
                        c2529mb2.f9124q = str7;
                        c2529mb2.f9125r = abstractC11857n3;
                        c2529mb2.f9126s = null;
                        c2529mb2.f9129v = 3;
                        obj2 = c12414j2.m19662i(str8, c2529mb2);
                        if (obj2 != enumC2975a) {
                            str9 = str7;
                            str10 = str6;
                            str11 = (String) obj2;
                            if (str11 != null) {
                            }
                        }
                        return enumC2975a;
                    }
                    if (i8 != 3) {
                        if (i8 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C2613sb c2613sb2 = (C2613sb) c2529mb2.f9123p;
                        AbstractC4759u.m7881Y(obj2);
                        c2613sb = c2613sb2;
                        c2613sb.getClass();
                        return m4853b((C0911j) obj2);
                    }
                    AbstractC11857n abstractC11857n4 = c2529mb2.f9125r;
                    String str13 = c2529mb2.f9124q;
                    str10 = (String) c2529mb2.f9123p;
                    AbstractC4759u.m7881Y(obj2);
                    abstractC11857n3 = abstractC11857n4;
                    str9 = str13;
                    str11 = (String) obj2;
                    if (str11 != null) {
                        throw new C2655vb();
                    }
                    c2529mb2.f9123p = this;
                    c2529mb2.f9124q = null;
                    c2529mb2.f9125r = null;
                    c2529mb2.f9129v = 4;
                    obj2 = m4857d(str10, str9, abstractC11857n3, str11, c2529mb2);
                    if (obj2 != enumC2975a) {
                        c2613sb = this;
                        c2613sb.getClass();
                        return m4853b((C0911j) obj2);
                    }
                    return enumC2975a;
                }
                AbstractC11857n abstractC11857n5 = c2529mb2.f9125r;
                String str14 = c2529mb2.f9124q;
                String str15 = (String) c2529mb2.f9123p;
                AbstractC4759u.m7881Y(obj2);
                abstractC11857n2 = abstractC11857n5;
                str4 = str14;
                obj = obj2;
                str3 = str15;
                str5 = (String) obj;
                if (str5 != null) {
                    throw new C2655vb();
                }
                c2529mb2.f9123p = str3;
                c2529mb2.f9124q = str4;
                c2529mb2.f9125r = abstractC11857n2;
                c2529mb2.f9126s = str5;
                c2529mb2.f9129v = 2;
                abstractC11857n3 = abstractC11857n2;
                Object m4857d = m4857d(str3, str4, abstractC11857n3, str5, c2529mb2);
                if (m4857d != enumC2975a) {
                    str6 = str3;
                    obj2 = m4857d;
                    str7 = str4;
                    str8 = str5;
                    c0911j = (C0911j) obj2;
                    if (((Number) c0911j.f3268m).intValue() == 401) {
                    }
                }
                return enumC2975a;
            }
        }
        c2529mb = new C2529mb(this, abstractC3097c);
        C2529mb c2529mb22 = c2529mb;
        Object obj22 = c2529mb22.f9127t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2529mb22.f9129v;
        if (i8 != 0) {
        }
        str5 = (String) obj;
        if (str5 != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x013e, code lost:
    
        if (r13 == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x012a, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r11, r0) == r1) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0120 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #1 {all -> 0x004c, blocks: (B:16:0x0143, B:50:0x014f, B:51:0x0155, B:24:0x0047, B:29:0x0110, B:31:0x0120, B:14:0x0031, B:15:0x0141, B:25:0x012d), top: B:7:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4857d(String str, String str2, AbstractC11857n abstractC11857n, String str3, AbstractC3097c abstractC3097c) {
        C2543nb c2543nb;
        int i8;
        InterfaceC5040a interfaceC5040a;
        C10725c c10725c;
        long currentTimeMillis;
        Object obj;
        try {
            try {
                if (abstractC3097c instanceof C2543nb) {
                    c2543nb = (C2543nb) abstractC3097c;
                    int i9 = c2543nb.f9184t;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c2543nb.f9184t = i9 - Integer.MIN_VALUE;
                        Object obj2 = c2543nb.f9182r;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c2543nb.f9184t;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj2);
                            String str4 = "https://api.simkl.com" + str2;
                            AbstractC5444k.m9028h(str4, "<this>");
                            C12504y c12504y = new C12504y();
                            c12504y.m19782i(null, str4);
                            C12504y m19791f = c12504y.m19777d().m19791f();
                            m19791f.m19776c("client_id", "6cb9e1ceb75ce68500b9c2a673a92a24c0fbbde1fe524c1b55b7540352cb090f");
                            m19791f.m19776c("app-name", "anilili");
                            m19791f.m19776c("app-version", "1.0.30");
                            C12505z m19777d = m19791f.m19777d();
                            C12472F c12472f = new C12472F();
                            c12472f.f52579a = m19777d;
                            C12414J c12414j = C12414J.f52388a;
                            c12472f.m19715e("User-Agent", "anilili/1.0.30");
                            c12472f.m19715e("Authorization", "Bearer " + str3);
                            if (AbstractC5444k.m9023c(str, "POST")) {
                                KSerializer serializer = AbstractC11857n.Companion.serializer();
                                if (abstractC11857n == null) {
                                    abstractC11857n = C11866w.INSTANCE;
                                }
                                c12472f.m19717g("POST", C12481b.m19748d(f9381b.m19039c(serializer, abstractC11857n), f9382c));
                            }
                            C0374l c0374l = new C0374l(5, c12472f);
                            if (AbstractC5444k.m9023c(str, "POST")) {
                                c2543nb.f9180p = c0374l;
                                C10725c c10725c2 = f9383d;
                                c2543nb.f9181q = c10725c2;
                                c2543nb.f9184t = 2;
                                if (c10725c2.m17199d(c2543nb) != enumC2975a) {
                                    interfaceC5040a = c0374l;
                                    c10725c = c10725c2;
                                }
                            } else {
                                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                                C2557ob c2557ob = new C2557ob(c0374l, null);
                                c2543nb.f9184t = 1;
                                Object m13216H = AbstractC7635F.m13216H(executorC10362d, c2557ob, c2543nb);
                                if (m13216H != enumC2975a) {
                                    return m13216H;
                                }
                            }
                            return enumC2975a;
                        }
                        if (i8 == 1) {
                            AbstractC4759u.m7881Y(obj2);
                            return obj2;
                        }
                        if (i8 == 2) {
                            ?? r9 = c2543nb.f9181q;
                            interfaceC5040a = (InterfaceC5040a) c2543nb.f9180p;
                            AbstractC4759u.m7881Y(obj2);
                            c10725c = r9;
                        } else {
                            if (i8 != 3) {
                                if (i8 != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                InterfaceC10723a interfaceC10723a = (InterfaceC10723a) c2543nb.f9180p;
                                AbstractC4759u.m7881Y(obj2);
                                str = interfaceC10723a;
                                return (C0911j) obj2;
                            }
                            Object obj3 = c2543nb.f9181q;
                            interfaceC5040a = (InterfaceC5040a) c2543nb.f9180p;
                            AbstractC4759u.m7881Y(obj2);
                            obj = obj3;
                            ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                            C2571pb c2571pb = new C2571pb(interfaceC5040a, null);
                            c2543nb.f9180p = obj;
                            c2543nb.f9181q = null;
                            c2543nb.f9184t = 4;
                            obj2 = AbstractC7635F.m13216H(executorC10362d2, c2571pb, c2543nb);
                            str = obj;
                        }
                        currentTimeMillis = (f9384e + 1100) - System.currentTimeMillis();
                        obj = c10725c;
                        if (currentTimeMillis > 0) {
                            c2543nb.f9180p = interfaceC5040a;
                            c2543nb.f9181q = c10725c;
                            c2543nb.f9184t = 3;
                            obj = c10725c;
                        }
                        ExecutorC10362d executorC10362d22 = AbstractC7655P.f31476b;
                        C2571pb c2571pb2 = new C2571pb(interfaceC5040a, null);
                        c2543nb.f9180p = obj;
                        c2543nb.f9181q = null;
                        c2543nb.f9184t = 4;
                        obj2 = AbstractC7635F.m13216H(executorC10362d22, c2571pb2, c2543nb);
                        str = obj;
                    }
                }
                if (i8 != 0) {
                }
                currentTimeMillis = (f9384e + 1100) - System.currentTimeMillis();
                obj = c10725c;
                if (currentTimeMillis > 0) {
                }
                ExecutorC10362d executorC10362d222 = AbstractC7655P.f31476b;
                C2571pb c2571pb22 = new C2571pb(interfaceC5040a, null);
                c2543nb.f9180p = obj;
                c2543nb.f9181q = null;
                c2543nb.f9184t = 4;
                obj2 = AbstractC7635F.m13216H(executorC10362d222, c2571pb22, c2543nb);
                str = obj;
            } finally {
                f9384e = System.currentTimeMillis();
            }
        } finally {
            ((C10725c) str).m17201f(null);
        }
        c2543nb = new C2543nb(this, abstractC3097c);
        Object obj22 = c2543nb.f9182r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2543nb.f9184t;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4858f(C11849f c11849f, AbstractC3097c abstractC3097c) {
        C2585qb c2585qb;
        int i8;
        C11869z c11869z;
        if (abstractC3097c instanceof C2585qb) {
            c2585qb = (C2585qb) abstractC3097c;
            int i9 = c2585qb.f9305r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2585qb.f9305r = i9 - Integer.MIN_VALUE;
                Object obj = c2585qb.f9303p;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2585qb.f9305r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2585qb.f9305r = 1;
                    obj = m4856c("POST", "/sync/watched", c11849f, c2585qb);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                String str = null;
                C11849f c11849f2 = !(obj instanceof C11849f) ? (C11849f) obj : null;
                AbstractC11857n abstractC11857n = c11849f2 == null ? (AbstractC11857n) AbstractC1147p.m2301M0(c11849f2) : null;
                c11869z = !(abstractC11857n instanceof C11869z) ? (C11869z) abstractC11857n : null;
                if (c11869z != null) {
                    return new C2697yb(null, false, false);
                }
                AbstractC11857n abstractC11857n2 = (AbstractC11857n) c11869z.get("result");
                AbstractC11841E abstractC11841E = abstractC11857n2 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n2 : null;
                if (AbstractC5444k.m9023c(abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null, "not_found")) {
                    return new C2697yb(null, false, false);
                }
                String m4854e = m4854e("list", c11869z);
                if (m4854e != null && !AbstractC7049p.m12354c1(m4854e)) {
                    str = m4854e;
                }
                return new C2697yb(str, true, m4854e("last_watched_at", c11869z) != null);
            }
        }
        c2585qb = new C2585qb(this, abstractC3097c);
        Object obj3 = c2585qb.f9303p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2585qb.f9305r;
        if (i8 != 0) {
        }
        String str2 = null;
        if (!(obj3 instanceof C11849f)) {
        }
        if (c11849f2 == null) {
        }
        if (!(abstractC11857n instanceof C11869z)) {
        }
        if (c11869z != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4859g(AbstractC3097c abstractC3097c, String str, C11869z c11869z) {
        C2599rb c2599rb;
        int i8;
        C11869z c11869z2;
        if (abstractC3097c instanceof C2599rb) {
            c2599rb = (C2599rb) abstractC3097c;
            int i9 = c2599rb.f9346r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2599rb.f9346r = i9 - Integer.MIN_VALUE;
                Object obj = c2599rb.f9344p;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2599rb.f9346r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2599rb.f9346r = 1;
                    obj = m4856c("POST", str, c11869z, c2599rb);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c11869z2 = !(obj instanceof C11869z) ? (C11869z) obj : null;
                if (c11869z2 != null) {
                    return Boolean.TRUE;
                }
                Object obj3 = c11869z2.get("not_found");
                C11869z c11869z3 = obj3 instanceof C11869z ? (C11869z) obj3 : null;
                boolean z8 = false;
                if (c11869z3 != null) {
                    Collection values = c11869z3.f50184m.values();
                    if (!(values instanceof Collection) || !values.isEmpty()) {
                        Iterator it = values.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            AbstractC11857n abstractC11857n = (AbstractC11857n) it.next();
                            if ((abstractC11857n instanceof C11849f ? (C11849f) abstractC11857n : null) != null && (!r0.f50146m.isEmpty())) {
                                z8 = true;
                                break;
                            }
                        }
                    }
                }
                return Boolean.valueOf(!z8);
            }
        }
        c2599rb = new C2599rb(this, abstractC3097c);
        Object obj4 = c2599rb.f9344p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2599rb.f9346r;
        if (i8 != 0) {
        }
        if (!(obj4 instanceof C11869z)) {
        }
        if (c11869z2 != null) {
        }
    }
}

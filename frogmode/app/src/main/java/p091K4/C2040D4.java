package p091K4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import kotlinx.serialization.KSerializer;
import p041E6.C0913l;
import p042E7.C0937j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1154w;
import p050F6.C1144m;
import p068H7.C1497g;
import p085J7.AbstractC1965l;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7691l;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p375q7.C10725c;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p449z7.AbstractC12474H;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12481b;

/* renamed from: K4.D4 */
/* loaded from: classes.dex */
public final class C2040D4 {

    /* renamed from: a */
    public final C12470D f7393a;

    /* renamed from: b */
    public final C11862s f7394b;

    /* renamed from: c */
    public final C10207e f7395c;

    /* renamed from: d */
    public final boolean f7396d;

    /* renamed from: e */
    public final int f7397e;

    /* renamed from: f */
    public final long f7398f;

    /* renamed from: g */
    public final C1144m f7399g;

    /* renamed from: h */
    public final C10725c f7400h;

    public C2040D4(C12470D c12470d, C11862s c11862s, C10207e c10207e, boolean z8) {
        int m6301E = AbstractC3487a.m6301E(Runtime.getRuntime().availableProcessors(), 1, 8);
        this.f7393a = c12470d;
        this.f7394b = c11862s;
        this.f7395c = c10207e;
        this.f7396d = z8;
        this.f7397e = m6301E;
        this.f7398f = 20000000L;
        this.f7399g = new C1144m();
        this.f7400h = new C10725c();
    }

    /* renamed from: a */
    public static String m4209a(String str, String str2) {
        return AbstractC7056w.m12383A0(str, "/", false) ? str.concat(str2) : AbstractC5147m.m8428G(str, "/", str2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|(1:(1:9)(2:25|26))(2:27|(1:29))|10|11|12|(1:14)(1:22)|15|(1:20)(2:17|18)))|30|6|(0)(0)|10|11|12|(0)(0)|15|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009e, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a2, code lost:
    
        r7 = p174U3.AbstractC4759u.m7903z(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009b A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #0 {all -> 0x009e, blocks: (B:12:0x0091, B:14:0x009b), top: B:11:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4210b(String str, String str2, String str3, AbstractC3097c abstractC3097c) {
        C2634u4 c2634u4;
        int i8;
        Object m7903z;
        int i9 = 1;
        if (abstractC3097c instanceof C2634u4) {
            c2634u4 = (C2634u4) abstractC3097c;
            int i10 = c2634u4.f9456r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2634u4.f9456r = i10 - Integer.MIN_VALUE;
                Object obj = c2634u4.f9454p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2634u4.f9456r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12472F c12472f = new C12472F();
                    c12472f.m19719i(str);
                    c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                    c12472f.m19715e("Accept", "application/json,*/*");
                    c12472f.m19715e("Referer", str3);
                    Pattern pattern = C12468B.f52508d;
                    c12472f.m19717g("POST", C12481b.m19748d(str2, AbstractC12474H.m19727g("application/json")));
                    C1497g m19712b = c12472f.m19712b();
                    c2634u4.f9456r = 1;
                    C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c2634u4));
                    c7691l.m13310u();
                    C0937j m19710b = this.f7393a.m19710b(m19712b);
                    c7691l.m13312w(new C2465i3(m19710b, 2));
                    m19710b.m2009e(new C2479j3(c7691l, str, i9));
                    obj = c7691l.m13309t();
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                AbstractC11857n m19040d = this.f7394b.m19040d((String) obj);
                m7903z = !(m19040d instanceof C11869z) ? (C11869z) m19040d : null;
                if (m7903z instanceof C0913l) {
                    return m7903z;
                }
                return null;
            }
        }
        c2634u4 = new C2634u4(this, abstractC3097c);
        Object obj2 = c2634u4.f9454p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2634u4.f9456r;
        if (i8 != 0) {
        }
        AbstractC11857n m19040d2 = this.f7394b.m19040d((String) obj2);
        if (!(m19040d2 instanceof C11869z)) {
        }
        if (m7903z instanceof C0913l) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x01d8, code lost:
    
        if (r12 == r1) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d1, code lost:
    
        if (r12 == r1) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01da, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4211c(AbstractC3097c abstractC3097c, String str, C11869z c11869z) {
        C2648v4 c2648v4;
        int i8;
        String m19048e;
        String m19048e2;
        C2096H4 c2096h4;
        Integer m19051h;
        Integer m19051h2;
        Integer m19051h3;
        if (abstractC3097c instanceof C2648v4) {
            c2648v4 = (C2648v4) abstractC3097c;
            int i9 = c2648v4.f9499r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2648v4.f9499r = i9 - Integer.MIN_VALUE;
                Object obj = c2648v4.f9497p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2648v4.f9499r;
                if (i8 == 0) {
                    if (i8 == 1) {
                        AbstractC4759u.m7881Y(obj);
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            AbstractC11841E m19044a = AbstractC11858o.m19044a(new Long(((Number) it.next()).longValue()));
                            AbstractC5444k.m9028h(m19044a, "element");
                            arrayList.add(m19044a);
                        }
                        return new C11849f(arrayList);
                    }
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = ((List) obj).iterator();
                    while (it2.hasNext()) {
                        long longValue = ((Number) it2.next()).longValue();
                        C11837A c11837a = new C11837A();
                        AbstractC10108l.m16138q0(c11837a, "nonce", new Long(longValue));
                        arrayList2.add(c11837a.m19033a());
                    }
                    return new C11849f(arrayList2);
                }
                AbstractC4759u.m7881Y(obj);
                Object obj2 = c11869z.get("challenge");
                C11869z c11869z2 = obj2 instanceof C11869z ? (C11869z) obj2 : null;
                long j8 = this.f7398f;
                if (c11869z2 != null && str != null) {
                    Object obj3 = c11869z2.get("c");
                    AbstractC11841E abstractC11841E = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                    if (abstractC11841E != null && (m19051h = AbstractC11858o.m19051h(abstractC11841E)) != null) {
                        int intValue = m19051h.intValue();
                        Object obj4 = c11869z2.get("s");
                        AbstractC11841E abstractC11841E2 = obj4 instanceof AbstractC11841E ? (AbstractC11841E) obj4 : null;
                        if (abstractC11841E2 != null && (m19051h2 = AbstractC11858o.m19051h(abstractC11841E2)) != null) {
                            int intValue2 = m19051h2.intValue();
                            Object obj5 = c11869z2.get("d");
                            AbstractC11841E abstractC11841E3 = obj5 instanceof AbstractC11841E ? (AbstractC11841E) obj5 : null;
                            if (abstractC11841E3 != null && (m19051h3 = AbstractC11858o.m19051h(abstractC11841E3)) != null) {
                                int intValue3 = m19051h3.intValue();
                                if (!AbstractC1965l.m4117m(intValue, j8, intValue3)) {
                                    C3057n0.f11008a.m5415e("BabaStream cap challenge refused: c=" + intValue + " d=" + intValue3);
                                    return null;
                                }
                                ArrayList m6812s = AbstractC3656a.m6812s(intValue, intValue2, intValue3, str);
                                c2648v4.f9499r = 1;
                                obj = AbstractC7635F.m13216H(AbstractC7655P.f31475a, new C2704z4(m6812s, this, null), c2648v4);
                            }
                        }
                    }
                    return null;
                }
                Object obj6 = c11869z.get("challenges");
                C11849f c11849f = obj6 instanceof C11849f ? (C11849f) obj6 : null;
                if (c11849f != null) {
                    ArrayList arrayList3 = new ArrayList();
                    List list = c11849f.f50146m;
                    int i10 = 0;
                    for (Object obj7 : list) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        AbstractC11857n abstractC11857n = (AbstractC11857n) obj7;
                        C11869z c11869z3 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
                        AbstractC11857n abstractC11857n2 = c11869z3 != null ? (AbstractC11857n) c11869z3.get("payload") : null;
                        C11869z c11869z4 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                        if (c11869z4 != null) {
                            Object obj8 = c11869z4.get("salt");
                            AbstractC11841E abstractC11841E4 = obj8 instanceof AbstractC11841E ? (AbstractC11841E) obj8 : null;
                            if (abstractC11841E4 != null && (m19048e = AbstractC11858o.m19048e(abstractC11841E4)) != null) {
                                Object obj9 = c11869z4.get("target");
                                AbstractC11841E abstractC11841E5 = obj9 instanceof AbstractC11841E ? (AbstractC11841E) obj9 : null;
                                if (abstractC11841E5 != null && (m19048e2 = AbstractC11858o.m19048e(abstractC11841E5)) != null) {
                                    c2096h4 = new C2096H4(m19048e, i10, m19048e2);
                                    if (c2096h4 == null) {
                                        arrayList3.add(c2096h4);
                                    }
                                    i10 = i11;
                                }
                            }
                        }
                        c2096h4 = null;
                        if (c2096h4 == null) {
                        }
                        i10 = i11;
                    }
                    if (arrayList3.size() == list.size() && !arrayList3.isEmpty()) {
                        if (!AbstractC1965l.m4117m(arrayList3.size(), j8, ((C2096H4) AbstractC1147p.m2299K0(arrayList3)).m4250a().length())) {
                            AbstractC10303E.m16439C("BabaStream cap challenge refused: listed=", arrayList3.size(), C3057n0.f11008a);
                            return null;
                        }
                        c2648v4.f9499r = 2;
                        obj = AbstractC7635F.m13216H(AbstractC7655P.f31475a, new C2704z4(arrayList3, this, null), c2648v4);
                    }
                }
                return null;
            }
        }
        c2648v4 = new C2648v4(this, abstractC3097c);
        Object obj10 = c2648v4.f9497p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2648v4.f9499r;
        if (i8 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4212d(String str, AbstractC3097c abstractC3097c) {
        C2662w4 c2662w4;
        int i8;
        try {
            if (abstractC3097c instanceof C2662w4) {
                c2662w4 = (C2662w4) abstractC3097c;
                int i9 = c2662w4.f9530r;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c2662w4.f9530r = i9 - Integer.MIN_VALUE;
                    Object obj = c2662w4.f9528p;
                    Object obj2 = EnumC2975a.f10724m;
                    i8 = c2662w4.f9530r;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c2662w4.f9530r = 1;
                        obj = m4213e(str, c2662w4);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    return (C2606s4) obj;
                }
            }
            if (i8 != 0) {
            }
            return (C2606s4) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            C3057n0.f11008a.m5415e("BabaStream cap challenge failed: ".concat(e8.getClass().getSimpleName()));
            return null;
        }
        c2662w4 = new C2662w4(this, abstractC3097c);
        Object obj3 = c2662w4.f9528p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2662w4.f9530r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c1, code lost:
    
        if (r12 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x005a, code lost:
    
        if (r12 == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4213e(String str, AbstractC3097c abstractC3097c) {
        C1998A4 c1998a4;
        int i8;
        C11869z c11869z;
        String str2;
        String str3;
        C11849f c11849f;
        String m19048e;
        Long m19055l;
        if (abstractC3097c instanceof C1998A4) {
            c1998a4 = (C1998A4) abstractC3097c;
            int i9 = c1998a4.f7223t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1998a4.f7223t = i9 - Integer.MIN_VALUE;
                Object obj = c1998a4.f7221r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c1998a4.f7223t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String m4209a = m4209a(str, "challenge");
                    c1998a4.f7219p = str;
                    c1998a4.f7223t = 1;
                    obj = m4210b(m4209a, "{}", str, c1998a4);
                } else {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            str3 = c1998a4.f7220q;
                            str2 = c1998a4.f7219p;
                            AbstractC4759u.m7881Y(obj);
                            c11849f = (C11849f) obj;
                            if (c11849f != null) {
                                String m4209a2 = m4209a(str2, "redeem");
                                KSerializer serializer = C11869z.Companion.serializer();
                                C11837A c11837a = new C11837A();
                                if (str3 == null) {
                                    str3 = "";
                                }
                                AbstractC10108l.m16139r0(c11837a, "token", str3);
                                c11837a.m19034b("solutions", c11849f);
                                String m19039c = this.f7394b.m19039c(serializer, c11837a.m19033a());
                                c1998a4.f7219p = null;
                                c1998a4.f7220q = null;
                                c1998a4.f7223t = 3;
                                obj = m4210b(m4209a2, m19039c, str2, c1998a4);
                            }
                            return null;
                        }
                        if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        C11869z c11869z2 = (C11869z) obj;
                        if (c11869z2 != null) {
                            Object obj3 = c11869z2.get("success");
                            AbstractC11841E abstractC11841E = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                            if (abstractC11841E != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(abstractC11841E), Boolean.TRUE) : false) {
                                Object obj4 = c11869z2.get("token");
                                AbstractC11841E abstractC11841E2 = obj4 instanceof AbstractC11841E ? (AbstractC11841E) obj4 : null;
                                if (abstractC11841E2 != null && (m19048e = AbstractC11858o.m19048e(abstractC11841E2)) != null) {
                                    if (AbstractC7049p.m12354c1(m19048e)) {
                                        m19048e = null;
                                    }
                                    if (m19048e != null) {
                                        Object obj5 = c11869z2.get("expires");
                                        AbstractC11841E abstractC11841E3 = obj5 instanceof AbstractC11841E ? (AbstractC11841E) obj5 : null;
                                        return new C2606s4((abstractC11841E3 == null || (m19055l = AbstractC11858o.m19055l(abstractC11841E3)) == null) ? System.currentTimeMillis() + 1800000 : m19055l.longValue(), m19048e);
                                    }
                                }
                            }
                        }
                        return null;
                    }
                    str = c1998a4.f7219p;
                    AbstractC4759u.m7881Y(obj);
                }
                c11869z = (C11869z) obj;
                if (c11869z != null) {
                    Object obj6 = c11869z.get("token");
                    AbstractC11841E abstractC11841E4 = obj6 instanceof AbstractC11841E ? (AbstractC11841E) obj6 : null;
                    String m19048e2 = abstractC11841E4 != null ? AbstractC11858o.m19048e(abstractC11841E4) : null;
                    c1998a4.f7219p = str;
                    c1998a4.f7220q = m19048e2;
                    c1998a4.f7223t = 2;
                    obj = m4211c(c1998a4, m19048e2, c11869z);
                    if (obj != obj2) {
                        String str4 = m19048e2;
                        str2 = str;
                        str3 = str4;
                        c11849f = (C11849f) obj;
                        if (c11849f != null) {
                        }
                    }
                    return obj2;
                }
                return null;
            }
        }
        c1998a4 = new C1998A4(this, abstractC3097c);
        Object obj7 = c1998a4.f7221r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c1998a4.f7223t;
        if (i8 != 0) {
        }
        c11869z = (C11869z) obj7;
        if (c11869z != null) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x005b, code lost:
    
        if (r13.m17199d(r1) == r2) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073 A[Catch: all -> 0x008f, TRY_LEAVE, TryCatch #1 {all -> 0x008f, blocks: (B:33:0x005e, B:35:0x0073), top: B:32:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r11v0, types: [K4.D4] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r12v16, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4214f(String str, AbstractC3097c abstractC3097c) {
        C2012B4 c2012b4;
        int i8;
        C10725c c10725c;
        Throwable th;
        ?? r12;
        C2606s4 c2606s4;
        String str2;
        C1144m c1144m = this.f7399g;
        try {
            if (abstractC3097c instanceof C2012B4) {
                c2012b4 = (C2012B4) abstractC3097c;
                int i9 = c2012b4.f7273t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c2012b4.f7273t = i9 - Integer.MIN_VALUE;
                    Object obj = c2012b4.f7271r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c2012b4.f7273t;
                    boolean z8 = this.f7396d;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (z8) {
                            c2012b4.f7269p = str;
                            c10725c = this.f7400h;
                            c2012b4.f7270q = c10725c;
                            c2012b4.f7273t = 1;
                        }
                        return null;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r12 = c2012b4.f7270q;
                        str2 = c2012b4.f7269p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            r12 = r12;
                            C2606s4 c2606s42 = (C2606s4) obj;
                            c10725c = r12;
                            str = str2;
                            c2606s4 = c2606s42;
                            c10725c.m17201f(null);
                            if (c2606s4 != null) {
                                AbstractC5444k.m9028h(str, "capBase");
                                if (z8) {
                                    AbstractC7635F.m13243x(this.f7395c, null, null, new C2026C4(this, str, null), 3);
                                }
                            }
                            if (c2606s4 != null) {
                                return c2606s4.m4852a();
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            ((C10725c) r12).m17201f(null);
                            throw th;
                        }
                    }
                    ?? r122 = c2012b4.f7270q;
                    String str3 = c2012b4.f7269p;
                    AbstractC4759u.m7881Y(obj);
                    c10725c = r122;
                    str = str3;
                    AbstractC1154w.m2364y0(new C2620t4(0, System.currentTimeMillis()), c1144m);
                    c2606s4 = (C2606s4) c1144m.m2258t();
                    if (c2606s4 == null) {
                        c2012b4.f7269p = str;
                        c2012b4.f7270q = c10725c;
                        c2012b4.f7273t = 2;
                        Object m4212d = m4212d(str, c2012b4);
                        if (m4212d != enumC2975a) {
                            str2 = str;
                            r12 = c10725c;
                            obj = m4212d;
                            C2606s4 c2606s422 = (C2606s4) obj;
                            c10725c = r12;
                            str = str2;
                            c2606s4 = c2606s422;
                        }
                        return enumC2975a;
                    }
                    c10725c.m17201f(null);
                    if (c2606s4 != null) {
                    }
                    if (c2606s4 != null) {
                    }
                    return null;
                }
            }
            AbstractC1154w.m2364y0(new C2620t4(0, System.currentTimeMillis()), c1144m);
            c2606s4 = (C2606s4) c1144m.m2258t();
            if (c2606s4 == null) {
            }
            c10725c.m17201f(null);
            if (c2606s4 != null) {
            }
            if (c2606s4 != null) {
            }
            return null;
        } catch (Throwable th3) {
            C10725c c10725c2 = c10725c;
            th = th3;
            r12 = c10725c2;
            ((C10725c) r12).m17201f(null);
            throw th;
        }
        c2012b4 = new C2012B4(this, abstractC3097c);
        Object obj2 = c2012b4.f7271r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2012b4.f7273t;
        boolean z82 = this.f7396d;
        if (i8 != 0) {
        }
    }
}

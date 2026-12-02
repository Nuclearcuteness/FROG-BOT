package p091K4;

import com.anilili.data.model.Media;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import p005A4.AbstractC0165m;
import p013B4.C0340b;
import p013B4.C0358t;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1127I;
import p050F6.C1157z;
import p066H4.C1471x;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p221Z6.AbstractC5851d;
import p221Z6.C5850c;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p304j$.util.concurrent.ConcurrentHashMap;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p414v7.C11561E;
import p414v7.C11563G;
import p414v7.C11589d0;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p449z7.AbstractC12474H;
import p449z7.C12468B;
import p449z7.C12470D;

/* renamed from: K4.t5 */
/* loaded from: classes3.dex */
public final class C2621t5 {

    /* renamed from: f */
    public static final C12468B f9403f;

    /* renamed from: g */
    public static final C7047n f9404g;

    /* renamed from: h */
    public static final C7047n f9405h;

    /* renamed from: i */
    public static final C7047n f9406i;

    /* renamed from: a */
    public final C12470D f9407a;

    /* renamed from: b */
    public final C11862s f9408b;

    /* renamed from: c */
    public final C0358t f9409c;

    /* renamed from: d */
    public final InterfaceC5040a f9410d;

    /* renamed from: e */
    public final ConcurrentHashMap f9411e;

    static {
        Pattern pattern = C12468B.f52508d;
        f9403f = AbstractC12474H.m19727g("application/json");
        f9404g = new C7047n("\\s+s(\\d+)$");
        f9405h = new C7047n("(?i)[\\s:]+the animation\\s*$");
        f9406i = new C7047n("(?<= )o(?= )");
    }

    public C2621t5(C12470D c12470d, C11862s c11862s, C0358t c0358t) {
        C2551o5 c2551o5 = C2551o5.f9202u;
        this.f9407a = c12470d;
        this.f9408b = c11862s;
        this.f9409c = c0358t;
        this.f9410d = c2551o5;
        this.f9411e = new ConcurrentHashMap();
    }

    /* renamed from: a */
    public final Object m4865a(AbstractC3097c abstractC3097c) {
        Object m857f;
        C11563G m16109L = AbstractC10108l.m16109L(C11589d0.f49223a, AbstractC10108l.m16108K(C11561E.f49173a));
        C2394d2 c2394d2 = new C2394d2(14);
        m857f = this.f9409c.m857f("hstream-series", m16109L, 21600000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : c2394d2, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, new C2619t3(this, null, 1), abstractC3097c);
        return m857f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0051, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0041, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4866b(Media media, AbstractC3097c abstractC3097c) {
        C2579q5 c2579q5;
        int i8;
        String str;
        if (abstractC3097c instanceof C2579q5) {
            c2579q5 = (C2579q5) abstractC3097c;
            int i9 = c2579q5.f9283s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2579q5.f9283s = i9 - Integer.MIN_VALUE;
                Object obj = c2579q5.f9281q;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2579q5.f9283s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2579q5.f9283s = 1;
                    obj = m4867c(media, c2579q5);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = c2579q5.f9280p;
                        AbstractC4759u.m7881Y(obj);
                        Iterable iterable = (List) ((Map) obj).get(str);
                        if (iterable == null) {
                            iterable = C1157z.f3959m;
                        }
                        Set m2337w1 = AbstractC1147p.m2337w1(iterable);
                        if (!m2337w1.isEmpty()) {
                            return new C2328Y4(m2337w1, C1120B.f3914m);
                        }
                        throw new IllegalStateException(("HStream listed no episodes for " + str).toString());
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                str = (String) obj;
                if (str != null) {
                    throw new IllegalStateException("HStream has no match for this title");
                }
                c2579q5.f9280p = str;
                c2579q5.f9283s = 2;
                obj = m4865a(c2579q5);
            }
        }
        c2579q5 = new C2579q5(this, abstractC3097c);
        Object obj3 = c2579q5.f9281q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2579q5.f9283s;
        if (i8 != 0) {
        }
        str = (String) obj3;
        if (str != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4867c(Media media, AbstractC3097c abstractC3097c) {
        C2593r5 c2593r5;
        int i8;
        Media media2;
        List<String> list;
        Media media3;
        Object m7903z;
        Throwable m1988a;
        Object next;
        if (abstractC3097c instanceof C2593r5) {
            c2593r5 = (C2593r5) abstractC3097c;
            int i9 = c2593r5.f9335t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2593r5.f9335t = i9 - Integer.MIN_VALUE;
                Object obj = c2593r5.f9333r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2593r5.f9335t;
                ConcurrentHashMap concurrentHashMap = this.f9411e;
                String str = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str2 = (String) concurrentHashMap.get(new Integer(media.getId()));
                    if (str2 != null) {
                        return str2;
                    }
                    List m4359a = AbstractC2209P5.m4359a(media);
                    if (m4359a.isEmpty()) {
                        return null;
                    }
                    media2 = media;
                    try {
                        c2593r5.f9331p = media2;
                        c2593r5.f9332q = m4359a;
                        c2593r5.f9335t = 1;
                        obj = m4865a(c2593r5);
                        if (obj == obj2) {
                            return obj2;
                        }
                        list = m4359a;
                        media3 = media2;
                    } catch (Throwable th) {
                        th = th;
                        list = m4359a;
                        m7903z = AbstractC4759u.m7903z(th);
                        media3 = media2;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = c2593r5.f9332q;
                    media3 = c2593r5.f9331p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        media2 = media3;
                        m7903z = AbstractC4759u.m7903z(th);
                        media3 = media2;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                        }
                    }
                }
                m7903z = (Map) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                    C3057n0.f11008a.m5419t("HStream catalogue unavailable", m1988a);
                    return null;
                }
                Set keySet = ((Map) m7903z).keySet();
                ArrayList arrayList = new ArrayList();
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    AbstractC5444k.m9028h(list, "candidates");
                    AbstractC5444k.m9028h(str3, "slug");
                    String m12327g = f9404g.m12327g(AbstractC7056w.m12389G0(str3, '-', ' '), " $1");
                    C7047n c7047n = f9405h;
                    List<String> m2345h0 = AbstractC1148q.m2345h0(m12327g, c7047n.m12327g(m12327g, ""));
                    ArrayList arrayList2 = new ArrayList();
                    for (String str4 : m2345h0) {
                        AbstractC1154w.m2361v0(arrayList2, AbstractC1148q.m2345h0(str4, f9406i.m12327g(str4, "wo")));
                    }
                    int i10 = 10;
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                    int size = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = arrayList2.get(i11);
                        i11++;
                        AbstractC0165m.m382E((String) obj3, arrayList3);
                        str = str;
                    }
                    String str5 = str;
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj4 = arrayList3.get(i12);
                        i12++;
                        if (((String) obj4).length() > 0) {
                            arrayList4.add(obj4);
                        }
                    }
                    List<String> m2295G0 = AbstractC1147p.m2295G0(arrayList4);
                    ArrayList arrayList5 = new ArrayList();
                    for (String str6 : list) {
                        List m2345h02 = AbstractC1148q.m2345h0(str6, AbstractC7049p.m12376y1(':', str6, str6), c7047n.m12327g(str6, ""));
                        ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(m2345h02, i10));
                        Iterator it2 = m2345h02.iterator();
                        while (it2.hasNext()) {
                            AbstractC0165m.m382E((String) it2.next(), arrayList6);
                        }
                        ArrayList arrayList7 = new ArrayList();
                        int size3 = arrayList6.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Iterator it3 = it;
                            Object obj5 = arrayList6.get(i13);
                            i13++;
                            if (((String) obj5).length() > 0) {
                                arrayList7.add(obj5);
                            }
                            it = it3;
                        }
                        AbstractC1154w.m2361v0(arrayList5, arrayList7);
                        i10 = 10;
                    }
                    Iterator it4 = it;
                    double d8 = 0.0d;
                    for (String str7 : AbstractC1147p.m2295G0(arrayList5)) {
                        for (String str8 : m2295G0) {
                            AbstractC5444k.m9028h(str7, "left");
                            AbstractC5444k.m9028h(str8, "right");
                            if (AbstractC4002a.m7156G(str7).equals(AbstractC4002a.m7156G(str8))) {
                                double m4372n = AbstractC2209P5.m4372n(str7, str8);
                                if (m4372n > d8) {
                                    d8 = m4372n;
                                }
                            }
                        }
                    }
                    Object c0911j = d8 >= 0.85d ? new C0911j(str3, new Double(d8)) : str5;
                    if (c0911j != null) {
                        arrayList.add(c0911j);
                    }
                    str = str5;
                    it = it4;
                }
                String str9 = str;
                Iterator it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    next = it5.next();
                    if (it5.hasNext()) {
                        double doubleValue = ((Number) ((C0911j) next).f3269n).doubleValue();
                        do {
                            Object next2 = it5.next();
                            double doubleValue2 = ((Number) ((C0911j) next2).f3269n).doubleValue();
                            if (Double.compare(doubleValue, doubleValue2) < 0) {
                                next = next2;
                                doubleValue = doubleValue2;
                            }
                        } while (it5.hasNext());
                    }
                } else {
                    next = str9;
                }
                C0911j c0911j2 = (C0911j) next;
                String str10 = c0911j2 != null ? (String) c0911j2.f3268m : str9;
                if (str10 == null) {
                    return str9;
                }
                concurrentHashMap.put(new Integer(media3.getId()), str10);
                return str10;
            }
        }
        c2593r5 = new C2593r5(this, abstractC3097c);
        Object obj6 = c2593r5.f9333r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2593r5.f9335t;
        ConcurrentHashMap concurrentHashMap2 = this.f9411e;
        String str11 = null;
        if (i8 != 0) {
        }
        m7903z = (Map) obj6;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:184:0x006b, code lost:
    
        if (r1 == r12) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x012a A[Catch: all -> 0x012d, TRY_LEAVE, TryCatch #0 {all -> 0x012d, blocks: (B:15:0x0122, B:17:0x012a), top: B:14:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v27, types: [F6.A] */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [w7.E] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [w7.E] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v6, types: [e7.n] */
    /* JADX WARN: Type inference failed for: r33v0, types: [K4.t5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [w7.E] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r6v25, types: [K4.l5] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4868d(Media media, int i8, AbstractC3097c abstractC3097c) {
        C2607s5 c2607s5;
        int i9;
        int i10;
        Object m4867c;
        String str;
        String str2;
        int i11;
        String str3;
        String str4;
        String str5;
        Throwable th;
        int i12;
        String str6;
        Object m7903z;
        C11869z c11869z;
        String m19048e;
        String m12334F1;
        Object obj;
        ?? m19048e2;
        String m19048e3;
        ?? r62;
        if (abstractC3097c instanceof C2607s5) {
            c2607s5 = (C2607s5) abstractC3097c;
            int i13 = c2607s5.f9370u;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c2607s5.f9370u = i13 - Integer.MIN_VALUE;
                C2607s5 c2607s52 = c2607s5;
                Object obj2 = c2607s52.f9368s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2607s52.f9370u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    i10 = i8;
                    c2607s52.f9365p = i10;
                    c2607s52.f9370u = 1;
                    m4867c = m4867c(media, c2607s52);
                } else if (i9 == 1) {
                    int i14 = c2607s52.f9365p;
                    AbstractC4759u.m7881Y(obj2);
                    m4867c = obj2;
                    i10 = i14;
                } else {
                    if (i9 == 2) {
                        int i15 = c2607s52.f9365p;
                        str2 = c2607s52.f9367r;
                        String str7 = c2607s52.f9366q;
                        AbstractC4759u.m7881Y(obj2);
                        i11 = i15;
                        str3 = str7;
                        String str8 = str2;
                        C2565p5 c2565p5 = (C2565p5) obj2;
                        C2537n5 c2537n5 = C2537n5.f9147a;
                        C7045l m12323b = C2537n5.f9150d.m12323b(c2565p5.f9245a, 0);
                        str4 = m12323b == null ? (String) ((C1127I) m12323b.m12317a()).get(1) : null;
                        if (str4 != null) {
                            throw new IllegalStateException(AbstractC0165m.m414z("HStream episode ", i11, " carried no episode id"));
                        }
                        String str9 = c2565p5.f9245a;
                        C7045l m12323b2 = C2537n5.f9151e.m12323b(str9, 0);
                        if (m12323b2 == null) {
                            m12323b2 = C2537n5.f9152f.m12323b(str9, 0);
                        }
                        if (m12323b2 == null || (str5 = (String) ((C1127I) m12323b2.m12317a()).get(1)) == null || AbstractC7049p.m12354c1(str5)) {
                            str5 = null;
                        }
                        if (str5 == null) {
                            throw new IllegalStateException(AbstractC0165m.m414z("HStream episode ", i11, " carried no CSRF token"));
                        }
                        c2607s52.f9366q = str3;
                        c2607s52.f9367r = null;
                        c2607s52.f9365p = i11;
                        c2607s52.f9370u = 3;
                        th = null;
                        obj2 = AbstractC7635F.m13210B(AbstractC7655P.f31476b, new C2409e3(c2565p5.f9246b, str4, str5, str8, this, 1), c2607s52);
                        if (obj2 != enumC2975a) {
                            i12 = i11;
                            str6 = str3;
                            String str10 = (String) obj2;
                            C2537n5 c2537n52 = C2537n5.f9147a;
                            C11862s c11862s = this.f9408b;
                            AbstractC5444k.m9028h(c11862s, "json");
                            AbstractC5444k.m9028h(str10, "body");
                            Object m19040d = c11862s.m19040d(str10);
                            if (!(m19040d instanceof C11869z)) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            c11869z = (C11869z) m7903z;
                            if (c11869z != null) {
                            }
                            r62 = th;
                            if (r62 == 0) {
                            }
                        }
                        return enumC2975a;
                    }
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i12 = c2607s52.f9365p;
                    str6 = c2607s52.f9366q;
                    AbstractC4759u.m7881Y(obj2);
                    th = null;
                    String str102 = (String) obj2;
                    C2537n5 c2537n522 = C2537n5.f9147a;
                    C11862s c11862s2 = this.f9408b;
                    AbstractC5444k.m9028h(c11862s2, "json");
                    AbstractC5444k.m9028h(str102, "body");
                    try {
                        Object m19040d2 = c11862s2.m19040d(str102);
                        m7903z = !(m19040d2 instanceof C11869z) ? (C11869z) m19040d2 : th;
                    } catch (Throwable th2) {
                        m7903z = AbstractC4759u.m7903z(th2);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = th;
                    }
                    c11869z = (C11869z) m7903z;
                    if (c11869z != null) {
                        Object obj3 = c11869z.get("stream_url");
                        ?? r3 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : th;
                        if (r3 != 0 && (m19048e = AbstractC11858o.m19048e(r3)) != null && (m12334F1 = AbstractC7049p.m12334F1(m19048e, '/')) != null) {
                            boolean m12354c1 = AbstractC7049p.m12354c1(m12334F1);
                            ?? r32 = m12334F1;
                            if (m12354c1) {
                                r32 = th;
                            }
                            if (r32 != 0) {
                                Object obj4 = c11869z.get("stream_domains");
                                Object obj5 = obj4 instanceof C11849f ? (C11849f) obj4 : th;
                                if (obj5 == null) {
                                    obj5 = C1157z.f3959m;
                                }
                                ArrayList arrayList = new ArrayList();
                                for (AbstractC11857n abstractC11857n : (Iterable) obj5) {
                                    ?? r12 = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : th;
                                    Object m12336H1 = (r12 == 0 || (m19048e3 = AbstractC11858o.m19048e(r12)) == null) ? th : AbstractC7049p.m12336H1(m19048e3, '/');
                                    if (m12336H1 != null) {
                                        arrayList.add(m12336H1);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList();
                                int size = arrayList.size();
                                int i16 = 0;
                                while (i16 < size) {
                                    Object obj6 = arrayList.get(i16);
                                    i16++;
                                    if (AbstractC7056w.m12391I0((String) obj6, "https://", false)) {
                                        arrayList2.add(obj6);
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    Object obj7 = c11869z.get("extra_subtitles");
                                    ?? r02 = obj7 instanceof C11869z ? (C11869z) obj7 : th;
                                    if (r02 == 0) {
                                        r02 = C1119A.f3913m;
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Map.Entry entry : r02.entrySet()) {
                                        ?? r122 = (String) entry.getKey();
                                        AbstractC11857n abstractC11857n2 = (AbstractC11857n) entry.getValue();
                                        ?? r11 = abstractC11857n2 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n2 : th;
                                        if (r11 != 0 && (m19048e2 = AbstractC11858o.m19048e(r11)) != 0) {
                                            boolean m12354c12 = AbstractC7049p.m12354c1(m19048e2);
                                            Throwable th3 = m19048e2;
                                            if (m12354c12) {
                                                th3 = th;
                                            }
                                            if (th3 != null) {
                                                boolean m12325e = C2537n5.f9153g.m12325e(r122);
                                                Throwable th4 = r122;
                                                if (!m12325e) {
                                                    th4 = th;
                                                }
                                                if (th4 != null) {
                                                    obj = new C0911j(th4, th3);
                                                    if (obj == null) {
                                                        arrayList3.add(obj);
                                                    }
                                                }
                                            }
                                        }
                                        obj = th;
                                        if (obj == null) {
                                        }
                                    }
                                    r62 = new C2509l5(r32, arrayList2, AbstractC1125G.m2232k0(arrayList3));
                                    if (r62 == 0) {
                                        throw new IllegalStateException("HStream player API answered without a stream path");
                                    }
                                    C2537n5 c2537n53 = C2537n5.f9147a;
                                    boolean booleanValue = ((Boolean) this.f9410d.mo15a()).booleanValue();
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, 5);
                                    C5850c c5850c = AbstractC5851d.f23061m;
                                    int m6317X = AbstractC3487a.m6317X(m6345m0);
                                    C2523m5 c2523m5 = new C2523m5(1280, 720, "720/manifest.mpd", "dash", "HStream 720p");
                                    C2523m5 c2523m52 = new C2523m5(1280, 720, "x264.720p.mp4", "mp4", "HStream 720p MP4");
                                    List m2345h0 = booleanValue ? AbstractC1148q.m2345h0(new C2523m5(1920, 1080, "1080/manifest.mpd", "dash", "HStream 1080p"), c2523m5, c2523m52) : AbstractC1148q.m2345h0(c2523m5, c2523m52);
                                    ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
                                    Iterator it = m2345h0.iterator();
                                    int i17 = 0;
                                    while (true) {
                                        boolean hasNext = it.hasNext();
                                        ArrayList arrayList5 = r62.f9062b;
                                        if (!hasNext) {
                                            SubtitleItem subtitleItem = new SubtitleItem(C2537n5.m4759b(r62, arrayList5, m6317X, 0, "eng.vtt"), "English", "en", (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null);
                                            List<Map.Entry> m2324j1 = AbstractC1147p.m2324j1(r62.f9063c.entrySet(), new C2133K(16));
                                            ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                                            for (Map.Entry entry2 : m2324j1) {
                                                String str11 = (String) entry2.getKey();
                                                arrayList6.add(new SubtitleItem(C2537n5.m4759b(r62, arrayList5, m6317X, 0, AbstractC5147m.m8443n("autotrans/", str11, ".ass")), AbstractC5147m.m8442m((String) entry2.getValue(), " (auto-translated)"), str11, "text/x-ssa", (String) null, (Map) null, 48, (AbstractC5439f) null));
                                            }
                                            SourcesResult sourcesResult = new SourcesResult(arrayList4, AbstractC1147p.m2317c1(AbstractC4759u.m7871M(subtitleItem), arrayList6), null, null, 0L, 16, null);
                                            C3057n0 c3057n0 = C3057n0.f11008a;
                                            int size2 = sourcesResult.getStreams().size();
                                            int size3 = sourcesResult.getSubtitles().size();
                                            StreamItem streamItem = (StreamItem) AbstractC1147p.m2301M0(sourcesResult.getStreams());
                                            ?? quality = streamItem != null ? streamItem.getQuality() : th;
                                            StringBuilder m8450u = AbstractC5147m.m8450u("HStream resolved slug=", i12, str6, " episode=", " streams=");
                                            AbstractC5147m.m8424C(m8450u, size2, " subtitles=", size3, " lead=");
                                            AbstractC10303E.m16442F(m8450u, quality, c3057n0);
                                            return sourcesResult;
                                        }
                                        Object next = it.next();
                                        int i18 = i17 + 1;
                                        if (i17 < 0) {
                                            AbstractC1148q.m2353p0();
                                            throw th;
                                        }
                                        C2523m5 c2523m53 = (C2523m5) next;
                                        arrayList4.add(new StreamItem(C2537n5.m4759b(r62, arrayList5, m6317X, i17, c2523m53.f9108a), c2523m53.f9109b, c2523m53.f9110c, null, "https://hstream.moe/", i17 == 0, Integer.valueOf(c2523m53.f9111d), Integer.valueOf(c2523m53.f9112e), null, null, false, 0L, null, null, 16128, null));
                                        i17 = i18;
                                    }
                                }
                            }
                        }
                    }
                    r62 = th;
                    if (r62 == 0) {
                    }
                }
                str = (String) m4867c;
                if (str != null) {
                    throw new IllegalStateException("HStream has no match for this title");
                }
                str2 = "https://hstream.moe/hentai/" + str + "-" + i10;
                c2607s52.f9366q = str;
                c2607s52.f9367r = str2;
                c2607s52.f9365p = i10;
                c2607s52.f9370u = 2;
                Object m13210B = AbstractC7635F.m13210B(AbstractC7655P.f31476b, new C1471x(str2, 1, this), c2607s52);
                if (m13210B != enumC2975a) {
                    i11 = i10;
                    str3 = str;
                    obj2 = m13210B;
                    String str82 = str2;
                    C2565p5 c2565p52 = (C2565p5) obj2;
                    C2537n5 c2537n54 = C2537n5.f9147a;
                    C7045l m12323b3 = C2537n5.f9150d.m12323b(c2565p52.f9245a, 0);
                    if (m12323b3 == null) {
                    }
                    if (str4 != null) {
                    }
                }
                return enumC2975a;
            }
        }
        c2607s5 = new C2607s5(this, abstractC3097c);
        C2607s5 c2607s522 = c2607s5;
        Object obj22 = c2607s522.f9368s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2607s522.f9370u;
        if (i9 != 0) {
        }
        str = (String) m4867c;
        if (str != null) {
        }
    }
}

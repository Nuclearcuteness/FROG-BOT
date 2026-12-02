package p091K4;

import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import p003A2.C0052V;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p042E7.C0937j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1157z;
import p068H7.C1497g;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p304j$.util.DesugarCollections;
import p304j$.util.Map;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;
import p423w7.C11862s;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.d7 */
/* loaded from: classes3.dex */
public final class C2399d7 {

    /* renamed from: j */
    public static final List f8690j = AbstractC1148q.m2345h0("https://api.kartoons.to/api", "https://api.kartoons.me/api");

    /* renamed from: a */
    public final C12470D f8691a;

    /* renamed from: b */
    public final C11862s f8692b;

    /* renamed from: c */
    public final C2483j7 f8693c;

    /* renamed from: d */
    public final List f8694d;

    /* renamed from: e */
    public final InterfaceC5040a f8695e;

    /* renamed from: f */
    public final Map f8696f;

    /* renamed from: g */
    public final Map f8697g;

    /* renamed from: h */
    public final ConcurrentHashMap f8698h;

    /* renamed from: i */
    public volatile String f8699i;

    public C2399d7(C12470D c12470d, C11862s c11862s, C2483j7 c2483j7) {
        C2330Y6 c2330y6 = C2330Y6.f8409u;
        List list = f8690j;
        AbstractC5444k.m9028h(list, "bases");
        this.f8691a = c12470d;
        this.f8692b = c11862s;
        this.f8693c = c2483j7;
        this.f8694d = list;
        this.f8695e = c2330y6;
        Map synchronizedMap = DesugarCollections.synchronizedMap(new C2371b7(64));
        AbstractC5444k.m9027g(synchronizedMap, "synchronizedMap(...)");
        this.f8696f = synchronizedMap;
        Map synchronizedMap2 = DesugarCollections.synchronizedMap(new C2371b7(128));
        AbstractC5444k.m9027g(synchronizedMap2, "synchronizedMap(...)");
        this.f8697g = synchronizedMap2;
        this.f8698h = new ConcurrentHashMap();
    }

    /* renamed from: a */
    public static ReentrantLock m4589a(C2394d2 c2394d2, Object obj) {
        return (ReentrantLock) c2394d2.mo350c(obj);
    }

    /* renamed from: h */
    public static C1497g m4590h(String str) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "okhttp/4.12");
        c12472f.m19715e("Accept", "application/json");
        c12472f.m19714d();
        return c12472f.m19712b();
    }

    /* renamed from: i */
    public static String m4591i(C2224Q6 c2224q6, C2182N6 c2182n6) {
        String str = c2182n6.f7953g;
        if (str == null) {
            str = c2224q6.f8081a;
        }
        return AbstractC5147m.m8448s(AbstractC5147m.m8452w("/shows/", str, "/season/"), c2182n6.f7947a, "/all-episodes");
    }

    /* renamed from: j */
    public static List m4592j(Media media) {
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2276j0.get(i8);
            i8++;
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC1147p.m2295G0(arrayList);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:156|(4:159|(2:163|164)|165|157)|168|169|(24:244|(1:485)(1:247)|249|(2:252|250)|253|254|(3:256|(2:258|259)(1:261)|260)|262|263|(1:265)(5:421|(9:424|(1:426)|427|(3:435|(2:437|(2:440|441)(1:439))|447)|448|449|(2:443|444)(1:446)|445|422)|450|451|(2:453|(21:455|(4:458|(3:460|461|462)(1:464)|463|456)|465|466|(3:468|(3:470|471|472)(1:474)|473)|475|476|(1:481)(1:480)|(8:268|(1:270)|271|(1:420)(3:275|(6:278|(1:280)(1:418)|281|282|(1:285)(1:284)|276)|419)|(5:287|(5:391|(5:394|(1:396)(1:414)|(1:398)|(1:401)(1:400)|392)|415|402|(1:(1:(2:413|(1:294)(2:(3:296|(3:382|(3:385|(1:387)(1:388)|383)|389)|300)(1:390)|(5:302|(2:303|(2:305|(1:307)(1:338))(2:339|340))|308|(4:(2:312|(3:316|(3:319|(1:321)(1:325)|317)|326))|327|(1:329)(3:(1:331)(1:337)|(1:336)(0)|322)|(1:324))|310)(7:341|(4:344|(2:346|347)(2:349|350)|348|342)|351|352|(4:354|(2:355|(3:357|(2:359|360)(2:368|369)|(2:362|363)(1:367))(2:370|371))|364|(1:366))|(1:381)|310))))(3:409|292|(0)(0))))|291|292|(0)(0))|416|417|(0)(0))|172|(1:174)(2:235|(1:237)(2:238|(1:240)(3:241|242|243)))|175|176|177|(2:179|(2:181|(2:227|228))(2:229|230))(1:231)|183|(1:185)|186|(3:188|(1:190)|(9:192|(1:194)(1:225)|195|(1:197)(1:224)|198|199|(1:201)(1:(1:217)(2:218|(1:220)(3:221|222|223)))|202|(2:214|215)(4:(2:205|(3:207|(1:209)|211))|212|213|155)))|226|211)(3:482|483|484)))|266|(0)|172|(0)(0)|175|176|177|(0)(0)|183|(0)|186|(0)|226|211)|171|172|(0)(0)|175|176|177|(0)(0)|183|(0)|186|(0)|226|211) */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x039c, code lost:
    
        if (r7 == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0941, code lost:
    
        if (r26.size() <= ((p091K4.C2357a7) r4.f3268m).f8484a.size()) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0808, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0809, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0435, code lost:
    
        if (r7.intValue() > (r10.intValue() + 1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x004a, code lost:
    
        if (r0 > 0) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083 A[LOOP:0: B:19:0x007b->B:21:0x0083, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9 A[LOOP:1: B:24:0x00b3->B:26:0x00b9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f8 A[LOOP:2: B:29:0x00f6->B:30:0x00f8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x09a4  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016b  */
    /* JADX WARN: Type inference failed for: r6v41, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v30, types: [java.lang.Object] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2357a7 m4593b(Media media) {
        Integer num;
        Integer episode;
        Integer seasonYear;
        Integer num2;
        Iterator it;
        int size;
        int i8;
        int size2;
        int i9;
        int size3;
        int i10;
        Iterator it2;
        C0911j c0911j;
        Object m7903z;
        Object obj;
        Iterator it3;
        int i11;
        Throwable th;
        C11862s c11862s;
        Integer num3;
        String str;
        InterfaceC2455h7 m4457c;
        C2182N6 c2182n6;
        String str2;
        ArrayList arrayList;
        C0911j c0911j2;
        ?? r62;
        int i12;
        C2427f7 c2427f7;
        Integer num4;
        C2182N6 c2182n62;
        Iterator it4;
        String str3;
        Object obj2;
        boolean z8;
        boolean z9;
        boolean z10;
        Object m7903z2;
        Throwable m1988a;
        Map map;
        Throwable th2;
        String str4;
        C0911j c0911j3;
        Double valueOf;
        C2399d7 c2399d7 = this;
        int i13 = 3;
        C11862s c11862s2 = c2399d7.f8692b;
        if (AbstractC7056w.m12384B0(media.getFormat(), "MOVIE", true) || AbstractC5444k.m9023c(media.getStatus(), "NOT_YET_RELEASED")) {
            return null;
        }
        Integer episodes = media.getEpisodes();
        if (episodes != null) {
            if (episodes.intValue() <= 0) {
                episodes = null;
            }
            if (episodes != null) {
                num = episodes;
                seasonYear = media.getSeasonYear();
                if (seasonYear == null) {
                    FuzzyDate startDate = media.getStartDate();
                    if (startDate == null) {
                        num2 = null;
                        List m4592j = m4592j(media);
                        C7047n c7047n = AbstractC2317X6.f8381a;
                        C7047n c7047n2 = AbstractC2017B9.f7277a;
                        List<String> list = m4592j;
                        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                        it = list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(AbstractC7049p.m12333E1(AbstractC2317X6.f8383c.m12327g((String) it.next(), "")).toString());
                        }
                        Integer m4172l = AbstractC2017B9.m4172l(arrayList2);
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        List<String> m4592j2 = m4592j(media);
                        ArrayList arrayList3 = new ArrayList();
                        for (String str5 : m4592j2) {
                            AbstractC1154w.m2361v0(arrayList3, AbstractC1148q.m2345h0(AbstractC2017B9.m4165e(str5), AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(':', str5, str5)).toString(), str5));
                        }
                        C7047n c7047n3 = AbstractC2317X6.f8381a;
                        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
                        size = arrayList3.size();
                        i8 = 0;
                        while (i8 < size) {
                            Object obj3 = arrayList3.get(i8);
                            i8++;
                            arrayList4.add(AbstractC2317X6.m4464j((String) obj3));
                        }
                        ArrayList arrayList5 = new ArrayList();
                        size2 = arrayList4.size();
                        i9 = 0;
                        while (i9 < size2) {
                            Object obj4 = arrayList4.get(i9);
                            i9++;
                            if (((String) obj4).length() >= 3) {
                                arrayList5.add(obj4);
                            }
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList6 = new ArrayList();
                        size3 = arrayList5.size();
                        i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList5.get(i10);
                            i10++;
                            String lowerCase = ((String) obj5).toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                            if (hashSet.add(lowerCase)) {
                                arrayList6.add(obj5);
                            }
                            i13 = 3;
                        }
                        it2 = AbstractC1147p.m2326l1(arrayList6, i13).iterator();
                        int i14 = 0;
                        C0911j c0911j4 = null;
                        Throwable th3 = null;
                        while (it2.hasNext()) {
                            String str6 = (String) it2.next();
                            try {
                                C7047n c7047n4 = AbstractC2317X6.f8381a;
                                String encode = URLEncoder.encode(str6, StandardCharsets.UTF_8.name());
                                AbstractC5444k.m9027g(encode, "encode(...)");
                                m7903z = AbstractC2317X6.m4462h(c2399d7.m4598g("/shows?search=" + encode + "&limit=20"), c11862s2);
                            } catch (Throwable th4) {
                                m7903z = AbstractC4759u.m7903z(th4);
                            }
                            Throwable m1988a2 = C0914m.m1988a(m7903z);
                            if (m1988a2 != null) {
                                if (m1988a2 instanceof InterruptedException) {
                                    throw m1988a2;
                                }
                                if (Thread.currentThread().isInterrupted()) {
                                    throw m1988a2;
                                }
                                th3 = m1988a2;
                            }
                            C1157z c1157z = C1157z.f3959m;
                            if (m7903z instanceof C0913l) {
                                m7903z = c1157z;
                            }
                            ArrayList arrayList7 = new ArrayList();
                            Iterator it5 = ((List) m7903z).iterator();
                            while (it5.hasNext()) {
                                Object next = it5.next();
                                Iterator it6 = it5;
                                C2140K6 c2140k6 = (C2140K6) next;
                                C7047n c7047n5 = AbstractC2317X6.f8381a;
                                Iterator it7 = it2;
                                AbstractC5444k.m9028h(c2140k6, "row");
                                String str7 = c2140k6.f7756d;
                                int i15 = i14;
                                if ((str7 == null || str7.equalsIgnoreCase("Anime")) && !linkedHashSet.contains(c2140k6.f7753a)) {
                                    arrayList7.add(next);
                                }
                                it5 = it6;
                                it2 = it7;
                                i14 = i15;
                            }
                            Iterator it8 = it2;
                            int i16 = i14;
                            ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(arrayList7, 10));
                            int size4 = arrayList7.size();
                            int i17 = 0;
                            while (i17 < size4) {
                                Object obj6 = arrayList7.get(i17);
                                int i18 = i17 + 1;
                                C2140K6 c2140k62 = (C2140K6) obj6;
                                C7047n c7047n6 = AbstractC2317X6.f8381a;
                                int i19 = size4;
                                String m4464j = AbstractC2317X6.m4464j(AbstractC2317X6.m4455a(c2140k62.f7754b));
                                Throwable th5 = th3;
                                Integer num5 = m4172l;
                                ArrayList arrayList9 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                                Iterator it9 = list.iterator();
                                while (it9.hasNext()) {
                                    arrayList9.add(AbstractC2317X6.m4464j((String) it9.next()));
                                }
                                ArrayList arrayList10 = new ArrayList();
                                int size5 = arrayList9.size();
                                C1157z c1157z2 = c1157z;
                                int i20 = 0;
                                while (i20 < size5) {
                                    Object obj7 = arrayList9.get(i20);
                                    i20++;
                                    ArrayList arrayList11 = arrayList9;
                                    String str8 = (String) obj7;
                                    AbstractC1154w.m2361v0(arrayList10, AbstractC1148q.m2345h0(str8, AbstractC2017B9.m4165e(str8)));
                                    size5 = size5;
                                    arrayList9 = arrayList11;
                                }
                                Iterator it10 = arrayList10.iterator();
                                if (it10.hasNext()) {
                                    double m4176p = AbstractC2017B9.m4176p((String) it10.next(), m4464j);
                                    while (it10.hasNext()) {
                                        m4176p = Math.max(m4176p, AbstractC2017B9.m4176p((String) it10.next(), m4464j));
                                        c0911j4 = c0911j4;
                                        it10 = it10;
                                    }
                                    c0911j3 = c0911j4;
                                    valueOf = Double.valueOf(m4176p);
                                } else {
                                    c0911j3 = c0911j4;
                                    valueOf = null;
                                }
                                double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
                                C7047n c7047n7 = AbstractC2317X6.f8381a;
                                if (AbstractC2317X6.m4456b(c2140k62.f7754b)) {
                                    doubleValue *= 0.95d;
                                }
                                arrayList8.add(new C0911j(c2140k62, Double.valueOf(doubleValue)));
                                size4 = i19;
                                i17 = i18;
                                th3 = th5;
                                m4172l = num5;
                                c1157z = c1157z2;
                                c0911j4 = c0911j3;
                            }
                            C0911j c0911j5 = c0911j4;
                            Throwable th6 = th3;
                            Integer num6 = m4172l;
                            C1157z c1157z3 = c1157z;
                            ArrayList arrayList12 = new ArrayList();
                            int size6 = arrayList8.size();
                            int i21 = 0;
                            while (i21 < size6) {
                                Object obj8 = arrayList8.get(i21);
                                i21++;
                                if (((Number) ((C0911j) obj8).f3269n).doubleValue() >= 0.5d) {
                                    arrayList12.add(obj8);
                                }
                            }
                            Iterator it11 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList12, new C2133K(24)), 3).iterator();
                            i14 = i16;
                            th3 = th6;
                            c0911j4 = c0911j5;
                            while (it11.hasNext()) {
                                C2140K6 c2140k63 = (C2140K6) ((C0911j) it11.next()).f3268m;
                                linkedHashSet.add(c2140k63.f7753a);
                                int i22 = i14 + 1;
                                try {
                                    C7047n c7047n8 = AbstractC2317X6.f8381a;
                                    String m4598g = c2399d7.m4598g("/shows/" + c2140k63.f7753a);
                                    AbstractC5444k.m9028h(c11862s2, "json");
                                    AbstractC5444k.m9028h(m4598g, "body");
                                    C2224Q6 c2224q6 = ((C2265T6) c11862s2.m19038b(m4598g, C2265T6.Companion.serializer())).f8221a;
                                    if (c2224q6 != null) {
                                        boolean m12354c1 = AbstractC7049p.m12354c1(c2224q6.f8081a);
                                        obj = c2224q6;
                                    }
                                    obj = null;
                                } catch (Throwable th7) {
                                    obj = AbstractC4759u.m7903z(th7);
                                }
                                Throwable m1988a3 = C0914m.m1988a(obj);
                                if (m1988a3 != null) {
                                    if (m1988a3 instanceof InterruptedException) {
                                        throw m1988a3;
                                    }
                                    if (Thread.currentThread().isInterrupted()) {
                                        throw m1988a3;
                                    }
                                    th3 = m1988a3;
                                }
                                boolean z11 = obj instanceof C0913l;
                                Object obj9 = obj;
                                if (z11) {
                                    obj9 = null;
                                }
                                C2224Q6 c2224q62 = (C2224Q6) obj9;
                                if (c2224q62 == null) {
                                    it3 = it11;
                                    i11 = i22;
                                    c11862s = c11862s2;
                                } else {
                                    C7047n c7047n9 = AbstractC2317X6.f8381a;
                                    List list2 = c2224q62.f8084d;
                                    ArrayList arrayList13 = new ArrayList();
                                    for (Object obj10 : list2) {
                                        C2182N6 c2182n63 = (C2182N6) obj10;
                                        Iterator it12 = it11;
                                        if (c2182n63.f7948b > 0 && c2182n63.f7952f > 0) {
                                            arrayList13.add(obj10);
                                        }
                                        it11 = it12;
                                    }
                                    it3 = it11;
                                    List m2324j1 = AbstractC1147p.m2324j1(arrayList13, new C2133K(23));
                                    boolean isEmpty = m2324j1.isEmpty();
                                    C2413e7 c2413e7 = C2413e7.f8744a;
                                    String str9 = c2224q62.f8082b;
                                    if (!isEmpty) {
                                        Integer num7 = c2224q62.f8083c;
                                        List list3 = (num7 == null || num2 == null) ? m2324j1 : m2324j1;
                                        i11 = i22;
                                        ArrayList arrayList14 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                                        Iterator it13 = list.iterator();
                                        while (it13.hasNext()) {
                                            arrayList14.add(AbstractC2317X6.m4458d((String) it13.next()));
                                        }
                                        ArrayList arrayList15 = new ArrayList();
                                        int size7 = arrayList14.size();
                                        th = th3;
                                        int i23 = 0;
                                        while (i23 < size7) {
                                            C11862s c11862s3 = c11862s2;
                                            Object obj11 = arrayList14.get(i23);
                                            i23++;
                                            if (!AbstractC7049p.m12354c1((String) obj11)) {
                                                arrayList15.add(obj11);
                                            }
                                            c11862s2 = c11862s3;
                                        }
                                        c11862s = c11862s2;
                                        boolean isEmpty2 = arrayList15.isEmpty();
                                        C7047n c7047n10 = AbstractC2317X6.f8381a;
                                        if (isEmpty2) {
                                            num3 = num7;
                                            str = str9;
                                        } else {
                                            String m4458d = AbstractC2317X6.m4458d(AbstractC2317X6.m4455a(str9));
                                            ArrayList arrayList16 = new ArrayList();
                                            Iterator it14 = list3.iterator();
                                            while (it14.hasNext()) {
                                                C2182N6 c2182n64 = (C2182N6) it14.next();
                                                Iterator it15 = it14;
                                                String str10 = c2182n64.f7949c;
                                                if (str10 == null) {
                                                    str10 = "";
                                                }
                                                String m4458d2 = AbstractC2317X6.m4458d(str10);
                                                Integer num8 = num7;
                                                String str11 = str9;
                                                if (m4458d2.length() >= 6 && !AbstractC2317X6.f8384d.m12325e(m4458d2) && !m4458d2.equals(m4458d) && !arrayList15.isEmpty()) {
                                                    int size8 = arrayList15.size();
                                                    int i24 = 0;
                                                    while (i24 < size8) {
                                                        Object obj12 = arrayList15.get(i24);
                                                        i24++;
                                                        str2 = m4458d;
                                                        String str12 = (String) obj12;
                                                        arrayList = arrayList15;
                                                        if (AbstractC7049p.m12340O0(str12, m4458d2, false)) {
                                                            c0911j2 = new C0911j(c2182n64, Integer.valueOf(m4458d2.length()));
                                                            break;
                                                        }
                                                        arrayList15 = arrayList;
                                                        m4458d = str2;
                                                    }
                                                }
                                                str2 = m4458d;
                                                arrayList = arrayList15;
                                                c0911j2 = null;
                                                if (c0911j2 != null) {
                                                    arrayList16.add(c0911j2);
                                                }
                                                it14 = it15;
                                                num7 = num8;
                                                str9 = str11;
                                                arrayList15 = arrayList;
                                                m4458d = str2;
                                            }
                                            num3 = num7;
                                            str = str9;
                                            if (!arrayList16.isEmpty()) {
                                                Iterator it16 = arrayList16.iterator();
                                                if (!it16.hasNext()) {
                                                    throw new NoSuchElementException();
                                                }
                                                int intValue = ((Number) ((C0911j) it16.next()).f3269n).intValue();
                                                while (it16.hasNext()) {
                                                    int intValue2 = ((Number) ((C0911j) it16.next()).f3269n).intValue();
                                                    if (intValue < intValue2) {
                                                        intValue = intValue2;
                                                    }
                                                }
                                                ArrayList arrayList17 = new ArrayList();
                                                int size9 = arrayList16.size();
                                                int i25 = 0;
                                                while (i25 < size9) {
                                                    Object obj13 = arrayList16.get(i25);
                                                    i25++;
                                                    if (((Number) ((C0911j) obj13).f3269n).intValue() == intValue) {
                                                        arrayList17.add(obj13);
                                                    }
                                                }
                                                C0911j c0911j6 = (C0911j) AbstractC1147p.m2322h1(arrayList17);
                                                m4457c = (c0911j6 == null || (c2182n6 = (C2182N6) c0911j6.f3268m) == null) ? c2413e7 : AbstractC2317X6.m4457c(c2182n6, num);
                                                if (m4457c == null) {
                                                    C2182N6 c2182n65 = (C2182N6) AbstractC1147p.m2299K0(list3);
                                                    Integer num9 = c2182n65.f7950d;
                                                    if (num9 == null) {
                                                        num9 = num3;
                                                    }
                                                    C2182N6 c2182n66 = (C2182N6) AbstractC1147p.m2301M0(list3);
                                                    if (c2182n66 == null || c2182n66.f7948b != 1) {
                                                        r62 = c1157z3;
                                                    } else {
                                                        r62 = new ArrayList();
                                                        int i26 = 1;
                                                        for (Object obj14 : list3) {
                                                            boolean z12 = ((C2182N6) obj14).f7948b == i26;
                                                            i26++;
                                                            if (!z12) {
                                                                break;
                                                            }
                                                            r62.add(obj14);
                                                        }
                                                    }
                                                    if (num != null) {
                                                        int intValue3 = num.intValue();
                                                        if (num6 == null || num6.intValue() == 1) {
                                                            ArrayList arrayList18 = new ArrayList();
                                                            Iterator it17 = ((Iterable) r62).iterator();
                                                            int i27 = 0;
                                                            while (it17.hasNext()) {
                                                                Object next2 = it17.next();
                                                                Iterator it18 = it17;
                                                                int i28 = ((C2182N6) next2).f7952f + i27;
                                                                boolean z13 = i28 <= intValue3;
                                                                if (z13) {
                                                                    i27 = i28;
                                                                }
                                                                if (!z13) {
                                                                    break;
                                                                }
                                                                arrayList18.add(next2);
                                                                it17 = it18;
                                                            }
                                                            if (arrayList18.size() >= 2) {
                                                                if (i27 == intValue3 && (num9 == null || num2 == null || Math.abs(num9.intValue() - num2.intValue()) <= 1)) {
                                                                    c2427f7 = new C2427f7(arrayList18, false);
                                                                    i12 = 1;
                                                                    if (c2427f7 == null) {
                                                                    }
                                                                } else if (i27 < intValue3 && AbstractC2317X6.m4466l(num9, num2)) {
                                                                    i12 = 1;
                                                                    c2427f7 = new C2427f7(arrayList18, true);
                                                                    if (c2427f7 == null) {
                                                                        m4457c = c2427f7;
                                                                    } else {
                                                                        if (num6 == null) {
                                                                            num4 = Integer.valueOf(i12);
                                                                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                                                                Iterator it19 = list.iterator();
                                                                                while (it19.hasNext()) {
                                                                                    if (AbstractC2317X6.m4458d((String) it19.next()).equals(AbstractC2317X6.m4458d(AbstractC2317X6.m4455a(str)))) {
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            }
                                                                            num4 = null;
                                                                        } else {
                                                                            num4 = num6;
                                                                        }
                                                                        if (num4 != null) {
                                                                            Iterator it20 = list3.iterator();
                                                                            while (true) {
                                                                                if (!it20.hasNext()) {
                                                                                    obj2 = null;
                                                                                    break;
                                                                                }
                                                                                obj2 = it20.next();
                                                                                if (((C2182N6) obj2).f7948b == num4.intValue()) {
                                                                                    break;
                                                                                }
                                                                            }
                                                                            C2182N6 c2182n67 = (C2182N6) obj2;
                                                                            if (c2182n67 != null) {
                                                                                if (num6 != null) {
                                                                                    String m4458d3 = AbstractC2317X6.m4458d(AbstractC2317X6.m4455a(str));
                                                                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                                                                        for (String str13 : list) {
                                                                                            C7047n c7047n11 = AbstractC2017B9.f7277a;
                                                                                            if (AbstractC2317X6.m4458d(AbstractC2017B9.m4165e(AbstractC7049p.m12333E1(AbstractC2317X6.f8383c.m12327g(str13, "")).toString())).equals(m4458d3)) {
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                Integer num10 = c2182n67.f7950d;
                                                                                if (num6 != null) {
                                                                                    z8 = AbstractC2317X6.m4466l(num10, num2);
                                                                                } else {
                                                                                    Integer num11 = num10 == null ? num3 : num10;
                                                                                    if (num11 != null && num2 != null && Math.abs(num11.intValue() - num2.intValue()) > 1) {
                                                                                        z8 = false;
                                                                                    }
                                                                                    z8 = true;
                                                                                }
                                                                                if (z8) {
                                                                                    m4457c = AbstractC2317X6.m4457c(c2182n67, num);
                                                                                }
                                                                            }
                                                                            m4457c = c2413e7;
                                                                        } else {
                                                                            List list4 = list3;
                                                                            ArrayList arrayList19 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
                                                                            Iterator it21 = list4.iterator();
                                                                            while (it21.hasNext()) {
                                                                                C2182N6 c2182n68 = (C2182N6) it21.next();
                                                                                int i29 = c2182n68.f7948b;
                                                                                List list5 = list4;
                                                                                Integer num12 = c2182n68.f7950d;
                                                                                if (num12 != null) {
                                                                                    it4 = it21;
                                                                                    str3 = String.format("%04d-01-01", Arrays.copyOf(new Object[]{Integer.valueOf(num12.intValue())}, 1));
                                                                                } else {
                                                                                    it4 = it21;
                                                                                    str3 = null;
                                                                                }
                                                                                arrayList19.add(new C2642uc(i29, c2182n68.f7952f, str3));
                                                                                list4 = list5;
                                                                                it21 = it4;
                                                                            }
                                                                            List list6 = list4;
                                                                            C2642uc m4273i = AbstractC2131Jb.m4273i(arrayList19, num, num2, null);
                                                                            if (m4273i != null) {
                                                                                Iterator it22 = list6.iterator();
                                                                                while (true) {
                                                                                    if (!it22.hasNext()) {
                                                                                        c2182n62 = null;
                                                                                        break;
                                                                                    }
                                                                                    ?? next3 = it22.next();
                                                                                    if (((C2182N6) next3).f7948b == m4273i.f9476a) {
                                                                                        c2182n62 = next3;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                C2182N6 c2182n69 = c2182n62;
                                                                                if (c2182n69 != null) {
                                                                                    m4457c = new C2441g7(c2182n69, false);
                                                                                }
                                                                            }
                                                                            if (num != null && list3.size() == 1 && c2182n65.f7948b == 1 && c2182n65.f7952f < num.intValue() && AbstractC2317X6.m4466l(num9, num2)) {
                                                                                m4457c = new C2441g7(c2182n65, true);
                                                                            }
                                                                            m4457c = c2413e7;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        c2427f7 = null;
                                                        i12 = 1;
                                                        if (c2427f7 == null) {
                                                        }
                                                    }
                                                    i12 = 1;
                                                    c2427f7 = null;
                                                    if (c2427f7 == null) {
                                                    }
                                                }
                                                z9 = m4457c instanceof C2441g7;
                                                if (z9) {
                                                    z10 = ((C2441g7) m4457c).f8849b;
                                                } else if (m4457c instanceof C2427f7) {
                                                    z10 = ((C2427f7) m4457c).f8791b;
                                                } else {
                                                    if (!m4457c.equals(c2413e7)) {
                                                        throw new C0907f();
                                                    }
                                                    th3 = th;
                                                }
                                                m7903z2 = c2399d7.m4595d(c2224q62, m4457c, num);
                                                m1988a = C0914m.m1988a(m7903z2);
                                                if (m1988a == null) {
                                                    m1988a = th;
                                                } else {
                                                    if (m1988a instanceof InterruptedException) {
                                                        throw m1988a;
                                                    }
                                                    if (Thread.currentThread().isInterrupted()) {
                                                        throw m1988a;
                                                    }
                                                }
                                                if (m7903z2 instanceof C0913l) {
                                                    m7903z2 = null;
                                                }
                                                map = (Map) m7903z2;
                                                if (map != null) {
                                                    if (map.isEmpty()) {
                                                        map = null;
                                                    }
                                                    if (map != null) {
                                                        boolean z14 = z10;
                                                        th2 = m1988a;
                                                        C2357a7 c2357a7 = new C2357a7(((Number) c2399d7.f8695e.mo15a()).longValue(), map);
                                                        int i30 = (z14 ? 0 : 2) + (!AbstractC2317X6.m4456b(str) ? 1 : 0);
                                                        C3057n0 c3057n0 = C3057n0.f11008a;
                                                        Map map2 = map;
                                                        C0911j c0911j7 = new C0911j("anilistId", Integer.valueOf(media.getId()));
                                                        boolean z15 = m4457c instanceof C2427f7;
                                                        C0911j c0911j8 = new C0911j("plan", z15 ? "run" : "single");
                                                        if (z9) {
                                                            str4 = String.valueOf(((C2441g7) m4457c).f8848a.f7948b);
                                                        } else if (z15) {
                                                            str4 = AbstractC1147p.m2306R0(((C2427f7) m4457c).f8790a, ",", null, null, 0, null, new C2394d2(22), 30);
                                                        } else {
                                                            if (!m4457c.equals(c2413e7)) {
                                                                throw new C0907f();
                                                            }
                                                            str4 = "";
                                                        }
                                                        C3057n0.m5402f(c3057n0, "provider", "kartoons.catalog.planned", AbstractC1125G.m2226e0(c0911j7, c0911j8, new C0911j("seasons", str4), new C0911j("partial", Boolean.valueOf(z14)), new C0911j("channel", Boolean.valueOf(AbstractC2317X6.m4456b(str))), new C0911j("episodes", Integer.valueOf(map2.size())), new C0911j("probe", Integer.valueOf(i11))), 8);
                                                        if (i30 == 3) {
                                                            return c2357a7;
                                                        }
                                                        if (c0911j4 != null) {
                                                            Number number = (Number) c0911j4.f3269n;
                                                            if (i30 <= number.intValue()) {
                                                                if (i30 == number.intValue()) {
                                                                }
                                                                th3 = th2;
                                                            }
                                                        }
                                                        c0911j4 = new C0911j(c2357a7, Integer.valueOf(i30));
                                                        c2399d7 = this;
                                                        it11 = it3;
                                                        i14 = i11;
                                                        th3 = th2;
                                                        c11862s2 = c11862s;
                                                    }
                                                }
                                                th2 = m1988a;
                                                th3 = th2;
                                            }
                                        }
                                        m4457c = null;
                                        if (m4457c == null) {
                                        }
                                        z9 = m4457c instanceof C2441g7;
                                        if (z9) {
                                        }
                                        m7903z2 = c2399d7.m4595d(c2224q62, m4457c, num);
                                        m1988a = C0914m.m1988a(m7903z2);
                                        if (m1988a == null) {
                                        }
                                        if (m7903z2 instanceof C0913l) {
                                        }
                                        map = (Map) m7903z2;
                                        if (map != null) {
                                        }
                                        th2 = m1988a;
                                        th3 = th2;
                                    }
                                    i11 = i22;
                                    th = th3;
                                    c11862s = c11862s2;
                                    m4457c = c2413e7;
                                    str = str9;
                                    z9 = m4457c instanceof C2441g7;
                                    if (z9) {
                                    }
                                    m7903z2 = c2399d7.m4595d(c2224q62, m4457c, num);
                                    m1988a = C0914m.m1988a(m7903z2);
                                    if (m1988a == null) {
                                    }
                                    if (m7903z2 instanceof C0913l) {
                                    }
                                    map = (Map) m7903z2;
                                    if (map != null) {
                                    }
                                    th2 = m1988a;
                                    th3 = th2;
                                }
                                c2399d7 = this;
                                it11 = it3;
                                i14 = i11;
                                c11862s2 = c11862s;
                            }
                            c2399d7 = this;
                            it2 = it8;
                            m4172l = num6;
                        }
                        c0911j = c0911j4;
                        if (c0911j != null) {
                            return (C2357a7) c0911j.f3268m;
                        }
                        if (th3 == null) {
                            return null;
                        }
                        throw th3;
                    }
                    seasonYear = startDate.getYear();
                }
                num2 = seasonYear;
                List m4592j3 = m4592j(media);
                C7047n c7047n12 = AbstractC2317X6.f8381a;
                C7047n c7047n22 = AbstractC2017B9.f7277a;
                List<String> list7 = m4592j3;
                ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(list7, 10));
                it = list7.iterator();
                while (it.hasNext()) {
                }
                Integer m4172l2 = AbstractC2017B9.m4172l(arrayList22);
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                List<String> m4592j22 = m4592j(media);
                ArrayList arrayList32 = new ArrayList();
                while (r0.hasNext()) {
                }
                C7047n c7047n32 = AbstractC2317X6.f8381a;
                ArrayList arrayList42 = new ArrayList(AbstractC1149r.m2354q0(arrayList32, 10));
                size = arrayList32.size();
                i8 = 0;
                while (i8 < size) {
                }
                ArrayList arrayList52 = new ArrayList();
                size2 = arrayList42.size();
                i9 = 0;
                while (i9 < size2) {
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList62 = new ArrayList();
                size3 = arrayList52.size();
                i10 = 0;
                while (i10 < size3) {
                }
                it2 = AbstractC1147p.m2326l1(arrayList62, i13).iterator();
                int i142 = 0;
                C0911j c0911j42 = null;
                Throwable th32 = null;
                while (it2.hasNext()) {
                }
                c0911j = c0911j42;
                if (c0911j != null) {
                }
            }
        }
        NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
        if (nextAiringEpisode != null && (episode = nextAiringEpisode.getEpisode()) != null) {
            int intValue4 = episode.intValue() - 1;
            num = Integer.valueOf(intValue4);
        }
        num = null;
        seasonYear = media.getSeasonYear();
        if (seasonYear == null) {
        }
        num2 = seasonYear;
        List m4592j32 = m4592j(media);
        C7047n c7047n122 = AbstractC2317X6.f8381a;
        C7047n c7047n222 = AbstractC2017B9.f7277a;
        List<String> list72 = m4592j32;
        ArrayList arrayList222 = new ArrayList(AbstractC1149r.m2354q0(list72, 10));
        it = list72.iterator();
        while (it.hasNext()) {
        }
        Integer m4172l22 = AbstractC2017B9.m4172l(arrayList222);
        LinkedHashSet linkedHashSet22 = new LinkedHashSet();
        List<String> m4592j222 = m4592j(media);
        ArrayList arrayList322 = new ArrayList();
        while (r0.hasNext()) {
        }
        C7047n c7047n322 = AbstractC2317X6.f8381a;
        ArrayList arrayList422 = new ArrayList(AbstractC1149r.m2354q0(arrayList322, 10));
        size = arrayList322.size();
        i8 = 0;
        while (i8 < size) {
        }
        ArrayList arrayList522 = new ArrayList();
        size2 = arrayList422.size();
        i9 = 0;
        while (i9 < size2) {
        }
        HashSet hashSet22 = new HashSet();
        ArrayList arrayList622 = new ArrayList();
        size3 = arrayList522.size();
        i10 = 0;
        while (i10 < size3) {
        }
        it2 = AbstractC1147p.m2326l1(arrayList622, i13).iterator();
        int i1422 = 0;
        C0911j c0911j422 = null;
        Throwable th322 = null;
        while (it2.hasNext()) {
        }
        c0911j = c0911j422;
        if (c0911j != null) {
        }
    }

    /* renamed from: c */
    public final C2357a7 m4594c(Media media) {
        C2357a7 m4597f = m4597f(media.getId());
        if (m4597f != null) {
            return m4597f;
        }
        Object computeIfAbsent = ConcurrentMap$EL.computeIfAbsent(this.f8698h, Integer.valueOf(media.getId()), new C2081G3(2, new C2394d2(21)));
        AbstractC5444k.m9027g(computeIfAbsent, "computeIfAbsent(...)");
        ReentrantLock reentrantLock = (ReentrantLock) computeIfAbsent;
        try {
            reentrantLock.lockInterruptibly();
            try {
                C2357a7 m4597f2 = m4597f(media.getId());
                if (m4597f2 != null) {
                    return m4597f2;
                }
                C2357a7 m4593b = m4593b(media);
                if (m4593b != null) {
                    this.f8696f.put(Integer.valueOf(media.getId()), m4593b);
                    return m4593b;
                }
                this.f8697g.put(Integer.valueOf(media.getId()), this.f8695e.mo15a());
                throw new IllegalStateException("Kartoons has no entry for this title");
            } finally {
                reentrantLock.unlock();
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("Kartoons catalogue wait interrupted");
        }
    }

    /* renamed from: d */
    public final Map m4595d(C2224Q6 c2224q6, InterfaceC2455h7 interfaceC2455h7, Integer num) {
        char c6;
        ArrayList arrayList;
        if (interfaceC2455h7 instanceof C2441g7) {
            C7047n c7047n = AbstractC2317X6.f8381a;
            C2182N6 c2182n6 = ((C2441g7) interfaceC2455h7).f8848a;
            LinkedHashMap m4461g = AbstractC2317X6.m4461g(m4598g(m4591i(c2224q6, c2182n6)), this.f8692b);
            List list = c2224q6.f8084d;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                int i8 = ((C2182N6) obj).f7948b;
                if (1 <= i8 && i8 < c2182n6.f7948b) {
                    arrayList2.add(obj);
                }
            }
            int size = arrayList2.size();
            int i9 = 0;
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                i9 += ((C2182N6) obj2).f7952f;
            }
            return AbstractC2317X6.m4459e(m4461g, c2182n6.f7952f, AbstractC4759u.m7871M(Integer.valueOf(i9))).f7275b;
        }
        if (!(interfaceC2455h7 instanceof C2427f7)) {
            if (interfaceC2455h7.equals(C2413e7.f8744a)) {
                return C1119A.f3913m;
            }
            throw new C0907f();
        }
        List m2326l1 = AbstractC1147p.m2326l1(((C2427f7) interfaceC2455h7).f8790a, 40);
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
        Iterator it = m2326l1.iterator();
        while (it.hasNext()) {
            arrayList3.add(m4591i(c2224q6, (C2182N6) it.next()));
        }
        if (arrayList3.size() <= 1) {
            arrayList = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
            int size2 = arrayList3.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj3 = arrayList3.get(i11);
                i11++;
                arrayList.add(m4598g((String) obj3));
            }
            c6 = 0;
        } else {
            String str = this.f8699i;
            if (str == null) {
                str = (String) AbstractC1147p.m2299K0(this.f8694d);
            }
            int size3 = arrayList3.size();
            String[] strArr = new String[size3];
            AtomicReference atomicReference = new AtomicReference();
            CountDownLatch countDownLatch = new CountDownLatch(arrayList3.size());
            ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
            int size4 = arrayList3.size();
            int i12 = 0;
            int i13 = 0;
            while (i12 < size4) {
                Object obj4 = arrayList3.get(i12);
                int i14 = i12 + 1;
                int i15 = i13 + 1;
                if (i13 < 0) {
                    AbstractC1148q.m2353p0();
                    throw null;
                }
                String str2 = (String) obj4;
                C0937j m19710b = this.f8691a.m19710b(m4590h(str + str2));
                m19710b.m2009e(new C2385c7(atomicReference, countDownLatch, str2, strArr, i13));
                arrayList4.add(m19710b);
                i12 = i14;
                i13 = i15;
            }
            c6 = 0;
            try {
                countDownLatch.await();
                IOException iOException = (IOException) atomicReference.get();
                if (iOException != null) {
                    throw iOException;
                }
                arrayList = new ArrayList(size3);
                for (int i16 = 0; i16 < size3; i16++) {
                    String str3 = strArr[i16];
                    if (str3 == null) {
                        throw new IOException("Kartoons season list missing");
                    }
                    arrayList.add(str3);
                }
            } catch (InterruptedException unused) {
                int size5 = arrayList4.size();
                int i17 = 0;
                while (i17 < size5) {
                    Object obj5 = arrayList4.get(i17);
                    i17++;
                    ((C0937j) obj5).m2008d();
                }
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("Kartoons season lists interrupted");
            }
        }
        C7047n c7047n2 = AbstractC2317X6.f8381a;
        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size6 = arrayList.size();
        int i18 = 0;
        while (i18 < size6) {
            Object obj6 = arrayList.get(i18);
            i18++;
            C7047n c7047n3 = AbstractC2317X6.f8381a;
            arrayList5.add(AbstractC2317X6.m4461g((String) obj6, this.f8692b));
        }
        ArrayList m2339y1 = AbstractC1147p.m2339y1(m2326l1, arrayList5);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size7 = m2339y1.size();
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i21 < size7) {
            Object obj7 = m2339y1.get(i21);
            i21++;
            C0911j c0911j = (C0911j) obj7;
            C2182N6 c2182n62 = (C2182N6) c0911j.f3268m;
            Map map = (Map) c0911j.f3269n;
            int i22 = c2182n62.f7952f;
            Integer valueOf = Integer.valueOf(i19);
            Integer valueOf2 = Integer.valueOf(i20);
            Integer[] numArr = new Integer[2];
            numArr[c6] = valueOf;
            numArr[1] = valueOf2;
            C2014B6 m4459e = AbstractC2317X6.m4459e(map, i22, AbstractC1148q.m2345h0(numArr));
            Map map2 = m4459e.f7275b;
            Integer num2 = (Integer) AbstractC1147p.m2309U0(map2.keySet());
            int intValue = num2 != null ? num2.intValue() : 0;
            int i23 = c2182n62.f7952f;
            int i24 = m4459e.f7274a;
            if (i24 > 0) {
                for (Map.Entry entry : map2.entrySet()) {
                    Map.EL.putIfAbsent(linkedHashMap, Integer.valueOf(((Number) entry.getKey()).intValue() + i24), (String) entry.getValue());
                }
                i19 = Math.max(i19, i24 + intValue);
            } else {
                for (Map.Entry entry2 : map2.entrySet()) {
                    Map.EL.putIfAbsent(linkedHashMap, Integer.valueOf(((Number) entry2.getKey()).intValue() + i19), (String) entry2.getValue());
                }
                i19 = Math.max(i23, intValue) + i19;
            }
            i20 += i23;
        }
        if (num == null) {
            return linkedHashMap;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            if (((Number) entry3.getKey()).intValue() <= num.intValue()) {
                linkedHashMap2.put(entry3.getKey(), entry3.getValue());
            }
        }
        return linkedHashMap2;
    }

    /* renamed from: e */
    public final C2343Z6 m4596e(String str) {
        List m2347j0 = AbstractC1148q.m2347j0(this.f8699i);
        List list = this.f8694d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC5444k.m9023c((String) obj, this.f8699i)) {
                arrayList.add(obj);
            }
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(m2347j0, arrayList);
        int size = m2317c1.size();
        int i8 = 0;
        IOException e3 = null;
        while (i8 < size) {
            Object obj2 = m2317c1.get(i8);
            i8++;
            String str2 = (String) obj2;
            try {
                C12476J m2010f = this.f8691a.m19710b(m4590h(str2 + str)).m2010f();
                try {
                    int i9 = m2010f.f52603p;
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    C2343Z6 c2343z6 = new C2343Z6(i9, m19744m);
                    this.f8699i = str2;
                    m2010f.close();
                    return c2343z6;
                } finally {
                }
            } catch (IOException e8) {
                e3 = e8;
                if (Thread.currentThread().isInterrupted()) {
                    throw e3;
                }
            }
        }
        if (e3 != null) {
            throw e3;
        }
        throw new IOException("Kartoons unreachable");
    }

    /* renamed from: f */
    public final C2357a7 m4597f(int i8) {
        Integer valueOf = Integer.valueOf(i8);
        java.util.Map map = this.f8696f;
        C2357a7 c2357a7 = (C2357a7) map.get(valueOf);
        InterfaceC5040a interfaceC5040a = this.f8695e;
        if (c2357a7 != null) {
            if (((Number) interfaceC5040a.mo15a()).longValue() - c2357a7.f8485b < 10800000) {
                return c2357a7;
            }
        }
        Integer valueOf2 = Integer.valueOf(i8);
        java.util.Map map2 = this.f8697g;
        Long l8 = (Long) map2.get(valueOf2);
        if (l8 == null) {
            return null;
        }
        if (((Number) interfaceC5040a.mo15a()).longValue() - l8.longValue() < 21600000) {
            throw new IllegalStateException("Kartoons has no entry for this title");
        }
        return null;
    }

    /* renamed from: g */
    public final String m4598g(String str) {
        C2343Z6 m4596e = m4596e(str);
        int i8 = m4596e.f8442c;
        if (200 > i8 || i8 >= 300) {
            throw new C0052V(i8, str);
        }
        return m4596e.f8441b;
    }
}

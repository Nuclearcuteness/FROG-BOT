package p228a5;

import com.anilili.data.model.Media;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import p039E4.C0812O;
import p039E4.C0818V;
import p039E4.C0819W;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p059G6.C1325c;
import p059G6.C1326d;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p273f5.C7261g0;
import p293h7.AbstractC7635F;
import p293h7.C7648L0;
import p293h7.InterfaceC7631D;

/* renamed from: a5.H0 */
/* loaded from: classes3.dex */
public final class C5935H0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f23467q;

    /* renamed from: r */
    public C5457x f23468r;

    /* renamed from: s */
    public List f23469s;

    /* renamed from: t */
    public AbstractList f23470t;

    /* renamed from: u */
    public int f23471u;

    /* renamed from: v */
    public final /* synthetic */ byte[] f23472v;

    /* renamed from: w */
    public final /* synthetic */ C7261g0 f23473w;

    /* renamed from: x */
    public final /* synthetic */ C5945M0 f23474x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5935H0(byte[] bArr, C7261g0 c7261g0, C5945M0 c5945m0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23472v = bArr;
        this.f23473w = c7261g0;
        this.f23474x = c5945m0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5935H0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5935H0(this.f23472v, this.f23473w, this.f23474x, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:219:0x00e7, code lost:
    
        if (p194W5.AbstractC5427e.m8918c(r10, r5, r39) == r0) goto L114;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x020e A[EDGE_INSN: B:60:0x020e->B:61:0x020e BREAK  A[LOOP:0: B:46:0x01e4->B:54:0x01e4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x022a A[Catch: Exception -> 0x01fe, CancellationException -> 0x0204, LOOP:1: B:67:0x0228->B:68:0x022a, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #22 {CancellationException -> 0x0204, Exception -> 0x01fe, blocks: (B:49:0x01ed, B:52:0x01fa, B:68:0x022a, B:73:0x025b, B:78:0x029a, B:82:0x0273), top: B:48:0x01ed }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025b A[Catch: Exception -> 0x01fe, CancellationException -> 0x0204, TRY_ENTER, TryCatch #22 {CancellationException -> 0x0204, Exception -> 0x01fe, blocks: (B:49:0x01ed, B:52:0x01fa, B:68:0x022a, B:73:0x025b, B:78:0x029a, B:82:0x0273), top: B:48:0x01ed }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02bd  */
    /* JADX WARN: Type inference failed for: r10v1, types: [W6.x] */
    /* JADX WARN: Type inference failed for: r10v2, types: [W6.x] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37, types: [W6.x] */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v3, types: [W6.x] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.util.AbstractList] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v27, types: [W6.x] */
    /* JADX WARN: Type inference failed for: r3v32, types: [W6.x] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v71 */
    /* JADX WARN: Type inference failed for: r6v75 */
    /* JADX WARN: Type inference failed for: r6v76 */
    /* JADX WARN: Type inference failed for: r6v77 */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v19, types: [long] */
    /* JADX WARN: Type inference failed for: r7v23, types: [long] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v42 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object obj2;
        String str;
        int i8;
        ?? r10;
        long j8;
        String message;
        int i9;
        ?? r102;
        Object obj3;
        long j9;
        String str2;
        String str3;
        char c6;
        long nanoTime;
        C5457x c5457x;
        String str4;
        String str5;
        int i10;
        C5457x c5457x2;
        Object obj4;
        int i11;
        C5457x c5457x3;
        ?? r11;
        int i12;
        C1326d m8896I;
        C1326d m7859A;
        C5933G0 c5933g0;
        Object obj5;
        String str6;
        C7261g0 c7261g0;
        List list;
        ?? r3;
        long j10;
        String str7;
        C7261g0 c7261g02;
        long j11;
        String str8;
        Object obj6;
        C7261g0 c7261g03;
        ListIterator listIterator;
        C1325c c1325c;
        int m2224c0;
        int size;
        int i13;
        Iterator it;
        C5946N c5946n;
        AbstractList abstractList;
        C7261g0 c7261g04;
        long j12;
        long j13;
        ?? r103;
        ?? r62 = 1;
        ?? r63 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r72 = this.f23471u;
        C7261g0 c7261g05 = this.f23473w;
        byte[] bArr = this.f23472v;
        ?? r12 = "toLowerCase(...)";
        try {
            try {
                try {
                    if (r72 == 0) {
                        c6 = 2;
                        AbstractC4759u.m7881Y(obj);
                        nanoTime = System.nanoTime();
                        c5457x = new C5457x();
                        c5457x.f22113m = EnumC5948O.f23531n;
                        str4 = "toLowerCase(...)";
                        C3057n0.m5402f(C3057n0.f11008a, "mal_import", "import.started", AbstractC1125G.m2225d0(new C0911j("sourceBytes", new Integer(bArr.length))), 8);
                        try {
                            try {
                                try {
                                    C5946N c5946n2 = new C5946N((EnumC5948O) c5457x.f22113m, 0, 0);
                                    this.f23468r = c5457x;
                                    this.f23467q = nanoTime;
                                    this.f23471u = 1;
                                } catch (CancellationException e3) {
                                    e = e3;
                                    str5 = "mal_import";
                                    i10 = 8;
                                    c5457x2 = c5457x;
                                    str3 = str4;
                                    obj3 = "stage";
                                    j9 = nanoTime;
                                    str2 = str5;
                                    r102 = c5457x2;
                                    i9 = i10;
                                    C3057n0 c3057n0 = C3057n0.f11008a;
                                    String lowerCase = ((EnumC5948O) r102.f22113m).name().toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase, str3);
                                    C3057n0.m5402f(c3057n0, str2, "import.cancelled", AbstractC1125G.m2226e0(new C0911j(obj3, lowerCase), new C0911j("durationMs", new Long((System.nanoTime() - j9) / 1000000))), i9);
                                    throw e;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                obj4 = "mal_import";
                                obj2 = "stage";
                                str = str4;
                                i11 = 8;
                                c5457x3 = c5457x;
                                j8 = nanoTime;
                                r62 = obj4;
                                r10 = c5457x3;
                                i8 = i11;
                                C3057n0 c3057n02 = C3057n0.f11008a;
                                String lowerCase2 = ((EnumC5948O) r10.f22113m).name().toLowerCase(Locale.ROOT);
                                AbstractC5444k.m9027g(lowerCase2, str);
                                C0911j c0911j = new C0911j(obj2, lowerCase2);
                                C0911j c0911j2 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                                C0911j c0911j3 = new C0911j("errorType", e.getClass().getSimpleName());
                                message = e.getMessage();
                                if (message == null) {
                                    message = "none";
                                }
                                C3057n0.m5402f(c3057n02, r62, "import.failed", AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, new C0911j("message", message)), i8);
                                throw e;
                            }
                        } catch (CancellationException e9) {
                            e = e9;
                            str5 = "mal_import";
                            obj3 = "stage";
                            str3 = str4;
                            i10 = 8;
                            c5457x2 = c5457x;
                        }
                    } else {
                        if (r72 != 1) {
                            if (r72 != 2) {
                                if (r72 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                j13 = this.f23467q;
                                abstractList = this.f23470t;
                                List list2 = this.f23469s;
                                r103 = this.f23468r;
                                try {
                                    AbstractC4759u.m7881Y(obj);
                                    list = list2;
                                    str6 = "mal_import";
                                    str = "toLowerCase(...)";
                                    obj2 = "stage";
                                    obj5 = "entries";
                                    r72 = j13;
                                    c7261g05 = r103;
                                    try {
                                        C0812O c0812o = C0812O.f2913a;
                                        int m1855k = C0812O.m1855k(abstractList);
                                        int size2 = list.size();
                                        int size3 = abstractList.size() - m1855k;
                                        int size4 = list.size() - abstractList.size();
                                        C0819W c0819w = new C0819W(size2, m1855k, size3, size4);
                                        C3057n0.m5402f(C3057n0.f11008a, str6, "import.completed", AbstractC1125G.m2226e0(new C0911j(obj5, new Integer(size2)), new C0911j("added", new Integer(m1855k)), new C0911j("alreadySaved", new Integer(size3)), new C0911j("unmatched", new Integer(size4)), new C0911j("durationMs", new Long((System.nanoTime() - r72) / 1000000))), 8);
                                        return c0819w;
                                    } catch (CancellationException e10) {
                                        e = e10;
                                        r63 = str6;
                                        r12 = 8;
                                        str3 = str;
                                        obj3 = obj2;
                                        str2 = r63;
                                        j9 = r72;
                                        r102 = c7261g05;
                                        i9 = r12;
                                        C3057n0 c3057n03 = C3057n0.f11008a;
                                        String lowerCase3 = ((EnumC5948O) r102.f22113m).name().toLowerCase(Locale.ROOT);
                                        AbstractC5444k.m9027g(lowerCase3, str3);
                                        C3057n0.m5402f(c3057n03, str2, "import.cancelled", AbstractC1125G.m2226e0(new C0911j(obj3, lowerCase3), new C0911j("durationMs", new Long((System.nanoTime() - j9) / 1000000))), i9);
                                        throw e;
                                    } catch (Exception e11) {
                                        e = e11;
                                        j12 = r72;
                                        c7261g04 = c7261g05;
                                        str7 = str6;
                                        j10 = j12;
                                        c7261g02 = c7261g04;
                                        i8 = 8;
                                        r62 = str7;
                                        j8 = j10;
                                        r10 = c7261g02;
                                        C3057n0 c3057n022 = C3057n0.f11008a;
                                        String lowerCase22 = ((EnumC5948O) r10.f22113m).name().toLowerCase(Locale.ROOT);
                                        AbstractC5444k.m9027g(lowerCase22, str);
                                        C0911j c0911j4 = new C0911j(obj2, lowerCase22);
                                        C0911j c0911j22 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                                        C0911j c0911j32 = new C0911j("errorType", e.getClass().getSimpleName());
                                        message = e.getMessage();
                                        if (message == null) {
                                        }
                                        C3057n0.m5402f(c3057n022, r62, "import.failed", AbstractC1125G.m2226e0(c0911j4, c0911j22, c0911j32, new C0911j("message", message)), i8);
                                        throw e;
                                    }
                                } catch (CancellationException e12) {
                                    e = e12;
                                    str8 = "mal_import";
                                    str3 = "toLowerCase(...)";
                                    obj3 = "stage";
                                    j11 = j13;
                                    obj6 = r103;
                                    i9 = 8;
                                    str2 = str8;
                                    j9 = j11;
                                    r102 = obj6;
                                    C3057n0 c3057n032 = C3057n0.f11008a;
                                    String lowerCase32 = ((EnumC5948O) r102.f22113m).name().toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase32, str3);
                                    C3057n0.m5402f(c3057n032, str2, "import.cancelled", AbstractC1125G.m2226e0(new C0911j(obj3, lowerCase32), new C0911j("durationMs", new Long((System.nanoTime() - j9) / 1000000))), i9);
                                    throw e;
                                } catch (Exception e13) {
                                    e = e13;
                                    str7 = "mal_import";
                                    str = "toLowerCase(...)";
                                    obj2 = "stage";
                                    j10 = j13;
                                    c7261g02 = r103;
                                    i8 = 8;
                                    r62 = str7;
                                    j8 = j10;
                                    r10 = c7261g02;
                                    C3057n0 c3057n0222 = C3057n0.f11008a;
                                    String lowerCase222 = ((EnumC5948O) r10.f22113m).name().toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase222, str);
                                    C0911j c0911j42 = new C0911j(obj2, lowerCase222);
                                    C0911j c0911j222 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                                    C0911j c0911j322 = new C0911j("errorType", e.getClass().getSimpleName());
                                    message = e.getMessage();
                                    if (message == null) {
                                    }
                                    C3057n0.m5402f(c3057n0222, r62, "import.failed", AbstractC1125G.m2226e0(c0911j42, c0911j222, c0911j322, new C0911j("message", message)), i8);
                                    throw e;
                                }
                            }
                            j13 = this.f23467q;
                            ?? r22 = this.f23470t;
                            list = this.f23469s;
                            r3 = this.f23468r;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                str6 = "mal_import";
                                str = "toLowerCase(...)";
                                obj2 = "stage";
                                m7859A = r22;
                                obj5 = "entries";
                                r72 = j13;
                                c7261g03 = c7261g05;
                                try {
                                    C1326d m7898t = AbstractC4759u.m7898t(m7859A);
                                    ArrayList arrayList = new ArrayList();
                                    listIterator = m7898t.listIterator(0);
                                    while (true) {
                                        c1325c = (C1325c) listIterator;
                                        if (c1325c.hasNext()) {
                                            break;
                                        }
                                        try {
                                            Object next = c1325c.next();
                                            if (((Media) next).getIdMal() != null) {
                                                arrayList.add(next);
                                            }
                                        } catch (CancellationException e14) {
                                            e = e14;
                                            obj6 = r3;
                                            str8 = str6;
                                            str3 = str;
                                            obj3 = obj2;
                                            j11 = r72;
                                            i9 = 8;
                                            str2 = str8;
                                            j9 = j11;
                                            r102 = obj6;
                                            C3057n0 c3057n0322 = C3057n0.f11008a;
                                            String lowerCase322 = ((EnumC5948O) r102.f22113m).name().toLowerCase(Locale.ROOT);
                                            AbstractC5444k.m9027g(lowerCase322, str3);
                                            C3057n0.m5402f(c3057n0322, str2, "import.cancelled", AbstractC1125G.m2226e0(new C0911j(obj3, lowerCase322), new C0911j("durationMs", new Long((System.nanoTime() - j9) / 1000000))), i9);
                                            throw e;
                                        } catch (Exception e15) {
                                            e = e15;
                                            c7261g04 = r3;
                                            j12 = r72;
                                            str7 = str6;
                                            j10 = j12;
                                            c7261g02 = c7261g04;
                                            i8 = 8;
                                            r62 = str7;
                                            j8 = j10;
                                            r10 = c7261g02;
                                            C3057n0 c3057n02222 = C3057n0.f11008a;
                                            String lowerCase2222 = ((EnumC5948O) r10.f22113m).name().toLowerCase(Locale.ROOT);
                                            AbstractC5444k.m9027g(lowerCase2222, str);
                                            C0911j c0911j422 = new C0911j(obj2, lowerCase2222);
                                            C0911j c0911j2222 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                                            C0911j c0911j3222 = new C0911j("errorType", e.getClass().getSimpleName());
                                            message = e.getMessage();
                                            if (message == null) {
                                            }
                                            C3057n0.m5402f(c3057n02222, r62, "import.failed", AbstractC1125G.m2226e0(c0911j422, c0911j2222, c0911j3222, new C0911j("message", message)), i8);
                                            throw e;
                                        }
                                    }
                                    m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
                                    if (m2224c0 < 16) {
                                        m2224c0 = 16;
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                                    size = arrayList.size();
                                    i13 = 0;
                                    while (i13 < size) {
                                        Object obj7 = arrayList.get(i13);
                                        i13++;
                                        Integer idMal = ((Media) obj7).getIdMal();
                                        AbstractC5444k.m9025e(idMal);
                                        linkedHashMap.put(new Integer(idMal.intValue()), obj7);
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        Media media = (Media) linkedHashMap.get(new Integer(((C0818V) it.next()).f2960a));
                                        C0854p0 c0854p0 = media == null ? null : new C0854p0(media.getId(), 32, media.getAverageScore(), media.getTitle().getPreferred(), media.getCoverImage().getBest(), media.getFormat());
                                        if (c0854p0 != null) {
                                            arrayList2.add(c0854p0);
                                        }
                                    }
                                    EnumC5948O enumC5948O = EnumC5948O.f23533p;
                                    r3.f22113m = enumC5948O;
                                    c5946n = new C5946N(enumC5948O, 0, 0);
                                    this.f23468r = r3;
                                    this.f23469s = list;
                                    this.f23470t = arrayList2;
                                    this.f23467q = r72;
                                    this.f23471u = 3;
                                    if (AbstractC5427e.m8918c(c7261g03, c5946n, this) != enumC2975a) {
                                        c7261g05 = r3;
                                        abstractList = arrayList2;
                                        r72 = r72;
                                        C0812O c0812o2 = C0812O.f2913a;
                                        int m1855k2 = C0812O.m1855k(abstractList);
                                        int size22 = list.size();
                                        int size32 = abstractList.size() - m1855k2;
                                        int size42 = list.size() - abstractList.size();
                                        C0819W c0819w2 = new C0819W(size22, m1855k2, size32, size42);
                                        C3057n0.m5402f(C3057n0.f11008a, str6, "import.completed", AbstractC1125G.m2226e0(new C0911j(obj5, new Integer(size22)), new C0911j("added", new Integer(m1855k2)), new C0911j("alreadySaved", new Integer(size32)), new C0911j("unmatched", new Integer(size42)), new C0911j("durationMs", new Long((System.nanoTime() - r72) / 1000000))), 8);
                                        return c0819w2;
                                    }
                                    return enumC2975a;
                                } catch (CancellationException e16) {
                                    e = e16;
                                    r63 = str6;
                                    r12 = 8;
                                    c7261g05 = r3;
                                    str3 = str;
                                    obj3 = obj2;
                                    str2 = r63;
                                    j9 = r72;
                                    r102 = c7261g05;
                                    i9 = r12;
                                    C3057n0 c3057n03222 = C3057n0.f11008a;
                                    String lowerCase3222 = ((EnumC5948O) r102.f22113m).name().toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase3222, str3);
                                    C3057n0.m5402f(c3057n03222, str2, "import.cancelled", AbstractC1125G.m2226e0(new C0911j(obj3, lowerCase3222), new C0911j("durationMs", new Long((System.nanoTime() - j9) / 1000000))), i9);
                                    throw e;
                                } catch (Exception e17) {
                                    e = e17;
                                    r62 = str6;
                                    i8 = 8;
                                    r10 = r3;
                                    j8 = r72;
                                    C3057n0 c3057n022222 = C3057n0.f11008a;
                                    String lowerCase22222 = ((EnumC5948O) r10.f22113m).name().toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase22222, str);
                                    C0911j c0911j4222 = new C0911j(obj2, lowerCase22222);
                                    C0911j c0911j22222 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                                    C0911j c0911j32222 = new C0911j("errorType", e.getClass().getSimpleName());
                                    message = e.getMessage();
                                    if (message == null) {
                                    }
                                    C3057n0.m5402f(c3057n022222, r62, "import.failed", AbstractC1125G.m2226e0(c0911j4222, c0911j22222, c0911j32222, new C0911j("message", message)), i8);
                                    throw e;
                                }
                            } catch (C7648L0 e18) {
                                e = e18;
                                throw new IOException("MAL import timed out while matching titles with AniList. Check your connection, private DNS, or VPN, then try again.", e);
                            } catch (CancellationException e19) {
                                e = e19;
                                r103 = r3;
                                str8 = "mal_import";
                                str3 = "toLowerCase(...)";
                                obj3 = "stage";
                                j11 = j13;
                                obj6 = r103;
                                i9 = 8;
                                str2 = str8;
                                j9 = j11;
                                r102 = obj6;
                                C3057n0 c3057n032222 = C3057n0.f11008a;
                                String lowerCase32222 = ((EnumC5948O) r102.f22113m).name().toLowerCase(Locale.ROOT);
                                AbstractC5444k.m9027g(lowerCase32222, str3);
                                C3057n0.m5402f(c3057n032222, str2, "import.cancelled", AbstractC1125G.m2226e0(new C0911j(obj3, lowerCase32222), new C0911j("durationMs", new Long((System.nanoTime() - j9) / 1000000))), i9);
                                throw e;
                            } catch (Exception e20) {
                                e = e20;
                                r103 = r3;
                                str7 = "mal_import";
                                str = "toLowerCase(...)";
                                obj2 = "stage";
                                j10 = j13;
                                c7261g02 = r103;
                                i8 = 8;
                                r62 = str7;
                                j8 = j10;
                                r10 = c7261g02;
                                C3057n0 c3057n0222222 = C3057n0.f11008a;
                                String lowerCase222222 = ((EnumC5948O) r10.f22113m).name().toLowerCase(Locale.ROOT);
                                AbstractC5444k.m9027g(lowerCase222222, str);
                                C0911j c0911j42222 = new C0911j(obj2, lowerCase222222);
                                C0911j c0911j222222 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                                C0911j c0911j322222 = new C0911j("errorType", e.getClass().getSimpleName());
                                message = e.getMessage();
                                if (message == null) {
                                }
                                C3057n0.m5402f(c3057n0222222, r62, "import.failed", AbstractC1125G.m2226e0(c0911j42222, c0911j222222, c0911j322222, new C0911j("message", message)), i8);
                                throw e;
                            }
                        }
                        c6 = 2;
                        nanoTime = this.f23467q;
                        c5457x = this.f23468r;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            str4 = "toLowerCase(...)";
                        } catch (CancellationException e21) {
                            e = e21;
                            c5457x2 = c5457x;
                            str5 = "mal_import";
                            str3 = "toLowerCase(...)";
                            obj3 = "stage";
                            i10 = 8;
                            j9 = nanoTime;
                            str2 = str5;
                            r102 = c5457x2;
                            i9 = i10;
                            C3057n0 c3057n0322222 = C3057n0.f11008a;
                            String lowerCase322222 = ((EnumC5948O) r102.f22113m).name().toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase322222, str3);
                            C3057n0.m5402f(c3057n0322222, str2, "import.cancelled", AbstractC1125G.m2226e0(new C0911j(obj3, lowerCase322222), new C0911j("durationMs", new Long((System.nanoTime() - j9) / 1000000))), i9);
                            throw e;
                        } catch (Exception e22) {
                            e = e22;
                            c5457x3 = c5457x;
                            obj4 = "mal_import";
                            str = "toLowerCase(...)";
                            obj2 = "stage";
                            i11 = 8;
                            j8 = nanoTime;
                            r62 = obj4;
                            r10 = c5457x3;
                            i8 = i11;
                            C3057n0 c3057n02222222 = C3057n0.f11008a;
                            String lowerCase2222222 = ((EnumC5948O) r10.f22113m).name().toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase2222222, str);
                            C0911j c0911j422222 = new C0911j(obj2, lowerCase2222222);
                            C0911j c0911j2222222 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                            C0911j c0911j3222222 = new C0911j("errorType", e.getClass().getSimpleName());
                            message = e.getMessage();
                            if (message == null) {
                            }
                            C3057n0.m5402f(c3057n02222222, r62, "import.failed", AbstractC1125G.m2226e0(c0911j422222, c0911j2222222, c0911j3222222, new C0911j("message", message)), i8);
                            throw e;
                        }
                    }
                    if (m8896I.isEmpty()) {
                        r63 = "mal_import";
                        obj2 = "stage";
                        str = str4;
                        i12 = 8;
                        r12 = 8;
                        try {
                            AbstractC3656a.m6785J(EnumC3170a.f11375I0, new Object[0], "The file parsed as a MyAnimeList export but listed no anime.", null, AbstractC1125G.m2225d0(new C0911j("sourceBytes", new Integer(bArr.length))), 4);
                            throw null;
                        } catch (CancellationException e23) {
                            e = e23;
                            r72 = nanoTime;
                            c7261g05 = r11;
                            str3 = str;
                            obj3 = obj2;
                            str2 = r63;
                            j9 = r72;
                            r102 = c7261g05;
                            i9 = r12;
                            C3057n0 c3057n03222222 = C3057n0.f11008a;
                            String lowerCase3222222 = ((EnumC5948O) r102.f22113m).name().toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase3222222, str3);
                            C3057n0.m5402f(c3057n03222222, str2, "import.cancelled", AbstractC1125G.m2226e0(new C0911j(obj3, lowerCase3222222), new C0911j("durationMs", new Long((System.nanoTime() - j9) / 1000000))), i9);
                            throw e;
                        } catch (Exception e24) {
                            e = e24;
                            j8 = nanoTime;
                            r10 = r11;
                            r62 = r63;
                            i8 = i12;
                            C3057n0 c3057n022222222 = C3057n0.f11008a;
                            String lowerCase22222222 = ((EnumC5948O) r10.f22113m).name().toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase22222222, str);
                            C0911j c0911j4222222 = new C0911j(obj2, lowerCase22222222);
                            C0911j c0911j22222222 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                            C0911j c0911j32222222 = new C0911j("errorType", e.getClass().getSimpleName());
                            message = e.getMessage();
                            if (message == null) {
                            }
                            C3057n0.m5402f(c3057n022222222, r62, "import.failed", AbstractC1125G.m2226e0(c0911j4222222, c0911j22222222, c0911j32222222, new C0911j("message", message)), i8);
                            throw e;
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m8896I, 10));
                    ListIterator listIterator2 = m8896I.listIterator(0);
                    while (true) {
                        C1325c c1325c2 = (C1325c) listIterator2;
                        if (!c1325c2.hasNext()) {
                            break;
                        }
                        try {
                            arrayList3.add(new Integer(((C0818V) c1325c2.next()).f2960a));
                        } catch (CancellationException e25) {
                            e = e25;
                            j11 = nanoTime;
                            str8 = "mal_import";
                            obj6 = r11;
                            obj3 = "stage";
                            str3 = str4;
                            i9 = 8;
                            str2 = str8;
                            j9 = j11;
                            r102 = obj6;
                            C3057n0 c3057n032222222 = C3057n0.f11008a;
                            String lowerCase32222222 = ((EnumC5948O) r102.f22113m).name().toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase32222222, str3);
                            C3057n0.m5402f(c3057n032222222, str2, "import.cancelled", AbstractC1125G.m2226e0(new C0911j(obj3, lowerCase32222222), new C0911j("durationMs", new Long((System.nanoTime() - j9) / 1000000))), i9);
                            throw e;
                        } catch (Exception e26) {
                            e = e26;
                            j10 = nanoTime;
                            str7 = "mal_import";
                            c7261g02 = r11;
                            obj2 = "stage";
                            str = str4;
                            i8 = 8;
                            r62 = str7;
                            j8 = j10;
                            r10 = c7261g02;
                            C3057n0 c3057n0222222222 = C3057n0.f11008a;
                            String lowerCase222222222 = ((EnumC5948O) r10.f22113m).name().toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase222222222, str);
                            C0911j c0911j42222222 = new C0911j(obj2, lowerCase222222222);
                            C0911j c0911j222222222 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                            C0911j c0911j322222222 = new C0911j("errorType", e.getClass().getSimpleName());
                            message = e.getMessage();
                            if (message == null) {
                            }
                            C3057n0.m5402f(c3057n0222222222, r62, "import.failed", AbstractC1125G.m2226e0(c0911j42222222, c0911j222222222, c0911j322222222, new C0911j("message", message)), i8);
                            throw e;
                        }
                    }
                    ArrayList m2293E0 = AbstractC1147p.m2293E0(AbstractC1147p.m2295G0(arrayList3), 50);
                    int size5 = m2293E0.size();
                    if (size5 < 1) {
                        size5 = 1;
                    }
                    long j14 = (size5 * 5000) + 180000;
                    if (j14 > 600000) {
                        j14 = 600000;
                    }
                    C3057n0 c3057n04 = C3057n0.f11008a;
                    C0911j c0911j5 = new C0911j("entries", new Integer(m8896I.f4575n));
                    try {
                        C0911j c0911j6 = new C0911j("batches", new Integer(m2293E0.size()));
                        C0911j c0911j7 = new C0911j("timeoutMs", new Long(j14));
                        C0911j[] c0911jArr = new C0911j[3];
                        c0911jArr[0] = c0911j5;
                        c0911jArr[1] = c0911j6;
                        c0911jArr[c6] = c0911j7;
                        try {
                            C3057n0.m5402f(c3057n04, "mal_import", "matching.started", AbstractC1125G.m2226e0(c0911jArr), 8);
                            C5945M0 c5945m0 = this.f23474x;
                            m7859A = AbstractC4759u.m7859A();
                            r11.f22113m = EnumC5948O.f23532o;
                            try {
                                obj5 = "entries";
                                str6 = "mal_import";
                                str = str4;
                                c7261g0 = c7261g05;
                                obj2 = "stage";
                                try {
                                    c5933g0 = new C5933G0(m2293E0, c7261g0, r11, c5945m0, m7859A, null);
                                    this.f23468r = r11;
                                    this.f23469s = m8896I;
                                    this.f23470t = m7859A;
                                } catch (C7648L0 e27) {
                                    e = e27;
                                } catch (CancellationException e28) {
                                    e = e28;
                                    r63 = str6;
                                } catch (Exception e29) {
                                    e = e29;
                                    r63 = str6;
                                }
                            } catch (C7648L0 e30) {
                                e = e30;
                            }
                        } catch (CancellationException e31) {
                            e = e31;
                            r63 = "mal_import";
                            str = str4;
                            obj2 = "stage";
                        } catch (Exception e32) {
                            e = e32;
                            r63 = "mal_import";
                            str = str4;
                            obj2 = "stage";
                        }
                    } catch (CancellationException e33) {
                        e = e33;
                        r63 = "mal_import";
                        str = str4;
                        obj2 = "stage";
                    } catch (Exception e34) {
                        e = e34;
                        r63 = "mal_import";
                        str = str4;
                        obj2 = "stage";
                    }
                    try {
                        this.f23467q = nanoTime;
                        this.f23471u = 2;
                        if (AbstractC7635F.m13217I(j14, c5933g0, this) != enumC2975a) {
                            r72 = nanoTime;
                            list = m8896I;
                            r3 = r11;
                            c7261g03 = c7261g0;
                            C1326d m7898t2 = AbstractC4759u.m7898t(m7859A);
                            ArrayList arrayList4 = new ArrayList();
                            listIterator = m7898t2.listIterator(0);
                            while (true) {
                                c1325c = (C1325c) listIterator;
                                if (c1325c.hasNext()) {
                                }
                            }
                            m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList4, 10));
                            if (m2224c0 < 16) {
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
                            size = arrayList4.size();
                            i13 = 0;
                            while (i13 < size) {
                            }
                            ArrayList arrayList22 = new ArrayList();
                            it = list.iterator();
                            while (it.hasNext()) {
                            }
                            EnumC5948O enumC5948O2 = EnumC5948O.f23533p;
                            r3.f22113m = enumC5948O2;
                            c5946n = new C5946N(enumC5948O2, 0, 0);
                            this.f23468r = r3;
                            this.f23469s = list;
                            this.f23470t = arrayList22;
                            this.f23467q = r72;
                            this.f23471u = 3;
                            if (AbstractC5427e.m8918c(c7261g03, c5946n, this) != enumC2975a) {
                            }
                        }
                        return enumC2975a;
                    } catch (C7648L0 e35) {
                        e = e35;
                        throw new IOException("MAL import timed out while matching titles with AniList. Check your connection, private DNS, or VPN, then try again.", e);
                    } catch (CancellationException e36) {
                        e = e36;
                        r63 = str6;
                        r12 = 8;
                        r72 = nanoTime;
                        c7261g05 = r11;
                        str3 = str;
                        obj3 = obj2;
                        str2 = r63;
                        j9 = r72;
                        r102 = c7261g05;
                        i9 = r12;
                        C3057n0 c3057n0322222222 = C3057n0.f11008a;
                        String lowerCase322222222 = ((EnumC5948O) r102.f22113m).name().toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase322222222, str3);
                        C3057n0.m5402f(c3057n0322222222, str2, "import.cancelled", AbstractC1125G.m2226e0(new C0911j(obj3, lowerCase322222222), new C0911j("durationMs", new Long((System.nanoTime() - j9) / 1000000))), i9);
                        throw e;
                    } catch (Exception e37) {
                        e = e37;
                        r63 = str6;
                        i12 = 8;
                        j8 = nanoTime;
                        r10 = r11;
                        r62 = r63;
                        i8 = i12;
                        C3057n0 c3057n02222222222 = C3057n0.f11008a;
                        String lowerCase2222222222 = ((EnumC5948O) r10.f22113m).name().toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase2222222222, str);
                        C0911j c0911j422222222 = new C0911j(obj2, lowerCase2222222222);
                        C0911j c0911j2222222222 = new C0911j("durationMs", new Long((System.nanoTime() - j8) / 1000000));
                        C0911j c0911j3222222222 = new C0911j("errorType", e.getClass().getSimpleName());
                        message = e.getMessage();
                        if (message == null) {
                        }
                        C3057n0.m5402f(c3057n02222222222, r62, "import.failed", AbstractC1125G.m2226e0(c0911j422222222, c0911j2222222222, c0911j3222222222, new C0911j("message", message)), i8);
                        throw e;
                    }
                } catch (CancellationException e38) {
                    e = e38;
                    r63 = "mal_import";
                    obj2 = "stage";
                    str = str4;
                } catch (Exception e39) {
                    e = e39;
                    r63 = "mal_import";
                    obj2 = "stage";
                    str = str4;
                }
                m8896I = AbstractC5427e.m8896I(bArr);
            } catch (CancellationException e40) {
                e = e40;
                r63 = "mal_import";
                obj2 = "stage";
                str = str4;
            } catch (Exception e41) {
                e = e41;
                r63 = "mal_import";
                obj2 = "stage";
                str = str4;
            }
            r11 = c5457x;
        } catch (CancellationException e42) {
            e = e42;
        } catch (Exception e43) {
            e = e43;
            j8 = r72;
            r10 = c7261g05;
            i8 = r12;
        }
    }
}

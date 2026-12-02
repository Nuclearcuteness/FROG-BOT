package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p091K4.C2321Xa;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5453t;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7640H0;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;
import p300i5.C7854G;
import p313j7.EnumC8943a;
import p322k7.C9511e;
import p322k7.C9528m0;
import p340m7.C10207e;

/* renamed from: k5.V4 */
/* loaded from: classes3.dex */
public final class C9187V4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C9528m0 f38685A;

    /* renamed from: B */
    public final /* synthetic */ C7640H0 f38686B;

    /* renamed from: C */
    public final /* synthetic */ C7703r f38687C;

    /* renamed from: D */
    public final /* synthetic */ boolean f38688D;

    /* renamed from: E */
    public final /* synthetic */ Map f38689E;

    /* renamed from: q */
    public C5453t f38690q;

    /* renamed from: r */
    public C9245b7 f38691r;

    /* renamed from: s */
    public String f38692s;

    /* renamed from: t */
    public int f38693t;

    /* renamed from: u */
    public final /* synthetic */ C9144Q5 f38694u;

    /* renamed from: v */
    public final /* synthetic */ Long f38695v;

    /* renamed from: w */
    public final /* synthetic */ C10207e f38696w;

    /* renamed from: x */
    public final /* synthetic */ C9080J4 f38697x;

    /* renamed from: y */
    public final /* synthetic */ C9196W4 f38698y;

    /* renamed from: z */
    public final /* synthetic */ List f38699z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9187V4(C9144Q5 c9144q5, Long l8, C10207e c10207e, C9080J4 c9080j4, C9196W4 c9196w4, List list, C9528m0 c9528m0, C7640H0 c7640h0, C7703r c7703r, boolean z8, Map map, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38694u = c9144q5;
        this.f38695v = l8;
        this.f38696w = c10207e;
        this.f38697x = c9080j4;
        this.f38698y = c9196w4;
        this.f38699z = list;
        this.f38685A = c9528m0;
        this.f38686B = c7640h0;
        this.f38687C = c7703r;
        this.f38688D = z8;
        this.f38689E = map;
    }

    /* renamed from: s */
    public static final Object m15328s(boolean z8, C9245b7 c9245b7, C7703r c7703r, C9528m0 c9528m0, C9196W4 c9196w4, C9080J4 c9080j4, Map map, Set set, C5453t c5453t, Long l8, C10207e c10207e, List list, long j8, long j9, AbstractC3103i abstractC3103i) {
        Object mo5838b = new C9511e(new C9072I5(list, j9, new C7854G(list, c7703r, c9528m0, 9), z8, AbstractC9090K5.f38145a, c9245b7, j8, new C9160S4(c9196w4, c9080j4, map, null), null), C2724k.f9706m, -2, EnumC8943a.f37468m).mo5838b(new C9178U4(c9528m0, set, c5453t, l8, c10207e, c9196w4), abstractC3103i);
        return mo5838b == EnumC2975a.f10724m ? mo5838b : C0900B.f3255a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9187V4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9187V4(this.f38694u, this.f38695v, this.f38696w, this.f38697x, this.f38698y, this.f38699z, this.f38685A, this.f38686B, this.f38687C, this.f38688D, this.f38689E, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0196, code lost:
    
        if (p293h7.AbstractC7635F.m13230k(r4, r23) != r2) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00a8 A[Catch: all -> 0x0026, TryCatch #4 {all -> 0x0026, blocks: (B:7:0x001c, B:19:0x003a, B:26:0x011d, B:27:0x0139, B:29:0x013f, B:36:0x0150, B:32:0x0154, B:96:0x0043, B:98:0x009f, B:101:0x00a8, B:103:0x00b0, B:105:0x00b6, B:107:0x00bd, B:110:0x00cb, B:111:0x00cf, B:113:0x00d5, B:119:0x00e8, B:128:0x004c, B:133:0x005c, B:136:0x0062, B:138:0x0066, B:139:0x006e, B:141:0x0078, B:143:0x007c, B:146:0x0085, B:148:0x008f), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013f A[Catch: all -> 0x0026, TryCatch #4 {all -> 0x0026, blocks: (B:7:0x001c, B:19:0x003a, B:26:0x011d, B:27:0x0139, B:29:0x013f, B:36:0x0150, B:32:0x0154, B:96:0x0043, B:98:0x009f, B:101:0x00a8, B:103:0x00b0, B:105:0x00b6, B:107:0x00bd, B:110:0x00cb, B:111:0x00cf, B:113:0x00d5, B:119:0x00e8, B:128:0x004c, B:133:0x005c, B:136:0x0062, B:138:0x0066, B:139:0x006e, B:141:0x0078, B:143:0x007c, B:146:0x0085, B:148:0x008f), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0117  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.util.List, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.lang.Object, java.util.List, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0900B c0900b;
        ?? r3;
        C7640H0 c7640h0;
        C5453t c5453t;
        C9245b7 m15219a;
        String str;
        Object m15446c;
        String str2;
        C10207e c10207e;
        String str3;
        C9245b7 c9245b7;
        C9245b7 c9245b72;
        C5453t c5453t2;
        boolean z8;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj2;
        C0900B c0900b2;
        C7640H0 c7640h02;
        ?? r32;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38693t;
        C9528m0 c9528m0 = this.f38685A;
        C0900B c0900b3 = C0900B.f3255a;
        C7640H0 c7640h03 = this.f38686B;
        List list = this.f38699z;
        C9196W4 c9196w4 = this.f38698y;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c5453t = new C5453t();
                Long l8 = this.f38695v;
                C9144Q5 c9144q5 = this.f38694u;
                c5453t.f22109m = (c9144q5 == null || l8 == null) ? false : true;
                if (c9144q5 != null && l8 != null && (c10207e = this.f38696w) != null) {
                    AbstractC7635F.m13243x(c10207e, null, null, new C9134P4(c9196w4, c9144q5, l8, null), 3);
                }
                m15219a = this.f38697x.m15219a(c9196w4.f38754a);
                if (c9144q5 != null) {
                    C9263d5 c9263d5 = c9144q5.f38432a;
                    if (c9263d5 != null) {
                        str2 = c9263d5.f39042a;
                        if (str2 == null) {
                        }
                        c9245b7 = m15219a;
                        C5453t c5453t3 = c5453t;
                        List m2324j1 = AbstractC1147p.m2324j1(list, new C2321Xa(str2, 1));
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        while (r0.hasNext()) {
                        }
                        c0900b = c0900b3;
                        c7640h0 = c7640h03;
                        obj2 = null;
                        c0900b2 = c0900b;
                        c7640h02 = c7640h0;
                        C9151R4 c9151r4 = new C9151R4(arrayList, arrayList2, AbstractC1147p.m2336v1(arrayList2), this.f38698y, this.f38697x, c9528m0, this.f38687C, this.f38688D, c9245b7, this.f38689E, c5453t3, this.f38695v, this.f38696w, null);
                        this.f38690q = null;
                        this.f38691r = null;
                        this.f38692s = null;
                        this.f38693t = 3;
                        r32 = obj2;
                    }
                }
                str = (String) c9196w4.f38759f.get(m15219a);
                if (str == null) {
                    C9285f7 c9285f7 = c9196w4.f38757d;
                    this.f38690q = c5453t;
                    this.f38691r = m15219a;
                    this.f38693t = 1;
                    m15446c = c9285f7.m15446c(m15219a, this);
                    if (m15446c == enumC2975a) {
                        return enumC2975a;
                    }
                }
                String str4 = str;
                C9245b7 c9245b73 = m15219a;
                str3 = str4;
                if (str3 == null) {
                    C9117N5 c9117n5 = C9117N5.f38291a;
                    C9099L5 m15258b = C9117N5.m15258b(str3);
                    if (m15258b == null || !m15258b.m15227a()) {
                        c9196w4.f38759f.remove(c9245b73);
                        C9285f7 c9285f72 = c9196w4.f38757d;
                        this.f38690q = c5453t;
                        this.f38691r = c9245b73;
                        this.f38692s = str3;
                        this.f38693t = 2;
                        c9285f72.getClass();
                        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9255c7(null, str3, c9245b73, c9285f72), this);
                        if (m13216H != enumC2975a) {
                            m13216H = c0900b3;
                        }
                        if (m13216H == enumC2975a) {
                            return enumC2975a;
                        }
                        c9245b72 = c9245b73;
                        c5453t2 = c5453t;
                        str2 = str3;
                        m15219a = c9245b72;
                        c5453t = c5453t2;
                        z8 = false;
                        if (z8) {
                        }
                    } else {
                        List list2 = list;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (AbstractC5444k.m9023c(((C9263d5) it.next()).f39042a, str3)) {
                                    str2 = str3;
                                    m15219a = c9245b73;
                                    z8 = true;
                                    break;
                                }
                            }
                        }
                        str2 = str3;
                        m15219a = c9245b73;
                        z8 = false;
                        if (z8) {
                        }
                    }
                } else {
                    c9245b7 = c9245b73;
                    str2 = null;
                    C5453t c5453t32 = c5453t;
                    List m2324j12 = AbstractC1147p.m2324j1(list, new C2321Xa(str2, 1));
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                    }
                    c0900b = c0900b3;
                    c7640h0 = c7640h03;
                    obj2 = null;
                    c0900b2 = c0900b;
                    c7640h02 = c7640h0;
                    C9151R4 c9151r42 = new C9151R4(arrayList, arrayList2, AbstractC1147p.m2336v1(arrayList2), this.f38698y, this.f38697x, c9528m0, this.f38687C, this.f38688D, c9245b7, this.f38689E, c5453t32, this.f38695v, this.f38696w, null);
                    this.f38690q = null;
                    this.f38691r = null;
                    this.f38692s = null;
                    this.f38693t = 3;
                    r32 = obj2;
                }
            } else if (i8 == 1) {
                m15219a = this.f38691r;
                c5453t = this.f38690q;
                AbstractC4759u.m7881Y(obj);
                m15446c = obj;
            } else {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    c0900b2 = c0900b3;
                    r32 = 0;
                    c7640h02 = c7640h03;
                    c9528m0.m15773k(r32, C9089K4.m15222a((C9089K4) c9528m0.getValue(), r32, r32, 11));
                    C7640H0 c7640h04 = c7640h02;
                    if (c7640h04 == null) {
                        return c0900b2;
                    }
                    C0900B c0900b4 = c0900b2;
                    c7640h04.m13344c0(c0900b4);
                    return c0900b4;
                }
                str3 = this.f38692s;
                c9245b72 = this.f38691r;
                c5453t2 = this.f38690q;
                AbstractC4759u.m7881Y(obj);
                str2 = str3;
                m15219a = c9245b72;
                c5453t = c5453t2;
                z8 = false;
                if (z8) {
                    c9245b7 = m15219a;
                    C5453t c5453t322 = c5453t;
                    List m2324j122 = AbstractC1147p.m2324j1(list, new C2321Xa(str2, 1));
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    for (Object obj3 : m2324j122) {
                        if (AbstractC5444k.m9023c(((C9263d5) obj3).f39042a, "1tube-hosted")) {
                            arrayList.add(obj3);
                        } else {
                            arrayList2.add(obj3);
                        }
                    }
                    try {
                        c0900b = c0900b3;
                        try {
                            c7640h0 = c7640h03;
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                obj2 = null;
                                                c0900b2 = c0900b;
                                                c7640h02 = c7640h0;
                                                try {
                                                    C9151R4 c9151r422 = new C9151R4(arrayList, arrayList2, AbstractC1147p.m2336v1(arrayList2), this.f38698y, this.f38697x, c9528m0, this.f38687C, this.f38688D, c9245b7, this.f38689E, c5453t322, this.f38695v, this.f38696w, null);
                                                    this.f38690q = null;
                                                    this.f38691r = null;
                                                    this.f38692s = null;
                                                    this.f38693t = 3;
                                                    r32 = obj2;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    c0900b = c0900b2;
                                                    c7640h0 = c7640h02;
                                                    r3 = obj2;
                                                    c9528m0.m15773k(r3, C9089K4.m15222a((C9089K4) c9528m0.getValue(), r3, r3, 11));
                                                    if (c7640h0 != null) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                c0900b = c0900b;
                                                c7640h0 = c7640h0;
                                                r3 = 0;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r3 = 0;
                                            c0900b = c0900b;
                                            c7640h0 = c7640h0;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r3 = 0;
                                        c0900b = c0900b;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    r3 = 0;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                r3 = 0;
                                c9528m0.m15773k(r3, C9089K4.m15222a((C9089K4) c9528m0.getValue(), r3, r3, 11));
                                if (c7640h0 != null) {
                                    c7640h0.m13344c0(c0900b);
                                }
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            c7640h0 = c7640h03;
                            r3 = 0;
                            c9528m0.m15773k(r3, C9089K4.m15222a((C9089K4) c9528m0.getValue(), r3, r3, 11));
                            if (c7640h0 != null) {
                            }
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        c0900b = c0900b3;
                    }
                } else {
                    c9245b7 = m15219a;
                    str2 = null;
                    C5453t c5453t3222 = c5453t;
                    List m2324j1222 = AbstractC1147p.m2324j1(list, new C2321Xa(str2, 1));
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                    }
                    c0900b = c0900b3;
                    c7640h0 = c7640h03;
                    obj2 = null;
                    c0900b2 = c0900b;
                    c7640h02 = c7640h0;
                    C9151R4 c9151r4222 = new C9151R4(arrayList, arrayList2, AbstractC1147p.m2336v1(arrayList2), this.f38698y, this.f38697x, c9528m0, this.f38687C, this.f38688D, c9245b7, this.f38689E, c5453t3222, this.f38695v, this.f38696w, null);
                    this.f38690q = null;
                    this.f38691r = null;
                    this.f38692s = null;
                    this.f38693t = 3;
                    r32 = obj2;
                }
            }
            str = (String) m15446c;
            String str42 = str;
            C9245b7 c9245b732 = m15219a;
            str3 = str42;
            if (str3 == null) {
            }
        } catch (Throwable th9) {
            th = th9;
            c0900b = c0900b3;
            r3 = 0;
            c7640h0 = c7640h03;
        }
    }
}

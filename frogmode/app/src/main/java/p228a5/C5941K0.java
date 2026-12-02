package p228a5;

import com.anilili.data.model.MediaListCollection;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.Viewer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;
import p437y4.C12226n0;
import p446z4.EnumC12436d;

/* renamed from: a5.K0 */
/* loaded from: classes3.dex */
public final class C5941K0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f23506q;

    /* renamed from: r */
    public int f23507r;

    /* renamed from: s */
    public /* synthetic */ Object f23508s;

    /* renamed from: t */
    public final /* synthetic */ boolean f23509t;

    /* renamed from: u */
    public final /* synthetic */ C5945M0 f23510u;

    /* renamed from: v */
    public final /* synthetic */ EnumC12436d f23511v;

    /* renamed from: w */
    public final /* synthetic */ C5990j f23512w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5941K0(boolean z8, C5945M0 c5945m0, EnumC12436d enumC12436d, C5990j c5990j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23509t = z8;
        this.f23510u = c5945m0;
        this.f23511v = enumC12436d;
        this.f23512w = c5990j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5941K0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5941K0 c5941k0 = new C5941K0(this.f23509t, this.f23510u, this.f23511v, this.f23512w, interfaceC2717d);
        c5941k0.f23508s = obj;
        return c5941k0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(43:0|1|2|(1:(1:(1:(1:(1:(16:9|10|11|12|13|14|15|16|(1:21)|23|(1:25)|26|(1:28)|29|30|31)(2:38|39))(4:40|41|42|43))(6:179|180|181|182|(2:184|160)|43))(6:185|186|187|188|(1:190)(1:192)|191))(5:193|194|195|196|(5:198|(2:200|160)|188|(0)(0)|191)(3:201|202|203)))(5:204|(1:220)(1:208)|209|(1:(5:212|(1:214)|182|(0)|43)(2:215|216))(4:217|(1:219)|196|(0)(0))|160)|44|(4:47|(3:49|50|51)(1:53)|52|45)|54|55|56|(7:58|59|60|61|62|(3:64|65|66)(1:68)|67)|80|81|(3:83|(2:85|86)(1:88)|87)|90|91|92|93|94|(7:96|97|98|99|100|(2:102|103)(1:105)|104)|111|112|(3:114|(2:116|117)(1:119)|118)|120|121|(3:123|(2:125|126)(1:128)|127)|129|130|(3:132|(2:134|135)(1:137)|136)|138|139|(3:141|(1:172)(1:145)|(11:147|(1:149)|151|152|153|154|155|(4:157|158|(10:161|13|14|15|16|(2:18|21)|23|(0)|26|(0))|160)|29|30|31))|173|(0)|151|152|153|154|155|(0)|29|30|31|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02ff, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0300, code lost:
    
        r3 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02fc, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02fd, code lost:
    
        r3 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x034f, code lost:
    
        r2 = r3.f23522e;
        r3 = java.lang.Boolean.FALSE;
        r2.getClass();
        r2.m15773k(null, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x035a, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0302, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0303, code lost:
    
        r3 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x027a A[Catch: all -> 0x01d0, Exception -> 0x01d4, TRY_LEAVE, TryCatch #4 {Exception -> 0x01d4, blocks: (B:100:0x01c3, B:102:0x01cb, B:112:0x01dc, B:114:0x01ea, B:116:0x01ff, B:121:0x0204, B:123:0x0210, B:125:0x0227, B:130:0x022d, B:132:0x023b, B:134:0x0252, B:139:0x0258, B:141:0x0260, B:143:0x0264, B:147:0x0274, B:149:0x027a), top: B:99:0x01c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02ca A[Catch: all -> 0x02ec, Exception -> 0x02ee, TryCatch #1 {Exception -> 0x02ee, blocks: (B:16:0x02c4, B:18:0x02ca, B:21:0x02cf, B:23:0x02d0, B:26:0x02d5, B:28:0x02d9, B:34:0x02c0, B:155:0x0284, B:202:0x030b, B:203:0x0312), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0113 A[Catch: all -> 0x004b, Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:41:0x0043, B:43:0x00d8, B:44:0x0123, B:45:0x013c, B:47:0x0142, B:50:0x014f, B:55:0x0153, B:180:0x005b, B:182:0x00c0, B:186:0x0069, B:188:0x010f, B:190:0x0113, B:191:0x0119, B:194:0x0075, B:196:0x00f5, B:198:0x00f9, B:209:0x00a6, B:212:0x00b2, B:215:0x00df, B:216:0x00e4, B:217:0x00e5), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00f9 A[Catch: all -> 0x004b, Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:41:0x0043, B:43:0x00d8, B:44:0x0123, B:45:0x013c, B:47:0x0142, B:50:0x014f, B:55:0x0153, B:180:0x005b, B:182:0x00c0, B:186:0x0069, B:188:0x010f, B:190:0x0113, B:191:0x0119, B:194:0x0075, B:196:0x00f5, B:198:0x00f9, B:209:0x00a6, B:212:0x00b2, B:215:0x00df, B:216:0x00e4, B:217:0x00e5), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02d9 A[Catch: all -> 0x02ec, Exception -> 0x02ee, TRY_LEAVE, TryCatch #1 {Exception -> 0x02ee, blocks: (B:16:0x02c4, B:18:0x02ca, B:21:0x02cf, B:23:0x02d0, B:26:0x02d5, B:28:0x02d9, B:34:0x02c0, B:155:0x0284, B:202:0x030b, B:203:0x0312), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0317 A[Catch: all -> 0x02ec, TRY_LEAVE, TryCatch #5 {all -> 0x02ec, blocks: (B:16:0x02c4, B:18:0x02ca, B:21:0x02cf, B:23:0x02d0, B:26:0x02d5, B:28:0x02d9, B:34:0x02c0, B:72:0x0313, B:74:0x0317, B:76:0x034e, B:155:0x0284, B:202:0x030b, B:203:0x0312), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x034e A[Catch: all -> 0x02ec, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x02ec, blocks: (B:16:0x02c4, B:18:0x02ca, B:21:0x02cf, B:23:0x02d0, B:26:0x02d5, B:28:0x02d9, B:34:0x02c0, B:72:0x0313, B:74:0x0317, B:76:0x034e, B:155:0x0284, B:202:0x030b, B:203:0x0312), top: B:2:0x0010 }] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3, types: [a5.M0] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v5, types: [a5.M0] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        char c6;
        InterfaceC7631D interfaceC7631D;
        Object m4518m;
        Object m19404B;
        Viewer viewer;
        Object m4517l;
        List<String> customListNames;
        C0911j c0911j;
        Object m13230k;
        Viewer viewer2;
        List list;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Map map;
        C5945M0 c5945m0;
        C5990j c5990j;
        Object m13218J;
        Object obj2;
        Object obj3;
        Object m7903z;
        Throwable m1988a;
        Map map2;
        ?? r3 = 1;
        int i8 = 1;
        ?? r32 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f23507r;
        EnumC12436d enumC12436d = this.f23511v;
        C5945M0 c5945m02 = this.f23510u;
        try {
            try {
                try {
                    try {
                    } catch (Exception e3) {
                        e = e3;
                        r32 = c5945m02;
                        c6 = 0;
                    }
                } catch (Exception e8) {
                    e = e8;
                }
                try {
                    if (i9 == 0) {
                        AbstractC4759u.m7881Y(obj);
                        interfaceC7631D = (InterfaceC7631D) this.f23508s;
                        if (this.f23509t && (c5945m02.f23520c.getValue() instanceof C3531v)) {
                            Boolean bool = Boolean.TRUE;
                            C9528m0 c9528m0 = c5945m02.f23522e;
                            c9528m0.getClass();
                            c9528m0.m15773k(null, bool);
                        } else {
                            C9528m0 c9528m02 = c5945m02.f23520c;
                            C3530u c3530u = C3530u.f12819a;
                            c9528m02.getClass();
                            c9528m02.m15773k(null, c3530u);
                        }
                        int i10 = AbstractC5937I0.f23478a[enumC12436d.ordinal()];
                        if (i10 == 1) {
                            C12221l1 c12221l1 = c5945m02.f23519b;
                            this.f23508s = interfaceC7631D;
                            this.f23507r = 1;
                            m4518m = c12221l1.f51588a.m4518m(this);
                            if (m4518m == enumC2975a) {
                            }
                            viewer = (Viewer) m4518m;
                            if (viewer != null) {
                            }
                        } else {
                            if (i10 != 2) {
                                throw new C0907f();
                            }
                            C12221l1 c12221l12 = c5945m02.f23519b;
                            this.f23508s = interfaceC7631D;
                            this.f23507r = 3;
                            m19404B = c12221l12.m19404B(this);
                            if (m19404B == enumC2975a) {
                            }
                            C12221l1 c12221l13 = c5945m02.f23519b;
                            this.f23508s = interfaceC7631D;
                            this.f23506q = m19404B;
                            this.f23507r = 4;
                            c12221l13.getClass();
                            m13230k = AbstractC7635F.m13230k(new C12226n0(c12221l13, null), this);
                            if (m13230k == enumC2975a) {
                            }
                            c0911j = new C0911j(m19404B, m13230k);
                            customListNames = null;
                        }
                        return enumC2975a;
                    }
                    if (i9 == 1) {
                        interfaceC7631D = (InterfaceC7631D) this.f23508s;
                        AbstractC4759u.m7881Y(obj);
                        m4518m = obj;
                        viewer = (Viewer) m4518m;
                        if (viewer != null) {
                            throw new IllegalStateException("Couldn't load your AniList profile");
                        }
                        C12221l1 c12221l14 = c5945m02.f23519b;
                        int id = viewer.getId();
                        this.f23508s = interfaceC7631D;
                        this.f23506q = viewer;
                        this.f23507r = 2;
                        m4517l = c12221l14.f51588a.m4517l(id, this);
                        if (m4517l == enumC2975a) {
                            return enumC2975a;
                        }
                        MediaListCollection mediaListCollection = (MediaListCollection) m4517l;
                        if (mediaListCollection == null) {
                        }
                        c0911j = new C0911j(viewer, AbstractC5427e.m8920d(mediaListCollection));
                    } else if (i9 == 2) {
                        Viewer viewer3 = (Viewer) this.f23506q;
                        AbstractC4759u.m7881Y(obj);
                        viewer = viewer3;
                        m4517l = obj;
                        MediaListCollection mediaListCollection2 = (MediaListCollection) m4517l;
                        customListNames = mediaListCollection2 == null ? mediaListCollection2.getCustomListNames() : null;
                        c0911j = new C0911j(viewer, AbstractC5427e.m8920d(mediaListCollection2));
                    } else if (i9 == 3) {
                        interfaceC7631D = (InterfaceC7631D) this.f23508s;
                        AbstractC4759u.m7881Y(obj);
                        m19404B = obj;
                        C12221l1 c12221l132 = c5945m02.f23519b;
                        this.f23508s = interfaceC7631D;
                        this.f23506q = m19404B;
                        this.f23507r = 4;
                        c12221l132.getClass();
                        m13230k = AbstractC7635F.m13230k(new C12226n0(c12221l132, null), this);
                        if (m13230k == enumC2975a) {
                            return enumC2975a;
                        }
                        c0911j = new C0911j(m19404B, m13230k);
                        customListNames = null;
                    } else {
                        if (i9 != 4) {
                            if (i9 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c5990j = (C5990j) this.f23508s;
                            try {
                                AbstractC4759u.m7881Y(obj);
                                m13218J = obj;
                                c5945m0 = c5945m02;
                            } catch (Throwable th) {
                                th = th;
                                c5945m0 = c5945m02;
                                m7903z = AbstractC4759u.m7903z(th);
                                m1988a = C0914m.m1988a(m7903z);
                                if (m1988a != null) {
                                }
                                if (m7903z instanceof C0913l) {
                                }
                                map2 = (Map) m7903z;
                                if (map2 != null) {
                                }
                                C9528m0 c9528m03 = c5945m0.f23522e;
                                Boolean bool2 = Boolean.FALSE;
                                c9528m03.getClass();
                                c9528m03.m15773k(null, bool2);
                                return C0900B.f3255a;
                            }
                            try {
                                m7903z = (Map) m13218J;
                            } catch (Throwable th2) {
                                th = th2;
                                m7903z = AbstractC4759u.m7903z(th);
                                m1988a = C0914m.m1988a(m7903z);
                                if (m1988a != null) {
                                }
                                if (m7903z instanceof C0913l) {
                                }
                                map2 = (Map) m7903z;
                                if (map2 != null) {
                                }
                                C9528m0 c9528m032 = c5945m0.f23522e;
                                Boolean bool22 = Boolean.FALSE;
                                c9528m032.getClass();
                                c9528m032.m15773k(null, bool22);
                                return C0900B.f3255a;
                            }
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null && (m1988a instanceof CancellationException)) {
                                throw m1988a;
                            }
                            if (m7903z instanceof C0913l) {
                                m7903z = null;
                            }
                            map2 = (Map) m7903z;
                            if (map2 != null) {
                                C9528m0 c9528m04 = c5945m0.f23520c;
                                C3531v c3531v = new C3531v(C5990j.m9883a(c5990j, map2));
                                c9528m04.getClass();
                                c9528m04.m15773k(null, c3531v);
                            }
                            C9528m0 c9528m0322 = c5945m0.f23522e;
                            Boolean bool222 = Boolean.FALSE;
                            c9528m0322.getClass();
                            c9528m0322.m15773k(null, bool222);
                            return C0900B.f3255a;
                        }
                        Object obj4 = this.f23506q;
                        AbstractC4759u.m7881Y(obj);
                        m19404B = obj4;
                        m13230k = obj;
                        c0911j = new C0911j(m19404B, m13230k);
                        customListNames = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        try {
                            obj2 = arrayList.get(i11);
                            i11 += i8;
                        } catch (Exception e9) {
                            e = e9;
                            r32 = c5945m02;
                            if (!(e instanceof CancellationException)) {
                                throw e;
                            }
                            C9528m0 c9528m05 = r32.f23520c;
                            EnumC3170a enumC3170a = EnumC3170a.f11437w0;
                            Object[] objArr = new Object[1];
                            objArr[c6] = enumC12436d.f52431m;
                            C3529t c3529t = new C3529t(AbstractC3656a.m6793R(e, enumC3170a, objArr, AbstractC1125G.m2225d0(new C0911j("service", enumC12436d.name()))));
                            c9528m05.getClass();
                            c9528m05.m15773k(null, c3529t);
                            Boolean bool3 = Boolean.FALSE;
                            C9528m0 c9528m06 = r32.f23522e;
                            c9528m06.getClass();
                            c9528m06.m15773k(null, bool3);
                            return C0900B.f3255a;
                        }
                        try {
                            if (AbstractC5444k.m9023c(((MediaListEntry) obj2).getStatus(), "PLANNING")) {
                                arrayList4.add(obj2);
                            }
                            i8 = 1;
                        } catch (Exception e10) {
                            e = e10;
                            r32 = c5945m02;
                            if (!(e instanceof CancellationException)) {
                            }
                        }
                    }
                    ArrayList arrayList5 = new ArrayList();
                    int size2 = arrayList.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj5 = arrayList.get(i12);
                        i12++;
                        if (AbstractC5444k.m9023c(((MediaListEntry) obj5).getStatus(), "PAUSED")) {
                            arrayList5.add(obj5);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    int size3 = arrayList.size();
                    int i13 = 0;
                    while (i13 < size3) {
                        Object obj6 = arrayList.get(i13);
                        i13++;
                        ArrayList arrayList7 = arrayList3;
                        if (AbstractC5444k.m9023c(((MediaListEntry) obj6).getStatus(), "COMPLETED")) {
                            arrayList6.add(obj6);
                        }
                        arrayList3 = arrayList7;
                    }
                    ArrayList arrayList8 = arrayList3;
                    ArrayList arrayList9 = new ArrayList();
                    int size4 = arrayList.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj7 = arrayList.get(i14);
                        i14++;
                        int i15 = size4;
                        if (AbstractC5444k.m9023c(((MediaListEntry) obj7).getStatus(), "DROPPED")) {
                            arrayList9.add(obj7);
                        }
                        size4 = i15;
                    }
                    Viewer m8912Y = AbstractC5427e.m8912Y(viewer2, list);
                    C5990j c5990j2 = this.f23512w;
                    if (c5990j2 != null) {
                        if (c5990j2.f23767h != enumC12436d || c5990j2.f23760a.getId() != viewer2.getId()) {
                            c5990j2 = null;
                        }
                        if (c5990j2 != null) {
                            map = c5990j2.f23768i;
                            if (map == null) {
                                map = C1119A.f3913m;
                            }
                            c5945m0 = c5945m02;
                            C5990j c5990j3 = new C5990j(m8912Y, arrayList2, arrayList8, arrayList4, arrayList5, arrayList6, arrayList9, enumC12436d, map);
                            C9528m0 c9528m07 = c5945m0.f23520c;
                            C3531v c3531v2 = new C3531v(c5990j3);
                            c9528m07.getClass();
                            c9528m07.m15773k(null, c3531v2);
                            C9528m0 c9528m08 = c5945m0.f23522e;
                            Boolean bool4 = Boolean.FALSE;
                            c9528m08.getClass();
                            c9528m08.m15773k(null, bool4);
                            if (enumC12436d == EnumC12436d.f52428o) {
                                try {
                                    C5939J0 c5939j0 = new C5939J0(c5945m0, viewer2, null);
                                    this.f23508s = c5990j3;
                                    this.f23506q = null;
                                    this.f23507r = 5;
                                    m13218J = AbstractC7635F.m13218J(8000L, c5939j0, this);
                                } catch (Throwable th3) {
                                    th = th3;
                                    c5990j = c5990j3;
                                    m7903z = AbstractC4759u.m7903z(th);
                                    m1988a = C0914m.m1988a(m7903z);
                                    if (m1988a != null) {
                                    }
                                    if (m7903z instanceof C0913l) {
                                    }
                                    map2 = (Map) m7903z;
                                    if (map2 != null) {
                                    }
                                    C9528m0 c9528m03222 = c5945m0.f23522e;
                                    Boolean bool2222 = Boolean.FALSE;
                                    c9528m03222.getClass();
                                    c9528m03222.m15773k(null, bool2222);
                                    return C0900B.f3255a;
                                }
                                if (m13218J != enumC2975a) {
                                    c5990j = c5990j3;
                                    m7903z = (Map) m13218J;
                                    m1988a = C0914m.m1988a(m7903z);
                                    if (m1988a != null) {
                                        throw m1988a;
                                    }
                                    if (m7903z instanceof C0913l) {
                                    }
                                    map2 = (Map) m7903z;
                                    if (map2 != null) {
                                    }
                                }
                                return enumC2975a;
                            }
                            C9528m0 c9528m032222 = c5945m0.f23522e;
                            Boolean bool22222 = Boolean.FALSE;
                            c9528m032222.getClass();
                            c9528m032222.m15773k(null, bool22222);
                            return C0900B.f3255a;
                        }
                    }
                    map = null;
                    if (map == null) {
                    }
                    c5945m0 = c5945m02;
                    C5990j c5990j32 = new C5990j(m8912Y, arrayList2, arrayList8, arrayList4, arrayList5, arrayList6, arrayList9, enumC12436d, map);
                    C9528m0 c9528m072 = c5945m0.f23520c;
                    C3531v c3531v22 = new C3531v(c5990j32);
                    c9528m072.getClass();
                    c9528m072.m15773k(null, c3531v22);
                    C9528m0 c9528m082 = c5945m0.f23522e;
                    Boolean bool42 = Boolean.FALSE;
                    c9528m082.getClass();
                    c9528m082.m15773k(null, bool42);
                    if (enumC12436d == EnumC12436d.f52428o) {
                    }
                    C9528m0 c9528m0322222 = c5945m0.f23522e;
                    Boolean bool222222 = Boolean.FALSE;
                    c9528m0322222.getClass();
                    c9528m0322222.m15773k(null, bool222222);
                    return C0900B.f3255a;
                } catch (Throwable th4) {
                    th = th4;
                    r3 = c5945m02;
                }
                viewer2 = (Viewer) c0911j.f3268m;
                list = (List) c0911j.f3269n;
                C0812O c0812o = C0812O.f2913a;
                C0812O.m1854j(list, customListNames, enumC12436d);
                arrayList = new ArrayList();
                for (Object obj8 : list) {
                    if (!((MediaListEntry) obj8).getHiddenFromStatusLists()) {
                        arrayList.add(obj8);
                    }
                }
                arrayList2 = new ArrayList();
                int size5 = arrayList.size();
                int i16 = 0;
                while (i16 < size5) {
                    try {
                        obj3 = arrayList.get(i16);
                        i16++;
                        c6 = 0;
                    } catch (Exception e11) {
                        e = e11;
                        c6 = 0;
                        r32 = c5945m02;
                        if (!(e instanceof CancellationException)) {
                        }
                    }
                    try {
                        if (AbstractC5444k.m9023c(((MediaListEntry) obj3).getStatus(), "CURRENT")) {
                            arrayList2.add(obj3);
                        }
                    } catch (Exception e12) {
                        e = e12;
                        r32 = c5945m02;
                        if (!(e instanceof CancellationException)) {
                        }
                    }
                }
                c6 = 0;
                arrayList3 = new ArrayList();
                int size6 = arrayList.size();
                int i17 = 0;
                while (i17 < size6) {
                    Object obj9 = arrayList.get(i17);
                    i17++;
                    if (AbstractC5444k.m9023c(((MediaListEntry) obj9).getStatus(), "REPEATING")) {
                        arrayList3.add(obj9);
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                r3 = c5945m02;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}

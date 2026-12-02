package p437y4;

import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5455v;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p313j7.C8947e;
import p313j7.InterfaceC8951i;
import p329l5.C9907j0;
import p420w4.C11826u;

/* renamed from: y4.r1 */
/* loaded from: classes3.dex */
public final class C12239r1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C12118B f51700A;

    /* renamed from: B */
    public final /* synthetic */ C12121C f51701B;

    /* renamed from: C */
    public final /* synthetic */ C12115A f51702C;

    /* renamed from: D */
    public final /* synthetic */ C11826u f51703D;

    /* renamed from: E */
    public final /* synthetic */ C12115A f51704E;

    /* renamed from: F */
    public final /* synthetic */ C12137H0 f51705F;

    /* renamed from: G */
    public final /* synthetic */ C12134G0 f51706G;

    /* renamed from: q */
    public InterfaceC8951i f51707q;

    /* renamed from: r */
    public Map f51708r;

    /* renamed from: s */
    public C5455v f51709s;

    /* renamed from: t */
    public C5455v f51710t;

    /* renamed from: u */
    public int f51711u;

    /* renamed from: v */
    public /* synthetic */ Object f51712v;

    /* renamed from: w */
    public final /* synthetic */ ArrayList f51713w;

    /* renamed from: x */
    public final /* synthetic */ int f51714x;

    /* renamed from: y */
    public final /* synthetic */ LinkedHashSet f51715y;

    /* renamed from: z */
    public final /* synthetic */ C9907j0 f51716z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12239r1(ArrayList arrayList, int i8, LinkedHashSet linkedHashSet, C9907j0 c9907j0, C12118B c12118b, C12121C c12121c, C12115A c12115a, C11826u c11826u, C12115A c12115a2, C12137H0 c12137h0, C12134G0 c12134g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51713w = arrayList;
        this.f51714x = i8;
        this.f51715y = linkedHashSet;
        this.f51716z = c9907j0;
        this.f51700A = c12118b;
        this.f51701B = c12121c;
        this.f51702C = c12115a;
        this.f51703D = c11826u;
        this.f51704E = c12115a2;
        this.f51705F = c12137h0;
        this.f51706G = c12134g0;
    }

    /* renamed from: s */
    public static final boolean m19457s(Map map, C11826u c11826u) {
        Set keySet = map.keySet();
        if ((keySet instanceof Collection) && keySet.isEmpty()) {
            return false;
        }
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            if (((Boolean) c11826u.mo350c(((C12117A1) it.next()).f51131a)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t */
    public static final void m19458t(C5455v c5455v, int i8, C5455v c5455v2, ArrayList arrayList, Map map, C11826u c11826u, C12115A c12115a, C12137H0 c12137h0, InterfaceC7631D interfaceC7631D, InterfaceC8951i interfaceC8951i, C12134G0 c12134g0) {
        if (c5455v.f22111m >= i8 || c5455v2.f22111m >= arrayList.size() || map.size() >= 2 || m19457s(map, c11826u)) {
            return;
        }
        C12117A1 c12117a1 = (C12117A1) arrayList.get(c5455v2.f22111m);
        if (!((Boolean) c11826u.mo350c(c12117a1.f51131a)).booleanValue() || map.isEmpty()) {
            c5455v2.f22111m++;
            c5455v.f22111m++;
            String str = c12117a1.f51131a;
            c12115a.mo350c(str);
            long longValue = ((Number) c12137h0.mo350c(str)).longValue();
            if (longValue <= 0) {
                throw new IllegalArgumentException("provider timeout must be positive");
            }
            map.put(c12117a1, AbstractC7635F.m13243x(interfaceC7631D, null, null, new C12236q1(c12117a1, longValue, interfaceC8951i, c12134g0, null), 3));
        }
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12239r1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12137H0 c12137h0 = this.f51705F;
        C12134G0 c12134g0 = this.f51706G;
        C12239r1 c12239r1 = new C12239r1(this.f51713w, this.f51714x, this.f51715y, this.f51716z, this.f51700A, this.f51701B, this.f51702C, this.f51703D, this.f51704E, c12137h0, c12134g0, interfaceC2717d);
        c12239r1.f51712v = obj;
        return c12239r1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d7, code lost:
    
        if (r3 == r0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x0027, B:9:0x00da, B:17:0x007e, B:19:0x0084, B:21:0x008a, B:23:0x0092, B:25:0x0098, B:27:0x009e, B:32:0x00bb, B:33:0x00c3, B:36:0x01c0, B:91:0x0049), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f4 A[LOOP:1: B:49:0x01ee->B:51:0x01f4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00d7 -> B:9:0x00da). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC8951i interfaceC8951i;
        Map map;
        Iterator it;
        C5455v c5455v;
        InterfaceC2717d interfaceC2717d;
        C5455v c5455v2;
        InterfaceC7631D interfaceC7631D;
        LinkedHashSet linkedHashSet;
        InterfaceC8951i interfaceC8951i2;
        InterfaceC7631D interfaceC7631D2;
        C12242s1 c12242s1;
        EnumC2975a enumC2975a;
        Map map2;
        LinkedHashSet linkedHashSet2;
        LinkedHashSet linkedHashSet3;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        int i8 = this.f51711u;
        LinkedHashSet linkedHashSet4 = this.f51715y;
        int i9 = 2;
        C12115A c12115a = this.f51704E;
        C12134G0 c12134g0 = this.f51706G;
        C12137H0 c12137h0 = this.f51705F;
        C11826u c11826u = this.f51703D;
        ArrayList arrayList = this.f51713w;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D3 = (InterfaceC7631D) this.f51712v;
                C8947e m6384a = AbstractC3488b.m6384a(Integer.MAX_VALUE, 6, null);
                map = new LinkedHashMap();
                c5455v = new C5455v();
                interfaceC2717d = null;
                c5455v2 = new C5455v();
                m19458t(c5455v2, this.f51714x, c5455v, arrayList, map, c11826u, c12115a, c12137h0, interfaceC7631D3, m6384a, c12134g0);
                interfaceC7631D = interfaceC7631D3;
                interfaceC8951i = m6384a;
                if (map.isEmpty()) {
                }
            } else if (i8 == 1) {
                C5455v c5455v3 = this.f51710t;
                c5455v = this.f51709s;
                map = this.f51708r;
                InterfaceC8951i interfaceC8951i3 = this.f51707q;
                InterfaceC7631D interfaceC7631D4 = (InterfaceC7631D) this.f51712v;
                AbstractC4759u.m7881Y(obj);
                c5455v2 = c5455v3;
                linkedHashSet = linkedHashSet4;
                interfaceC8951i2 = interfaceC8951i3;
                interfaceC7631D2 = interfaceC7631D4;
                c12242s1 = (C12242s1) obj;
                if (c12242s1 != null) {
                }
                InterfaceC8951i interfaceC8951i4 = interfaceC8951i2;
                interfaceC7631D = interfaceC7631D2;
                interfaceC8951i = interfaceC8951i4;
                linkedHashSet4 = linkedHashSet3;
                enumC2975a2 = enumC2975a;
                interfaceC2717d = null;
                i9 = 2;
                if (map.isEmpty()) {
                }
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C5455v c5455v4 = this.f51710t;
                c5455v = this.f51709s;
                map = this.f51708r;
                interfaceC8951i = this.f51707q;
                interfaceC7631D = (InterfaceC7631D) this.f51712v;
                AbstractC4759u.m7881Y(obj);
                c5455v2 = c5455v4;
                linkedHashSet = linkedHashSet4;
                Object mo14930d = obj;
                c12242s1 = (C12242s1) mo14930d;
                InterfaceC7631D interfaceC7631D5 = interfaceC7631D;
                interfaceC8951i2 = interfaceC8951i;
                interfaceC7631D2 = interfaceC7631D5;
                if (c12242s1 != null) {
                    C12117A1 c12117a1 = c12242s1.f51724a;
                    map.remove(c12117a1);
                    String str = c12117a1.f51131a;
                    enumC2975a = enumC2975a2;
                    SourceVariant sourceVariant = c12117a1.f51133c;
                    C12120B1 c12120b1 = new C12120B1(str, sourceVariant);
                    C9907j0 c9907j0 = this.f51716z;
                    C5455v c5455v5 = c5455v2;
                    Exception exc = c12242s1.f51726c;
                    C5455v c5455v6 = c5455v;
                    ArrayList arrayList2 = arrayList;
                    long j8 = c12242s1.f51727d;
                    if (exc != null) {
                        map2 = map;
                        linkedHashSet2 = linkedHashSet;
                        try {
                            linkedHashSet2.add(c12120b1);
                            c9907j0.mo360e(c12117a1, EnumC12147K1.f51243p, new Long(j8));
                            this.f51700A.mo3i(c12117a1, exc);
                            linkedHashSet3 = linkedHashSet2;
                            c5455v2 = c5455v5;
                            arrayList = arrayList2;
                            c5455v = c5455v6;
                            map = map2;
                            m19458t(c5455v2, this.f51714x, c5455v, arrayList, map, c11826u, c12115a, c12137h0, interfaceC7631D2, interfaceC8951i2, c12134g0);
                        } catch (Throwable th) {
                            th = th;
                            interfaceC8951i = interfaceC8951i2;
                            map = map2;
                            it = map.values().iterator();
                            while (it.hasNext()) {
                            }
                            interfaceC8951i.mo14934j(null);
                            throw th;
                        }
                    } else {
                        map2 = map;
                        linkedHashSet2 = linkedHashSet;
                        SourcesResult sourcesResult = c12242s1.f51725b;
                        if (sourcesResult == null) {
                            linkedHashSet2.add(c12120b1);
                            c9907j0.mo360e(c12117a1, EnumC12147K1.f51242o, new Long(j8));
                            this.f51701B.mo350c(c12117a1);
                        } else {
                            try {
                                if (!sourcesResult.getStreams().isEmpty()) {
                                    c9907j0.mo360e(c12117a1, EnumC12147K1.f51240m, new Long(j8));
                                    C12254w1 c12254w1 = new C12254w1(new C12123C1(sourceVariant, sourcesResult, c12117a1.f51131a), linkedHashSet2);
                                    Iterator it2 = map2.values().iterator();
                                    while (it2.hasNext()) {
                                        ((InterfaceC7692l0) it2.next()).mo13203c(null);
                                    }
                                    interfaceC8951i2.mo14934j(null);
                                    return c12254w1;
                                }
                                linkedHashSet2.add(c12120b1);
                                c9907j0.mo360e(c12117a1, EnumC12147K1.f51241n, new Long(j8));
                                this.f51702C.mo350c(c12117a1);
                            } catch (Throwable th2) {
                                th = th2;
                                map = map2;
                                interfaceC8951i = interfaceC8951i2;
                                it = map.values().iterator();
                                while (it.hasNext()) {
                                }
                                interfaceC8951i.mo14934j(null);
                                throw th;
                            }
                        }
                        linkedHashSet3 = linkedHashSet2;
                        c5455v2 = c5455v5;
                        arrayList = arrayList2;
                        c5455v = c5455v6;
                        map = map2;
                        m19458t(c5455v2, this.f51714x, c5455v, arrayList, map, c11826u, c12115a, c12137h0, interfaceC7631D2, interfaceC8951i2, c12134g0);
                    }
                    if (map.isEmpty()) {
                        C12254w1 c12254w12 = new C12254w1(null, linkedHashSet4);
                        Iterator it3 = map.values().iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC7692l0) it3.next()).mo13203c(null);
                        }
                        interfaceC8951i.mo14934j(null);
                        return c12254w12;
                    }
                    if (map.size() >= i9 || c5455v.f22111m >= arrayList.size() || c5455v2.f22111m >= this.f51714x || m19457s(map, c11826u)) {
                        linkedHashSet = linkedHashSet4;
                        this.f51712v = interfaceC7631D;
                        this.f51707q = interfaceC8951i;
                        this.f51708r = map;
                        this.f51709s = c5455v;
                        this.f51710t = c5455v2;
                        this.f51711u = 2;
                        mo14930d = interfaceC8951i.mo14930d(this);
                    } else {
                        C12230o1 c12230o1 = new C12230o1(interfaceC8951i, interfaceC2717d);
                        this.f51712v = interfaceC7631D;
                        this.f51707q = interfaceC8951i;
                        this.f51708r = map;
                        this.f51709s = c5455v;
                        this.f51710t = c5455v2;
                        this.f51711u = 1;
                        linkedHashSet = linkedHashSet4;
                        Object m13218J = AbstractC7635F.m13218J(700L, c12230o1, this);
                        if (m13218J != enumC2975a2) {
                            InterfaceC7631D interfaceC7631D6 = interfaceC7631D;
                            interfaceC8951i2 = interfaceC8951i;
                            interfaceC7631D2 = interfaceC7631D6;
                            c12242s1 = (C12242s1) m13218J;
                            if (c12242s1 != null) {
                            }
                        }
                    }
                    return enumC2975a2;
                }
                try {
                    m19458t(c5455v2, this.f51714x, c5455v, arrayList, map, c11826u, c12115a, c12137h0, interfaceC7631D2, interfaceC8951i2, c12134g0);
                    enumC2975a = enumC2975a2;
                    linkedHashSet3 = linkedHashSet;
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC8951i = interfaceC8951i2;
                    it = map.values().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC7692l0) it.next()).mo13203c(null);
                    }
                    interfaceC8951i.mo14934j(null);
                    throw th;
                }
                InterfaceC8951i interfaceC8951i42 = interfaceC8951i2;
                interfaceC7631D = interfaceC7631D2;
                interfaceC8951i = interfaceC8951i42;
                linkedHashSet4 = linkedHashSet3;
                enumC2975a2 = enumC2975a;
                interfaceC2717d = null;
                i9 = 2;
                if (map.isEmpty()) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}

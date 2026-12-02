package p320k5;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.InterfaceC7692l0;
import p300i5.C7854G;
import p313j7.InterfaceC8960r;
import p375q7.AbstractC10731i;
import p375q7.C10730h;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.I5 */
/* loaded from: classes3.dex */
public final class C9072I5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38009q;

    /* renamed from: r */
    public /* synthetic */ Object f38010r;

    /* renamed from: s */
    public final /* synthetic */ List f38011s;

    /* renamed from: t */
    public final /* synthetic */ long f38012t;

    /* renamed from: u */
    public final /* synthetic */ C7854G f38013u;

    /* renamed from: v */
    public final /* synthetic */ boolean f38014v;

    /* renamed from: w */
    public final /* synthetic */ C9470z5 f38015w;

    /* renamed from: x */
    public final /* synthetic */ C9245b7 f38016x;

    /* renamed from: y */
    public final /* synthetic */ long f38017y;

    /* renamed from: z */
    public final /* synthetic */ C9160S4 f38018z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9072I5(List list, long j8, C7854G c7854g, boolean z8, C9470z5 c9470z5, C9245b7 c9245b7, long j9, C9160S4 c9160s4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38011s = list;
        this.f38012t = j8;
        this.f38013u = c7854g;
        this.f38014v = z8;
        this.f38015w = c9470z5;
        this.f38016x = c9245b7;
        this.f38017y = j9;
        this.f38018z = c9160s4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9072I5) mo4m((InterfaceC2717d) obj2, (InterfaceC8960r) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9160S4 c9160s4 = this.f38018z;
        C9072I5 c9072i5 = new C9072I5(this.f38011s, this.f38012t, this.f38013u, this.f38014v, this.f38015w, this.f38016x, this.f38017y, c9160s4, interfaceC2717d);
        c9072i5.f38010r = obj;
        return c9072i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x019c, code lost:
    
        if (p293h7.AbstractC7635F.m13229j(r2, r23) != r1) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x018f, code lost:
    
        if (p293h7.AbstractC7635F.m13218J(r5, r3, r23) == r1) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cf A[SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7692l0 interfaceC7692l0;
        int i8;
        C12505z c12505z;
        String str;
        C12505z c12505z2;
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f38009q;
        Object obj3 = null;
        long j8 = this.f38012t;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC8960r interfaceC8960r = (InterfaceC8960r) this.f38010r;
            int i10 = AbstractC10731i.f45674a;
            C10730h c10730h = new C10730h(6);
            List m2295G0 = AbstractC1147p.m2295G0(this.f38011s);
            C9215Y5 c9215y5 = C9215Y5.f38841a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj4 : m2295G0) {
                C9263d5 c9263d5 = (C9263d5) obj4;
                AbstractC5444k.m9028h(c9263d5, "source");
                String str2 = c9263d5.f39042a;
                if (AbstractC7056w.m12391I0(str2, "vidnest-", false)) {
                    try {
                        C12504y c12504y = new C12504y();
                        c12504y.m19782i(null, "https://new.vidnest.fun");
                        c12505z2 = c12504y.m19777d();
                    } catch (IllegalArgumentException unused) {
                        c12505z2 = null;
                    }
                    AbstractC5444k.m9025e(c12505z2);
                } else if (str2.equals("vidrock")) {
                    try {
                        C12504y c12504y2 = new C12504y();
                        c12504y2.m19782i(null, "https://vidrock.net");
                        c12505z2 = c12504y2.m19777d();
                    } catch (IllegalArgumentException unused2) {
                        c12505z2 = null;
                    }
                    AbstractC5444k.m9025e(c12505z2);
                } else {
                    String str3 = c9263d5.f39044c;
                    AbstractC5444k.m9028h(str3, "<this>");
                    try {
                        C12504y c12504y3 = new C12504y();
                        c12504y3.m19782i(null, str3);
                        c12505z = c12504y3.m19777d();
                    } catch (IllegalArgumentException unused3) {
                        c12505z = null;
                    }
                    if (c12505z != null && (str = c12505z.f52735d) != null) {
                        str2 = str;
                    }
                    obj2 = linkedHashMap.get(str2);
                    if (obj2 != null) {
                        obj2 = AbstractC5147m.m8453x(str2, linkedHashMap);
                    }
                    ((List) obj2).add(obj4);
                }
                str2 = c12505z2.f52735d;
                obj2 = linkedHashMap.get(str2);
                if (obj2 != null) {
                }
                ((List) obj2).add(obj4);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(linkedHashMap.size()));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                List list = (List) entry.getValue();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC7056w.m12391I0(((C9263d5) it.next()).f39042a, "vidnest-", false)) {
                            i8 = 4;
                            break;
                        }
                    }
                }
                i8 = 1;
                linkedHashMap2.put(key, new C10730h(i8));
            }
            C7636F0 m13243x = AbstractC7635F.m13243x(interfaceC8960r, null, null, new C9063H5(linkedHashMap, linkedHashMap2, interfaceC8960r, c10730h, this.f38014v, this.f38015w, this.f38016x, this.f38012t, this.f38017y, this.f38018z, null), 3);
            C9027D5 c9027d5 = new C9027D5(m13243x, null);
            this.f38010r = m13243x;
            this.f38009q = 1;
            if (AbstractC7635F.m13218J(j8, c9027d5, this) != enumC2975a) {
                interfaceC7692l0 = m13243x;
            }
            return enumC2975a;
        }
        if (i9 == 1) {
            interfaceC7692l0 = (InterfaceC7692l0) this.f38010r;
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i9 != 2) {
                if (i9 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            interfaceC7692l0 = (InterfaceC7692l0) this.f38010r;
            AbstractC4759u.m7881Y(obj);
            this.f38010r = obj3;
            this.f38009q = 3;
        }
        if (interfaceC7692l0.mo13202b() && ((Boolean) this.f38013u.mo15a()).booleanValue()) {
            obj3 = null;
            C9036E5 c9036e5 = new C9036E5(interfaceC7692l0, null);
            this.f38010r = interfaceC7692l0;
            this.f38009q = 2;
        } else {
            obj3 = null;
        }
        this.f38010r = obj3;
        this.f38009q = 3;
    }
}

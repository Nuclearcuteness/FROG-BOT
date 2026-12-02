package p320k5;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.C4494J;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p193W4.C5268H;
import p193W4.C5274J;
import p193W4.C5399s2;
import p195W6.C5455v;
import p195W6.C5457x;
import p300i5.C7903K8;
import p322k7.InterfaceC9519i;
import p423w7.C11862s;
import p449z7.C12470D;

/* renamed from: k5.B6 */
/* loaded from: classes3.dex */
public final class C9010B6 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ C5457x f37717A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC9519i f37718B;

    /* renamed from: q */
    public /* synthetic */ List f37719q;

    /* renamed from: r */
    public /* synthetic */ int f37720r;

    /* renamed from: s */
    public final /* synthetic */ LinkedHashMap f37721s;

    /* renamed from: t */
    public final /* synthetic */ C5455v f37722t;

    /* renamed from: u */
    public final /* synthetic */ C5457x f37723u;

    /* renamed from: v */
    public final /* synthetic */ Context f37724v;

    /* renamed from: w */
    public final /* synthetic */ EnumC9062H4 f37725w;

    /* renamed from: x */
    public final /* synthetic */ C5457x f37726x;

    /* renamed from: y */
    public final /* synthetic */ C5274J f37727y;

    /* renamed from: z */
    public final /* synthetic */ C5457x f37728z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9010B6(LinkedHashMap linkedHashMap, C5455v c5455v, C5457x c5457x, Context context, EnumC9062H4 enumC9062H4, C5457x c5457x2, C5274J c5274j, C5457x c5457x3, C5457x c5457x4, InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f37721s = linkedHashMap;
        this.f37722t = c5455v;
        this.f37723u = c5457x;
        this.f37724v = context;
        this.f37725w = enumC9062H4;
        this.f37726x = c5457x2;
        this.f37727y = c5274j;
        this.f37728z = c5457x3;
        this.f37717A = c5457x4;
        this.f37718B = interfaceC9519i;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj2).intValue();
        C5457x c5457x = this.f37728z;
        LinkedHashMap linkedHashMap = this.f37721s;
        C5455v c5455v = this.f37722t;
        C5457x c5457x2 = this.f37723u;
        Context context = this.f37724v;
        C5457x c5457x3 = this.f37726x;
        C5457x c5457x4 = this.f37717A;
        InterfaceC9519i interfaceC9519i = this.f37718B;
        C9010B6 c9010b6 = new C9010B6(linkedHashMap, c5455v, c5457x2, context, this.f37725w, c5457x3, this.f37727y, c5457x, c5457x4, interfaceC9519i, (InterfaceC2717d) obj3);
        c9010b6.f37719q = (List) obj;
        c9010b6.f37720r = intValue;
        return c9010b6.mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0159, code lost:
    
        if (r6 == null) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x019b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0116 A[SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        C9426u6 c9426u6;
        C9171T6 c9171t6;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = this.f37719q;
        int i8 = this.f37720r;
        List<C4494J> list2 = list;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((C4494J) it.next()).f17396a);
        }
        LinkedHashMap linkedHashMap = this.f37721s;
        boolean retainAll = linkedHashMap.keySet().retainAll(linkedHashSet);
        C5455v c5455v = this.f37722t;
        int i9 = c5455v.f22111m;
        C5457x c5457x = this.f37717A;
        C5457x c5457x2 = this.f37728z;
        C5457x c5457x3 = this.f37726x;
        Context context = this.f37724v;
        C5457x c5457x4 = this.f37723u;
        if (i9 != i8 || retainAll) {
            C11862s c11862s = AbstractC9037E6.f37813a;
            c5457x4.f22113m = AbstractC9037E6.m15138g(context, this.f37725w);
            C5274J c5274j = this.f37727y;
            List m8791c = c5274j != null ? c5274j.m8791c() : null;
            if (m8791c == null) {
                m8791c = C1157z.f3959m;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : m8791c) {
                C5399s2 c5399s2 = (C5399s2) obj2;
                C12470D c12470d = C5268H.f21283a;
                if (!C5268H.m8782e(context, c5399s2.f21973a, c5399s2.f21974b, c5399s2.f21975c).isEmpty()) {
                    arrayList.add(obj2);
                }
            }
            c5457x3.f22113m = AbstractC1147p.m2324j1(arrayList, new C7903K8(20, new C7903K8(19, new C7903K8(18, new C9392r(20)))));
            Iterable iterable = (Iterable) c5457x4.f22113m;
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                linkedHashSet2.add(((C9462y6) it2.next()).m15701d());
            }
            c5457x2.f22113m = linkedHashSet2;
            Iterable<C5399s2> iterable2 = (Iterable) c5457x3.f22113m;
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            for (C5399s2 c5399s22 : iterable2) {
                linkedHashSet3.add(new C0911j(new Integer(c5399s22.f21973a.f21844a), new C0911j(c5399s22.f21974b.f21756b, c5399s22.f21975c.f22018b)));
            }
            c5457x.f22113m = linkedHashSet3;
            c5455v.f22111m = i8;
        }
        ArrayList arrayList2 = new ArrayList();
        for (C4494J c4494j : list2) {
            C11862s c11862s2 = AbstractC9037E6.f37813a;
            File m15141j = AbstractC9037E6.m15141j(context, c4494j.f17396a);
            boolean isFile = m15141j.isFile();
            UUID uuid = c4494j.f17396a;
            if (isFile) {
                C9462y6 c9462y6 = (C9462y6) linkedHashMap.get(uuid);
                if (c9462y6 == null) {
                    try {
                        m7903z = AbstractC9037E6.m15142k(m15141j);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    C9462y6 c9462y62 = (C9462y6) m7903z;
                    if (c9462y62 != null) {
                        linkedHashMap.put(uuid, c9462y62);
                        c9462y6 = c9462y62;
                    } else {
                        c9462y6 = null;
                    }
                }
                if (!((Set) c5457x2.f22113m).contains(c9462y6.m15701d()) && ((c9426u6 = c9462y6.f39955i) == null || !((Set) c5457x.f22113m).contains(new C0911j(new Integer(c9462y6.f39948b.f38350a), new C0911j(c9426u6.f39799a.f21756b, c9426u6.f39800b.f22018b))))) {
                    c9171t6 = new C9171T6(c9462y6, c4494j);
                    if (c9171t6 == null) {
                        arrayList2.add(c9171t6);
                    }
                }
            } else {
                linkedHashMap.remove(uuid);
            }
            c9171t6 = null;
            if (c9171t6 == null) {
            }
        }
        return new C9435v6((List) c5457x4.f22113m, (List) c5457x3.f22113m, AbstractC1147p.m2324j1(arrayList2, new C9392r(21)));
    }
}

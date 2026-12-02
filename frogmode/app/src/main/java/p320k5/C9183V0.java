package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p288h2.C7541b;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: k5.V0 */
/* loaded from: classes3.dex */
public final class C9183V0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38666q;

    /* renamed from: r */
    public /* synthetic */ Object f38667r;

    /* renamed from: s */
    public final /* synthetic */ C7541b f38668s;

    /* renamed from: t */
    public final /* synthetic */ int f38669t;

    /* renamed from: u */
    public final /* synthetic */ C9217Y7 f38670u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9183V0(C7541b c7541b, int i8, C9217Y7 c9217y7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38668s = c7541b;
        this.f38669t = i8;
        this.f38670u = c9217y7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9183V0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9183V0 c9183v0 = new C9183V0(this.f38668s, this.f38669t, this.f38670u, interfaceC2717d);
        c9183v0.f38667r = obj;
        return c9183v0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        boolean z8;
        boolean z9;
        ArrayList arrayList;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38666q;
        C7541b c7541b = this.f38668s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f38667r;
            LinkedHashMap linkedHashMap = (LinkedHashMap) c7541b.f31040n;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((C9165T0) entry.getValue()).f38546b) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                arrayList2.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9174U0(this.f38670u, this.f38668s, (String) entry2.getKey(), (C9165T0) entry2.getValue(), null), 3));
            }
            this.f38666q = 1;
            obj = AbstractC7635F.m13225f(arrayList2, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        List list = (List) obj;
        if (!list.isEmpty()) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((C0911j) it.next()).f3269n != null) {
                    }
                }
            }
            throw new IllegalStateException("The audio catalogues could not be reached.");
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C0911j c0911j = (C0911j) it2.next();
            String str = (String) c0911j.f3268m;
            C9190V7 c9190v7 = (C9190V7) c0911j.f3269n;
            if (c9190v7 == null) {
                arrayList = null;
            } else {
                C9165T0 c9165t0 = (C9165T0) AbstractC1125G.m2222a0(str, (LinkedHashMap) c7541b.f31040n);
                List list3 = c9190v7.f38707a;
                arrayList = new ArrayList();
                for (Object obj2 : list3) {
                    if (c9165t0.f38549e.add(new Integer(((C9132P2) obj2).f38350a))) {
                        arrayList.add(obj2);
                    }
                }
                c9165t0.f38545a = c9190v7.f38708b + 1;
                ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(new Integer(((C9132P2) it3.next()).f38350a));
                }
                boolean z10 = c9190v7.f38709c && (arrayList4.isEmpty() || !arrayList4.equals(c9165t0.f38550f));
                c9165t0.f38546b = z10;
                c9165t0.f38550f = arrayList4;
                Set set = c9165t0.f38549e;
                if (z10) {
                    Integer num = c9165t0.f38547c;
                    int intValue = num != null ? num.intValue() : 0;
                    Integer num2 = c9190v7.f38710d;
                    c9165t0.f38547c = new Integer(Math.max(intValue, Math.max(num2 != null ? num2.intValue() : 0, set.size())));
                    c9165t0.f38548d = num2 == null || c9190v7.f38711e;
                } else {
                    c9165t0.f38547c = new Integer(set.size());
                    c9165t0.f38548d = false;
                }
            }
            if (arrayList != null) {
                arrayList3.add(arrayList);
            }
        }
        Iterator it4 = ((LinkedHashMap) c7541b.f31040n).values().iterator();
        long j8 = 0;
        while (it4.hasNext()) {
            j8 += ((C9165T0) it4.next()).f38547c != null ? r8.intValue() : 0L;
        }
        if (j8 > 2147483647L) {
            j8 = 2147483647L;
        }
        int i9 = (int) j8;
        ArrayList m15182m = AbstractC9053G4.m15182m(arrayList3);
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) c7541b.f31040n;
        Collection values = linkedHashMap3.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            Iterator it5 = values.iterator();
            while (it5.hasNext()) {
                if (((C9165T0) it5.next()).f38546b) {
                    z8 = true;
                    break;
                }
            }
        }
        z8 = false;
        Integer num3 = new Integer(i9);
        Collection<C9165T0> values2 = linkedHashMap3.values();
        if (!(values2 instanceof Collection) || !values2.isEmpty()) {
            for (C9165T0 c9165t02 : values2) {
                if (c9165t02.f38547c == null || c9165t02.f38548d) {
                    z9 = true;
                    break;
                }
            }
        }
        z9 = false;
        return new C9190V7(m15182m, this.f38669t, z8, num3, z9);
    }
}

package p091K4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: K4.z4 */
/* loaded from: classes3.dex */
public final class C2704z4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f9666q;

    /* renamed from: r */
    public int f9667r;

    /* renamed from: s */
    public final /* synthetic */ ArrayList f9668s;

    /* renamed from: t */
    public final /* synthetic */ C2040D4 f9669t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2704z4(ArrayList arrayList, C2040D4 c2040d4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9668s = arrayList;
        this.f9669t = c2040d4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2704z4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2704z4(this.f9668s, this.f9669t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9667r;
        ArrayList arrayList = this.f9668s;
        C2040D4 c2040d4 = this.f9669t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            long nanoTime = System.nanoTime();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj2 = arrayList.get(i9);
                i9++;
                Integer num = new Integer(((C2096H4) obj2).f7605a % c2040d4.f7397e);
                Object obj3 = linkedHashMap.get(num);
                if (obj3 == null) {
                    obj3 = new ArrayList();
                    linkedHashMap.put(num, obj3);
                }
                ((List) obj3).add(obj2);
            }
            C2690y4 c2690y4 = new C2690y4(linkedHashMap.values(), null);
            this.f9666q = nanoTime;
            this.f9667r = 1;
            obj = AbstractC7635F.m13230k(c2690y4, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            j8 = nanoTime;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j8 = this.f9666q;
            AbstractC4759u.m7881Y(obj);
        }
        long nanoTime2 = (System.nanoTime() - j8) / 1000000;
        C3057n0 c3057n0 = C3057n0.f11008a;
        StringBuilder m517r = AbstractC0203L.m517r(arrayList.size(), c2040d4.f7397e, "BabaStream cap solved proofs=", " lanes=", " ms=");
        m517r.append(nanoTime2);
        c3057n0.m5415e(m517r.toString());
        List m2324j1 = AbstractC1147p.m2324j1(AbstractC1149r.m2355r0((List) obj), new C2133K(15));
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
        Iterator it = m2324j1.iterator();
        while (it.hasNext()) {
            arrayList2.add(new Long(((Number) ((C0911j) it.next()).f3269n).longValue()));
        }
        return arrayList2;
    }
}

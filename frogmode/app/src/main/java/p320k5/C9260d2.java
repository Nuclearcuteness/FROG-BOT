package p320k5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: k5.d2 */
/* loaded from: classes3.dex */
public final class C9260d2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39030q;

    /* renamed from: r */
    public /* synthetic */ Object f39031r;

    /* renamed from: s */
    public final /* synthetic */ String f39032s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9260d2(String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39032s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9260d2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9260d2 c9260d2 = new C9260d2(this.f39032s, interfaceC2717d);
        c9260d2.f39031r = obj;
        return c9260d2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39030q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f39031r;
            Iterable iterable = (List) C9290g2.f39160b.get(this.f39032s);
            if (iterable == null) {
                iterable = C1157z.f3959m;
            }
            Iterable iterable2 = iterable;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable2, 10));
            Iterator it = iterable2.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, AbstractC7655P.f31476b, null, new C9250c2((String) it.next(), null), 2));
            }
            this.f39030q = 1;
            obj = AbstractC7635F.m13225f(arrayList, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return AbstractC1147p.m2337w1(AbstractC1149r.m2355r0((Iterable) obj));
    }
}

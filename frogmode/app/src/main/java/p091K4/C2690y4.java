package p091K4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: K4.y4 */
/* loaded from: classes3.dex */
public final class C2690y4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9625q;

    /* renamed from: r */
    public /* synthetic */ Object f9626r;

    /* renamed from: s */
    public final /* synthetic */ Collection f9627s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2690y4(Collection collection, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9627s = collection;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2690y4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2690y4 c2690y4 = new C2690y4(this.f9627s, interfaceC2717d);
        c2690y4.f9626r = obj;
        return c2690y4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9625q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f9626r;
        Collection collection = this.f9627s;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C2676x4((List) it.next(), null), 3));
        }
        this.f9625q = 1;
        Object m13225f = AbstractC7635F.m13225f(arrayList, this);
        return m13225f == enumC2975a ? enumC2975a : m13225f;
    }
}

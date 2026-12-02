package p320k5;

import java.util.ArrayList;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: k5.b4 */
/* loaded from: classes3.dex */
public final class C9242b4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38961q;

    /* renamed from: r */
    public /* synthetic */ Object f38962r;

    /* renamed from: s */
    public final /* synthetic */ ArrayList f38963s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9242b4(ArrayList arrayList, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38963s = arrayList;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9242b4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9242b4 c9242b4 = new C9242b4(this.f38963s, interfaceC2717d);
        c9242b4.f38962r = obj;
        return c9242b4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38961q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f38962r;
            ArrayList arrayList = this.f38963s;
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj2 = arrayList.get(i9);
                i9++;
                arrayList2.add(AbstractC7635F.m13224e(interfaceC7631D, AbstractC7655P.f31476b, null, new C9232a4((C9370o4) obj2, null), 2));
            }
            this.f38961q = 1;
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
        return AbstractC1149r.m2355r0((Iterable) obj);
    }
}

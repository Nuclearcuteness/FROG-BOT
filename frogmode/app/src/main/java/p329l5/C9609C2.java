package p329l5;

import java.util.List;
import p041E6.C0900B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.C7716x0;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p293h7.InterfaceC7692l0;
import p320k5.C9193W1;

/* renamed from: l5.C2 */
/* loaded from: classes3.dex */
public final class C9609C2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40502q;

    /* renamed from: r */
    public /* synthetic */ Object f40503r;

    /* renamed from: s */
    public final /* synthetic */ C9193W1 f40504s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f40505t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f40506u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9609C2(C9193W1 c9193w1, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40504s = c9193w1;
        this.f40505t = interfaceC5122Z;
        this.f40506u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9609C2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9609C2 c9609c2 = new C9609C2(this.f40504s, this.f40505t, this.f40506u, interfaceC2717d);
        c9609c2.f40503r = obj;
        return c9609c2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC7692l0 interfaceC7692l0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40502q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C7643J m13224e = AbstractC7635F.m13224e((InterfaceC7631D) this.f40503r, null, null, new C9600B2(2, null), 3);
            C9591A2 c9591a2 = new C9591A2(m13224e, null);
            this.f40503r = m13224e;
            this.f40502q = 1;
            Object m13218J = AbstractC7635F.m13218J(14000L, c9591a2, this);
            if (m13218J == enumC2975a) {
                return enumC2975a;
            }
            interfaceC7692l0 = m13224e;
            obj = m13218J;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7692l0 = (InterfaceC7641I) this.f40503r;
            AbstractC4759u.m7881Y(obj);
        }
        List list = (List) obj;
        if (list == null) {
            ((C7716x0) interfaceC7692l0).mo13203c(null);
        }
        List list2 = list == null ? C1157z.f3959m : list;
        C9193W1 c9193w1 = this.f40504s;
        c9193w1.m15342g(list2);
        c9193w1.f38725J.setValue(list2);
        boolean z8 = list == null;
        List list3 = AbstractC9761T2.f41287a;
        this.f40505t.setValue(Boolean.valueOf(z8));
        this.f40506u.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}

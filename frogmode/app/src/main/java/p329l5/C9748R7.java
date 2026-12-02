package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p320k5.C9181U7;

/* renamed from: l5.R7 */
/* loaded from: classes3.dex */
public final class C9748R7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41225q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f41226r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9748R7(C9181U7 c9181u7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41226r = c9181u7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9748R7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9748R7(this.f41226r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41225q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9181U7 c9181u7 = this.f41226r;
            this.f41225q = 1;
            if (c9181u7.f38640b.m15350r(this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}

package p184V4;

import p039E4.C0812O;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p133P4.AbstractC3528s;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;

/* renamed from: V4.s0 */
/* loaded from: classes3.dex */
public final class C5014s0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20310q;

    public C5014s0() {
        super(2, null);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5014s0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5014s0(2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20310q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9497U c9497u = AbstractC3528s.f12817b;
            C5011r0 c5011r0 = new C5011r0(2, null);
            this.f20310q = 1;
            if (AbstractC9502Z.m15757k(c9497u, c5011r0, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C0812O.f2913a.m1868q(false);
        return C0900B.f3255a;
    }
}

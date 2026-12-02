package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5257D0;
import p193W4.C5359i2;
import p293h7.InterfaceC7631D;

/* renamed from: l5.t4 */
/* loaded from: classes3.dex */
public final class C10001t4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42873q;

    /* renamed from: r */
    public final /* synthetic */ C5359i2 f42874r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10001t4(C5359i2 c5359i2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42874r = c5359i2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10001t4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10001t4(this.f42874r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42873q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C5257D0 c5257d0 = C5257D0.f21180a;
        this.f42873q = 1;
        Object m8762j = C5257D0.m8762j(this.f42874r, this);
        return m8762j == enumC2975a ? enumC2975a : m8762j;
    }
}

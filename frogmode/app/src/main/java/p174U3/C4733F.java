package p174U3;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: U3.F */
/* loaded from: classes.dex */
public final class C4733F extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f18728q;

    /* renamed from: r */
    public final /* synthetic */ C4737J f18729r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4733F(C4737J c4737j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f18729r = c4737j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4733F) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4733F(this.f18729r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f18728q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        this.f18728q = 1;
        Object m7825a = C4737J.m7825a(this.f18729r, this);
        return m7825a == enumC2975a ? enumC2975a : m7825a;
    }
}

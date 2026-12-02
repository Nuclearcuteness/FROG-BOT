package p219Z4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7628B0;
import p293h7.InterfaceC7631D;

/* renamed from: Z4.N */
/* loaded from: classes3.dex */
public final class C5810N extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22938q;

    /* renamed from: r */
    public final /* synthetic */ C5816U f22939r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5810N(C5816U c5816u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22939r = c5816u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5810N) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5810N(this.f22939r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22938q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C7628B0 c7628b0 = C7628B0.f31440n;
            C5809M c5809m = new C5809M(this.f22939r, null);
            this.f22938q = 1;
            if (AbstractC7635F.m13216H(c7628b0, c5809m, this) == enumC2975a) {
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

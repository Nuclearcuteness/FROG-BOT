package p329l5;

import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0907f;
import p078J.C1862i0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p320k5.C9071I4;
import p320k5.C9193W1;
import p322k7.C9497U;
import p322k7.C9528m0;

/* renamed from: l5.H7 */
/* loaded from: classes3.dex */
public final class C9659H7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40764q;

    /* renamed from: r */
    public final /* synthetic */ C9193W1 f40765r;

    /* renamed from: s */
    public final /* synthetic */ C9071I4 f40766s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9659H7(C9193W1 c9193w1, C9071I4 c9071i4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40765r = c9193w1;
        this.f40766s = c9071i4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C9659H7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9659H7(this.f40765r, this.f40766s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40764q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            throw new C0907f();
        }
        AbstractC4759u.m7881Y(obj);
        C9497U c9497u = C0812O.f2922j;
        C1862i0 c1862i0 = new C1862i0(this.f40765r, 10, this.f40766s);
        this.f40764q = 1;
        ((C9528m0) c9497u.f40064m).mo5838b(c1862i0, this);
        return enumC2975a;
    }
}

package p329l5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p432y.AbstractC12018j1;

/* renamed from: l5.c8 */
/* loaded from: classes3.dex */
public final class C9850c8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41930q;

    /* renamed from: r */
    public /* synthetic */ Object f41931r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f41932s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f41933t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9850c8(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41932s = interfaceC5122Z;
        this.f41933t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9850c8) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9850c8 c9850c8 = new C9850c8(this.f41932s, this.f41933t, interfaceC2717d);
        c9850c8.f41931r = obj;
        return c9850c8;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41930q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f41931r;
            C9840b8 c9840b8 = new C9840b8(c0283n, this.f41932s, this.f41933t, 0);
            this.f41930q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, null, c9840b8, this, 7) == enumC2975a) {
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

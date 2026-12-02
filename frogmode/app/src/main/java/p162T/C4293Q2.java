package p162T;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p350o0.C10333c;

/* renamed from: T.Q2 */
/* loaded from: classes3.dex */
public final class C4293Q2 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public /* synthetic */ long f16273q;

    /* renamed from: r */
    public final /* synthetic */ C4312V2 f16274r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4293Q2(C4312V2 c4312v2, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f16274r = c4312v2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        long j8 = ((C10333c) obj2).f44133a;
        C4293Q2 c4293q2 = new C4293Q2(this.f16274r, (InterfaceC2717d) obj3);
        c4293q2.f16273q = j8;
        C0900B c0900b = C0900B.f3255a;
        c4293q2.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        long j8 = this.f16273q;
        C4312V2 c4312v2 = this.f16274r;
        c4312v2.f16364z.m8387g((c4312v2.f16358t ? c4312v2.f16357s.m8389f() - C10333c.m16533f(j8) : C10333c.m16533f(j8)) - c4312v2.f16363y.m8386f());
        return C0900B.f3255a;
    }
}

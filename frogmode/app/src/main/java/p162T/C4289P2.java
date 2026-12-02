package p162T;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;

/* renamed from: T.P2 */
/* loaded from: classes3.dex */
public final class C4289P2 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public final /* synthetic */ C4312V2 f16251q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4289P2(C4312V2 c4312v2, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f16251q = c4312v2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        ((Number) obj2).floatValue();
        C4289P2 c4289p2 = new C4289P2(this.f16251q, (InterfaceC2717d) obj3);
        C0900B c0900b = C0900B.f3255a;
        c4289p2.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f16251q.f16362x.mo15a();
        return C0900B.f3255a;
    }
}

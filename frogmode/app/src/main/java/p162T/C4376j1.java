package p162T;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;

/* renamed from: T.j1 */
/* loaded from: classes3.dex */
public final class C4376j1 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public /* synthetic */ float f16830q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f16831r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4376j1(InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f16831r = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        float floatValue = ((Number) obj2).floatValue();
        C4376j1 c4376j1 = new C4376j1(this.f16831r, (InterfaceC2717d) obj3);
        c4376j1.f16830q = floatValue;
        C0900B c0900b = C0900B.f3255a;
        c4376j1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f16831r.mo350c(new Float(this.f16830q));
        return C0900B.f3255a;
    }
}

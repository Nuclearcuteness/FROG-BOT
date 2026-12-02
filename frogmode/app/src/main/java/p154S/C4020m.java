package p154S;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: S.m */
/* loaded from: classes3.dex */
public final class C4020m extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f14761q;

    /* renamed from: r */
    public final /* synthetic */ C4023p f14762r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4020m(C4023p c4023p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14762r = c4023p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4020m) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4020m c4020m = new C4020m(this.f14762r, interfaceC2717d);
        c4020m.f14761q = obj;
        return c4020m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f14761q;
        C4023p c4023p = this.f14762r;
        AbstractC7635F.m13243x(interfaceC7631D, null, null, new C4017j(c4023p, null), 3);
        AbstractC7635F.m13243x(interfaceC7631D, null, null, new C4018k(c4023p, null), 3);
        return AbstractC7635F.m13243x(interfaceC7631D, null, null, new C4019l(c4023p, null), 3);
    }
}

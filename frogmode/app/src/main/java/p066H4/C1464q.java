package p066H4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: H4.q */
/* loaded from: classes3.dex */
public final class C1464q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f5109q;

    /* renamed from: r */
    public final /* synthetic */ C1466s f5110r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1464q(C1466s c1466s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5110r = c1466s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C1464q c1464q = (C1464q) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c1464q.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1464q c1464q = new C1464q(this.f5110r, interfaceC2717d);
        c1464q.f5109q = obj;
        return c1464q;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        AbstractC7635F.m13243x((InterfaceC7631D) this.f5109q, AbstractC7655P.f31476b, null, new C1463p(this.f5110r, null), 2);
        return C0900B.f3255a;
    }
}

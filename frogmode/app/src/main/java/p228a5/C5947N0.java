package p228a5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: a5.N0 */
/* loaded from: classes3.dex */
public final class C5947N0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f23528q;

    /* renamed from: r */
    public final /* synthetic */ C5946N f23529r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5947N0(InterfaceC5042c interfaceC5042c, C5946N c5946n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23528q = interfaceC5042c;
        this.f23529r = c5946n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5947N0 c5947n0 = (C5947N0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c5947n0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5947N0(this.f23528q, this.f23529r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f23528q.mo350c(this.f23529r);
        return C0900B.f3255a;
    }
}

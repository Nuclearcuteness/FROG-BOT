package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p320k5.C9193W1;

/* renamed from: l5.u7 */
/* loaded from: classes3.dex */
public final class C10013u7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9193W1 f42922q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10013u7(C9193W1 c9193w1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42922q = c9193w1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C10013u7 c10013u7 = (C10013u7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c10013u7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10013u7(this.f42922q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f42922q.m15353w(false);
        return C0900B.f3255a;
    }
}

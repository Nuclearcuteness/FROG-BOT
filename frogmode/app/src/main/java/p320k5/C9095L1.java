package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.L1 */
/* loaded from: classes3.dex */
public final class C9095L1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9193W1 f38165q;

    /* renamed from: r */
    public final /* synthetic */ C9199W7 f38166r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9095L1(C9193W1 c9193w1, C9199W7 c9199w7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38165q = c9193w1;
        this.f38166r = c9199w7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9095L1 c9095l1 = (C9095L1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9095l1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9095L1(this.f38165q, this.f38166r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9199W7 c9199w7 = this.f38166r;
        C9193W1 c9193w1 = this.f38165q;
        C9193W1.m15330a(c9193w1, c9199w7.f38779e);
        c9193w1.f38717B.setValue(c9199w7);
        return C0900B.f3255a;
    }
}

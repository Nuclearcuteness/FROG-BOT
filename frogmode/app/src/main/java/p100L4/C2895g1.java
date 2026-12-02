package p100L4;

import p019C1.C0433c;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.g1 */
/* loaded from: classes3.dex */
public final class C2895g1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10419q;

    /* renamed from: r */
    public final /* synthetic */ EnumC2953y f10420r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2895g1(EnumC2953y enumC2953y, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10420r = enumC2953y;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2895g1 c2895g1 = (C2895g1) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2895g1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2895g1 c2895g1 = new C2895g1(this.f10420r, interfaceC2717d);
        c2895g1.f10419q = obj;
        return c2895g1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ((C0433c) this.f10419q).m1035e(C2880c2.f10313r3, this.f10420r.f10673m);
        return C0900B.f3255a;
    }
}

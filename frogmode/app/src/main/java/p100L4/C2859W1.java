package p100L4;

import p019C1.C0433c;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.W1 */
/* loaded from: classes3.dex */
public final class C2859W1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10026q;

    /* renamed from: r */
    public final /* synthetic */ EnumC2912k2 f10027r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2859W1(EnumC2912k2 enumC2912k2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10027r = enumC2912k2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2859W1 c2859w1 = (C2859W1) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2859w1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2859W1 c2859w1 = new C2859W1(this.f10027r, interfaceC2717d);
        c2859w1.f10026q = obj;
        return c2859w1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ((C0433c) this.f10026q).m1035e(C2880c2.f10323t3, this.f10027r.f10502m);
        return C0900B.f3255a;
    }
}

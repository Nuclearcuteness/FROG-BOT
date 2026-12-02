package p100L4;

import p019C1.C0433c;
import p019C1.C0436f;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.O1 */
/* loaded from: classes3.dex */
public final class C2836O1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f9978q;

    /* renamed from: r */
    public final /* synthetic */ int f9979r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2836O1(int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9979r = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2836O1 c2836o1 = (C2836O1) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2836o1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2836O1 c2836o1 = new C2836O1(this.f9979r, interfaceC2717d);
        c2836o1.f9978q = obj;
        return c2836o1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0433c c0433c = (C0433c) this.f9978q;
        c0433c.m1035e(C2880c2.f10084A3, new Integer(this.f9979r));
        C0436f c0436f = C2880c2.f10338w3;
        C2792A c2792a = EnumC2892f2.f10394p;
        c0433c.m1035e(c0436f, "custom");
        return C0900B.f3255a;
    }
}

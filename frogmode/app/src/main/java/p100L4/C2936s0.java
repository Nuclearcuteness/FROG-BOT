package p100L4;

import p019C1.C0433c;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.s0 */
/* loaded from: classes3.dex */
public final class C2936s0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10608q;

    /* renamed from: r */
    public final /* synthetic */ EnumC2941u f10609r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2936s0(EnumC2941u enumC2941u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10609r = enumC2941u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2936s0 c2936s0 = (C2936s0) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2936s0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2936s0 c2936s0 = new C2936s0(this.f10609r, interfaceC2717d);
        c2936s0.f10608q = obj;
        return c2936s0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ((C0433c) this.f10608q).m1035e(C2880c2.f10159P3, this.f10609r.f10627m);
        return C0900B.f3255a;
    }
}

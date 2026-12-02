package p100L4;

import p019C1.C0433c;
import p019C1.C0436f;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.c0 */
/* loaded from: classes.dex */
public final class C2878c0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10075q;

    /* renamed from: r */
    public final /* synthetic */ C0436f f10076r;

    /* renamed from: s */
    public final /* synthetic */ boolean f10077s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2878c0(C0436f c0436f, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10076r = c0436f;
        this.f10077s = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2878c0 c2878c0 = (C2878c0) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2878c0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2878c0 c2878c0 = new C2878c0(this.f10076r, this.f10077s, interfaceC2717d);
        c2878c0.f10075q = obj;
        return c2878c0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ((C0433c) this.f10075q).m1035e(this.f10076r, Boolean.valueOf(this.f10077s));
        return C0900B.f3255a;
    }
}

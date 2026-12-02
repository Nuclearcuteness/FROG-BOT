package p100L4;

import p019C1.C0433c;
import p019C1.C0436f;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.H */
/* loaded from: classes3.dex */
public final class C2813H extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f9931q;

    /* renamed from: r */
    public final /* synthetic */ EnumC2904i2 f9932r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2813H(EnumC2904i2 enumC2904i2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9932r = enumC2904i2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2813H c2813h = (C2813H) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2813h.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2813H c2813h = new C2813H(this.f9932r, interfaceC2717d);
        c2813h.f9931q = obj;
        return c2813h;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0433c c0433c = (C0433c) this.f9931q;
        C0436f c0436f = C2880c2.f10333v3;
        EnumC2904i2 enumC2904i2 = this.f9932r;
        c0433c.m1035e(c0436f, enumC2904i2.f10459n.f10426m);
        c0433c.m1035e(C2880c2.f10338w3, enumC2904i2.f10460o.f10405m);
        c0433c.m1035e(C2880c2.f10343x3, enumC2904i2.f10461p.f10483m);
        c0433c.m1035e(C2880c2.f10348y3, enumC2904i2.f10462q.f10440m);
        return C0900B.f3255a;
    }
}

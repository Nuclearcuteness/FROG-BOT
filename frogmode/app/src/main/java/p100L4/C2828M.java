package p100L4;

import p019C1.C0433c;
import p019C1.C0436f;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.M */
/* loaded from: classes3.dex */
public final class C2828M extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f9962q;

    /* renamed from: r */
    public final /* synthetic */ C0433c f9963r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2828M(C0433c c0433c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9963r = c0433c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2828M c2828m = (C2828M) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2828m.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2828M c2828m = new C2828M(this.f9963r, interfaceC2717d);
        c2828m.f9962q = obj;
        return c2828m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0433c c0433c = (C0433c) this.f9962q;
        for (C0436f c0436f : C2880c2.f10263i4) {
            C2880c2 c2880c2 = C2880c2.f10210a;
            Object m1033c = this.f9963r.m1033c(c0436f);
            if (m1033c == null) {
                c0433c.m1034d(c0436f);
            } else {
                c0433c.getClass();
                c0433c.m1036f(c0436f, m1033c);
            }
        }
        return C0900B.f3255a;
    }
}

package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: k5.O6 */
/* loaded from: classes3.dex */
public final class C9127O6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ int f38340q;

    /* renamed from: r */
    public final /* synthetic */ C9055G6 f38341r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9127O6(C9055G6 c9055g6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38341r = c9055g6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9127O6 c9127o6 = (C9127O6) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()));
        C0900B c0900b = C0900B.f3255a;
        c9127o6.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9127O6 c9127o6 = new C9127O6(this.f38341r, interfaceC2717d);
        c9127o6.f38340q = ((Number) obj).intValue();
        return c9127o6;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f38341r.mo350c(new Integer((this.f38340q * 8) / 10));
        return C0900B.f3255a;
    }
}

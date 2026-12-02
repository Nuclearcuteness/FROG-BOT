package p100L4;

import p019C1.C0433c;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.w0 */
/* loaded from: classes3.dex */
public final class C2948w0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10655q;

    /* renamed from: r */
    public final /* synthetic */ float f10656r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2948w0(float f8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10656r = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2948w0 c2948w0 = (C2948w0) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2948w0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2948w0 c2948w0 = new C2948w0(this.f10656r, interfaceC2717d);
        c2948w0.f10655q = obj;
        return c2948w0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ((C0433c) this.f10655q).m1035e(C2880c2.f10098D2, new Float(this.f10656r));
        return C0900B.f3255a;
    }
}

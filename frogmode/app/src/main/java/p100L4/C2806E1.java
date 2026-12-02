package p100L4;

import p019C1.C0433c;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.E1 */
/* loaded from: classes3.dex */
public final class C2806E1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f9909q;

    /* renamed from: r */
    public final /* synthetic */ boolean f9910r;

    /* renamed from: s */
    public final /* synthetic */ boolean f9911s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2806E1(boolean z8, boolean z9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9910r = z8;
        this.f9911s = z9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2806E1 c2806e1 = (C2806E1) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2806e1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2806E1 c2806e1 = new C2806E1(this.f9910r, this.f9911s, interfaceC2717d);
        c2806e1.f9909q = obj;
        return c2806e1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0433c c0433c = (C0433c) this.f9909q;
        c0433c.m1035e(C2880c2.f10158P2, Boolean.valueOf(this.f9910r));
        c0433c.m1035e(C2880c2.f10148N2, Boolean.valueOf(this.f9911s));
        return C0900B.f3255a;
    }
}

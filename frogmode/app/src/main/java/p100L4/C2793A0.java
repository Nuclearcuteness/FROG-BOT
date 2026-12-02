package p100L4;

import p019C1.C0433c;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.A0 */
/* loaded from: classes3.dex */
public final class C2793A0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f9854q;

    /* renamed from: r */
    public final /* synthetic */ String f9855r;

    /* renamed from: s */
    public final /* synthetic */ String f9856s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2793A0(String str, String str2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9855r = str;
        this.f9856s = str2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2793A0 c2793a0 = (C2793A0) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2793a0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2793A0 c2793a0 = new C2793A0(this.f9855r, this.f9856s, interfaceC2717d);
        c2793a0.f9854q = obj;
        return c2793a0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0433c c0433c = (C0433c) this.f9854q;
        c0433c.m1035e(C2880c2.f10194W3, this.f9855r);
        c0433c.m1035e(C2880c2.f10189V3, this.f9856s);
        return C0900B.f3255a;
    }
}

package p100L4;

import p019C1.C0433c;
import p019C1.C0436f;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p101L5.C2967i;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.i0 */
/* loaded from: classes3.dex */
public final class C2902i0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10451q;

    /* renamed from: r */
    public final /* synthetic */ String f10452r;

    /* renamed from: s */
    public final /* synthetic */ String f10453s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2902i0(String str, String str2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10452r = str;
        this.f10453s = str2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2902i0 c2902i0 = (C2902i0) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2902i0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2902i0 c2902i0 = new C2902i0(this.f10452r, this.f10453s, interfaceC2717d);
        c2902i0.f10451q = obj;
        return c2902i0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0433c c0433c = (C0433c) this.f10451q;
        c0433c.m1035e(C2880c2.f10099D3, this.f10452r);
        String str = this.f10453s;
        if (str == null) {
            c0433c.m1034d(C2880c2.f10104E3);
        } else {
            c0433c.m1035e(C2880c2.f10104E3, str);
        }
        C0436f c0436f = C2880c2.f10094C3;
        C2967i c2967i = EnumC2893g.f10408p;
        c0433c.m1035e(c0436f, "anime");
        return C0900B.f3255a;
    }
}

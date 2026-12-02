package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;

/* renamed from: l5.u5 */
/* loaded from: classes3.dex */
public final class C10011u5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f42915q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f42916r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10011u5(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42916r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C10011u5 c10011u5 = (C10011u5) mo4m((InterfaceC2717d) obj2, (Integer) obj);
        C0900B c0900b = C0900B.f3255a;
        c10011u5.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10011u5 c10011u5 = new C10011u5(this.f42916r, interfaceC2717d);
        c10011u5.f42915q = obj;
        return c10011u5;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Integer num = (Integer) this.f42915q;
        if (num != null) {
            ((InterfaceC5042c) this.f42916r.getValue()).mo350c(num);
        }
        return C0900B.f3255a;
    }
}

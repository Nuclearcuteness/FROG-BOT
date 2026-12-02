package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: R4.e3 */
/* loaded from: classes3.dex */
public final class C3881e3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f14132q;

    /* renamed from: r */
    public final /* synthetic */ C10257p f14133r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3881e3(C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14133r = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3881e3 c3881e3 = (C3881e3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3881e3.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3881e3 c3881e3 = new C3881e3(this.f14133r, interfaceC2717d);
        c3881e3.f14132q = obj;
        return c3881e3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        try {
            this.f14133r.m16366b();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        return C0900B.f3255a;
    }
}

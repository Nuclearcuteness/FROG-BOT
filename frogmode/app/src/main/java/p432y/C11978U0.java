package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: y.U0 */
/* loaded from: classes3.dex */
public final class C11978U0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C12008g0 f50608q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11978U0(C12008g0 c12008g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50608q = c12008g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11978U0 c11978u0 = (C11978U0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11978u0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11978U0(this.f50608q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12008g0 c12008g0 = this.f50608q;
        c12008g0.f50683n = true;
        c12008g0.f50685p.m17201f(null);
        return C0900B.f3255a;
    }
}

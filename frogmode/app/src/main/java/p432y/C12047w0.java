package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: y.w0 */
/* loaded from: classes3.dex */
public final class C12047w0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f50818q;

    /* renamed from: r */
    public final /* synthetic */ long f50819r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12047w0(long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50819r = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C12047w0 c12047w0 = (C12047w0) mo4m((InterfaceC2717d) obj2, (C11953H0) obj);
        C0900B c0900b = C0900B.f3255a;
        c12047w0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12047w0 c12047w0 = new C12047w0(this.f50819r, interfaceC2717d);
        c12047w0.f50818q = obj;
        return c12047w0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C11959K0 c11959k0 = ((C11953H0) this.f50818q).f50500a;
        C11959K0.m19190a(c11959k0, c11959k0.f50533h, this.f50819r, 1);
        return C0900B.f3255a;
    }
}

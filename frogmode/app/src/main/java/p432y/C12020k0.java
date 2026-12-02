package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5454u;

/* renamed from: y.k0 */
/* loaded from: classes3.dex */
public final class C12020k0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f50744q;

    /* renamed from: r */
    public final /* synthetic */ C5454u f50745r;

    /* renamed from: s */
    public final /* synthetic */ float f50746s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12020k0(C5454u c5454u, float f8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50745r = c5454u;
        this.f50746s = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C12020k0 c12020k0 = (C12020k0) mo4m((InterfaceC2717d) obj2, (InterfaceC12023l0) obj);
        C0900B c0900b = C0900B.f3255a;
        c12020k0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12020k0 c12020k0 = new C12020k0(this.f50745r, this.f50746s, interfaceC2717d);
        c12020k0.f50744q = obj;
        return c12020k0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f50745r.f22110m = ((InterfaceC12023l0) this.f50744q).mo19180a(this.f50746s);
        return C0900B.f3255a;
    }
}

package p159S4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: S4.Y */
/* loaded from: classes3.dex */
public final class C4126Y extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C4077H0 f15245q;

    /* renamed from: r */
    public final /* synthetic */ int f15246r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4126Y(C4077H0 c4077h0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15245q = c4077h0;
        this.f15246r = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C4126Y c4126y = (C4126Y) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c4126y.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4126Y(this.f15245q, this.f15246r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f15245q.m7248l(this.f15246r, false);
        return C0900B.f3255a;
    }
}

package p273f5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p228a5.C5945M0;
import p293h7.InterfaceC7631D;

/* renamed from: f5.M0 */
/* loaded from: classes3.dex */
public final class C7216M0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C5945M0 f29316q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7216M0(C5945M0 c5945m0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29316q = c5945m0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7216M0 c7216m0 = (C7216M0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7216m0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7216M0(this.f29316q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f29316q.m9850f(false);
        return C0900B.f3255a;
    }
}

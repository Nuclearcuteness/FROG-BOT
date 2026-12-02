package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p293h7.InterfaceC7631D;
import p395t2.AbstractC10980c;

/* renamed from: l5.k6 */
/* loaded from: classes3.dex */
public final class C9922k6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C5130d0 f42355q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9922k6(C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42355q = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9922k6 c9922k6 = (C9922k6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9922k6.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9922k6(this.f42355q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        AbstractC10980c.m17936r(this.f42355q, 1);
        return C0900B.f3255a;
    }
}

package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: l5.X2 */
/* loaded from: classes3.dex */
public final class C9797X2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f41564q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f41565r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9797X2(boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41564q = z8;
        this.f41565r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9797X2 c9797x2 = (C9797X2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9797x2.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9797X2(this.f41564q, this.f41565r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ((InterfaceC5042c) this.f41565r.getValue()).mo350c(Boolean.valueOf(this.f41564q));
        return C0900B.f3255a;
    }
}

package p264e5;

import p041E6.C0900B;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p271f3.AbstractC7166j;
import p293h7.InterfaceC7631D;
import p342n0.InterfaceC10248g;

/* renamed from: e5.f0 */
/* loaded from: classes3.dex */
public final class C6991f0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f28162q;

    /* renamed from: r */
    public final /* synthetic */ boolean f28163r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC1599e1 f28164s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC10248g f28165t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6991f0(boolean z8, boolean z9, InterfaceC1599e1 interfaceC1599e1, InterfaceC10248g interfaceC10248g, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28162q = z8;
        this.f28163r = z9;
        this.f28164s = interfaceC1599e1;
        this.f28165t = interfaceC10248g;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C6991f0 c6991f0 = (C6991f0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c6991f0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6991f0(this.f28162q, this.f28163r, this.f28164s, this.f28165t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0900B c0900b = C0900B.f3255a;
        if (this.f28162q && !this.f28163r) {
            InterfaceC1599e1 interfaceC1599e1 = this.f28164s;
            if (interfaceC1599e1 != null) {
                ((C1655x0) interfaceC1599e1).m3563a();
            }
            AbstractC7166j.m12510d(this.f28165t);
        }
        return c0900b;
    }
}

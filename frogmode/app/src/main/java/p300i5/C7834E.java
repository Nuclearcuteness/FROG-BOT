package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: i5.E */
/* loaded from: classes3.dex */
public final class C7834E extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f32122q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f32123r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f32124s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f32125t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7834E(InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32122q = interfaceC5040a;
        this.f32123r = interfaceC5122Z;
        this.f32124s = interfaceC5122Z2;
        this.f32125t = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7834E c7834e = (C7834E) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7834e.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f32124s;
        return new C7834E(this.f32122q, this.f32123r, interfaceC5122Z, this.f32125t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        boolean booleanValue = ((Boolean) this.f32123r.getValue()).booleanValue();
        C0900B c0900b = C0900B.f3255a;
        if (!booleanValue && !((Boolean) this.f32124s.getValue()).booleanValue()) {
            return c0900b;
        }
        this.f32125t.setValue(Boolean.TRUE);
        this.f32122q.mo15a();
        return c0900b;
    }
}

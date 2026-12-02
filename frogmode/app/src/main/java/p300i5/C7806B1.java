package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.InterfaceC7631D;

/* renamed from: i5.B1 */
/* loaded from: classes3.dex */
public final class C7806B1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f31979q;

    /* renamed from: r */
    public final /* synthetic */ C5136g0 f31980r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f31981s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f31982t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7806B1(boolean z8, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31979q = z8;
        this.f31980r = c5136g0;
        this.f31981s = c5136g02;
        this.f31982t = c5136g03;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7806B1 c7806b1 = (C7806B1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7806b1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7806B1(this.f31979q, this.f31980r, this.f31981s, this.f31982t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0900B c0900b = C0900B.f3255a;
        if (!this.f31979q) {
            return c0900b;
        }
        AbstractC7979T1.m13636p(this.f31980r, false);
        Boolean bool = Boolean.FALSE;
        this.f31981s.setValue(bool);
        this.f31982t.setValue(bool);
        return c0900b;
    }
}

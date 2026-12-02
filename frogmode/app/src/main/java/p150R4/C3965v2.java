package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: R4.v2 */
/* loaded from: classes.dex */
public final class C3965v2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f14582q;

    /* renamed from: r */
    public final /* synthetic */ C3757A2 f14583r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f14584s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3965v2(boolean z8, C3757A2 c3757a2, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14582q = z8;
        this.f14583r = c3757a2;
        this.f14584s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3965v2 c3965v2 = (C3965v2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3965v2.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3965v2(this.f14582q, this.f14583r, this.f14584s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (this.f14582q) {
            this.f14583r.f13581b.m8387g(0.0f);
        } else {
            float f8 = AbstractC3980y2.f14646a;
            this.f14584s.setValue(Boolean.FALSE);
        }
        return C0900B.f3255a;
    }
}

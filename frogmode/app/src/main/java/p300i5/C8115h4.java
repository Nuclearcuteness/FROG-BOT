package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: i5.h4 */
/* loaded from: classes3.dex */
public final class C8115h4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C3679c f34443q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f34444r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f34445s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f34446t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8115h4(C3679c c3679c, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34443q = c3679c;
        this.f34444r = interfaceC5122Z;
        this.f34445s = c5136g0;
        this.f34446t = c5136g02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8115h4 c8115h4 = (C8115h4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8115h4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8115h4(this.f34443q, this.f34444r, this.f34445s, this.f34446t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f34444r.getValue();
        if (interfaceC5042c != null) {
            interfaceC5042c.mo350c(Boolean.valueOf(this.f34443q.m6847i() ? ((Boolean) this.f34445s.getValue()).booleanValue() : AbstractC8276x5.m13848t(this.f34446t)));
        }
        return C0900B.f3255a;
    }
}

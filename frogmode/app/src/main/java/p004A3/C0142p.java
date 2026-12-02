package p004A3;

import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p277g0.C7365r;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p445z3.C12391m;

/* renamed from: A3.p */
/* loaded from: classes.dex */
public final class C0142p extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f532q;

    /* renamed from: r */
    public final /* synthetic */ C0148v f533r;

    /* renamed from: s */
    public final /* synthetic */ C7365r f534s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0142p(InterfaceC5122Z interfaceC5122Z, C0148v c0148v, C7365r c7365r, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f532q = interfaceC5122Z;
        this.f533r = c0148v;
        this.f534s = c7365r;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0142p c0142p = (C0142p) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c0142p.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0142p(this.f532q, this.f533r, this.f534s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        for (C12391m c12391m : (Set) this.f532q.getValue()) {
            C0148v c0148v = this.f533r;
            if (!((List) ((C9528m0) c0148v.m19616b().f52309e.f40064m).getValue()).contains(c12391m) && !this.f534s.contains(c12391m)) {
                c0148v.m19616b().m19635b(c12391m);
            }
        }
        return C0900B.f3255a;
    }
}

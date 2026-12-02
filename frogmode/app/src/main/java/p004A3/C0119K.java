package p004A3;

import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p162T.AbstractC4454z;
import p179V.AbstractC4821b;
import p186V6.InterfaceC5042c;
import p188W.C5128c0;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p333m0.AbstractC10102f;
import p399u.C11148B;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11191n;
import p399u.InterfaceC11175b0;
import p445z3.C12391m;

/* renamed from: A3.K */
/* loaded from: classes.dex */
public final class C0119K extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f458n;

    /* renamed from: o */
    public final /* synthetic */ Object f459o;

    /* renamed from: p */
    public final /* synthetic */ Object f460p;

    /* renamed from: q */
    public final /* synthetic */ Object f461q;

    /* renamed from: r */
    public final /* synthetic */ Object f462r;

    /* renamed from: s */
    public final /* synthetic */ Object f463s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5113U0 f464t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f465u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0119K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, InterfaceC5113U0 interfaceC5113U0, InterfaceC5122Z interfaceC5122Z, int i8) {
        super(1);
        this.f458n = i8;
        this.f459o = obj;
        this.f460p = obj2;
        this.f461q = obj3;
        this.f462r = obj4;
        this.f463s = obj5;
        this.f464t = interfaceC5113U0;
        this.f465u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        float f8;
        switch (this.f458n) {
            case 0:
                C11191n c11191n = (C11191n) obj;
                if (!((List) this.f464t.getValue()).contains(c11191n.mo18412a())) {
                    return AbstractC10102f.m16039F0(C11160N.f47500b, C11161O.f47502b);
                }
                String str = ((C12391m) c11191n.mo18412a()).f52294r;
                Map map = (Map) this.f459o;
                Float f9 = (Float) map.get(str);
                if (f9 != null) {
                    f8 = f9.floatValue();
                } else {
                    map.put(((C12391m) c11191n.mo18412a()).f52294r, Float.valueOf(0.0f));
                    f8 = 0.0f;
                }
                if (!AbstractC5444k.m9023c(((C12391m) c11191n.mo18414c()).f52294r, ((C12391m) c11191n.mo18412a()).f52294r)) {
                    f8 = (((Boolean) ((C0135i) this.f460p).f510c.getValue()).booleanValue() || ((Boolean) this.f465u.getValue()).booleanValue()) ? f8 - 1.0f : f8 + 1.0f;
                }
                map.put(((C12391m) c11191n.mo18414c()).f52294r, Float.valueOf(f8));
                return new C11148B((C11160N) ((InterfaceC5042c) this.f461q).mo350c(c11191n), (C11161O) ((InterfaceC5042c) this.f462r).mo350c(c11191n), f8, (InterfaceC11175b0) ((InterfaceC5042c) this.f463s).mo350c(c11191n));
            default:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                AbstractC1007U abstractC1007U = (AbstractC1007U) this.f459o;
                int i8 = abstractC1007U.f3638m;
                float f10 = AbstractC4821b.f19190b;
                InterfaceC0999L interfaceC0999L = (InterfaceC0999L) this.f460p;
                boolean z8 = i8 > interfaceC0999L.mo611N(f10);
                float f11 = z8 ? AbstractC4454z.f17205b : AbstractC4454z.f17207d;
                float f12 = z8 ? AbstractC4454z.f17206c : AbstractC4454z.f17207d;
                AbstractC1007U abstractC1007U2 = (AbstractC1007U) this.f461q;
                AbstractC1006T.m2110f(0, 0, abstractC1006T, abstractC1007U2);
                int mo611N = abstractC1007U2.f3638m - interfaceC0999L.mo611N(f11);
                int mo611N2 = interfaceC0999L.mo611N(f12) + (-abstractC1007U.f3639n);
                float m8386f = ((C5128c0) this.f462r).m8386f() + mo611N2;
                float m8386f2 = ((C5128c0) this.f464t).m8386f() - ((((C5128c0) this.f463s).m8386f() + mo611N) + abstractC1007U.f3638m);
                float m8386f3 = m8386f - ((C5128c0) this.f465u).m8386f();
                if (m8386f2 < 0.0f) {
                    mo611N += AbstractC5779a.m9570M(m8386f2);
                }
                if (m8386f3 < 0.0f) {
                    mo611N2 -= AbstractC5779a.m9570M(m8386f3);
                }
                AbstractC1006T.m2110f(mo611N, mo611N2, abstractC1006T, abstractC1007U);
                return C0900B.f3255a;
        }
    }
}

package p004A3;

import androidx.lifecycle.EnumC6223p;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p322k7.C9497U;
import p322k7.C9528m0;
import p445z3.AbstractC12377S;
import p445z3.AbstractC12403y;
import p445z3.C12366G;
import p445z3.C12391m;
import p445z3.C12393o;
import p445z3.InterfaceC12376Q;

@InterfaceC12376Q("composable")
/* renamed from: A3.i */
/* loaded from: classes.dex */
public final class C0135i extends AbstractC12377S {

    /* renamed from: c */
    public final C5136g0 f510c = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);

    @Override // p445z3.AbstractC12377S
    /* renamed from: a */
    public final AbstractC12403y mo361a() {
        return new C0134h(this, AbstractC0129c.f506a);
    }

    @Override // p445z3.AbstractC12377S
    /* renamed from: d */
    public final void mo363d(List list, C12366G c12366g) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C12391m c12391m = (C12391m) it.next();
            C12393o m19616b = m19616b();
            AbstractC5444k.m9028h(c12391m, "backStackEntry");
            C9528m0 c9528m0 = m19616b.f52307c;
            Iterable iterable = (Iterable) c9528m0.getValue();
            boolean z8 = iterable instanceof Collection;
            C9497U c9497u = m19616b.f52309e;
            if (!z8 || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((C12391m) it2.next()) == c12391m) {
                        Iterable iterable2 = (Iterable) ((C9528m0) c9497u.f40064m).getValue();
                        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                            Iterator it3 = iterable2.iterator();
                            while (it3.hasNext()) {
                                if (((C12391m) it3.next()) == c12391m) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            C12391m c12391m2 = (C12391m) AbstractC1147p.m2308T0((List) ((C9528m0) c9497u.f40064m).getValue());
            if (c12391m2 != null) {
                c9528m0.m15773k(null, AbstractC1130L.m2243V((Set) c9528m0.getValue(), c12391m2));
            }
            c9528m0.m15773k(null, AbstractC1130L.m2243V((Set) c9528m0.getValue(), c12391m));
            m19616b.m19639f(c12391m);
        }
        this.f510c.setValue(Boolean.FALSE);
    }

    @Override // p445z3.AbstractC12377S
    /* renamed from: e */
    public final void mo364e(C12391m c12391m, boolean z8) {
        m19616b().m19638e(c12391m, z8);
        this.f510c.setValue(Boolean.TRUE);
    }

    /* renamed from: g */
    public final void m365g(C12391m c12391m) {
        C12393o m19616b = m19616b();
        AbstractC5444k.m9028h(c12391m, "entry");
        C9528m0 c9528m0 = m19616b.f52307c;
        c9528m0.m15773k(null, AbstractC1130L.m2243V((Set) c9528m0.getValue(), c12391m));
        if (!m19616b.f52312h.f52204g.contains(c12391m)) {
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
        c12391m.m19631f(EnumC6223p.f24879p);
    }
}

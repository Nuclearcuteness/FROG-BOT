package p004A3;

import java.util.Iterator;
import java.util.List;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p261e0.C6928a;
import p322k7.C9528m0;
import p445z3.AbstractC12377S;
import p445z3.AbstractC12403y;
import p445z3.C12366G;
import p445z3.C12391m;
import p445z3.InterfaceC12376Q;

@InterfaceC12376Q("dialog")
/* renamed from: A3.v */
/* loaded from: classes.dex */
public final class C0148v extends AbstractC12377S {
    @Override // p445z3.AbstractC12377S
    /* renamed from: a */
    public final AbstractC12403y mo361a() {
        C6928a c6928a = AbstractC0131e.f508a;
        return new C0147u(this);
    }

    @Override // p445z3.AbstractC12377S
    /* renamed from: d */
    public final void mo363d(List list, C12366G c12366g) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m19616b().m19639f((C12391m) it.next());
        }
    }

    @Override // p445z3.AbstractC12377S
    /* renamed from: e */
    public final void mo364e(C12391m c12391m, boolean z8) {
        m19616b().m19638e(c12391m, z8);
        int m2303O0 = AbstractC1147p.m2303O0((Iterable) ((C9528m0) m19616b().f52310f.f40064m).getValue(), c12391m);
        int i8 = 0;
        for (Object obj : (Iterable) ((C9528m0) m19616b().f52310f.f40064m).getValue()) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C12391m c12391m2 = (C12391m) obj;
            if (i8 > m2303O0) {
                m19616b().m19635b(c12391m2);
            }
            i8 = i9;
        }
    }
}

package p095L;

import p062H0.AbstractC1383g0;
import p062H0.InterfaceC1394m;
import p062H0.InterfaceC1396n;
import p062H0.InterfaceC1402q;
import p078J.C1860h0;
import p112N.C3117N;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p295i0.AbstractC7737p;

/* renamed from: L.y */
/* loaded from: classes3.dex */
public final class C2772y extends AbstractC7737p implements InterfaceC1394m, InterfaceC1402q, InterfaceC1396n {

    /* renamed from: A */
    public C1860h0 f9803A;

    /* renamed from: B */
    public C3117N f9804B;

    /* renamed from: C */
    public final C5136g0 f9805C = AbstractC5157r.m8564S(null, C5112U.f20651r);

    /* renamed from: z */
    public C2754g f9806z;

    public C2772y(C2754g c2754g, C1860h0 c1860h0, C3117N c3117n) {
        this.f9806z = c2754g;
        this.f9803A = c1860h0;
        this.f9804B = c3117n;
    }

    @Override // p062H0.InterfaceC1402q
    /* renamed from: K */
    public final void mo876K(AbstractC1383g0 abstractC1383g0) {
        this.f9805C.setValue(abstractC1383g0);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        C2754g c2754g = this.f9806z;
        if (c2754g.f9776a != null) {
            throw new IllegalStateException("Expected textInputModifierNode to be null");
        }
        c2754g.f9776a = this;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        this.f9806z.m4939k(this);
    }
}

package p415w;

import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.InterfaceC1402q;
import p062H0.InterfaceC1415w0;
import p295i0.AbstractC7737p;

/* renamed from: w.Q */
/* loaded from: classes.dex */
public final class C11647Q extends AbstractC7737p implements InterfaceC1415w0, InterfaceC1402q {

    /* renamed from: B */
    public static final C11656a f49351B = new C11656a(3);

    /* renamed from: A */
    public AbstractC1383g0 f49352A;

    /* renamed from: z */
    public boolean f49353z;

    @Override // p062H0.InterfaceC1402q
    /* renamed from: K */
    public final void mo876K(AbstractC1383g0 abstractC1383g0) {
        C11648S m18882y0;
        this.f49352A = abstractC1383g0;
        if (this.f49353z) {
            if (!abstractC1383g0.mo2825K0().f31637y) {
                C11648S m18882y02 = m18882y0();
                if (m18882y02 != null) {
                    m18882y02.m18883y0(null);
                    return;
                }
                return;
            }
            AbstractC1383g0 abstractC1383g02 = this.f49352A;
            if (abstractC1383g02 == null || !abstractC1383g02.mo2825K0().f31637y || (m18882y0 = m18882y0()) == null) {
                return;
            }
            m18882y0.m18883y0(this.f49352A);
        }
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    @Override // p062H0.InterfaceC1415w0
    /* renamed from: q */
    public final Object mo19q() {
        return f49351B;
    }

    /* renamed from: y0 */
    public final C11648S m18882y0() {
        if (!this.f31637y) {
            return null;
        }
        InterfaceC1415w0 m3006g = AbstractC1382g.m3006g(this, C11648S.f49354A);
        if (m3006g instanceof C11648S) {
            return (C11648S) m3006g;
        }
        return null;
    }
}

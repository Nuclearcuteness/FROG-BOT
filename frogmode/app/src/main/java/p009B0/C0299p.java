package p009B0;

import android.os.Build;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p062H0.InterfaceC1394m;
import p062H0.InterfaceC1405r0;
import p062H0.InterfaceC1415w0;
import p070I0.AbstractC1652w0;
import p070I0.C1571T;
import p070I0.C1648v;
import p195W6.C5453t;
import p195W6.C5457x;
import p295i0.AbstractC7737p;

/* renamed from: B0.p */
/* loaded from: classes3.dex */
public final class C0299p extends AbstractC7737p implements InterfaceC1415w0, InterfaceC1405r0, InterfaceC1394m {

    /* renamed from: A */
    public boolean f966A;

    /* renamed from: z */
    public C0284a f967z;

    /* renamed from: A0 */
    public final void m689A0() {
        C0900B c0900b;
        InterfaceC0302s interfaceC0302s;
        if (this.f966A) {
            this.f966A = false;
            if (this.f31637y) {
                C5457x c5457x = new C5457x();
                AbstractC1382g.m3019t(this, new C0296m(c5457x, 0));
                C0299p c0299p = (C0299p) c5457x.f22113m;
                if (c0299p != null) {
                    c0299p.m690y0();
                    c0900b = C0900B.f3255a;
                } else {
                    c0900b = null;
                }
                if (c0900b != null || (interfaceC0302s = (InterfaceC0302s) AbstractC1382g.m3005f(this, AbstractC1652w0.f5739s)) == null) {
                    return;
                }
                C1648v c1648v = (C1648v) interfaceC0302s;
                InterfaceC0301r.f969a.getClass();
                C0284a c0284a = AbstractC0303t.f970a;
                if (Build.VERSION.SDK_INT >= 24) {
                    C1571T.f5527a.m3410a(c1648v.f5715a, c0284a);
                }
            }
        }
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: B */
    public final void mo629B(C0293j c0293j, EnumC0294k enumC0294k, long j8) {
        if (enumC0294k == EnumC0294k.f958n) {
            int i8 = c0293j.f956d;
            if (i8 == 4) {
                this.f966A = true;
                m691z0();
            } else if (i8 == 5) {
                m689A0();
            }
        }
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: S */
    public final /* synthetic */ boolean mo630S() {
        return false;
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: U */
    public final void mo631U() {
        mo632W();
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: W */
    public final void mo632W() {
        m689A0();
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: g0 */
    public final /* synthetic */ void mo633g0() {
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: l */
    public final void mo634l() {
        mo632W();
    }

    @Override // p062H0.InterfaceC1415w0
    /* renamed from: q */
    public final /* bridge */ /* synthetic */ Object mo19q() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        m689A0();
    }

    /* renamed from: y0 */
    public final void m690y0() {
        C5457x c5457x = new C5457x();
        AbstractC1382g.m3019t(this, new C0298o(0, c5457x));
        C0299p c0299p = (C0299p) c5457x.f22113m;
        C0284a c0284a = c0299p != null ? c0299p.f967z : this.f967z;
        InterfaceC0302s interfaceC0302s = (InterfaceC0302s) AbstractC1382g.m3005f(this, AbstractC1652w0.f5739s);
        if (interfaceC0302s != null) {
            C1648v c1648v = (C1648v) interfaceC0302s;
            if (Build.VERSION.SDK_INT >= 24) {
                C1571T.f5527a.m3410a(c1648v.f5715a, c0284a);
            }
        }
    }

    /* renamed from: z0 */
    public final void m691z0() {
        C5453t c5453t = new C5453t();
        c5453t.f22109m = true;
        AbstractC1382g.m3020u(this, new C0297n(c5453t));
        if (c5453t.f22109m) {
            m690y0();
        }
    }
}

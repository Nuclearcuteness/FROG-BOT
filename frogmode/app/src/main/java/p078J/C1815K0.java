package p078J;

import p093K6.InterfaceC2717d;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p415w.EnumC11677k0;
import p432y.InterfaceC11945D0;

/* renamed from: J.K0 */
/* loaded from: classes3.dex */
public final class C1815K0 implements InterfaceC11945D0 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC11945D0 f6508a;

    /* renamed from: b */
    public final C5083F f6509b;

    /* renamed from: c */
    public final C5083F f6510c;

    public C1815K0(InterfaceC11945D0 interfaceC11945D0, C1821N0 c1821n0) {
        this.f6508a = interfaceC11945D0;
        this.f6509b = AbstractC5157r.m8552G(new C1813J0(c1821n0, 1));
        this.f6510c = AbstractC5157r.m8552G(new C1813J0(c1821n0, 0));
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: a */
    public final boolean mo959a() {
        return ((Boolean) this.f6510c.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: b */
    public final boolean mo960b() {
        return this.f6508a.mo960b();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: c */
    public final Object mo961c(EnumC11677k0 enumC11677k0, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        return this.f6508a.mo961c(enumC11677k0, interfaceC5044e, interfaceC2717d);
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: d */
    public final boolean mo962d() {
        return ((Boolean) this.f6509b.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: e */
    public final float mo963e(float f8) {
        return this.f6508a.mo963e(f8);
    }
}

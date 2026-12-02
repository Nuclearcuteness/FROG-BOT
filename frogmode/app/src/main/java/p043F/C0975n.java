package p043F;

import java.util.Collection;
import p035E.InterfaceC0707t;
import p050F6.AbstractC1147p;
import p062H0.C1351G;

/* renamed from: F.n */
/* loaded from: classes.dex */
public final class C0975n implements InterfaceC0707t {

    /* renamed from: a */
    public final C0966e f3542a;

    /* renamed from: b */
    public final int f3543b;

    public C0975n(C0966e c0966e, int i8) {
        this.f3542a = c0966e;
        this.f3543b = i8;
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: a */
    public final int mo981a() {
        return this.f3542a.mo2052l();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    @Override // p035E.InterfaceC0707t
    /* renamed from: b */
    public final int mo982b() {
        return Math.min(r0.mo2052l() - 1, ((C0973l) AbstractC1147p.m2307S0(this.f3542a.m2051k().f3398a)).f3527a + this.f3543b);
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: c */
    public final boolean mo983c() {
        return !((Collection) this.f3542a.m2051k().f3398a).isEmpty();
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: d */
    public final void mo984d() {
        C1351G c1351g = (C1351G) this.f3542a.f3465x.getValue();
        if (c1351g != null) {
            c1351g.m2871k();
        }
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: e */
    public final int mo985e() {
        return Math.max(0, this.f3542a.f3445d - this.f3543b);
    }
}

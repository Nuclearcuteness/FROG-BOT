package p017C;

import java.util.Collection;
import p035E.InterfaceC0707t;
import p050F6.AbstractC1147p;
import p062H0.C1351G;
import p188W.C5130d0;

/* renamed from: C.g */
/* loaded from: classes.dex */
public final class C0407g implements InterfaceC0707t {

    /* renamed from: a */
    public final C0396I f1401a;

    public C0407g(C0396I c0396i) {
        this.f1401a = c0396i;
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: a */
    public final int mo981a() {
        return this.f1401a.m966h().f1490m;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    @Override // p035E.InterfaceC0707t
    /* renamed from: b */
    public final int mo982b() {
        return Math.min(mo981a() - 1, ((C0424x) AbstractC1147p.m2307S0(this.f1401a.m966h().f1487j)).f1495a);
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: c */
    public final boolean mo983c() {
        return !((Collection) this.f1401a.m966h().f1487j).isEmpty();
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: d */
    public final void mo984d() {
        C1351G c1351g = this.f1401a.f1351k;
        if (c1351g != null) {
            c1351g.m2871k();
        }
    }

    @Override // p035E.InterfaceC0707t
    /* renamed from: e */
    public final int mo985e() {
        return Math.max(0, ((C5130d0) this.f1401a.f1344d.f1003b).m8389f());
    }
}

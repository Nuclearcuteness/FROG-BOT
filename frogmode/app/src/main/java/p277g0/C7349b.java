package p277g0;

import p004A3.C0109A;
import p017C.C0409i;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5042c;

/* renamed from: g0.b */
/* loaded from: classes.dex */
public final class C7349b extends C7350c {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7349b(int i8, C7358k c7358k) {
        super(i8, c7358k, null, r2);
        InterfaceC5042c interfaceC5042c;
        synchronized (AbstractC7361n.f30185b) {
            ?? r12 = AbstractC7361n.f30191h;
            interfaceC5042c = (InterfaceC5042c) AbstractC1147p.m2322h1(r12);
            interfaceC5042c = interfaceC5042c == null ? new C0409i(1, r12) : interfaceC5042c;
        }
    }

    @Override // p277g0.C7350c
    /* renamed from: C */
    public final C7350c mo12676C(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        return (C7350c) ((AbstractC7354g) AbstractC7361n.m12716f(new C7360m(new C7348a(interfaceC5042c, interfaceC5042c2, 0), 0)));
    }

    @Override // p277g0.C7350c, p277g0.AbstractC7354g
    /* renamed from: c */
    public final void mo12678c() {
        synchronized (AbstractC7361n.f30185b) {
            int i8 = this.f30166d;
            if (i8 >= 0) {
                AbstractC7361n.m12732v(i8);
                this.f30166d = -1;
            }
        }
    }

    @Override // p277g0.C7350c, p277g0.AbstractC7354g
    /* renamed from: k */
    public final void mo12685k() {
        AbstractC7369v.m12749a();
        throw null;
    }

    @Override // p277g0.C7350c, p277g0.AbstractC7354g
    /* renamed from: l */
    public final void mo12686l() {
        AbstractC7369v.m12749a();
        throw null;
    }

    @Override // p277g0.C7350c, p277g0.AbstractC7354g
    /* renamed from: m */
    public final void mo12687m() {
        AbstractC7361n.m12711a();
    }

    @Override // p277g0.C7350c, p277g0.AbstractC7354g
    /* renamed from: t */
    public final AbstractC7354g mo12692t(InterfaceC5042c interfaceC5042c) {
        return (AbstractC7354g) AbstractC7361n.m12716f(new C7360m(new C0109A(21, interfaceC5042c), 0));
    }

    @Override // p277g0.C7350c
    /* renamed from: v */
    public final AbstractC7366s mo12693v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}

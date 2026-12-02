package p277g0;

import p186V6.InterfaceC5042c;
import p247c4.C6491A;

/* renamed from: g0.e */
/* loaded from: classes.dex */
public final class C7352e extends AbstractC7354g {

    /* renamed from: e */
    public final InterfaceC5042c f30159e;

    /* renamed from: f */
    public final AbstractC7354g f30160f;

    public C7352e(int i8, C7358k c7358k, InterfaceC5042c interfaceC5042c, AbstractC7354g abstractC7354g) {
        super(i8, c7358k);
        this.f30159e = interfaceC5042c;
        this.f30160f = abstractC7354g;
        abstractC7354g.mo12685k();
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: c */
    public final void mo12678c() {
        if (this.f30165c) {
            return;
        }
        int i8 = this.f30164b;
        AbstractC7354g abstractC7354g = this.f30160f;
        if (i8 != abstractC7354g.mo12679d()) {
            m12704a();
        }
        abstractC7354g.mo12686l();
        this.f30165c = true;
        synchronized (AbstractC7361n.f30185b) {
            int i9 = this.f30166d;
            if (i9 >= 0) {
                AbstractC7361n.m12732v(i9);
                this.f30166d = -1;
            }
        }
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: f */
    public final InterfaceC5042c mo12681f() {
        return this.f30159e;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: g */
    public final boolean mo12682g() {
        return true;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: i */
    public final InterfaceC5042c mo12684i() {
        return null;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: k */
    public final void mo12685k() {
        AbstractC7369v.m12749a();
        throw null;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: l */
    public final void mo12686l() {
        AbstractC7369v.m12749a();
        throw null;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: n */
    public final void mo12688n(InterfaceC7341A interfaceC7341A) {
        C6491A c6491a = AbstractC7361n.f30184a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: t */
    public final AbstractC7354g mo12692t(InterfaceC5042c interfaceC5042c) {
        return new C7352e(this.f30164b, this.f30163a, AbstractC7361n.m12722l(interfaceC5042c, this.f30159e, true), this.f30160f);
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: m */
    public final void mo12687m() {
    }
}

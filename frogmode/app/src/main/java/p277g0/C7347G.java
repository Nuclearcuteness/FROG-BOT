package p277g0;

import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;

/* renamed from: g0.G */
/* loaded from: classes.dex */
public final class C7347G extends AbstractC7354g {

    /* renamed from: e */
    public final AbstractC7354g f30140e;

    /* renamed from: f */
    public final boolean f30141f;

    /* renamed from: g */
    public InterfaceC5042c f30142g;

    /* renamed from: h */
    public final long f30143h;

    public C7347G(AbstractC7354g abstractC7354g, InterfaceC5042c interfaceC5042c, boolean z8) {
        super(0, C7358k.f30174q);
        InterfaceC5042c mo12681f;
        this.f30140e = abstractC7354g;
        this.f30141f = z8;
        this.f30142g = AbstractC7361n.m12722l(interfaceC5042c, (abstractC7354g == null || (mo12681f = abstractC7354g.mo12681f()) == null) ? ((C7349b) AbstractC7361n.f30192i.get()).f30148e : mo12681f, false);
        this.f30143h = AbstractC5157r.m8549D();
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: c */
    public final void mo12678c() {
        AbstractC7354g abstractC7354g;
        this.f30165c = true;
        if (!this.f30141f || (abstractC7354g = this.f30140e) == null) {
            return;
        }
        abstractC7354g.mo12678c();
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: d */
    public final int mo12679d() {
        return m12696u().mo12679d();
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: e */
    public final C7358k mo12680e() {
        return m12696u().mo12680e();
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: f */
    public final InterfaceC5042c mo12681f() {
        return this.f30142g;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: g */
    public final boolean mo12682g() {
        return m12696u().mo12682g();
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
    /* renamed from: m */
    public final void mo12687m() {
        m12696u().mo12687m();
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: n */
    public final void mo12688n(InterfaceC7341A interfaceC7341A) {
        m12696u().mo12688n(interfaceC7341A);
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: t */
    public final AbstractC7354g mo12692t(InterfaceC5042c interfaceC5042c) {
        return AbstractC7361n.m12718h(m12696u().mo12692t(null), AbstractC7361n.m12722l(interfaceC5042c, this.f30142g, true), true);
    }

    /* renamed from: u */
    public final AbstractC7354g m12696u() {
        AbstractC7354g abstractC7354g = this.f30140e;
        return abstractC7354g == null ? (AbstractC7354g) AbstractC7361n.f30192i.get() : abstractC7354g;
    }
}

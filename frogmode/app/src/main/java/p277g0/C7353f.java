package p277g0;

import p186V6.InterfaceC5042c;
import p247c4.C6491A;

/* renamed from: g0.f */
/* loaded from: classes.dex */
public final class C7353f extends AbstractC7354g {

    /* renamed from: e */
    public final InterfaceC5042c f30161e;

    /* renamed from: f */
    public int f30162f;

    public C7353f(int i8, C7358k c7358k, InterfaceC5042c interfaceC5042c) {
        super(i8, c7358k);
        this.f30161e = interfaceC5042c;
        this.f30162f = 1;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: c */
    public final void mo12678c() {
        if (this.f30165c) {
            return;
        }
        mo12686l();
        this.f30165c = true;
        synchronized (AbstractC7361n.f30185b) {
            int i8 = this.f30166d;
            if (i8 >= 0) {
                AbstractC7361n.m12732v(i8);
                this.f30166d = -1;
            }
        }
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: f */
    public final InterfaceC5042c mo12681f() {
        return this.f30161e;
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
        this.f30162f++;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: l */
    public final void mo12686l() {
        int i8 = this.f30162f - 1;
        this.f30162f = i8;
        if (i8 == 0) {
            m12704a();
        }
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
        AbstractC7361n.m12714d(this);
        return new C7352e(this.f30164b, this.f30163a, AbstractC7361n.m12722l(interfaceC5042c, this.f30161e, true), this);
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: m */
    public final void mo12687m() {
    }
}

package p407v;

import p186V6.InterfaceC5042c;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5445l;

/* renamed from: v.n0 */
/* loaded from: classes.dex */
public final class C11386n0 implements InterfaceC5113U0 {

    /* renamed from: m */
    public final C11394r0 f48314m;

    /* renamed from: n */
    public AbstractC5445l f48315n;

    /* renamed from: o */
    public AbstractC5445l f48316o;

    /* renamed from: p */
    public final /* synthetic */ C11388o0 f48317p;

    /* JADX WARN: Multi-variable type inference failed */
    public C11386n0(C11388o0 c11388o0, C11394r0 c11394r0, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        this.f48317p = c11388o0;
        this.f48314m = c11394r0;
        this.f48315n = (AbstractC5445l) interfaceC5042c;
        this.f48316o = (AbstractC5445l) interfaceC5042c2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r1v4, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r1v5, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r3v1, types: [V6.c, W6.l] */
    /* renamed from: a */
    public final void m18613a(InterfaceC11390p0 interfaceC11390p0) {
        Object mo350c = this.f48316o.mo350c(interfaceC11390p0.mo18414c());
        boolean m18631g = this.f48317p.f48322c.m18631g();
        C11394r0 c11394r0 = this.f48314m;
        if (m18631g) {
            c11394r0.m18620h(this.f48316o.mo350c(interfaceC11390p0.mo18412a()), mo350c, (InterfaceC11325B) this.f48315n.mo350c(interfaceC11390p0));
        } else {
            c11394r0.m18621i(mo350c, (InterfaceC11325B) this.f48315n.mo350c(interfaceC11390p0));
        }
    }

    @Override // p188W.InterfaceC5113U0
    public final Object getValue() {
        m18613a(this.f48317p.f48322c.m18630f());
        return this.f48314m.f48342v.getValue();
    }
}

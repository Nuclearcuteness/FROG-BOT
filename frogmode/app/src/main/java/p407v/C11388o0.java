package p407v;

import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5445l;

/* renamed from: v.o0 */
/* loaded from: classes.dex */
public final class C11388o0 {

    /* renamed from: a */
    public final C11328C0 f48320a;

    /* renamed from: b */
    public final C5136g0 f48321b = AbstractC5157r.m8564S(null, C5112U.f20651r);

    /* renamed from: c */
    public final /* synthetic */ C11400u0 f48322c;

    public C11388o0(C11400u0 c11400u0, C11328C0 c11328c0, String str) {
        this.f48322c = c11400u0;
        this.f48320a = c11328c0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final C11386n0 m18614a(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        C5136g0 c5136g0 = this.f48321b;
        C11386n0 c11386n0 = (C11386n0) c5136g0.getValue();
        C11400u0 c11400u0 = this.f48322c;
        if (c11386n0 == null) {
            Object mo350c = interfaceC5042c2.mo350c(c11400u0.f48374a.mo5284c());
            Object mo350c2 = interfaceC5042c2.mo350c(c11400u0.f48374a.mo5284c());
            C11328C0 c11328c0 = this.f48320a;
            AbstractC11393r abstractC11393r = (AbstractC11393r) c11328c0.f48066a.mo350c(mo350c2);
            abstractC11393r.mo18611d();
            C11394r0 c11394r0 = new C11394r0(c11400u0, mo350c, abstractC11393r, c11328c0);
            c11386n0 = new C11386n0(this, c11394r0, interfaceC5042c, interfaceC5042c2);
            c5136g0.setValue(c11386n0);
            c11400u0.f48382i.add(c11394r0);
        }
        c11386n0.f48316o = (AbstractC5445l) interfaceC5042c2;
        c11386n0.f48315n = (AbstractC5445l) interfaceC5042c;
        c11386n0.m18613a(c11400u0.m18630f());
        return c11386n0;
    }
}

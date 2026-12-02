package p053G0;

import p213Y6.AbstractC5779a;

/* renamed from: G0.a */
/* loaded from: classes.dex */
public final class C1176a extends AbstractC5779a {

    /* renamed from: g */
    public InterfaceC1181f f4008g;

    @Override // p213Y6.AbstractC5779a
    /* renamed from: P */
    public final void mo2388P(C1183h c1183h, Object obj) {
        throw new IllegalStateException("Set is not allowed on a backwards compat provider");
    }

    @Override // p213Y6.AbstractC5779a
    /* renamed from: m */
    public final boolean mo2389m(C1183h c1183h) {
        return c1183h == this.f4008g.getKey();
    }

    @Override // p213Y6.AbstractC5779a
    /* renamed from: t */
    public final Object mo2390t(C1183h c1183h) {
        if (c1183h == this.f4008g.getKey()) {
            return this.f4008g.getValue();
        }
        AbstractC5779a.m9577U("Check failed.");
        throw null;
    }
}

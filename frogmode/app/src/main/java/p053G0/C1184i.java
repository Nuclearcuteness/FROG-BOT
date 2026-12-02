package p053G0;

import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p213Y6.AbstractC5779a;

/* renamed from: G0.i */
/* loaded from: classes3.dex */
public final class C1184i extends AbstractC5779a {

    /* renamed from: g */
    public final C1183h f4017g;

    /* renamed from: h */
    public final C5136g0 f4018h = AbstractC5157r.m8564S(null, C5112U.f20651r);

    public C1184i(C1183h c1183h) {
        this.f4017g = c1183h;
    }

    @Override // p213Y6.AbstractC5779a
    /* renamed from: P */
    public final void mo2388P(C1183h c1183h, Object obj) {
        if (c1183h == this.f4017g) {
            this.f4018h.setValue(obj);
        } else {
            AbstractC5779a.m9577U("Check failed.");
            throw null;
        }
    }

    @Override // p213Y6.AbstractC5779a
    /* renamed from: m */
    public final boolean mo2389m(C1183h c1183h) {
        return c1183h == this.f4017g;
    }

    @Override // p213Y6.AbstractC5779a
    /* renamed from: t */
    public final Object mo2390t(C1183h c1183h) {
        if (!(c1183h == this.f4017g)) {
            AbstractC5779a.m9577U("Check failed.");
            throw null;
        }
        Object value = this.f4018h.getValue();
        if (value == null) {
            return null;
        }
        return value;
    }
}

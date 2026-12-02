package p399u;

import p044F0.InterfaceC1004Q;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p295i0.InterfaceC7738q;

/* renamed from: u.k */
/* loaded from: classes.dex */
public final class C11188k implements InterfaceC1004Q {

    /* renamed from: m */
    public final C5136g0 f47580m;

    public C11188k(boolean z8) {
        this.f47580m = AbstractC5157r.m8564S(Boolean.valueOf(z8), C5112U.f20651r);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7738q mo483j(InterfaceC7738q interfaceC7738q) {
        return AbstractC5147m.m8434e(this, interfaceC7738q);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: l */
    public final boolean mo485l(InterfaceC5042c interfaceC5042c) {
        return ((Boolean) interfaceC5042c.mo350c(this)).booleanValue();
    }

    @Override // p044F0.InterfaceC1004Q
    /* renamed from: c */
    public final Object mo2106c() {
        return this;
    }
}

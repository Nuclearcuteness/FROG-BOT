package p008B;

import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1044u;
import p050F6.C1119A;
import p053G0.C1183h;
import p053G0.InterfaceC1178c;
import p053G0.InterfaceC1181f;
import p053G0.InterfaceC1182g;
import p062H0.AbstractC1364U;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7738q;

/* renamed from: B.d0 */
/* loaded from: classes.dex */
public final class C0225d0 implements InterfaceC1044u, InterfaceC1178c, InterfaceC1181f {

    /* renamed from: m */
    public final InterfaceC0192F0 f782m;

    /* renamed from: n */
    public final C5136g0 f783n;

    /* renamed from: o */
    public final C5136g0 f784o;

    public C0225d0(InterfaceC0192F0 interfaceC0192F0) {
        this.f782m = interfaceC0192F0;
        C5112U c5112u = C5112U.f20651r;
        this.f783n = AbstractC5157r.m8564S(interfaceC0192F0, c5112u);
        this.f784o = AbstractC5157r.m8564S(interfaceC0192F0, c5112u);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: a */
    public final /* synthetic */ int mo559a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m398j(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: e */
    public final /* synthetic */ int mo560e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m389a(this, abstractC1364U, interfaceC0996I, i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0225d0) {
            return AbstractC5444k.m9023c(((C0225d0) obj).f782m, this.f782m);
        }
        return false;
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: f */
    public final /* synthetic */ int mo561f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m395g(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: g */
    public final InterfaceC0998K mo562g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        C5136g0 c5136g0 = this.f783n;
        int mo480c = ((InterfaceC0192F0) c5136g0.getValue()).mo480c(interfaceC0999L, interfaceC0999L.getLayoutDirection());
        int mo478a = ((InterfaceC0192F0) c5136g0.getValue()).mo478a(interfaceC0999L);
        int mo481d = ((InterfaceC0192F0) c5136g0.getValue()).mo481d(interfaceC0999L, interfaceC0999L.getLayoutDirection()) + mo480c;
        int mo479b = ((InterfaceC0192F0) c5136g0.getValue()).mo479b(interfaceC0999L) + mo478a;
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6462h0(-mo481d, j8, -mo479b));
        return interfaceC0999L.mo1534l0(AbstractC3489c.m6433M(mo2100d.f3638m + mo481d, j8), AbstractC3489c.m6432L(mo2100d.f3639n + mo479b, j8), C1119A.f3913m, new C0223c0(mo2100d, mo480c, mo478a));
    }

    @Override // p053G0.InterfaceC1181f
    public final C1183h getKey() {
        return AbstractC0200J0.f696a;
    }

    @Override // p053G0.InterfaceC1181f
    public final Object getValue() {
        return (InterfaceC0192F0) this.f784o.getValue();
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: h */
    public final /* synthetic */ int mo563h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m392d(this, abstractC1364U, interfaceC0996I, i8);
    }

    public final int hashCode() {
        return this.f782m.hashCode();
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7738q mo483j(InterfaceC7738q interfaceC7738q) {
        return AbstractC5147m.m8434e(this, interfaceC7738q);
    }

    @Override // p053G0.InterfaceC1178c
    /* renamed from: k */
    public final void mo484k(InterfaceC1182g interfaceC1182g) {
        InterfaceC0192F0 interfaceC0192F0 = (InterfaceC0192F0) interfaceC1182g.mo880m(AbstractC0200J0.f696a);
        InterfaceC0192F0 interfaceC0192F02 = this.f782m;
        this.f783n.setValue(new C0191F(interfaceC0192F02, interfaceC0192F0));
        this.f784o.setValue(new C0184B0(interfaceC0192F0, interfaceC0192F02));
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: l */
    public final boolean mo485l(InterfaceC5042c interfaceC5042c) {
        return ((Boolean) interfaceC5042c.mo350c(this)).booleanValue();
    }
}

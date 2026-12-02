package p290h4;

import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1044u;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p210Y3.C5755l;
import p244c1.C6446a;
import p281g4.C7491h;
import p295i0.InterfaceC7738q;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;
import p389s4.InterfaceC10887i;

/* renamed from: h4.u */
/* loaded from: classes.dex */
public final class C7590u implements InterfaceC10887i, InterfaceC1044u {

    /* renamed from: m */
    public final C9528m0 f31334m = AbstractC9502Z.m15748b(new C6446a(AbstractC7569D.f31269a));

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

    @Override // p044F0.InterfaceC1044u
    /* renamed from: f */
    public final /* synthetic */ int mo561f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m395g(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: g */
    public final InterfaceC0998K mo562g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        C6446a c6446a = new C6446a(j8);
        C9528m0 c9528m0 = this.f31334m;
        c9528m0.getClass();
        c9528m0.m15773k(null, c6446a);
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C7587r(mo2100d, 0));
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: h */
    public final /* synthetic */ int mo563h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m392d(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p389s4.InterfaceC10887i
    /* renamed from: i */
    public final Object mo8661i(C7491h c7491h) {
        return AbstractC9502Z.m15756j(new C5755l(1, this.f31334m), c7491h);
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
}

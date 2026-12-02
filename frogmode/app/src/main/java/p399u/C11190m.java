package p399u;

import p008B.C0208P;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1044u;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p244c1.C6457l;
import p295i0.InterfaceC7738q;
import p329l5.C9631E6;
import p407v.C11388o0;

/* renamed from: u.m */
/* loaded from: classes3.dex */
public final class C11190m implements InterfaceC1044u {

    /* renamed from: m */
    public final C11388o0 f47584m;

    /* renamed from: n */
    public final InterfaceC5122Z f47585n;

    /* renamed from: o */
    public final /* synthetic */ C11191n f47586o;

    public C11190m(C11191n c11191n, C11388o0 c11388o0, InterfaceC5122Z interfaceC5122Z) {
        this.f47586o = c11191n;
        this.f47584m = c11388o0;
        this.f47585n = interfaceC5122Z;
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: a */
    public final int mo559a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC0996I.mo2097O(i8);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: e */
    public final int mo560e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC0996I.mo2101e(i8);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: f */
    public final int mo561f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC0996I.mo2099W(i8);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: g */
    public final InterfaceC0998K mo562g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
        C11191n c11191n = this.f47586o;
        long m6332g = interfaceC0999L.mo1535t() ? AbstractC3487a.m6332g(mo2100d.f3638m, mo2100d.f3639n) : ((C6457l) this.f47584m.m18614a(new C9631E6(c11191n, 21, this), new C0208P(25, c11191n)).getValue()).f25998a;
        return interfaceC0999L.mo1534l0((int) (m6332g >> 32), (int) (4294967295L & m6332g), C1119A.f3913m, new C11189l(c11191n, mo2100d, m6332g));
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: h */
    public final int mo563h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return interfaceC0996I.mo2098U(i8);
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

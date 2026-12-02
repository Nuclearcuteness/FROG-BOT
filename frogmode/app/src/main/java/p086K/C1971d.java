package p086K;

import androidx.compose.foundation.text.handwriting.AbstractC6088a;
import p005A4.AbstractC0165m;
import p009B0.AbstractC0276G;
import p009B0.C0283N;
import p009B0.C0293j;
import p009B0.EnumC0294k;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.AbstractC1398o;
import p062H0.InterfaceC1405r0;
import p062H0.InterfaceC1418y;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p342n0.EnumC10262u;
import p342n0.InterfaceC10244c;

/* renamed from: K.d */
/* loaded from: classes3.dex */
public final class C1971d extends AbstractC1398o implements InterfaceC1418y, InterfaceC1405r0, InterfaceC10244c {

    /* renamed from: B */
    public InterfaceC5040a f7118B;

    /* renamed from: C */
    public boolean f7119C;

    /* renamed from: D */
    public final C0283N f7120D;

    public C1971d(InterfaceC5040a interfaceC5040a) {
        this.f7118B = interfaceC5040a;
        C1969b c1969b = new C1969b(this, null);
        C0293j c0293j = AbstractC0276G.f900a;
        C0283N c0283n = new C0283N(null, null, null, c1969b);
        m3093y0(c0283n);
        this.f7120D = c0283n;
    }

    @Override // p342n0.InterfaceC10244c
    /* renamed from: A */
    public final void mo2992A(EnumC10262u enumC10262u) {
        this.f7119C = enumC10262u.m16368b();
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: B */
    public final void mo629B(C0293j c0293j, EnumC0294k enumC0294k, long j8) {
        this.f7120D.mo629B(c0293j, enumC0294k, j8);
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: S */
    public final boolean mo630S() {
        return true;
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: U */
    public final void mo631U() {
        mo632W();
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: W */
    public final void mo632W() {
        this.f7120D.mo632W();
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final /* synthetic */ int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m400l(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final /* synthetic */ int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m391c(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final /* synthetic */ int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m397i(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        int mo611N = interfaceC0999L.mo611N(AbstractC6088a.f24459a);
        int mo611N2 = interfaceC0999L.mo611N(AbstractC6088a.f24460b);
        int i8 = mo611N2 * 2;
        int i9 = mo611N * 2;
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6462h0(i8, j8, i9));
        int i10 = mo2100d.f3639n - i9;
        return interfaceC0999L.mo1534l0(mo2100d.f3638m - i8, i10, C1119A.f3913m, new C1970c(mo2100d, mo611N2, mo611N, 0));
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: g0 */
    public final /* synthetic */ void mo633g0() {
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final /* synthetic */ int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m394f(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1405r0
    /* renamed from: l */
    public final void mo634l() {
        mo632W();
    }
}

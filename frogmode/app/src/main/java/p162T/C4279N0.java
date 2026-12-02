package p162T;

import p005A4.AbstractC0165m;
import p008B.C0223c0;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.AbstractC1382g;
import p062H0.InterfaceC1394m;
import p062H0.InterfaceC1418y;
import p244c1.C6450e;
import p295i0.AbstractC7737p;

/* renamed from: T.N0 */
/* loaded from: classes.dex */
public final class C4279N0 extends AbstractC7737p implements InterfaceC1394m, InterfaceC1418y {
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
        float f8 = ((C6450e) AbstractC1382g.m3005f(this, AbstractC4244G0.f15954a)).f25985m;
        float f9 = 0;
        if (f8 < f9) {
            f8 = f9;
        }
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
        boolean z8 = this.f31637y && !Float.isNaN(f8) && Float.compare(f8, f9) > 0;
        int mo611N = Float.isNaN(f8) ? 0 : interfaceC0999L.mo611N(f8);
        int max = z8 ? Math.max(mo2100d.f3638m, mo611N) : mo2100d.f3638m;
        int max2 = z8 ? Math.max(mo2100d.f3639n, mo611N) : mo2100d.f3639n;
        return interfaceC0999L.mo1534l0(max, max2, C1119A.f3913m, new C0223c0(max, mo2100d, max2));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final /* synthetic */ int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m394f(this, abstractC1364U, interfaceC0996I, i8);
    }
}

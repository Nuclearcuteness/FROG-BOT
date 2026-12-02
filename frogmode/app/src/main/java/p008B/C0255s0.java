package p008B;

import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p129P.AbstractC3489c;
import p295i0.AbstractC7737p;

/* renamed from: B.s0 */
/* loaded from: classes.dex */
public final class C0255s0 extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: z */
    public InterfaceC0251q0 f851z;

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
        float f8 = 0;
        if (Float.compare(this.f851z.mo567d(interfaceC0999L.getLayoutDirection()), f8) < 0 || Float.compare(this.f851z.mo566c(), f8) < 0 || Float.compare(this.f851z.mo565b(interfaceC0999L.getLayoutDirection()), f8) < 0 || Float.compare(this.f851z.mo564a(), f8) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int mo611N = interfaceC0999L.mo611N(this.f851z.mo565b(interfaceC0999L.getLayoutDirection())) + interfaceC0999L.mo611N(this.f851z.mo567d(interfaceC0999L.getLayoutDirection()));
        int mo611N2 = interfaceC0999L.mo611N(this.f851z.mo564a()) + interfaceC0999L.mo611N(this.f851z.mo566c());
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6462h0(-mo611N, j8, -mo611N2));
        return interfaceC0999L.mo1534l0(AbstractC3489c.m6433M(mo2100d.f3638m + mo611N, j8), AbstractC3489c.m6432L(mo2100d.f3639n + mo611N2, j8), C1119A.f3913m, new C0247o0(mo2100d, interfaceC0999L, this));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final /* synthetic */ int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m394f(this, abstractC1364U, interfaceC0996I, i8);
    }
}

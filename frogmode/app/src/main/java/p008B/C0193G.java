package p008B;

import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p244c1.C6446a;
import p295i0.AbstractC7737p;

/* renamed from: B.G */
/* loaded from: classes.dex */
public final class C0193G extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: A */
    public float f662A;

    /* renamed from: z */
    public int f663z;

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
        int m11063j;
        int m11061h;
        int m11060g;
        int i8;
        if (!C6446a.m11057d(j8) || this.f663z == 1) {
            m11063j = C6446a.m11063j(j8);
            m11061h = C6446a.m11061h(j8);
        } else {
            m11063j = AbstractC3487a.m6301E(Math.round(C6446a.m11061h(j8) * this.f662A), C6446a.m11063j(j8), C6446a.m11061h(j8));
            m11061h = m11063j;
        }
        if (!C6446a.m11056c(j8) || this.f663z == 2) {
            int m11062i = C6446a.m11062i(j8);
            m11060g = C6446a.m11060g(j8);
            i8 = m11062i;
        } else {
            i8 = AbstractC3487a.m6301E(Math.round(C6446a.m11060g(j8) * this.f662A), C6446a.m11062i(j8), C6446a.m11060g(j8));
            m11060g = i8;
        }
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6449b(m11063j, m11061h, i8, m11060g));
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0242m(mo2100d, 1));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final /* synthetic */ int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m394f(this, abstractC1364U, interfaceC0996I, i8);
    }
}

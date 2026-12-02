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
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p244c1.C6446a;
import p295i0.AbstractC7737p;

/* renamed from: B.L0 */
/* loaded from: classes3.dex */
public final class C0204L0 extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: A */
    public boolean f706A;

    /* renamed from: B */
    public AbstractC5445l f707B;

    /* renamed from: z */
    public int f708z;

    /* JADX WARN: Multi-variable type inference failed */
    public C0204L0(int i8, InterfaceC5044e interfaceC5044e, boolean z8) {
        this.f708z = i8;
        this.f706A = z8;
        this.f707B = (AbstractC5445l) interfaceC5044e;
    }

    /* renamed from: A0 */
    public final void m526A0(boolean z8) {
        this.f706A = z8;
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
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6449b(this.f708z != 1 ? 0 : C6446a.m11063j(j8), (this.f708z == 1 || !this.f706A) ? C6446a.m11061h(j8) : Integer.MAX_VALUE, this.f708z == 2 ? C6446a.m11062i(j8) : 0, (this.f708z == 2 || !this.f706A) ? C6446a.m11060g(j8) : Integer.MAX_VALUE));
        int m6301E = AbstractC3487a.m6301E(mo2100d.f3638m, C6446a.m11063j(j8), C6446a.m11061h(j8));
        int m6301E2 = AbstractC3487a.m6301E(mo2100d.f3639n, C6446a.m11062i(j8), C6446a.m11060g(j8));
        return interfaceC0999L.mo1534l0(m6301E, m6301E2, C1119A.f3913m, new C0202K0(this, m6301E, mo2100d, m6301E2, interfaceC0999L));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final /* synthetic */ int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m394f(this, abstractC1364U, interfaceC0996I, i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y0 */
    public final void m527y0(InterfaceC5044e interfaceC5044e) {
        this.f707B = (AbstractC5445l) interfaceC5044e;
    }

    /* renamed from: z0 */
    public final void m528z0(int i8) {
        this.f708z = i8;
    }
}

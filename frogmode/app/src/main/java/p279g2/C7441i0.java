package p279g2;

import p003A2.AbstractC0057a;
import p003A2.C0039H;
import p003A2.InterfaceC0037F;
import p003A2.InterfaceC0040I;
import p037E2.C0723e;
import p172U1.AbstractC4706p0;
import p189W0.C5179E;

/* renamed from: g2.i0 */
/* loaded from: classes3.dex */
public final class C7441i0 implements InterfaceC0040I {

    /* renamed from: m */
    public final C5179E f30640m = new C5179E(8, this);

    /* renamed from: n */
    public final C0723e f30641n = new C0723e();

    /* renamed from: o */
    public boolean f30642o;

    /* renamed from: p */
    public final /* synthetic */ C7443j0 f30643p;

    public C7441i0(C7443j0 c7443j0) {
        this.f30643p = c7443j0;
    }

    @Override // p003A2.InterfaceC0040I
    /* renamed from: a */
    public final void mo86a(AbstractC0057a abstractC0057a, AbstractC4706p0 abstractC4706p0) {
        C7443j0 c7443j0 = this.f30643p;
        c7443j0.f30649p = abstractC4706p0;
        if (this.f30642o) {
            return;
        }
        this.f30642o = true;
        InterfaceC0037F mo51c = abstractC0057a.mo51c(new C0039H(abstractC4706p0.mo39l(0)), this.f30641n, 0L);
        c7443j0.f30648o = mo51c;
        mo51c.mo70d(this.f30640m, 0L);
    }
}

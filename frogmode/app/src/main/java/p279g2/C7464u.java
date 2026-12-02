package p279g2;

import p172U1.C4678b0;
import p172U1.C4707q;
import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5634q;
import p199X1.InterfaceC5635r;

/* renamed from: g2.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7464u implements InterfaceC5635r, InterfaceC5634q {

    /* renamed from: m */
    public final /* synthetic */ int f30759m;

    /* renamed from: n */
    public final /* synthetic */ C7402D f30760n;

    public /* synthetic */ C7464u(C7402D c7402d, int i8) {
        this.f30759m = i8;
        this.f30760n = c7402d;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f30759m) {
            case 3:
                interfaceC4680c0.mo6202Q(this.f30760n.f30359c0);
                break;
            default:
                interfaceC4680c0.mo6225y(this.f30760n.f30361e0);
                break;
        }
    }

    @Override // p199X1.InterfaceC5635r
    /* renamed from: l */
    public void mo321l(Object obj, C4707q c4707q) {
        C7402D c7402d = this.f30760n;
        c7402d.getClass();
        ((InterfaceC4680c0) obj).mo6204S(c7402d.f30379s, new C4678b0(c4707q));
    }
}

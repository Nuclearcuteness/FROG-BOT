package p164T1;

import p172U1.C4678b0;
import p172U1.C4707q;
import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5634q;
import p199X1.InterfaceC5635r;

/* renamed from: T1.a */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4471a implements InterfaceC5635r, InterfaceC5634q {

    /* renamed from: m */
    public final /* synthetic */ int f17292m;

    /* renamed from: n */
    public final /* synthetic */ C4481k f17293n;

    public /* synthetic */ C4471a(C4481k c4481k, int i8) {
        this.f17292m = i8;
        this.f17293n = c4481k;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f17292m) {
            case 1:
                interfaceC4680c0.mo6219r(this.f17293n.f17336S);
                break;
            case 2:
                interfaceC4680c0.mo6222u(1, this.f17293n.mo5676O0());
                break;
            case 3:
                interfaceC4680c0.mo6192D(this.f17293n.f17327J);
                break;
            case 4:
                interfaceC4680c0.mo6219r(this.f17293n.f17336S);
                break;
            case 5:
                interfaceC4680c0.mo6202Q(this.f17293n.f17328K);
                break;
            case 6:
                interfaceC4680c0.mo6225y(this.f17293n.f17337T);
                break;
            default:
                interfaceC4680c0.mo6222u(3, this.f17293n.mo5676O0());
                break;
        }
    }

    @Override // p199X1.InterfaceC5635r
    /* renamed from: l */
    public void mo321l(Object obj, C4707q c4707q) {
        C4481k c4481k = this.f17293n;
        c4481k.getClass();
        ((InterfaceC4680c0) obj).mo6204S(c4481k, new C4678b0(c4707q));
    }
}

package p288h2;

import p172U1.C4672X;
import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5634q;

/* renamed from: h2.e */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7544e implements InterfaceC5634q {

    /* renamed from: m */
    public final /* synthetic */ int f31045m;

    /* renamed from: n */
    public final /* synthetic */ C4672X f31046n;

    public /* synthetic */ C7544e(int i8, C4672X c4672x) {
        this.f31045m = i8;
        this.f31046n = c4672x;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public final void mo87c(Object obj) {
        switch (this.f31045m) {
            case 0:
                ((InterfaceC7542c) obj).mo6051n(this.f31046n);
                break;
            case 1:
                ((InterfaceC4680c0) obj).mo6205T(this.f31046n);
                break;
            case 2:
                ((InterfaceC4680c0) obj).mo6215n(this.f31046n);
                break;
            case 3:
                ((InterfaceC4680c0) obj).mo6205T(this.f31046n);
                break;
            default:
                ((InterfaceC4680c0) obj).mo6215n(this.f31046n);
                break;
        }
    }

    public /* synthetic */ C7544e(C7540a c7540a, C4672X c4672x) {
        this.f31045m = 0;
        this.f31046n = c4672x;
    }
}

package p279g2;

import p172U1.C4665P;
import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p396t3.C11100o1;

/* renamed from: g2.t */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7462t implements InterfaceC5634q, InterfaceC5627j {

    /* renamed from: m */
    public final /* synthetic */ int f30757m;

    /* renamed from: n */
    public final /* synthetic */ C4665P f30758n;

    public /* synthetic */ C7462t(C4665P c4665p, int i8) {
        this.f30757m = i8;
        this.f30758n = c4665p;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        ((C11100o1) obj).mo5737t0(this.f30758n);
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f30757m) {
            case 0:
                interfaceC4680c0.mo6219r(this.f30758n);
                break;
            default:
                interfaceC4680c0.mo6225y(this.f30758n);
                break;
        }
    }
}

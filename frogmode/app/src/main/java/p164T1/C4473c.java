package p164T1;

import p172U1.C4682d0;
import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5634q;

/* renamed from: T1.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4473c implements InterfaceC5634q {

    /* renamed from: m */
    public final /* synthetic */ int f17296m;

    /* renamed from: n */
    public final /* synthetic */ C4682d0 f17297n;

    /* renamed from: o */
    public final /* synthetic */ C4682d0 f17298o;

    public /* synthetic */ C4473c(int i8, C4682d0 c4682d0, C4682d0 c4682d02) {
        this.f17296m = i8;
        this.f17297n = c4682d0;
        this.f17298o = c4682d02;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public final void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f17296m) {
            case 0:
                interfaceC4680c0.mo6221t(0);
                interfaceC4680c0.mo6191C(0, this.f17297n, this.f17298o);
                break;
            case 1:
                interfaceC4680c0.mo6221t(4);
                interfaceC4680c0.mo6191C(4, this.f17297n, this.f17298o);
                break;
            default:
                interfaceC4680c0.mo6221t(1);
                interfaceC4680c0.mo6191C(1, this.f17297n, this.f17298o);
                break;
        }
    }
}

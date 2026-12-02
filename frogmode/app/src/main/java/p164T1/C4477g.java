package p164T1;

import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p396t3.C11100o1;

/* renamed from: T1.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4477g implements InterfaceC5634q, InterfaceC5627j {

    /* renamed from: m */
    public final /* synthetic */ int f17305m;

    /* renamed from: n */
    public final /* synthetic */ boolean f17306n;

    /* renamed from: o */
    public final /* synthetic */ int f17307o;

    public /* synthetic */ C4477g(int i8, int i9, boolean z8) {
        this.f17305m = i9;
        this.f17306n = z8;
        this.f17307o = i8;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        ((C11100o1) obj).mo5701b0(this.f17307o, this.f17306n);
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f17305m) {
            case 0:
                interfaceC4680c0.mo6194G(this.f17307o, this.f17306n);
                break;
            case 1:
                interfaceC4680c0.mo6195H(this.f17307o, this.f17306n);
                break;
            default:
                interfaceC4680c0.mo6206U(this.f17307o, this.f17306n);
                break;
        }
    }

    public /* synthetic */ C4477g(int i8, boolean z8) {
        this.f17305m = 2;
        this.f17307o = i8;
        this.f17306n = z8;
    }
}

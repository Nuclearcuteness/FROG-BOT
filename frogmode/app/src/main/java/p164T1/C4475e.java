package p164T1;

import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p396t3.C11100o1;

/* renamed from: T1.e */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4475e implements InterfaceC5634q, InterfaceC5627j {

    /* renamed from: m */
    public final /* synthetic */ int f17301m;

    /* renamed from: n */
    public final /* synthetic */ float f17302n;

    public /* synthetic */ C4475e(int i8, float f8) {
        this.f17301m = i8;
        this.f17302n = f8;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        C11100o1 c11100o1 = (C11100o1) obj;
        switch (this.f17301m) {
            case 3:
                c11100o1.mo5706e(this.f17302n);
                break;
            default:
                c11100o1.mo5662H0(this.f17302n);
                break;
        }
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f17301m) {
            case 0:
                interfaceC4680c0.mo6196I(this.f17302n);
                break;
            case 1:
                interfaceC4680c0.mo6196I(this.f17302n);
                break;
            default:
                interfaceC4680c0.mo6196I(this.f17302n);
                break;
        }
    }
}

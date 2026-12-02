package p279g2;

import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p396t3.C11100o1;

/* renamed from: g2.w */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7468w implements InterfaceC5634q, InterfaceC5627j {

    /* renamed from: m */
    public final /* synthetic */ int f30763m;

    /* renamed from: n */
    public final /* synthetic */ int f30764n;

    /* renamed from: o */
    public final /* synthetic */ int f30765o;

    public /* synthetic */ C7468w(int i8, int i9, int i10) {
        this.f30763m = i10;
        this.f30764n = i8;
        this.f30765o = i9;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        C11100o1 c11100o1 = (C11100o1) obj;
        switch (this.f30763m) {
            case 2:
                c11100o1.mo5707e0(this.f30764n, this.f30765o);
                break;
            default:
                c11100o1.mo5719k0(this.f30764n, this.f30765o);
                break;
        }
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f30763m) {
            case 0:
                interfaceC4680c0.mo6201P(this.f30764n, this.f30765o);
                break;
            default:
                interfaceC4680c0.mo6201P(this.f30764n, this.f30765o);
                break;
        }
    }
}

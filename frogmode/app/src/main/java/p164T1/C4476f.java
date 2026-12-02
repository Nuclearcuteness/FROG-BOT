package p164T1;

import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p292h6.InterfaceC7618d;
import p396t3.C11100o1;

/* renamed from: T1.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4476f implements InterfaceC5634q, InterfaceC7618d, InterfaceC5627j {

    /* renamed from: m */
    public final /* synthetic */ int f17303m;

    /* renamed from: n */
    public final /* synthetic */ int f17304n;

    public /* synthetic */ C4476f(int i8, int i9) {
        this.f17303m = i9;
        this.f17304n = i8;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        C11100o1 c11100o1 = (C11100o1) obj;
        switch (this.f17303m) {
            case 6:
                c11100o1.mo5661H(this.f17304n);
                break;
            case 7:
                c11100o1.mo5711g0(this.f17304n);
                break;
            case 8:
                c11100o1.mo5714i(this.f17304n);
                break;
            default:
                c11100o1.mo5650B0(this.f17304n);
                break;
        }
    }

    @Override // p292h6.InterfaceC7618d
    public Object apply(Object obj) {
        return Integer.valueOf(this.f17304n);
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f17303m) {
            case 0:
                interfaceC4680c0.mo6212k(this.f17304n);
                break;
            case 1:
                interfaceC4680c0.mo6197K(this.f17304n);
                break;
            case 2:
                interfaceC4680c0.mo6214m(this.f17304n);
                break;
            case 3:
                interfaceC4680c0.mo6212k(this.f17304n);
                break;
            default:
                interfaceC4680c0.mo6212k(this.f17304n);
                break;
        }
    }
}

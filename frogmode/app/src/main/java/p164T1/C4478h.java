package p164T1;

import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p396t3.C11100o1;

/* renamed from: T1.h */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4478h implements InterfaceC5634q, InterfaceC5627j {

    /* renamed from: m */
    public final /* synthetic */ int f17308m;

    /* renamed from: n */
    public final /* synthetic */ boolean f17309n;

    public /* synthetic */ C4478h(int i8, boolean z8) {
        this.f17308m = i8;
        this.f17309n = z8;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        C11100o1 c11100o1 = (C11100o1) obj;
        switch (this.f17308m) {
            case 4:
                c11100o1.mo5728p(this.f17309n);
                break;
            case 5:
                c11100o1.mo5709f0(this.f17309n);
                break;
            default:
                c11100o1.mo5657F(this.f17309n);
                break;
        }
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f17308m) {
            case 0:
                interfaceC4680c0.mo6207V(this.f17309n);
                break;
            case 1:
                interfaceC4680c0.mo6199N(this.f17309n);
                break;
            case 2:
                interfaceC4680c0.mo6213l(this.f17309n);
                break;
            default:
                interfaceC4680c0.mo6199N(this.f17309n);
                break;
        }
    }
}

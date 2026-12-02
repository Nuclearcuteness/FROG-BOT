package p003A2;

import p199X1.InterfaceC5627j;

/* renamed from: A2.K */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0042K implements InterfaceC5627j {

    /* renamed from: m */
    public final /* synthetic */ int f86m;

    /* renamed from: n */
    public final /* synthetic */ C0047P f87n;

    /* renamed from: o */
    public final /* synthetic */ C0105y f88o;

    /* renamed from: p */
    public final /* synthetic */ C0034D f89p;

    public /* synthetic */ C0042K(C0047P c0047p, C0105y c0105y, C0034D c0034d, int i8) {
        this.f86m = i8;
        this.f87n = c0047p;
        this.f88o = c0105y;
        this.f89p = c0034d;
    }

    @Override // p199X1.InterfaceC5627j
    public final void accept(Object obj) {
        InterfaceC0048Q interfaceC0048Q = (InterfaceC0048Q) obj;
        switch (this.f86m) {
            case 0:
                C0047P c0047p = this.f87n;
                interfaceC0048Q.mo133i(c0047p.f105n, (C0039H) c0047p.f106o, this.f88o, this.f89p);
                break;
            default:
                C0047P c0047p2 = this.f87n;
                interfaceC0048Q.mo132h(c0047p2.f105n, (C0039H) c0047p2.f106o, this.f88o, this.f89p);
                break;
        }
    }
}

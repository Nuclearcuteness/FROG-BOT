package p396t3;

import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5634q;

/* renamed from: t3.D */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11011D implements InterfaceC11037Q, InterfaceC5634q {

    /* renamed from: m */
    public final /* synthetic */ int f46822m;

    /* renamed from: n */
    public final /* synthetic */ C11046V f46823n;

    /* renamed from: o */
    public final /* synthetic */ boolean f46824o;

    public /* synthetic */ C11011D(C11046V c11046v, boolean z8, int i8) {
        this.f46822m = i8;
        this.f46823n = c11046v;
        this.f46824o = z8;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f46822m) {
            case 1:
                interfaceC4680c0.mo6206U(this.f46823n.f46960p.f47222r, this.f46824o);
                break;
            default:
                interfaceC4680c0.mo6206U(this.f46823n.f46960p.f47222r, this.f46824o);
                break;
        }
    }

    @Override // p396t3.InterfaceC11037Q
    /* renamed from: g */
    public void mo320g(InterfaceC11095n interfaceC11095n, int i8) {
        switch (this.f46822m) {
            case 0:
                interfaceC11095n.mo18235I0(this.f46823n.f46947c, i8, this.f46824o);
                break;
            case 1:
            default:
                interfaceC11095n.mo18277v0(this.f46823n.f46947c, i8, this.f46824o);
                break;
            case 2:
                interfaceC11095n.mo18242Q0(this.f46823n.f46947c, i8, this.f46824o);
                break;
        }
    }
}

package p396t3;

import org.chromium.net.UrlRequest;
import p172U1.C4678b0;
import p172U1.C4707q;
import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5634q;
import p199X1.InterfaceC5635r;
import p442z0.AbstractC12295c;

/* renamed from: t3.y */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11128y implements InterfaceC11037Q, InterfaceC5635r, InterfaceC5634q {

    /* renamed from: m */
    public final /* synthetic */ int f47376m;

    /* renamed from: n */
    public final /* synthetic */ C11046V f47377n;

    public /* synthetic */ C11128y(C11046V c11046v, int i8) {
        this.f47376m = i8;
        this.f47377n = c11046v;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        switch (this.f47376m) {
            case 18:
                interfaceC4680c0.mo6202Q(this.f47377n.f46969y);
                break;
            default:
                interfaceC4680c0.mo6202Q(this.f47377n.f46969y);
                break;
        }
    }

    @Override // p396t3.InterfaceC11037Q
    /* renamed from: g */
    public void mo320g(InterfaceC11095n interfaceC11095n, int i8) {
        switch (this.f47376m) {
            case 0:
                interfaceC11095n.mo18234H0(this.f47377n.f46947c, i8, null);
                break;
            case 1:
                interfaceC11095n.mo18239O(this.f47377n.f46947c, i8);
                break;
            case 2:
                interfaceC11095n.mo18278w(this.f47377n.f46947c, i8);
                break;
            case 3:
            default:
                interfaceC11095n.mo18237M0(this.f47377n.f46947c, i8);
                break;
            case 4:
                interfaceC11095n.mo18266m1(this.f47377n.f46947c, i8);
                break;
            case 5:
                interfaceC11095n.mo18268o0(this.f47377n.f46947c, i8);
                break;
            case 6:
                interfaceC11095n.mo18253X0(this.f47377n.f46947c, i8);
                break;
            case 7:
                interfaceC11095n.mo18271q0(this.f47377n.f46947c, i8);
                break;
            case 8:
                interfaceC11095n.mo18250U0(this.f47377n.f46947c, i8);
                break;
            case 9:
                interfaceC11095n.mo18283z1(this.f47377n.f46947c, i8);
                break;
            case 10:
                interfaceC11095n.mo18234H0(this.f47377n.f46947c, i8, null);
                break;
            case 11:
                interfaceC11095n.mo18259c1(this.f47377n.f46947c, i8);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                interfaceC11095n.mo18234H0(this.f47377n.f46947c, i8, null);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C11046V c11046v = this.f47377n;
                interfaceC11095n.mo18234H0(c11046v.f46947c, i8, c11046v.f46970z);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                interfaceC11095n.mo18236K(this.f47377n.f46947c, i8);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                interfaceC11095n.mo18244R(this.f47377n.f46947c, i8);
                break;
            case 16:
                interfaceC11095n.mo18240O1(this.f47377n.f46947c, i8);
                break;
            case 17:
                interfaceC11095n.mo18265l1(this.f47377n.f46947c, i8);
                break;
        }
    }

    @Override // p199X1.InterfaceC5635r
    /* renamed from: l */
    public void mo321l(Object obj, C4707q c4707q) {
        C11046V c11046v = this.f47377n;
        c11046v.getClass();
        ((InterfaceC4680c0) obj).mo6204S(c11046v.f46945a, new C4678b0(c4707q));
    }
}

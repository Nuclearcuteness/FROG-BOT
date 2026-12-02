package p078J;

import p041E6.C0900B;
import p112N.C3117N;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: J.H */
/* loaded from: classes3.dex */
public final class C1808H extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f6476n;

    /* renamed from: o */
    public final /* synthetic */ C3117N f6477o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1808H(C3117N c3117n, int i8) {
        super(0);
        this.f6476n = i8;
        this.f6477o = c3117n;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f6476n) {
            case 0:
                this.f6477o.m5522l();
                break;
            case 1:
                this.f6477o.m5516f(true);
                break;
            case 2:
                this.f6477o.m5513b(true);
                break;
            case 3:
                this.f6477o.m5514d();
                break;
            case 4:
                C3117N c3117n = this.f6477o;
                c3117n.m5513b(true);
                c3117n.m5521k();
                break;
            case 5:
                C3117N c3117n2 = this.f6477o;
                c3117n2.m5514d();
                c3117n2.m5521k();
                break;
            case 6:
                C3117N c3117n3 = this.f6477o;
                c3117n3.m5522l();
                c3117n3.m5521k();
                break;
            default:
                this.f6477o.m5523m();
                break;
        }
        return C0900B.f3255a;
    }
}

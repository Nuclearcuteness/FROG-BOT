package p420w4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p445z3.C12363D;

/* renamed from: w4.t */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11825t implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f50096m;

    /* renamed from: n */
    public final /* synthetic */ C12363D f50097n;

    public /* synthetic */ C11825t(C12363D c12363d, int i8) {
        this.f50096m = i8;
        this.f50097n = c12363d;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f50096m) {
            case 0:
                AbstractC11802e0.m19023h(this.f50097n, "search");
                break;
            case 1:
                AbstractC11802e0.m19023h(this.f50097n, "schedule");
                break;
            case 2:
                this.f50097n.m19593n(new C11826u(0), "notifications");
                break;
            case 3:
                this.f50097n.m19595q();
                break;
            case 4:
                this.f50097n.m19595q();
                break;
            default:
                this.f50097n.m19595q();
                break;
        }
        return C0900B.f3255a;
    }
}

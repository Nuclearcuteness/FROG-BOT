package p159S4;

import p041E6.C0900B;
import p141Q4.C3702z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.C5155q;

/* renamed from: S4.X */
/* loaded from: classes3.dex */
public final class C4123X implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15231m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f15232n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5046g f15233o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f15234p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f15235q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f15236r;

    /* renamed from: s */
    public final /* synthetic */ String f15237s;

    /* renamed from: t */
    public final /* synthetic */ C3702z f15238t;

    /* renamed from: u */
    public final /* synthetic */ C4077H0 f15239u;

    public C4123X(int i8, InterfaceC5040a interfaceC5040a, InterfaceC5046g interfaceC5046g, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, String str, C3702z c3702z, C4077H0 c4077h0) {
        this.f15231m = i8;
        this.f15232n = interfaceC5040a;
        this.f15233o = interfaceC5046g;
        this.f15234p = interfaceC5042c;
        this.f15235q = interfaceC5042c2;
        this.f15236r = interfaceC5042c3;
        this.f15237s = str;
        this.f15238t = c3702z;
        this.f15239u = c4077h0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4167m0.m7350g(this.f15231m, this.f15232n, this.f15233o, this.f15234p, this.f15235q, this.f15236r, this.f15237s, this.f15238t, this.f15239u, c5155q, 0);
        }
        return C0900B.f3255a;
    }
}

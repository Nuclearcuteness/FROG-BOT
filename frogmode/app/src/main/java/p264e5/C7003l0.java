package p264e5;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p437y4.C12173T1;

/* renamed from: e5.l0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7003l0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f28193m;

    /* renamed from: n */
    public final /* synthetic */ C6961I0 f28194n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f28195o;

    public /* synthetic */ C7003l0(C6961I0 c6961i0, InterfaceC5042c interfaceC5042c, int i8) {
        this.f28193m = i8;
        this.f28194n = c6961i0;
        this.f28195o = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f28193m) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                this.f28194n.m12264o();
                this.f28195o.mo350c(num);
                break;
            default:
                C12173T1 c12173t1 = (C12173T1) obj;
                AbstractC5444k.m9028h(c12173t1, "suggestion");
                C6961I0 c6961i0 = this.f28194n;
                c6961i0.m12265p(c12173t1.f51360b);
                c6961i0.m12258i();
                this.f28195o.mo350c(Integer.valueOf(c12173t1.f51359a));
                break;
        }
        return C0900B.f3255a;
    }
}

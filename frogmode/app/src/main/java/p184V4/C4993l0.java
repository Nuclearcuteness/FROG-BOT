package p184V4;

import java.util.List;
import java.util.Set;
import p008B.InterfaceC0262w;
import p041E6.C0900B;
import p078J.C1799C0;
import p133P4.C3531v;
import p141Q4.C3699w;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;

/* renamed from: V4.l0 */
/* loaded from: classes.dex */
public final class C4993l0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ C3531v f20172m;

    /* renamed from: n */
    public final /* synthetic */ C4954X0 f20173n;

    /* renamed from: o */
    public final /* synthetic */ C4977g f20174o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f20175p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f20176q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f20177r;

    /* renamed from: s */
    public final /* synthetic */ C3699w f20178s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f20179t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f20180u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f20181v;

    public C4993l0(C3531v c3531v, C4954X0 c4954x0, C4977g c4977g, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C3699w c3699w, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f20172m = c3531v;
        this.f20173n = c4954x0;
        this.f20174o = c4977g;
        this.f20175p = interfaceC5042c;
        this.f20176q = interfaceC5042c2;
        this.f20177r = interfaceC5042c3;
        this.f20178s = c3699w;
        this.f20179t = interfaceC5122Z;
        this.f20180u = interfaceC5122Z2;
        this.f20181v = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$PullRefreshContainer");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4974f c4974f = (C4974f) this.f20172m.f12820a;
            C4956Y0 c4956y0 = (C4956Y0) this.f20179t.getValue();
            List list = (List) this.f20180u.getValue();
            Set set = (Set) this.f20181v.getValue();
            c5155q.m8506Y(5004770);
            C4954X0 c4954x0 = this.f20173n;
            boolean m8524i = c5155q.m8524i(c4954x0);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C1799C0(24, c4954x0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC5042c interfaceC5042c = this.f20177r;
            AbstractC4925I1.m8188h(c4974f, list, c4956y0, this.f20174o, this.f20175p, this.f20176q, interfaceC5042c, set, (InterfaceC5042c) ((AbstractC5442i) m8497O), this.f20178s, null, c5155q, 0);
        }
        return C0900B.f3255a;
    }
}

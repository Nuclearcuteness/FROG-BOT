package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p322k7.C9528m0;
import p437y4.C12263z1;

/* renamed from: i5.n8 */
/* loaded from: classes3.dex */
public final class C8179n8 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f34893q;

    /* renamed from: r */
    public final /* synthetic */ C7893J8 f34894r;

    /* renamed from: s */
    public final /* synthetic */ C7851F6 f34895s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8179n8(C7893J8 c7893j8, C7851F6 c7851f6, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f34893q = i8;
        this.f34894r = c7893j8;
        this.f34895s = c7851f6;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f34893q) {
            case 0:
                C8179n8 c8179n8 = new C8179n8(this.f34894r, this.f34895s, interfaceC2717d, 0);
                C0900B c0900b = C0900B.f3255a;
                c8179n8.mo5p(c0900b);
                return c0900b;
            default:
                C8179n8 c8179n82 = new C8179n8(this.f34894r, this.f34895s, interfaceC2717d, 1);
                C0900B c0900b2 = C0900B.f3255a;
                c8179n82.mo5p(c0900b2);
                return c0900b2;
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C7893J8 c7893j8 = this.f34894r;
        switch (this.f34893q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                C9528m0 c9528m0 = c7893j8.f32587c;
                C12263z1 c12263z1 = C12263z1.f51811a;
                C7851F6 c7851f6 = this.f34895s;
                C3531v c3531v = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, null, null, 0L, null, 0, null, true, false, false, null, AbstractC5147m.m8443n("Refreshing the ", C12263z1.m19477e(c7851f6.f32265c), " link…"), 197132287));
                c9528m0.getClass();
                c9528m0.m15773k(null, c3531v);
                break;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                C9528m0 c9528m02 = c7893j8.f32587c;
                C12263z1 c12263z12 = C12263z1.f51811a;
                C7851F6 c7851f62 = this.f34895s;
                C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f62, null, 0, null, null, null, null, null, 0L, null, 0, null, true, false, false, null, AbstractC5147m.m8442m(C12263z1.m19477e(c7851f62.f32265c), " kept buffering. Trying another server…"), 197132287));
                c9528m02.getClass();
                c9528m02.m15773k(null, c3531v2);
                break;
        }
        return c0900b;
    }
}

package p159S4;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: S4.z0 */
/* loaded from: classes.dex */
public final class C4206z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15770q;

    /* renamed from: r */
    public final /* synthetic */ C4077H0 f15771r;

    /* renamed from: s */
    public final /* synthetic */ int f15772s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4206z0(C4077H0 c4077h0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15771r = c4077h0;
        this.f15772s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4206z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4206z0(this.f15771r, this.f15772s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m19430h;
        C4148g c4148g;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15770q;
        int i9 = this.f15772s;
        C4077H0 c4077h0 = this.f15771r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12221l1 c12221l1 = c4077h0.f14936b;
            this.f15770q = 1;
            m19430h = c12221l1.m19430h(i9, this);
            if (m19430h == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            m19430h = obj;
        }
        List list = (List) m19430h;
        Object value = c4077h0.f14939e.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        C0900B c0900b = C0900B.f3255a;
        if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null && c4148g.f15380a.getId() == i9) {
            C3531v c3531v2 = new C3531v(C4148g.m7332a(c4148g, null, null, null, list, 0, false, null, null, 1951));
            C9528m0 c9528m0 = c4077h0.f14939e;
            c9528m0.getClass();
            c9528m0.m15773k(null, c3531v2);
        }
        return c0900b;
    }
}

package p228a5;

import com.anilili.data.model.Viewer;
import p041E6.C0900B;
import p091K4.C2616t0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: a5.J0 */
/* loaded from: classes3.dex */
public final class C5939J0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f23488q;

    /* renamed from: r */
    public final /* synthetic */ C5945M0 f23489r;

    /* renamed from: s */
    public final /* synthetic */ Viewer f23490s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5939J0(C5945M0 c5945m0, Viewer viewer, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23489r = c5945m0;
        this.f23490s = viewer;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5939J0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5939J0(this.f23489r, this.f23490s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f23488q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C12221l1 c12221l1 = this.f23489r.f23519b;
        int id = this.f23490s.getId();
        this.f23488q = 1;
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2616t0(c12221l1.f51588a, id, null), this);
        return m13216H == enumC2975a ? enumC2975a : m13216H;
    }
}

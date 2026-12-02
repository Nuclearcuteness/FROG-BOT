package p437y4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p050F6.C1157z;
import p091K4.C2075Fb;
import p091K4.C2516lc;
import p091K4.C2711zb;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: y4.K */
/* loaded from: classes3.dex */
public final class C12145K extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51232q;

    /* renamed from: r */
    public final /* synthetic */ C12221l1 f51233r;

    /* renamed from: s */
    public final /* synthetic */ Media f51234s;

    /* renamed from: t */
    public final /* synthetic */ int f51235t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12145K(int i8, InterfaceC2717d interfaceC2717d, Media media, C12221l1 c12221l1) {
        super(2, interfaceC2717d);
        this.f51233r = c12221l1;
        this.f51234s = media;
        this.f51235t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12145K) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12145K(this.f51235t, interfaceC2717d, this.f51234s, this.f51233r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51232q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C12221l1 c12221l1 = this.f51233r;
        C2075Fb c2075Fb = c12221l1.f51595h;
        C2516lc m4377e = c12221l1.f51594g.m4377e(this.f51235t);
        this.f51232q = 1;
        Object m13216H = AbstractC7049p.m12354c1("") ? C1157z.f3959m : AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2711zb(c2075Fb, this.f51234s, m4377e, null), this);
        return m13216H == enumC2975a ? enumC2975a : m13216H;
    }
}

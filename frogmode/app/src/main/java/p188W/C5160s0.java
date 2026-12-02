package p188W;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: W.s0 */
/* loaded from: classes.dex */
public final class C5160s0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20783q;

    /* renamed from: r */
    public /* synthetic */ Object f20784r;

    /* renamed from: s */
    public final /* synthetic */ C5166v0 f20785s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5114V f20786t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5160s0(C5166v0 c5166v0, InterfaceC5114V interfaceC5114V, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20785s = c5166v0;
        this.f20786t = interfaceC5114V;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5160s0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5160s0 c5160s0 = new C5160s0(this.f20785s, this.f20786t, interfaceC2717d);
        c5160s0.f20784r = obj;
        return c5160s0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20783q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f20784r;
        this.f20783q = 1;
        this.f20785s.mo360e(interfaceC7631D, this.f20786t, this);
        return enumC2975a;
    }
}

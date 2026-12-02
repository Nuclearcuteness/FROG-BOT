package p300i5;

import java.util.Set;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p322k7.InterfaceC9495S;

/* renamed from: i5.D8 */
/* loaded from: classes3.dex */
public final class C7833D8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32117q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC9495S f32118r;

    /* renamed from: s */
    public final /* synthetic */ Set f32119s;

    /* renamed from: t */
    public final /* synthetic */ C7893J8 f32120t;

    /* renamed from: u */
    public final /* synthetic */ int f32121u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7833D8(InterfaceC9495S interfaceC9495S, Set set, C7893J8 c7893j8, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32118r = interfaceC9495S;
        this.f32119s = set;
        this.f32120t = c7893j8;
        this.f32121u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C7833D8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7833D8(this.f32118r, this.f32119s, this.f32120t, this.f32121u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32117q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            throw new C0907f();
        }
        AbstractC4759u.m7881Y(obj);
        C7823C8 c7823c8 = new C7823C8(this.f32119s, this.f32120t, this.f32121u);
        this.f32117q = 1;
        ((C9528m0) this.f32118r).mo5838b(c7823c8, this);
        return enumC2975a;
    }
}

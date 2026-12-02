package p162T;

import p000A.C0013n;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p277g0.C7365r;
import p293h7.InterfaceC7631D;
import p322k7.C9501Y;

/* renamed from: T.F2 */
/* loaded from: classes3.dex */
public final class C4241F2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15942q;

    /* renamed from: r */
    public final /* synthetic */ C0013n f15943r;

    /* renamed from: s */
    public final /* synthetic */ C7365r f15944s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4241F2(C0013n c0013n, C7365r c7365r, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15943r = c0013n;
        this.f15944s = c7365r;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4241F2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4241F2(this.f15943r, this.f15944s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15942q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        AbstractC4759u.m7881Y(obj);
        C9501Y c9501y = this.f15943r.f16a;
        C4297S c4297s = new C4297S(this.f15944s, 2);
        this.f15942q = 1;
        c9501y.getClass();
        C9501Y.m15730k(c9501y, c4297s, this);
        return enumC2975a;
    }
}

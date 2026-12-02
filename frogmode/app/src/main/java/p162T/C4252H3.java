package p162T;

import p041E6.C0900B;
import p078J.C1862i0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5455v;
import p293h7.InterfaceC7631D;
import p322k7.C9501Y;

/* renamed from: T.H3 */
/* loaded from: classes3.dex */
public final class C4252H3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f16006q;

    /* renamed from: r */
    public final /* synthetic */ C4257I3 f16007r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4252H3(C4257I3 c4257i3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f16007r = c4257i3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4252H3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4252H3(this.f16007r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f16006q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        AbstractC4759u.m7881Y(obj);
        C5455v c5455v = new C5455v();
        C4257I3 c4257i3 = this.f16007r;
        C9501Y c9501y = c4257i3.f16031z.f16a;
        C1862i0 c1862i0 = new C1862i0(c5455v, 4, c4257i3);
        this.f16006q = 1;
        c9501y.getClass();
        C9501Y.m15730k(c9501y, c1862i0, this);
        return enumC2975a;
    }
}

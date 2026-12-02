package p184V4;

import p041E6.C0900B;
import p074I4.AbstractC1787y;
import p078J.C1862i0;
import p093K6.InterfaceC2717d;
import p095L.C2749b;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5455v;
import p293h7.InterfaceC7631D;
import p322k7.C9497U;

/* renamed from: V4.K0 */
/* loaded from: classes3.dex */
public final class C4929K0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19786q;

    /* renamed from: r */
    public final /* synthetic */ C4954X0 f19787r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4929K0(C4954X0 c4954x0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19787r = c4954x0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4929K0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4929K0(this.f19787r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19786q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C9497U c9497u = AbstractC1787y.f6362d;
        C2749b c2749b = new C2749b(3, this.f19787r);
        this.f19786q = 1;
        c9497u.mo5838b(new C1862i0(new C5455v(), 7, c2749b), this);
        return enumC2975a;
    }
}

package p070I0;

import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.InterfaceC9524k0;

/* renamed from: I0.y1 */
/* loaded from: classes.dex */
public final class C1659y1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f5750q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC9524k0 f5751r;

    /* renamed from: s */
    public final /* synthetic */ C1559M0 f5752s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1659y1(InterfaceC9524k0 interfaceC9524k0, C1559M0 c1559m0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5751r = interfaceC9524k0;
        this.f5752s = c1559m0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C1659y1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1659y1(this.f5751r, this.f5752s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f5750q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C1656x1 c1656x1 = new C1656x1(0, this.f5752s);
            this.f5750q = 1;
            if (this.f5751r.mo5838b(c1656x1, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        throw new C0907f();
    }
}

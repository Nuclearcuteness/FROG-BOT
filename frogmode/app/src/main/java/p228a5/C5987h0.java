package p228a5;

import p017C.C0396I;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4138c1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p322k7.C9501Y;

/* renamed from: a5.h0 */
/* loaded from: classes3.dex */
public final class C5987h0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f23750q;

    /* renamed from: r */
    public final /* synthetic */ C0396I f23751r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f23752s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5987h0(C0396I c0396i, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23751r = c0396i;
        this.f23752s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5987h0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5987h0(this.f23751r, this.f23752s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f23750q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        AbstractC4759u.m7881Y(obj);
        C9501Y c9501y = this.f23751r.f1347g.f16a;
        C4138c1 c4138c1 = new C4138c1(1, this.f23752s);
        this.f23750q = 1;
        c9501y.getClass();
        C9501Y.m15730k(c9501y, c4138c1, this);
        return enumC2975a;
    }
}

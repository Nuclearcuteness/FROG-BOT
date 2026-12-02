package p095L;

import p041E6.C0900B;
import p041E6.C0907f;
import p070I0.AbstractC1570S0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: L.x */
/* loaded from: classes3.dex */
public final class C2771x extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9800q;

    /* renamed from: r */
    public final /* synthetic */ C2772y f9801r;

    /* renamed from: s */
    public final /* synthetic */ C2753f f9802s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2771x(C2772y c2772y, C2753f c2753f, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9801r = c2772y;
        this.f9802s = c2753f;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C2771x) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2771x(this.f9801r, this.f9802s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9800q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            throw new C0907f();
        }
        AbstractC4759u.m7881Y(obj);
        this.f9800q = 1;
        AbstractC1570S0.m3408a(this.f9801r, this.f9802s, this);
        return enumC2975a;
    }
}

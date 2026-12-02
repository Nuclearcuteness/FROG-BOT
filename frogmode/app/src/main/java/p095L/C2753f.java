package p095L;

import p041E6.C0900B;
import p041E6.C0907f;
import p070I0.C1592c0;
import p078J.C1890w0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;

/* renamed from: L.f */
/* loaded from: classes3.dex */
public final class C2753f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9771q;

    /* renamed from: r */
    public /* synthetic */ Object f9772r;

    /* renamed from: s */
    public final /* synthetic */ C1890w0 f9773s;

    /* renamed from: t */
    public final /* synthetic */ C2754g f9774t;

    /* renamed from: u */
    public final /* synthetic */ C2772y f9775u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2753f(C1890w0 c1890w0, C2754g c2754g, C2772y c2772y, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9773s = c1890w0;
        this.f9774t = c2754g;
        this.f9775u = c2772y;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C2753f) mo4m((InterfaceC2717d) obj2, (C1592c0) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2753f c2753f = new C2753f(this.f9773s, this.f9774t, this.f9775u, interfaceC2717d);
        c2753f.f9772r = obj;
        return c2753f;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9771q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2752e c2752e = new C2752e((C1592c0) this.f9772r, this.f9773s, this.f9774t, this.f9775u, null);
            this.f9771q = 1;
            if (AbstractC7635F.m13230k(c2752e, this) == enumC2975a) {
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

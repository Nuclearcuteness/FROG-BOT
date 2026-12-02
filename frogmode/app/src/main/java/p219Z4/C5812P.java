package p219Z4;

import p041E6.C0900B;
import p057G4.C1265X;
import p057G4.C1266Y;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p150R4.C3797K2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5271I;
import p195W6.C5457x;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: Z4.P */
/* loaded from: classes3.dex */
public final class C5812P extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22944q;

    /* renamed from: r */
    public final /* synthetic */ C1266Y f22945r;

    /* renamed from: s */
    public final /* synthetic */ C5816U f22946s;

    /* renamed from: t */
    public final /* synthetic */ C5457x f22947t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5812P(C1266Y c1266y, C5816U c5816u, C5457x c5457x, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22945r = c1266y;
        this.f22946s = c5816u;
        this.f22947t = c5457x;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5812P) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5812P(this.f22945r, this.f22946s, this.f22947t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22944q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C5816U c5816u = this.f22946s;
        C3797K2 c3797k2 = new C3797K2(2, c5816u);
        C5271I c5271i = new C5271I(1, c5816u, C5816U.class, "awaitLocalConfirm", "awaitLocalConfirm(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 7);
        C5811O c5811o = new C5811O(this.f22947t, c5816u, null);
        this.f22944q = 1;
        C1266Y c1266y = this.f22945r;
        c1266y.getClass();
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C1265X(c1266y, c3797k2, c5271i, c5811o, null), this);
        if (m13216H != enumC2975a) {
            m13216H = c0900b;
        }
        return m13216H == enumC2975a ? enumC2975a : c0900b;
    }
}

package p078J;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p112N.C3117N;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;

/* renamed from: J.Q */
/* loaded from: classes3.dex */
public final class C1826Q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f6545q;

    /* renamed from: r */
    public /* synthetic */ Object f6546r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC1886u0 f6547s;

    /* renamed from: t */
    public final /* synthetic */ C3117N f6548t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1826Q(InterfaceC1886u0 interfaceC1886u0, C3117N c3117n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6547s = interfaceC1886u0;
        this.f6548t = c3117n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1826Q) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1826Q c1826q = new C1826Q(this.f6547s, this.f6548t, interfaceC2717d);
        c1826q.f6546r = obj;
        return c1826q;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6545q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C1824P c1824p = new C1824P((C0283N) this.f6546r, this.f6547s, this.f6548t, null);
            this.f6545q = 1;
            if (AbstractC7635F.m13230k(c1824p, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}

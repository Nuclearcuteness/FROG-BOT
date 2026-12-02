package p273f5;

import p031D4.AbstractC0600N;
import p041E6.C0900B;
import p041E6.C0907f;
import p078J.C1879r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.InterfaceC7631D;
import p322k7.C9496T;

/* renamed from: f5.Q0 */
/* loaded from: classes3.dex */
public final class C7224Q0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29351q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC7631D f29352r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f29353s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f29354t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f29355u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7224Q0(InterfaceC7631D interfaceC7631D, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29352r = interfaceC7631D;
        this.f29353s = c5136g0;
        this.f29354t = c5136g02;
        this.f29355u = c5136g03;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C7224Q0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7224Q0(this.f29352r, this.f29353s, this.f29354t, this.f29355u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29351q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9496T c9496t = AbstractC0600N.f2149b;
            C1879r c1879r = new C1879r(this.f29352r, this.f29353s, this.f29354t, this.f29355u, 1);
            this.f29351q = 1;
            if (c9496t.f40063m.mo5838b(c1879r, this) == enumC2975a) {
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

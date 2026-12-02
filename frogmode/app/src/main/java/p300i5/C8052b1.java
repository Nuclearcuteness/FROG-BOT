package p300i5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4134b0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.C5136g0;
import p432y.AbstractC12018j1;
import p433y0.InterfaceC12055b;

/* renamed from: i5.b1 */
/* loaded from: classes3.dex */
public final class C8052b1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33891q;

    /* renamed from: r */
    public /* synthetic */ Object f33892r;

    /* renamed from: s */
    public final /* synthetic */ boolean f33893s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC12055b f33894t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f33895u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f33896v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8052b1(boolean z8, InterfaceC12055b interfaceC12055b, C5130d0 c5130d0, C5136g0 c5136g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33893s = z8;
        this.f33894t = interfaceC12055b;
        this.f33895u = c5130d0;
        this.f33896v = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8052b1) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8052b1 c8052b1 = new C8052b1(this.f33893s, this.f33894t, this.f33895u, this.f33896v, interfaceC2717d);
        c8052b1.f33892r = obj;
        return c8052b1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33891q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f33892r;
            C4134b0 c4134b0 = new C4134b0(this.f33893s, this.f33894t, this.f33895u, this.f33896v, 3);
            this.f33891q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, null, c4134b0, this, 7) == enumC2975a) {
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

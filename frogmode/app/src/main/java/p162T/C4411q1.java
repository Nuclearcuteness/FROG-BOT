package p162T;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p112N.C3122T;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p432y.AbstractC12018j1;

/* renamed from: T.q1 */
/* loaded from: classes3.dex */
public final class C4411q1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17011q;

    /* renamed from: r */
    public /* synthetic */ Object f17012r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f17013s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4411q1(InterfaceC5040a interfaceC5040a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17013s = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4411q1) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4411q1 c4411q1 = new C4411q1(this.f17013s, interfaceC2717d);
        c4411q1.f17012r = obj;
        return c4411q1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17011q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f17012r;
            C3122T c3122t = new C3122T(2, this.f17013s);
            this.f17011q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, null, c3122t, this, 7) == enumC2975a) {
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

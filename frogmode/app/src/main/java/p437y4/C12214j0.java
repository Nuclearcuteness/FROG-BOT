package p437y4;

import p041E6.C0900B;
import p091K4.C2050E0;
import p091K4.C2349a;
import p091K4.C2379c1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;

/* renamed from: y4.j0 */
/* loaded from: classes.dex */
public final class C12214j0 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public int f51559q;

    /* renamed from: r */
    public final /* synthetic */ C12221l1 f51560r;

    /* renamed from: s */
    public final /* synthetic */ C2349a f51561s;

    /* renamed from: t */
    public final /* synthetic */ boolean f51562t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12214j0(C12221l1 c12221l1, C2349a c2349a, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f51560r = c12221l1;
        this.f51561s = c2349a;
        this.f51562t = z8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        return new C12214j0(this.f51560r, this.f51561s, this.f51562t, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51559q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C2379c1 c2379c1 = this.f51560r.f51588a;
        this.f51559q = 1;
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2050E0(c2379c1, this.f51562t, this.f51561s, null), this);
        return m13216H == enumC2975a ? enumC2975a : m13216H;
    }
}

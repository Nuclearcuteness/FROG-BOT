package p437y4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p357o7.ExecutorC10362d;

/* renamed from: y4.T0 */
/* loaded from: classes3.dex */
public final class C12172T0 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public int f51353q;

    /* renamed from: r */
    public final /* synthetic */ double f51354r;

    /* renamed from: s */
    public final /* synthetic */ C12221l1 f51355s;

    /* renamed from: t */
    public final /* synthetic */ int f51356t;

    /* renamed from: u */
    public final /* synthetic */ int f51357u;

    /* renamed from: v */
    public final /* synthetic */ double f51358v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12172T0(double d8, C12221l1 c12221l1, int i8, int i9, double d9, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f51354r = d8;
        this.f51355s = c12221l1;
        this.f51356t = i8;
        this.f51357u = i9;
        this.f51358v = d9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8 = this.f51357u;
        double d8 = this.f51358v;
        return new C12172T0(this.f51354r, this.f51355s, this.f51356t, i8, d8, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51353q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
        C12169S0 c12169s0 = new C12169S0(this.f51354r, this.f51355s, this.f51356t, this.f51357u, this.f51358v, null);
        this.f51353q = 1;
        Object m13216H = AbstractC7635F.m13216H(executorC10362d, c12169s0, this);
        return m13216H == enumC2975a ? enumC2975a : m13216H;
    }
}

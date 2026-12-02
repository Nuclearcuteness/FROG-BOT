package p300i5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.C5136g0;
import p432y.AbstractC12018j1;

/* renamed from: i5.c1 */
/* loaded from: classes3.dex */
public final class C8062c1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33967q;

    /* renamed from: r */
    public /* synthetic */ Object f33968r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f33969s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f33970t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8062c1(C5136g0 c5136g0, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33969s = c5136g0;
        this.f33970t = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8062c1) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8062c1 c8062c1 = new C8062c1(this.f33969s, this.f33970t, interfaceC2717d);
        c8062c1.f33968r = obj;
        return c8062c1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33967q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f33968r;
            C8111h0 c8111h0 = new C8111h0(this.f33969s, this.f33970t, 1);
            this.f33967q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, null, c8111h0, this, 7) == enumC2975a) {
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

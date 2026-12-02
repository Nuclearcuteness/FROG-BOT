package p162T;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p432y.AbstractC12018j1;

/* renamed from: T.R2 */
/* loaded from: classes3.dex */
public final class C4296R2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f16281q;

    /* renamed from: r */
    public /* synthetic */ Object f16282r;

    /* renamed from: s */
    public final /* synthetic */ C4312V2 f16283s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4296R2(C4312V2 c4312v2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f16283s = c4312v2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4296R2) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4296R2 c4296r2 = new C4296R2(this.f16283s, interfaceC2717d);
        c4296r2.f16282r = obj;
        return c4296r2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f16281q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f16282r;
            C4312V2 c4312v2 = this.f16283s;
            C4293Q2 c4293q2 = new C4293Q2(c4312v2, null);
            C4281N2 c4281n2 = new C4281N2(c4312v2, 2);
            this.f16281q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, c4293q2, c4281n2, this, 3) == enumC2975a) {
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

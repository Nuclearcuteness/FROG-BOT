package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: y.J0 */
/* loaded from: classes.dex */
public final class C11957J0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50513q;

    /* renamed from: r */
    public /* synthetic */ Object f50514r;

    /* renamed from: s */
    public final /* synthetic */ C11959K0 f50515s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC3103i f50516t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11957J0(C11959K0 c11959k0, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50515s = c11959k0;
        this.f50516t = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11957J0) mo4m((InterfaceC2717d) obj2, (InterfaceC12023l0) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11957J0 c11957j0 = new C11957J0(this.f50515s, this.f50516t, interfaceC2717d);
        c11957j0.f50514r = obj;
        return c11957j0;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50513q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC12023l0 interfaceC12023l0 = (InterfaceC12023l0) this.f50514r;
            C11959K0 c11959k0 = this.f50515s;
            c11959k0.f50533h = interfaceC12023l0;
            this.f50513q = 1;
            if (this.f50516t.mo3i(c11959k0.f50534i, this) == enumC2975a) {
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

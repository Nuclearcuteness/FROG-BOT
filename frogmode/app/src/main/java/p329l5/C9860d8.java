package p329l5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p150R4.C3859a1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p432y.AbstractC11956J;

/* renamed from: l5.d8 */
/* loaded from: classes3.dex */
public final class C9860d8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41969q;

    /* renamed from: r */
    public /* synthetic */ Object f41970r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f41971s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f41972t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9860d8(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41971s = interfaceC5122Z;
        this.f41972t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9860d8) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9860d8 c9860d8 = new C9860d8(this.f41971s, this.f41972t, interfaceC2717d);
        c9860d8.f41970r = obj;
        return c9860d8;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41969q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f41970r;
            InterfaceC5122Z interfaceC5122Z = this.f41971s;
            InterfaceC5122Z interfaceC5122Z2 = this.f41972t;
            C9840b8 c9840b8 = new C9840b8(c0283n, interfaceC5122Z, interfaceC5122Z2, 1);
            C9801X6 c9801x6 = new C9801X6(1, interfaceC5122Z);
            C9801X6 c9801x62 = new C9801X6(2, interfaceC5122Z);
            C3859a1 c3859a1 = new C3859a1(c0283n, 27, interfaceC5122Z2);
            this.f41969q = 1;
            if (AbstractC11956J.m19186f(c0283n, c9840b8, c9801x6, c9801x62, c3859a1, this) == enumC2975a) {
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

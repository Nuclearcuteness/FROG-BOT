package p170U;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: U.i */
/* loaded from: classes3.dex */
public final class C4622i extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17913q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC3103i f17914r;

    /* renamed from: s */
    public final /* synthetic */ Object f17915s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC7631D f17916t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4622i(InterfaceC5044e interfaceC5044e, Object obj, InterfaceC7631D interfaceC7631D, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17914r = (AbstractC3103i) interfaceC5044e;
        this.f17915s = obj;
        this.f17916t = interfaceC7631D;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4622i) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4622i(this.f17914r, this.f17915s, this.f17916t, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17913q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f17913q = 1;
            if (this.f17914r.mo3i(this.f17915s, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        AbstractC7635F.m13228i(this.f17916t, new C4619f());
        return C0900B.f3255a;
    }
}

package p159S4;

import java.util.Set;
import p041E6.C0900B;
import p050F6.C1120B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: S4.u0 */
/* loaded from: classes.dex */
public final class C4191u0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15698q;

    /* renamed from: r */
    public final /* synthetic */ C4077H0 f15699r;

    /* renamed from: s */
    public final /* synthetic */ int f15700s;

    /* renamed from: t */
    public final /* synthetic */ Integer f15701t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4191u0(int i8, InterfaceC2717d interfaceC2717d, C4077H0 c4077h0, Integer num) {
        super(2, interfaceC2717d);
        this.f15699r = c4077h0;
        this.f15700s = i8;
        this.f15701t = num;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4191u0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4191u0(this.f15700s, interfaceC2717d, this.f15699r, this.f15701t);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15698q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C4188t0 c4188t0 = new C4188t0(this.f15700s, null, this.f15699r, this.f15701t);
            this.f15698q = 1;
            obj = AbstractC7635F.m13218J(3500L, c4188t0, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        Set set = (Set) obj;
        return set == null ? C1120B.f3914m : set;
    }
}

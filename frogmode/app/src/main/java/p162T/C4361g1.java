package p162T;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: T.g1 */
/* loaded from: classes3.dex */
public final class C4361g1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f16696q;

    /* renamed from: r */
    public final /* synthetic */ C4221B2 f16697r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4361g1(C4221B2 c4221b2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f16697r = c4221b2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4361g1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4361g1(this.f16697r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f16696q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f16696q = 1;
            if (this.f16697r.m7377b(this) == enumC2975a) {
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

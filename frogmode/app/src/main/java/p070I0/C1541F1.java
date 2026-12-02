package p070I0;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: I0.F1 */
/* loaded from: classes.dex */
public final class C1541F1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f5397q;

    /* renamed from: r */
    public final /* synthetic */ C1547H1 f5398r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1541F1(C1547H1 c1547h1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5398r = c1547h1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1541F1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1541F1(this.f5398r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f5397q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C1660z c1660z = this.f5398r.f5434m;
        this.f5397q = 1;
        Object m14992a = c1660z.f5827z.m14992a(this);
        if (m14992a != enumC2975a) {
            m14992a = c0900b;
        }
        return m14992a == enumC2975a ? enumC2975a : c0900b;
    }
}

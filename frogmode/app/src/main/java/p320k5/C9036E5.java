package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;

/* renamed from: k5.E5 */
/* loaded from: classes3.dex */
public final class C9036E5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37811q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC7692l0 f37812r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9036E5(InterfaceC7692l0 interfaceC7692l0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37812r = interfaceC7692l0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9036E5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9036E5(this.f37812r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37811q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f37811q = 1;
            if (this.f37812r.mo13201F(this) == enumC2975a) {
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

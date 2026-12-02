package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: k5.r0 */
/* loaded from: classes3.dex */
public final class C9393r0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39640q;

    /* renamed from: r */
    public final /* synthetic */ long f39641r;

    /* renamed from: s */
    public final /* synthetic */ C9402s0 f39642s;

    /* renamed from: t */
    public final /* synthetic */ C9181U7 f39643t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9393r0(long j8, C9402s0 c9402s0, C9181U7 c9181u7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39641r = j8;
        this.f39642s = c9402s0;
        this.f39643t = c9181u7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9393r0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9393r0(this.f39641r, this.f39642s, this.f39643t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39640q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f39640q = 1;
            if (AbstractC7635F.m13231l(this.f39641r, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C9402s0 c9402s0 = this.f39642s;
        if (c9402s0.m15631a() && c9402s0.m15633c().m15168c(EnumC9062H4.f37942w)) {
            this.f39643t.f38640b.m15353w(false);
        }
        return C0900B.f3255a;
    }
}

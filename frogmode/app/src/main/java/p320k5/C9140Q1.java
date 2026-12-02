package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p302i7.C8383e;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: k5.Q1 */
/* loaded from: classes3.dex */
public final class C9140Q1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38397q;

    /* renamed from: r */
    public /* synthetic */ Object f38398r;

    /* renamed from: s */
    public final /* synthetic */ C9193W1 f38399s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9140Q1(C9193W1 c9193w1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38399s = c9193w1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9140Q1) mo4m((InterfaceC2717d) obj2, (C9199W7) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9140Q1 c9140q1 = new C9140Q1(this.f38399s, interfaceC2717d);
        c9140q1.f38398r = obj;
        return c9140q1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38397q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9199W7 c9199w7 = (C9199W7) this.f38398r;
            C9193W1 c9193w1 = this.f38399s;
            if (c9193w1.m15347o() == null) {
                C10363e c10363e = AbstractC7655P.f31475a;
                C8383e c8383e = AbstractC10217o.f43607a;
                C9131P1 c9131p1 = new C9131P1(c9193w1, c9199w7, null);
                this.f38397q = 1;
                if (AbstractC7635F.m13216H(c8383e, c9131p1, this) == enumC2975a) {
                    return enumC2975a;
                }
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

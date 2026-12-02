package p184V4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;

/* renamed from: V4.H0 */
/* loaded from: classes3.dex */
public final class C4921H0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19740q;

    /* renamed from: r */
    public /* synthetic */ Object f19741r;

    /* renamed from: s */
    public final /* synthetic */ C4954X0 f19742s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4921H0(C4954X0 c4954x0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19742s = c4954x0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4921H0) mo4m((InterfaceC2717d) obj2, (Long) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4921H0 c4921h0 = new C4921H0(this.f19742s, interfaceC2717d);
        c4921h0.f19741r = obj;
        return c4921h0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19740q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Long l8 = (Long) this.f19741r;
            if (l8 != null) {
                long longValue = (l8.longValue() - AbstractC3656a.m6805l()) * 1000;
                if (longValue < 1000) {
                    longValue = 1000;
                }
                this.f19740q = 1;
                if (AbstractC7635F.m13231l(longValue, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        C4954X0 c4954x0 = this.f19742s;
        Long l9 = new Long(AbstractC3656a.m6805l());
        C9528m0 c9528m0 = c4954x0.f19927u;
        c9528m0.getClass();
        c9528m0.m15773k(null, l9);
        return c0900b;
    }
}

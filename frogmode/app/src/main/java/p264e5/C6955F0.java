package p264e5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p091K4.C2365b1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: e5.F0 */
/* loaded from: classes3.dex */
public final class C6955F0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f27869q;

    /* renamed from: r */
    public /* synthetic */ Object f27870r;

    /* renamed from: s */
    public final /* synthetic */ C6961I0 f27871s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6955F0(C6961I0 c6961i0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27871s = c6961i0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6955F0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6955F0 c6955f0 = new C6955F0(this.f27871s, interfaceC2717d);
        c6955f0.f27870r = obj;
        return c6955f0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f27869q;
        C6961I0 c6961i0 = this.f27871s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12221l1 c12221l1 = c6961i0.f27923c;
                this.f27869q = 1;
                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2365b1(c12221l1.f51588a, null), this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (Boolean) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null && (m1988a instanceof CancellationException)) {
            throw m1988a;
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        C9528m0 c9528m0 = c6961i0.f27946z;
        Boolean valueOf = Boolean.valueOf(AbstractC5444k.m9023c((Boolean) m7903z, Boolean.FALSE));
        c9528m0.getClass();
        c9528m0.m15773k(null, valueOf);
        return C0900B.f3255a;
    }
}

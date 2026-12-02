package p159S4;

import java.util.Set;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1120B;
import p058G5.AbstractC1302e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: S4.t0 */
/* loaded from: classes.dex */
public final class C4188t0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15686q;

    /* renamed from: r */
    public /* synthetic */ Object f15687r;

    /* renamed from: s */
    public final /* synthetic */ C4077H0 f15688s;

    /* renamed from: t */
    public final /* synthetic */ int f15689t;

    /* renamed from: u */
    public final /* synthetic */ Integer f15690u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4188t0(int i8, InterfaceC2717d interfaceC2717d, C4077H0 c4077h0, Integer num) {
        super(2, interfaceC2717d);
        this.f15688s = c4077h0;
        this.f15689t = i8;
        this.f15690u = num;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4188t0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4188t0 c4188t0 = new C4188t0(this.f15689t, interfaceC2717d, this.f15688s, this.f15690u);
        c4188t0.f15687r = obj;
        return c4188t0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15686q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C4077H0 c4077h0 = this.f15688s;
                int i9 = this.f15689t;
                Integer num = this.f15690u;
                C12221l1 c12221l1 = c4077h0.f14936b;
                Integer num2 = new Integer(i9);
                this.f15686q = 1;
                obj = c12221l1.m19445r(num2, num, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (Set) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC1302e.m2715Y(m1988a);
        }
        return m7903z instanceof C0913l ? C1120B.f3914m : m7903z;
    }
}

package p159S4;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: S4.v0 */
/* loaded from: classes.dex */
public final class C4194v0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15710q;

    /* renamed from: r */
    public /* synthetic */ Object f15711r;

    /* renamed from: s */
    public final /* synthetic */ C4077H0 f15712s;

    /* renamed from: t */
    public final /* synthetic */ int f15713t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4194v0(C4077H0 c4077h0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15712s = c4077h0;
        this.f15713t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4194v0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4194v0 c4194v0 = new C4194v0(this.f15712s, this.f15713t, interfaceC2717d);
        c4194v0.f15711r = obj;
        return c4194v0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15710q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C4077H0 c4077h0 = this.f15712s;
                int i9 = this.f15713t;
                C12221l1 c12221l1 = c4077h0.f14936b;
                this.f15710q = 1;
                obj = c12221l1.m19442o(i9, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (List) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC1302e.m2715Y(m1988a);
        }
        return m7903z instanceof C0913l ? C1157z.f3959m : m7903z;
    }
}

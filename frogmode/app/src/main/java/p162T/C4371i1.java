package p162T;

import androidx.compose.material3.internal.AbstractC6091a;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p170U.C4632s;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: T.i1 */
/* loaded from: classes3.dex */
public final class C4371i1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f16794q;

    /* renamed from: r */
    public final /* synthetic */ C4221B2 f16795r;

    /* renamed from: s */
    public final /* synthetic */ float f16796s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4371i1(C4221B2 c4221b2, float f8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f16795r = c4221b2;
        this.f16796s = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4371i1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4371i1(this.f16795r, this.f16796s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m10250b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f16794q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        this.f16794q = 1;
        C4632s c4632s = this.f16795r.f15815b;
        Object value = c4632s.f17955g.getValue();
        float m7680f = c4632s.m7680f();
        float f8 = this.f16796s;
        Object m7677c = c4632s.m7677c(m7680f, f8, value);
        if (!((Boolean) c4632s.f17952d.mo350c(m7677c)).booleanValue() ? (m10250b = AbstractC6091a.m10250b(c4632s, value, f8, this)) != enumC2975a : (m10250b = AbstractC6091a.m10250b(c4632s, m7677c, f8, this)) != enumC2975a) {
            m10250b = c0900b;
        }
        if (m10250b != enumC2975a) {
            m10250b = c0900b;
        }
        return m10250b == enumC2975a ? enumC2975a : c0900b;
    }
}

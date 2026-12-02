package p162T;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p170U.C4590B;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: T.e1 */
/* loaded from: classes3.dex */
public final class C4351e1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f16605q;

    /* renamed from: r */
    public final /* synthetic */ C4221B2 f16606r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4351e1(C4221B2 c4221b2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f16606r = c4221b2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4351e1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4351e1(this.f16606r, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f16605q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        this.f16605q = 1;
        C4221B2 c4221b2 = this.f16606r;
        C4590B m7678d = c4221b2.f15815b.m7678d();
        EnumC4226C2 enumC4226C2 = EnumC4226C2.f15832o;
        if (!m7678d.f17818a.containsKey(enumC4226C2)) {
            enumC4226C2 = EnumC4226C2.f15831n;
        }
        Object m7376a = C4221B2.m7376a(c4221b2, enumC4226C2, this);
        if (m7376a != enumC2975a) {
            m7376a = c0900b;
        }
        return m7376a == enumC2975a ? enumC2975a : c0900b;
    }
}

package p078J;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p095L.C2762o;
import p095L.C2763p;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: J.v0 */
/* loaded from: classes3.dex */
public final class C1888v0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f6799q;

    /* renamed from: r */
    public final /* synthetic */ C2763p f6800r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1888v0(C2763p c2763p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6800r = c2763p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1888v0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1888v0(this.f6800r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6799q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        this.f6799q = 1;
        C2763p c2763p = this.f6800r;
        c2763p.getClass();
        Object m13230k = AbstractC7635F.m13230k(new C2762o(c2763p, null), this);
        if (m13230k != enumC2975a) {
            m13230k = c0900b;
        }
        return m13230k == enumC2975a ? enumC2975a : c0900b;
    }
}

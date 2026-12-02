package p184V4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: V4.S0 */
/* loaded from: classes.dex */
public final class C4944S0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19859q;

    /* renamed from: r */
    public final /* synthetic */ C4954X0 f19860r;

    /* renamed from: s */
    public final /* synthetic */ boolean f19861s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4944S0(C4954X0 c4954x0, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19860r = c4954x0;
        this.f19861s = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4944S0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4944S0(this.f19860r, this.f19861s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19859q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C12221l1 c12221l1 = this.f19860r.f19908b;
        this.f19859q = 1;
        Object m19402v = C12221l1.m19402v(c12221l1, this.f19861s, null, this, 2);
        return m19402v == enumC2975a ? enumC2975a : m19402v;
    }
}

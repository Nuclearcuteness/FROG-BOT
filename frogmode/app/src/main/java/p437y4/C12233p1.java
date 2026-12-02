package p437y4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: y4.p1 */
/* loaded from: classes3.dex */
public final class C12233p1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51671q;

    /* renamed from: r */
    public final /* synthetic */ C12134G0 f51672r;

    /* renamed from: s */
    public final /* synthetic */ C12117A1 f51673s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12233p1(C12134G0 c12134g0, C12117A1 c12117a1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51672r = c12134g0;
        this.f51673s = c12117a1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12233p1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12233p1(this.f51672r, this.f51673s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51671q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        this.f51671q = 1;
        Object mo3i = this.f51672r.mo3i(this.f51673s, this);
        return mo3i == enumC2975a ? enumC2975a : mo3i;
    }
}

package p184V4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: V4.N0 */
/* loaded from: classes3.dex */
public final class C4935N0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19810q;

    /* renamed from: r */
    public final /* synthetic */ C4954X0 f19811r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4935N0(C4954X0 c4954x0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19811r = c4954x0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4935N0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4935N0(this.f19811r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19810q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C12221l1 c12221l1 = this.f19811r.f19908b;
        Long l8 = new Long(7200000L);
        this.f19810q = 1;
        Object m19402v = C12221l1.m19402v(c12221l1, false, l8, this, 1);
        return m19402v == enumC2975a ? enumC2975a : m19402v;
    }
}
